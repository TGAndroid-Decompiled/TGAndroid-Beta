package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class fj2 extends FrameLayout {
    public final View a;
    public final TextView b;

    public fj2(Activity activity) {
        super(activity);
        View view = new View(activity);
        this.a = view;
        int M = pm.M(4.0f);
        int i = ave.xi;
        int v0 = ave.v0(null, i, false);
        int i2 = ave.zi;
        int v02 = ave.v0(null, i2, false);
        Drawable h0 = ave.h0(M, M, M, M, v0, v02, v02);
        xve M2 = bwe.M(i);
        xve M3 = bwe.M(i2);
        view.setBackground(h0);
        bwe.j(view, h0, M2, M3, null);
        addView(view, g2i.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(17);
        of4.x(textView, ave.Bi, null, 1, 14.0f);
        addView(textView, g2i.e(-2, -2, 17));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(80.0f), 1073741824));
    }

    public void setText(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
