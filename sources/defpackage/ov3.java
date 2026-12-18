package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class ov3 extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final LimitPreviewView c;

    public ov3(Context context, f6c f6cVar) {
        super(context);
        setOrientation(1);
        setPadding(cm.M(6.0f), 0, cm.M(6.0f), 0);
        TextView textView = new TextView(context);
        this.a = textView;
        xv2.t(textView, 1, 15.0f);
        m7c.X(textView, j6c.A6, f6cVar);
        addView(textView, zdf.q(-1, -2, 0.0f, 0, 16, 0, 16, 0));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        m7c.X(textView2, j6c.s6, f6cVar);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, zdf.q(-1, -2, 0.0f, 0, 16, 1, 16, 0));
        LimitPreviewView limitPreviewView = new LimitPreviewView(context, 0, 10, 20, f6cVar);
        this.c = limitPreviewView;
        addView(limitPreviewView, zdf.q(-1, -2, 0.0f, 0, 0, 8, 0, 21));
    }

    public final void a(nv3 nv3Var) {
        this.a.setText(nv3Var.a);
        this.b.setText(nv3Var.b);
        LimitPreviewView limitPreviewView = this.c;
        limitPreviewView.w.setText(String.format("%d", Integer.valueOf(nv3Var.d)));
        limitPreviewView.x.setText(String.format("%d", Integer.valueOf(nv3Var.c)));
    }
}
