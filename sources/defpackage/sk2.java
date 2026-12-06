package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class sk2 extends FrameLayout {
    public final View a;
    public final TextView b;

    public sk2(Activity activity) {
        super(activity);
        View view = new View(activity);
        this.a = view;
        int M = ul.M(4.0f);
        int i = svb.Di;
        int x0 = svb.x0(null, i, false);
        int i2 = svb.Fi;
        int x02 = svb.x0(null, i2, false);
        Drawable i0 = svb.i0(M, M, M, M, x0, x02, x02);
        mwb M2 = qwb.M(i);
        mwb M3 = qwb.M(i2);
        view.setBackground(i0);
        qwb.j(view, i0, M2, M3, null);
        addView(view, n0f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(17);
        xg4.w(textView, svb.Hi, null, 1, 14.0f);
        addView(textView, n0f.e(-2, -2, 17));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(80.0f), 1073741824));
    }

    public void setText(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
