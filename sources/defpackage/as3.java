package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class as3 extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final LimitPreviewView c;

    public as3(Context context, stb stbVar) {
        super(context);
        setOrientation(1);
        setPadding(pl.M(6.0f), 0, pl.M(6.0f), 0);
        TextView textView = new TextView(context);
        this.a = textView;
        zt2.s(textView, 1, 15.0f);
        uub.X(textView, wtb.G6, stbVar);
        addView(textView, sye.q(-1, -2, 0.0f, 0, 16, 0, 16, 0));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        uub.X(textView2, wtb.y6, stbVar);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, sye.q(-1, -2, 0.0f, 0, 16, 1, 16, 0));
        LimitPreviewView limitPreviewView = new LimitPreviewView(context, 0, 10, 20, stbVar);
        this.c = limitPreviewView;
        addView(limitPreviewView, sye.q(-1, -2, 0.0f, 0, 0, 8, 0, 21));
    }

    public final void a(zr3 zr3Var) {
        this.a.setText(zr3Var.a);
        this.b.setText(zr3Var.b);
        LimitPreviewView limitPreviewView = this.c;
        limitPreviewView.w.setText(String.format("%d", Integer.valueOf(zr3Var.d)));
        limitPreviewView.x.setText(String.format("%d", Integer.valueOf(zr3Var.c)));
    }
}
