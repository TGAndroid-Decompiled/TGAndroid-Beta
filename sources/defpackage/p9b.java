package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class p9b extends j64 {
    public final TLRPC.Document s0;
    public final Object t0;
    public final int u0;
    public boolean v0;
    public final tm w0;
    public final fsa x0;
    public final z56 y0;
    public final ImageReceiver z0;

    public p9b(Context context, PointF pointF, float f, float f2, fsa fsaVar, TLRPC.Document document, Object obj) {
        super(context, pointF);
        this.u0 = -1;
        this.v0 = false;
        this.z0 = new ImageReceiver(null);
        setRotation(f);
        setScale(f2);
        this.s0 = document;
        this.x0 = fsaVar;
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
        z56 z56Var = new z56(this, context);
        this.y0 = z56Var;
        addView(z56Var, sye.c(-1.0f, -1));
        this.w0 = new tm(z56Var, 0L, 500L, j63.h);
        ImageReceiver imageReceiver = this.z0;
        imageReceiver.S0 = true;
        imageReceiver.K0 = true;
        imageReceiver.p0(z56Var);
        this.z0.b0(cr5.b(document), null, cr5.c(pe4.x(document.thumbs, 90, false, null, false), document), null, "webp", obj, 1);
        this.z0.h1 = new woa(this, (byte) 14);
        k();
    }

    @Override
    public final i64 a() {
        a99 a99Var = new a99(this, getContext(), (byte) 2);
        a99Var.r = new RectF();
        return a99Var;
    }

    public int getAnchor() {
        return this.u0;
    }

    public fsa getBaseSize() {
        return this.x0;
    }

    public long getDuration() {
        ImageReceiver imageReceiver = this.z0;
        k79 y = imageReceiver.y();
        if (y != null) {
            return y.n();
        }
        sm m = imageReceiver.m();
        if (m != null) {
            return m.d[4];
        }
        return 0L;
    }

    public Object getParentObject() {
        return this.t0;
    }

    @Override
    public ib9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.5f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new ib9((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    public TLRPC.Document getSticker() {
        return this.s0;
    }

    @Override
    public final void k() {
        fsa fsaVar = this.x0;
        setX(getPositionX() - (fsaVar.a / 2.0f));
        setY(getPositionY() - (fsaVar.b / 2.0f));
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
        fsa fsaVar = this.x0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) fsaVar.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) fsaVar.b, 1073741824));
    }

    public final void r(boolean z) {
        boolean z2 = !this.v0;
        this.v0 = z2;
        if (!z) {
            this.w0.f(z2, true);
        }
        this.y0.invalidate();
    }

    public void q(k79 k79Var) {
    }

    public p9b(Context context, p9b p9bVar, PointF pointF) {
        this(context, pointF, p9bVar.getRotation(), p9bVar.getScale(), p9bVar.x0, p9bVar.s0, p9bVar.t0);
        if (p9bVar.v0) {
            r(false);
        }
    }
}
