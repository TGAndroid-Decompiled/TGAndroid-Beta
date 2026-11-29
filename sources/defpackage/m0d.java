package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class m0d {
    public ai2 a;
    public ie b;
    public TextView c;

    public static void a(Context context, rfc rfcVar, Runnable runnable) {
        ?? obj = new Object();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = nd6.M0(2131743816, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        LinearLayout j = mk9.j(context, 1);
        TextView textView = new TextView(context);
        textView.setLetterSpacing(0.025f);
        asb.X(textView, brb.j5, null);
        textView.setTextSize(1, 14.0f);
        j.addView(textView, dve.t(-1, -2, 0, 24, 0, 24, 0));
        ai2 ai2Var = new ai2(1, null, context);
        obj.a = ai2Var;
        ai2Var.getTextView().getLayoutParams().width = -1;
        obj.a.getTextView().setTextSize(1, 14.0f);
        j.addView(obj.a, dve.t(-1, 48, 3, 8, 0, 8, 0));
        boolean[] zArr = new boolean[1];
        textView.setText(hm.S2(nd6.M0(2131752868, null)));
        obj.a.e(hm.N2(nd6.M0(2131752869, null), -1, 0, new xg1(context, (byte) 28), null), "", false, false, false);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(nd6.M0(2131751704, null), new ef((byte) 1, rfcVar, zArr));
        alertDialog$Builder.g(nd6.M0(2131752538, null), new xjc((byte) 8));
        obj.b = ieVar;
        ieVar.show();
        TextView textView2 = (TextView) obj.b.c(-1);
        obj.c = textView2;
        textView2.setEnabled(false);
        obj.c.setAlpha(0.5f);
        obj.a.setOnClickListener(new swc(obj, (byte) 2));
        obj.a.setBackground(brb.f0(brb.w0(null, brb.i6, false), 7, -1));
        obj.b.setOnDismissListener(new wg(zArr, runnable));
    }
}
