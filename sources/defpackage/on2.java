package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class on2 extends FrameLayout {
    public final View a;
    public final TextView b;

    public on2(Activity activity) {
        super(activity);
        View view = new View(activity);
        this.a = view;
        int M = cn.M(4.0f);
        int i = l8c.xi;
        int v0 = l8c.v0(null, i, false);
        int i2 = l8c.zi;
        int v02 = l8c.v0(null, i2, false);
        Drawable h0 = l8c.h0(M, M, M, M, v0, v02, v02);
        j9c M2 = n9c.M(i);
        j9c M3 = n9c.M(i2);
        view.setBackground(h0);
        n9c.j(view, h0, M2, M3, null);
        addView(view, mgf.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(17);
        rl4.w(textView, l8c.Bi, null, 1, 14.0f);
        addView(textView, mgf.e(-2, -2, 17));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(80.0f), 1073741824));
    }

    public void setText(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
