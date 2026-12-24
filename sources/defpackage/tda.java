package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class tda extends FrameLayout {
    public final k0c a;
    public final TextView b;

    public tda(Context context, k0c k0cVar) {
        super(context);
        int i;
        this.a = k0cVar;
        r1c.h(p0c.Y6, k0cVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        xu2.r(textView, 1, 14.0f);
        r1c.X(textView, p0c.Z6, k0cVar);
        if (wi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        addView(textView, n6f.d(-1, -1.0f, (wi6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), 1073741824));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        r1c.X(this.b, i, this.a);
    }
}
