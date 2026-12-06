package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class aaa extends FrameLayout {
    public final nvb a;
    public final TextView b;

    public aaa(Context context, nvb nvbVar) {
        super(context);
        int i;
        this.a = nvbVar;
        qwb.h(svb.e7, nvbVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        gu2.s(textView, 1, 14.0f);
        qwb.X(textView, svb.f7, nvbVar);
        if (fg6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        addView(textView, n0f.d(-1, -1.0f, (fg6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(32.0f), 1073741824));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        qwb.X(this.b, i, this.a);
    }
}
