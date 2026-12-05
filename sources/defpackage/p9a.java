package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class p9a extends FrameLayout {
    public final hvb a;
    public final TextView b;

    public p9a(Context context, hvb hvbVar) {
        super(context);
        int i;
        this.a = hvbVar;
        jwb.h(lvb.e7, hvbVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        zt2.s(textView, 1, 14.0f);
        jwb.X(textView, lvb.f7, hvbVar);
        if (ag6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        addView(textView, j0f.d(-1, -1.0f, (ag6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(32.0f), 1073741824));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        jwb.X(this.b, i, this.a);
    }
}
