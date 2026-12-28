package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class nt3 extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final LimitPreviewView c;

    public nt3(Context context, wie wieVar) {
        super(context);
        setOrientation(1);
        setPadding(nm.M(6.0f), 0, nm.M(6.0f), 0);
        TextView textView = new TextView(context);
        this.a = textView;
        du2.t(textView, 1, 15.0f);
        cke.X(textView, aje.A6, wieVar);
        addView(textView, nqh.q(-1, -2, 0.0f, 0, 16, 0, 16, 0));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        cke.X(textView2, aje.s6, wieVar);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, nqh.q(-1, -2, 0.0f, 0, 16, 1, 16, 0));
        LimitPreviewView limitPreviewView = new LimitPreviewView(context, 0, 10, 20, wieVar);
        this.c = limitPreviewView;
        addView(limitPreviewView, nqh.q(-1, -2, 0.0f, 0, 0, 8, 0, 21));
    }

    public final void a(mt3 mt3Var) {
        this.a.setText(mt3Var.a);
        this.b.setText(mt3Var.b);
        LimitPreviewView limitPreviewView = this.c;
        limitPreviewView.w.setText(String.format("%d", Integer.valueOf(mt3Var.d)));
        limitPreviewView.x.setText(String.format("%d", Integer.valueOf(mt3Var.c)));
    }
}
