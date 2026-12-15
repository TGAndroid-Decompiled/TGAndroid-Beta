package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Looper;
import android.view.Surface;
import java.nio.Buffer;
import java.nio.FloatBuffer;
public final class qj4 implements Runnable {
    public final byte a;
    public final sj4 b;

    public qj4(sj4 sj4Var, byte b) {
        this.a = b;
        this.b = sj4Var;
    }

    @Override
    public final void run() {
        uj4 uj4Var;
        byte b = this.a;
        sj4 sj4Var = this.b;
        switch (b) {
            case 0:
                sj4Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 1:
                if (sj4Var.f) {
                    sj4Var.a();
                    if (sj4Var.y) {
                        sj4Var.x.updateTexImage();
                        sj4Var.x.getTransformMatrix(sj4Var.E);
                        sj4Var.d();
                        sj4Var.y = false;
                        vj4 vj4Var = sj4Var.K;
                        vj4Var.P0 = sj4Var.E;
                        vj4Var.W0 = false;
                        sj4Var.G = true;
                    }
                    if (sj4Var.a0) {
                        if (sj4Var.h && ((uj4Var = sj4Var.K.f1) == null || uj4Var.G())) {
                            GLES20.glViewport(0, 0, sj4Var.n, sj4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            GLES20.glUseProgram(sj4Var.P);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(36197, sj4Var.F[0]);
                            GLES20.glUniform1i(sj4Var.T, 0);
                            GLES20.glEnableVertexAttribArray(sj4Var.S);
                            int i = sj4Var.S;
                            FloatBuffer floatBuffer = sj4Var.Z;
                            if (floatBuffer == null) {
                                floatBuffer = sj4Var.K.a1;
                            }
                            GLES20.glVertexAttribPointer(i, 2, 5126, false, 8, (Buffer) floatBuffer);
                            GLES20.glEnableVertexAttribArray(sj4Var.Q);
                            GLES20.glVertexAttribPointer(sj4Var.Q, 2, 5126, false, 8, (Buffer) sj4Var.K.b1);
                            GLES20.glUniformMatrix4fv(sj4Var.R, 1, false, sj4Var.E, 0);
                            GLES20.glDrawArrays(5, 0, 4);
                            sj4Var.b.eglSwapBuffers(sj4Var.c, sj4Var.e);
                            hn0 hn0Var = sj4Var.J;
                            if (hn0Var != null) {
                                hn0Var.a(sj4Var.F[0], sj4Var.X, sj4Var.Y, sj4Var.E);
                                return;
                            }
                            return;
                        }
                        if (sj4Var.c0 == null || sj4Var.G) {
                            GLES20.glViewport(0, 0, sj4Var.V, sj4Var.W);
                            sj4Var.K.f();
                            sj4Var.K.d();
                            if (sj4Var.c0 == null) {
                                sj4Var.K.e();
                            }
                            sj4Var.K.c();
                            sj4Var.U = sj4Var.K.b();
                            sj4Var.d0 = true;
                        }
                        if (sj4Var.d0) {
                            GLES20.glViewport(0, 0, sj4Var.n, sj4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            int g = sj4Var.K.g(!sj4Var.U ? 1 : 0);
                            GLES20.glUseProgram(sj4Var.L);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(3553, g);
                            GLES20.glUniform1i(sj4Var.O, 0);
                            GLES20.glEnableVertexAttribArray(sj4Var.N);
                            int i2 = sj4Var.N;
                            FloatBuffer floatBuffer2 = sj4Var.Z;
                            if (floatBuffer2 == null) {
                                floatBuffer2 = sj4Var.K.a1;
                            }
                            GLES20.glVertexAttribPointer(i2, 2, 5126, false, 8, (Buffer) floatBuffer2);
                            GLES20.glEnableVertexAttribArray(sj4Var.M);
                            GLES20.glVertexAttribPointer(sj4Var.M, 2, 5126, false, 8, (Buffer) sj4Var.K.Z0);
                            GLES20.glDrawArrays(5, 0, 4);
                            sj4Var.b.eglSwapBuffers(sj4Var.c, sj4Var.e);
                            hn0 hn0Var2 = sj4Var.J;
                            if (hn0Var2 != null) {
                                hn0Var2.a(g, sj4Var.V, sj4Var.W, null);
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
                h3c h3cVar = sj4Var.c0;
                SurfaceTexture surfaceTexture = sj4Var.x;
                xoc xocVar = (xoc) h3cVar.b;
                if (xocVar.a != null) {
                    xocVar.a.x0(new Surface(surfaceTexture));
                    return;
                }
                return;
        }
    }
}
