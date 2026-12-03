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
public final class ve8 extends j64 {
    public final tm A0;
    public final z56 B0;
    public final Bitmap C0;
    public boolean D0;
    public boolean E0;
    public final Rect F0;
    public final Rect G0;
    public final Paint H0;
    private Path I0;
    public cs6 J0;
    public final TLObject s0;
    public final String t0;
    public final int u0;
    public boolean v0;
    public final tm w0;
    public final fsa x0;
    public final int y0;
    public boolean z0;

    public ve8(Context context, PointF pointF, fsa fsaVar, String str, int i) {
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
        this.x0 = fsaVar;
        z56 z56Var = new z56(this, context);
        this.B0 = z56Var;
        addView(z56Var, sye.c(-1.0f, -1));
        j63 j63Var = j63.h;
        this.w0 = new tm(z56Var, 0L, 500L, j63Var);
        this.A0 = new tm(z56Var, 0L, 350L, j63Var);
        this.y0 = i;
        Bitmap q = vdb.q(new pc4(str, (byte) 4), 1920, 1920, 0, false);
        this.C0 = q;
        if (q != null) {
            s(q);
        }
        k();
    }

    private String getImageFilter() {
        Point point = ol.q;
        int round = Math.round((Math.min(point.x, point.y) * 0.8f) / ol.p);
        return ig4.m(round, round, "_");
    }

    @Override
    public final i64 a() {
        return new ue8(this, getContext());
    }

    public int getAnchor() {
        return this.u0;
    }

    public fsa getBaseSize() {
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
    public ib9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = getScale();
        float M = (ol.M(64.0f) / scaleX) + (scale * getMeasuredWidth());
        float M2 = (ol.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float scale2 = getScale() * getMeasuredWidth();
        getMeasuredHeight();
        getScale();
        ol.M(64.0f);
        float e = cn9.e(M, 2.0f, getPositionX(), scaleX);
        return new ib9(e, cn9.e(M2, 2.0f, getPositionY(), scaleX), ((((ol.M(64.0f) / scaleX) + scale2) * scaleX) + e) - e, M2 * scaleX);
    }

    @Override
    public final void k() {
        fsa fsaVar = this.x0;
        float f = fsaVar.a / 2.0f;
        float f2 = fsaVar.b / 2.0f;
        cs6 cs6Var = this.J0;
        if (cs6Var != null) {
            f *= cs6Var.e;
            f2 *= cs6Var.f;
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
        fsa fsaVar = this.x0;
        float f = fsaVar.a;
        float f2 = fsaVar.b;
        cs6 cs6Var = this.J0;
        if (cs6Var != null) {
            f *= cs6Var.e;
            f2 *= cs6Var.f;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f, 1073741824), View.MeasureSpec.makeMeasureSpec((int) f2, 1073741824));
    }

    public final String q(int i) {
        TLObject tLObject = this.s0;
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.PhotoSize x = pe4.x(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false);
            try {
                pe4.H(i);
                return pe4.L(x, null, true, true).getAbsolutePath();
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
        z56 z56Var = this.B0;
        if (z56Var != null) {
            z56Var.invalidate();
        }
    }

    public final void s(Bitmap bitmap) {
        if (!this.E0 && !this.D0 && bitmap != null && Build.VERSION.SDK_INT >= 24) {
            h10 h10Var = new h10();
            h10Var.a = true;
            uyd a = h6f.a(new zjb(h10Var));
            this.D0 = true;
            a.c(cu5.a(this.y0, bitmap)).addOnSuccessListener(new h48(this, (byte) 5)).addOnFailureListener(new ld8(this, bitmap, (byte) 1));
        }
    }

    public final void t(boolean z) {
        boolean z2 = !this.z0;
        this.z0 = z2;
        if (!z) {
            this.A0.f(z2, true);
        }
        z56 z56Var = this.B0;
        if (z56Var != null) {
            z56Var.invalidate();
        }
    }

    public ve8(Context context, PointF pointF, fsa fsaVar, TLObject tLObject) {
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
        this.x0 = fsaVar;
        z56 z56Var = new z56(this, context);
        this.B0 = z56Var;
        addView(z56Var, sye.c(-1.0f, -1));
        j63 j63Var = j63.h;
        this.w0 = new tm(z56Var, 0L, 500L, j63Var);
        this.A0 = new tm(z56Var, 0L, 350L, j63Var);
        k();
    }
}
