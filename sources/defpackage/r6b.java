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
public final class r6b extends View {
    public final q6b a;
    public float b;
    public float c;
    public Drawable d;

    public r6b(int i, k0c k0cVar, Context context) {
        super(context);
        q6b q6bVar = new q6b(i, k0cVar, this);
        this.a = q6bVar;
        q6bVar.y.setCallback(this);
        xw7.i(this);
    }

    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str, boolean z) {
        float M;
        float f;
        q6b q6bVar = this.a;
        om omVar = q6bVar.e;
        x35 x35Var = q6bVar.j;
        ImageReceiver imageReceiver = q6bVar.d;
        q6bVar.N = false;
        q6bVar.Q = null;
        q6bVar.R = null;
        q6bVar.p = false;
        q6bVar.k = (TL_stars.starGiftAttributeBackdrop) a9b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        q6bVar.l = (TL_stars.starGiftAttributePattern) a9b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeModel stargiftattributemodel = q6bVar.m;
        q6bVar.m = (TL_stars.starGiftAttributeModel) a9b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        Paint paint = q6bVar.f;
        q6bVar.h = null;
        paint.setShader(null);
        TL_stars.starGiftAttributePattern stargiftattributepattern = q6bVar.l;
        if (stargiftattributepattern != null) {
            omVar.i(stargiftattributepattern.document, false);
        } else {
            omVar.g(null, false);
        }
        TL_stars.starGiftAttributeModel stargiftattributemodel2 = q6bVar.m;
        if (stargiftattributemodel2 != null && (stargiftattributemodel == null || stargiftattributemodel.document.id != stargiftattributemodel2.document.id)) {
            imageReceiver.M(0);
            imageReceiver.e();
            imageReceiver.L(0);
            fbb.f1(imageReceiver, q6bVar.m.document, 110);
        }
        boolean z2 = tL_starGiftUnique.burned;
        q6bVar.L = z2;
        if (z2) {
            x35Var.f(p0c.u0(p0c.k7, q6bVar.c));
            q6bVar.M = r1c.b;
            x35Var.h(11, wi6.M0(2131749793, null), true);
        } else {
            x35Var.e(q6bVar.k, true, false);
            x35Var.h(11, wi6.M0(2131749794, null), true);
        }
        if (q6bVar.S) {
            imageReceiver.H();
            omVar.a();
            q6bVar.y.d.H();
        }
        if (bm.S1()) {
            M = bm.S0() * 0.6f;
        } else {
            M = (bm.q.x * 0.62f) - bm.M(34.0f);
        }
        q6bVar.O = o40.z(64.0f, (bm.q.y - a.getCurrentActionBarHeight()) - bm.m, (int) M);
        if (!bm.S1()) {
            q6bVar.O = (int) (q6bVar.O * 1.2f);
        }
        q6bVar.O -= bm.M(8.0f);
        q6bVar.m(tL_starGiftUnique, j, tL_textWithEntities, str);
        ob4 ob4Var = q6bVar.T;
        if (z) {
            if (ob4Var.h) {
                f = ob4Var.g;
            } else {
                f = ob4Var.f;
            }
            int round = Math.round(f);
            int i = q6bVar.O;
            if (round != i) {
                ob4Var.a(i);
            }
        } else {
            ob4Var.c(q6bVar.O);
        }
        requestLayout();
        invalidate();
    }

    public q6b getLayout() {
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
        q6b q6bVar = this.a;
        this.b = (getWidth() - ((int) q6bVar.T.f)) / 2.0f;
        float M = q6bVar.T.f + bm.M(8.0f);
        float width = (getWidth() - M) / 2.0f;
        float M2 = this.c - bm.M(4.0f);
        RectF rectF = bm.P;
        rectF.set(width, M2, M + width, q6bVar.P + M2 + bm.M(8.0f));
        Rect rect = bm.Q;
        rectF.round(rect);
        this.d.setBounds(rect);
        this.d.draw(canvas);
        canvas.save();
        canvas.translate(this.b, this.c);
        q6bVar.b(canvas);
        q6bVar.e(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        q6b q6bVar = this.a;
        this.b = (size - ((int) q6bVar.T.f)) / 2.0f;
        float paddingTop = getPaddingTop();
        this.c = paddingTop;
        setMeasuredDimension(size, getPaddingBottom() + ((int) paddingTop) + q6bVar.P);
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
