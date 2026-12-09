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
public final class qh8 extends r64 {
    public final gn A0;
    public final i46 B0;
    public final Bitmap C0;
    public boolean D0;
    public boolean E0;
    public final Rect F0;
    public final Rect G0;
    public final Paint H0;
    private Path I0;
    public zt6 J0;
    public final TLObject s0;
    public final String t0;
    public final int u0;
    public boolean v0;
    public final gn w0;
    public final cva x0;
    public final int y0;
    public boolean z0;

    public qh8(Context context, PointF pointF, cva cvaVar, String str, int i) {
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
        this.x0 = cvaVar;
        i46 i46Var = new i46(this, context);
        this.B0 = i46Var;
        addView(i46Var, k1f.c(-1.0f, -1));
        t63 t63Var = t63.h;
        this.w0 = new gn(i46Var, 0L, 500L, t63Var);
        this.A0 = new gn(i46Var, 0L, 350L, t63Var);
        this.y0 = i;
        Bitmap q = pgb.q(new id4(str, (byte) 4), 1920, 1920, 0, false);
        this.C0 = q;
        if (q != null) {
            s(q);
        }
        k();
    }

    private String getImageFilter() {
        Point point = bm.q;
        int round = Math.round((Math.min(point.x, point.y) * 0.8f) / bm.p);
        return bh4.m(round, round, "_");
    }

    @Override
    public final q64 a() {
        return new ph8(this, getContext());
    }

    public int getAnchor() {
        return this.u0;
    }

    public cva getBaseSize() {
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
    public ee9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = getScale();
        float M = (bm.M(64.0f) / scaleX) + (scale * getMeasuredWidth());
        float M2 = (bm.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float scale2 = getScale() * getMeasuredWidth();
        getMeasuredHeight();
        getScale();
        bm.M(64.0f);
        float e = op9.e(M, 2.0f, getPositionX(), scaleX);
        return new ee9(e, op9.e(M2, 2.0f, getPositionY(), scaleX), ((((bm.M(64.0f) / scaleX) + scale2) * scaleX) + e) - e, M2 * scaleX);
    }

    @Override
    public final void k() {
        cva cvaVar = this.x0;
        float f = cvaVar.a / 2.0f;
        float f2 = cvaVar.b / 2.0f;
        zt6 zt6Var = this.J0;
        if (zt6Var != null) {
            f *= zt6Var.e;
            f2 *= zt6Var.f;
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
        cva cvaVar = this.x0;
        float f = cvaVar.a;
        float f2 = cvaVar.b;
        zt6 zt6Var = this.J0;
        if (zt6Var != null) {
            f *= zt6Var.e;
            f2 *= zt6Var.f;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f, 1073741824), View.MeasureSpec.makeMeasureSpec((int) f2, 1073741824));
    }

    public final String q(int i) {
        TLObject tLObject = this.s0;
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.PhotoSize x = hf4.x(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false);
            try {
                hf4.H(i);
                return hf4.L(x, null, true, true).getAbsolutePath();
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
        i46 i46Var = this.B0;
        if (i46Var != null) {
            i46Var.invalidate();
        }
    }

    public final void s(Bitmap bitmap) {
        if (!this.E0 && !this.D0 && bitmap != null && Build.VERSION.SDK_INT >= 24) {
            s10 s10Var = new s10();
            s10Var.a = true;
            h1e a = a9f.a(new rmb(s10Var));
            this.D0 = true;
            a.c(wv5.a(this.y0, bitmap)).addOnSuccessListener(new p68(this, (byte) 6)).addOnFailureListener(new gg8(this, bitmap, (byte) 1));
        }
    }

    public final void t(boolean z) {
        boolean z2 = !this.z0;
        this.z0 = z2;
        if (!z) {
            this.A0.f(z2, true);
        }
        i46 i46Var = this.B0;
        if (i46Var != null) {
            i46Var.invalidate();
        }
    }

    public qh8(Context context, PointF pointF, cva cvaVar, TLObject tLObject) {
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
        this.x0 = cvaVar;
        i46 i46Var = new i46(this, context);
        this.B0 = i46Var;
        addView(i46Var, k1f.c(-1.0f, -1));
        t63 t63Var = t63.h;
        this.w0 = new gn(i46Var, 0L, 500L, t63Var);
        this.A0 = new gn(i46Var, 0L, 350L, t63Var);
        k();
    }
}
