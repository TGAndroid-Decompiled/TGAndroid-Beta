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
public final class scb extends View {
    public final rcb a;
    public float b;
    public float c;
    public Drawable d;

    public scb(int i, f6c f6cVar, Context context) {
        super(context);
        rcb rcbVar = new rcb(i, f6cVar, this);
        this.a = rcbVar;
        rcbVar.y.setCallback(this);
        v18.i(this);
    }

    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str, boolean z) {
        float M;
        float f;
        rcb rcbVar = this.a;
        pm pmVar = rcbVar.e;
        r75 r75Var = rcbVar.j;
        ImageReceiver imageReceiver = rcbVar.d;
        rcbVar.N = false;
        rcbVar.Q = null;
        rcbVar.R = null;
        rcbVar.p = false;
        rcbVar.k = (TL_stars.starGiftAttributeBackdrop) afb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        rcbVar.l = (TL_stars.starGiftAttributePattern) afb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeModel stargiftattributemodel = rcbVar.m;
        rcbVar.m = (TL_stars.starGiftAttributeModel) afb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        Paint paint = rcbVar.f;
        rcbVar.h = null;
        paint.setShader(null);
        TL_stars.starGiftAttributePattern stargiftattributepattern = rcbVar.l;
        if (stargiftattributepattern != null) {
            pmVar.i(stargiftattributepattern.document, false);
        } else {
            pmVar.g(null, false);
        }
        TL_stars.starGiftAttributeModel stargiftattributemodel2 = rcbVar.m;
        if (stargiftattributemodel2 != null && (stargiftattributemodel == null || stargiftattributemodel.document.id != stargiftattributemodel2.document.id)) {
            imageReceiver.M(0);
            imageReceiver.e();
            imageReceiver.L(0);
            fhb.m1(imageReceiver, rcbVar.m.document, 110);
        }
        boolean z2 = tL_starGiftUnique.burned;
        rcbVar.L = z2;
        if (z2) {
            r75Var.f(j6c.u0(j6c.k7, rcbVar.c));
            rcbVar.M = m7c.b;
            r75Var.h(11, on6.M0(2131749806, null), true);
        } else {
            r75Var.e(rcbVar.k, true, false);
            r75Var.h(11, on6.M0(2131749807, null), true);
        }
        if (rcbVar.S) {
            imageReceiver.H();
            pmVar.a();
            rcbVar.y.d.H();
        }
        if (cm.R1()) {
            M = cm.R0() * 0.6f;
        } else {
            M = (cm.q.x * 0.62f) - cm.M(34.0f);
        }
        rcbVar.O = y40.z(64.0f, (cm.q.y - a.getCurrentActionBarHeight()) - cm.m, (int) M);
        if (!cm.R1()) {
            rcbVar.O = (int) (rcbVar.O * 1.2f);
        }
        rcbVar.O -= cm.M(8.0f);
        rcbVar.m(tL_starGiftUnique, j, tL_textWithEntities, str);
        ef4 ef4Var = rcbVar.T;
        if (z) {
            if (ef4Var.h) {
                f = ef4Var.g;
            } else {
                f = ef4Var.f;
            }
            int round = Math.round(f);
            int i = rcbVar.O;
            if (round != i) {
                ef4Var.a(i);
            }
        } else {
            ef4Var.c(rcbVar.O);
        }
        requestLayout();
        invalidate();
    }

    public rcb getLayout() {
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
        rcb rcbVar = this.a;
        this.b = (getWidth() - ((int) rcbVar.T.f)) / 2.0f;
        float M = rcbVar.T.f + cm.M(8.0f);
        float width = (getWidth() - M) / 2.0f;
        float M2 = this.c - cm.M(4.0f);
        RectF rectF = cm.P;
        rectF.set(width, M2, M + width, rcbVar.P + M2 + cm.M(8.0f));
        Rect rect = cm.Q;
        rectF.round(rect);
        this.d.setBounds(rect);
        this.d.draw(canvas);
        canvas.save();
        canvas.translate(this.b, this.c);
        rcbVar.b(canvas);
        rcbVar.e(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        rcb rcbVar = this.a;
        this.b = (size - ((int) rcbVar.T.f)) / 2.0f;
        float paddingTop = getPaddingTop();
        this.c = paddingTop;
        setMeasuredDimension(size, getPaddingBottom() + ((int) paddingTop) + rcbVar.P);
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
