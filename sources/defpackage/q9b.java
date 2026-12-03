package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class q9b extends k64 {
    public final TLRPC.Document s0;
    public final Object t0;
    public final int u0;
    public boolean v0;
    public final um w0;
    public final gsa x0;
    public final b66 y0;
    public final ImageReceiver z0;

    public q9b(Context context, PointF pointF, float f, float f2, gsa gsaVar, TLRPC.Document document, Object obj) {
        super(context, pointF);
        this.u0 = -1;
        this.v0 = false;
        this.z0 = new ImageReceiver(null);
        setRotation(f);
        setScale(f2);
        this.s0 = document;
        this.x0 = gsaVar;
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
        b66 b66Var = new b66(this, context);
        this.y0 = b66Var;
        addView(b66Var, sye.c(-1.0f, -1));
        this.w0 = new um(b66Var, 0L, 500L, k63.h);
        ImageReceiver imageReceiver = this.z0;
        imageReceiver.S0 = true;
        imageReceiver.K0 = true;
        imageReceiver.p0(b66Var);
        this.z0.b0(er5.b(document), null, er5.c(qe4.x(document.thumbs, 90, false, null, false), document), null, "webp", obj, 1);
        this.z0.h1 = new xoa(this, (byte) 14);
        k();
    }

    @Override
    public final j64 a() {
        b99 b99Var = new b99(this, getContext(), (byte) 2);
        b99Var.r = new RectF();
        return b99Var;
    }

    public int getAnchor() {
        return this.u0;
    }

    public gsa getBaseSize() {
        return this.x0;
    }

    public long getDuration() {
        ImageReceiver imageReceiver = this.z0;
        l79 y = imageReceiver.y();
        if (y != null) {
            return y.n();
        }
        tm m = imageReceiver.m();
        if (m != null) {
            return m.d[4];
        }
        return 0L;
    }

    public Object getParentObject() {
        return this.t0;
    }

    @Override
    public jb9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.5f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new jb9((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    public TLRPC.Document getSticker() {
        return this.s0;
    }

    @Override
    public final void k() {
        gsa gsaVar = this.x0;
        setX(getPositionX() - (gsaVar.a / 2.0f));
        setY(getPositionY() - (gsaVar.b / 2.0f));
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
        gsa gsaVar = this.x0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) gsaVar.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) gsaVar.b, 1073741824));
    }

    public final void r(boolean z) {
        boolean z2 = !this.v0;
        this.v0 = z2;
        if (!z) {
            this.w0.f(z2, true);
        }
        this.y0.invalidate();
    }

    public void q(l79 l79Var) {
    }

    public q9b(Context context, q9b q9bVar, PointF pointF) {
        this(context, pointF, q9bVar.getRotation(), q9bVar.getScale(), q9bVar.x0, q9bVar.s0, q9bVar.t0);
        if (q9bVar.v0) {
            r(false);
        }
    }
}
