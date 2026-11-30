package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class naa extends LinearLayout {
    public final ioa a;
    public final TextView b;
    public final TextView c;

    public naa(Context context, kqb kqbVar) {
        super(context);
        setLayoutParams(new z99(-1, -2));
        setOrientation(0);
        setGravity(16);
        int M = gl.M(14.0f);
        int i = M / 2;
        setPadding(M, i, M, i);
        ioa ioaVar = new ioa(context);
        this.a = ioaVar;
        addView(ioaVar, que.c(40.0f, 40));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, que.m(1.0f, 0, -1, 12, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        int i2 = pqb.E8;
        nrb.X(textView, i2, kqbVar);
        textView.setTextSize(1, 16.0f);
        textView.setTag(textView);
        textView.setMaxLines(1);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(context);
        this.c = textView2;
        nrb.Y(textView2, nrb.g(i2, 102), kqbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTag(textView2);
        textView2.setMaxLines(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(textView2);
    }
}
