package defpackage;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
public final class hm3 implements GLSurfaceView.Renderer {
    public long a;
    public boolean b;
    public int c;
    public final jm3 d;

    public hm3(jm3 jm3Var) {
        this.d = jm3Var;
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
                    public final hm3 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r3) {
                            case 0:
                                hm3 hm3Var = this.b;
                                hm3Var.d.d(i);
                                return;
                            default:
                                hm3 hm3Var2 = this.b;
                                int i2 = i;
                                jm3 jm3Var = hm3Var2.d;
                                if (jm3Var.e && !jm3Var.r && i2 == hm3Var2.d.H) {
                                    jm3 jm3Var2 = hm3Var2.d;
                                    jm3Var2.s = true;
                                    Runnable runnable = jm3Var2.w;
                                    jm3Var2.w = null;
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
                vt4 vt4Var = this.d.a;
                long j = this.a;
                if (j == 0) {
                    min = 0.016666668f;
                } else {
                    min = Math.min(0.1f, ((float) (nanoTime - j)) / 1.0E9f);
                }
                vt4Var.G = min;
                this.a = nanoTime;
                jm3 jm3Var = this.d;
                jm3Var.a.c.A = jm3Var.x;
                this.d.a.onDrawFrame(gl10);
                int glGetError = GLES20.glGetError();
                if (glGetError == 0) {
                    if (!this.b) {
                        this.b = true;
                        final int i2 = this.c;
                        this.d.post(new Runnable(this) {
                            public final hm3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                switch (r3) {
                                    case 0:
                                        hm3 hm3Var = this.b;
                                        hm3Var.d.d(i2);
                                        return;
                                    default:
                                        hm3 hm3Var2 = this.b;
                                        int i22 = i2;
                                        jm3 jm3Var2 = hm3Var2.d;
                                        if (jm3Var2.e && !jm3Var2.r && i22 == hm3Var2.d.H) {
                                            jm3 jm3Var22 = hm3Var2.d;
                                            jm3Var22.s = true;
                                            Runnable runnable = jm3Var22.w;
                                            jm3Var22.w = null;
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
                yc4.g(e, true);
                this.d.r = true;
                this.d.post(new ih3(this, (byte) 13));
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
        jm3 jm3Var = this.d;
        int i = jm3Var.H + 1;
        jm3Var.H = i;
        this.c = i;
        this.b = false;
        this.a = 0L;
        this.d.r = false;
        vt4 vt4Var = this.d.a;
        vt4Var.c = null;
        try {
            vt4Var.onSurfaceCreated(gl10, eGLConfig);
        } catch (RuntimeException e) {
            yc4.g(e, true);
            this.d.r = true;
            this.d.post(new ih3(this, (byte) 13));
        }
    }
}
