package defpackage;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
public final class cp3 implements GLSurfaceView.Renderer {
    public long a;
    public boolean b;
    public int c;
    public final ep3 d;

    public cp3(ep3 ep3Var) {
        this.d = ep3Var;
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
                    public final cp3 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r3) {
                            case 0:
                                cp3 cp3Var = this.b;
                                cp3Var.d.d(i);
                                return;
                            default:
                                cp3 cp3Var2 = this.b;
                                int i2 = i;
                                ep3 ep3Var = cp3Var2.d;
                                if (ep3Var.e && !ep3Var.r && i2 == cp3Var2.d.K) {
                                    ep3 ep3Var2 = cp3Var2.d;
                                    ep3Var2.s = true;
                                    Runnable runnable = ep3Var2.w;
                                    ep3Var2.w = null;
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
                by4 by4Var = this.d.a;
                long j = this.a;
                if (j == 0) {
                    min = 0.016666668f;
                } else {
                    min = Math.min(0.1f, ((float) (nanoTime - j)) / 1.0E9f);
                }
                by4Var.G = min;
                this.a = nanoTime;
                ep3 ep3Var = this.d;
                ep3Var.a.c.A = ep3Var.x;
                this.d.a.onDrawFrame(gl10);
                int glGetError = GLES20.glGetError();
                if (glGetError == 0) {
                    if (!this.b) {
                        this.b = true;
                        final int i2 = this.c;
                        this.d.post(new Runnable(this) {
                            public final cp3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                switch (r3) {
                                    case 0:
                                        cp3 cp3Var = this.b;
                                        cp3Var.d.d(i2);
                                        return;
                                    default:
                                        cp3 cp3Var2 = this.b;
                                        int i22 = i2;
                                        ep3 ep3Var2 = cp3Var2.d;
                                        if (ep3Var2.e && !ep3Var2.r && i22 == cp3Var2.d.K) {
                                            ep3 ep3Var22 = cp3Var2.d;
                                            ep3Var22.s = true;
                                            Runnable runnable = ep3Var22.w;
                                            ep3Var22.w = null;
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
                ug4.g(e, true);
                this.d.r = true;
                this.d.post(new fd3(this, (byte) 19));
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
        ep3 ep3Var = this.d;
        int i = ep3Var.K + 1;
        ep3Var.K = i;
        this.c = i;
        this.b = false;
        this.a = 0L;
        this.d.r = false;
        by4 by4Var = this.d.a;
        by4Var.c = null;
        try {
            by4Var.onSurfaceCreated(gl10, eGLConfig);
        } catch (RuntimeException e) {
            ug4.g(e, true);
            this.d.r = true;
            this.d.post(new fd3(this, (byte) 19));
        }
    }
}
