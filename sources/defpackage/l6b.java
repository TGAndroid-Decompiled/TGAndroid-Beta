package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class l6b extends q44 {
    public final TLRPC.Document s0;
    public final Object t0;
    public final int u0;
    public boolean v0;
    public final lm w0;
    public final cpa x0;
    public final f36 y0;
    public final ImageReceiver z0;

    public l6b(Context context, PointF pointF, float f, float f2, cpa cpaVar, TLRPC.Document document, Object obj) {
        super(context, pointF);
        this.u0 = -1;
        this.v0 = false;
        this.z0 = new ImageReceiver(null);
        setRotation(f);
        setScale(f2);
        this.s0 = document;
        this.x0 = cpaVar;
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
        f36 f36Var = new f36(this, context);
        this.y0 = f36Var;
        addView(f36Var, que.c(-1.0f, -1));
        this.w0 = new lm(f36Var, 0L, 500L, t43.h);
        ImageReceiver imageReceiver = this.z0;
        imageReceiver.S0 = true;
        imageReceiver.K0 = true;
        imageReceiver.p0(f36Var);
        this.z0.b0(io5.b(document), null, io5.c(tc4.x(document.thumbs, 90, false, null, false), document), null, "webp", obj, 1);
        this.z0.h1 = new qia(this, (byte) 15);
        k();
    }

    @Override
    public final p44 a() {
        z59 z59Var = new z59(this, getContext(), (byte) 2);
        z59Var.r = new RectF();
        return z59Var;
    }

    public int getAnchor() {
        return this.u0;
    }

    public cpa getBaseSize() {
        return this.x0;
    }

    public long getDuration() {
        ImageReceiver imageReceiver = this.z0;
        j49 y = imageReceiver.y();
        if (y != null) {
            return y.m();
        }
        km m = imageReceiver.m();
        if (m != null) {
            return m.d[4];
        }
        return 0L;
    }

    public Object getParentObject() {
        return this.t0;
    }

    @Override
    public i89 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.5f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new i89((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    public TLRPC.Document getSticker() {
        return this.s0;
    }

    @Override
    public final void k() {
        cpa cpaVar = this.x0;
        setX(getPositionX() - (cpaVar.a / 2.0f));
        setY(getPositionY() - (cpaVar.b / 2.0f));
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
        cpa cpaVar = this.x0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) cpaVar.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) cpaVar.b, 1073741824));
    }

    public final void r(boolean z) {
        boolean z2 = !this.v0;
        this.v0 = z2;
        if (!z) {
            this.w0.f(z2, true);
        }
        this.y0.invalidate();
    }

    public void q(j49 j49Var) {
    }

    public l6b(Context context, l6b l6bVar, PointF pointF) {
        this(context, pointF, l6bVar.getRotation(), l6bVar.getScale(), l6bVar.x0, l6bVar.s0, l6bVar.t0);
        if (l6bVar.v0) {
            r(false);
        }
    }
}
