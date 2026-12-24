package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Looper;
import android.view.Surface;
import java.nio.Buffer;
import java.nio.FloatBuffer;
public final class io4 implements Runnable {
    public final byte a;
    public final ko4 b;

    public io4(ko4 ko4Var, byte b) {
        this.a = b;
        this.b = ko4Var;
    }

    @Override
    public final void run() {
        no4 no4Var;
        byte b = this.a;
        ko4 ko4Var = this.b;
        switch (b) {
            case 0:
                ko4Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 1:
                if (ko4Var.f) {
                    ko4Var.a();
                    if (ko4Var.y) {
                        ko4Var.x.updateTexImage();
                        ko4Var.x.getTransformMatrix(ko4Var.H);
                        ko4Var.d();
                        ko4Var.y = false;
                        po4 po4Var = ko4Var.N;
                        po4Var.P0 = ko4Var.H;
                        po4Var.W0 = false;
                        ko4Var.J = true;
                    }
                    if (ko4Var.d0) {
                        if (ko4Var.h && ((no4Var = ko4Var.N.f1) == null || no4Var.z0())) {
                            GLES20.glViewport(0, 0, ko4Var.n, ko4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            GLES20.glUseProgram(ko4Var.S);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(36197, ko4Var.I[0]);
                            GLES20.glUniform1i(ko4Var.W, 0);
                            GLES20.glEnableVertexAttribArray(ko4Var.V);
                            int i = ko4Var.V;
                            FloatBuffer floatBuffer = ko4Var.c0;
                            if (floatBuffer == null) {
                                floatBuffer = ko4Var.N.a1;
                            }
                            GLES20.glVertexAttribPointer(i, 2, 5126, false, 8, (Buffer) floatBuffer);
                            GLES20.glEnableVertexAttribArray(ko4Var.T);
                            GLES20.glVertexAttribPointer(ko4Var.T, 2, 5126, false, 8, (Buffer) ko4Var.N.b1);
                            GLES20.glUniformMatrix4fv(ko4Var.U, 1, false, ko4Var.H, 0);
                            GLES20.glDrawArrays(5, 0, 4);
                            ko4Var.b.eglSwapBuffers(ko4Var.c, ko4Var.e);
                            yo0 yo0Var = ko4Var.M;
                            if (yo0Var != null) {
                                yo0Var.a(ko4Var.I[0], ko4Var.a0, ko4Var.b0, ko4Var.H);
                                return;
                            }
                            return;
                        }
                        if (ko4Var.f0 == null || ko4Var.J) {
                            GLES20.glViewport(0, 0, ko4Var.Y, ko4Var.Z);
                            ko4Var.N.f();
                            ko4Var.N.d();
                            if (ko4Var.f0 == null) {
                                ko4Var.N.e();
                            }
                            ko4Var.N.c();
                            ko4Var.X = ko4Var.N.b();
                            ko4Var.g0 = true;
                        }
                        if (ko4Var.g0) {
                            GLES20.glViewport(0, 0, ko4Var.n, ko4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            int g = ko4Var.N.g(!ko4Var.X ? 1 : 0);
                            GLES20.glUseProgram(ko4Var.O);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(3553, g);
                            GLES20.glUniform1i(ko4Var.R, 0);
                            GLES20.glEnableVertexAttribArray(ko4Var.Q);
                            int i2 = ko4Var.Q;
                            FloatBuffer floatBuffer2 = ko4Var.c0;
                            if (floatBuffer2 == null) {
                                floatBuffer2 = ko4Var.N.a1;
                            }
                            GLES20.glVertexAttribPointer(i2, 2, 5126, false, 8, (Buffer) floatBuffer2);
                            GLES20.glEnableVertexAttribArray(ko4Var.P);
                            GLES20.glVertexAttribPointer(ko4Var.P, 2, 5126, false, 8, (Buffer) ko4Var.N.Z0);
                            GLES20.glDrawArrays(5, 0, 4);
                            ko4Var.b.eglSwapBuffers(ko4Var.c, ko4Var.e);
                            yo0 yo0Var2 = ko4Var.M;
                            if (yo0Var2 != null) {
                                yo0Var2.a(g, ko4Var.Y, ko4Var.Z, null);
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
                jzb jzbVar = ko4Var.f0;
                SurfaceTexture surfaceTexture = ko4Var.x;
                j0d j0dVar = (j0d) jzbVar.b;
                if (j0dVar.a != null) {
                    j0dVar.a.x0(new Surface(surfaceTexture));
                    return;
                }
                return;
        }
    }
}
