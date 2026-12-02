package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class i8a extends FrameLayout {
    public final stb a;
    public final TextView b;

    public i8a(Context context, stb stbVar) {
        super(context);
        int i;
        this.a = stbVar;
        vub.h(xtb.e7, stbVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        wt2.t(textView, 1, 14.0f);
        vub.X(textView, xtb.f7, stbVar);
        if (pf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        addView(textView, tye.d(-1, -1.0f, (pf6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(32.0f), 1073741824));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        vub.X(this.b, i, this.a);
    }
}
