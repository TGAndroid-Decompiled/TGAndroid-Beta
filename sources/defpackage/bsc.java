package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class bsc extends TextureView implements TextureView.SurfaceTextureListener {
    public ctc a;
    public oj4 b;
    public final yg9 c;
    public int d;
    public int e;
    public gkb f;
    public asc h;
    public int n;
    public int r;
    public an0 s;

    public bsc(ctc ctcVar, Context context) {
        super(context);
        this.c = new Object();
        this.a = ctcVar;
        setSurfaceTextureListener(this);
    }

    public final void a(float f, float f2, float f3, float f4) {
        yg9 yg9Var = this.c;
        yg9Var.a = f;
        yg9Var.b = f2;
        yg9Var.c = f3;
        yg9Var.d = f4;
    }

    public Bitmap getUiBlurBitmap() {
        fn0 fn0Var;
        oj4 oj4Var = this.b;
        if (oj4Var == null || (fn0Var = oj4Var.J) == null) {
            return null;
        }
        synchronized (fn0Var.n) {
            if (!fn0Var.q) {
                return null;
            }
            return fn0Var.p;
        }
    }

    public int getVideoHeight() {
        return this.e;
    }

    public int getVideoWidth() {
        return this.d;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        int i3;
        if (this.b == null && surfaceTexture != null && this.a != null) {
            oj4 oj4Var = new oj4(surfaceTexture, new ztb(this, (byte) 17), this.f, this.s, i, i2);
            this.b = oj4Var;
            oj4Var.f(this.n, this.r);
            oj4 oj4Var2 = this.b;
            an0 an0Var = this.s;
            fn0 fn0Var = oj4Var2.J;
            if (fn0Var != null) {
                an0 an0Var2 = fn0Var.t;
                if (an0Var2 != null && an0Var2.m != null) {
                    an0Var2.m = null;
                }
                fn0Var.t = an0Var;
                if (an0Var != null && an0Var.m != fn0Var) {
                    an0Var.m = fn0Var;
                    an0Var.d();
                }
            }
            int i4 = this.d;
            if (i4 != 0 && (i3 = this.e) != 0) {
                oj4 oj4Var3 = this.b;
                oj4Var3.getClass();
                oj4Var3.postRunnable(new lj4(oj4Var3, i4, i3, (byte) 0));
            }
            this.b.b(true, true, false);
            asc ascVar = this.h;
            if (ascVar != null) {
                ascVar.a(this.b);
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        oj4 oj4Var = this.b;
        if (oj4Var != null) {
            oj4Var.postRunnable(new mj4(oj4Var, (byte) 0));
            this.b = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        oj4 oj4Var = this.b;
        if (oj4Var != null) {
            oj4Var.postRunnable(new lj4(oj4Var, i, i2, (byte) 1));
            this.b.b(false, true, false);
            this.b.postRunnable(new eyb(this, (byte) 29));
        }
    }

    public void setDelegate(asc ascVar) {
        this.h = ascVar;
        oj4 oj4Var = this.b;
        if (oj4Var != null) {
            if (ascVar == null) {
                oj4Var.c(null);
            } else {
                ascVar.a(oj4Var);
            }
        }
    }

    public void setHDRInfo(gkb gkbVar) {
        this.f = gkbVar;
        oj4 oj4Var = this.b;
        if (oj4Var != null) {
            oj4Var.postRunnable(new pi4(oj4Var, gkbVar, (byte) 1));
        }
    }

    @Override
    public void setTransform(Matrix matrix) {
        super.setTransform(matrix);
        oj4 oj4Var = this.b;
        if (oj4Var != null) {
            int width = getWidth();
            int height = getHeight();
            fn0 fn0Var = oj4Var.J;
            if (fn0Var != null) {
                Matrix matrix2 = fn0Var.v;
                matrix.invert(matrix2);
                float f = width;
                float f2 = height;
                matrix2.preScale(f, f2);
                matrix2.postScale(1.0f / f, 1.0f / f2);
                fn0Var.c(matrix2);
                oj4Var.b(false, false, false);
            }
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
