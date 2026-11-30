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
public final class vb8 extends q44 {
    public final lm A0;
    public final f36 B0;
    public final Bitmap C0;
    public boolean D0;
    public boolean E0;
    public final Rect F0;
    public final Rect G0;
    public final Paint H0;
    private Path I0;
    public jp6 J0;
    public final TLObject s0;
    public final String t0;
    public final int u0;
    public boolean v0;
    public final lm w0;
    public final cpa x0;
    public final int y0;
    public boolean z0;

    public vb8(Context context, PointF pointF, cpa cpaVar, String str, int i) {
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
        this.x0 = cpaVar;
        f36 f36Var = new f36(this, context);
        this.B0 = f36Var;
        addView(f36Var, que.c(-1.0f, -1));
        t43 t43Var = t43.h;
        this.w0 = new lm(f36Var, 0L, 500L, t43Var);
        this.A0 = new lm(f36Var, 0L, 350L, t43Var);
        this.y0 = i;
        Bitmap q = rab.q(new ua4(str, (byte) 4), 1920, 1920, 0, false);
        this.C0 = q;
        if (q != null) {
            s(q);
        }
        k();
    }

    private String getImageFilter() {
        Point point = gl.q;
        int round = Math.round((Math.min(point.x, point.y) * 0.8f) / gl.p);
        return me4.m(round, round, "_");
    }

    @Override
    public final p44 a() {
        return new ub8(this, getContext());
    }

    public int getAnchor() {
        return this.u0;
    }

    public cpa getBaseSize() {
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
    public i89 getSelectionBounds() {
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
        float e = ck9.e(M, 2.0f, getPositionX(), scaleX);
        return new i89(e, ck9.e(M2, 2.0f, getPositionY(), scaleX), ((((gl.M(64.0f) / scaleX) + scale2) * scaleX) + e) - e, M2 * scaleX);
    }

    @Override
    public final void k() {
        cpa cpaVar = this.x0;
        float f = cpaVar.a / 2.0f;
        float f2 = cpaVar.b / 2.0f;
        jp6 jp6Var = this.J0;
        if (jp6Var != null) {
            f *= jp6Var.e;
            f2 *= jp6Var.f;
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
        cpa cpaVar = this.x0;
        float f = cpaVar.a;
        float f2 = cpaVar.b;
        jp6 jp6Var = this.J0;
        if (jp6Var != null) {
            f *= jp6Var.e;
            f2 *= jp6Var.f;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f, 1073741824), View.MeasureSpec.makeMeasureSpec((int) f2, 1073741824));
    }

    public final String q(int i) {
        TLObject tLObject = this.s0;
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.PhotoSize x = tc4.x(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false);
            try {
                tc4.H(i);
                return tc4.K(x, null, true, true).getAbsolutePath();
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
        f36 f36Var = this.B0;
        if (f36Var != null) {
            f36Var.invalidate();
        }
    }

    public final void s(Bitmap bitmap) {
        if (!this.E0 && !this.D0 && bitmap != null && Build.VERSION.SDK_INT >= 24) {
            j00 j00Var = new j00();
            j00Var.a = true;
            yud a = k2f.a(new ugb(j00Var));
            this.D0 = true;
            a.c(ir5.a(this.y0, bitmap)).addOnSuccessListener(new t08(this, (byte) 6)).addOnFailureListener(new ka8(this, bitmap, (byte) 1));
        }
    }

    public final void t(boolean z) {
        boolean z2 = !this.z0;
        this.z0 = z2;
        if (!z) {
            this.A0.f(z2, true);
        }
        f36 f36Var = this.B0;
        if (f36Var != null) {
            f36Var.invalidate();
        }
    }

    public vb8(Context context, PointF pointF, cpa cpaVar, TLObject tLObject) {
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
        this.x0 = cpaVar;
        f36 f36Var = new f36(this, context);
        this.B0 = f36Var;
        addView(f36Var, que.c(-1.0f, -1));
        t43 t43Var = t43.h;
        this.w0 = new lm(f36Var, 0L, 500L, t43Var);
        this.A0 = new lm(f36Var, 0L, 350L, t43Var);
        k();
    }
}
