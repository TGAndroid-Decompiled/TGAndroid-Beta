package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class fs3 extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final LimitPreviewView c;

    public fs3(Context context, nvb nvbVar) {
        super(context);
        setOrientation(1);
        setPadding(ul.M(6.0f), 0, ul.M(6.0f), 0);
        TextView textView = new TextView(context);
        this.a = textView;
        gu2.s(textView, 1, 15.0f);
        qwb.X(textView, svb.G6, nvbVar);
        addView(textView, n0f.q(-1, -2, 0.0f, 0, 16, 0, 16, 0));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        qwb.X(textView2, svb.y6, nvbVar);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, n0f.q(-1, -2, 0.0f, 0, 16, 1, 16, 0));
        LimitPreviewView limitPreviewView = new LimitPreviewView(context, 0, 10, 20, nvbVar);
        this.c = limitPreviewView;
        addView(limitPreviewView, n0f.q(-1, -2, 0.0f, 0, 0, 8, 0, 21));
    }

    public final void a(es3 es3Var) {
        this.a.setText(es3Var.a);
        this.b.setText(es3Var.b);
        LimitPreviewView limitPreviewView = this.c;
        limitPreviewView.w.setText(String.format("%d", Integer.valueOf(es3Var.d)));
        limitPreviewView.x.setText(String.format("%d", Integer.valueOf(es3Var.c)));
    }
}
