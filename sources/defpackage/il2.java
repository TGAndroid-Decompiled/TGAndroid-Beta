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
        int i = p0c.xi;
        int v0 = p0c.v0(null, i, false);
        int i2 = p0c.zi;
        int v02 = p0c.v0(null, i2, false);
        Drawable h0 = p0c.h0(M, M, M, M, v0, v02, v02);
        n1c M2 = r1c.M(i);
        n1c M3 = r1c.M(i2);
        view.setBackground(h0);
        r1c.j(view, h0, M2, M3, null);
        addView(view, n6f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(17);
        xu2.s(textView, p0c.Bi, null, 1, 14.0f);
        addView(textView, n6f.e(-2, -2, 17));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(80.0f), 1073741824));
    }

    public void setText(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
