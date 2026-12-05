package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class eg8 extends j64 {
    public final um A0;
    public final k66 B0;
    public final Bitmap C0;
    public boolean D0;
    public boolean E0;
    public final Rect F0;
    public final Rect G0;
    public final Paint H0;
    private Path I0;
    public os6 J0;
    public final TLObject s0;
    public final String t0;
    public final int u0;
    public boolean v0;
    public final um w0;
    public final sta x0;
    public final int y0;
    public boolean z0;

    public eg8(Context context, PointF pointF, sta staVar, String str, int i) {
        super(context, pointF);
        this.u0 = -1;
        this.v0 = false;
        this.z0 = false;
        new Paint(3);
        this.F0 = new Rect();
        this.G0 = new Rect();
        this.H0 = new Paint(3);
        setRotation(0.0f);
        setScale(1.0f);
        this.t0 = str;
        this.x0 = staVar;
        k66 k66Var = new k66(this, context);
        this.B0 = k66Var;
        addView(k66Var, j0f.c(-1.0f, -1));
        j63 j63Var = j63.h;
        this.w0 = new um(k66Var, 0L, 500L, j63Var);
        this.A0 = new um(k66Var, 0L, 350L, j63Var);
        this.y0 = i;
        Bitmap q = lfb.q(new ad4(str, (byte) 4), 1920, 1920, 0, false);
        this.C0 = q;
        if (q != null) {
            s(q);
        }
        k();
    }

    private String getImageFilter() {
        Point point = pl.q;
        int round = Math.round((Math.min(point.x, point.y) * 0.8f) / pl.p);
        return tg4.n(round, round, "_");
    }

    @Override
    public final i64 a() {
        return new dg8(this, getContext());
    }

    public int getAnchor() {
        return this.u0;
    }

    public sta getBaseSize() {
        return this.x0;
    }

    public int getContentHeight() {
        Bitmap bitmap = this.C0;
        if (bitmap == null) {
            return 1;
        }
        return bitmap.getHeight();
    }

    public int getContentWidth() {
        Bitmap bitmap = this.C0;
        if (bitmap == null) {
            return 1;
        }
        return bitmap.getWidth();
    }

    public int getOrientation() {
        return this.y0;
    }

    public Bitmap getSegmentedOutBitmap() {
        return null;
    }

    @Override
    public rc9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = getScale();
        float M = (pl.M(64.0f) / scaleX) + (scale * getMeasuredWidth());
        float M2 = (pl.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float scale2 = getScale() * getMeasuredWidth();
        getMeasuredHeight();
        getScale();
        pl.M(64.0f);
        float e = io9.e(M, 2.0f, getPositionX(), scaleX);
        return new rc9(e, io9.e(M2, 2.0f, getPositionY(), scaleX), ((((pl.M(64.0f) / scaleX) + scale2) * scaleX) + e) - e, M2 * scaleX);
    }

    @Override
    public final void k() {
        sta staVar = this.x0;
        float f = staVar.a / 2.0f;
        float f2 = staVar.b / 2.0f;
        os6 os6Var = this.J0;
        if (os6Var != null) {
            f *= os6Var.e;
            f2 *= os6Var.f;
        }
        setX(getPositionX() - f);
        setY(getPositionY() - f2);
        m();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        sta staVar = this.x0;
        float f = staVar.a;
        float f2 = staVar.b;
        os6 os6Var = this.J0;
        if (os6Var != null) {
            f *= os6Var.e;
            f2 *= os6Var.f;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f, 1073741824), View.MeasureSpec.makeMeasureSpec((int) f2, 1073741824));
    }

    public final String q(int i) {
        TLObject tLObject = this.s0;
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.PhotoSize x = ze4.x(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false);
            try {
                ze4.H(i);
                return ze4.L(x, null, true, true).getAbsolutePath();
            } catch (Exception unused) {
            }
        }
        return this.t0;
    }

    public final void r(boolean z) {
        boolean z2 = !this.v0;
        this.v0 = z2;
        if (!z) {
            this.w0.f(z2, true);
        }
        k66 k66Var = this.B0;
        if (k66Var != null) {
            k66Var.invalidate();
        }
    }

    public final void s(Bitmap bitmap) {
        if (!this.E0 && !this.D0 && bitmap != null && Build.VERSION.SDK_INT >= 24) {
            i10 i10Var = new i10();
            i10Var.a = true;
            k0e a = z7f.a(new nlb(i10Var));
            this.D0 = true;
            a.c(lu5.a(this.y0, bitmap)).addOnSuccessListener(new r58(this, (byte) 5)).addOnFailureListener(new ue8(this, bitmap, (byte) 1));
        }
    }

    public final void t(boolean z) {
        boolean z2 = !this.z0;
        this.z0 = z2;
        if (!z) {
            this.A0.f(z2, true);
        }
        k66 k66Var = this.B0;
        if (k66Var != null) {
            k66Var.invalidate();
        }
    }

    public eg8(Context context, PointF pointF, sta staVar, TLObject tLObject) {
        super(context, pointF);
        this.u0 = -1;
        this.v0 = false;
        this.z0 = false;
        new Paint(3);
        this.F0 = new Rect();
        this.G0 = new Rect();
        this.H0 = new Paint(3);
        setRotation(0.0f);
        setScale(1.0f);
        this.s0 = tLObject;
        this.x0 = staVar;
        k66 k66Var = new k66(this, context);
        this.B0 = k66Var;
        addView(k66Var, j0f.c(-1.0f, -1));
        j63 j63Var = j63.h;
        this.w0 = new um(k66Var, 0L, 500L, j63Var);
        this.A0 = new um(k66Var, 0L, 350L, j63Var);
        k();
    }
}
