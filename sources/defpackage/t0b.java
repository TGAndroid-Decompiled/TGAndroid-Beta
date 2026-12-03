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
public final class t0b extends View {
    public final s0b a;
    public final stb b;
    public float c;
    public float d;
    public Drawable e;

    public t0b(int i, stb stbVar, Context context) {
        super(context);
        this.b = stbVar;
        s0b s0bVar = new s0b(i, stbVar, this);
        this.a = s0bVar;
        s0bVar.y.setCallback(this);
        es7.i(this);
    }

    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str, boolean z) {
        float M;
        float f;
        s0b s0bVar = this.a;
        cm cmVar = s0bVar.e;
        f15 f15Var = s0bVar.j;
        ImageReceiver imageReceiver = s0bVar.d;
        s0bVar.N = false;
        s0bVar.Q = null;
        s0bVar.R = null;
        s0bVar.p = false;
        s0bVar.k = (TL_stars.starGiftAttributeBackdrop) c3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        s0bVar.l = (TL_stars.starGiftAttributePattern) c3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeModel stargiftattributemodel = s0bVar.m;
        s0bVar.m = (TL_stars.starGiftAttributeModel) c3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        Paint paint = s0bVar.f;
        s0bVar.h = null;
        paint.setShader(null);
        TL_stars.starGiftAttributePattern stargiftattributepattern = s0bVar.l;
        if (stargiftattributepattern != null) {
            cmVar.i(stargiftattributepattern.document, false);
        } else {
            cmVar.g(null, false);
        }
        TL_stars.starGiftAttributeModel stargiftattributemodel2 = s0bVar.m;
        if (stargiftattributemodel2 != null && (stargiftattributemodel == null || stargiftattributemodel.document.id != stargiftattributemodel2.document.id)) {
            imageReceiver.N(0);
            imageReceiver.e();
            imageReceiver.M(0);
            f5b.e1(imageReceiver, s0bVar.m.document, 110);
        }
        boolean z2 = tL_starGiftUnique.burned;
        s0bVar.L = z2;
        if (z2) {
            f15Var.f(wtb.v0(wtb.q7, s0bVar.c));
            s0bVar.M = uub.b;
            f15Var.h(11, qf6.M0(2131749831, null), true);
        } else {
            f15Var.e(s0bVar.k, true, false);
            f15Var.h(11, qf6.M0(2131749832, null), true);
        }
        if (s0bVar.S) {
            imageReceiver.I();
            cmVar.a();
            s0bVar.y.d.I();
        }
        if (pl.Q1()) {
            M = pl.Q0() * 0.6f;
        } else {
            M = (pl.q.x * 0.62f) - pl.M(34.0f);
        }
        s0bVar.O = a10.y(64.0f, (pl.q.y - a.getCurrentActionBarHeight()) - pl.m, (int) M);
        if (!pl.Q1()) {
            s0bVar.O = (int) (s0bVar.O * 1.2f);
        }
        s0bVar.O -= pl.M(8.0f);
        s0bVar.h(tL_starGiftUnique, j, tL_textWithEntities, str);
        ua4 ua4Var = s0bVar.T;
        if (z) {
            if (ua4Var.h) {
                f = ua4Var.g;
            } else {
                f = ua4Var.f;
            }
            int round = Math.round(f);
            int i = s0bVar.O;
            if (round != i) {
                ua4Var.a(i);
            }
        } else {
            ua4Var.c(s0bVar.O);
        }
        requestLayout();
        invalidate();
    }

    public s0b getLayout() {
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
        s0b s0bVar = this.a;
        s0bVar.S = false;
        s0bVar.d.K();
        s0bVar.e.b();
        sz4 sz4Var = s0bVar.y;
        sz4Var.d.K();
        pm.release((View) null, sz4Var.q);
        sz4Var.q = null;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        if (getParent() instanceof View) {
            i = ((View) getParent()).getHeight();
        } else {
            i = 0;
        }
        stb stbVar = this.b;
        if (stbVar != null) {
            stbVar.c(0.0f, getY(), getMeasuredWidth(), i);
        } else {
            wtb.q(0.0f, getY(), getMeasuredWidth(), i);
        }
        s0b s0bVar = this.a;
        this.c = (getWidth() - ((int) s0bVar.T.f)) / 2.0f;
        float M = s0bVar.T.f + pl.M(8.0f);
        float width = (getWidth() - M) / 2.0f;
        float M2 = this.d - pl.M(4.0f);
        RectF rectF = pl.P;
        rectF.set(width, M2, M + width, s0bVar.P + M2 + pl.M(8.0f));
        Rect rect = pl.Q;
        rectF.round(rect);
        this.e.setBounds(rect);
        this.e.draw(canvas);
        canvas.save();
        canvas.translate(this.c, this.d);
        s0bVar.b(canvas);
        s0bVar.c(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        s0b s0bVar = this.a;
        this.c = (size - ((int) s0bVar.T.f)) / 2.0f;
        float paddingTop = getPaddingTop();
        this.d = paddingTop;
        setMeasuredDimension(size, getPaddingBottom() + ((int) paddingTop) + s0bVar.P);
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
