package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Looper;
import android.view.Surface;
import java.nio.Buffer;
import java.nio.FloatBuffer;
public final class ki4 implements Runnable {
    public final byte a;
    public final mi4 b;

    public ki4(mi4 mi4Var, byte b) {
        this.a = b;
        this.b = mi4Var;
    }

    @Override
    public final void run() {
        oi4 oi4Var;
        byte b = this.a;
        mi4 mi4Var = this.b;
        switch (b) {
            case 0:
                mi4Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 1:
                if (mi4Var.f) {
                    mi4Var.a();
                    if (mi4Var.y) {
                        mi4Var.x.updateTexImage();
                        mi4Var.x.getTransformMatrix(mi4Var.E);
                        mi4Var.d();
                        mi4Var.y = false;
                        pi4 pi4Var = mi4Var.K;
                        pi4Var.P0 = mi4Var.E;
                        pi4Var.W0 = false;
                        mi4Var.G = true;
                    }
                    if (mi4Var.a0) {
                        if (mi4Var.h && ((oi4Var = mi4Var.K.f1) == null || oi4Var.l())) {
                            GLES20.glViewport(0, 0, mi4Var.n, mi4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            GLES20.glUseProgram(mi4Var.P);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(36197, mi4Var.F[0]);
                            GLES20.glUniform1i(mi4Var.T, 0);
                            GLES20.glEnableVertexAttribArray(mi4Var.S);
                            int i = mi4Var.S;
                            FloatBuffer floatBuffer = mi4Var.Z;
                            if (floatBuffer == null) {
                                floatBuffer = mi4Var.K.a1;
                            }
                            GLES20.glVertexAttribPointer(i, 2, 5126, false, 8, (Buffer) floatBuffer);
                            GLES20.glEnableVertexAttribArray(mi4Var.Q);
                            GLES20.glVertexAttribPointer(mi4Var.Q, 2, 5126, false, 8, (Buffer) mi4Var.K.b1);
                            GLES20.glUniformMatrix4fv(mi4Var.R, 1, false, mi4Var.E, 0);
                            GLES20.glDrawArrays(5, 0, 4);
                            mi4Var.b.eglSwapBuffers(mi4Var.c, mi4Var.e);
                            wm0 wm0Var = mi4Var.J;
                            if (wm0Var != null) {
                                wm0Var.a(mi4Var.F[0], mi4Var.X, mi4Var.Y, mi4Var.E);
                                return;
                            }
                            return;
                        }
                        if (mi4Var.c0 == null || mi4Var.G) {
                            GLES20.glViewport(0, 0, mi4Var.V, mi4Var.W);
                            mi4Var.K.f();
                            mi4Var.K.d();
                            if (mi4Var.c0 == null) {
                                mi4Var.K.e();
                            }
                            mi4Var.K.c();
                            mi4Var.U = mi4Var.K.b();
                            mi4Var.d0 = true;
                        }
                        if (mi4Var.d0) {
                            GLES20.glViewport(0, 0, mi4Var.n, mi4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            int g = mi4Var.K.g(!mi4Var.U ? 1 : 0);
                            GLES20.glUseProgram(mi4Var.L);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(3553, g);
                            GLES20.glUniform1i(mi4Var.O, 0);
                            GLES20.glEnableVertexAttribArray(mi4Var.N);
                            int i2 = mi4Var.N;
                            FloatBuffer floatBuffer2 = mi4Var.Z;
                            if (floatBuffer2 == null) {
                                floatBuffer2 = mi4Var.K.a1;
                            }
                            GLES20.glVertexAttribPointer(i2, 2, 5126, false, 8, (Buffer) floatBuffer2);
                            GLES20.glEnableVertexAttribArray(mi4Var.M);
                            GLES20.glVertexAttribPointer(mi4Var.M, 2, 5126, false, 8, (Buffer) mi4Var.K.Z0);
                            GLES20.glDrawArrays(5, 0, 4);
                            mi4Var.b.eglSwapBuffers(mi4Var.c, mi4Var.e);
                            wm0 wm0Var2 = mi4Var.J;
                            if (wm0Var2 != null) {
                                wm0Var2.a(g, mi4Var.V, mi4Var.W, null);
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
                dzb dzbVar = mi4Var.c0;
                SurfaceTexture surfaceTexture = mi4Var.x;
                lkc lkcVar = (lkc) dzbVar.b;
                if (lkcVar.a != null) {
                    lkcVar.a.x0(new Surface(surfaceTexture));
                    return;
                }
                return;
        }
    }
}
