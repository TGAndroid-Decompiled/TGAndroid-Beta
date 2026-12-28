package defpackage;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
public final class bp3 implements GLSurfaceView.Renderer {
    public long a;
    public boolean b;
    public int c;
    public final dp3 d;

    public bp3(dp3 dp3Var) {
        this.d = dp3Var;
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
                    public final bp3 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r3) {
                            case 0:
                                bp3 bp3Var = this.b;
                                bp3Var.d.d(i);
                                return;
                            default:
                                bp3 bp3Var2 = this.b;
                                int i2 = i;
                                dp3 dp3Var = bp3Var2.d;
                                if (dp3Var.e && !dp3Var.r && i2 == bp3Var2.d.K) {
                                    dp3 dp3Var2 = bp3Var2.d;
                                    dp3Var2.s = true;
                                    Runnable runnable = dp3Var2.w;
                                    dp3Var2.w = null;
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
                ay4 ay4Var = this.d.a;
                long j = this.a;
                if (j == 0) {
                    min = 0.016666668f;
                } else {
                    min = Math.min(0.1f, ((float) (nanoTime - j)) / 1.0E9f);
                }
                ay4Var.G = min;
                this.a = nanoTime;
                dp3 dp3Var = this.d;
                dp3Var.a.c.A = dp3Var.x;
                this.d.a.onDrawFrame(gl10);
                int glGetError = GLES20.glGetError();
                if (glGetError == 0) {
                    if (!this.b) {
                        this.b = true;
                        final int i2 = this.c;
                        this.d.post(new Runnable(this) {
                            public final bp3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                switch (r3) {
                                    case 0:
                                        bp3 bp3Var = this.b;
                                        bp3Var.d.d(i2);
                                        return;
                                    default:
                                        bp3 bp3Var2 = this.b;
                                        int i22 = i2;
                                        dp3 dp3Var2 = bp3Var2.d;
                                        if (dp3Var2.e && !dp3Var2.r && i22 == bp3Var2.d.K) {
                                            dp3 dp3Var22 = bp3Var2.d;
                                            dp3Var22.s = true;
                                            Runnable runnable = dp3Var22.w;
                                            dp3Var22.w = null;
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
                tg4.g(e, true);
                this.d.r = true;
                this.d.post(new ed3(this, (byte) 19));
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
        dp3 dp3Var = this.d;
        int i = dp3Var.K + 1;
        dp3Var.K = i;
        this.c = i;
        this.b = false;
        this.a = 0L;
        this.d.r = false;
        ay4 ay4Var = this.d.a;
        ay4Var.c = null;
        try {
            ay4Var.onSurfaceCreated(gl10, eGLConfig);
        } catch (RuntimeException e) {
            tg4.g(e, true);
            this.d.r = true;
            this.d.post(new ed3(this, (byte) 19));
        }
    }
}
