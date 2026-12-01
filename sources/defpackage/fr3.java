package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class fr3 extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final LimitPreviewView c;

    public fr3(Context context, atb atbVar) {
        super(context);
        setOrientation(1);
        setPadding(gl.M(6.0f), 0, gl.M(6.0f), 0);
        TextView textView = new TextView(context);
        this.a = textView;
        et2.s(textView, 1, 15.0f);
        cub.X(textView, etb.G6, atbVar);
        addView(textView, vxe.q(-1, -2, 0.0f, 0, 16, 0, 16, 0));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        cub.X(textView2, etb.y6, atbVar);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, vxe.q(-1, -2, 0.0f, 0, 16, 1, 16, 0));
        LimitPreviewView limitPreviewView = new LimitPreviewView(context, 0, 10, 20, atbVar);
        this.c = limitPreviewView;
        addView(limitPreviewView, vxe.q(-1, -2, 0.0f, 0, 0, 8, 0, 21));
    }

    public final void a(er3 er3Var) {
        this.a.setText(er3Var.a);
        this.b.setText(er3Var.b);
        LimitPreviewView limitPreviewView = this.c;
        limitPreviewView.w.setText(String.format("%d", Integer.valueOf(er3Var.d)));
        limitPreviewView.x.setText(String.format("%d", Integer.valueOf(er3Var.c)));
    }
}
