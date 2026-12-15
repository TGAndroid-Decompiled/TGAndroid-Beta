package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class il2 extends FrameLayout {
    public final View a;
    public final TextView b;

    public il2(Activity activity) {
        super(activity);
        View view = new View(activity);
        this.a = view;
        int M = bm.M(4.0f);
        int i = cyb.xi;
        int v0 = cyb.v0(null, i, false);
        int i2 = cyb.zi;
        int v02 = cyb.v0(null, i2, false);
        Drawable g0 = cyb.g0(M, M, M, M, v0, v02, v02);
        azb M2 = ezb.M(i);
        azb M3 = ezb.M(i2);
        view.setBackground(g0);
        ezb.j(view, g0, M2, M3, null);
        addView(view, h3f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(17);
        zu2.s(textView, cyb.Bi, null, 1, 14.0f);
        addView(textView, h3f.e(-2, -2, 17));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(80.0f), 1073741824));
    }

    public void setText(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
