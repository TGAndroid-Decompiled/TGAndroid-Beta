package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class nmb extends hb4 {
    public final d5b A0;
    public final ff6 B0;
    public final ImageReceiver C0;
    public final TLRPC.Document v0;
    public final Object w0;
    public final int x0;
    public boolean y0;
    public final io z0;

    public nmb(Context context, PointF pointF, float f, float f2, d5b d5bVar, TLRPC.Document document, Object obj) {
        super(context, pointF);
        this.x0 = -1;
        this.y0 = false;
        this.C0 = new ImageReceiver(null);
        setRotation(f);
        setScale(f2);
        this.v0 = document;
        this.A0 = d5bVar;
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
        ff6 ff6Var = new ff6(this, context);
        this.B0 = ff6Var;
        addView(ff6Var, eff.c(-1.0f, -1));
        this.z0 = new io(ff6Var, 0L, 500L, k93.h);
        ImageReceiver imageReceiver = this.C0;
        imageReceiver.V0 = true;
        imageReceiver.N0 = true;
        imageReceiver.o0(ff6Var);
        this.C0.a0(tz5.b(document), null, tz5.c(mk4.y(document.thumbs, 90, false, null, false), document), null, "webp", obj, 1);
        this.C0.k1 = new cka(this, (byte) 20);
        k();
    }

    @Override
    public final gb4 a() {
        mk9 mk9Var = new mk9(this, getContext(), (byte) 2);
        mk9Var.r = new RectF();
        return mk9Var;
    }

    public int getAnchor() {
        return this.x0;
    }

    public d5b getBaseSize() {
        return this.A0;
    }

    public long getDuration() {
        ImageReceiver imageReceiver = this.C0;
        vi9 x = imageReceiver.x();
        if (x != null) {
            return x.n();
        }
        ho l = imageReceiver.l();
        if (l != null) {
            return l.d[4];
        }
        return 0L;
    }

    public Object getParentObject() {
        return this.w0;
    }

    @Override
    public sm9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.5f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new sm9((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    public TLRPC.Document getSticker() {
        return this.v0;
    }

    @Override
    public final void k() {
        d5b d5bVar = this.A0;
        setX(getPositionX() - (d5bVar.a / 2.0f));
        setY(getPositionY() - (d5bVar.b / 2.0f));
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
        d5b d5bVar = this.A0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) d5bVar.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) d5bVar.b, 1073741824));
    }

    public final void r(boolean z) {
        boolean z2 = !this.y0;
        this.y0 = z2;
        if (!z) {
            this.z0.g(z2, true);
        }
        this.B0.invalidate();
    }

    public void q(vi9 vi9Var) {
    }

    public nmb(Context context, nmb nmbVar, PointF pointF) {
        this(context, pointF, nmbVar.getRotation(), nmbVar.getScale(), nmbVar.A0, nmbVar.v0, nmbVar.w0);
        if (nmbVar.y0) {
            r(false);
        }
    }
}
