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
public final class qdb extends View {
    public final pdb a;
    public float b;
    public float c;
    public Drawable d;

    public qdb(int i, z6c z6cVar, Context context) {
        super(context);
        pdb pdbVar = new pdb(i, z6cVar, this);
        this.a = pdbVar;
        pdbVar.y.setCallback(this);
        v28.i(this);
    }

    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str, boolean z) {
        float M;
        float f;
        pdb pdbVar = this.a;
        pn pnVar = pdbVar.e;
        y85 y85Var = pdbVar.j;
        ImageReceiver imageReceiver = pdbVar.d;
        pdbVar.N = false;
        pdbVar.Q = null;
        pdbVar.R = null;
        pdbVar.p = false;
        pdbVar.k = (TL_stars.starGiftAttributeBackdrop) zfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        pdbVar.l = (TL_stars.starGiftAttributePattern) zfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeModel stargiftattributemodel = pdbVar.m;
        pdbVar.m = (TL_stars.starGiftAttributeModel) zfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        Paint paint = pdbVar.f;
        pdbVar.h = null;
        paint.setShader(null);
        TL_stars.starGiftAttributePattern stargiftattributepattern = pdbVar.l;
        if (stargiftattributepattern != null) {
            pnVar.i(stargiftattributepattern.document, false);
        } else {
            pnVar.g(null, false);
        }
        TL_stars.starGiftAttributeModel stargiftattributemodel2 = pdbVar.m;
        if (stargiftattributemodel2 != null && (stargiftattributemodel == null || stargiftattributemodel.document.id != stargiftattributemodel2.document.id)) {
            imageReceiver.M(0);
            imageReceiver.e();
            imageReceiver.L(0);
            eib.m1(imageReceiver, pdbVar.m.document, 110);
        }
        boolean z2 = tL_starGiftUnique.burned;
        pdbVar.L = z2;
        if (z2) {
            y85Var.f(d7c.u0(d7c.k7, pdbVar.c));
            pdbVar.M = f8c.b;
            y85Var.h(11, uo6.M0(2131749759, null), true);
        } else {
            y85Var.e(pdbVar.k, true, false);
            y85Var.h(11, uo6.M0(2131749760, null), true);
        }
        if (pdbVar.S) {
            imageReceiver.H();
            pnVar.a();
            pdbVar.y.d.H();
        }
        if (cn.S1()) {
            M = cn.S0() * 0.6f;
        } else {
            M = (cn.q.x * 0.62f) - cn.M(34.0f);
        }
        pdbVar.O = y50.z(64.0f, (cn.q.y - a.getCurrentActionBarHeight()) - cn.m, (int) M);
        if (!cn.S1()) {
            pdbVar.O = (int) (pdbVar.O * 1.2f);
        }
        pdbVar.O -= cn.M(8.0f);
        pdbVar.m(tL_starGiftUnique, j, tL_textWithEntities, str);
        gg4 gg4Var = pdbVar.T;
        if (z) {
            if (gg4Var.h) {
                f = gg4Var.g;
            } else {
                f = gg4Var.f;
            }
            int round = Math.round(f);
            int i = pdbVar.O;
            if (round != i) {
                gg4Var.a(i);
            }
        } else {
            gg4Var.c(pdbVar.O);
        }
        requestLayout();
        invalidate();
    }

    public pdb getLayout() {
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
        pdb pdbVar = this.a;
        this.b = (getWidth() - ((int) pdbVar.T.f)) / 2.0f;
        float M = pdbVar.T.f + cn.M(8.0f);
        float width = (getWidth() - M) / 2.0f;
        float M2 = this.c - cn.M(4.0f);
        RectF rectF = cn.P;
        rectF.set(width, M2, M + width, pdbVar.P + M2 + cn.M(8.0f));
        Rect rect = cn.Q;
        rectF.round(rect);
        this.d.setBounds(rect);
        this.d.draw(canvas);
        canvas.save();
        canvas.translate(this.b, this.c);
        pdbVar.b(canvas);
        pdbVar.e(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        pdb pdbVar = this.a;
        this.b = (size - ((int) pdbVar.T.f)) / 2.0f;
        float paddingTop = getPaddingTop();
        this.c = paddingTop;
        setMeasuredDimension(size, getPaddingBottom() + ((int) paddingTop) + pdbVar.P);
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
