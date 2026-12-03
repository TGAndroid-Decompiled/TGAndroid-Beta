package defpackage;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
public final class vn3 implements GLSurfaceView.Renderer {
    public long a;
    public boolean b;
    public int c;
    public final xn3 d;

    public vn3(xn3 xn3Var) {
        this.d = xn3Var;
    }

    @Override
    public final void onDrawFrame(GL10 gl10) {
        float min;
        if (this.d.r) {
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(16384);
        } else if (!this.d.y) {
            GLES20.glBindFramebuffer(36160, 0);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(16384);
            if (!this.d.E) {
                this.d.E = true;
                final int i = this.d.F;
                this.d.post(new Runnable(this) {
                    public final vn3 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r3) {
                            case 0:
                                vn3 vn3Var = this.b;
                                vn3Var.d.d(i);
                                return;
                            default:
                                vn3 vn3Var2 = this.b;
                                int i2 = i;
                                xn3 xn3Var = vn3Var2.d;
                                if (xn3Var.e && !xn3Var.r && i2 == vn3Var2.d.H) {
                                    xn3 xn3Var2 = vn3Var2.d;
                                    xn3Var2.s = true;
                                    Runnable runnable = xn3Var2.w;
                                    xn3Var2.w = null;
                                    if (runnable != null) {
                                        runnable.run();
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
        } else {
            try {
                long nanoTime = System.nanoTime();
                rv4 rv4Var = this.d.a;
                long j = this.a;
                if (j == 0) {
                    min = 0.016666668f;
                } else {
                    min = Math.min(0.1f, ((float) (nanoTime - j)) / 1.0E9f);
                }
                rv4Var.G = min;
                this.a = nanoTime;
                xn3 xn3Var = this.d;
                xn3Var.a.c.A = xn3Var.x;
                this.d.a.onDrawFrame(gl10);
                int glGetError = GLES20.glGetError();
                if (glGetError == 0) {
                    if (!this.b) {
                        this.b = true;
                        final int i2 = this.c;
                        this.d.post(new Runnable(this) {
                            public final vn3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                switch (r3) {
                                    case 0:
                                        vn3 vn3Var = this.b;
                                        vn3Var.d.d(i2);
                                        return;
                                    default:
                                        vn3 vn3Var2 = this.b;
                                        int i22 = i2;
                                        xn3 xn3Var2 = vn3Var2.d;
                                        if (xn3Var2.e && !xn3Var2.r && i22 == vn3Var2.d.H) {
                                            xn3 xn3Var22 = vn3Var2.d;
                                            xn3Var22.s = true;
                                            Runnable runnable = xn3Var22.w;
                                            xn3Var22.w = null;
                                            if (runnable != null) {
                                                runnable.run();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                throw new IllegalStateException("Diamond GL error: " + glGetError);
            } catch (RuntimeException e) {
                ve4.g(e, true);
                this.d.r = true;
                this.d.post(new cf3(this, (byte) 15));
            }
        }
    }

    @Override
    public final void onSurfaceChanged(GL10 gl10, int i, int i2) {
        this.b = false;
        this.c = this.d.H;
        if (!this.d.r) {
            this.d.a.onSurfaceChanged(gl10, i, i2);
        }
    }

    @Override
    public final void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        xn3 xn3Var = this.d;
        int i = xn3Var.H + 1;
        xn3Var.H = i;
        this.c = i;
        this.b = false;
        this.a = 0L;
        this.d.r = false;
        rv4 rv4Var = this.d.a;
        rv4Var.c = null;
        try {
            rv4Var.onSurfaceCreated(gl10, eGLConfig);
        } catch (RuntimeException e) {
            ve4.g(e, true);
            this.d.r = true;
            this.d.post(new cf3(this, (byte) 15));
        }
    }
}
