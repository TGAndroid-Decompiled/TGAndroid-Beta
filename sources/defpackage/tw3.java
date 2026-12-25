package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class tw3 extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final LimitPreviewView c;

    public tw3(Context context, z6c z6cVar) {
        super(context);
        setOrientation(1);
        setPadding(cn.M(6.0f), 0, cn.M(6.0f), 0);
        TextView textView = new TextView(context);
        this.a = textView;
        yw2.t(textView, 1, 15.0f);
        f8c.X(textView, d7c.A6, z6cVar);
        addView(textView, eff.q(-1, -2, 0.0f, 0, 16, 0, 16, 0));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        f8c.X(textView2, d7c.s6, z6cVar);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, eff.q(-1, -2, 0.0f, 0, 16, 1, 16, 0));
        LimitPreviewView limitPreviewView = new LimitPreviewView(context, 0, 10, 20, z6cVar);
        this.c = limitPreviewView;
        addView(limitPreviewView, eff.q(-1, -2, 0.0f, 0, 0, 8, 0, 21));
    }

    public final void a(sw3 sw3Var) {
        this.a.setText(sw3Var.a);
        this.b.setText(sw3Var.b);
        LimitPreviewView limitPreviewView = this.c;
        limitPreviewView.w.setText(String.format("%d", Integer.valueOf(sw3Var.d)));
        limitPreviewView.x.setText(String.format("%d", Integer.valueOf(sw3Var.c)));
    }
}
