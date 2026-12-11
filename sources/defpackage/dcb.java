package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class dcb extends p64 {
    public final TLRPC.Document s0;
    public final Object t0;
    public final int u0;
    public boolean v0;
    public final fn w0;
    public final wua x0;
    public final u76 y0;
    public final ImageReceiver z0;

    public dcb(Context context, PointF pointF, float f, float f2, wua wuaVar, TLRPC.Document document, Object obj) {
        super(context, pointF);
        this.u0 = -1;
        this.v0 = false;
        this.z0 = new ImageReceiver(null);
        setRotation(f);
        setScale(f2);
        this.s0 = document;
        this.x0 = wuaVar;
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
        u76 u76Var = new u76(this, context);
        this.y0 = u76Var;
        addView(u76Var, b1f.c(-1.0f, -1));
        this.w0 = new fn(u76Var, 0L, 500L, r63.h);
        ImageReceiver imageReceiver = this.z0;
        imageReceiver.S0 = true;
        imageReceiver.K0 = true;
        imageReceiver.p0(u76Var);
        this.z0.b0(vs5.b(document), null, vs5.c(gf4.x(document.thumbs, 90, false, null, false), document), null, "webp", obj, 1);
        this.z0.h1 = new una(this, (byte) 16);
        k();
    }

    @Override
    public final o64 a() {
        pb9 pb9Var = new pb9(this, getContext(), (byte) 2);
        pb9Var.r = new RectF();
        return pb9Var;
    }

    public int getAnchor() {
        return this.u0;
    }

    public wua getBaseSize() {
        return this.x0;
    }

    public long getDuration() {
        ImageReceiver imageReceiver = this.z0;
        z99 y = imageReceiver.y();
        if (y != null) {
            return y.n();
        }
        en m = imageReceiver.m();
        if (m != null) {
            return m.d[4];
        }
        return 0L;
    }

    public Object getParentObject() {
        return this.t0;
    }

    @Override
    public vd9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.5f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new vd9((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    public TLRPC.Document getSticker() {
        return this.s0;
    }

    @Override
    public final void k() {
        wua wuaVar = this.x0;
        setX(getPositionX() - (wuaVar.a / 2.0f));
        setY(getPositionY() - (wuaVar.b / 2.0f));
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
        wua wuaVar = this.x0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) wuaVar.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) wuaVar.b, 1073741824));
    }

    public final void r(boolean z) {
        boolean z2 = !this.v0;
        this.v0 = z2;
        if (!z) {
            this.w0.f(z2, true);
        }
        this.y0.invalidate();
    }

    public void q(z99 z99Var) {
    }

    public dcb(Context context, dcb dcbVar, PointF pointF) {
        this(context, pointF, dcbVar.getRotation(), dcbVar.getScale(), dcbVar.x0, dcbVar.s0, dcbVar.t0);
        if (dcbVar.v0) {
            r(false);
        }
    }
}
