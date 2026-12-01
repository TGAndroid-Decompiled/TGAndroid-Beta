package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Looper;
import android.view.Surface;
import java.nio.Buffer;
import java.nio.FloatBuffer;
public final class ph4 implements Runnable {
    public final byte a;
    public final rh4 b;

    public ph4(rh4 rh4Var, byte b) {
        this.a = b;
        this.b = rh4Var;
    }

    @Override
    public final void run() {
        th4 th4Var;
        byte b = this.a;
        rh4 rh4Var = this.b;
        switch (b) {
            case 0:
                rh4Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 1:
                if (rh4Var.f) {
                    rh4Var.a();
                    if (rh4Var.y) {
                        rh4Var.x.updateTexImage();
                        rh4Var.x.getTransformMatrix(rh4Var.E);
                        rh4Var.d();
                        rh4Var.y = false;
                        vh4 vh4Var = rh4Var.K;
                        vh4Var.P0 = rh4Var.E;
                        vh4Var.W0 = false;
                        rh4Var.G = true;
                    }
                    if (rh4Var.a0) {
                        if (rh4Var.h && ((th4Var = rh4Var.K.f1) == null || th4Var.z())) {
                            GLES20.glViewport(0, 0, rh4Var.n, rh4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            GLES20.glUseProgram(rh4Var.P);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(36197, rh4Var.F[0]);
                            GLES20.glUniform1i(rh4Var.T, 0);
                            GLES20.glEnableVertexAttribArray(rh4Var.S);
                            int i = rh4Var.S;
                            FloatBuffer floatBuffer = rh4Var.Z;
                            if (floatBuffer == null) {
                                floatBuffer = rh4Var.K.a1;
                            }
                            GLES20.glVertexAttribPointer(i, 2, 5126, false, 8, (Buffer) floatBuffer);
                            GLES20.glEnableVertexAttribArray(rh4Var.Q);
                            GLES20.glVertexAttribPointer(rh4Var.Q, 2, 5126, false, 8, (Buffer) rh4Var.K.b1);
                            GLES20.glUniformMatrix4fv(rh4Var.R, 1, false, rh4Var.E, 0);
                            GLES20.glDrawArrays(5, 0, 4);
                            rh4Var.b.eglSwapBuffers(rh4Var.c, rh4Var.e);
                            jm0 jm0Var = rh4Var.J;
                            if (jm0Var != null) {
                                jm0Var.a(rh4Var.F[0], rh4Var.X, rh4Var.Y, rh4Var.E);
                                return;
                            }
                            return;
                        }
                        if (rh4Var.c0 == null || rh4Var.G) {
                            GLES20.glViewport(0, 0, rh4Var.V, rh4Var.W);
                            rh4Var.K.f();
                            rh4Var.K.d();
                            if (rh4Var.c0 == null) {
                                rh4Var.K.e();
                            }
                            rh4Var.K.c();
                            rh4Var.U = rh4Var.K.b();
                            rh4Var.d0 = true;
                        }
                        if (rh4Var.d0) {
                            GLES20.glViewport(0, 0, rh4Var.n, rh4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            int g = rh4Var.K.g(!rh4Var.U ? 1 : 0);
                            GLES20.glUseProgram(rh4Var.L);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(3553, g);
                            GLES20.glUniform1i(rh4Var.O, 0);
                            GLES20.glEnableVertexAttribArray(rh4Var.N);
                            int i2 = rh4Var.N;
                            FloatBuffer floatBuffer2 = rh4Var.Z;
                            if (floatBuffer2 == null) {
                                floatBuffer2 = rh4Var.K.a1;
                            }
                            GLES20.glVertexAttribPointer(i2, 2, 5126, false, 8, (Buffer) floatBuffer2);
                            GLES20.glEnableVertexAttribArray(rh4Var.M);
                            GLES20.glVertexAttribPointer(rh4Var.M, 2, 5126, false, 8, (Buffer) rh4Var.K.Z0);
                            GLES20.glDrawArrays(5, 0, 4);
                            rh4Var.b.eglSwapBuffers(rh4Var.c, rh4Var.e);
                            jm0 jm0Var2 = rh4Var.J;
                            if (jm0Var2 != null) {
                                jm0Var2.a(g, rh4Var.V, rh4Var.W, null);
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
                yxb yxbVar = rh4Var.c0;
                SurfaceTexture surfaceTexture = rh4Var.x;
                ojc ojcVar = (ojc) yxbVar.b;
                if (ojcVar.a != null) {
                    ojcVar.a.x0(new Surface(surfaceTexture));
                    return;
                }
                return;
        }
    }
}
