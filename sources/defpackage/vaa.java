package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class vaa extends FrameLayout {
    public final iwb a;
    public final TextView b;

    public vaa(Context context, iwb iwbVar) {
        super(context);
        int i;
        this.a = iwbVar;
        lxb.h(nwb.e7, iwbVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        lu2.s(textView, 1, 14.0f);
        lxb.X(textView, nwb.f7, iwbVar);
        if (kh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        addView(textView, k1f.d(-1, -1.0f, (kh6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), 1073741824));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        lxb.X(this.b, i, this.a);
    }
}
