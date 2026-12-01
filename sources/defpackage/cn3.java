package defpackage;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
public final class cn3 implements GLSurfaceView.Renderer {
    public long a;
    public boolean b;
    public int c;
    public final en3 d;

    public cn3(en3 en3Var) {
        this.d = en3Var;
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
                    public final cn3 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r3) {
                            case 0:
                                cn3 cn3Var = this.b;
                                cn3Var.d.d(i);
                                return;
                            default:
                                cn3 cn3Var2 = this.b;
                                int i2 = i;
                                en3 en3Var = cn3Var2.d;
                                if (en3Var.e && !en3Var.r && i2 == cn3Var2.d.H) {
                                    en3 en3Var2 = cn3Var2.d;
                                    en3Var2.s = true;
                                    Runnable runnable = en3Var2.w;
                                    en3Var2.w = null;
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
                xu4 xu4Var = this.d.a;
                long j = this.a;
                if (j == 0) {
                    min = 0.016666668f;
                } else {
                    min = Math.min(0.1f, ((float) (nanoTime - j)) / 1.0E9f);
                }
                xu4Var.G = min;
                this.a = nanoTime;
                en3 en3Var = this.d;
                en3Var.a.c.A = en3Var.x;
                this.d.a.onDrawFrame(gl10);
                int glGetError = GLES20.glGetError();
                if (glGetError == 0) {
                    if (!this.b) {
                        this.b = true;
                        final int i2 = this.c;
                        this.d.post(new Runnable(this) {
                            public final cn3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                switch (r3) {
                                    case 0:
                                        cn3 cn3Var = this.b;
                                        cn3Var.d.d(i2);
                                        return;
                                    default:
                                        cn3 cn3Var2 = this.b;
                                        int i22 = i2;
                                        en3 en3Var2 = cn3Var2.d;
                                        if (en3Var2.e && !en3Var2.r && i22 == cn3Var2.d.H) {
                                            en3 en3Var22 = cn3Var2.d;
                                            en3Var22.s = true;
                                            Runnable runnable = en3Var22.w;
                                            en3Var22.w = null;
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
                ae4.g(e, true);
                this.d.r = true;
                this.d.post(new ie3(this, (byte) 13));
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
        en3 en3Var = this.d;
        int i = en3Var.H + 1;
        en3Var.H = i;
        this.c = i;
        this.b = false;
        this.a = 0L;
        this.d.r = false;
        xu4 xu4Var = this.d.a;
        xu4Var.c = null;
        try {
            xu4Var.onSurfaceCreated(gl10, eGLConfig);
        } catch (RuntimeException e) {
            ae4.g(e, true);
            this.d.r = true;
            this.d.post(new ie3(this, (byte) 13));
        }
    }
}
