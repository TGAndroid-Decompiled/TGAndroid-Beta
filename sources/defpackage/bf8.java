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
public final class bf8 extends p54 {
    public final xpa A0;
    public final int B0;
    public boolean C0;
    public final un D0;
    public final ju5 E0;
    public final Bitmap F0;
    public boolean G0;
    public boolean H0;
    public final Rect I0;
    public final Rect J0;
    public final Paint K0;
    private Path L0;
    public wr6 M0;
    public final TLObject v0;
    public final String w0;
    public final int x0;
    public boolean y0;
    public final un z0;

    public bf8(Context context, PointF pointF, xpa xpaVar, String str, int i) {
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
        this.A0 = xpaVar;
        ju5 ju5Var = new ju5(this, context);
        this.E0 = ju5Var;
        addView(ju5Var, g2i.c(-1.0f, -1));
        t43 t43Var = t43.h;
        this.z0 = new un(ju5Var, 0L, 500L, t43Var);
        this.D0 = new un(ju5Var, 0L, 350L, t43Var);
        this.B0 = i;
        Bitmap q = bbb.q(new wb3(str, (byte) 5), 1920, 1920, 0, false);
        this.F0 = q;
        if (q != null) {
            s(q);
        }
        k();
    }

    private String getImageFilter() {
        Point point = pm.q;
        int round = Math.round((Math.min(point.x, point.y) * 0.8f) / pm.p);
        return of4.p(round, round, "_");
    }

    @Override
    public final o54 a() {
        return new af8(this, getContext());
    }

    public int getAnchor() {
        return this.x0;
    }

    public xpa getBaseSize() {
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
    public pa9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = getScale();
        float M = (pm.M(64.0f) / scaleX) + (scale * getMeasuredWidth());
        float M2 = (pm.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float scale2 = getScale() * getMeasuredWidth();
        getMeasuredHeight();
        getScale();
        pm.M(64.0f);
        float g = loa.g(M, 2.0f, getPositionX(), scaleX);
        return new pa9(g, loa.g(M2, 2.0f, getPositionY(), scaleX), ((((pm.M(64.0f) / scaleX) + scale2) * scaleX) + g) - g, M2 * scaleX);
    }

    @Override
    public final void k() {
        xpa xpaVar = this.A0;
        float f = xpaVar.a / 2.0f;
        float f2 = xpaVar.b / 2.0f;
        wr6 wr6Var = this.M0;
        if (wr6Var != null) {
            f *= wr6Var.e;
            f2 *= wr6Var.f;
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
        xpa xpaVar = this.A0;
        float f = xpaVar.a;
        float f2 = xpaVar.b;
        wr6 wr6Var = this.M0;
        if (wr6Var != null) {
            f *= wr6Var.e;
            f2 *= wr6Var.f;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f, 1073741824), View.MeasureSpec.makeMeasureSpec((int) f2, 1073741824));
    }

    public final String q(int i) {
        TLObject tLObject = this.v0;
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.PhotoSize y = le4.y(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false);
            try {
                le4.I(i);
                return le4.M(y, null, true, true).getAbsolutePath();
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
        ju5 ju5Var = this.E0;
        if (ju5Var != null) {
            ju5Var.invalidate();
        }
    }

    public final void s(Bitmap bitmap) {
        if (!this.H0 && !this.G0 && bitmap != null && Build.VERSION.SDK_INT >= 24) {
            g20 g20Var = new g20();
            g20Var.a = true;
            y0h a = zai.a(new ghb(g20Var));
            this.G0 = true;
            a.d(rt5.a(this.B0, bitmap)).addOnSuccessListener(new kv7(this, (byte) 15)).addOnFailureListener(new ga8(this, bitmap, (byte) 6));
        }
    }

    public final void t(boolean z) {
        boolean z2 = !this.C0;
        this.C0 = z2;
        if (!z) {
            this.D0.g(z2, true);
        }
        ju5 ju5Var = this.E0;
        if (ju5Var != null) {
            ju5Var.invalidate();
        }
    }

    public bf8(Context context, PointF pointF, xpa xpaVar, TLObject tLObject) {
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
        this.A0 = xpaVar;
        ju5 ju5Var = new ju5(this, context);
        this.E0 = ju5Var;
        addView(ju5Var, g2i.c(-1.0f, -1));
        t43 t43Var = t43.h;
        this.z0 = new un(ju5Var, 0L, 500L, t43Var);
        this.D0 = new un(ju5Var, 0L, 350L, t43Var);
        k();
    }
}
