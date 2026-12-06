package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class efa extends LinearLayout {
    public final lta a;
    public final TextView b;
    public final TextView c;

    public efa(Context context, nvb nvbVar) {
        super(context);
        setLayoutParams(new qe9(-1, -2));
        setOrientation(0);
        setGravity(16);
        int M = ul.M(14.0f);
        int i = M / 2;
        setPadding(M, i, M, i);
        lta ltaVar = new lta(context);
        this.a = ltaVar;
        addView(ltaVar, n0f.c(40.0f, 40));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, n0f.m(1.0f, 0, -1, 12, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        int i2 = svb.E8;
        qwb.X(textView, i2, nvbVar);
        textView.setTextSize(1, 16.0f);
        textView.setTag(textView);
        textView.setMaxLines(1);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(context);
        this.c = textView2;
        qwb.Y(textView2, qwb.g(i2, 102), nvbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTag(textView2);
        textView2.setMaxLines(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(textView2);
    }
}
