package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Looper;
import android.view.Surface;
import java.nio.Buffer;
import java.nio.FloatBuffer;
public final class tg4 implements Runnable {
    public final byte a;
    public final vg4 b;

    public tg4(vg4 vg4Var, byte b) {
        this.a = b;
        this.b = vg4Var;
    }

    @Override
    public final void run() {
        xg4 xg4Var;
        byte b = this.a;
        vg4 vg4Var = this.b;
        switch (b) {
            case 0:
                vg4Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 1:
                if (vg4Var.f) {
                    vg4Var.a();
                    if (vg4Var.y) {
                        vg4Var.x.updateTexImage();
                        vg4Var.x.getTransformMatrix(vg4Var.E);
                        vg4Var.d();
                        vg4Var.y = false;
                        yg4 yg4Var = vg4Var.K;
                        yg4Var.P0 = vg4Var.E;
                        yg4Var.W0 = false;
                        vg4Var.G = true;
                    }
                    if (vg4Var.a0) {
                        if (vg4Var.h && ((xg4Var = vg4Var.K.f1) == null || xg4Var.g())) {
                            GLES20.glViewport(0, 0, vg4Var.n, vg4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            GLES20.glUseProgram(vg4Var.P);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(36197, vg4Var.F[0]);
                            GLES20.glUniform1i(vg4Var.T, 0);
                            GLES20.glEnableVertexAttribArray(vg4Var.S);
                            int i = vg4Var.S;
                            FloatBuffer floatBuffer = vg4Var.Z;
                            if (floatBuffer == null) {
                                floatBuffer = vg4Var.K.a1;
                            }
                            GLES20.glVertexAttribPointer(i, 2, 5126, false, 8, (Buffer) floatBuffer);
                            GLES20.glEnableVertexAttribArray(vg4Var.Q);
                            GLES20.glVertexAttribPointer(vg4Var.Q, 2, 5126, false, 8, (Buffer) vg4Var.K.b1);
                            GLES20.glUniformMatrix4fv(vg4Var.R, 1, false, vg4Var.E, 0);
                            GLES20.glDrawArrays(5, 0, 4);
                            vg4Var.b.eglSwapBuffers(vg4Var.c, vg4Var.e);
                            ym0 ym0Var = vg4Var.J;
                            if (ym0Var != null) {
                                ym0Var.a(vg4Var.F[0], vg4Var.X, vg4Var.Y, vg4Var.E);
                                return;
                            }
                            return;
                        }
                        if (vg4Var.c0 == null || vg4Var.G) {
                            GLES20.glViewport(0, 0, vg4Var.V, vg4Var.W);
                            vg4Var.K.f();
                            vg4Var.K.d();
                            if (vg4Var.c0 == null) {
                                vg4Var.K.e();
                            }
                            vg4Var.K.c();
                            vg4Var.U = vg4Var.K.b();
                            vg4Var.d0 = true;
                        }
                        if (vg4Var.d0) {
                            GLES20.glViewport(0, 0, vg4Var.n, vg4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            int g = vg4Var.K.g(!vg4Var.U ? 1 : 0);
                            GLES20.glUseProgram(vg4Var.L);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(3553, g);
                            GLES20.glUniform1i(vg4Var.O, 0);
                            GLES20.glEnableVertexAttribArray(vg4Var.N);
                            int i2 = vg4Var.N;
                            FloatBuffer floatBuffer2 = vg4Var.Z;
                            if (floatBuffer2 == null) {
                                floatBuffer2 = vg4Var.K.a1;
                            }
                            GLES20.glVertexAttribPointer(i2, 2, 5126, false, 8, (Buffer) floatBuffer2);
                            GLES20.glEnableVertexAttribArray(vg4Var.M);
                            GLES20.glVertexAttribPointer(vg4Var.M, 2, 5126, false, 8, (Buffer) vg4Var.K.Z0);
                            GLES20.glDrawArrays(5, 0, 4);
                            vg4Var.b.eglSwapBuffers(vg4Var.c, vg4Var.e);
                            ym0 ym0Var2 = vg4Var.J;
                            if (ym0Var2 != null) {
                                ym0Var2.a(g, vg4Var.V, vg4Var.W, null);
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
                lrb lrbVar = vg4Var.c0;
                SurfaceTexture surfaceTexture = vg4Var.x;
                mhc mhcVar = (mhc) lrbVar.b;
                if (mhcVar.a != null) {
                    mhcVar.a.x0(new Surface(surfaceTexture));
                    return;
                }
                return;
        }
    }
}
