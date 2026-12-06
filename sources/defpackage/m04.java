package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class m04 extends View {
    public ur5[] a;
    public am b;
    public um c;
    public ValueAnimator d;
    public float e;

    public TLRPC.Document getDocument() {
        um umVar = this.c;
        if (umVar != null) {
            TLRPC.Document document = umVar.document;
            if (document == null) {
                return jm.e(uic.t0, umVar.getDocumentId());
            }
            return document;
        }
        return null;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(ul.M(2.0f), ul.M(2.0f), ul.M(2.0f), ul.M(2.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824));
    }

    @Override
    public void setPressed(boolean z) {
        ValueAnimator valueAnimator;
        if (isPressed() != z) {
            super.setPressed(z);
            invalidate();
            if (z && (valueAnimator = this.d) != null) {
                valueAnimator.removeAllListeners();
                this.d.cancel();
            }
            if (!z) {
                float f = this.e;
                if (f != 0.0f) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                    this.d = ofFloat;
                    ofFloat.addUpdateListener(new lt1(this, (byte) 23));
                    this.d.addListener(new ji2(this, (byte) 18));
                    f10.o(5.0f, this.d);
                    this.d.setDuration(350L);
                    this.d.start();
                }
            }
        }
    }
}
