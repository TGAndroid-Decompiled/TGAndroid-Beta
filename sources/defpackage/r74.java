package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class r74 extends ImageView {
    public int a;
    public boolean b;
    public cn c;
    public rm d;
    public w64 e;
    public float f;
    public ValueAnimator h;

    public r74(Context context) {
        super(context);
        setScaleType(ImageView.ScaleType.CENTER);
        int i = j6c.c6;
        w2a V = j6c.V(j6c.v0(null, i, false), cm.M(2.0f), cm.M(2.0f));
        i7c M = m7c.M(i);
        setBackground(V);
        m7c.j(this, V, null, M, null);
    }

    public final void a(i14 i14Var, boolean z) {
        setImageDrawable(i14Var);
        this.b = z;
    }

    public final void b(cn cnVar, int i) {
        this.c = cnVar;
        rm rmVar = null;
        if (cnVar != null) {
            if (cnVar.standard) {
                i = 8;
            } else {
                int i2 = cnVar.cacheType;
                if (i2 >= 0) {
                    i = i2;
                }
            }
            TLRPC.Document document = cnVar.document;
            int i3 = ztc.w0;
            if (document != null) {
                rmVar = rm.l(i3, i, document);
            } else {
                rmVar = rm.m(i3, cnVar.documentId, null, i);
            }
        }
        rm rmVar2 = this.d;
        if (rmVar2 == rmVar) {
            return;
        }
        if (rmVar2 != null && isAttachedToWindow()) {
            this.d.o(this);
        }
        this.d = rmVar;
        if (rmVar != null && isAttachedToWindow()) {
            this.d.b(this);
        }
        invalidate();
    }

    public cn getSpan() {
        return this.c;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rm rmVar = this.d;
        if (rmVar != null) {
            rmVar.b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rm rmVar = this.d;
        if (rmVar != null) {
            rmVar.o(this);
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r74.onDraw(android.graphics.Canvas):void");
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
                    ofFloat.addUpdateListener(new h12(this, (byte) 27));
                    this.h.addListener(new bk2(this, (byte) 21));
                    y40.p(5.0f, this.h);
                    this.h.setDuration(350L);
                    this.h.start();
                }
            }
        }
    }
}
