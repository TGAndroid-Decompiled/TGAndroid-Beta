package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class fnb extends db4 {
    public final v5b A0;
    public final af6 B0;
    public final ImageReceiver C0;
    public final TLRPC.Document v0;
    public final Object w0;
    public final int x0;
    public boolean y0;
    public final go z0;

    public fnb(Context context, PointF pointF, float f, float f2, v5b v5bVar, TLRPC.Document document, Object obj) {
        super(context, pointF);
        this.x0 = -1;
        this.y0 = false;
        this.C0 = new ImageReceiver(null);
        setRotation(f);
        setScale(f2);
        this.v0 = document;
        this.A0 = v5bVar;
        this.w0 = obj;
        int i = 0;
        while (true) {
            if (i >= document.attributes.size()) {
                break;
            }
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                x5c x5cVar = documentAttribute.mask_coords;
                if (x5cVar != null) {
                    this.x0 = x5cVar.n;
                }
            } else {
                i++;
            }
        }
        af6 af6Var = new af6(this, context);
        this.B0 = af6Var;
        addView(af6Var, tzg.c(-1.0f, -1));
        this.z0 = new go(af6Var, 0L, 500L, d93.h);
        ImageReceiver imageReceiver = this.C0;
        imageReceiver.V0 = true;
        imageReceiver.N0 = true;
        imageReceiver.o0(af6Var);
        this.C0.a0(oz5.b(document), null, oz5.c(hk4.y(document.thumbs, 90, false, null, false), document), null, "webp", obj, 1);
        this.C0.k1 = new qha(this, (byte) 22);
        k();
    }

    @Override
    public final cb4 a() {
        gl9 gl9Var = new gl9(this, getContext(), (byte) 2);
        gl9Var.r = new RectF();
        return gl9Var;
    }

    public int getAnchor() {
        return this.x0;
    }

    public v5b getBaseSize() {
        return this.A0;
    }

    public long getDuration() {
        ImageReceiver imageReceiver = this.C0;
        qj9 x = imageReceiver.x();
        if (x != null) {
            return x.n();
        }
        fo l = imageReceiver.l();
        if (l != null) {
            return l.d[4];
        }
        return 0L;
    }

    public Object getParentObject() {
        return this.w0;
    }

    @Override
    public mn9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.5f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new mn9((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    public TLRPC.Document getSticker() {
        return this.v0;
    }

    @Override
    public final void k() {
        v5b v5bVar = this.A0;
        setX(getPositionX() - (v5bVar.a / 2.0f));
        setY(getPositionY() - (v5bVar.b / 2.0f));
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
        v5b v5bVar = this.A0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) v5bVar.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) v5bVar.b, 1073741824));
    }

    public final void r(boolean z) {
        boolean z2 = !this.y0;
        this.y0 = z2;
        if (!z) {
            this.z0.g(z2, true);
        }
        this.B0.invalidate();
    }

    public void q(qj9 qj9Var) {
    }

    public fnb(Context context, fnb fnbVar, PointF pointF) {
        this(context, pointF, fnbVar.getRotation(), fnbVar.getScale(), fnbVar.A0, fnbVar.v0, fnbVar.w0);
        if (fnbVar.y0) {
            r(false);
        }
    }
}
