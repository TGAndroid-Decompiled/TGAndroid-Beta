package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class cga extends LinearLayout {
    public final xta a;
    public final TextView b;
    public final TextView c;

    public cga(Context context, wie wieVar) {
        super(context);
        setLayoutParams(new wf9(-1, -2));
        setOrientation(0);
        setGravity(16);
        int M = nm.M(14.0f);
        int i = M / 2;
        setPadding(M, i, M, i);
        xta xtaVar = new xta(context);
        this.a = xtaVar;
        addView(xtaVar, nqh.c(40.0f, 40));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, nqh.m(1.0f, 0, -1, 12, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        int i2 = aje.y8;
        cke.X(textView, i2, wieVar);
        textView.setTextSize(1, 16.0f);
        textView.setTag(textView);
        textView.setMaxLines(1);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(context);
        this.c = textView2;
        cke.Y(textView2, cke.g(i2, 102), wieVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTag(textView2);
        textView2.setMaxLines(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(textView2);
    }
}
