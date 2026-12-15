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
        int i = eyb.xi;
        int v0 = eyb.v0(null, i, false);
        int i2 = eyb.zi;
        int v02 = eyb.v0(null, i2, false);
        Drawable g0 = eyb.g0(M, M, M, M, v0, v02, v02);
        czb M2 = gzb.M(i);
        czb M3 = gzb.M(i2);
        view.setBackground(g0);
        gzb.j(view, g0, M2, M3, null);
        addView(view, j3f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(17);
        zu2.s(textView, eyb.Bi, null, 1, 14.0f);
        addView(textView, j3f.e(-2, -2, 17));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(80.0f), 1073741824));
    }

    public void setText(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
