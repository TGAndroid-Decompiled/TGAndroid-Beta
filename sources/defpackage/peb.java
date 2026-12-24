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
public final class peb extends View {
    public final oeb a;
    public float b;
    public float c;
    public Drawable d;

    public peb(int i, h8c h8cVar, Context context) {
        super(context);
        oeb oebVar = new oeb(i, h8cVar, this);
        this.a = oebVar;
        oebVar.y.setCallback(this);
        j38.i(this);
    }

    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str, boolean z) {
        float M;
        float f;
        oeb oebVar = this.a;
        pn pnVar = oebVar.e;
        z85 z85Var = oebVar.j;
        ImageReceiver imageReceiver = oebVar.d;
        oebVar.N = false;
        oebVar.Q = null;
        oebVar.R = null;
        oebVar.p = false;
        oebVar.k = (TL_stars.starGiftAttributeBackdrop) ygb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        oebVar.l = (TL_stars.starGiftAttributePattern) ygb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeModel stargiftattributemodel = oebVar.m;
        oebVar.m = (TL_stars.starGiftAttributeModel) ygb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        Paint paint = oebVar.f;
        oebVar.h = null;
        paint.setShader(null);
        TL_stars.starGiftAttributePattern stargiftattributepattern = oebVar.l;
        if (stargiftattributepattern != null) {
            pnVar.i(stargiftattributepattern.document, false);
        } else {
            pnVar.g(null, false);
        }
        TL_stars.starGiftAttributeModel stargiftattributemodel2 = oebVar.m;
        if (stargiftattributemodel2 != null && (stargiftattributemodel == null || stargiftattributemodel.document.id != stargiftattributemodel2.document.id)) {
            imageReceiver.M(0);
            imageReceiver.e();
            imageReceiver.L(0);
            djb.m1(imageReceiver, oebVar.m.document, 110);
        }
        boolean z2 = tL_starGiftUnique.burned;
        oebVar.L = z2;
        if (z2) {
            z85Var.f(l8c.u0(l8c.k7, oebVar.c));
            oebVar.M = n9c.b;
            z85Var.h(11, xo6.M0(2131749760, null), true);
        } else {
            z85Var.e(oebVar.k, true, false);
            z85Var.h(11, xo6.M0(2131749761, null), true);
        }
        if (oebVar.S) {
            imageReceiver.H();
            pnVar.a();
            oebVar.y.d.H();
        }
        if (cn.S1()) {
            M = cn.S0() * 0.6f;
        } else {
            M = (cn.q.x * 0.62f) - cn.M(34.0f);
        }
        oebVar.O = y50.z(64.0f, (cn.q.y - a.getCurrentActionBarHeight()) - cn.m, (int) M);
        if (!cn.S1()) {
            oebVar.O = (int) (oebVar.O * 1.2f);
        }
        oebVar.O -= cn.M(8.0f);
        oebVar.m(tL_starGiftUnique, j, tL_textWithEntities, str);
        ig4 ig4Var = oebVar.T;
        if (z) {
            if (ig4Var.h) {
                f = ig4Var.g;
            } else {
                f = ig4Var.f;
            }
            int round = Math.round(f);
            int i = oebVar.O;
            if (round != i) {
                ig4Var.a(i);
            }
        } else {
            ig4Var.c(oebVar.O);
        }
        requestLayout();
        invalidate();
    }

    public oeb getLayout() {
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
        oeb oebVar = this.a;
        this.b = (getWidth() - ((int) oebVar.T.f)) / 2.0f;
        float M = oebVar.T.f + cn.M(8.0f);
        float width = (getWidth() - M) / 2.0f;
        float M2 = this.c - cn.M(4.0f);
        RectF rectF = cn.P;
        rectF.set(width, M2, M + width, oebVar.P + M2 + cn.M(8.0f));
        Rect rect = cn.Q;
        rectF.round(rect);
        this.d.setBounds(rect);
        this.d.draw(canvas);
        canvas.save();
        canvas.translate(this.b, this.c);
        oebVar.b(canvas);
        oebVar.e(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        oeb oebVar = this.a;
        this.b = (size - ((int) oebVar.T.f)) / 2.0f;
        float paddingTop = getPaddingTop();
        this.c = paddingTop;
        setMeasuredDimension(size, getPaddingBottom() + ((int) paddingTop) + oebVar.P);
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
