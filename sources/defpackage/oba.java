package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class oba extends LinearLayout {
    public final apa a;
    public final TextView b;
    public final TextView c;

    public oba(Context context, wue wueVar) {
        super(context);
        setLayoutParams(new dc9(-1, -2));
        setOrientation(0);
        setGravity(16);
        int M = pm.M(14.0f);
        int i = M / 2;
        setPadding(M, i, M, i);
        apa apaVar = new apa(context);
        this.a = apaVar;
        addView(apaVar, g2i.c(40.0f, 40));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, g2i.m(1.0f, 0, -1, 12, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        int i2 = ave.y8;
        bwe.X(textView, i2, wueVar);
        textView.setTextSize(1, 16.0f);
        textView.setTag(textView);
        textView.setMaxLines(1);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(context);
        this.c = textView2;
        bwe.Y(textView2, bwe.g(i2, 102), wueVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTag(textView2);
        textView2.setMaxLines(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(textView2);
    }
}
