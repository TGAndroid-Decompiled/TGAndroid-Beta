package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Looper;
import android.view.Surface;
import java.nio.Buffer;
import java.nio.FloatBuffer;
public final class kk4 implements Runnable {
    public final byte a;
    public final mk4 b;

    public kk4(mk4 mk4Var, byte b) {
        this.a = b;
        this.b = mk4Var;
    }

    @Override
    public final void run() {
        pk4 pk4Var;
        byte b = this.a;
        mk4 mk4Var = this.b;
        switch (b) {
            case 0:
                mk4Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 1:
                if (mk4Var.f) {
                    mk4Var.a();
                    if (mk4Var.y) {
                        mk4Var.x.updateTexImage();
                        mk4Var.x.getTransformMatrix(mk4Var.H);
                        mk4Var.d();
                        mk4Var.y = false;
                        qk4 qk4Var = mk4Var.N;
                        qk4Var.P0 = mk4Var.H;
                        qk4Var.W0 = false;
                        mk4Var.J = true;
                    }
                    if (mk4Var.d0) {
                        if (mk4Var.h && ((pk4Var = mk4Var.N.f1) == null || pk4Var.Z0())) {
                            GLES20.glViewport(0, 0, mk4Var.n, mk4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            GLES20.glUseProgram(mk4Var.S);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(36197, mk4Var.I[0]);
                            GLES20.glUniform1i(mk4Var.W, 0);
                            GLES20.glEnableVertexAttribArray(mk4Var.V);
                            int i = mk4Var.V;
                            FloatBuffer floatBuffer = mk4Var.c0;
                            if (floatBuffer == null) {
                                floatBuffer = mk4Var.N.a1;
                            }
                            GLES20.glVertexAttribPointer(i, 2, 5126, false, 8, (Buffer) floatBuffer);
                            GLES20.glEnableVertexAttribArray(mk4Var.T);
                            GLES20.glVertexAttribPointer(mk4Var.T, 2, 5126, false, 8, (Buffer) mk4Var.N.b1);
                            GLES20.glUniformMatrix4fv(mk4Var.U, 1, false, mk4Var.H, 0);
                            GLES20.glDrawArrays(5, 0, 4);
                            mk4Var.b.eglSwapBuffers(mk4Var.c, mk4Var.e);
                            yn0 yn0Var = mk4Var.M;
                            if (yn0Var != null) {
                                yn0Var.a(mk4Var.I[0], mk4Var.a0, mk4Var.b0, mk4Var.H);
                                return;
                            }
                            return;
                        }
                        if (mk4Var.f0 == null || mk4Var.J) {
                            GLES20.glViewport(0, 0, mk4Var.Y, mk4Var.Z);
                            mk4Var.N.f();
                            mk4Var.N.d();
                            if (mk4Var.f0 == null) {
                                mk4Var.N.e();
                            }
                            mk4Var.N.c();
                            mk4Var.X = mk4Var.N.b();
                            mk4Var.g0 = true;
                        }
                        if (mk4Var.g0) {
                            GLES20.glViewport(0, 0, mk4Var.n, mk4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            int g = mk4Var.N.g(!mk4Var.X ? 1 : 0);
                            GLES20.glUseProgram(mk4Var.O);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(3553, g);
                            GLES20.glUniform1i(mk4Var.R, 0);
                            GLES20.glEnableVertexAttribArray(mk4Var.Q);
                            int i2 = mk4Var.Q;
                            FloatBuffer floatBuffer2 = mk4Var.c0;
                            if (floatBuffer2 == null) {
                                floatBuffer2 = mk4Var.N.a1;
                            }
                            GLES20.glVertexAttribPointer(i2, 2, 5126, false, 8, (Buffer) floatBuffer2);
                            GLES20.glEnableVertexAttribArray(mk4Var.P);
                            GLES20.glVertexAttribPointer(mk4Var.P, 2, 5126, false, 8, (Buffer) mk4Var.N.Z0);
                            GLES20.glDrawArrays(5, 0, 4);
                            mk4Var.b.eglSwapBuffers(mk4Var.c, mk4Var.e);
                            yn0 yn0Var2 = mk4Var.M;
                            if (yn0Var2 != null) {
                                yn0Var2.a(g, mk4Var.Y, mk4Var.Z, null);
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
                tlb tlbVar = mk4Var.f0;
                SurfaceTexture surfaceTexture = mk4Var.x;
                udf udfVar = (udf) tlbVar.b;
                if (udfVar.a != null) {
                    udfVar.a.x0(new Surface(surfaceTexture));
                    return;
                }
                return;
        }
    }
}
