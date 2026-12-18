package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Looper;
import android.view.Surface;
import java.nio.Buffer;
import java.nio.FloatBuffer;
public final class en4 implements Runnable {
    public final byte a;
    public final gn4 b;

    public en4(gn4 gn4Var, byte b) {
        this.a = b;
        this.b = gn4Var;
    }

    @Override
    public final void run() {
        jn4 jn4Var;
        byte b = this.a;
        gn4 gn4Var = this.b;
        switch (b) {
            case 0:
                gn4Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 1:
                if (gn4Var.f) {
                    gn4Var.a();
                    if (gn4Var.y) {
                        gn4Var.x.updateTexImage();
                        gn4Var.x.getTransformMatrix(gn4Var.H);
                        gn4Var.d();
                        gn4Var.y = false;
                        ln4 ln4Var = gn4Var.N;
                        ln4Var.P0 = gn4Var.H;
                        ln4Var.W0 = false;
                        gn4Var.J = true;
                    }
                    if (gn4Var.d0) {
                        if (gn4Var.h && ((jn4Var = gn4Var.N.f1) == null || jn4Var.C0())) {
                            GLES20.glViewport(0, 0, gn4Var.n, gn4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            GLES20.glUseProgram(gn4Var.S);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(36197, gn4Var.I[0]);
                            GLES20.glUniform1i(gn4Var.W, 0);
                            GLES20.glEnableVertexAttribArray(gn4Var.V);
                            int i = gn4Var.V;
                            FloatBuffer floatBuffer = gn4Var.c0;
                            if (floatBuffer == null) {
                                floatBuffer = gn4Var.N.a1;
                            }
                            GLES20.glVertexAttribPointer(i, 2, 5126, false, 8, (Buffer) floatBuffer);
                            GLES20.glEnableVertexAttribArray(gn4Var.T);
                            GLES20.glVertexAttribPointer(gn4Var.T, 2, 5126, false, 8, (Buffer) gn4Var.N.b1);
                            GLES20.glUniformMatrix4fv(gn4Var.U, 1, false, gn4Var.H, 0);
                            GLES20.glDrawArrays(5, 0, 4);
                            gn4Var.b.eglSwapBuffers(gn4Var.c, gn4Var.e);
                            yn0 yn0Var = gn4Var.M;
                            if (yn0Var != null) {
                                yn0Var.a(gn4Var.I[0], gn4Var.a0, gn4Var.b0, gn4Var.H);
                                return;
                            }
                            return;
                        }
                        if (gn4Var.f0 == null || gn4Var.J) {
                            GLES20.glViewport(0, 0, gn4Var.Y, gn4Var.Z);
                            gn4Var.N.f();
                            gn4Var.N.d();
                            if (gn4Var.f0 == null) {
                                gn4Var.N.e();
                            }
                            gn4Var.N.c();
                            gn4Var.X = gn4Var.N.b();
                            gn4Var.g0 = true;
                        }
                        if (gn4Var.g0) {
                            GLES20.glViewport(0, 0, gn4Var.n, gn4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            int g = gn4Var.N.g(!gn4Var.X ? 1 : 0);
                            GLES20.glUseProgram(gn4Var.O);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(3553, g);
                            GLES20.glUniform1i(gn4Var.R, 0);
                            GLES20.glEnableVertexAttribArray(gn4Var.Q);
                            int i2 = gn4Var.Q;
                            FloatBuffer floatBuffer2 = gn4Var.c0;
                            if (floatBuffer2 == null) {
                                floatBuffer2 = gn4Var.N.a1;
                            }
                            GLES20.glVertexAttribPointer(i2, 2, 5126, false, 8, (Buffer) floatBuffer2);
                            GLES20.glEnableVertexAttribArray(gn4Var.P);
                            GLES20.glVertexAttribPointer(gn4Var.P, 2, 5126, false, 8, (Buffer) gn4Var.N.Z0);
                            GLES20.glDrawArrays(5, 0, 4);
                            gn4Var.b.eglSwapBuffers(gn4Var.c, gn4Var.e);
                            yn0 yn0Var2 = gn4Var.M;
                            if (yn0Var2 != null) {
                                yn0Var2.a(g, gn4Var.Y, gn4Var.Z, null);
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
                t6c t6cVar = gn4Var.f0;
                SurfaceTexture surfaceTexture = gn4Var.x;
                xxc xxcVar = (xxc) t6cVar.b;
                if (xxcVar.a != null) {
                    xxcVar.a.x0(new Surface(surfaceTexture));
                    return;
                }
                return;
        }
    }
}
