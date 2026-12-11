package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Looper;
import android.view.Surface;
import java.nio.Buffer;
import java.nio.FloatBuffer;
public final class aj4 implements Runnable {
    public final byte a;
    public final cj4 b;

    public aj4(cj4 cj4Var, byte b) {
        this.a = b;
        this.b = cj4Var;
    }

    @Override
    public final void run() {
        ej4 ej4Var;
        byte b = this.a;
        cj4 cj4Var = this.b;
        switch (b) {
            case 0:
                cj4Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 1:
                if (cj4Var.f) {
                    cj4Var.a();
                    if (cj4Var.y) {
                        cj4Var.x.updateTexImage();
                        cj4Var.x.getTransformMatrix(cj4Var.E);
                        cj4Var.d();
                        cj4Var.y = false;
                        gj4 gj4Var = cj4Var.K;
                        gj4Var.P0 = cj4Var.E;
                        gj4Var.W0 = false;
                        cj4Var.G = true;
                    }
                    if (cj4Var.a0) {
                        if (cj4Var.h && ((ej4Var = cj4Var.K.f1) == null || ej4Var.g())) {
                            GLES20.glViewport(0, 0, cj4Var.n, cj4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            GLES20.glUseProgram(cj4Var.P);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(36197, cj4Var.F[0]);
                            GLES20.glUniform1i(cj4Var.T, 0);
                            GLES20.glEnableVertexAttribArray(cj4Var.S);
                            int i = cj4Var.S;
                            FloatBuffer floatBuffer = cj4Var.Z;
                            if (floatBuffer == null) {
                                floatBuffer = cj4Var.K.a1;
                            }
                            GLES20.glVertexAttribPointer(i, 2, 5126, false, 8, (Buffer) floatBuffer);
                            GLES20.glEnableVertexAttribArray(cj4Var.Q);
                            GLES20.glVertexAttribPointer(cj4Var.Q, 2, 5126, false, 8, (Buffer) cj4Var.K.b1);
                            GLES20.glUniformMatrix4fv(cj4Var.R, 1, false, cj4Var.E, 0);
                            GLES20.glDrawArrays(5, 0, 4);
                            cj4Var.b.eglSwapBuffers(cj4Var.c, cj4Var.e);
                            hn0 hn0Var = cj4Var.J;
                            if (hn0Var != null) {
                                hn0Var.a(cj4Var.F[0], cj4Var.X, cj4Var.Y, cj4Var.E);
                                return;
                            }
                            return;
                        }
                        if (cj4Var.c0 == null || cj4Var.G) {
                            GLES20.glViewport(0, 0, cj4Var.V, cj4Var.W);
                            cj4Var.K.f();
                            cj4Var.K.d();
                            if (cj4Var.c0 == null) {
                                cj4Var.K.e();
                            }
                            cj4Var.K.c();
                            cj4Var.U = cj4Var.K.b();
                            cj4Var.d0 = true;
                        }
                        if (cj4Var.d0) {
                            GLES20.glViewport(0, 0, cj4Var.n, cj4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            int g = cj4Var.K.g(!cj4Var.U ? 1 : 0);
                            GLES20.glUseProgram(cj4Var.L);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(3553, g);
                            GLES20.glUniform1i(cj4Var.O, 0);
                            GLES20.glEnableVertexAttribArray(cj4Var.N);
                            int i2 = cj4Var.N;
                            FloatBuffer floatBuffer2 = cj4Var.Z;
                            if (floatBuffer2 == null) {
                                floatBuffer2 = cj4Var.K.a1;
                            }
                            GLES20.glVertexAttribPointer(i2, 2, 5126, false, 8, (Buffer) floatBuffer2);
                            GLES20.glEnableVertexAttribArray(cj4Var.M);
                            GLES20.glVertexAttribPointer(cj4Var.M, 2, 5126, false, 8, (Buffer) cj4Var.K.Z0);
                            GLES20.glDrawArrays(5, 0, 4);
                            cj4Var.b.eglSwapBuffers(cj4Var.c, cj4Var.e);
                            hn0 hn0Var2 = cj4Var.J;
                            if (hn0Var2 != null) {
                                hn0Var2.a(g, cj4Var.V, cj4Var.W, null);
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
                cyb cybVar = cj4Var.c0;
                SurfaceTexture surfaceTexture = cj4Var.x;
                smc smcVar = (smc) cybVar.b;
                if (smcVar.a != null) {
                    smcVar.a.x0(new Surface(surfaceTexture));
                    return;
                }
                return;
        }
    }
}
