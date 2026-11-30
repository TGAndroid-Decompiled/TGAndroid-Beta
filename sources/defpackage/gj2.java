package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class gj2 extends FrameLayout {
    public final View a;
    public final TextView b;

    public gj2(Activity activity) {
        super(activity);
        View view = new View(activity);
        this.a = view;
        int M = gl.M(4.0f);
        int i = pqb.Fi;
        int w0 = pqb.w0(null, i, false);
        int i2 = pqb.Hi;
        int w02 = pqb.w0(null, i2, false);
        Drawable i0 = pqb.i0(M, M, M, M, w0, w02, w02);
        jrb M2 = nrb.M(i);
        jrb M3 = nrb.M(i2);
        view.setBackground(i0);
        nrb.j(view, i0, M2, M3, null);
        addView(view, que.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(17);
        me4.w(textView, pqb.Ji, null, 1, 14.0f);
        addView(textView, que.e(-2, -2, 17));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(80.0f), 1073741824));
    }

    public void setText(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
