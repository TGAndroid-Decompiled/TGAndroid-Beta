package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Looper;
import android.view.Surface;
import java.nio.Buffer;
import java.nio.FloatBuffer;
public final class ti4 implements Runnable {
    public final byte a;
    public final vi4 b;

    public ti4(vi4 vi4Var, byte b) {
        this.a = b;
        this.b = vi4Var;
    }

    @Override
    public final void run() {
        xi4 xi4Var;
        byte b = this.a;
        vi4 vi4Var = this.b;
        switch (b) {
            case 0:
                vi4Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 1:
                if (vi4Var.f) {
                    vi4Var.a();
                    if (vi4Var.y) {
                        vi4Var.x.updateTexImage();
                        vi4Var.x.getTransformMatrix(vi4Var.E);
                        vi4Var.d();
                        vi4Var.y = false;
                        zi4 zi4Var = vi4Var.K;
                        zi4Var.P0 = vi4Var.E;
                        zi4Var.W0 = false;
                        vi4Var.G = true;
                    }
                    if (vi4Var.a0) {
                        if (vi4Var.h && ((xi4Var = vi4Var.K.f1) == null || xi4Var.L())) {
                            GLES20.glViewport(0, 0, vi4Var.n, vi4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            GLES20.glUseProgram(vi4Var.P);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(36197, vi4Var.F[0]);
                            GLES20.glUniform1i(vi4Var.T, 0);
                            GLES20.glEnableVertexAttribArray(vi4Var.S);
                            int i = vi4Var.S;
                            FloatBuffer floatBuffer = vi4Var.Z;
                            if (floatBuffer == null) {
                                floatBuffer = vi4Var.K.a1;
                            }
                            GLES20.glVertexAttribPointer(i, 2, 5126, false, 8, (Buffer) floatBuffer);
                            GLES20.glEnableVertexAttribArray(vi4Var.Q);
                            GLES20.glVertexAttribPointer(vi4Var.Q, 2, 5126, false, 8, (Buffer) vi4Var.K.b1);
                            GLES20.glUniformMatrix4fv(vi4Var.R, 1, false, vi4Var.E, 0);
                            GLES20.glDrawArrays(5, 0, 4);
                            vi4Var.b.eglSwapBuffers(vi4Var.c, vi4Var.e);
                            wm0 wm0Var = vi4Var.J;
                            if (wm0Var != null) {
                                wm0Var.a(vi4Var.F[0], vi4Var.X, vi4Var.Y, vi4Var.E);
                                return;
                            }
                            return;
                        }
                        if (vi4Var.c0 == null || vi4Var.G) {
                            GLES20.glViewport(0, 0, vi4Var.V, vi4Var.W);
                            vi4Var.K.f();
                            vi4Var.K.d();
                            if (vi4Var.c0 == null) {
                                vi4Var.K.e();
                            }
                            vi4Var.K.c();
                            vi4Var.U = vi4Var.K.b();
                            vi4Var.d0 = true;
                        }
                        if (vi4Var.d0) {
                            GLES20.glViewport(0, 0, vi4Var.n, vi4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            int g = vi4Var.K.g(!vi4Var.U ? 1 : 0);
                            GLES20.glUseProgram(vi4Var.L);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(3553, g);
                            GLES20.glUniform1i(vi4Var.O, 0);
                            GLES20.glEnableVertexAttribArray(vi4Var.N);
                            int i2 = vi4Var.N;
                            FloatBuffer floatBuffer2 = vi4Var.Z;
                            if (floatBuffer2 == null) {
                                floatBuffer2 = vi4Var.K.a1;
                            }
                            GLES20.glVertexAttribPointer(i2, 2, 5126, false, 8, (Buffer) floatBuffer2);
                            GLES20.glEnableVertexAttribArray(vi4Var.M);
                            GLES20.glVertexAttribPointer(vi4Var.M, 2, 5126, false, 8, (Buffer) vi4Var.K.Z0);
                            GLES20.glDrawArrays(5, 0, 4);
                            vi4Var.b.eglSwapBuffers(vi4Var.c, vi4Var.e);
                            wm0 wm0Var2 = vi4Var.J;
                            if (wm0Var2 != null) {
                                wm0Var2.a(g, vi4Var.V, vi4Var.W, null);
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
                t0c t0cVar = vi4Var.c0;
                SurfaceTexture surfaceTexture = vi4Var.x;
                amc amcVar = (amc) t0cVar.b;
                if (amcVar.a != null) {
                    amcVar.a.x0(new Surface(surfaceTexture));
                    return;
                }
                return;
        }
    }
}
