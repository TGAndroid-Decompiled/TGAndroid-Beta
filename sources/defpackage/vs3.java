package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class vs3 extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final LimitPreviewView c;

    public vs3(Context context, rxb rxbVar) {
        super(context);
        setOrientation(1);
        setPadding(bm.M(6.0f), 0, bm.M(6.0f), 0);
        TextView textView = new TextView(context);
        this.a = textView;
        zu2.r(textView, 1, 15.0f);
        xyb.X(textView, vxb.A6, rxbVar);
        addView(textView, x2f.q(-1, -2, 0.0f, 0, 16, 0, 16, 0));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        xyb.X(textView2, vxb.s6, rxbVar);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, x2f.q(-1, -2, 0.0f, 0, 16, 1, 16, 0));
        LimitPreviewView limitPreviewView = new LimitPreviewView(context, 0, 10, 20, rxbVar);
        this.c = limitPreviewView;
        addView(limitPreviewView, x2f.q(-1, -2, 0.0f, 0, 0, 8, 0, 21));
    }

    public final void a(us3 us3Var) {
        this.a.setText(us3Var.a);
        this.b.setText(us3Var.b);
        LimitPreviewView limitPreviewView = this.c;
        limitPreviewView.w.setText(String.format("%d", Integer.valueOf(us3Var.d)));
        limitPreviewView.x.setText(String.format("%d", Integer.valueOf(us3Var.c)));
    }
}
