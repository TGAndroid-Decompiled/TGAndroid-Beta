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
public final class nxa extends View {
    public final mxa a;
    public final kqb b;
    public float c;
    public float d;
    public Drawable e;

    public nxa(int i, kqb kqbVar, Context context) {
        super(context);
        this.b = kqbVar;
        mxa mxaVar = new mxa(i, kqbVar, this);
        this.a = mxaVar;
        mxaVar.y.setCallback(this);
        ep7.i(this);
    }

    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str, boolean z) {
        float M;
        float f;
        mxa mxaVar = this.a;
        tl tlVar = mxaVar.e;
        sy4 sy4Var = mxaVar.j;
        ImageReceiver imageReceiver = mxaVar.d;
        mxaVar.N = false;
        mxaVar.Q = null;
        mxaVar.R = null;
        mxaVar.p = false;
        mxaVar.k = (TL_stars.starGiftAttributeBackdrop) wza.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        mxaVar.l = (TL_stars.starGiftAttributePattern) wza.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeModel stargiftattributemodel = mxaVar.m;
        mxaVar.m = (TL_stars.starGiftAttributeModel) wza.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        Paint paint = mxaVar.f;
        mxaVar.h = null;
        paint.setShader(null);
        TL_stars.starGiftAttributePattern stargiftattributepattern = mxaVar.l;
        if (stargiftattributepattern != null) {
            tlVar.i(stargiftattributepattern.document, false);
        } else {
            tlVar.g(null, false);
        }
        TL_stars.starGiftAttributeModel stargiftattributemodel2 = mxaVar.m;
        if (stargiftattributemodel2 != null && (stargiftattributemodel == null || stargiftattributemodel.document.id != stargiftattributemodel2.document.id)) {
            imageReceiver.N(0);
            imageReceiver.e();
            imageReceiver.M(0);
            b2b.d1(imageReceiver, mxaVar.m.document, 110);
        }
        boolean z2 = tL_starGiftUnique.burned;
        mxaVar.L = z2;
        if (z2) {
            sy4Var.f(pqb.v0(pqb.q7, mxaVar.c));
            mxaVar.M = nrb.b;
            sy4Var.h(11, sc6.M0(2131749831, null), true);
        } else {
            sy4Var.e(mxaVar.k, true, false);
            sy4Var.h(11, sc6.M0(2131749832, null), true);
        }
        if (mxaVar.S) {
            imageReceiver.I();
            tlVar.a();
            mxaVar.y.d.I();
        }
        if (gl.P1()) {
            M = gl.Q0() * 0.6f;
        } else {
            M = (gl.q.x * 0.62f) - gl.M(34.0f);
        }
        mxaVar.O = b00.y(64.0f, (gl.q.y - a.getCurrentActionBarHeight()) - gl.m, (int) M);
        if (!gl.P1()) {
            mxaVar.O = (int) (mxaVar.O * 1.2f);
        }
        mxaVar.O -= gl.M(8.0f);
        mxaVar.h(tL_starGiftUnique, j, tL_textWithEntities, str);
        c94 c94Var = mxaVar.T;
        if (z) {
            if (c94Var.h) {
                f = c94Var.g;
            } else {
                f = c94Var.f;
            }
            int round = Math.round(f);
            int i = mxaVar.O;
            if (round != i) {
                c94Var.a(i);
            }
        } else {
            c94Var.c(mxaVar.O);
        }
        requestLayout();
        invalidate();
    }

    public mxa getLayout() {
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
        mxa mxaVar = this.a;
        mxaVar.S = false;
        mxaVar.d.K();
        mxaVar.e.b();
        fx4 fx4Var = mxaVar.y;
        fx4Var.d.K();
        gm.release((View) null, fx4Var.q);
        fx4Var.q = null;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        if (getParent() instanceof View) {
            i = ((View) getParent()).getHeight();
        } else {
            i = 0;
        }
        kqb kqbVar = this.b;
        if (kqbVar != null) {
            kqbVar.b(0.0f, getY(), getMeasuredWidth(), i);
        } else {
            pqb.q(0.0f, getY(), getMeasuredWidth(), i);
        }
        mxa mxaVar = this.a;
        this.c = (getWidth() - ((int) mxaVar.T.f)) / 2.0f;
        float M = mxaVar.T.f + gl.M(8.0f);
        float width = (getWidth() - M) / 2.0f;
        float M2 = this.d - gl.M(4.0f);
        RectF rectF = gl.P;
        rectF.set(width, M2, M + width, mxaVar.P + M2 + gl.M(8.0f));
        Rect rect = gl.Q;
        rectF.round(rect);
        this.e.setBounds(rect);
        this.e.draw(canvas);
        canvas.save();
        canvas.translate(this.c, this.d);
        mxaVar.b(canvas);
        mxaVar.c(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        mxa mxaVar = this.a;
        this.c = (size - ((int) mxaVar.T.f)) / 2.0f;
        float paddingTop = getPaddingTop();
        this.d = paddingTop;
        setMeasuredDimension(size, getPaddingBottom() + ((int) paddingTop) + mxaVar.P);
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
