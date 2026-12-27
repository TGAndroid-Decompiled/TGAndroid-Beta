package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class fqa extends LinearLayout {
    public final y4b a;
    public final TextView b;
    public final TextView c;

    public fqa(Context context, krd krdVar) {
        super(context);
        setLayoutParams(new bp9(-1, -2));
        setOrientation(0);
        setGravity(16);
        int M = an.M(14.0f);
        int i = M / 2;
        setPadding(M, i, M, i);
        y4b y4bVar = new y4b(context);
        this.a = y4bVar;
        addView(y4bVar, tzg.c(40.0f, 40));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, tzg.m(1.0f, 0, -1, 12, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        int i2 = ord.y8;
        qsd.X(textView, i2, krdVar);
        textView.setTextSize(1, 16.0f);
        textView.setTag(textView);
        textView.setMaxLines(1);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(context);
        this.c = textView2;
        qsd.Y(textView2, qsd.g(i2, 102), krdVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTag(textView2);
        textView2.setMaxLines(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(textView2);
    }
}
