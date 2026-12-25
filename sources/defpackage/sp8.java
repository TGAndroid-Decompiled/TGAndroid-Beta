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
public final class sp8 extends hb4 {
    public final d5b A0;
    public final int B0;
    public boolean C0;
    public final io D0;
    public final ff6 E0;
    public final Bitmap F0;
    public boolean G0;
    public boolean H0;
    public final Rect I0;
    public final Rect J0;
    public final Paint K0;
    private Path L0;
    public d17 M0;
    public final TLObject v0;
    public final String w0;
    public final int x0;
    public boolean y0;
    public final io z0;

    public sp8(Context context, PointF pointF, d5b d5bVar, String str, int i) {
        super(context, pointF);
        this.x0 = -1;
        this.y0 = false;
        this.C0 = false;
        new Paint(3);
        this.I0 = new Rect();
        this.J0 = new Rect();
        this.K0 = new Paint(3);
        setRotation(0.0f);
        setScale(1.0f);
        this.w0 = str;
        this.A0 = d5bVar;
        ff6 ff6Var = new ff6(this, context);
        this.E0 = ff6Var;
        addView(ff6Var, eff.c(-1.0f, -1));
        k93 k93Var = k93.h;
        this.z0 = new io(ff6Var, 0L, 500L, k93Var);
        this.D0 = new io(ff6Var, 0L, 350L, k93Var);
        this.B0 = i;
        Bitmap q = crb.q(new ng3(str, (byte) 5), 1920, 1920, 0, false);
        this.F0 = q;
        if (q != null) {
            s(q);
        }
        k();
    }

    private String getImageFilter() {
        Point point = cn.q;
        int round = Math.round((Math.min(point.x, point.y) * 0.8f) / cn.p);
        return pl4.o(round, round, "_");
    }

    @Override
    public final gb4 a() {
        return new rp8(this, getContext());
    }

    public int getAnchor() {
        return this.x0;
    }

    public d5b getBaseSize() {
        return this.A0;
    }

    public int getContentHeight() {
        Bitmap bitmap = this.F0;
        if (bitmap == null) {
            return 1;
        }
        return bitmap.getHeight();
    }

    public int getContentWidth() {
        Bitmap bitmap = this.F0;
        if (bitmap == null) {
            return 1;
        }
        return bitmap.getWidth();
    }

    public int getOrientation() {
        return this.B0;
    }

    public Bitmap getSegmentedOutBitmap() {
        return null;
    }

    @Override
    public sm9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = getScale();
        float M = (cn.M(64.0f) / scaleX) + (scale * getMeasuredWidth());
        float M2 = (cn.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float scale2 = getScale() * getMeasuredWidth();
        getMeasuredHeight();
        getScale();
        cn.M(64.0f);
        float u = hd9.u(M, 2.0f, getPositionX(), scaleX);
        return new sm9(u, hd9.u(M2, 2.0f, getPositionY(), scaleX), ((((cn.M(64.0f) / scaleX) + scale2) * scaleX) + u) - u, M2 * scaleX);
    }

    @Override
    public final void k() {
        d5b d5bVar = this.A0;
        float f = d5bVar.a / 2.0f;
        float f2 = d5bVar.b / 2.0f;
        d17 d17Var = this.M0;
        if (d17Var != null) {
            f *= d17Var.e;
            f2 *= d17Var.f;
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
        d5b d5bVar = this.A0;
        float f = d5bVar.a;
        float f2 = d5bVar.b;
        d17 d17Var = this.M0;
        if (d17Var != null) {
            f *= d17Var.e;
            f2 *= d17Var.f;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f, 1073741824), View.MeasureSpec.makeMeasureSpec((int) f2, 1073741824));
    }

    public final String q(int i) {
        TLObject tLObject = this.v0;
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.PhotoSize y = mk4.y(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false);
            try {
                mk4.I(i);
                return mk4.M(y, null, true, true).getAbsolutePath();
            } catch (Exception unused) {
            }
        }
        return this.w0;
    }

    public final void r(boolean z) {
        boolean z2 = !this.y0;
        this.y0 = z2;
        if (!z) {
            this.z0.g(z2, true);
        }
        ff6 ff6Var = this.E0;
        if (ff6Var != null) {
            ff6Var.invalidate();
        }
    }

    public final void s(Bitmap bitmap) {
        if (!this.H0 && !this.G0 && bitmap != null && Build.VERSION.SDK_INT >= 24) {
            c30 c30Var = new c30();
            c30Var.a = true;
            tee a = vmf.a(new gxb(c30Var));
            this.G0 = true;
            a.d(t26.a(this.B0, bitmap)).addOnSuccessListener(new dc8(this, (byte) 9)).addOnFailureListener(new nk8(this, bitmap, (byte) 5));
        }
    }

    public final void t(boolean z) {
        boolean z2 = !this.C0;
        this.C0 = z2;
        if (!z) {
            this.D0.g(z2, true);
        }
        ff6 ff6Var = this.E0;
        if (ff6Var != null) {
            ff6Var.invalidate();
        }
    }

    public sp8(Context context, PointF pointF, d5b d5bVar, TLObject tLObject) {
        super(context, pointF);
        this.x0 = -1;
        this.y0 = false;
        this.C0 = false;
        new Paint(3);
        this.I0 = new Rect();
        this.J0 = new Rect();
        this.K0 = new Paint(3);
        setRotation(0.0f);
        setScale(1.0f);
        this.v0 = tLObject;
        this.A0 = d5bVar;
        ff6 ff6Var = new ff6(this, context);
        this.E0 = ff6Var;
        addView(ff6Var, eff.c(-1.0f, -1));
        k93 k93Var = k93.h;
        this.z0 = new io(ff6Var, 0L, 500L, k93Var);
        this.D0 = new io(ff6Var, 0L, 350L, k93Var);
        k();
    }
}
