package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class p5a extends FrameLayout {
    public final wqb a;
    public final TextView b;

    public p5a(Context context, wqb wqbVar) {
        super(context);
        int i;
        this.a = wqbVar;
        asb.h(brb.e7, wqbVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        ht2.t(textView, 1, 14.0f);
        asb.X(textView, brb.f7, wqbVar);
        if (nd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        addView(textView, dve.d(-1, -1.0f, (nd6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(32.0f), 1073741824));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        asb.X(this.b, i, this.a);
    }
}
