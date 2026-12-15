package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class qdb extends e74 {
    public final TLRPC.Document s0;
    public final Object t0;
    public final int u0;
    public boolean v0;
    public final gn w0;
    public final ewa x0;
    public final q86 y0;
    public final ImageReceiver z0;

    public qdb(Context context, PointF pointF, float f, float f2, ewa ewaVar, TLRPC.Document document, Object obj) {
        super(context, pointF);
        this.u0 = -1;
        this.v0 = false;
        this.z0 = new ImageReceiver(null);
        setRotation(f);
        setScale(f2);
        this.s0 = document;
        this.x0 = ewaVar;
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
        q86 q86Var = new q86(this, context);
        this.y0 = q86Var;
        addView(q86Var, x2f.c(-1.0f, -1));
        this.w0 = new gn(q86Var, 0L, 500L, f73.h);
        ImageReceiver imageReceiver = this.z0;
        imageReceiver.S0 = true;
        imageReceiver.K0 = true;
        imageReceiver.p0(q86Var);
        this.z0.b0(qt5.b(document), null, qt5.c(uf4.x(document.thumbs, 90, false, null, false), document), null, "webp", obj, 1);
        this.z0.h1 = new jpa(this, (byte) 15);
        k();
    }

    @Override
    public final d74 a() {
        qc9 qc9Var = new qc9(this, getContext(), (byte) 2);
        qc9Var.r = new RectF();
        return qc9Var;
    }

    public int getAnchor() {
        return this.u0;
    }

    public ewa getBaseSize() {
        return this.x0;
    }

    public long getDuration() {
        ImageReceiver imageReceiver = this.z0;
        ab9 y = imageReceiver.y();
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
    public xe9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.5f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new xe9((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    public TLRPC.Document getSticker() {
        return this.s0;
    }

    @Override
    public final void k() {
        ewa ewaVar = this.x0;
        setX(getPositionX() - (ewaVar.a / 2.0f));
        setY(getPositionY() - (ewaVar.b / 2.0f));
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
        ewa ewaVar = this.x0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) ewaVar.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) ewaVar.b, 1073741824));
    }

    public final void r(boolean z) {
        boolean z2 = !this.v0;
        this.v0 = z2;
        if (!z) {
            this.w0.f(z2, true);
        }
        this.y0.invalidate();
    }

    public void q(ab9 ab9Var) {
    }

    public qdb(Context context, qdb qdbVar, PointF pointF) {
        this(context, pointF, qdbVar.getRotation(), qdbVar.getScale(), qdbVar.x0, qdbVar.s0, qdbVar.t0);
        if (qdbVar.v0) {
            r(false);
        }
    }
}
