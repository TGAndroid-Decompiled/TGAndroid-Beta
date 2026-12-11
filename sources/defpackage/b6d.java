package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class b6d {
    public ri2 a;
    public ce b;
    public TextView c;

    public static void a(Context context, xkc xkcVar, Runnable runnable) {
        ?? obj = new Object();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = jh6.M0(2131743767, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        LinearLayout j = gp9.j(context, 1);
        TextView textView = new TextView(context);
        textView.setLetterSpacing(0.025f);
        hxb.X(textView, jwb.j5, null);
        textView.setTextSize(1, 14.0f);
        j.addView(textView, b1f.t(-1, -2, 0, 24, 0, 24, 0));
        ri2 ri2Var = new ri2(1, null, context);
        obj.a = ri2Var;
        ri2Var.getTextView().getLayoutParams().width = -1;
        obj.a.getTextView().setTextSize(1, 14.0f);
        j.addView(obj.a, b1f.t(-1, 48, 3, 8, 0, 8, 0));
        boolean[] zArr = new boolean[1];
        textView.setText(am.V2(jh6.M0(2131752894, null)));
        obj.a.e(am.Q2(jh6.M0(2131752895, null), -1, 0, new gh1(context, (byte) 28), null), "", false, false, false);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(jh6.M0(2131751730, null), new xe((byte) 1, xkcVar, zArr));
        alertDialog$Builder.g(jh6.M0(2131752564, null), new odc((byte) 16));
        obj.b = ceVar;
        ceVar.show();
        TextView textView2 = (TextView) obj.b.d(-1);
        obj.c = textView2;
        textView2.setEnabled(false);
        obj.c.setAlpha(0.5f);
        obj.a.setOnClickListener(new sxc(obj, (byte) 6));
        obj.a.setBackground(jwb.f0(jwb.x0(null, jwb.i6, false), 7, -1));
        obj.b.setOnDismissListener(new pg(zArr, runnable));
    }
}
