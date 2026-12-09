package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class js3 extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final LimitPreviewView c;

    public js3(Context context, iwb iwbVar) {
        super(context);
        setOrientation(1);
        setPadding(bm.M(6.0f), 0, bm.M(6.0f), 0);
        TextView textView = new TextView(context);
        this.a = textView;
        lu2.s(textView, 1, 15.0f);
        lxb.X(textView, nwb.G6, iwbVar);
        addView(textView, k1f.q(-1, -2, 0.0f, 0, 16, 0, 16, 0));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        lxb.X(textView2, nwb.y6, iwbVar);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, k1f.q(-1, -2, 0.0f, 0, 16, 1, 16, 0));
        LimitPreviewView limitPreviewView = new LimitPreviewView(context, 0, 10, 20, iwbVar);
        this.c = limitPreviewView;
        addView(limitPreviewView, k1f.q(-1, -2, 0.0f, 0, 0, 8, 0, 21));
    }

    public final void a(is3 is3Var) {
        this.a.setText(is3Var.a);
        this.b.setText(is3Var.b);
        LimitPreviewView limitPreviewView = this.c;
        limitPreviewView.w.setText(String.format("%d", Integer.valueOf(is3Var.d)));
        limitPreviewView.x.setText(String.format("%d", Integer.valueOf(is3Var.c)));
    }
}
