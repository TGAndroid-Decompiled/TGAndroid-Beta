package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class s6b extends m54 {
    public final TLRPC.Document s0;
    public final Object t0;
    public final int u0;
    public boolean v0;
    public final mn w0;
    public final kpa x0;
    public final a46 y0;
    public final ImageReceiver z0;

    public s6b(Context context, PointF pointF, float f, float f2, kpa kpaVar, TLRPC.Document document, Object obj) {
        super(context, pointF);
        this.u0 = -1;
        this.v0 = false;
        this.z0 = new ImageReceiver(null);
        setRotation(f);
        setScale(f2);
        this.s0 = document;
        this.x0 = kpaVar;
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
        a46 a46Var = new a46(this, context);
        this.y0 = a46Var;
        addView(a46Var, dve.c(-1.0f, -1));
        this.w0 = new mn(a46Var, 0L, 500L, r53.h);
        ImageReceiver imageReceiver = this.z0;
        imageReceiver.S0 = true;
        imageReceiver.K0 = true;
        imageReceiver.p0(a46Var);
        this.z0.b0(ep5.b(document), null, ep5.c(ad4.w(document.thumbs, 90, false, null, false), document), null, "webp", obj, 1);
        this.z0.h1 = new eha(this, (byte) 17);
        k();
    }

    @Override
    public final l54 a() {
        h69 h69Var = new h69(this, getContext(), (byte) 2);
        h69Var.r = new RectF();
        return h69Var;
    }

    public int getAnchor() {
        return this.u0;
    }

    public kpa getBaseSize() {
        return this.x0;
    }

    public long getDuration() {
        ImageReceiver imageReceiver = this.z0;
        q49 y = imageReceiver.y();
        if (y != null) {
            return y.m();
        }
        ln m = imageReceiver.m();
        if (m != null) {
            return m.d[4];
        }
        return 0L;
    }

    public Object getParentObject() {
        return this.t0;
    }

    @Override
    public p89 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.5f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new p89((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    public TLRPC.Document getSticker() {
        return this.s0;
    }

    @Override
    public final void k() {
        kpa kpaVar = this.x0;
        setX(getPositionX() - (kpaVar.a / 2.0f));
        setY(getPositionY() - (kpaVar.b / 2.0f));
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
        kpa kpaVar = this.x0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) kpaVar.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) kpaVar.b, 1073741824));
    }

    public final void r(boolean z) {
        boolean z2 = !this.v0;
        this.v0 = z2;
        if (!z) {
            this.w0.f(z2, true);
        }
        this.y0.invalidate();
    }

    public void q(q49 q49Var) {
    }

    public s6b(Context context, s6b s6bVar, PointF pointF) {
        this(context, pointF, s6bVar.getRotation(), s6bVar.getScale(), s6bVar.x0, s6bVar.s0, s6bVar.t0);
        if (s6bVar.v0) {
            r(false);
        }
    }
}
