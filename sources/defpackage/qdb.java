package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class qdb extends o74 {
    public final owa A0;
    public final c3b B0;
    public final ImageReceiver C0;
    public final TLRPC.Document v0;
    public final Object w0;
    public final int x0;
    public boolean y0;
    public final sn z0;

    public qdb(Context context, PointF pointF, float f, float f2, owa owaVar, TLRPC.Document document, Object obj) {
        super(context, pointF);
        this.x0 = -1;
        this.y0 = false;
        this.C0 = new ImageReceiver(null);
        setRotation(f);
        setScale(f2);
        this.v0 = document;
        this.A0 = owaVar;
        this.w0 = obj;
        int i = 0;
        while (true) {
            if (i >= document.attributes.size()) {
                break;
            }
            u0c u0cVar = document.attributes.get(i);
            if (u0cVar instanceof a1c) {
                ldc ldcVar = u0cVar.mask_coords;
                if (ldcVar != null) {
                    this.x0 = ldcVar.n;
                }
            } else {
                i++;
            }
        }
        c3b c3bVar = new c3b(this, context);
        this.B0 = c3bVar;
        addView(c3bVar, euh.c(-1.0f, -1));
        this.z0 = new sn(c3bVar, 0L, 500L, i63.h);
        ImageReceiver imageReceiver = this.C0;
        imageReceiver.V0 = true;
        imageReceiver.N0 = true;
        imageReceiver.n0(c3bVar);
        this.C0.Z(au5.b(document), null, au5.c(pg4.y(document.thumbs, 90, false, null, false), document), null, "webp", obj, 1);
        this.C0.k1 = new w6a(this, (byte) 23);
        k();
    }

    @Override
    public final n74 a() {
        yd9 yd9Var = new yd9(this, getContext(), (byte) 2);
        yd9Var.r = new RectF();
        return yd9Var;
    }

    public int getAnchor() {
        return this.x0;
    }

    public owa getBaseSize() {
        return this.A0;
    }

    public long getDuration() {
        ImageReceiver imageReceiver = this.C0;
        ic9 x = imageReceiver.x();
        if (x != null) {
            return x.n();
        }
        rn l = imageReceiver.l();
        if (l != null) {
            return l.d[4];
        }
        return 0L;
    }

    public Object getParentObject() {
        return this.w0;
    }

    @Override
    public ag9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.5f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new ag9((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    public TLRPC.Document getSticker() {
        return this.v0;
    }

    @Override
    public final void k() {
        owa owaVar = this.A0;
        setX(getPositionX() - (owaVar.a / 2.0f));
        setY(getPositionY() - (owaVar.b / 2.0f));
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
        owa owaVar = this.A0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) owaVar.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) owaVar.b, 1073741824));
    }

    public final void r(boolean z) {
        boolean z2 = !this.y0;
        this.y0 = z2;
        if (!z) {
            this.z0.g(z2, true);
        }
        this.B0.invalidate();
    }

    public void q(ic9 ic9Var) {
    }

    public qdb(Context context, qdb qdbVar, PointF pointF) {
        this(context, pointF, qdbVar.getRotation(), qdbVar.getScale(), qdbVar.A0, qdbVar.v0, qdbVar.w0);
        if (qdbVar.y0) {
            r(false);
        }
    }
}
