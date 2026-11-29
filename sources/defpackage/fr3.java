package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class fr3 extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final LimitPreviewView c;

    public fr3(Context context, wqb wqbVar) {
        super(context);
        setOrientation(1);
        setPadding(hm.L(6.0f), 0, hm.L(6.0f), 0);
        TextView textView = new TextView(context);
        this.a = textView;
        ht2.t(textView, 1, 15.0f);
        asb.X(textView, brb.G6, wqbVar);
        addView(textView, dve.q(-1, -2, 0.0f, 0, 16, 0, 16, 0));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        asb.X(textView2, brb.y6, wqbVar);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, dve.q(-1, -2, 0.0f, 0, 16, 1, 16, 0));
        LimitPreviewView limitPreviewView = new LimitPreviewView(context, 0, 10, 20, wqbVar);
        this.c = limitPreviewView;
        addView(limitPreviewView, dve.q(-1, -2, 0.0f, 0, 0, 8, 0, 21));
    }

    public final void a(er3 er3Var) {
        this.a.setText(er3Var.a);
        this.b.setText(er3Var.b);
        LimitPreviewView limitPreviewView = this.c;
        limitPreviewView.w.setText(String.format("%d", Integer.valueOf(er3Var.d)));
        limitPreviewView.x.setText(String.format("%d", Integer.valueOf(er3Var.c)));
    }
}
