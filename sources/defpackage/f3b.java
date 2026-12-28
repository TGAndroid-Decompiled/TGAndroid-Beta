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
public final class f3b extends View {
    public final e3b a;
    public float b;
    public float c;
    public Drawable d;

    public f3b(int i, wie wieVar, Context context) {
        super(context);
        e3b e3bVar = new e3b(i, wieVar, this);
        this.a = e3bVar;
        e3bVar.y.setCallback(this);
        yv7.i(this);
    }

    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str, boolean z) {
        float M;
        float f;
        e3b e3bVar = this.a;
        an anVar = e3bVar.e;
        t45 t45Var = e3bVar.j;
        ImageReceiver imageReceiver = e3bVar.d;
        e3bVar.N = false;
        e3bVar.Q = null;
        e3bVar.R = null;
        e3bVar.p = false;
        e3bVar.k = (rpc) o5b.i(tL_starGiftUnique.attributes, rpc.class);
        e3bVar.l = (xpc) o5b.i(tL_starGiftUnique.attributes, xpc.class);
        tpc tpcVar = e3bVar.m;
        e3bVar.m = (tpc) o5b.i(tL_starGiftUnique.attributes, tpc.class);
        Paint paint = e3bVar.f;
        e3bVar.h = null;
        paint.setShader(null);
        xpc xpcVar = e3bVar.l;
        if (xpcVar != null) {
            anVar.i(xpcVar.document, false);
        } else {
            anVar.g(null, false);
        }
        tpc tpcVar2 = e3bVar.m;
        if (tpcVar2 != null && (tpcVar == null || tpcVar.document.id != tpcVar2.document.id)) {
            imageReceiver.M(0);
            imageReceiver.e();
            imageReceiver.L(0);
            s7b.m1(imageReceiver, e3bVar.m.document, 110);
        }
        boolean z2 = tL_starGiftUnique.burned;
        e3bVar.L = z2;
        if (z2) {
            t45Var.f(aje.u0(aje.k7, e3bVar.c));
            e3bVar.M = cke.b;
            t45Var.h(11, ki6.M0(2131749759, null), true);
        } else {
            t45Var.e(e3bVar.k, true, false);
            t45Var.h(11, ki6.M0(2131749760, null), true);
        }
        if (e3bVar.S) {
            imageReceiver.H();
            anVar.a();
            e3bVar.y.d.H();
        }
        if (nm.S1()) {
            M = nm.S0() * 0.6f;
        } else {
            M = (nm.q.x * 0.62f) - nm.M(34.0f);
        }
        e3bVar.O = h50.z(64.0f, (nm.q.y - a.getCurrentActionBarHeight()) - nm.m, (int) M);
        if (!nm.S1()) {
            e3bVar.O = (int) (e3bVar.O * 1.2f);
        }
        e3bVar.O -= nm.M(8.0f);
        e3bVar.m(tL_starGiftUnique, j, tL_textWithEntities, str);
        lc4 lc4Var = e3bVar.T;
        if (z) {
            if (lc4Var.h) {
                f = lc4Var.g;
            } else {
                f = lc4Var.f;
            }
            int round = Math.round(f);
            int i = e3bVar.O;
            if (round != i) {
                lc4Var.a(i);
            }
        } else {
            lc4Var.c(e3bVar.O);
        }
        requestLayout();
        invalidate();
    }

    public e3b getLayout() {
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
        e3b e3bVar = this.a;
        this.b = (getWidth() - ((int) e3bVar.T.f)) / 2.0f;
        float M = e3bVar.T.f + nm.M(8.0f);
        float width = (getWidth() - M) / 2.0f;
        float M2 = this.c - nm.M(4.0f);
        RectF rectF = nm.P;
        rectF.set(width, M2, M + width, e3bVar.P + M2 + nm.M(8.0f));
        Rect rect = nm.Q;
        rectF.round(rect);
        this.d.setBounds(rect);
        this.d.draw(canvas);
        canvas.save();
        canvas.translate(this.b, this.c);
        e3bVar.b(canvas);
        e3bVar.e(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        e3b e3bVar = this.a;
        this.b = (size - ((int) e3bVar.T.f)) / 2.0f;
        float paddingTop = getPaddingTop();
        this.c = paddingTop;
        setMeasuredDimension(size, getPaddingBottom() + ((int) paddingTop) + e3bVar.P);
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
