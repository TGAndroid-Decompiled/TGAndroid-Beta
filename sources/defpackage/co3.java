package defpackage;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
public final class co3 implements GLSurfaceView.Renderer {
    public long a;
    public boolean b;
    public int c;
    public final eo3 d;

    public co3(eo3 eo3Var) {
        this.d = eo3Var;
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
                    public final co3 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r3) {
                            case 0:
                                co3 co3Var = this.b;
                                co3Var.d.d(i);
                                return;
                            default:
                                co3 co3Var2 = this.b;
                                int i2 = i;
                                eo3 eo3Var = co3Var2.d;
                                if (eo3Var.e && !eo3Var.r && i2 == co3Var2.d.H) {
                                    eo3 eo3Var2 = co3Var2.d;
                                    eo3Var2.s = true;
                                    Runnable runnable = eo3Var2.w;
                                    eo3Var2.w = null;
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
                hw4 hw4Var = this.d.a;
                long j = this.a;
                if (j == 0) {
                    min = 0.016666668f;
                } else {
                    min = Math.min(0.1f, ((float) (nanoTime - j)) / 1.0E9f);
                }
                hw4Var.G = min;
                this.a = nanoTime;
                eo3 eo3Var = this.d;
                eo3Var.a.c.A = eo3Var.x;
                this.d.a.onDrawFrame(gl10);
                int glGetError = GLES20.glGetError();
                if (glGetError == 0) {
                    if (!this.b) {
                        this.b = true;
                        final int i2 = this.c;
                        this.d.post(new Runnable(this) {
                            public final co3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                switch (r3) {
                                    case 0:
                                        co3 co3Var = this.b;
                                        co3Var.d.d(i2);
                                        return;
                                    default:
                                        co3 co3Var2 = this.b;
                                        int i22 = i2;
                                        eo3 eo3Var2 = co3Var2.d;
                                        if (eo3Var2.e && !eo3Var2.r && i22 == co3Var2.d.H) {
                                            eo3 eo3Var22 = co3Var2.d;
                                            eo3Var22.s = true;
                                            Runnable runnable = eo3Var22.w;
                                            eo3Var22.w = null;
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
                lf4.g(e, true);
                this.d.r = true;
                this.d.post(new kf3(this, (byte) 15));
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
        eo3 eo3Var = this.d;
        int i = eo3Var.H + 1;
        eo3Var.H = i;
        this.c = i;
        this.b = false;
        this.a = 0L;
        this.d.r = false;
        hw4 hw4Var = this.d.a;
        hw4Var.c = null;
        try {
            hw4Var.onSurfaceCreated(gl10, eGLConfig);
        } catch (RuntimeException e) {
            lf4.g(e, true);
            this.d.r = true;
            this.d.post(new kf3(this, (byte) 15));
        }
    }
}
