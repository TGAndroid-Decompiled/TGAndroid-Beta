package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class rfb extends e74 {
    public final TLRPC.Document s0;
    public final Object t0;
    public final int u0;
    public boolean v0;
    public final gn w0;
    public final jya x0;
    public final bm6 y0;
    public final ImageReceiver z0;

    public rfb(Context context, PointF pointF, float f, float f2, jya jyaVar, TLRPC.Document document, Object obj) {
        super(context, pointF);
        this.u0 = -1;
        this.v0 = false;
        this.z0 = new ImageReceiver(null);
        setRotation(f);
        setScale(f2);
        this.s0 = document;
        this.x0 = jyaVar;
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
        bm6 bm6Var = new bm6(this, context);
        this.y0 = bm6Var;
        addView(bm6Var, n6f.c(-1.0f, -1));
        this.w0 = new gn(bm6Var, 0L, 500L, a73.h);
        ImageReceiver imageReceiver = this.z0;
        imageReceiver.S0 = true;
        imageReceiver.K0 = true;
        imageReceiver.n0(bm6Var);
        this.z0.Z(gu5.b(document), null, gu5.c(uf4.y(document.thumbs, 90, false, null, false), document), null, "webp", obj, 1);
        this.z0.h1 = new eea(this, (byte) 19);
        k();
    }

    @Override
    public final d74 a() {
        se9 se9Var = new se9(this, getContext(), (byte) 2);
        se9Var.r = new RectF();
        return se9Var;
    }

    public int getAnchor() {
        return this.u0;
    }

    public jya getBaseSize() {
        return this.x0;
    }

    public long getDuration() {
        ImageReceiver imageReceiver = this.z0;
        cd9 x = imageReceiver.x();
        if (x != null) {
            return x.n();
        }
        fn l = imageReceiver.l();
        if (l != null) {
            return l.d[4];
        }
        return 0L;
    }

    public Object getParentObject() {
        return this.t0;
    }

    @Override
    public yg9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.5f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new yg9((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    public TLRPC.Document getSticker() {
        return this.s0;
    }

    @Override
    public final void k() {
        jya jyaVar = this.x0;
        setX(getPositionX() - (jyaVar.a / 2.0f));
        setY(getPositionY() - (jyaVar.b / 2.0f));
        m();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.z0.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.z0.J();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        jya jyaVar = this.x0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) jyaVar.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) jyaVar.b, 1073741824));
    }

    public final void r(boolean z) {
        boolean z2 = !this.v0;
        this.v0 = z2;
        if (!z) {
            this.w0.g(z2, true);
        }
        this.y0.invalidate();
    }

    public void q(cd9 cd9Var) {
    }

    public rfb(Context context, rfb rfbVar, PointF pointF) {
        this(context, pointF, rfbVar.getRotation(), rfbVar.getScale(), rfbVar.x0, rfbVar.s0, rfbVar.t0);
        if (rfbVar.v0) {
            r(false);
        }
    }
}
