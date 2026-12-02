package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class nk2 extends FrameLayout {
    public final View a;
    public final TextView b;

    public nk2(Activity activity) {
        super(activity);
        View view = new View(activity);
        this.a = view;
        int M = ol.M(4.0f);
        int i = xtb.Fi;
        int w0 = xtb.w0(null, i, false);
        int i2 = xtb.Hi;
        int w02 = xtb.w0(null, i2, false);
        Drawable i0 = xtb.i0(M, M, M, M, w0, w02, w02);
        rub M2 = vub.M(i);
        rub M3 = vub.M(i2);
        view.setBackground(i0);
        vub.j(view, i0, M2, M3, null);
        addView(view, tye.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(17);
        jg4.w(textView, xtb.Ji, null, 1, 14.0f);
        addView(textView, tye.e(-2, -2, 17));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(80.0f), 1073741824));
    }

    public void setText(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
