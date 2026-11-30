package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class p6a extends FrameLayout {
    public final trb a;
    public final TextView b;

    public p6a(Context context, trb trbVar) {
        super(context);
        int i;
        this.a = trbVar;
        vsb.h(xrb.e7, trbVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        ls2.s(textView, 1, 14.0f);
        vsb.X(textView, xrb.f7, trbVar);
        if (xd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        addView(textView, rwe.d(-1, -1.0f, (xd6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(32.0f), 1073741824));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        vsb.X(this.b, i, this.a);
    }
}
