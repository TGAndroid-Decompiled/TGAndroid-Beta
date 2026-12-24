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
public final class sq8 extends jb4 {
    public final c6b A0;
    public final int B0;
    public boolean C0;
    public final io D0;
    public final if6 E0;
    public final Bitmap F0;
    public boolean G0;
    public boolean H0;
    public final Rect I0;
    public final Rect J0;
    public final Paint K0;
    private Path L0;
    public s17 M0;
    public final TLObject v0;
    public final String w0;
    public final int x0;
    public boolean y0;
    public final io z0;

    public sq8(Context context, PointF pointF, c6b c6bVar, String str, int i) {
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
        this.A0 = c6bVar;
        if6 if6Var = new if6(this, context);
        this.E0 = if6Var;
        addView(if6Var, mgf.c(-1.0f, -1));
        m93 m93Var = m93.h;
        this.z0 = new io(if6Var, 0L, 500L, m93Var);
        this.D0 = new io(if6Var, 0L, 350L, m93Var);
        this.B0 = i;
        Bitmap q = bsb.q(new pg3(str, (byte) 5), 1920, 1920, 0, false);
        this.F0 = q;
        if (q != null) {
            s(q);
        }
        k();
    }

    private String getImageFilter() {
        Point point = cn.q;
        int round = Math.round((Math.min(point.x, point.y) * 0.8f) / cn.p);
        return rl4.o(round, round, "_");
    }

    @Override
    public final ib4 a() {
        return new rq8(this, getContext());
    }

    public int getAnchor() {
        return this.x0;
    }

    public c6b getBaseSize() {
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
    public sn9 getSelectionBounds() {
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
        float v = dg9.v(M, 2.0f, getPositionX(), scaleX);
        return new sn9(v, dg9.v(M2, 2.0f, getPositionY(), scaleX), ((((cn.M(64.0f) / scaleX) + scale2) * scaleX) + v) - v, M2 * scaleX);
    }

    @Override
    public final void k() {
        c6b c6bVar = this.A0;
        float f = c6bVar.a / 2.0f;
        float f2 = c6bVar.b / 2.0f;
        s17 s17Var = this.M0;
        if (s17Var != null) {
            f *= s17Var.e;
            f2 *= s17Var.f;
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
        c6b c6bVar = this.A0;
        float f = c6bVar.a;
        float f2 = c6bVar.b;
        s17 s17Var = this.M0;
        if (s17Var != null) {
            f *= s17Var.e;
            f2 *= s17Var.f;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f, 1073741824), View.MeasureSpec.makeMeasureSpec((int) f2, 1073741824));
    }

    public final String q(int i) {
        TLObject tLObject = this.v0;
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.PhotoSize y = ok4.y(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false);
            try {
                ok4.I(i);
                return ok4.M(y, null, true, true).getAbsolutePath();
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
        if6 if6Var = this.E0;
        if (if6Var != null) {
            if6Var.invalidate();
        }
    }

    public final void s(Bitmap bitmap) {
        if (!this.H0 && !this.G0 && bitmap != null && Build.VERSION.SDK_INT >= 24) {
            c30 c30Var = new c30();
            c30Var.a = true;
            cge a = bof.a(new lyb(c30Var));
            this.G0 = true;
            a.d(x26.a(this.B0, bitmap)).addOnSuccessListener(new xc8(this, (byte) 10)).addOnFailureListener(new ol8(this, bitmap, (byte) 5));
        }
    }

    public final void t(boolean z) {
        boolean z2 = !this.C0;
        this.C0 = z2;
        if (!z) {
            this.D0.g(z2, true);
        }
        if6 if6Var = this.E0;
        if (if6Var != null) {
            if6Var.invalidate();
        }
    }

    public sq8(Context context, PointF pointF, c6b c6bVar, TLObject tLObject) {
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
        this.A0 = c6bVar;
        if6 if6Var = new if6(this, context);
        this.E0 = if6Var;
        addView(if6Var, mgf.c(-1.0f, -1));
        m93 m93Var = m93.h;
        this.z0 = new io(if6Var, 0L, 500L, m93Var);
        this.D0 = new io(if6Var, 0L, 350L, m93Var);
        k();
    }
}
