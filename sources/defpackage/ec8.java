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
public final class ec8 extends m54 {
    public final mn A0;
    public final a46 B0;
    public final Bitmap C0;
    public boolean D0;
    public boolean E0;
    public final Rect F0;
    public final Rect G0;
    public final Paint H0;
    private Path I0;
    public dq6 J0;
    public final TLObject s0;
    public final String t0;
    public final int u0;
    public boolean v0;
    public final mn w0;
    public final kpa x0;
    public final int y0;
    public boolean z0;

    public ec8(Context context, PointF pointF, kpa kpaVar, String str, int i) {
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
        this.x0 = kpaVar;
        a46 a46Var = new a46(this, context);
        this.B0 = a46Var;
        addView(a46Var, dve.c(-1.0f, -1));
        r53 r53Var = r53.h;
        this.w0 = new mn(a46Var, 0L, 500L, r53Var);
        this.A0 = new mn(a46Var, 0L, 350L, r53Var);
        this.y0 = i;
        Bitmap q = zab.q(new bb4(str, (byte) 4), 1920, 1920, 0, false);
        this.C0 = q;
        if (q != null) {
            s(q);
        }
        k();
    }

    private String getImageFilter() {
        Point point = hm.q;
        int round = Math.round((Math.min(point.x, point.y) * 0.8f) / hm.p);
        return te4.m(round, round, "_");
    }

    @Override
    public final l54 a() {
        return new dc8(this, getContext());
    }

    public int getAnchor() {
        return this.u0;
    }

    public kpa getBaseSize() {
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
    public p89 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = getScale();
        float L = (hm.L(64.0f) / scaleX) + (scale * getMeasuredWidth());
        float L2 = (hm.L(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float scale2 = getScale() * getMeasuredWidth();
        getMeasuredHeight();
        getScale();
        hm.L(64.0f);
        float e = mk9.e(L, 2.0f, getPositionX(), scaleX);
        return new p89(e, mk9.e(L2, 2.0f, getPositionY(), scaleX), ((((hm.L(64.0f) / scaleX) + scale2) * scaleX) + e) - e, L2 * scaleX);
    }

    @Override
    public final void k() {
        kpa kpaVar = this.x0;
        float f = kpaVar.a / 2.0f;
        float f2 = kpaVar.b / 2.0f;
        dq6 dq6Var = this.J0;
        if (dq6Var != null) {
            f *= dq6Var.e;
            f2 *= dq6Var.f;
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
        kpa kpaVar = this.x0;
        float f = kpaVar.a;
        float f2 = kpaVar.b;
        dq6 dq6Var = this.J0;
        if (dq6Var != null) {
            f *= dq6Var.e;
            f2 *= dq6Var.f;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f, 1073741824), View.MeasureSpec.makeMeasureSpec((int) f2, 1073741824));
    }

    public final String q(int i) {
        TLObject tLObject = this.s0;
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.PhotoSize w = ad4.w(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false);
            try {
                ad4.G(i);
                return ad4.J(w, null, true, true).getAbsolutePath();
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
        a46 a46Var = this.B0;
        if (a46Var != null) {
            a46Var.invalidate();
        }
    }

    public final void s(Bitmap bitmap) {
        if (!this.E0 && !this.D0 && bitmap != null && Build.VERSION.SDK_INT >= 24) {
            j10 j10Var = new j10();
            j10Var.a = true;
            lvd a = w2f.a(new ehb(j10Var));
            this.D0 = true;
            a.c(es5.a(this.y0, bitmap)).addOnSuccessListener(new ez7(this, (byte) 8)).addOnFailureListener(new va8(this, bitmap, (byte) 1));
        }
    }

    public final void t(boolean z) {
        boolean z2 = !this.z0;
        this.z0 = z2;
        if (!z) {
            this.A0.f(z2, true);
        }
        a46 a46Var = this.B0;
        if (a46Var != null) {
            a46Var.invalidate();
        }
    }

    public ec8(Context context, PointF pointF, kpa kpaVar, TLObject tLObject) {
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
        this.x0 = kpaVar;
        a46 a46Var = new a46(this, context);
        this.B0 = a46Var;
        addView(a46Var, dve.c(-1.0f, -1));
        r53 r53Var = r53.h;
        this.w0 = new mn(a46Var, 0L, 500L, r53Var);
        this.A0 = new mn(a46Var, 0L, 350L, r53Var);
        k();
    }
}
