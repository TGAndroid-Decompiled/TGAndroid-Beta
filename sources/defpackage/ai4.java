package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Looper;
import android.view.Surface;
import java.nio.Buffer;
import java.nio.FloatBuffer;
public final class ai4 implements Runnable {
    public final byte a;
    public final ci4 b;

    public ai4(ci4 ci4Var, byte b) {
        this.a = b;
        this.b = ci4Var;
    }

    @Override
    public final void run() {
        ei4 ei4Var;
        byte b = this.a;
        ci4 ci4Var = this.b;
        switch (b) {
            case 0:
                ci4Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 1:
                if (ci4Var.f) {
                    ci4Var.a();
                    if (ci4Var.y) {
                        ci4Var.x.updateTexImage();
                        ci4Var.x.getTransformMatrix(ci4Var.H);
                        ci4Var.d();
                        ci4Var.y = false;
                        fi4 fi4Var = ci4Var.N;
                        fi4Var.P0 = ci4Var.H;
                        fi4Var.W0 = false;
                        ci4Var.J = true;
                    }
                    if (ci4Var.d0) {
                        if (ci4Var.h && ((ei4Var = ci4Var.N.f1) == null || ei4Var.c())) {
                            GLES20.glViewport(0, 0, ci4Var.n, ci4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            GLES20.glUseProgram(ci4Var.S);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(36197, ci4Var.I[0]);
                            GLES20.glUniform1i(ci4Var.W, 0);
                            GLES20.glEnableVertexAttribArray(ci4Var.V);
                            int i = ci4Var.V;
                            FloatBuffer floatBuffer = ci4Var.c0;
                            if (floatBuffer == null) {
                                floatBuffer = ci4Var.N.a1;
                            }
                            GLES20.glVertexAttribPointer(i, 2, 5126, false, 8, (Buffer) floatBuffer);
                            GLES20.glEnableVertexAttribArray(ci4Var.T);
                            GLES20.glVertexAttribPointer(ci4Var.T, 2, 5126, false, 8, (Buffer) ci4Var.N.b1);
                            GLES20.glUniformMatrix4fv(ci4Var.U, 1, false, ci4Var.H, 0);
                            GLES20.glDrawArrays(5, 0, 4);
                            ci4Var.b.eglSwapBuffers(ci4Var.c, ci4Var.e);
                            sn0 sn0Var = ci4Var.M;
                            if (sn0Var != null) {
                                sn0Var.a(ci4Var.I[0], ci4Var.a0, ci4Var.b0, ci4Var.H);
                                return;
                            }
                            return;
                        }
                        if (ci4Var.f0 == null || ci4Var.J) {
                            GLES20.glViewport(0, 0, ci4Var.Y, ci4Var.Z);
                            ci4Var.N.f();
                            ci4Var.N.d();
                            if (ci4Var.f0 == null) {
                                ci4Var.N.e();
                            }
                            ci4Var.N.c();
                            ci4Var.X = ci4Var.N.b();
                            ci4Var.g0 = true;
                        }
                        if (ci4Var.g0) {
                            GLES20.glViewport(0, 0, ci4Var.n, ci4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            int g = ci4Var.N.g(!ci4Var.X ? 1 : 0);
                            GLES20.glUseProgram(ci4Var.O);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(3553, g);
                            GLES20.glUniform1i(ci4Var.R, 0);
                            GLES20.glEnableVertexAttribArray(ci4Var.Q);
                            int i2 = ci4Var.Q;
                            FloatBuffer floatBuffer2 = ci4Var.c0;
                            if (floatBuffer2 == null) {
                                floatBuffer2 = ci4Var.N.a1;
                            }
                            GLES20.glVertexAttribPointer(i2, 2, 5126, false, 8, (Buffer) floatBuffer2);
                            GLES20.glEnableVertexAttribArray(ci4Var.P);
                            GLES20.glVertexAttribPointer(ci4Var.P, 2, 5126, false, 8, (Buffer) ci4Var.N.Z0);
                            GLES20.glDrawArrays(5, 0, 4);
                            ci4Var.b.eglSwapBuffers(ci4Var.c, ci4Var.e);
                            sn0 sn0Var2 = ci4Var.M;
                            if (sn0Var2 != null) {
                                sn0Var2.a(g, ci4Var.Y, ci4Var.Z, null);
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
                i9b i9bVar = ci4Var.f0;
                SurfaceTexture surfaceTexture = ci4Var.x;
                xlf xlfVar = (xlf) i9bVar.b;
                if (xlfVar.a != null) {
                    xlfVar.a.x0(new Surface(surfaceTexture));
                    return;
                }
                return;
        }
    }
}
