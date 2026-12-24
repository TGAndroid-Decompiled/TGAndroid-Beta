package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class nqa extends LinearLayout {
    public final g5b a;
    public final TextView b;
    public final TextView c;

    public nqa(Context context, h8c h8cVar) {
        super(context);
        setLayoutParams(new hp9(-1, -2));
        setOrientation(0);
        setGravity(16);
        int M = cn.M(14.0f);
        int i = M / 2;
        setPadding(M, i, M, i);
        g5b g5bVar = new g5b(context);
        this.a = g5bVar;
        addView(g5bVar, mgf.c(40.0f, 40));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, mgf.m(1.0f, 0, -1, 12, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        int i2 = l8c.y8;
        n9c.X(textView, i2, h8cVar);
        textView.setTextSize(1, 16.0f);
        textView.setTag(textView);
        textView.setMaxLines(1);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(context);
        this.c = textView2;
        n9c.Y(textView2, n9c.g(i2, 102), h8cVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTag(textView2);
        textView2.setMaxLines(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(textView2);
    }
}
