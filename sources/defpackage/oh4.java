package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Looper;
import android.view.Surface;
import java.nio.Buffer;
import java.nio.FloatBuffer;
public final class oh4 implements Runnable {
    public final byte a;
    public final qh4 b;

    public oh4(qh4 qh4Var, byte b) {
        this.a = b;
        this.b = qh4Var;
    }

    @Override
    public final void run() {
        sh4 sh4Var;
        byte b = this.a;
        qh4 qh4Var = this.b;
        switch (b) {
            case 0:
                qh4Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 1:
                if (qh4Var.f) {
                    qh4Var.a();
                    if (qh4Var.y) {
                        qh4Var.x.updateTexImage();
                        qh4Var.x.getTransformMatrix(qh4Var.E);
                        qh4Var.d();
                        qh4Var.y = false;
                        uh4 uh4Var = qh4Var.K;
                        uh4Var.P0 = qh4Var.E;
                        uh4Var.W0 = false;
                        qh4Var.G = true;
                    }
                    if (qh4Var.a0) {
                        if (qh4Var.h && ((sh4Var = qh4Var.K.f1) == null || sh4Var.z())) {
                            GLES20.glViewport(0, 0, qh4Var.n, qh4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            GLES20.glUseProgram(qh4Var.P);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(36197, qh4Var.F[0]);
                            GLES20.glUniform1i(qh4Var.T, 0);
                            GLES20.glEnableVertexAttribArray(qh4Var.S);
                            int i = qh4Var.S;
                            FloatBuffer floatBuffer = qh4Var.Z;
                            if (floatBuffer == null) {
                                floatBuffer = qh4Var.K.a1;
                            }
                            GLES20.glVertexAttribPointer(i, 2, 5126, false, 8, (Buffer) floatBuffer);
                            GLES20.glEnableVertexAttribArray(qh4Var.Q);
                            GLES20.glVertexAttribPointer(qh4Var.Q, 2, 5126, false, 8, (Buffer) qh4Var.K.b1);
                            GLES20.glUniformMatrix4fv(qh4Var.R, 1, false, qh4Var.E, 0);
                            GLES20.glDrawArrays(5, 0, 4);
                            qh4Var.b.eglSwapBuffers(qh4Var.c, qh4Var.e);
                            jm0 jm0Var = qh4Var.J;
                            if (jm0Var != null) {
                                jm0Var.a(qh4Var.F[0], qh4Var.X, qh4Var.Y, qh4Var.E);
                                return;
                            }
                            return;
                        }
                        if (qh4Var.c0 == null || qh4Var.G) {
                            GLES20.glViewport(0, 0, qh4Var.V, qh4Var.W);
                            qh4Var.K.f();
                            qh4Var.K.d();
                            if (qh4Var.c0 == null) {
                                qh4Var.K.e();
                            }
                            qh4Var.K.c();
                            qh4Var.U = qh4Var.K.b();
                            qh4Var.d0 = true;
                        }
                        if (qh4Var.d0) {
                            GLES20.glViewport(0, 0, qh4Var.n, qh4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            int g = qh4Var.K.g(!qh4Var.U ? 1 : 0);
                            GLES20.glUseProgram(qh4Var.L);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(3553, g);
                            GLES20.glUniform1i(qh4Var.O, 0);
                            GLES20.glEnableVertexAttribArray(qh4Var.N);
                            int i2 = qh4Var.N;
                            FloatBuffer floatBuffer2 = qh4Var.Z;
                            if (floatBuffer2 == null) {
                                floatBuffer2 = qh4Var.K.a1;
                            }
                            GLES20.glVertexAttribPointer(i2, 2, 5126, false, 8, (Buffer) floatBuffer2);
                            GLES20.glEnableVertexAttribArray(qh4Var.M);
                            GLES20.glVertexAttribPointer(qh4Var.M, 2, 5126, false, 8, (Buffer) qh4Var.K.Z0);
                            GLES20.glDrawArrays(5, 0, 4);
                            qh4Var.b.eglSwapBuffers(qh4Var.c, qh4Var.e);
                            jm0 jm0Var2 = qh4Var.J;
                            if (jm0Var2 != null) {
                                jm0Var2.a(g, qh4Var.V, qh4Var.W, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                lyb lybVar = qh4Var.c0;
                SurfaceTexture surfaceTexture = qh4Var.x;
                rjc rjcVar = (rjc) lybVar.b;
                if (rjcVar.a != null) {
                    rjcVar.a.x0(new Surface(surfaceTexture));
                    return;
                }
                return;
        }
    }
}
