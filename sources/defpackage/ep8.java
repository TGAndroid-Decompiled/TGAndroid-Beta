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
public final class ep8 extends ca4 {
    public final g4b A0;
    public final int B0;
    public boolean C0;
    public final hn D0;
    public final la6 E0;
    public final Bitmap F0;
    public boolean G0;
    public boolean H0;
    public final Rect I0;
    public final Rect J0;
    public final Paint K0;
    private Path L0;
    public h07 M0;
    public final TLObject v0;
    public final String w0;
    public final int x0;
    public boolean y0;
    public final hn z0;

    public ep8(Context context, PointF pointF, g4b g4bVar, String str, int i) {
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
        this.A0 = g4bVar;
        la6 la6Var = new la6(this, context);
        this.E0 = la6Var;
        addView(la6Var, zdf.c(-1.0f, -1));
        i83 i83Var = i83.h;
        this.z0 = new hn(la6Var, 0L, 500L, i83Var);
        this.D0 = new hn(la6Var, 0L, 350L, i83Var);
        this.B0 = i;
        Bitmap q = aqb.q(new lf3(str, (byte) 5), 1920, 1920, 0, false);
        this.F0 = q;
        if (q != null) {
            s(q);
        }
        k();
    }

    private String getImageFilter() {
        Point point = cm.q;
        int round = Math.round((Math.min(point.x, point.y) * 0.8f) / cm.p);
        return nk4.o(round, round, "_");
    }

    @Override
    public final ba4 a() {
        return new dp8(this, getContext());
    }

    public int getAnchor() {
        return this.x0;
    }

    public g4b getBaseSize() {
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
    public yl9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = getScale();
        float M = (cm.M(64.0f) / scaleX) + (scale * getMeasuredWidth());
        float M2 = (cm.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float scale2 = getScale() * getMeasuredWidth();
        getMeasuredHeight();
        getScale();
        cm.M(64.0f);
        float v = le9.v(M, 2.0f, getPositionX(), scaleX);
        return new yl9(v, le9.v(M2, 2.0f, getPositionY(), scaleX), ((((cm.M(64.0f) / scaleX) + scale2) * scaleX) + v) - v, M2 * scaleX);
    }

    @Override
    public final void k() {
        g4b g4bVar = this.A0;
        float f = g4bVar.a / 2.0f;
        float f2 = g4bVar.b / 2.0f;
        h07 h07Var = this.M0;
        if (h07Var != null) {
            f *= h07Var.e;
            f2 *= h07Var.f;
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
        g4b g4bVar = this.A0;
        float f = g4bVar.a;
        float f2 = g4bVar.b;
        h07 h07Var = this.M0;
        if (h07Var != null) {
            f *= h07Var.e;
            f2 *= h07Var.f;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f, 1073741824), View.MeasureSpec.makeMeasureSpec((int) f2, 1073741824));
    }

    public final String q(int i) {
        TLObject tLObject = this.v0;
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.PhotoSize x = kj4.x(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false);
            try {
                kj4.H(i);
                return kj4.L(x, null, true, true).getAbsolutePath();
            } catch (Exception unused) {
            }
        }
        return this.w0;
    }

    public final void r(boolean z) {
        boolean z2 = !this.y0;
        this.y0 = z2;
        if (!z) {
            this.z0.f(z2, true);
        }
        la6 la6Var = this.E0;
        if (la6Var != null) {
            la6Var.invalidate();
        }
    }

    public final void s(Bitmap bitmap) {
        if (!this.H0 && !this.G0 && bitmap != null && Build.VERSION.SDK_INT >= 24) {
            b20 b20Var = new b20();
            b20Var.a = true;
            lde a = olf.a(new kwb(b20Var));
            this.G0 = true;
            a.c(q16.a(this.B0, bitmap)).addOnSuccessListener(new td8(this, (byte) 7)).addOnFailureListener(new kk8(this, bitmap, (byte) 4));
        }
    }

    public final void t(boolean z) {
        boolean z2 = !this.C0;
        this.C0 = z2;
        if (!z) {
            this.D0.f(z2, true);
        }
        la6 la6Var = this.E0;
        if (la6Var != null) {
            la6Var.invalidate();
        }
    }

    public ep8(Context context, PointF pointF, g4b g4bVar, TLObject tLObject) {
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
        this.A0 = g4bVar;
        la6 la6Var = new la6(this, context);
        this.E0 = la6Var;
        addView(la6Var, zdf.c(-1.0f, -1));
        i83 i83Var = i83.h;
        this.z0 = new hn(la6Var, 0L, 500L, i83Var);
        this.D0 = new hn(la6Var, 0L, 350L, i83Var);
        k();
    }
}
