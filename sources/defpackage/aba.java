package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class aba extends FrameLayout {
    public final wie a;
    public final TextView b;

    public aba(Context context, wie wieVar) {
        super(context);
        int i;
        this.a = wieVar;
        cke.h(aje.Y6, wieVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        du2.t(textView, 1, 14.0f);
        cke.X(textView, aje.Z6, wieVar);
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        addView(textView, nqh.d(-1, -1.0f, (ki6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(32.0f), 1073741824));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        cke.X(this.b, i, this.a);
    }
}
