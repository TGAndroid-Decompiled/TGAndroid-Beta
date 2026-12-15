package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Looper;
import android.view.Surface;
import java.nio.Buffer;
import java.nio.FloatBuffer;
public final class pj4 implements Runnable {
    public final byte a;
    public final rj4 b;

    public pj4(rj4 rj4Var, byte b) {
        this.a = b;
        this.b = rj4Var;
    }

    @Override
    public final void run() {
        tj4 tj4Var;
        byte b = this.a;
        rj4 rj4Var = this.b;
        switch (b) {
            case 0:
                rj4Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 1:
                if (rj4Var.f) {
                    rj4Var.a();
                    if (rj4Var.y) {
                        rj4Var.x.updateTexImage();
                        rj4Var.x.getTransformMatrix(rj4Var.E);
                        rj4Var.d();
                        rj4Var.y = false;
                        uj4 uj4Var = rj4Var.K;
                        uj4Var.P0 = rj4Var.E;
                        uj4Var.W0 = false;
                        rj4Var.G = true;
                    }
                    if (rj4Var.a0) {
                        if (rj4Var.h && ((tj4Var = rj4Var.K.f1) == null || tj4Var.G())) {
                            GLES20.glViewport(0, 0, rj4Var.n, rj4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            GLES20.glUseProgram(rj4Var.P);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(36197, rj4Var.F[0]);
                            GLES20.glUniform1i(rj4Var.T, 0);
                            GLES20.glEnableVertexAttribArray(rj4Var.S);
                            int i = rj4Var.S;
                            FloatBuffer floatBuffer = rj4Var.Z;
                            if (floatBuffer == null) {
                                floatBuffer = rj4Var.K.a1;
                            }
                            GLES20.glVertexAttribPointer(i, 2, 5126, false, 8, (Buffer) floatBuffer);
                            GLES20.glEnableVertexAttribArray(rj4Var.Q);
                            GLES20.glVertexAttribPointer(rj4Var.Q, 2, 5126, false, 8, (Buffer) rj4Var.K.b1);
                            GLES20.glUniformMatrix4fv(rj4Var.R, 1, false, rj4Var.E, 0);
                            GLES20.glDrawArrays(5, 0, 4);
                            rj4Var.b.eglSwapBuffers(rj4Var.c, rj4Var.e);
                            hn0 hn0Var = rj4Var.J;
                            if (hn0Var != null) {
                                hn0Var.a(rj4Var.F[0], rj4Var.X, rj4Var.Y, rj4Var.E);
                                return;
                            }
                            return;
                        }
                        if (rj4Var.c0 == null || rj4Var.G) {
                            GLES20.glViewport(0, 0, rj4Var.V, rj4Var.W);
                            rj4Var.K.f();
                            rj4Var.K.d();
                            if (rj4Var.c0 == null) {
                                rj4Var.K.e();
                            }
                            rj4Var.K.c();
                            rj4Var.U = rj4Var.K.b();
                            rj4Var.d0 = true;
                        }
                        if (rj4Var.d0) {
                            GLES20.glViewport(0, 0, rj4Var.n, rj4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            int g = rj4Var.K.g(!rj4Var.U ? 1 : 0);
                            GLES20.glUseProgram(rj4Var.L);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(3553, g);
                            GLES20.glUniform1i(rj4Var.O, 0);
                            GLES20.glEnableVertexAttribArray(rj4Var.N);
                            int i2 = rj4Var.N;
                            FloatBuffer floatBuffer2 = rj4Var.Z;
                            if (floatBuffer2 == null) {
                                floatBuffer2 = rj4Var.K.a1;
                            }
                            GLES20.glVertexAttribPointer(i2, 2, 5126, false, 8, (Buffer) floatBuffer2);
                            GLES20.glEnableVertexAttribArray(rj4Var.M);
                            GLES20.glVertexAttribPointer(rj4Var.M, 2, 5126, false, 8, (Buffer) rj4Var.K.Z0);
                            GLES20.glDrawArrays(5, 0, 4);
                            rj4Var.b.eglSwapBuffers(rj4Var.c, rj4Var.e);
                            hn0 hn0Var2 = rj4Var.J;
                            if (hn0Var2 != null) {
                                hn0Var2.a(g, rj4Var.V, rj4Var.W, null);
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
                d3c d3cVar = rj4Var.c0;
                SurfaceTexture surfaceTexture = rj4Var.x;
                toc tocVar = (toc) d3cVar.b;
                if (tocVar.a != null) {
                    tocVar.a.x0(new Surface(surfaceTexture));
                    return;
                }
                return;
        }
    }
}
