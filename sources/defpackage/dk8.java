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
public final class dk8 extends e74 {
    public final gn A0;
    public final bm6 B0;
    public final Bitmap C0;
    public boolean D0;
    public boolean E0;
    public final Rect F0;
    public final Rect G0;
    public final Paint H0;
    private Path I0;
    public ov6 J0;
    public final TLObject s0;
    public final String t0;
    public final int u0;
    public boolean v0;
    public final gn w0;
    public final jya x0;
    public final int y0;
    public boolean z0;

    public dk8(Context context, PointF pointF, jya jyaVar, String str, int i) {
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
        this.x0 = jyaVar;
        bm6 bm6Var = new bm6(this, context);
        this.B0 = bm6Var;
        addView(bm6Var, o6f.c(-1.0f, -1));
        a73 a73Var = a73.h;
        this.w0 = new gn(bm6Var, 0L, 500L, a73Var);
        this.A0 = new gn(bm6Var, 0L, 350L, a73Var);
        this.y0 = i;
        Bitmap q = hkb.q(new vd4(str, (byte) 4), 1920, 1920, 0, false);
        this.C0 = q;
        if (q != null) {
            s(q);
        }
        k();
    }

    private String getImageFilter() {
        Point point = bm.q;
        int round = Math.round((Math.min(point.x, point.y) * 0.8f) / bm.p);
        return ho4.m(round, round, "_");
    }

    @Override
    public final d74 a() {
        return new ck8(this, getContext());
    }

    public int getAnchor() {
        return this.u0;
    }

    public jya getBaseSize() {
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
    public yg9 getSelectionBounds() {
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
        float e = nu9.e(M, 2.0f, getPositionX(), scaleX);
        return new yg9(e, nu9.e(M2, 2.0f, getPositionY(), scaleX), ((((bm.M(64.0f) / scaleX) + scale2) * scaleX) + e) - e, M2 * scaleX);
    }

    @Override
    public final void k() {
        jya jyaVar = this.x0;
        float f = jyaVar.a / 2.0f;
        float f2 = jyaVar.b / 2.0f;
        ov6 ov6Var = this.J0;
        if (ov6Var != null) {
            f *= ov6Var.e;
            f2 *= ov6Var.f;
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
        jya jyaVar = this.x0;
        float f = jyaVar.a;
        float f2 = jyaVar.b;
        ov6 ov6Var = this.J0;
        if (ov6Var != null) {
            f *= ov6Var.e;
            f2 *= ov6Var.f;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f, 1073741824), View.MeasureSpec.makeMeasureSpec((int) f2, 1073741824));
    }

    public final String q(int i) {
        TLObject tLObject = this.s0;
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.PhotoSize y = uf4.y(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false);
            try {
                uf4.I(i);
                return uf4.M(y, null, true, true).getAbsolutePath();
            } catch (Exception unused) {
            }
        }
        return this.t0;
    }

    public final void r(boolean z) {
        boolean z2 = !this.v0;
        this.v0 = z2;
        if (!z) {
            this.w0.g(z2, true);
        }
        bm6 bm6Var = this.B0;
        if (bm6Var != null) {
            bm6Var.invalidate();
        }
    }

    public final void s(Bitmap bitmap) {
        if (!this.E0 && !this.D0 && bitmap != null && Build.VERSION.SDK_INT >= 24) {
            r10 r10Var = new r10();
            r10Var.a = true;
            p6e a = fef.a(new rqb(r10Var));
            this.D0 = true;
            a.d(fx5.a(this.y0, bitmap)).addOnSuccessListener(new e78(this, (byte) 8)).addOnFailureListener(new if8(this, bitmap, (byte) 4));
        }
    }

    public final void t(boolean z) {
        boolean z2 = !this.z0;
        this.z0 = z2;
        if (!z) {
            this.A0.g(z2, true);
        }
        bm6 bm6Var = this.B0;
        if (bm6Var != null) {
            bm6Var.invalidate();
        }
    }

    public dk8(Context context, PointF pointF, jya jyaVar, TLObject tLObject) {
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
        this.x0 = jyaVar;
        bm6 bm6Var = new bm6(this, context);
        this.B0 = bm6Var;
        addView(bm6Var, o6f.c(-1.0f, -1));
        a73 a73Var = a73.h;
        this.w0 = new gn(bm6Var, 0L, 500L, a73Var);
        this.A0 = new gn(bm6Var, 0L, 350L, a73Var);
        k();
    }
}
