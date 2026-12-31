package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class u6a extends FrameLayout {
    public final wue a;
    public final TextView b;

    public u6a(Context context, wue wueVar) {
        super(context);
        int i;
        this.a = wueVar;
        bwe.h(ave.Y6, wueVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        os2.t(textView, 1, 14.0f);
        bwe.X(textView, ave.Z6, wueVar);
        if (rf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        addView(textView, g2i.d(-1, -1.0f, (rf6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(32.0f), 1073741824));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        bwe.X(this.b, i, this.a);
    }
}
