package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class l5d {
    public ii2 a;
    public qd b;
    public TextView c;

    public static void a(Context context, fkc fkcVar, Runnable runnable) {
        ?? obj = new Object();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = ag6.M0(2131743789, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        LinearLayout i = io9.i(context, 1);
        TextView textView = new TextView(context);
        textView.setLetterSpacing(0.025f);
        jwb.X(textView, lvb.j5, null);
        textView.setTextSize(1, 14.0f);
        i.addView(textView, j0f.t(-1, -2, 0, 24, 0, 24, 0));
        ii2 ii2Var = new ii2(1, null, context);
        obj.a = ii2Var;
        ii2Var.getTextView().getLayoutParams().width = -1;
        obj.a.getTextView().setTextSize(1, 14.0f);
        i.addView(obj.a, j0f.t(-1, 48, 3, 8, 0, 8, 0));
        boolean[] zArr = new boolean[1];
        textView.setText(pl.U2(ag6.M0(2131752892, null)));
        obj.a.e(pl.P2(ag6.M0(2131752893, null), -1, 0, new yg1(context, (byte) 28), null), "", false, false, false);
        alertDialog$Builder.n(i);
        alertDialog$Builder.j(ag6.M0(2131751728, null), new me((byte) 1, fkcVar, zArr));
        alertDialog$Builder.g(ag6.M0(2131752562, null), new ucc((byte) 16));
        obj.b = qdVar;
        qdVar.show();
        TextView textView2 = (TextView) obj.b.c(-1);
        obj.c = textView2;
        textView2.setEnabled(false);
        obj.c.setAlpha(0.5f);
        obj.a.setOnClickListener(new o2d(obj, (byte) 1));
        obj.a.setBackground(lvb.f0(lvb.w0(null, lvb.i6, false), 7, -1));
        obj.b.setOnDismissListener(new eg(zArr, runnable));
    }
}
