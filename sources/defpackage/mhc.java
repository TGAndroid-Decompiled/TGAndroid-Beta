package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class mhc extends TextureView implements TextureView.SurfaceTextureListener {
    public mic a;
    public vg4 b;
    public final p89 c;
    public int d;
    public int e;
    public yab f;
    public lhc h;
    public int n;
    public int r;
    public tm0 s;

    public mhc(mic micVar, Context context) {
        super(context);
        this.c = new Object();
        this.a = micVar;
        setSurfaceTextureListener(this);
    }

    public final void a(float f, float f2, float f3, float f4) {
        p89 p89Var = this.c;
        p89Var.a = f;
        p89Var.b = f2;
        p89Var.c = f3;
        p89Var.d = f4;
    }

    public Bitmap getUiBlurBitmap() {
        ym0 ym0Var;
        vg4 vg4Var = this.b;
        if (vg4Var == null || (ym0Var = vg4Var.J) == null) {
            return null;
        }
        synchronized (ym0Var.n) {
            if (!ym0Var.q) {
                return null;
            }
            return ym0Var.p;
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
            vg4 vg4Var = new vg4(surfaceTexture, new lrb(this, (byte) 12), this.f, this.s, i, i2);
            this.b = vg4Var;
            vg4Var.f(this.n, this.r);
            vg4 vg4Var2 = this.b;
            tm0 tm0Var = this.s;
            ym0 ym0Var = vg4Var2.J;
            if (ym0Var != null) {
                tm0 tm0Var2 = ym0Var.t;
                if (tm0Var2 != null && tm0Var2.m != null) {
                    tm0Var2.m = null;
                }
                ym0Var.t = tm0Var;
                if (tm0Var != null && tm0Var.m != ym0Var) {
                    tm0Var.m = ym0Var;
                    tm0Var.d();
                }
            }
            int i4 = this.d;
            if (i4 != 0 && (i3 = this.e) != 0) {
                vg4 vg4Var3 = this.b;
                vg4Var3.getClass();
                vg4Var3.postRunnable(new sg4(vg4Var3, i4, i3, (byte) 0));
            }
            this.b.b(true, true, false);
            lhc lhcVar = this.h;
            if (lhcVar != null) {
                lhcVar.a(this.b);
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        vg4 vg4Var = this.b;
        if (vg4Var != null) {
            vg4Var.postRunnable(new tg4(vg4Var, (byte) 0));
            this.b = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        vg4 vg4Var = this.b;
        if (vg4Var != null) {
            vg4Var.postRunnable(new sg4(vg4Var, i, i2, (byte) 1));
            this.b.b(false, true, false);
            this.b.postRunnable(new l0c(this, (byte) 15));
        }
    }

    public void setDelegate(lhc lhcVar) {
        this.h = lhcVar;
        vg4 vg4Var = this.b;
        if (vg4Var != null) {
            if (lhcVar == null) {
                vg4Var.c(null);
            } else {
                lhcVar.a(vg4Var);
            }
        }
    }

    public void setHDRInfo(yab yabVar) {
        this.f = yabVar;
        vg4 vg4Var = this.b;
        if (vg4Var != null) {
            vg4Var.postRunnable(new vf4(vg4Var, yabVar, (byte) 2));
        }
    }

    @Override
    public void setTransform(Matrix matrix) {
        super.setTransform(matrix);
        vg4 vg4Var = this.b;
        if (vg4Var != null) {
            int width = getWidth();
            int height = getHeight();
            ym0 ym0Var = vg4Var.J;
            if (ym0Var != null) {
                Matrix matrix2 = ym0Var.v;
                matrix.invert(matrix2);
                float f = width;
                float f2 = height;
                matrix2.preScale(f, f2);
                matrix2.postScale(1.0f / f, 1.0f / f2);
                ym0Var.c(matrix2);
                vg4Var.b(false, false, false);
            }
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
