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
public final class p2b extends View {
    public final o2b a;
    public final nvb b;
    public float c;
    public float d;
    public Drawable e;

    public p2b(int i, nvb nvbVar, Context context) {
        super(context);
        this.b = nvbVar;
        o2b o2bVar = new o2b(i, nvbVar, this);
        this.a = o2bVar;
        o2bVar.y.setCallback(this);
        yt7.i(this);
    }

    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str, boolean z) {
        float M;
        float f;
        o2b o2bVar = this.a;
        hm hmVar = o2bVar.e;
        t15 t15Var = o2bVar.j;
        ImageReceiver imageReceiver = o2bVar.d;
        o2bVar.N = false;
        o2bVar.Q = null;
        o2bVar.R = null;
        o2bVar.p = false;
        o2bVar.k = (TL_stars.starGiftAttributeBackdrop) x4b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        o2bVar.l = (TL_stars.starGiftAttributePattern) x4b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeModel stargiftattributemodel = o2bVar.m;
        o2bVar.m = (TL_stars.starGiftAttributeModel) x4b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        Paint paint = o2bVar.f;
        o2bVar.h = null;
        paint.setShader(null);
        TL_stars.starGiftAttributePattern stargiftattributepattern = o2bVar.l;
        if (stargiftattributepattern != null) {
            hmVar.i(stargiftattributepattern.document, false);
        } else {
            hmVar.g(null, false);
        }
        TL_stars.starGiftAttributeModel stargiftattributemodel2 = o2bVar.m;
        if (stargiftattributemodel2 != null && (stargiftattributemodel == null || stargiftattributemodel.document.id != stargiftattributemodel2.document.id)) {
            imageReceiver.N(0);
            imageReceiver.e();
            imageReceiver.M(0);
            c7b.e1(imageReceiver, o2bVar.m.document, 110);
        }
        boolean z2 = tL_starGiftUnique.burned;
        o2bVar.L = z2;
        if (z2) {
            t15Var.f(svb.w0(svb.q7, o2bVar.c));
            o2bVar.M = qwb.b;
            t15Var.h(11, fg6.M0(2131749832, null), true);
        } else {
            t15Var.e(o2bVar.k, true, false);
            t15Var.h(11, fg6.M0(2131749833, null), true);
        }
        if (o2bVar.S) {
            imageReceiver.I();
            hmVar.a();
            o2bVar.y.d.I();
        }
        if (ul.Q1()) {
            M = ul.Q0() * 0.6f;
        } else {
            M = (ul.q.x * 0.62f) - ul.M(34.0f);
        }
        o2bVar.O = f10.y(64.0f, (ul.q.y - a.getCurrentActionBarHeight()) - ul.m, (int) M);
        if (!ul.Q1()) {
            o2bVar.O = (int) (o2bVar.O * 1.2f);
        }
        o2bVar.O -= ul.M(8.0f);
        o2bVar.h(tL_starGiftUnique, j, tL_textWithEntities, str);
        xa4 xa4Var = o2bVar.T;
        if (z) {
            if (xa4Var.h) {
                f = xa4Var.g;
            } else {
                f = xa4Var.f;
            }
            int round = Math.round(f);
            int i = o2bVar.O;
            if (round != i) {
                xa4Var.a(i);
            }
        } else {
            xa4Var.c(o2bVar.O);
        }
        requestLayout();
        invalidate();
    }

    public o2b getLayout() {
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
        o2b o2bVar = this.a;
        o2bVar.S = false;
        o2bVar.d.K();
        o2bVar.e.b();
        g05 g05Var = o2bVar.y;
        g05Var.d.K();
        um.release((View) null, g05Var.q);
        g05Var.q = null;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        if (getParent() instanceof View) {
            i = ((View) getParent()).getHeight();
        } else {
            i = 0;
        }
        nvb nvbVar = this.b;
        if (nvbVar != null) {
            nvbVar.c(0.0f, getY(), getMeasuredWidth(), i);
        } else {
            svb.q(0.0f, getY(), getMeasuredWidth(), i);
        }
        o2b o2bVar = this.a;
        this.c = (getWidth() - ((int) o2bVar.T.f)) / 2.0f;
        float M = o2bVar.T.f + ul.M(8.0f);
        float width = (getWidth() - M) / 2.0f;
        float M2 = this.d - ul.M(4.0f);
        RectF rectF = ul.P;
        rectF.set(width, M2, M + width, o2bVar.P + M2 + ul.M(8.0f));
        Rect rect = ul.Q;
        rectF.round(rect);
        this.e.setBounds(rect);
        this.e.draw(canvas);
        canvas.save();
        canvas.translate(this.c, this.d);
        o2bVar.b(canvas);
        o2bVar.c(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        o2b o2bVar = this.a;
        this.c = (size - ((int) o2bVar.T.f)) / 2.0f;
        float paddingTop = getPaddingTop();
        this.d = paddingTop;
        setMeasuredDimension(size, getPaddingBottom() + ((int) paddingTop) + o2bVar.P);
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
