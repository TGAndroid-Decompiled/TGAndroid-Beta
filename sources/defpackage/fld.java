package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class fld {
    public jl2 a;
    public ef b;
    public TextView c;

    public static void a(Context context, kyc kycVar, Runnable runnable) {
        ?? obj = new Object();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = xo6.M0(2131743641, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        LinearLayout j = dg9.j(context, 1);
        TextView textView = new TextView(context);
        textView.setLetterSpacing(0.025f);
        n9c.X(textView, l8c.d5, null);
        textView.setTextSize(1, 14.0f);
        j.addView(textView, mgf.t(-1, -2, 0, 24, 0, 24, 0));
        jl2 jl2Var = new jl2(1, null, context);
        obj.a = jl2Var;
        jl2Var.getTextView().getLayoutParams().width = -1;
        obj.a.getTextView().setTextSize(1, 14.0f);
        j.addView(obj.a, mgf.t(-1, 48, 3, 8, 0, 8, 0));
        boolean[] zArr = new boolean[1];
        textView.setText(cn.W2(xo6.M0(2131752862, null)));
        obj.a.e(cn.R2(xo6.M0(2131752863, null), -1, 0, new bj1(context, (byte) 28), null), "", false, false, false);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(xo6.M0(2131751694, null), new ag((byte) 1, kycVar, zArr));
        alertDialog$Builder.g(xo6.M0(2131752532, null), new yid((byte) 3));
        obj.b = efVar;
        efVar.show();
        TextView textView2 = (TextView) obj.b.d(-1);
        obj.c = textView2;
        textView2.setEnabled(false);
        obj.c.setAlpha(0.5f);
        obj.a.setOnClickListener(new hpc(obj, (byte) 8));
        obj.a.setBackground(l8c.d0(l8c.v0(null, l8c.c6, false), 7, -1));
        obj.b.setOnDismissListener(new rh(zArr, runnable));
    }
}
