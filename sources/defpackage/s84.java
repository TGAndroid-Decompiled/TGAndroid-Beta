package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class s84 extends ImageView {
    public int a;
    public boolean b;
    public ao c;
    public pn d;
    public x74 e;
    public float f;
    public ValueAnimator h;

    public s84(Context context) {
        super(context);
        setScaleType(ImageView.ScaleType.CENTER);
        int i = ord.c6;
        e4a W = ord.W(ord.v0(null, i, false), an.M(2.0f), an.M(2.0f));
        msd M = qsd.M(i);
        setBackground(W);
        qsd.j(this, W, null, M, null);
    }

    public final void a(l24 l24Var, boolean z) {
        setImageDrawable(l24Var);
        this.b = z;
    }

    public final void b(ao aoVar, int i) {
        this.c = aoVar;
        pn pnVar = null;
        if (aoVar != null) {
            if (aoVar.standard) {
                i = 8;
            } else {
                int i2 = aoVar.cacheType;
                if (i2 >= 0) {
                    i = i2;
                }
            }
            TLRPC.Document document = aoVar.document;
            int i3 = mfe.w0;
            if (document != null) {
                pnVar = pn.l(i3, i, document);
            } else {
                pnVar = pn.m(i3, aoVar.documentId, null, i);
            }
        }
        pn pnVar2 = this.d;
        if (pnVar2 == pnVar) {
            return;
        }
        if (pnVar2 != null && isAttachedToWindow()) {
            this.d.o(this);
        }
        this.d = pnVar;
        if (pnVar != null && isAttachedToWindow()) {
            this.d.b(this);
        }
        invalidate();
    }

    public ao getSpan() {
        return this.c;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        pn pnVar = this.d;
        if (pnVar != null) {
            pnVar.b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pn pnVar = this.d;
        if (pnVar != null) {
            pnVar.o(this);
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s84.onDraw(android.graphics.Canvas):void");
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
                    ofFloat.addUpdateListener(new vu1(this, (byte) 28));
                    this.h.addListener(new qi2(this, (byte) 23));
                    w50.p(5.0f, this.h);
                    this.h.setDuration(350L);
                    this.h.start();
                }
            }
        }
    }
}
