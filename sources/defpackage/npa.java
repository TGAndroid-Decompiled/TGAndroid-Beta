package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class npa extends LinearLayout {
    public final g4b a;
    public final TextView b;
    public final TextView c;

    public npa(Context context, z6c z6cVar) {
        super(context);
        setLayoutParams(new ho9(-1, -2));
        setOrientation(0);
        setGravity(16);
        int M = cn.M(14.0f);
        int i = M / 2;
        setPadding(M, i, M, i);
        g4b g4bVar = new g4b(context);
        this.a = g4bVar;
        addView(g4bVar, eff.c(40.0f, 40));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, eff.m(1.0f, 0, -1, 12, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        int i2 = d7c.y8;
        f8c.X(textView, i2, z6cVar);
        textView.setTextSize(1, 16.0f);
        textView.setTag(textView);
        textView.setMaxLines(1);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(context);
        this.c = textView2;
        f8c.Y(textView2, f8c.g(i2, 102), z6cVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTag(textView2);
        textView2.setMaxLines(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(textView2);
    }
}
