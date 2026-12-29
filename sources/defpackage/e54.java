package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class e54 extends ImageView {
    public int a;
    public boolean b;
    public nn c;
    public cn d;
    public j44 e;
    public float f;
    public ValueAnimator h;

    public e54(Context context) {
        super(context);
        setScaleType(ImageView.ScaleType.CENTER);
        int i = yle.c6;
        qw9 W = yle.W(yle.v0(null, i, false), nm.M(2.0f), nm.M(2.0f));
        wme M = ane.M(i);
        setBackground(W);
        ane.j(this, W, null, M, null);
    }

    public final void a(kz3 kz3Var, boolean z) {
        setImageDrawable(kz3Var);
        this.b = z;
    }

    public final void b(nn nnVar, int i) {
        this.c = nnVar;
        cn cnVar = null;
        if (nnVar != null) {
            if (nnVar.standard) {
                i = 8;
            } else {
                int i2 = nnVar.cacheType;
                if (i2 >= 0) {
                    i = i2;
                }
            }
            TLRPC.Document document = nnVar.document;
            int i3 = t9f.w0;
            if (document != null) {
                cnVar = cn.l(i3, i, document);
            } else {
                cnVar = cn.m(i3, nnVar.documentId, null, i);
            }
        }
        cn cnVar2 = this.d;
        if (cnVar2 == cnVar) {
            return;
        }
        if (cnVar2 != null && isAttachedToWindow()) {
            this.d.o(this);
        }
        this.d = cnVar;
        if (cnVar != null && isAttachedToWindow()) {
            this.d.b(this);
        }
        invalidate();
    }

    public nn getSpan() {
        return this.c;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        cn cnVar = this.d;
        if (cnVar != null) {
            cnVar.b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cn cnVar = this.d;
        if (cnVar != null) {
            cnVar.o(this);
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e54.onDraw(android.graphics.Canvas):void");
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
                    ofFloat.addUpdateListener(new jt1(this, (byte) 28));
                    this.h.addListener(new dh2(this, (byte) 22));
                    h50.p(5.0f, this.h);
                    this.h.setDuration(350L);
                    this.h.start();
                }
            }
        }
    }
}
