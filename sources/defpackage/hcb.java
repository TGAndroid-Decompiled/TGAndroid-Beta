package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class hcb extends r64 {
    public final TLRPC.Document s0;
    public final Object t0;
    public final int u0;
    public boolean v0;
    public final gn w0;
    public final cva x0;
    public final i46 y0;
    public final ImageReceiver z0;

    public hcb(Context context, PointF pointF, float f, float f2, cva cvaVar, TLRPC.Document document, Object obj) {
        super(context, pointF);
        this.u0 = -1;
        this.v0 = false;
        this.z0 = new ImageReceiver(null);
        setRotation(f);
        setScale(f2);
        this.s0 = document;
        this.x0 = cvaVar;
        this.t0 = obj;
        int i = 0;
        while (true) {
            if (i >= document.attributes.size()) {
                break;
            }
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                TLRPC.TL_maskCoords tL_maskCoords = documentAttribute.mask_coords;
                if (tL_maskCoords != null) {
                    this.u0 = tL_maskCoords.n;
                }
            } else {
                i++;
            }
        }
        i46 i46Var = new i46(this, context);
        this.y0 = i46Var;
        addView(i46Var, k1f.c(-1.0f, -1));
        this.w0 = new gn(i46Var, 0L, 500L, t63.h);
        ImageReceiver imageReceiver = this.z0;
        imageReceiver.S0 = true;
        imageReceiver.K0 = true;
        imageReceiver.p0(i46Var);
        this.z0.b0(ws5.b(document), null, ws5.c(hf4.x(document.thumbs, 90, false, null, false), document), null, "webp", obj, 1);
        this.z0.h1 = new hoa(this, (byte) 15);
        k();
    }

    @Override
    public final q64 a() {
        yb9 yb9Var = new yb9(this, getContext(), (byte) 2);
        yb9Var.r = new RectF();
        return yb9Var;
    }

    public int getAnchor() {
        return this.u0;
    }

    public cva getBaseSize() {
        return this.x0;
    }

    public long getDuration() {
        ImageReceiver imageReceiver = this.z0;
        ia9 y = imageReceiver.y();
        if (y != null) {
            return y.n();
        }
        fn m = imageReceiver.m();
        if (m != null) {
            return m.d[4];
        }
        return 0L;
    }

    public Object getParentObject() {
        return this.t0;
    }

    @Override
    public ee9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.5f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new ee9((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    public TLRPC.Document getSticker() {
        return this.s0;
    }

    @Override
    public final void k() {
        cva cvaVar = this.x0;
        setX(getPositionX() - (cvaVar.a / 2.0f));
        setY(getPositionY() - (cvaVar.b / 2.0f));
        m();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.z0.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.z0.K();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        cva cvaVar = this.x0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) cvaVar.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) cvaVar.b, 1073741824));
    }

    public final void r(boolean z) {
        boolean z2 = !this.v0;
        this.v0 = z2;
        if (!z) {
            this.w0.f(z2, true);
        }
        this.y0.invalidate();
    }

    public void q(ia9 ia9Var) {
    }

    public hcb(Context context, hcb hcbVar, PointF pointF) {
        this(context, pointF, hcbVar.getRotation(), hcbVar.getScale(), hcbVar.x0, hcbVar.s0, hcbVar.t0);
        if (hcbVar.v0) {
            r(false);
        }
    }
}
