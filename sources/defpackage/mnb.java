package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class mnb extends jb4 {
    public final c6b A0;
    public final if6 B0;
    public final ImageReceiver C0;
    public final TLRPC.Document v0;
    public final Object w0;
    public final int x0;
    public boolean y0;
    public final io z0;

    public mnb(Context context, PointF pointF, float f, float f2, c6b c6bVar, TLRPC.Document document, Object obj) {
        super(context, pointF);
        this.x0 = -1;
        this.y0 = false;
        this.C0 = new ImageReceiver(null);
        setRotation(f);
        setScale(f2);
        this.v0 = document;
        this.A0 = c6bVar;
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
        if6 if6Var = new if6(this, context);
        this.B0 = if6Var;
        addView(if6Var, mgf.c(-1.0f, -1));
        this.z0 = new io(if6Var, 0L, 500L, m93.h);
        ImageReceiver imageReceiver = this.C0;
        imageReceiver.V0 = true;
        imageReceiver.N0 = true;
        imageReceiver.o0(if6Var);
        this.C0.a0(xz5.b(document), null, xz5.c(ok4.y(document.thumbs, 90, false, null, false), document), null, "webp", obj, 1);
        this.C0.k1 = new wka(this, (byte) 21);
        k();
    }

    @Override
    public final ib4 a() {
        ml9 ml9Var = new ml9(this, getContext(), (byte) 2);
        ml9Var.r = new RectF();
        return ml9Var;
    }

    public int getAnchor() {
        return this.x0;
    }

    public c6b getBaseSize() {
        return this.A0;
    }

    public long getDuration() {
        ImageReceiver imageReceiver = this.C0;
        vj9 x = imageReceiver.x();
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
    public sn9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.5f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new sn9((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    public TLRPC.Document getSticker() {
        return this.v0;
    }

    @Override
    public final void k() {
        c6b c6bVar = this.A0;
        setX(getPositionX() - (c6bVar.a / 2.0f));
        setY(getPositionY() - (c6bVar.b / 2.0f));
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
        c6b c6bVar = this.A0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) c6bVar.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) c6bVar.b, 1073741824));
    }

    public final void r(boolean z) {
        boolean z2 = !this.y0;
        this.y0 = z2;
        if (!z) {
            this.z0.g(z2, true);
        }
        this.B0.invalidate();
    }

    public void q(vj9 vj9Var) {
    }

    public mnb(Context context, mnb mnbVar, PointF pointF) {
        this(context, pointF, mnbVar.getRotation(), mnbVar.getScale(), mnbVar.A0, mnbVar.v0, mnbVar.w0);
        if (mnbVar.y0) {
            r(false);
        }
    }
}
