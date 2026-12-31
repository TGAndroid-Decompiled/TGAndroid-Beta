package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class f04 extends View {
    public pn a;
    public ValueAnimator b;
    public float c;

    public TLRPC.Document getDocument() {
        pn pnVar = this.a;
        if (pnVar != null) {
            TLRPC.Document document = pnVar.document;
            if (document == null) {
                return en.e(zhf.w0, pnVar.getDocumentId());
            }
            return document;
        }
        return null;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(pm.M(2.0f), pm.M(2.0f), pm.M(2.0f), pm.M(2.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824));
    }

    @Override
    public void setPressed(boolean z) {
        ValueAnimator valueAnimator;
        if (isPressed() != z) {
            super.setPressed(z);
            invalidate();
            if (z && (valueAnimator = this.b) != null) {
                valueAnimator.removeAllListeners();
                this.b.cancel();
            }
            if (!z) {
                float f = this.c;
                if (f != 0.0f) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                    this.b = ofFloat;
                    ofFloat.addUpdateListener(new ls1(this, (byte) 24));
                    this.b.addListener(new qf2(this, (byte) 20));
                    c50.p(5.0f, this.b);
                    this.b.setDuration(350L);
                    this.b.start();
                }
            }
        }
    }
}
