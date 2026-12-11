package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class hs3 extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final LimitPreviewView c;

    public hs3(Context context, ewb ewbVar) {
        super(context);
        setOrientation(1);
        setPadding(am.M(6.0f), 0, am.M(6.0f), 0);
        TextView textView = new TextView(context);
        this.a = textView;
        ku2.s(textView, 1, 15.0f);
        hxb.X(textView, jwb.G6, ewbVar);
        addView(textView, b1f.q(-1, -2, 0.0f, 0, 16, 0, 16, 0));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        hxb.X(textView2, jwb.y6, ewbVar);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, b1f.q(-1, -2, 0.0f, 0, 16, 1, 16, 0));
        LimitPreviewView limitPreviewView = new LimitPreviewView(context, 0, 10, 20, ewbVar);
        this.c = limitPreviewView;
        addView(limitPreviewView, b1f.q(-1, -2, 0.0f, 0, 0, 8, 0, 21));
    }

    public final void a(gs3 gs3Var) {
        this.a.setText(gs3Var.a);
        this.b.setText(gs3Var.b);
        LimitPreviewView limitPreviewView = this.c;
        limitPreviewView.w.setText(String.format("%d", Integer.valueOf(gs3Var.d)));
        limitPreviewView.x.setText(String.format("%d", Integer.valueOf(gs3Var.c)));
    }
}
