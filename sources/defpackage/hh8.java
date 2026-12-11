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
public final class hh8 extends p64 {
    public final fn A0;
    public final u76 B0;
    public final Bitmap C0;
    public boolean D0;
    public boolean E0;
    public final Rect F0;
    public final Rect G0;
    public final Paint H0;
    private Path I0;
    public nt6 J0;
    public final TLObject s0;
    public final String t0;
    public final int u0;
    public boolean v0;
    public final fn w0;
    public final wua x0;
    public final int y0;
    public boolean z0;

    public hh8(Context context, PointF pointF, wua wuaVar, String str, int i) {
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
        this.x0 = wuaVar;
        u76 u76Var = new u76(this, context);
        this.B0 = u76Var;
        addView(u76Var, b1f.c(-1.0f, -1));
        r63 r63Var = r63.h;
        this.w0 = new fn(u76Var, 0L, 500L, r63Var);
        this.A0 = new fn(u76Var, 0L, 350L, r63Var);
        this.y0 = i;
        Bitmap q = kgb.q(new hd4(str, (byte) 4), 1920, 1920, 0, false);
        this.C0 = q;
        if (q != null) {
            s(q);
        }
        k();
    }

    private String getImageFilter() {
        Point point = am.q;
        int round = Math.round((Math.min(point.x, point.y) * 0.8f) / am.p);
        return ah4.m(round, round, "_");
    }

    @Override
    public final o64 a() {
        return new gh8(this, getContext());
    }

    public int getAnchor() {
        return this.u0;
    }

    public wua getBaseSize() {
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
    public vd9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = getScale();
        float M = (am.M(64.0f) / scaleX) + (scale * getMeasuredWidth());
        float M2 = (am.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float scale2 = getScale() * getMeasuredWidth();
        getMeasuredHeight();
        getScale();
        am.M(64.0f);
        float e = gp9.e(M, 2.0f, getPositionX(), scaleX);
        return new vd9(e, gp9.e(M2, 2.0f, getPositionY(), scaleX), ((((am.M(64.0f) / scaleX) + scale2) * scaleX) + e) - e, M2 * scaleX);
    }

    @Override
    public final void k() {
        wua wuaVar = this.x0;
        float f = wuaVar.a / 2.0f;
        float f2 = wuaVar.b / 2.0f;
        nt6 nt6Var = this.J0;
        if (nt6Var != null) {
            f *= nt6Var.e;
            f2 *= nt6Var.f;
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
        wua wuaVar = this.x0;
        float f = wuaVar.a;
        float f2 = wuaVar.b;
        nt6 nt6Var = this.J0;
        if (nt6Var != null) {
            f *= nt6Var.e;
            f2 *= nt6Var.f;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f, 1073741824), View.MeasureSpec.makeMeasureSpec((int) f2, 1073741824));
    }

    public final String q(int i) {
        TLObject tLObject = this.s0;
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.PhotoSize x = gf4.x(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false);
            try {
                gf4.H(i);
                return gf4.L(x, null, true, true).getAbsolutePath();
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
        u76 u76Var = this.B0;
        if (u76Var != null) {
            u76Var.invalidate();
        }
    }

    public final void s(Bitmap bitmap) {
        if (!this.E0 && !this.D0 && bitmap != null && Build.VERSION.SDK_INT >= 24) {
            r10 r10Var = new r10();
            r10Var.a = true;
            a1e a = r8f.a(new mmb(r10Var));
            this.D0 = true;
            a.c(vv5.a(this.y0, bitmap)).addOnSuccessListener(new e68(this, (byte) 6)).addOnFailureListener(new ld8(this, bitmap, (byte) 2));
        }
    }

    public final void t(boolean z) {
        boolean z2 = !this.z0;
        this.z0 = z2;
        if (!z) {
            this.A0.f(z2, true);
        }
        u76 u76Var = this.B0;
        if (u76Var != null) {
            u76Var.invalidate();
        }
    }

    public hh8(Context context, PointF pointF, wua wuaVar, TLObject tLObject) {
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
        this.x0 = wuaVar;
        u76 u76Var = new u76(this, context);
        this.B0 = u76Var;
        addView(u76Var, b1f.c(-1.0f, -1));
        r63 r63Var = r63.h;
        this.w0 = new fn(u76Var, 0L, 500L, r63Var);
        this.A0 = new fn(u76Var, 0L, 350L, r63Var);
        k();
    }
}
