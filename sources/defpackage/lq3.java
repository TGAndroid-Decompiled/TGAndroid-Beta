package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class lq3 extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final LimitPreviewView c;

    public lq3(Context context, trb trbVar) {
        super(context);
        setOrientation(1);
        setPadding(hl.M(6.0f), 0, hl.M(6.0f), 0);
        TextView textView = new TextView(context);
        this.a = textView;
        ls2.s(textView, 1, 15.0f);
        vsb.X(textView, xrb.G6, trbVar);
        addView(textView, rwe.q(-1, -2, 0.0f, 0, 16, 0, 16, 0));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        vsb.X(textView2, xrb.y6, trbVar);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, rwe.q(-1, -2, 0.0f, 0, 16, 1, 16, 0));
        LimitPreviewView limitPreviewView = new LimitPreviewView(context, 0, 10, 20, trbVar);
        this.c = limitPreviewView;
        addView(limitPreviewView, rwe.q(-1, -2, 0.0f, 0, 0, 8, 0, 21));
    }

    public final void a(kq3 kq3Var) {
        this.a.setText(kq3Var.a);
        this.b.setText(kq3Var.b);
        LimitPreviewView limitPreviewView = this.c;
        limitPreviewView.w.setText(String.format("%d", Integer.valueOf(kq3Var.d)));
        limitPreviewView.x.setText(String.format("%d", Integer.valueOf(kq3Var.c)));
    }
}
