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
public final class nq8 extends db4 {
    public final v5b A0;
    public final int B0;
    public boolean C0;
    public final go D0;
    public final af6 E0;
    public final Bitmap F0;
    public boolean G0;
    public boolean H0;
    public final Rect I0;
    public final Rect J0;
    public final Paint K0;
    private Path L0;
    public l17 M0;
    public final TLObject v0;
    public final String w0;
    public final int x0;
    public boolean y0;
    public final go z0;

    public nq8(Context context, PointF pointF, v5b v5bVar, String str, int i) {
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
        this.A0 = v5bVar;
        af6 af6Var = new af6(this, context);
        this.E0 = af6Var;
        addView(af6Var, tzg.c(-1.0f, -1));
        d93 d93Var = d93.h;
        this.z0 = new go(af6Var, 0L, 500L, d93Var);
        this.D0 = new go(af6Var, 0L, 350L, d93Var);
        this.B0 = i;
        Bitmap q = urb.q(new hg3(str, (byte) 5), 1920, 1920, 0, false);
        this.F0 = q;
        if (q != null) {
            s(q);
        }
        k();
    }

    private String getImageFilter() {
        Point point = an.q;
        int round = Math.round((Math.min(point.x, point.y) * 0.8f) / an.p);
        return kl4.o(round, round, "_");
    }

    @Override
    public final cb4 a() {
        return new mq8(this, getContext());
    }

    public int getAnchor() {
        return this.x0;
    }

    public v5b getBaseSize() {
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
    public mn9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = getScale();
        float M = (an.M(64.0f) / scaleX) + (scale * getMeasuredWidth());
        float M2 = (an.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float scale2 = getScale() * getMeasuredWidth();
        getMeasuredHeight();
        getScale();
        an.M(64.0f);
        float u = de9.u(M, 2.0f, getPositionX(), scaleX);
        return new mn9(u, de9.u(M2, 2.0f, getPositionY(), scaleX), ((((an.M(64.0f) / scaleX) + scale2) * scaleX) + u) - u, M2 * scaleX);
    }

    @Override
    public final void k() {
        v5b v5bVar = this.A0;
        float f = v5bVar.a / 2.0f;
        float f2 = v5bVar.b / 2.0f;
        l17 l17Var = this.M0;
        if (l17Var != null) {
            f *= l17Var.e;
            f2 *= l17Var.f;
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
        v5b v5bVar = this.A0;
        float f = v5bVar.a;
        float f2 = v5bVar.b;
        l17 l17Var = this.M0;
        if (l17Var != null) {
            f *= l17Var.e;
            f2 *= l17Var.f;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f, 1073741824), View.MeasureSpec.makeMeasureSpec((int) f2, 1073741824));
    }

    public final String q(int i) {
        TLObject tLObject = this.v0;
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.PhotoSize y = hk4.y(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false);
            try {
                hk4.I(i);
                return hk4.M(y, null, true, true).getAbsolutePath();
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
        af6 af6Var = this.E0;
        if (af6Var != null) {
            af6Var.invalidate();
        }
    }

    public final void s(Bitmap bitmap) {
        if (!this.H0 && !this.G0 && bitmap != null && Build.VERSION.SDK_INT >= 24) {
            a30 a30Var = new a30();
            a30Var.a = true;
            izf a = p7h.a(new fyb(a30Var));
            this.G0 = true;
            a.d(p26.a(this.B0, bitmap)).addOnSuccessListener(new ha8(this, (byte) 11)).addOnFailureListener(new il8(this, bitmap, (byte) 6));
        }
    }

    public final void t(boolean z) {
        boolean z2 = !this.C0;
        this.C0 = z2;
        if (!z) {
            this.D0.g(z2, true);
        }
        af6 af6Var = this.E0;
        if (af6Var != null) {
            af6Var.invalidate();
        }
    }

    public nq8(Context context, PointF pointF, v5b v5bVar, TLObject tLObject) {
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
        this.A0 = v5bVar;
        af6 af6Var = new af6(this, context);
        this.E0 = af6Var;
        addView(af6Var, tzg.c(-1.0f, -1));
        d93 d93Var = d93.h;
        this.z0 = new go(af6Var, 0L, 500L, d93Var);
        this.D0 = new go(af6Var, 0L, 350L, d93Var);
        k();
    }
}
