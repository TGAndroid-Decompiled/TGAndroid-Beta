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
public final class v4b extends View {
    public final u4b a;
    public float b;
    public float c;
    public Drawable d;

    public v4b(int i, yxb yxbVar, Context context) {
        super(context);
        u4b u4bVar = new u4b(i, yxbVar, this);
        this.a = u4bVar;
        u4bVar.y.setCallback(this);
        rv7.i(this);
    }

    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str, boolean z) {
        float M;
        float f;
        u4b u4bVar = this.a;
        om omVar = u4bVar.e;
        m35 m35Var = u4bVar.j;
        ImageReceiver imageReceiver = u4bVar.d;
        u4bVar.N = false;
        u4bVar.Q = null;
        u4bVar.R = null;
        u4bVar.p = false;
        u4bVar.k = (TL_stars.starGiftAttributeBackdrop) d7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        u4bVar.l = (TL_stars.starGiftAttributePattern) d7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeModel stargiftattributemodel = u4bVar.m;
        u4bVar.m = (TL_stars.starGiftAttributeModel) d7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        Paint paint = u4bVar.f;
        u4bVar.h = null;
        paint.setShader(null);
        TL_stars.starGiftAttributePattern stargiftattributepattern = u4bVar.l;
        if (stargiftattributepattern != null) {
            omVar.i(stargiftattributepattern.document, false);
        } else {
            omVar.g(null, false);
        }
        TL_stars.starGiftAttributeModel stargiftattributemodel2 = u4bVar.m;
        if (stargiftattributemodel2 != null && (stargiftattributemodel == null || stargiftattributemodel.document.id != stargiftattributemodel2.document.id)) {
            imageReceiver.N(0);
            imageReceiver.e();
            imageReceiver.M(0);
            j9b.f1(imageReceiver, u4bVar.m.document, 110);
        }
        boolean z2 = tL_starGiftUnique.burned;
        u4bVar.L = z2;
        if (z2) {
            m35Var.f(cyb.u0(cyb.k7, u4bVar.c));
            u4bVar.M = ezb.b;
            m35Var.h(11, hi6.M0(2131749830, null), true);
        } else {
            m35Var.e(u4bVar.k, true, false);
            m35Var.h(11, hi6.M0(2131749831, null), true);
        }
        if (u4bVar.S) {
            imageReceiver.I();
            omVar.a();
            u4bVar.y.d.I();
        }
        if (bm.R1()) {
            M = bm.R0() * 0.6f;
        } else {
            M = (bm.q.x * 0.62f) - bm.M(34.0f);
        }
        u4bVar.O = o40.z(64.0f, (bm.q.y - a.getCurrentActionBarHeight()) - bm.m, (int) M);
        if (!bm.R1()) {
            u4bVar.O = (int) (u4bVar.O * 1.2f);
        }
        u4bVar.O -= bm.M(8.0f);
        u4bVar.m(tL_starGiftUnique, j, tL_textWithEntities, str);
        qb4 qb4Var = u4bVar.T;
        if (z) {
            if (qb4Var.h) {
                f = qb4Var.g;
            } else {
                f = qb4Var.f;
            }
            int round = Math.round(f);
            int i = u4bVar.O;
            if (round != i) {
                qb4Var.a(i);
            }
        } else {
            qb4Var.c(u4bVar.O);
        }
        requestLayout();
        invalidate();
    }

    public u4b getLayout() {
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
        u4b u4bVar = this.a;
        this.b = (getWidth() - ((int) u4bVar.T.f)) / 2.0f;
        float M = u4bVar.T.f + bm.M(8.0f);
        float width = (getWidth() - M) / 2.0f;
        float M2 = this.c - bm.M(4.0f);
        RectF rectF = bm.P;
        rectF.set(width, M2, M + width, u4bVar.P + M2 + bm.M(8.0f));
        Rect rect = bm.Q;
        rectF.round(rect);
        this.d.setBounds(rect);
        this.d.draw(canvas);
        canvas.save();
        canvas.translate(this.b, this.c);
        u4bVar.b(canvas);
        u4bVar.e(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        u4b u4bVar = this.a;
        this.b = (size - ((int) u4bVar.T.f)) / 2.0f;
        float paddingTop = getPaddingTop();
        this.c = paddingTop;
        setMeasuredDimension(size, getPaddingBottom() + ((int) paddingTop) + u4bVar.P);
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
