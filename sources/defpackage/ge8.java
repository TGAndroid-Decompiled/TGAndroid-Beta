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
public final class ge8 extends o54 {
    public final lm A0;
    public final f56 B0;
    public final Bitmap C0;
    public boolean D0;
    public boolean E0;
    public final Rect F0;
    public final Rect G0;
    public final Paint H0;
    private Path I0;
    public jr6 J0;
    public final TLObject s0;
    public final String t0;
    public final int u0;
    public boolean v0;
    public final lm w0;
    public final qra x0;
    public final int y0;
    public boolean z0;

    public ge8(Context context, PointF pointF, qra qraVar, String str, int i) {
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
        this.x0 = qraVar;
        f56 f56Var = new f56(this, context);
        this.B0 = f56Var;
        addView(f56Var, vxe.c(-1.0f, -1));
        q53 q53Var = q53.h;
        this.w0 = new lm(f56Var, 0L, 500L, q53Var);
        this.A0 = new lm(f56Var, 0L, 350L, q53Var);
        this.y0 = i;
        Bitmap q = ddb.q(new vb4(str, (byte) 4), 1920, 1920, 0, false);
        this.C0 = q;
        if (q != null) {
            s(q);
        }
        k();
    }

    private String getImageFilter() {
        Point point = gl.q;
        int round = Math.round((Math.min(point.x, point.y) * 0.8f) / gl.p);
        return nf4.n(round, round, "_");
    }

    @Override
    public final n54 a() {
        return new fe8(this, getContext());
    }

    public int getAnchor() {
        return this.u0;
    }

    public qra getBaseSize() {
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
    public ra9 getSelectionBounds() {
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
        float e = nm9.e(M, 2.0f, getPositionX(), scaleX);
        return new ra9(e, nm9.e(M2, 2.0f, getPositionY(), scaleX), ((((gl.M(64.0f) / scaleX) + scale2) * scaleX) + e) - e, M2 * scaleX);
    }

    @Override
    public final void k() {
        qra qraVar = this.x0;
        float f = qraVar.a / 2.0f;
        float f2 = qraVar.b / 2.0f;
        jr6 jr6Var = this.J0;
        if (jr6Var != null) {
            f *= jr6Var.e;
            f2 *= jr6Var.f;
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
        qra qraVar = this.x0;
        float f = qraVar.a;
        float f2 = qraVar.b;
        jr6 jr6Var = this.J0;
        if (jr6Var != null) {
            f *= jr6Var.e;
            f2 *= jr6Var.f;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f, 1073741824), View.MeasureSpec.makeMeasureSpec((int) f2, 1073741824));
    }

    public final String q(int i) {
        TLObject tLObject = this.s0;
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.PhotoSize x = ud4.x(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false);
            try {
                ud4.H(i);
                return ud4.L(x, null, true, true).getAbsolutePath();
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
        f56 f56Var = this.B0;
        if (f56Var != null) {
            f56Var.invalidate();
        }
    }

    public final void s(Bitmap bitmap) {
        if (!this.E0 && !this.D0 && bitmap != null && Build.VERSION.SDK_INT >= 24) {
            u00 u00Var = new u00();
            u00Var.a = true;
            vxd a = j5f.a(new hjb(u00Var));
            this.D0 = true;
            a.c(it5.a(this.y0, bitmap)).addOnSuccessListener(new s38(this, (byte) 5)).addOnFailureListener(new wc8(this, bitmap, (byte) 1));
        }
    }

    public final void t(boolean z) {
        boolean z2 = !this.z0;
        this.z0 = z2;
        if (!z) {
            this.A0.f(z2, true);
        }
        f56 f56Var = this.B0;
        if (f56Var != null) {
            f56Var.invalidate();
        }
    }

    public ge8(Context context, PointF pointF, qra qraVar, TLObject tLObject) {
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
        this.x0 = qraVar;
        f56 f56Var = new f56(this, context);
        this.B0 = f56Var;
        addView(f56Var, vxe.c(-1.0f, -1));
        q53 q53Var = q53.h;
        this.w0 = new lm(f56Var, 0L, 500L, q53Var);
        this.A0 = new lm(f56Var, 0L, 350L, q53Var);
        k();
    }
}
