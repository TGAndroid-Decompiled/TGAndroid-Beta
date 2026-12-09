package defpackage;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
public final class do3 implements GLSurfaceView.Renderer {
    public long a;
    public boolean b;
    public int c;
    public final fo3 d;

    public do3(fo3 fo3Var) {
        this.d = fo3Var;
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
                    public final do3 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r3) {
                            case 0:
                                do3 do3Var = this.b;
                                do3Var.d.d(i);
                                return;
                            default:
                                do3 do3Var2 = this.b;
                                int i2 = i;
                                fo3 fo3Var = do3Var2.d;
                                if (fo3Var.e && !fo3Var.r && i2 == do3Var2.d.H) {
                                    fo3 fo3Var2 = do3Var2.d;
                                    fo3Var2.s = true;
                                    Runnable runnable = fo3Var2.w;
                                    fo3Var2.w = null;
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
                jw4 jw4Var = this.d.a;
                long j = this.a;
                if (j == 0) {
                    min = 0.016666668f;
                } else {
                    min = Math.min(0.1f, ((float) (nanoTime - j)) / 1.0E9f);
                }
                jw4Var.G = min;
                this.a = nanoTime;
                fo3 fo3Var = this.d;
                fo3Var.a.c.A = fo3Var.x;
                this.d.a.onDrawFrame(gl10);
                int glGetError = GLES20.glGetError();
                if (glGetError == 0) {
                    if (!this.b) {
                        this.b = true;
                        final int i2 = this.c;
                        this.d.post(new Runnable(this) {
                            public final do3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                switch (r3) {
                                    case 0:
                                        do3 do3Var = this.b;
                                        do3Var.d.d(i2);
                                        return;
                                    default:
                                        do3 do3Var2 = this.b;
                                        int i22 = i2;
                                        fo3 fo3Var2 = do3Var2.d;
                                        if (fo3Var2.e && !fo3Var2.r && i22 == do3Var2.d.H) {
                                            fo3 fo3Var22 = do3Var2.d;
                                            fo3Var22.s = true;
                                            Runnable runnable = fo3Var22.w;
                                            fo3Var22.w = null;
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
                mf4.g(e, true);
                this.d.r = true;
                this.d.post(new ed3(this, (byte) 17));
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
        fo3 fo3Var = this.d;
        int i = fo3Var.H + 1;
        fo3Var.H = i;
        this.c = i;
        this.b = false;
        this.a = 0L;
        this.d.r = false;
        jw4 jw4Var = this.d.a;
        jw4Var.c = null;
        try {
            jw4Var.onSurfaceCreated(gl10, eGLConfig);
        } catch (RuntimeException e) {
            mf4.g(e, true);
            this.d.r = true;
            this.d.post(new ed3(this, (byte) 17));
        }
    }
}
