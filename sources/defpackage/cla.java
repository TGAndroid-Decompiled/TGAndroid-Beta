package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class cla extends FrameLayout {
    public final krd a;
    public final TextView b;

    public cla(Context context, krd krdVar) {
        super(context);
        int i;
        this.a = krdVar;
        qsd.h(ord.Y6, krdVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        sw2.t(textView, 1, 14.0f);
        qsd.X(textView, ord.Z6, krdVar);
        if (qo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        addView(textView, tzg.d(-1, -1.0f, (qo6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(32.0f), 1073741824));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        qsd.X(this.b, i, this.a);
    }
}
