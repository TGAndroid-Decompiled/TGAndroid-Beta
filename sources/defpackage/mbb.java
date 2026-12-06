package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class mbb extends n64 {
    public final TLRPC.Document s0;
    public final Object t0;
    public final int u0;
    public boolean v0;
    public final zm w0;
    public final fua x0;
    public final p66 y0;
    public final ImageReceiver z0;

    public mbb(Context context, PointF pointF, float f, float f2, fua fuaVar, TLRPC.Document document, Object obj) {
        super(context, pointF);
        this.u0 = -1;
        this.v0 = false;
        this.z0 = new ImageReceiver(null);
        setRotation(f);
        setScale(f2);
        this.s0 = document;
        this.x0 = fuaVar;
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
        p66 p66Var = new p66(this, context);
        this.y0 = p66Var;
        addView(p66Var, n0f.c(-1.0f, -1));
        this.w0 = new zm(p66Var, 0L, 500L, n63.h);
        ImageReceiver imageReceiver = this.z0;
        imageReceiver.S0 = true;
        imageReceiver.K0 = true;
        imageReceiver.p0(p66Var);
        this.z0.b0(sr5.b(document), null, sr5.c(df4.x(document.thumbs, 90, false, null, false), document), null, "webp", obj, 1);
        this.z0.h1 = new rqa(this, (byte) 14);
        k();
    }

    @Override
    public final m64 a() {
        sa9 sa9Var = new sa9(this, getContext(), (byte) 2);
        sa9Var.r = new RectF();
        return sa9Var;
    }

    public int getAnchor() {
        return this.u0;
    }

    public fua getBaseSize() {
        return this.x0;
    }

    public long getDuration() {
        ImageReceiver imageReceiver = this.z0;
        d99 y = imageReceiver.y();
        if (y != null) {
            return y.n();
        }
        ym m = imageReceiver.m();
        if (m != null) {
            return m.d[4];
        }
        return 0L;
    }

    public Object getParentObject() {
        return this.t0;
    }

    @Override
    public zc9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.5f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new zc9((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    public TLRPC.Document getSticker() {
        return this.s0;
    }

    @Override
    public final void k() {
        fua fuaVar = this.x0;
        setX(getPositionX() - (fuaVar.a / 2.0f));
        setY(getPositionY() - (fuaVar.b / 2.0f));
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
        fua fuaVar = this.x0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) fuaVar.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) fuaVar.b, 1073741824));
    }

    public final void r(boolean z) {
        boolean z2 = !this.v0;
        this.v0 = z2;
        if (!z) {
            this.w0.f(z2, true);
        }
        this.y0.invalidate();
    }

    public void q(d99 d99Var) {
    }

    public mbb(Context context, mbb mbbVar, PointF pointF) {
        this(context, pointF, mbbVar.getRotation(), mbbVar.getScale(), mbbVar.x0, mbbVar.s0, mbbVar.t0);
        if (mbbVar.v0) {
            r(false);
        }
    }
}
