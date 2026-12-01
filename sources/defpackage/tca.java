package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class tca extends LinearLayout {
    public final sqa a;
    public final TextView b;
    public final TextView c;

    public tca(Context context, vsb vsbVar) {
        super(context);
        setLayoutParams(new hc9(-1, -2));
        setOrientation(0);
        setGravity(16);
        int M = gl.M(14.0f);
        int i = M / 2;
        setPadding(M, i, M, i);
        sqa sqaVar = new sqa(context);
        this.a = sqaVar;
        addView(sqaVar, rxe.c(40.0f, 40));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, rxe.m(1.0f, 0, -1, 12, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        int i2 = zsb.E8;
        xtb.X(textView, i2, vsbVar);
        textView.setTextSize(1, 16.0f);
        textView.setTag(textView);
        textView.setMaxLines(1);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(context);
        this.c = textView2;
        xtb.Y(textView2, xtb.g(i2, 102), vsbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTag(textView2);
        textView2.setMaxLines(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(textView2);
    }
}
