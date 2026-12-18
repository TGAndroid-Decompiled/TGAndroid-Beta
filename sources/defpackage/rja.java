package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class rja extends FrameLayout {
    public final f6c a;
    public final TextView b;

    public rja(Context context, f6c f6cVar) {
        super(context);
        int i;
        this.a = f6cVar;
        m7c.h(j6c.Y6, f6cVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        xv2.t(textView, 1, 14.0f);
        m7c.X(textView, j6c.Z6, f6cVar);
        if (on6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        addView(textView, zdf.d(-1, -1.0f, (on6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(32.0f), 1073741824));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        m7c.X(this.b, i, this.a);
    }
}
