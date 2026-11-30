package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class t1d {
    public ch2 a;
    public id b;
    public TextView c;

    public static void a(Context context, ngc ngcVar, Runnable runnable) {
        ?? obj = new Object();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = xd6.M0(2131743840, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        LinearLayout i = jl9.i(context, 1);
        TextView textView = new TextView(context);
        textView.setLetterSpacing(0.025f);
        vsb.X(textView, xrb.j5, null);
        textView.setTextSize(1, 14.0f);
        i.addView(textView, rwe.t(-1, -2, 0, 24, 0, 24, 0));
        ch2 ch2Var = new ch2(1, null, context);
        obj.a = ch2Var;
        ch2Var.getTextView().getLayoutParams().width = -1;
        obj.a.getTextView().setTextSize(1, 14.0f);
        i.addView(obj.a, rwe.t(-1, 48, 3, 8, 0, 8, 0));
        boolean[] zArr = new boolean[1];
        textView.setText(hl.T2(xd6.M0(2131752892, null)));
        obj.a.e(hl.O2(xd6.M0(2131752893, null), -1, 0, new zf1(context, (byte) 28), null), "", false, false, false);
        alertDialog$Builder.n(i);
        alertDialog$Builder.j(xd6.M0(2131751728, null), new ee((byte) 1, ngcVar, zArr));
        alertDialog$Builder.g(xd6.M0(2131752562, null), new fhc((byte) 10));
        obj.b = idVar;
        idVar.show();
        TextView textView2 = (TextView) obj.b.c(-1);
        obj.c = textView2;
        textView2.setEnabled(false);
        obj.c.setAlpha(0.5f);
        obj.a.setOnClickListener(new s1d(obj, (byte) 0));
        obj.a.setBackground(xrb.f0(xrb.w0(null, xrb.i6, false), 7, -1));
        obj.b.setOnDismissListener(new wf(zArr, runnable));
    }
}
