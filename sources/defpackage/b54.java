package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class b54 extends View {
    public ao a;
    public ValueAnimator b;
    public float c;

    public TLRPC.Document getDocument() {
        ao aoVar = this.a;
        if (aoVar != null) {
            TLRPC.Document document = aoVar.document;
            if (document == null) {
                return pn.e(mfe.w0, aoVar.getDocumentId());
            }
            return document;
        }
        return null;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(an.M(2.0f), an.M(2.0f), an.M(2.0f), an.M(2.0f));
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
                    ofFloat.addUpdateListener(new vu1(this, (byte) 24));
                    this.b.addListener(new qi2(this, (byte) 21));
                    w50.p(5.0f, this.b);
                    this.b.setDuration(350L);
                    this.b.start();
                }
            }
        }
    }
}
