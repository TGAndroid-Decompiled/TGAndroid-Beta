package defpackage;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
public final class is3 implements GLSurfaceView.Renderer {
    public long a;
    public boolean b;
    public int c;
    public final ks3 d;

    public is3(ks3 ks3Var) {
        this.d = ks3Var;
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
                    public final is3 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r3) {
                            case 0:
                                is3 is3Var = this.b;
                                is3Var.d.d(i);
                                return;
                            default:
                                is3 is3Var2 = this.b;
                                int i2 = i;
                                ks3 ks3Var = is3Var2.d;
                                if (ks3Var.e && !ks3Var.r && i2 == is3Var2.d.K) {
                                    ks3 ks3Var2 = is3Var2.d;
                                    ks3Var2.s = true;
                                    Runnable runnable = ks3Var2.w;
                                    ks3Var2.w = null;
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
                g25 g25Var = this.d.a;
                long j = this.a;
                if (j == 0) {
                    min = 0.016666668f;
                } else {
                    min = Math.min(0.1f, ((float) (nanoTime - j)) / 1.0E9f);
                }
                g25Var.G = min;
                this.a = nanoTime;
                ks3 ks3Var = this.d;
                ks3Var.a.c.A = ks3Var.x;
                this.d.a.onDrawFrame(gl10);
                int glGetError = GLES20.glGetError();
                if (glGetError == 0) {
                    if (!this.b) {
                        this.b = true;
                        final int i2 = this.c;
                        this.d.post(new Runnable(this) {
                            public final is3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                switch (r3) {
                                    case 0:
                                        is3 is3Var = this.b;
                                        is3Var.d.d(i2);
                                        return;
                                    default:
                                        is3 is3Var2 = this.b;
                                        int i22 = i2;
                                        ks3 ks3Var2 = is3Var2.d;
                                        if (ks3Var2.e && !ks3Var2.r && i22 == is3Var2.d.K) {
                                            ks3 ks3Var22 = is3Var2.d;
                                            ks3Var22.s = true;
                                            Runnable runnable = ks3Var22.w;
                                            ks3Var22.w = null;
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
                tk4.g(e, true);
                this.d.r = true;
                this.d.post(new kg3(this, (byte) 18));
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
        ks3 ks3Var = this.d;
        int i = ks3Var.K + 1;
        ks3Var.K = i;
        this.c = i;
        this.b = false;
        this.a = 0L;
        this.d.r = false;
        g25 g25Var = this.d.a;
        g25Var.c = null;
        try {
            g25Var.onSurfaceCreated(gl10, eGLConfig);
        } catch (RuntimeException e) {
            tk4.g(e, true);
            this.d.r = true;
            this.d.post(new kg3(this, (byte) 18));
        }
    }
}
