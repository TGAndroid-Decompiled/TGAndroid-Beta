package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class pw3 extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final LimitPreviewView c;

    public pw3(Context context, krd krdVar) {
        super(context);
        setOrientation(1);
        setPadding(an.M(6.0f), 0, an.M(6.0f), 0);
        TextView textView = new TextView(context);
        this.a = textView;
        sw2.t(textView, 1, 15.0f);
        qsd.X(textView, ord.A6, krdVar);
        addView(textView, tzg.q(-1, -2, 0.0f, 0, 16, 0, 16, 0));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        qsd.X(textView2, ord.s6, krdVar);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, tzg.q(-1, -2, 0.0f, 0, 16, 1, 16, 0));
        LimitPreviewView limitPreviewView = new LimitPreviewView(context, 0, 10, 20, krdVar);
        this.c = limitPreviewView;
        addView(limitPreviewView, tzg.q(-1, -2, 0.0f, 0, 0, 8, 0, 21));
    }

    public final void a(ow3 ow3Var) {
        this.a.setText(ow3Var.a);
        this.b.setText(ow3Var.b);
        LimitPreviewView limitPreviewView = this.c;
        limitPreviewView.w.setText(String.format("%d", Integer.valueOf(ow3Var.d)));
        limitPreviewView.x.setText(String.format("%d", Integer.valueOf(ow3Var.c)));
    }
}
