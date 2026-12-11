package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class naa extends FrameLayout {
    public final ewb a;
    public final TextView b;

    public naa(Context context, ewb ewbVar) {
        super(context);
        int i;
        this.a = ewbVar;
        hxb.h(jwb.e7, ewbVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        ku2.s(textView, 1, 14.0f);
        hxb.X(textView, jwb.f7, ewbVar);
        if (jh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        addView(textView, b1f.d(-1, -1.0f, (jh6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(32.0f), 1073741824));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        hxb.X(this.b, i, this.a);
    }
}
