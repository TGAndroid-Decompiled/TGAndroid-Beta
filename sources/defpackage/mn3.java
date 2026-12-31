package defpackage;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
public final class mn3 implements GLSurfaceView.Renderer {
    public long a;
    public boolean b;
    public int c;
    public final on3 d;

    public mn3(on3 on3Var) {
        this.d = on3Var;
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
            if (!this.d.H) {
                this.d.H = true;
                final int i = this.d.I;
                this.d.post(new Runnable(this) {
                    public final mn3 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r3) {
                            case 0:
                                mn3 mn3Var = this.b;
                                mn3Var.d.d(i);
                                return;
                            default:
                                mn3 mn3Var2 = this.b;
                                int i2 = i;
                                on3 on3Var = mn3Var2.d;
                                if (on3Var.e && !on3Var.r && i2 == mn3Var2.d.K) {
                                    on3 on3Var2 = mn3Var2.d;
                                    on3Var2.s = true;
                                    Runnable runnable = on3Var2.w;
                                    on3Var2.w = null;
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
                lv4 lv4Var = this.d.a;
                long j = this.a;
                if (j == 0) {
                    min = 0.016666668f;
                } else {
                    min = Math.min(0.1f, ((float) (nanoTime - j)) / 1.0E9f);
                }
                lv4Var.G = min;
                this.a = nanoTime;
                on3 on3Var = this.d;
                on3Var.a.c.A = on3Var.x;
                this.d.a.onDrawFrame(gl10);
                int glGetError = GLES20.glGetError();
                if (glGetError == 0) {
                    if (!this.b) {
                        this.b = true;
                        final int i2 = this.c;
                        this.d.post(new Runnable(this) {
                            public final mn3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                switch (r3) {
                                    case 0:
                                        mn3 mn3Var = this.b;
                                        mn3Var.d.d(i2);
                                        return;
                                    default:
                                        mn3 mn3Var2 = this.b;
                                        int i22 = i2;
                                        on3 on3Var2 = mn3Var2.d;
                                        if (on3Var2.e && !on3Var2.r && i22 == mn3Var2.d.K) {
                                            on3 on3Var22 = mn3Var2.d;
                                            on3Var22.s = true;
                                            Runnable runnable = on3Var22.w;
                                            on3Var22.w = null;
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
                qe4.g(e, true);
                this.d.r = true;
                this.d.post(new qb3(this, (byte) 17));
            }
        }
    }

    @Override
    public final void onSurfaceChanged(GL10 gl10, int i, int i2) {
        this.b = false;
        this.c = this.d.K;
        if (!this.d.r) {
            this.d.a.onSurfaceChanged(gl10, i, i2);
        }
    }

    @Override
    public final void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        on3 on3Var = this.d;
        int i = on3Var.K + 1;
        on3Var.K = i;
        this.c = i;
        this.b = false;
        this.a = 0L;
        this.d.r = false;
        lv4 lv4Var = this.d.a;
        lv4Var.c = null;
        try {
            lv4Var.onSurfaceCreated(gl10, eGLConfig);
        } catch (RuntimeException e) {
            qe4.g(e, true);
            this.d.r = true;
            this.d.post(new qb3(this, (byte) 17));
        }
    }
}
