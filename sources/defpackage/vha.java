package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class vha extends LinearLayout {
    public final rva a;
    public final TextView b;
    public final TextView c;

    public vha(Context context, ule uleVar) {
        super(context);
        setLayoutParams(new oh9(-1, -2));
        setOrientation(0);
        setGravity(16);
        int M = nm.M(14.0f);
        int i = M / 2;
        setPadding(M, i, M, i);
        rva rvaVar = new rva(context);
        this.a = rvaVar;
        addView(rvaVar, euh.c(40.0f, 40));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, euh.m(1.0f, 0, -1, 12, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        int i2 = yle.y8;
        ane.X(textView, i2, uleVar);
        textView.setTextSize(1, 16.0f);
        textView.setTag(textView);
        textView.setMaxLines(1);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(context);
        this.c = textView2;
        ane.Y(textView2, ane.g(i2, 102), uleVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTag(textView2);
        textView2.setMaxLines(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(textView2);
    }
}
