package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Looper;
import android.view.Surface;
import java.nio.Buffer;
import java.nio.FloatBuffer;
public final class jk4 implements Runnable {
    public final byte a;
    public final lk4 b;

    public jk4(lk4 lk4Var, byte b) {
        this.a = b;
        this.b = lk4Var;
    }

    @Override
    public final void run() {
        ok4 ok4Var;
        byte b = this.a;
        lk4 lk4Var = this.b;
        switch (b) {
            case 0:
                lk4Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 1:
                if (lk4Var.f) {
                    lk4Var.a();
                    if (lk4Var.y) {
                        lk4Var.x.updateTexImage();
                        lk4Var.x.getTransformMatrix(lk4Var.H);
                        lk4Var.d();
                        lk4Var.y = false;
                        pk4 pk4Var = lk4Var.N;
                        pk4Var.P0 = lk4Var.H;
                        pk4Var.W0 = false;
                        lk4Var.J = true;
                    }
                    if (lk4Var.d0) {
                        if (lk4Var.h && ((ok4Var = lk4Var.N.f1) == null || ok4Var.X0())) {
                            GLES20.glViewport(0, 0, lk4Var.n, lk4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            GLES20.glUseProgram(lk4Var.S);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(36197, lk4Var.I[0]);
                            GLES20.glUniform1i(lk4Var.W, 0);
                            GLES20.glEnableVertexAttribArray(lk4Var.V);
                            int i = lk4Var.V;
                            FloatBuffer floatBuffer = lk4Var.c0;
                            if (floatBuffer == null) {
                                floatBuffer = lk4Var.N.a1;
                            }
                            GLES20.glVertexAttribPointer(i, 2, 5126, false, 8, (Buffer) floatBuffer);
                            GLES20.glEnableVertexAttribArray(lk4Var.T);
                            GLES20.glVertexAttribPointer(lk4Var.T, 2, 5126, false, 8, (Buffer) lk4Var.N.b1);
                            GLES20.glUniformMatrix4fv(lk4Var.U, 1, false, lk4Var.H, 0);
                            GLES20.glDrawArrays(5, 0, 4);
                            lk4Var.b.eglSwapBuffers(lk4Var.c, lk4Var.e);
                            yn0 yn0Var = lk4Var.M;
                            if (yn0Var != null) {
                                yn0Var.a(lk4Var.I[0], lk4Var.a0, lk4Var.b0, lk4Var.H);
                                return;
                            }
                            return;
                        }
                        if (lk4Var.f0 == null || lk4Var.J) {
                            GLES20.glViewport(0, 0, lk4Var.Y, lk4Var.Z);
                            lk4Var.N.f();
                            lk4Var.N.d();
                            if (lk4Var.f0 == null) {
                                lk4Var.N.e();
                            }
                            lk4Var.N.c();
                            lk4Var.X = lk4Var.N.b();
                            lk4Var.g0 = true;
                        }
                        if (lk4Var.g0) {
                            GLES20.glViewport(0, 0, lk4Var.n, lk4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            int g = lk4Var.N.g(!lk4Var.X ? 1 : 0);
                            GLES20.glUseProgram(lk4Var.O);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(3553, g);
                            GLES20.glUniform1i(lk4Var.R, 0);
                            GLES20.glEnableVertexAttribArray(lk4Var.Q);
                            int i2 = lk4Var.Q;
                            FloatBuffer floatBuffer2 = lk4Var.c0;
                            if (floatBuffer2 == null) {
                                floatBuffer2 = lk4Var.N.a1;
                            }
                            GLES20.glVertexAttribPointer(i2, 2, 5126, false, 8, (Buffer) floatBuffer2);
                            GLES20.glEnableVertexAttribArray(lk4Var.P);
                            GLES20.glVertexAttribPointer(lk4Var.P, 2, 5126, false, 8, (Buffer) lk4Var.N.Z0);
                            GLES20.glDrawArrays(5, 0, 4);
                            lk4Var.b.eglSwapBuffers(lk4Var.c, lk4Var.e);
                            yn0 yn0Var2 = lk4Var.M;
                            if (yn0Var2 != null) {
                                yn0Var2.a(g, lk4Var.Y, lk4Var.Z, null);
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
                uce uceVar = lk4Var.f0;
                SurfaceTexture surfaceTexture = lk4Var.x;
                z9f z9fVar = (z9f) uceVar.b;
                if (z9fVar.a != null) {
                    z9fVar.a.x0(new Surface(surfaceTexture));
                    return;
                }
                return;
        }
    }
}
