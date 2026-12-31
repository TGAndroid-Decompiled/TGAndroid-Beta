package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class p6b extends p54 {
    public final xpa A0;
    public final kna B0;
    public final ImageReceiver C0;
    public final TLRPC.Document v0;
    public final Object w0;
    public final int x0;
    public boolean y0;
    public final un z0;

    public p6b(Context context, PointF pointF, float f, float f2, xpa xpaVar, TLRPC.Document document, Object obj) {
        super(context, pointF);
        this.x0 = -1;
        this.y0 = false;
        this.C0 = new ImageReceiver(null);
        setRotation(f);
        setScale(f2);
        this.v0 = document;
        this.A0 = xpaVar;
        this.w0 = obj;
        int i = 0;
        while (true) {
            if (i >= document.attributes.size()) {
                break;
            }
            jvb jvbVar = document.attributes.get(i);
            if (jvbVar instanceof pvb) {
                q9c q9cVar = jvbVar.mask_coords;
                if (q9cVar != null) {
                    this.x0 = q9cVar.n;
                }
            } else {
                i++;
            }
        }
        kna knaVar = new kna(this, context);
        this.B0 = knaVar;
        addView(knaVar, g2i.c(-1.0f, -1));
        this.z0 = new un(knaVar, 0L, 500L, t43.h);
        ImageReceiver imageReceiver = this.C0;
        imageReceiver.V0 = true;
        imageReceiver.N0 = true;
        imageReceiver.n0(knaVar);
        this.C0.Z(tq5.c(document), null, tq5.d(le4.y(document.thumbs, 90, false, null, false), document), null, "webp", obj, 1);
        this.C0.k1 = new uv9(this, (byte) 26);
        k();
    }

    @Override
    public final o54 a() {
        n89 n89Var = new n89(this, getContext(), (byte) 2);
        n89Var.r = new RectF();
        return n89Var;
    }

    public int getAnchor() {
        return this.x0;
    }

    public xpa getBaseSize() {
        return this.A0;
    }

    public long getDuration() {
        ImageReceiver imageReceiver = this.C0;
        a79 x = imageReceiver.x();
        if (x != null) {
            return x.n();
        }
        tn l = imageReceiver.l();
        if (l != null) {
            return l.d[4];
        }
        return 0L;
    }

    public Object getParentObject() {
        return this.w0;
    }

    @Override
    public pa9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.5f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new pa9((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    public TLRPC.Document getSticker() {
        return this.v0;
    }

    @Override
    public final void k() {
        xpa xpaVar = this.A0;
        setX(getPositionX() - (xpaVar.a / 2.0f));
        setY(getPositionY() - (xpaVar.b / 2.0f));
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
        xpa xpaVar = this.A0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) xpaVar.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) xpaVar.b, 1073741824));
    }

    public final void r(boolean z) {
        boolean z2 = !this.y0;
        this.y0 = z2;
        if (!z) {
            this.z0.g(z2, true);
        }
        this.B0.invalidate();
    }

    public void q(a79 a79Var) {
    }

    public p6b(Context context, p6b p6bVar, PointF pointF) {
        this(context, pointF, p6bVar.getRotation(), p6bVar.getScale(), p6bVar.A0, p6bVar.v0, p6bVar.w0);
        if (p6bVar.y0) {
            r(false);
        }
    }
}
