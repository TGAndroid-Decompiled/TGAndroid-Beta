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
public final class g2b extends View {
    public final f2b a;
    public final hvb b;
    public float c;
    public float d;
    public Drawable e;

    public g2b(int i, hvb hvbVar, Context context) {
        super(context);
        this.b = hvbVar;
        f2b f2bVar = new f2b(i, hvbVar, this);
        this.a = f2bVar;
        f2bVar.y.setCallback(this);
        rt7.i(this);
    }

    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str, boolean z) {
        float M;
        float f;
        f2b f2bVar = this.a;
        cm cmVar = f2bVar.e;
        n15 n15Var = f2bVar.j;
        ImageReceiver imageReceiver = f2bVar.d;
        f2bVar.N = false;
        f2bVar.Q = null;
        f2bVar.R = null;
        f2bVar.p = false;
        f2bVar.k = (TL_stars.starGiftAttributeBackdrop) o4b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        f2bVar.l = (TL_stars.starGiftAttributePattern) o4b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeModel stargiftattributemodel = f2bVar.m;
        f2bVar.m = (TL_stars.starGiftAttributeModel) o4b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        Paint paint = f2bVar.f;
        f2bVar.h = null;
        paint.setShader(null);
        TL_stars.starGiftAttributePattern stargiftattributepattern = f2bVar.l;
        if (stargiftattributepattern != null) {
            cmVar.i(stargiftattributepattern.document, false);
        } else {
            cmVar.g(null, false);
        }
        TL_stars.starGiftAttributeModel stargiftattributemodel2 = f2bVar.m;
        if (stargiftattributemodel2 != null && (stargiftattributemodel == null || stargiftattributemodel.document.id != stargiftattributemodel2.document.id)) {
            imageReceiver.N(0);
            imageReceiver.e();
            imageReceiver.M(0);
            t6b.e1(imageReceiver, f2bVar.m.document, 110);
        }
        boolean z2 = tL_starGiftUnique.burned;
        f2bVar.L = z2;
        if (z2) {
            n15Var.f(lvb.v0(lvb.q7, f2bVar.c));
            f2bVar.M = jwb.b;
            n15Var.h(11, ag6.M0(2131749831, null), true);
        } else {
            n15Var.e(f2bVar.k, true, false);
            n15Var.h(11, ag6.M0(2131749832, null), true);
        }
        if (f2bVar.S) {
            imageReceiver.I();
            cmVar.a();
            f2bVar.y.d.I();
        }
        if (pl.Q1()) {
            M = pl.Q0() * 0.6f;
        } else {
            M = (pl.q.x * 0.62f) - pl.M(34.0f);
        }
        f2bVar.O = a10.y(64.0f, (pl.q.y - a.getCurrentActionBarHeight()) - pl.m, (int) M);
        if (!pl.Q1()) {
            f2bVar.O = (int) (f2bVar.O * 1.2f);
        }
        f2bVar.O -= pl.M(8.0f);
        f2bVar.h(tL_starGiftUnique, j, tL_textWithEntities, str);
        ta4 ta4Var = f2bVar.T;
        if (z) {
            if (ta4Var.h) {
                f = ta4Var.g;
            } else {
                f = ta4Var.f;
            }
            int round = Math.round(f);
            int i = f2bVar.O;
            if (round != i) {
                ta4Var.a(i);
            }
        } else {
            ta4Var.c(f2bVar.O);
        }
        requestLayout();
        invalidate();
    }

    public f2b getLayout() {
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
        f2b f2bVar = this.a;
        f2bVar.S = false;
        f2bVar.d.K();
        f2bVar.e.b();
        a05 a05Var = f2bVar.y;
        a05Var.d.K();
        pm.release((View) null, a05Var.q);
        a05Var.q = null;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        if (getParent() instanceof View) {
            i = ((View) getParent()).getHeight();
        } else {
            i = 0;
        }
        hvb hvbVar = this.b;
        if (hvbVar != null) {
            hvbVar.c(0.0f, getY(), getMeasuredWidth(), i);
        } else {
            lvb.q(0.0f, getY(), getMeasuredWidth(), i);
        }
        f2b f2bVar = this.a;
        this.c = (getWidth() - ((int) f2bVar.T.f)) / 2.0f;
        float M = f2bVar.T.f + pl.M(8.0f);
        float width = (getWidth() - M) / 2.0f;
        float M2 = this.d - pl.M(4.0f);
        RectF rectF = pl.P;
        rectF.set(width, M2, M + width, f2bVar.P + M2 + pl.M(8.0f));
        Rect rect = pl.Q;
        rectF.round(rect);
        this.e.setBounds(rect);
        this.e.draw(canvas);
        canvas.save();
        canvas.translate(this.c, this.d);
        f2bVar.b(canvas);
        f2bVar.c(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        f2b f2bVar = this.a;
        this.c = (size - ((int) f2bVar.T.f)) / 2.0f;
        float paddingTop = getPaddingTop();
        this.d = paddingTop;
        setMeasuredDimension(size, getPaddingBottom() + ((int) paddingTop) + f2bVar.P);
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
