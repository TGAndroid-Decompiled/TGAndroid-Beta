package defpackage;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
public final class jm3 implements GLSurfaceView.Renderer {
    public long a;
    public boolean b;
    public int c;
    public final lm3 d;

    public jm3(lm3 lm3Var) {
        this.d = lm3Var;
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
                    public final jm3 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r3) {
                            case 0:
                                jm3 jm3Var = this.b;
                                jm3Var.d.d(i);
                                return;
                            default:
                                jm3 jm3Var2 = this.b;
                                int i2 = i;
                                lm3 lm3Var = jm3Var2.d;
                                if (lm3Var.e && !lm3Var.r && i2 == jm3Var2.d.H) {
                                    lm3 lm3Var2 = jm3Var2.d;
                                    lm3Var2.s = true;
                                    Runnable runnable = lm3Var2.w;
                                    lm3Var2.w = null;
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
                au4 au4Var = this.d.a;
                long j = this.a;
                if (j == 0) {
                    min = 0.016666668f;
                } else {
                    min = Math.min(0.1f, ((float) (nanoTime - j)) / 1.0E9f);
                }
                au4Var.G = min;
                this.a = nanoTime;
                lm3 lm3Var = this.d;
                lm3Var.a.c.A = lm3Var.x;
                this.d.a.onDrawFrame(gl10);
                int glGetError = GLES20.glGetError();
                if (glGetError == 0) {
                    if (!this.b) {
                        this.b = true;
                        final int i2 = this.c;
                        this.d.post(new Runnable(this) {
                            public final jm3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                switch (r3) {
                                    case 0:
                                        jm3 jm3Var = this.b;
                                        jm3Var.d.d(i2);
                                        return;
                                    default:
                                        jm3 jm3Var2 = this.b;
                                        int i22 = i2;
                                        lm3 lm3Var2 = jm3Var2.d;
                                        if (lm3Var2.e && !lm3Var2.r && i22 == jm3Var2.d.H) {
                                            lm3 lm3Var22 = jm3Var2.d;
                                            lm3Var22.s = true;
                                            Runnable runnable = lm3Var22.w;
                                            lm3Var22.w = null;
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
                ed4.g(e, true);
                this.d.r = true;
                this.d.post(new lh3(this, (byte) 13));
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
        lm3 lm3Var = this.d;
        int i = lm3Var.H + 1;
        lm3Var.H = i;
        this.c = i;
        this.b = false;
        this.a = 0L;
        this.d.r = false;
        au4 au4Var = this.d.a;
        au4Var.c = null;
        try {
            au4Var.onSurfaceCreated(gl10, eGLConfig);
        } catch (RuntimeException e) {
            ed4.g(e, true);
            this.d.r = true;
            this.d.post(new lh3(this, (byte) 13));
        }
    }
}
