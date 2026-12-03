package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class v3d {
    public ii2 a;
    public pd b;
    public TextView c;

    public static void a(Context context, pic picVar, Runnable runnable) {
        ?? obj = new Object();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = of6.M0(2131743834, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        LinearLayout j = cn9.j(context, 1);
        TextView textView = new TextView(context);
        textView.setLetterSpacing(0.025f);
        uub.X(textView, wtb.j5, null);
        textView.setTextSize(1, 14.0f);
        j.addView(textView, sye.t(-1, -2, 0, 24, 0, 24, 0));
        ii2 ii2Var = new ii2(1, null, context);
        obj.a = ii2Var;
        ii2Var.getTextView().getLayoutParams().width = -1;
        obj.a.getTextView().setTextSize(1, 14.0f);
        j.addView(obj.a, sye.t(-1, 48, 3, 8, 0, 8, 0));
        boolean[] zArr = new boolean[1];
        textView.setText(ol.T2(of6.M0(2131752892, null)));
        obj.a.e(ol.O2(of6.M0(2131752893, null), -1, 0, new yg1(context, (byte) 28), null), "", false, false, false);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(of6.M0(2131751728, null), new le((byte) 1, picVar, zArr));
        alertDialog$Builder.g(of6.M0(2131752562, null), new qkc((byte) 9));
        obj.b = pdVar;
        pdVar.show();
        TextView textView2 = (TextView) obj.b.c(-1);
        obj.c = textView2;
        textView2.setEnabled(false);
        obj.c.setAlpha(0.5f);
        obj.a.setOnClickListener(new u3d(obj, (byte) 0));
        obj.a.setBackground(wtb.f0(wtb.w0(null, wtb.i6, false), 7, -1));
        obj.b.setOnDismissListener(new dg(zArr, runnable));
    }
}
