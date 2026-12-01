package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class t7a extends FrameLayout {
    public final atb a;
    public final TextView b;

    public t7a(Context context, atb atbVar) {
        super(context);
        int i;
        this.a = atbVar;
        cub.h(etb.e7, atbVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        et2.s(textView, 1, 14.0f);
        cub.X(textView, etb.f7, atbVar);
        if (ue6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        addView(textView, vxe.d(-1, -1.0f, (ue6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(32.0f), 1073741824));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        cub.X(this.b, i, this.a);
    }
}
