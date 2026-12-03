package defpackage;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
public final class un3 implements GLSurfaceView.Renderer {
    public long a;
    public boolean b;
    public int c;
    public final wn3 d;

    public un3(wn3 wn3Var) {
        this.d = wn3Var;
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
                    public final un3 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r3) {
                            case 0:
                                un3 un3Var = this.b;
                                un3Var.d.d(i);
                                return;
                            default:
                                un3 un3Var2 = this.b;
                                int i2 = i;
                                wn3 wn3Var = un3Var2.d;
                                if (wn3Var.e && !wn3Var.r && i2 == un3Var2.d.H) {
                                    wn3 wn3Var2 = un3Var2.d;
                                    wn3Var2.s = true;
                                    Runnable runnable = wn3Var2.w;
                                    wn3Var2.w = null;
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
                pv4 pv4Var = this.d.a;
                long j = this.a;
                if (j == 0) {
                    min = 0.016666668f;
                } else {
                    min = Math.min(0.1f, ((float) (nanoTime - j)) / 1.0E9f);
                }
                pv4Var.G = min;
                this.a = nanoTime;
                wn3 wn3Var = this.d;
                wn3Var.a.c.A = wn3Var.x;
                this.d.a.onDrawFrame(gl10);
                int glGetError = GLES20.glGetError();
                if (glGetError == 0) {
                    if (!this.b) {
                        this.b = true;
                        final int i2 = this.c;
                        this.d.post(new Runnable(this) {
                            public final un3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                switch (r3) {
                                    case 0:
                                        un3 un3Var = this.b;
                                        un3Var.d.d(i2);
                                        return;
                                    default:
                                        un3 un3Var2 = this.b;
                                        int i22 = i2;
                                        wn3 wn3Var2 = un3Var2.d;
                                        if (wn3Var2.e && !wn3Var2.r && i22 == un3Var2.d.H) {
                                            wn3 wn3Var22 = un3Var2.d;
                                            wn3Var22.s = true;
                                            Runnable runnable = wn3Var22.w;
                                            wn3Var22.w = null;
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
                ue4.g(e, true);
                this.d.r = true;
                this.d.post(new bf3(this, (byte) 15));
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
        wn3 wn3Var = this.d;
        int i = wn3Var.H + 1;
        wn3Var.H = i;
        this.c = i;
        this.b = false;
        this.a = 0L;
        this.d.r = false;
        pv4 pv4Var = this.d.a;
        pv4Var.c = null;
        try {
            pv4Var.onSurfaceCreated(gl10, eGLConfig);
        } catch (RuntimeException e) {
            ue4.g(e, true);
            this.d.r = true;
            this.d.post(new bf3(this, (byte) 15));
        }
    }
}
