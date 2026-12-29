package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class uca extends FrameLayout {
    public final ule a;
    public final TextView b;

    public uca(Context context, ule uleVar) {
        super(context);
        int i;
        this.a = uleVar;
        ane.h(yle.Y6, uleVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        eu2.t(textView, 1, 14.0f);
        ane.X(textView, yle.Z6, uleVar);
        if (fj6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        addView(textView, euh.d(-1, -1.0f, (fj6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(32.0f), 1073741824));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        ane.X(this.b, i, this.a);
    }
}
