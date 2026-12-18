package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class a44 extends View {
    public cn a;
    public ValueAnimator b;
    public float c;

    public TLRPC.Document getDocument() {
        cn cnVar = this.a;
        if (cnVar != null) {
            TLRPC.Document document = cnVar.document;
            if (document == null) {
                return rm.e(ztc.w0, cnVar.getDocumentId());
            }
            return document;
        }
        return null;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(cm.M(2.0f), cm.M(2.0f), cm.M(2.0f), cm.M(2.0f));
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
                    ofFloat.addUpdateListener(new h12(this, (byte) 23));
                    this.b.addListener(new bk2(this, (byte) 19));
                    y40.p(5.0f, this.b);
                    this.b.setDuration(350L);
                    this.b.start();
                }
            }
        }
    }
}
