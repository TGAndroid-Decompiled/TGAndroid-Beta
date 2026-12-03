package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class ok2 extends FrameLayout {
    public final View a;
    public final TextView b;

    public ok2(Activity activity) {
        super(activity);
        View view = new View(activity);
        this.a = view;
        int M = pl.M(4.0f);
        int i = wtb.Fi;
        int w0 = wtb.w0(null, i, false);
        int i2 = wtb.Hi;
        int w02 = wtb.w0(null, i2, false);
        Drawable i0 = wtb.i0(M, M, M, M, w0, w02, w02);
        qub M2 = uub.M(i);
        qub M3 = uub.M(i2);
        view.setBackground(i0);
        uub.j(view, i0, M2, M3, null);
        addView(view, sye.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(17);
        zt2.t(textView, wtb.Ji, null, 1, 14.0f);
        addView(textView, sye.e(-2, -2, 17));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(80.0f), 1073741824));
    }

    public void setText(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
