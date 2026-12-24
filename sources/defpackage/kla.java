package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class kla extends FrameLayout {
    public final h8c a;
    public final TextView b;

    public kla(Context context, h8c h8cVar) {
        super(context);
        int i;
        this.a = h8cVar;
        n9c.h(l8c.Y6, h8cVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        ax2.t(textView, 1, 14.0f);
        n9c.X(textView, l8c.Z6, h8cVar);
        if (xo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        addView(textView, mgf.d(-1, -1.0f, (xo6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(32.0f), 1073741824));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        n9c.X(this.b, i, this.a);
    }
}
