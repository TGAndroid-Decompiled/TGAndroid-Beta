package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class ot3 extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final LimitPreviewView c;

    public ot3(Context context, ule uleVar) {
        super(context);
        setOrientation(1);
        setPadding(nm.M(6.0f), 0, nm.M(6.0f), 0);
        TextView textView = new TextView(context);
        this.a = textView;
        eu2.t(textView, 1, 15.0f);
        ane.X(textView, yle.A6, uleVar);
        addView(textView, euh.q(-1, -2, 0.0f, 0, 16, 0, 16, 0));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        ane.X(textView2, yle.s6, uleVar);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, euh.q(-1, -2, 0.0f, 0, 16, 1, 16, 0));
        LimitPreviewView limitPreviewView = new LimitPreviewView(context, 0, 10, 20, uleVar);
        this.c = limitPreviewView;
        addView(limitPreviewView, euh.q(-1, -2, 0.0f, 0, 0, 8, 0, 21));
    }

    public final void a(nt3 nt3Var) {
        this.a.setText(nt3Var.a);
        this.b.setText(nt3Var.b);
        LimitPreviewView limitPreviewView = this.c;
        limitPreviewView.w.setText(String.format("%d", Integer.valueOf(nt3Var.d)));
        limitPreviewView.x.setText(String.format("%d", Integer.valueOf(nt3Var.c)));
    }
}
