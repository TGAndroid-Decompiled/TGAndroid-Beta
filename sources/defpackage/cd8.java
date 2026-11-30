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
public final class cd8 extends t44 {
    public final mm A0;
    public final i46 B0;
    public final Bitmap C0;
    public boolean D0;
    public boolean E0;
    public final Rect F0;
    public final Rect G0;
    public final Paint H0;
    private Path I0;
    public mq6 J0;
    public final TLObject s0;
    public final String t0;
    public final int u0;
    public boolean v0;
    public final mm w0;
    public final jqa x0;
    public final int y0;
    public boolean z0;

    public cd8(Context context, PointF pointF, jqa jqaVar, String str, int i) {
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
        this.x0 = jqaVar;
        i46 i46Var = new i46(this, context);
        this.B0 = i46Var;
        addView(i46Var, rwe.c(-1.0f, -1));
        v43 v43Var = v43.h;
        this.w0 = new mm(i46Var, 0L, 500L, v43Var);
        this.A0 = new mm(i46Var, 0L, 350L, v43Var);
        this.y0 = i;
        Bitmap q = zbb.q(new ab4(str, (byte) 4), 1920, 1920, 0, false);
        this.C0 = q;
        if (q != null) {
            s(q);
        }
        k();
    }

    private String getImageFilter() {
        Point point = hl.q;
        int round = Math.round((Math.min(point.x, point.y) * 0.8f) / hl.p);
        return se4.n(round, round, "_");
    }

    @Override
    public final s44 a() {
        return new bd8(this, getContext());
    }

    public int getAnchor() {
        return this.u0;
    }

    public jqa getBaseSize() {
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
    public o99 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = getScale();
        float M = (hl.M(64.0f) / scaleX) + (scale * getMeasuredWidth());
        float M2 = (hl.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float scale2 = getScale() * getMeasuredWidth();
        getMeasuredHeight();
        getScale();
        hl.M(64.0f);
        float e = jl9.e(M, 2.0f, getPositionX(), scaleX);
        return new o99(e, jl9.e(M2, 2.0f, getPositionY(), scaleX), ((((hl.M(64.0f) / scaleX) + scale2) * scaleX) + e) - e, M2 * scaleX);
    }

    @Override
    public final void k() {
        jqa jqaVar = this.x0;
        float f = jqaVar.a / 2.0f;
        float f2 = jqaVar.b / 2.0f;
        mq6 mq6Var = this.J0;
        if (mq6Var != null) {
            f *= mq6Var.e;
            f2 *= mq6Var.f;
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
        jqa jqaVar = this.x0;
        float f = jqaVar.a;
        float f2 = jqaVar.b;
        mq6 mq6Var = this.J0;
        if (mq6Var != null) {
            f *= mq6Var.e;
            f2 *= mq6Var.f;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f, 1073741824), View.MeasureSpec.makeMeasureSpec((int) f2, 1073741824));
    }

    public final String q(int i) {
        TLObject tLObject = this.s0;
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.PhotoSize x = zc4.x(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false);
            try {
                zc4.H(i);
                return zc4.K(x, null, true, true).getAbsolutePath();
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
            j00 j00Var = new j00();
            j00Var.a = true;
            rwd a = f4f.a(new bib(j00Var));
            this.D0 = true;
            a.c(ms5.a(this.y0, bitmap)).addOnSuccessListener(new o28(this, (byte) 5)).addOnFailureListener(new rb8(this, bitmap, (byte) 1));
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

    public cd8(Context context, PointF pointF, jqa jqaVar, TLObject tLObject) {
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
        this.x0 = jqaVar;
        i46 i46Var = new i46(this, context);
        this.B0 = i46Var;
        addView(i46Var, rwe.c(-1.0f, -1));
        v43 v43Var = v43.h;
        this.w0 = new mm(i46Var, 0L, 500L, v43Var);
        this.A0 = new mm(i46Var, 0L, 350L, v43Var);
        k();
    }
}
