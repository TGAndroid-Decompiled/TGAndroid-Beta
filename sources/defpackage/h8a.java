package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class h8a extends FrameLayout {
    public final rtb a;
    public final TextView b;

    public h8a(Context context, rtb rtbVar) {
        super(context);
        int i;
        this.a = rtbVar;
        uub.h(wtb.e7, rtbVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        wt2.t(textView, 1, 14.0f);
        uub.X(textView, wtb.f7, rtbVar);
        if (of6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        addView(textView, sye.d(-1, -1.0f, (of6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(32.0f), 1073741824));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        uub.X(this.b, i, this.a);
    }
}
