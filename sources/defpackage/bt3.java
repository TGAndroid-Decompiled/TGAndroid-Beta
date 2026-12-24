package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class bt3 extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final LimitPreviewView c;

    public bt3(Context context, k0c k0cVar) {
        super(context);
        setOrientation(1);
        setPadding(bm.M(6.0f), 0, bm.M(6.0f), 0);
        TextView textView = new TextView(context);
        this.a = textView;
        xu2.r(textView, 1, 15.0f);
        r1c.X(textView, p0c.A6, k0cVar);
        addView(textView, n6f.q(-1, -2, 0.0f, 0, 16, 0, 16, 0));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        r1c.X(textView2, p0c.s6, k0cVar);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, n6f.q(-1, -2, 0.0f, 0, 16, 1, 16, 0));
        LimitPreviewView limitPreviewView = new LimitPreviewView(context, 0, 10, 20, k0cVar);
        this.c = limitPreviewView;
        addView(limitPreviewView, n6f.q(-1, -2, 0.0f, 0, 0, 8, 0, 21));
    }

    public final void a(at3 at3Var) {
        this.a.setText(at3Var.a);
        this.b.setText(at3Var.b);
        LimitPreviewView limitPreviewView = this.c;
        limitPreviewView.w.setText(String.format("%d", Integer.valueOf(at3Var.d)));
        limitPreviewView.x.setText(String.format("%d", Integer.valueOf(at3Var.c)));
    }
}
