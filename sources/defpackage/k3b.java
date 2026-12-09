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
public final class k3b extends View {
    public final j3b a;
    public final iwb b;
    public float c;
    public float d;
    public Drawable e;

    public k3b(int i, iwb iwbVar, Context context) {
        super(context);
        this.b = iwbVar;
        j3b j3bVar = new j3b(i, iwbVar, this);
        this.a = j3bVar;
        j3bVar.y.setCallback(this);
        dv7.i(this);
    }

    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str, boolean z) {
        float M;
        float f;
        j3b j3bVar = this.a;
        om omVar = j3bVar.e;
        x25 x25Var = j3bVar.j;
        ImageReceiver imageReceiver = j3bVar.d;
        j3bVar.N = false;
        j3bVar.Q = null;
        j3bVar.R = null;
        j3bVar.p = false;
        j3bVar.k = (TL_stars.starGiftAttributeBackdrop) s5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        j3bVar.l = (TL_stars.starGiftAttributePattern) s5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeModel stargiftattributemodel = j3bVar.m;
        j3bVar.m = (TL_stars.starGiftAttributeModel) s5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        Paint paint = j3bVar.f;
        j3bVar.h = null;
        paint.setShader(null);
        TL_stars.starGiftAttributePattern stargiftattributepattern = j3bVar.l;
        if (stargiftattributepattern != null) {
            omVar.i(stargiftattributepattern.document, false);
        } else {
            omVar.g(null, false);
        }
        TL_stars.starGiftAttributeModel stargiftattributemodel2 = j3bVar.m;
        if (stargiftattributemodel2 != null && (stargiftattributemodel == null || stargiftattributemodel.document.id != stargiftattributemodel2.document.id)) {
            imageReceiver.N(0);
            imageReceiver.e();
            imageReceiver.M(0);
            y7b.e1(imageReceiver, j3bVar.m.document, 110);
        }
        boolean z2 = tL_starGiftUnique.burned;
        j3bVar.L = z2;
        if (z2) {
            x25Var.f(nwb.w0(nwb.q7, j3bVar.c));
            j3bVar.M = lxb.b;
            x25Var.h(11, kh6.M0(2131749833, null), true);
        } else {
            x25Var.e(j3bVar.k, true, false);
            x25Var.h(11, kh6.M0(2131749834, null), true);
        }
        if (j3bVar.S) {
            imageReceiver.I();
            omVar.a();
            j3bVar.y.d.I();
        }
        if (bm.R1()) {
            M = bm.R0() * 0.6f;
        } else {
            M = (bm.q.x * 0.62f) - bm.M(34.0f);
        }
        j3bVar.O = k10.y(64.0f, (bm.q.y - a.getCurrentActionBarHeight()) - bm.m, (int) M);
        if (!bm.R1()) {
            j3bVar.O = (int) (j3bVar.O * 1.2f);
        }
        j3bVar.O -= bm.M(8.0f);
        j3bVar.h(tL_starGiftUnique, j, tL_textWithEntities, str);
        bb4 bb4Var = j3bVar.T;
        if (z) {
            if (bb4Var.h) {
                f = bb4Var.g;
            } else {
                f = bb4Var.f;
            }
            int round = Math.round(f);
            int i = j3bVar.O;
            if (round != i) {
                bb4Var.a(i);
            }
        } else {
            bb4Var.c(j3bVar.O);
        }
        requestLayout();
        invalidate();
    }

    public j3b getLayout() {
        return this.a;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j3b j3bVar = this.a;
        j3bVar.S = false;
        j3bVar.d.K();
        j3bVar.e.b();
        k15 k15Var = j3bVar.y;
        k15Var.d.K();
        bn.release((View) null, k15Var.q);
        k15Var.q = null;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        if (getParent() instanceof View) {
            i = ((View) getParent()).getHeight();
        } else {
            i = 0;
        }
        iwb iwbVar = this.b;
        if (iwbVar != null) {
            iwbVar.c(0.0f, getY(), getMeasuredWidth(), i);
        } else {
            nwb.q(0.0f, getY(), getMeasuredWidth(), i);
        }
        j3b j3bVar = this.a;
        this.c = (getWidth() - ((int) j3bVar.T.f)) / 2.0f;
        float M = j3bVar.T.f + bm.M(8.0f);
        float width = (getWidth() - M) / 2.0f;
        float M2 = this.d - bm.M(4.0f);
        RectF rectF = bm.P;
        rectF.set(width, M2, M + width, j3bVar.P + M2 + bm.M(8.0f));
        Rect rect = bm.Q;
        rectF.round(rect);
        this.e.setBounds(rect);
        this.e.draw(canvas);
        canvas.save();
        canvas.translate(this.c, this.d);
        j3bVar.b(canvas);
        j3bVar.c(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        j3b j3bVar = this.a;
        this.c = (size - ((int) j3bVar.T.f)) / 2.0f;
        float paddingTop = getPaddingTop();
        this.d = paddingTop;
        setMeasuredDimension(size, getPaddingBottom() + ((int) paddingTop) + j3bVar.P);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.e(this.c, this.d, motionEvent);
    }

    public void setLayoutBackground(Drawable drawable) {
        this.e = drawable;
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
