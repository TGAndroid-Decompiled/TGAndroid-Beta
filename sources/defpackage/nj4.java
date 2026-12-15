package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Looper;
import android.view.Surface;
import java.nio.Buffer;
import java.nio.FloatBuffer;
public final class nj4 implements Runnable {
    public final byte a;
    public final pj4 b;

    public nj4(pj4 pj4Var, byte b) {
        this.a = b;
        this.b = pj4Var;
    }

    @Override
    public final void run() {
        rj4 rj4Var;
        byte b = this.a;
        pj4 pj4Var = this.b;
        switch (b) {
            case 0:
                pj4Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 1:
                if (pj4Var.f) {
                    pj4Var.a();
                    if (pj4Var.y) {
                        pj4Var.x.updateTexImage();
                        pj4Var.x.getTransformMatrix(pj4Var.E);
                        pj4Var.d();
                        pj4Var.y = false;
                        sj4 sj4Var = pj4Var.K;
                        sj4Var.P0 = pj4Var.E;
                        sj4Var.W0 = false;
                        pj4Var.G = true;
                    }
                    if (pj4Var.a0) {
                        if (pj4Var.h && ((rj4Var = pj4Var.K.f1) == null || rj4Var.G())) {
                            GLES20.glViewport(0, 0, pj4Var.n, pj4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            GLES20.glUseProgram(pj4Var.P);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(36197, pj4Var.F[0]);
                            GLES20.glUniform1i(pj4Var.T, 0);
                            GLES20.glEnableVertexAttribArray(pj4Var.S);
                            int i = pj4Var.S;
                            FloatBuffer floatBuffer = pj4Var.Z;
                            if (floatBuffer == null) {
                                floatBuffer = pj4Var.K.a1;
                            }
                            GLES20.glVertexAttribPointer(i, 2, 5126, false, 8, (Buffer) floatBuffer);
                            GLES20.glEnableVertexAttribArray(pj4Var.Q);
                            GLES20.glVertexAttribPointer(pj4Var.Q, 2, 5126, false, 8, (Buffer) pj4Var.K.b1);
                            GLES20.glUniformMatrix4fv(pj4Var.R, 1, false, pj4Var.E, 0);
                            GLES20.glDrawArrays(5, 0, 4);
                            pj4Var.b.eglSwapBuffers(pj4Var.c, pj4Var.e);
                            hn0 hn0Var = pj4Var.J;
                            if (hn0Var != null) {
                                hn0Var.a(pj4Var.F[0], pj4Var.X, pj4Var.Y, pj4Var.E);
                                return;
                            }
                            return;
                        }
                        if (pj4Var.c0 == null || pj4Var.G) {
                            GLES20.glViewport(0, 0, pj4Var.V, pj4Var.W);
                            pj4Var.K.f();
                            pj4Var.K.d();
                            if (pj4Var.c0 == null) {
                                pj4Var.K.e();
                            }
                            pj4Var.K.c();
                            pj4Var.U = pj4Var.K.b();
                            pj4Var.d0 = true;
                        }
                        if (pj4Var.d0) {
                            GLES20.glViewport(0, 0, pj4Var.n, pj4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            int g = pj4Var.K.g(!pj4Var.U ? 1 : 0);
                            GLES20.glUseProgram(pj4Var.L);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(3553, g);
                            GLES20.glUniform1i(pj4Var.O, 0);
                            GLES20.glEnableVertexAttribArray(pj4Var.N);
                            int i2 = pj4Var.N;
                            FloatBuffer floatBuffer2 = pj4Var.Z;
                            if (floatBuffer2 == null) {
                                floatBuffer2 = pj4Var.K.a1;
                            }
                            GLES20.glVertexAttribPointer(i2, 2, 5126, false, 8, (Buffer) floatBuffer2);
                            GLES20.glEnableVertexAttribArray(pj4Var.M);
                            GLES20.glVertexAttribPointer(pj4Var.M, 2, 5126, false, 8, (Buffer) pj4Var.K.Z0);
                            GLES20.glDrawArrays(5, 0, 4);
                            pj4Var.b.eglSwapBuffers(pj4Var.c, pj4Var.e);
                            hn0 hn0Var2 = pj4Var.J;
                            if (hn0Var2 != null) {
                                hn0Var2.a(g, pj4Var.V, pj4Var.W, null);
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
                v2c v2cVar = pj4Var.c0;
                SurfaceTexture surfaceTexture = pj4Var.x;
                moc mocVar = (moc) v2cVar.b;
                if (mocVar.a != null) {
                    mocVar.a.x0(new Surface(surfaceTexture));
                    return;
                }
                return;
        }
    }
}
