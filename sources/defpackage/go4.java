package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Looper;
import android.view.Surface;
import java.nio.Buffer;
import java.nio.FloatBuffer;
public final class go4 implements Runnable {
    public final byte a;
    public final io4 b;

    public go4(io4 io4Var, byte b) {
        this.a = b;
        this.b = io4Var;
    }

    @Override
    public final void run() {
        lo4 lo4Var;
        byte b = this.a;
        io4 io4Var = this.b;
        switch (b) {
            case 0:
                io4Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 1:
                if (io4Var.f) {
                    io4Var.a();
                    if (io4Var.y) {
                        io4Var.x.updateTexImage();
                        io4Var.x.getTransformMatrix(io4Var.H);
                        io4Var.d();
                        io4Var.y = false;
                        no4 no4Var = io4Var.N;
                        no4Var.P0 = io4Var.H;
                        no4Var.W0 = false;
                        io4Var.J = true;
                    }
                    if (io4Var.d0) {
                        if (io4Var.h && ((lo4Var = io4Var.N.f1) == null || lo4Var.x0())) {
                            GLES20.glViewport(0, 0, io4Var.n, io4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            GLES20.glUseProgram(io4Var.S);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(36197, io4Var.I[0]);
                            GLES20.glUniform1i(io4Var.W, 0);
                            GLES20.glEnableVertexAttribArray(io4Var.V);
                            int i = io4Var.V;
                            FloatBuffer floatBuffer = io4Var.c0;
                            if (floatBuffer == null) {
                                floatBuffer = io4Var.N.a1;
                            }
                            GLES20.glVertexAttribPointer(i, 2, 5126, false, 8, (Buffer) floatBuffer);
                            GLES20.glEnableVertexAttribArray(io4Var.T);
                            GLES20.glVertexAttribPointer(io4Var.T, 2, 5126, false, 8, (Buffer) io4Var.N.b1);
                            GLES20.glUniformMatrix4fv(io4Var.U, 1, false, io4Var.H, 0);
                            GLES20.glDrawArrays(5, 0, 4);
                            io4Var.b.eglSwapBuffers(io4Var.c, io4Var.e);
                            xo0 xo0Var = io4Var.M;
                            if (xo0Var != null) {
                                xo0Var.a(io4Var.I[0], io4Var.a0, io4Var.b0, io4Var.H);
                                return;
                            }
                            return;
                        }
                        if (io4Var.f0 == null || io4Var.J) {
                            GLES20.glViewport(0, 0, io4Var.Y, io4Var.Z);
                            io4Var.N.f();
                            io4Var.N.d();
                            if (io4Var.f0 == null) {
                                io4Var.N.e();
                            }
                            io4Var.N.c();
                            io4Var.X = io4Var.N.b();
                            io4Var.g0 = true;
                        }
                        if (io4Var.g0) {
                            GLES20.glViewport(0, 0, io4Var.n, io4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            int g = io4Var.N.g(!io4Var.X ? 1 : 0);
                            GLES20.glUseProgram(io4Var.O);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(3553, g);
                            GLES20.glUniform1i(io4Var.R, 0);
                            GLES20.glEnableVertexAttribArray(io4Var.Q);
                            int i2 = io4Var.Q;
                            FloatBuffer floatBuffer2 = io4Var.c0;
                            if (floatBuffer2 == null) {
                                floatBuffer2 = io4Var.N.a1;
                            }
                            GLES20.glVertexAttribPointer(i2, 2, 5126, false, 8, (Buffer) floatBuffer2);
                            GLES20.glEnableVertexAttribArray(io4Var.P);
                            GLES20.glVertexAttribPointer(io4Var.P, 2, 5126, false, 8, (Buffer) io4Var.N.Z0);
                            GLES20.glDrawArrays(5, 0, 4);
                            io4Var.b.eglSwapBuffers(io4Var.c, io4Var.e);
                            xo0 xo0Var2 = io4Var.M;
                            if (xo0Var2 != null) {
                                xo0Var2.a(g, io4Var.Y, io4Var.Z, null);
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
                p0c p0cVar = io4Var.f0;
                SurfaceTexture surfaceTexture = io4Var.x;
                xyc xycVar = (xyc) p0cVar.b;
                if (xycVar.a != null) {
                    xycVar.a.x0(new Surface(surfaceTexture));
                    return;
                }
                return;
        }
    }
}
