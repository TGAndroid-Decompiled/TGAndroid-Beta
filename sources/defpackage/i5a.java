package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class i5a extends FrameLayout {
    public final kqb a;
    public final TextView b;

    public i5a(Context context, kqb kqbVar) {
        super(context);
        int i;
        this.a = kqbVar;
        nrb.h(pqb.e7, kqbVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        ks2.t(textView, 1, 14.0f);
        nrb.X(textView, pqb.f7, kqbVar);
        if (sc6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        addView(textView, que.d(-1, -1.0f, (sc6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(32.0f), 1073741824));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        nrb.X(this.b, i, this.a);
    }
}
