package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Looper;
import android.view.Surface;
import java.nio.Buffer;
import java.nio.FloatBuffer;
public final class mg4 implements Runnable {
    public final byte a;
    public final og4 b;

    public mg4(og4 og4Var, byte b) {
        this.a = b;
        this.b = og4Var;
    }

    @Override
    public final void run() {
        qg4 qg4Var;
        byte b = this.a;
        og4 og4Var = this.b;
        switch (b) {
            case 0:
                og4Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 1:
                if (og4Var.f) {
                    og4Var.a();
                    if (og4Var.y) {
                        og4Var.x.updateTexImage();
                        og4Var.x.getTransformMatrix(og4Var.E);
                        og4Var.d();
                        og4Var.y = false;
                        rg4 rg4Var = og4Var.K;
                        rg4Var.P0 = og4Var.E;
                        rg4Var.W0 = false;
                        og4Var.G = true;
                    }
                    if (og4Var.a0) {
                        if (og4Var.h && ((qg4Var = og4Var.K.f1) == null || qg4Var.i())) {
                            GLES20.glViewport(0, 0, og4Var.n, og4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            GLES20.glUseProgram(og4Var.P);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(36197, og4Var.F[0]);
                            GLES20.glUniform1i(og4Var.T, 0);
                            GLES20.glEnableVertexAttribArray(og4Var.S);
                            int i = og4Var.S;
                            FloatBuffer floatBuffer = og4Var.Z;
                            if (floatBuffer == null) {
                                floatBuffer = og4Var.K.a1;
                            }
                            GLES20.glVertexAttribPointer(i, 2, 5126, false, 8, (Buffer) floatBuffer);
                            GLES20.glEnableVertexAttribArray(og4Var.Q);
                            GLES20.glVertexAttribPointer(og4Var.Q, 2, 5126, false, 8, (Buffer) og4Var.K.b1);
                            GLES20.glUniformMatrix4fv(og4Var.R, 1, false, og4Var.E, 0);
                            GLES20.glDrawArrays(5, 0, 4);
                            og4Var.b.eglSwapBuffers(og4Var.c, og4Var.e);
                            yl0 yl0Var = og4Var.J;
                            if (yl0Var != null) {
                                yl0Var.a(og4Var.F[0], og4Var.X, og4Var.Y, og4Var.E);
                                return;
                            }
                            return;
                        }
                        if (og4Var.c0 == null || og4Var.G) {
                            GLES20.glViewport(0, 0, og4Var.V, og4Var.W);
                            og4Var.K.f();
                            og4Var.K.d();
                            if (og4Var.c0 == null) {
                                og4Var.K.e();
                            }
                            og4Var.K.c();
                            og4Var.U = og4Var.K.b();
                            og4Var.d0 = true;
                        }
                        if (og4Var.d0) {
                            GLES20.glViewport(0, 0, og4Var.n, og4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            int g = og4Var.K.g(!og4Var.U ? 1 : 0);
                            GLES20.glUseProgram(og4Var.L);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(3553, g);
                            GLES20.glUniform1i(og4Var.O, 0);
                            GLES20.glEnableVertexAttribArray(og4Var.N);
                            int i2 = og4Var.N;
                            FloatBuffer floatBuffer2 = og4Var.Z;
                            if (floatBuffer2 == null) {
                                floatBuffer2 = og4Var.K.a1;
                            }
                            GLES20.glVertexAttribPointer(i2, 2, 5126, false, 8, (Buffer) floatBuffer2);
                            GLES20.glEnableVertexAttribArray(og4Var.M);
                            GLES20.glVertexAttribPointer(og4Var.M, 2, 5126, false, 8, (Buffer) og4Var.K.Z0);
                            GLES20.glDrawArrays(5, 0, 4);
                            og4Var.b.eglSwapBuffers(og4Var.c, og4Var.e);
                            yl0 yl0Var2 = og4Var.J;
                            if (yl0Var2 != null) {
                                yl0Var2.a(g, og4Var.V, og4Var.W, null);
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
                lvb lvbVar = og4Var.c0;
                SurfaceTexture surfaceTexture = og4Var.x;
                bhc bhcVar = (bhc) lvbVar.b;
                if (bhcVar.a != null) {
                    bhcVar.a.x0(new Surface(surfaceTexture));
                    return;
                }
                return;
        }
    }
}
