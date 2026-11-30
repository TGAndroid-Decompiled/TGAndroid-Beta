package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class iq3 extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final LimitPreviewView c;

    public iq3(Context context, kqb kqbVar) {
        super(context);
        setOrientation(1);
        setPadding(gl.M(6.0f), 0, gl.M(6.0f), 0);
        TextView textView = new TextView(context);
        this.a = textView;
        ks2.t(textView, 1, 15.0f);
        nrb.X(textView, pqb.G6, kqbVar);
        addView(textView, que.q(-1, -2, 0.0f, 0, 16, 0, 16, 0));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        nrb.X(textView2, pqb.y6, kqbVar);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, que.q(-1, -2, 0.0f, 0, 16, 1, 16, 0));
        LimitPreviewView limitPreviewView = new LimitPreviewView(context, 0, 10, 20, kqbVar);
        this.c = limitPreviewView;
        addView(limitPreviewView, que.q(-1, -2, 0.0f, 0, 0, 8, 0, 21));
    }

    public final void a(hq3 hq3Var) {
        this.a.setText(hq3Var.a);
        this.b.setText(hq3Var.b);
        LimitPreviewView limitPreviewView = this.c;
        limitPreviewView.w.setText(String.format("%d", Integer.valueOf(hq3Var.d)));
        limitPreviewView.x.setText(String.format("%d", Integer.valueOf(hq3Var.c)));
    }
}
