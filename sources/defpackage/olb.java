package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class olb extends ca4 {
    public final g4b A0;
    public final la6 B0;
    public final ImageReceiver C0;
    public final TLRPC.Document v0;
    public final Object w0;
    public final int x0;
    public boolean y0;
    public final hn z0;

    public olb(Context context, PointF pointF, float f, float f2, g4b g4bVar, TLRPC.Document document, Object obj) {
        super(context, pointF);
        this.x0 = -1;
        this.y0 = false;
        this.C0 = new ImageReceiver(null);
        setRotation(f);
        setScale(f2);
        this.v0 = document;
        this.A0 = g4bVar;
        this.w0 = obj;
        int i = 0;
        while (true) {
            if (i >= document.attributes.size()) {
                break;
            }
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                TLRPC.TL_maskCoords tL_maskCoords = documentAttribute.mask_coords;
                if (tL_maskCoords != null) {
                    this.x0 = tL_maskCoords.n;
                }
            } else {
                i++;
            }
        }
        la6 la6Var = new la6(this, context);
        this.B0 = la6Var;
        addView(la6Var, zdf.c(-1.0f, -1));
        this.z0 = new hn(la6Var, 0L, 500L, i83.h);
        ImageReceiver imageReceiver = this.C0;
        imageReceiver.V0 = true;
        imageReceiver.N0 = true;
        imageReceiver.o0(la6Var);
        this.C0.a0(qy5.b(document), null, qy5.c(kj4.x(document.thumbs, 90, false, null, false), document), null, "webp", obj, 1);
        this.C0.k1 = new uva(this, (byte) 17);
        k();
    }

    @Override
    public final ba4 a() {
        sj9 sj9Var = new sj9(this, getContext(), (byte) 2);
        sj9Var.r = new RectF();
        return sj9Var;
    }

    public int getAnchor() {
        return this.x0;
    }

    public g4b getBaseSize() {
        return this.A0;
    }

    public long getDuration() {
        ImageReceiver imageReceiver = this.C0;
        bi9 x = imageReceiver.x();
        if (x != null) {
            return x.n();
        }
        gn l = imageReceiver.l();
        if (l != null) {
            return l.d[4];
        }
        return 0L;
    }

    public Object getParentObject() {
        return this.w0;
    }

    @Override
    public yl9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.5f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new yl9((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    public TLRPC.Document getSticker() {
        return this.v0;
    }

    @Override
    public final void k() {
        g4b g4bVar = this.A0;
        setX(getPositionX() - (g4bVar.a / 2.0f));
        setY(getPositionY() - (g4bVar.b / 2.0f));
        m();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.C0.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.C0.J();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        g4b g4bVar = this.A0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) g4bVar.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) g4bVar.b, 1073741824));
    }

    public final void r(boolean z) {
        boolean z2 = !this.y0;
        this.y0 = z2;
        if (!z) {
            this.z0.f(z2, true);
        }
        this.B0.invalidate();
    }

    public void q(bi9 bi9Var) {
    }

    public olb(Context context, olb olbVar, PointF pointF) {
        this(context, pointF, olbVar.getRotation(), olbVar.getScale(), olbVar.A0, olbVar.v0, olbVar.w0);
        if (olbVar.y0) {
            r(false);
        }
    }
}
