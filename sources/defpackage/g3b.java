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
public final class g3b extends View {
    public final f3b a;
    public final ewb b;
    public float c;
    public float d;
    public Drawable e;

    public g3b(int i, ewb ewbVar, Context context) {
        super(context);
        this.b = ewbVar;
        f3b f3bVar = new f3b(i, ewbVar, this);
        this.a = f3bVar;
        f3bVar.y.setCallback(this);
        ru7.i(this);
    }

    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str, boolean z) {
        float M;
        float f;
        f3b f3bVar = this.a;
        nm nmVar = f3bVar.e;
        x25 x25Var = f3bVar.j;
        ImageReceiver imageReceiver = f3bVar.d;
        f3bVar.N = false;
        f3bVar.Q = null;
        f3bVar.R = null;
        f3bVar.p = false;
        f3bVar.k = (TL_stars.starGiftAttributeBackdrop) o5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        f3bVar.l = (TL_stars.starGiftAttributePattern) o5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeModel stargiftattributemodel = f3bVar.m;
        f3bVar.m = (TL_stars.starGiftAttributeModel) o5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        Paint paint = f3bVar.f;
        f3bVar.h = null;
        paint.setShader(null);
        TL_stars.starGiftAttributePattern stargiftattributepattern = f3bVar.l;
        if (stargiftattributepattern != null) {
            nmVar.i(stargiftattributepattern.document, false);
        } else {
            nmVar.g(null, false);
        }
        TL_stars.starGiftAttributeModel stargiftattributemodel2 = f3bVar.m;
        if (stargiftattributemodel2 != null && (stargiftattributemodel == null || stargiftattributemodel.document.id != stargiftattributemodel2.document.id)) {
            imageReceiver.N(0);
            imageReceiver.e();
            imageReceiver.M(0);
            t7b.f1(imageReceiver, f3bVar.m.document, 110);
        }
        boolean z2 = tL_starGiftUnique.burned;
        f3bVar.L = z2;
        if (z2) {
            x25Var.f(jwb.w0(jwb.q7, f3bVar.c));
            f3bVar.M = hxb.b;
            x25Var.h(11, jh6.M0(2131749834, null), true);
        } else {
            x25Var.e(f3bVar.k, true, false);
            x25Var.h(11, jh6.M0(2131749835, null), true);
        }
        if (f3bVar.S) {
            imageReceiver.I();
            nmVar.a();
            f3bVar.y.d.I();
        }
        if (am.R1()) {
            M = am.R0() * 0.6f;
        } else {
            M = (am.q.x * 0.62f) - am.M(34.0f);
        }
        f3bVar.O = j10.y(64.0f, (am.q.y - a.getCurrentActionBarHeight()) - am.m, (int) M);
        if (!am.R1()) {
            f3bVar.O = (int) (f3bVar.O * 1.2f);
        }
        f3bVar.O -= am.M(8.0f);
        f3bVar.h(tL_starGiftUnique, j, tL_textWithEntities, str);
        ab4 ab4Var = f3bVar.T;
        if (z) {
            if (ab4Var.h) {
                f = ab4Var.g;
            } else {
                f = ab4Var.f;
            }
            int round = Math.round(f);
            int i = f3bVar.O;
            if (round != i) {
                ab4Var.a(i);
            }
        } else {
            ab4Var.c(f3bVar.O);
        }
        requestLayout();
        invalidate();
    }

    public f3b getLayout() {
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
        f3b f3bVar = this.a;
        f3bVar.S = false;
        f3bVar.d.K();
        f3bVar.e.b();
        k15 k15Var = f3bVar.y;
        k15Var.d.K();
        an.release((View) null, k15Var.q);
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
        ewb ewbVar = this.b;
        if (ewbVar != null) {
            ewbVar.c(0.0f, getY(), getMeasuredWidth(), i);
        } else {
            jwb.q(0.0f, getY(), getMeasuredWidth(), i);
        }
        f3b f3bVar = this.a;
        this.c = (getWidth() - ((int) f3bVar.T.f)) / 2.0f;
        float M = f3bVar.T.f + am.M(8.0f);
        float width = (getWidth() - M) / 2.0f;
        float M2 = this.d - am.M(4.0f);
        RectF rectF = am.P;
        rectF.set(width, M2, M + width, f3bVar.P + M2 + am.M(8.0f));
        Rect rect = am.Q;
        rectF.round(rect);
        this.e.setBounds(rect);
        this.e.draw(canvas);
        canvas.save();
        canvas.translate(this.c, this.d);
        f3bVar.b(canvas);
        f3bVar.c(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        f3b f3bVar = this.a;
        this.c = (size - ((int) f3bVar.T.f)) / 2.0f;
        float paddingTop = getPaddingTop();
        this.d = paddingTop;
        setMeasuredDimension(size, getPaddingBottom() + ((int) paddingTop) + f3bVar.P);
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
