package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class lm2 extends FrameLayout {
    public final View a;
    public final TextView b;

    public lm2(Activity activity) {
        super(activity);
        View view = new View(activity);
        this.a = view;
        int M = cm.M(4.0f);
        int i = j6c.xi;
        int v0 = j6c.v0(null, i, false);
        int i2 = j6c.zi;
        int v02 = j6c.v0(null, i2, false);
        Drawable g0 = j6c.g0(M, M, M, M, v0, v02, v02);
        i7c M2 = m7c.M(i);
        i7c M3 = m7c.M(i2);
        view.setBackground(g0);
        m7c.j(view, g0, M2, M3, null);
        addView(view, zdf.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(17);
        nk4.w(textView, j6c.Bi, null, 1, 14.0f);
        addView(textView, zdf.e(-2, -2, 17));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(80.0f), 1073741824));
    }

    public void setText(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
