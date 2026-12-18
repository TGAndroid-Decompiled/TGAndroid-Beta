package defpackage;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
public final class er3 implements GLSurfaceView.Renderer {
    public long a;
    public boolean b;
    public int c;
    public final gr3 d;

    public er3(gr3 gr3Var) {
        this.d = gr3Var;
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
                    public final er3 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r3) {
                            case 0:
                                er3 er3Var = this.b;
                                er3Var.d.d(i);
                                return;
                            default:
                                er3 er3Var2 = this.b;
                                int i2 = i;
                                gr3 gr3Var = er3Var2.d;
                                if (gr3Var.e && !gr3Var.r && i2 == er3Var2.d.K) {
                                    gr3 gr3Var2 = er3Var2.d;
                                    gr3Var2.s = true;
                                    Runnable runnable = gr3Var2.w;
                                    gr3Var2.w = null;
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
                b15 b15Var = this.d.a;
                long j = this.a;
                if (j == 0) {
                    min = 0.016666668f;
                } else {
                    min = Math.min(0.1f, ((float) (nanoTime - j)) / 1.0E9f);
                }
                b15Var.G = min;
                this.a = nanoTime;
                gr3 gr3Var = this.d;
                gr3Var.a.c.A = gr3Var.x;
                this.d.a.onDrawFrame(gl10);
                int glGetError = GLES20.glGetError();
                if (glGetError == 0) {
                    if (!this.b) {
                        this.b = true;
                        final int i2 = this.c;
                        this.d.post(new Runnable(this) {
                            public final er3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                switch (r3) {
                                    case 0:
                                        er3 er3Var = this.b;
                                        er3Var.d.d(i2);
                                        return;
                                    default:
                                        er3 er3Var2 = this.b;
                                        int i22 = i2;
                                        gr3 gr3Var2 = er3Var2.d;
                                        if (gr3Var2.e && !gr3Var2.r && i22 == er3Var2.d.K) {
                                            gr3 gr3Var22 = er3Var2.d;
                                            gr3Var22.s = true;
                                            Runnable runnable = gr3Var22.w;
                                            gr3Var22.w = null;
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
                pj4.g(e, true);
                this.d.r = true;
                this.d.post(new pi3(this, (byte) 14));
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
        gr3 gr3Var = this.d;
        int i = gr3Var.K + 1;
        gr3Var.K = i;
        this.c = i;
        this.b = false;
        this.a = 0L;
        this.d.r = false;
        b15 b15Var = this.d.a;
        b15Var.c = null;
        try {
            b15Var.onSurfaceCreated(gl10, eGLConfig);
        } catch (RuntimeException e) {
            pj4.g(e, true);
            this.d.r = true;
            this.d.post(new pi3(this, (byte) 14));
        }
    }
}
