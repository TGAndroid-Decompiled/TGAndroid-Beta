package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.a;
public final class s4b extends View {
    public final r4b a;
    public float b;
    public float c;
    public Drawable d;

    public s4b(int i, rxb rxbVar, Context context) {
        super(context);
        r4b r4bVar = new r4b(i, rxbVar, this);
        this.a = r4bVar;
        r4bVar.y.setCallback(this);
        ov7.i(this);
    }

    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str, boolean z) {
        float M;
        float f;
        r4b r4bVar = this.a;
        om omVar = r4bVar.e;
        k35 k35Var = r4bVar.j;
        ImageReceiver imageReceiver = r4bVar.d;
        r4bVar.N = false;
        r4bVar.Q = null;
        r4bVar.R = null;
        r4bVar.p = false;
        r4bVar.k = (TL_stars.starGiftAttributeBackdrop) a7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        r4bVar.l = (TL_stars.starGiftAttributePattern) a7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeModel stargiftattributemodel = r4bVar.m;
        r4bVar.m = (TL_stars.starGiftAttributeModel) a7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        Paint paint = r4bVar.f;
        r4bVar.h = null;
        paint.setShader(null);
        TL_stars.starGiftAttributePattern stargiftattributepattern = r4bVar.l;
        if (stargiftattributepattern != null) {
            omVar.i(stargiftattributepattern.document, false);
        } else {
            omVar.g(null, false);
        }
        TL_stars.starGiftAttributeModel stargiftattributemodel2 = r4bVar.m;
        if (stargiftattributemodel2 != null && (stargiftattributemodel == null || stargiftattributemodel.document.id != stargiftattributemodel2.document.id)) {
            imageReceiver.N(0);
            imageReceiver.e();
            imageReceiver.M(0);
            g9b.f1(imageReceiver, r4bVar.m.document, 110);
        }
        boolean z2 = tL_starGiftUnique.burned;
        r4bVar.L = z2;
        if (z2) {
            k35Var.f(vxb.u0(vxb.k7, r4bVar.c));
            r4bVar.M = xyb.b;
            k35Var.h(11, fi6.M0(2131749830, null), true);
        } else {
            k35Var.e(r4bVar.k, true, false);
            k35Var.h(11, fi6.M0(2131749831, null), true);
        }
        if (r4bVar.S) {
            imageReceiver.I();
            omVar.a();
            r4bVar.y.d.I();
        }
        if (bm.R1()) {
            M = bm.R0() * 0.6f;
        } else {
            M = (bm.q.x * 0.62f) - bm.M(34.0f);
        }
        r4bVar.O = o40.z(64.0f, (bm.q.y - a.getCurrentActionBarHeight()) - bm.m, (int) M);
        if (!bm.R1()) {
            r4bVar.O = (int) (r4bVar.O * 1.2f);
        }
        r4bVar.O -= bm.M(8.0f);
        r4bVar.m(tL_starGiftUnique, j, tL_textWithEntities, str);
        ob4 ob4Var = r4bVar.T;
        if (z) {
            if (ob4Var.h) {
                f = ob4Var.g;
            } else {
                f = ob4Var.f;
            }
            int round = Math.round(f);
            int i = r4bVar.O;
            if (round != i) {
                ob4Var.a(i);
            }
        } else {
            ob4Var.c(r4bVar.O);
        }
        requestLayout();
        invalidate();
    }

    public r4b getLayout() {
        return this.a;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.h();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.c();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        r4b r4bVar = this.a;
        this.b = (getWidth() - ((int) r4bVar.T.f)) / 2.0f;
        float M = r4bVar.T.f + bm.M(8.0f);
        float width = (getWidth() - M) / 2.0f;
        float M2 = this.c - bm.M(4.0f);
        RectF rectF = bm.P;
        rectF.set(width, M2, M + width, r4bVar.P + M2 + bm.M(8.0f));
        Rect rect = bm.Q;
        rectF.round(rect);
        this.d.setBounds(rect);
        this.d.draw(canvas);
        canvas.save();
        canvas.translate(this.b, this.c);
        r4bVar.b(canvas);
        r4bVar.e(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        r4b r4bVar = this.a;
        this.b = (size - ((int) r4bVar.T.f)) / 2.0f;
        float paddingTop = getPaddingTop();
        this.c = paddingTop;
        setMeasuredDimension(size, getPaddingBottom() + ((int) paddingTop) + r4bVar.P);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.g(this.b, this.c, motionEvent);
    }

    public void setLayoutBackground(Drawable drawable) {
        this.d = drawable;
        invalidate();
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.a.y) {
            return false;
        }
        return true;
    }
}
