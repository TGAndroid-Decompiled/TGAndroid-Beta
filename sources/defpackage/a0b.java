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
public final class a0b extends View {
    public final zza a;
    public final atb b;
    public float c;
    public float d;
    public Drawable e;

    public a0b(int i, atb atbVar, Context context) {
        super(context);
        this.b = atbVar;
        zza zzaVar = new zza(i, atbVar, this);
        this.a = zzaVar;
        zzaVar.y.setCallback(this);
        or7.i(this);
    }

    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str, boolean z) {
        float M;
        float f;
        zza zzaVar = this.a;
        tl tlVar = zzaVar.e;
        j05 j05Var = zzaVar.j;
        ImageReceiver imageReceiver = zzaVar.d;
        zzaVar.N = false;
        zzaVar.Q = null;
        zzaVar.R = null;
        zzaVar.p = false;
        zzaVar.k = (TL_stars.starGiftAttributeBackdrop) j2b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        zzaVar.l = (TL_stars.starGiftAttributePattern) j2b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeModel stargiftattributemodel = zzaVar.m;
        zzaVar.m = (TL_stars.starGiftAttributeModel) j2b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        Paint paint = zzaVar.f;
        zzaVar.h = null;
        paint.setShader(null);
        TL_stars.starGiftAttributePattern stargiftattributepattern = zzaVar.l;
        if (stargiftattributepattern != null) {
            tlVar.i(stargiftattributepattern.document, false);
        } else {
            tlVar.g(null, false);
        }
        TL_stars.starGiftAttributeModel stargiftattributemodel2 = zzaVar.m;
        if (stargiftattributemodel2 != null && (stargiftattributemodel == null || stargiftattributemodel.document.id != stargiftattributemodel2.document.id)) {
            imageReceiver.N(0);
            imageReceiver.e();
            imageReceiver.M(0);
            m4b.e1(imageReceiver, zzaVar.m.document, 110);
        }
        boolean z2 = tL_starGiftUnique.burned;
        zzaVar.L = z2;
        if (z2) {
            j05Var.f(etb.v0(etb.q7, zzaVar.c));
            zzaVar.M = cub.b;
            j05Var.h(11, ue6.M0(2131749831, null), true);
        } else {
            j05Var.e(zzaVar.k, true, false);
            j05Var.h(11, ue6.M0(2131749832, null), true);
        }
        if (zzaVar.S) {
            imageReceiver.I();
            tlVar.a();
            zzaVar.y.d.I();
        }
        if (gl.P1()) {
            M = gl.Q0() * 0.6f;
        } else {
            M = (gl.q.x * 0.62f) - gl.M(34.0f);
        }
        zzaVar.O = m00.y(64.0f, (gl.q.y - a.getCurrentActionBarHeight()) - gl.m, (int) M);
        if (!gl.P1()) {
            zzaVar.O = (int) (zzaVar.O * 1.2f);
        }
        zzaVar.O -= gl.M(8.0f);
        zzaVar.h(tL_starGiftUnique, j, tL_textWithEntities, str);
        z94 z94Var = zzaVar.T;
        if (z) {
            if (z94Var.h) {
                f = z94Var.g;
            } else {
                f = z94Var.f;
            }
            int round = Math.round(f);
            int i = zzaVar.O;
            if (round != i) {
                z94Var.a(i);
            }
        } else {
            z94Var.c(zzaVar.O);
        }
        requestLayout();
        invalidate();
    }

    public zza getLayout() {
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
        zza zzaVar = this.a;
        zzaVar.S = false;
        zzaVar.d.K();
        zzaVar.e.b();
        wy4 wy4Var = zzaVar.y;
        wy4Var.d.K();
        gm.release((View) null, wy4Var.q);
        wy4Var.q = null;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        if (getParent() instanceof View) {
            i = ((View) getParent()).getHeight();
        } else {
            i = 0;
        }
        atb atbVar = this.b;
        if (atbVar != null) {
            atbVar.c(0.0f, getY(), getMeasuredWidth(), i);
        } else {
            etb.q(0.0f, getY(), getMeasuredWidth(), i);
        }
        zza zzaVar = this.a;
        this.c = (getWidth() - ((int) zzaVar.T.f)) / 2.0f;
        float M = zzaVar.T.f + gl.M(8.0f);
        float width = (getWidth() - M) / 2.0f;
        float M2 = this.d - gl.M(4.0f);
        RectF rectF = gl.P;
        rectF.set(width, M2, M + width, zzaVar.P + M2 + gl.M(8.0f));
        Rect rect = gl.Q;
        rectF.round(rect);
        this.e.setBounds(rect);
        this.e.draw(canvas);
        canvas.save();
        canvas.translate(this.c, this.d);
        zzaVar.b(canvas);
        zzaVar.c(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        zza zzaVar = this.a;
        this.c = (size - ((int) zzaVar.T.f)) / 2.0f;
        float paddingTop = getPaddingTop();
        this.d = paddingTop;
        setMeasuredDimension(size, getPaddingBottom() + ((int) paddingTop) + zzaVar.P);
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
