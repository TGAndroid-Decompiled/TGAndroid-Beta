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
public final class fe8 extends p54 {
    public final lm A0;
    public final g56 B0;
    public final Bitmap C0;
    public boolean D0;
    public boolean E0;
    public final Rect F0;
    public final Rect G0;
    public final Paint H0;
    private Path I0;
    public kr6 J0;
    public final TLObject s0;
    public final String t0;
    public final int u0;
    public boolean v0;
    public final lm w0;
    public final pra x0;
    public final int y0;
    public boolean z0;

    public fe8(Context context, PointF pointF, pra praVar, String str, int i) {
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
        this.x0 = praVar;
        g56 g56Var = new g56(this, context);
        this.B0 = g56Var;
        addView(g56Var, uxe.c(-1.0f, -1));
        q53 q53Var = q53.h;
        this.w0 = new lm(g56Var, 0L, 500L, q53Var);
        this.A0 = new lm(g56Var, 0L, 350L, q53Var);
        this.y0 = i;
        Bitmap q = cdb.q(new wb4(str, (byte) 4), 1920, 1920, 0, false);
        this.C0 = q;
        if (q != null) {
            s(q);
        }
        k();
    }

    private String getImageFilter() {
        Point point = gl.q;
        int round = Math.round((Math.min(point.x, point.y) * 0.8f) / gl.p);
        return of4.n(round, round, "_");
    }

    @Override
    public final o54 a() {
        return new ee8(this, getContext());
    }

    public int getAnchor() {
        return this.u0;
    }

    public pra getBaseSize() {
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
    public qa9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = getScale();
        float M = (gl.M(64.0f) / scaleX) + (scale * getMeasuredWidth());
        float M2 = (gl.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float scale2 = getScale() * getMeasuredWidth();
        getMeasuredHeight();
        getScale();
        gl.M(64.0f);
        float e = mm9.e(M, 2.0f, getPositionX(), scaleX);
        return new qa9(e, mm9.e(M2, 2.0f, getPositionY(), scaleX), ((((gl.M(64.0f) / scaleX) + scale2) * scaleX) + e) - e, M2 * scaleX);
    }

    @Override
    public final void k() {
        pra praVar = this.x0;
        float f = praVar.a / 2.0f;
        float f2 = praVar.b / 2.0f;
        kr6 kr6Var = this.J0;
        if (kr6Var != null) {
            f *= kr6Var.e;
            f2 *= kr6Var.f;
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
        pra praVar = this.x0;
        float f = praVar.a;
        float f2 = praVar.b;
        kr6 kr6Var = this.J0;
        if (kr6Var != null) {
            f *= kr6Var.e;
            f2 *= kr6Var.f;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f, 1073741824), View.MeasureSpec.makeMeasureSpec((int) f2, 1073741824));
    }

    public final String q(int i) {
        TLObject tLObject = this.s0;
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.PhotoSize x = vd4.x(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false);
            try {
                vd4.H(i);
                return vd4.L(x, null, true, true).getAbsolutePath();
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
        g56 g56Var = this.B0;
        if (g56Var != null) {
            g56Var.invalidate();
        }
    }

    public final void s(Bitmap bitmap) {
        if (!this.E0 && !this.D0 && bitmap != null && Build.VERSION.SDK_INT >= 24) {
            u00 u00Var = new u00();
            u00Var.a = true;
            uxd a = i5f.a(new gjb(u00Var));
            this.D0 = true;
            a.c(jt5.a(this.y0, bitmap)).addOnSuccessListener(new d38(this, (byte) 6)).addOnFailureListener(new vc8(this, bitmap, (byte) 1));
        }
    }

    public final void t(boolean z) {
        boolean z2 = !this.z0;
        this.z0 = z2;
        if (!z) {
            this.A0.f(z2, true);
        }
        g56 g56Var = this.B0;
        if (g56Var != null) {
            g56Var.invalidate();
        }
    }

    public fe8(Context context, PointF pointF, pra praVar, TLObject tLObject) {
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
        this.x0 = praVar;
        g56 g56Var = new g56(this, context);
        this.B0 = g56Var;
        addView(g56Var, uxe.c(-1.0f, -1));
        q53 q53Var = q53.h;
        this.w0 = new lm(g56Var, 0L, 500L, q53Var);
        this.A0 = new lm(g56Var, 0L, 350L, q53Var);
        k();
    }
}
