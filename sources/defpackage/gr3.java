package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class gr3 extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final LimitPreviewView c;

    public gr3(Context context, ysb ysbVar) {
        super(context);
        setOrientation(1);
        setPadding(gl.M(6.0f), 0, gl.M(6.0f), 0);
        TextView textView = new TextView(context);
        this.a = textView;
        et2.s(textView, 1, 15.0f);
        aub.X(textView, ctb.G6, ysbVar);
        addView(textView, uxe.q(-1, -2, 0.0f, 0, 16, 0, 16, 0));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        aub.X(textView2, ctb.y6, ysbVar);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, uxe.q(-1, -2, 0.0f, 0, 16, 1, 16, 0));
        LimitPreviewView limitPreviewView = new LimitPreviewView(context, 0, 10, 20, ysbVar);
        this.c = limitPreviewView;
        addView(limitPreviewView, uxe.q(-1, -2, 0.0f, 0, 0, 8, 0, 21));
    }

    public final void a(fr3 fr3Var) {
        this.a.setText(fr3Var.a);
        this.b.setText(fr3Var.b);
        LimitPreviewView limitPreviewView = this.c;
        limitPreviewView.w.setText(String.format("%d", Integer.valueOf(fr3Var.d)));
        limitPreviewView.x.setText(String.format("%d", Integer.valueOf(fr3Var.c)));
    }
}
