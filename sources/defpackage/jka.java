package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class jka extends FrameLayout {
    public final z6c a;
    public final TextView b;

    public jka(Context context, z6c z6cVar) {
        super(context);
        int i;
        this.a = z6cVar;
        f8c.h(d7c.Y6, z6cVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        yw2.t(textView, 1, 14.0f);
        f8c.X(textView, d7c.Z6, z6cVar);
        if (uo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        addView(textView, eff.d(-1, -1.0f, (uo6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(32.0f), 1073741824));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        f8c.X(this.b, i, this.a);
    }
}
