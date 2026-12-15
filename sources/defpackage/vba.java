package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class vba extends FrameLayout {
    public final yxb a;
    public final TextView b;

    public vba(Context context, yxb yxbVar) {
        super(context);
        int i;
        this.a = yxbVar;
        ezb.h(cyb.Y6, yxbVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        zu2.r(textView, 1, 14.0f);
        ezb.X(textView, cyb.Z6, yxbVar);
        if (hi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        addView(textView, h3f.d(-1, -1.0f, (hi6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), 1073741824));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        ezb.X(this.b, i, this.a);
    }
}
