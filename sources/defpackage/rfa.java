package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class rfa extends LinearLayout {
    public final bua a;
    public final TextView b;
    public final TextView c;

    public rfa(Context context, ewb ewbVar) {
        super(context);
        setLayoutParams(new lf9(-1, -2));
        setOrientation(0);
        setGravity(16);
        int M = am.M(14.0f);
        int i = M / 2;
        setPadding(M, i, M, i);
        bua buaVar = new bua(context);
        this.a = buaVar;
        addView(buaVar, b1f.c(40.0f, 40));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, b1f.m(1.0f, 0, -1, 12, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        int i2 = jwb.E8;
        hxb.X(textView, i2, ewbVar);
        textView.setTextSize(1, 16.0f);
        textView.setTag(textView);
        textView.setMaxLines(1);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(context);
        this.c = textView2;
        hxb.Y(textView2, hxb.g(i2, 102), ewbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTag(textView2);
        textView2.setMaxLines(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(textView2);
    }
}
