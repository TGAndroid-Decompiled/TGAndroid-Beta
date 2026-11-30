package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class bhc extends TextureView implements TextureView.SurfaceTextureListener {
    public bic a;
    public og4 b;
    public final i89 c;
    public int d;
    public int e;
    public qab f;
    public ahc h;
    public int n;
    public int r;
    public tl0 s;

    public bhc(bic bicVar, Context context) {
        super(context);
        this.c = new Object();
        this.a = bicVar;
        setSurfaceTextureListener(this);
    }

    public final void a(float f, float f2, float f3, float f4) {
        i89 i89Var = this.c;
        i89Var.a = f;
        i89Var.b = f2;
        i89Var.c = f3;
        i89Var.d = f4;
    }

    public Bitmap getUiBlurBitmap() {
        yl0 yl0Var;
        og4 og4Var = this.b;
        if (og4Var == null || (yl0Var = og4Var.J) == null) {
            return null;
        }
        synchronized (yl0Var.n) {
            if (!yl0Var.q) {
                return null;
            }
            return yl0Var.p;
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
            og4 og4Var = new og4(surfaceTexture, new lvb(this, (byte) 10), this.f, this.s, i, i2);
            this.b = og4Var;
            og4Var.f(this.n, this.r);
            og4 og4Var2 = this.b;
            tl0 tl0Var = this.s;
            yl0 yl0Var = og4Var2.J;
            if (yl0Var != null) {
                tl0 tl0Var2 = yl0Var.t;
                if (tl0Var2 != null && tl0Var2.m != null) {
                    tl0Var2.m = null;
                }
                yl0Var.t = tl0Var;
                if (tl0Var != null && tl0Var.m != yl0Var) {
                    tl0Var.m = yl0Var;
                    tl0Var.d();
                }
            }
            int i4 = this.d;
            if (i4 != 0 && (i3 = this.e) != 0) {
                og4 og4Var3 = this.b;
                og4Var3.getClass();
                og4Var3.postRunnable(new lg4(og4Var3, i4, i3, (byte) 0));
            }
            this.b.b(true, true, false);
            ahc ahcVar = this.h;
            if (ahcVar != null) {
                ahcVar.a(this.b);
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        og4 og4Var = this.b;
        if (og4Var != null) {
            og4Var.postRunnable(new mg4(og4Var, (byte) 0));
            this.b = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        og4 og4Var = this.b;
        if (og4Var != null) {
            og4Var.postRunnable(new lg4(og4Var, i, i2, (byte) 1));
            this.b.b(false, true, false);
            this.b.postRunnable(new l1c(this, (byte) 13));
        }
    }

    public void setDelegate(ahc ahcVar) {
        this.h = ahcVar;
        og4 og4Var = this.b;
        if (og4Var != null) {
            if (ahcVar == null) {
                og4Var.c(null);
            } else {
                ahcVar.a(og4Var);
            }
        }
    }

    public void setHDRInfo(qab qabVar) {
        this.f = qabVar;
        og4 og4Var = this.b;
        if (og4Var != null) {
            og4Var.postRunnable(new pf4(og4Var, qabVar, (byte) 1));
        }
    }

    @Override
    public void setTransform(Matrix matrix) {
        super.setTransform(matrix);
        og4 og4Var = this.b;
        if (og4Var != null) {
            int width = getWidth();
            int height = getHeight();
            yl0 yl0Var = og4Var.J;
            if (yl0Var != null) {
                Matrix matrix2 = yl0Var.v;
                matrix.invert(matrix2);
                float f = width;
                float f2 = height;
                matrix2.preScale(f, f2);
                matrix2.postScale(1.0f / f, 1.0f / f2);
                yl0Var.c(matrix2);
                og4Var.b(false, false, false);
            }
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
