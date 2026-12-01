package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class p7a extends FrameLayout {
    public final vsb a;
    public final TextView b;

    public p7a(Context context, vsb vsbVar) {
        super(context);
        int i;
        this.a = vsbVar;
        xtb.h(zsb.e7, vsbVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        et2.s(textView, 1, 14.0f);
        xtb.X(textView, zsb.f7, vsbVar);
        if (ue6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        addView(textView, rxe.d(-1, -1.0f, (ue6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(32.0f), 1073741824));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        xtb.X(this.b, i, this.a);
    }
}
