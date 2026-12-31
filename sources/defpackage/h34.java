package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class h34 extends ImageView {
    public int a;
    public boolean b;
    public pn c;
    public en d;
    public o24 e;
    public float f;
    public ValueAnimator h;

    public h34(Context context) {
        super(context);
        setScaleType(ImageView.ScaleType.CENTER);
        int i = ave.c6;
        rq9 W = ave.W(ave.v0(null, i, false), pm.M(2.0f), pm.M(2.0f));
        xve M = bwe.M(i);
        setBackground(W);
        bwe.j(this, W, null, M, null);
    }

    public final void a(sx3 sx3Var, boolean z) {
        setImageDrawable(sx3Var);
        this.b = z;
    }

    public final void b(pn pnVar, int i) {
        this.c = pnVar;
        en enVar = null;
        if (pnVar != null) {
            if (pnVar.standard) {
                i = 8;
            } else {
                int i2 = pnVar.cacheType;
                if (i2 >= 0) {
                    i = i2;
                }
            }
            TLRPC.Document document = pnVar.document;
            int i3 = zhf.w0;
            if (document != null) {
                enVar = en.l(i3, i, document);
            } else {
                enVar = en.m(i3, pnVar.documentId, null, i);
            }
        }
        en enVar2 = this.d;
        if (enVar2 == enVar) {
            return;
        }
        if (enVar2 != null && isAttachedToWindow()) {
            this.d.o(this);
        }
        this.d = enVar;
        if (enVar != null && isAttachedToWindow()) {
            this.d.b(this);
        }
        invalidate();
    }

    public pn getSpan() {
        return this.c;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        en enVar = this.d;
        if (enVar != null) {
            enVar.b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        en enVar = this.d;
        if (enVar != null) {
            enVar.o(this);
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h34.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.view.View");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i));
    }

    @Override
    public void setPressed(boolean z) {
        ValueAnimator valueAnimator;
        if (isPressed() != z) {
            super.setPressed(z);
            invalidate();
            if (z && (valueAnimator = this.h) != null) {
                valueAnimator.removeAllListeners();
                this.h.cancel();
            }
            if (!z) {
                float f = this.f;
                if (f != 0.0f) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                    this.h = ofFloat;
                    ofFloat.addUpdateListener(new ls1(this, (byte) 28));
                    this.h.addListener(new qf2(this, (byte) 22));
                    c50.p(5.0f, this.h);
                    this.h.setDuration(350L);
                    this.h.start();
                }
            }
        }
    }
}
