package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Looper;
import android.view.Surface;
import java.nio.Buffer;
import java.nio.FloatBuffer;
public final class ji4 implements Runnable {
    public final byte a;
    public final li4 b;

    public ji4(li4 li4Var, byte b) {
        this.a = b;
        this.b = li4Var;
    }

    @Override
    public final void run() {
        ni4 ni4Var;
        byte b = this.a;
        li4 li4Var = this.b;
        switch (b) {
            case 0:
                li4Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 1:
                if (li4Var.f) {
                    li4Var.a();
                    if (li4Var.y) {
                        li4Var.x.updateTexImage();
                        li4Var.x.getTransformMatrix(li4Var.E);
                        li4Var.d();
                        li4Var.y = false;
                        oi4 oi4Var = li4Var.K;
                        oi4Var.P0 = li4Var.E;
                        oi4Var.W0 = false;
                        li4Var.G = true;
                    }
                    if (li4Var.a0) {
                        if (li4Var.h && ((ni4Var = li4Var.K.f1) == null || ni4Var.l())) {
                            GLES20.glViewport(0, 0, li4Var.n, li4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            GLES20.glUseProgram(li4Var.P);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(36197, li4Var.F[0]);
                            GLES20.glUniform1i(li4Var.T, 0);
                            GLES20.glEnableVertexAttribArray(li4Var.S);
                            int i = li4Var.S;
                            FloatBuffer floatBuffer = li4Var.Z;
                            if (floatBuffer == null) {
                                floatBuffer = li4Var.K.a1;
                            }
                            GLES20.glVertexAttribPointer(i, 2, 5126, false, 8, (Buffer) floatBuffer);
                            GLES20.glEnableVertexAttribArray(li4Var.Q);
                            GLES20.glVertexAttribPointer(li4Var.Q, 2, 5126, false, 8, (Buffer) li4Var.K.b1);
                            GLES20.glUniformMatrix4fv(li4Var.R, 1, false, li4Var.E, 0);
                            GLES20.glDrawArrays(5, 0, 4);
                            li4Var.b.eglSwapBuffers(li4Var.c, li4Var.e);
                            vm0 vm0Var = li4Var.J;
                            if (vm0Var != null) {
                                vm0Var.a(li4Var.F[0], li4Var.X, li4Var.Y, li4Var.E);
                                return;
                            }
                            return;
                        }
                        if (li4Var.c0 == null || li4Var.G) {
                            GLES20.glViewport(0, 0, li4Var.V, li4Var.W);
                            li4Var.K.f();
                            li4Var.K.d();
                            if (li4Var.c0 == null) {
                                li4Var.K.e();
                            }
                            li4Var.K.c();
                            li4Var.U = li4Var.K.b();
                            li4Var.d0 = true;
                        }
                        if (li4Var.d0) {
                            GLES20.glViewport(0, 0, li4Var.n, li4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            int g = li4Var.K.g(!li4Var.U ? 1 : 0);
                            GLES20.glUseProgram(li4Var.L);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(3553, g);
                            GLES20.glUniform1i(li4Var.O, 0);
                            GLES20.glEnableVertexAttribArray(li4Var.N);
                            int i2 = li4Var.N;
                            FloatBuffer floatBuffer2 = li4Var.Z;
                            if (floatBuffer2 == null) {
                                floatBuffer2 = li4Var.K.a1;
                            }
                            GLES20.glVertexAttribPointer(i2, 2, 5126, false, 8, (Buffer) floatBuffer2);
                            GLES20.glEnableVertexAttribArray(li4Var.M);
                            GLES20.glVertexAttribPointer(li4Var.M, 2, 5126, false, 8, (Buffer) li4Var.K.Z0);
                            GLES20.glDrawArrays(5, 0, 4);
                            li4Var.b.eglSwapBuffers(li4Var.c, li4Var.e);
                            vm0 vm0Var2 = li4Var.J;
                            if (vm0Var2 != null) {
                                vm0Var2.a(g, li4Var.V, li4Var.W, null);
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
                dzb dzbVar = li4Var.c0;
                SurfaceTexture surfaceTexture = li4Var.x;
                kkc kkcVar = (kkc) dzbVar.b;
                if (kkcVar.a != null) {
                    kkcVar.a.x0(new Surface(surfaceTexture));
                    return;
                }
                return;
        }
    }
}
