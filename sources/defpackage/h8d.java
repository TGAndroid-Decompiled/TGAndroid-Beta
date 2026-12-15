package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class h8d {
    public dj2 a;
    public de b;
    public TextView c;

    public static void a(Context context, zmc zmcVar, Runnable runnable) {
        ?? obj = new Object();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = ii6.M0(2131743751, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        LinearLayout i = qs9.i(context, 1);
        TextView textView = new TextView(context);
        textView.setLetterSpacing(0.025f);
        gzb.X(textView, eyb.d5, null);
        textView.setTextSize(1, 14.0f);
        i.addView(textView, j3f.t(-1, -2, 0, 24, 0, 24, 0));
        dj2 dj2Var = new dj2(1, null, context);
        obj.a = dj2Var;
        dj2Var.getTextView().getLayoutParams().width = -1;
        obj.a.getTextView().setTextSize(1, 14.0f);
        i.addView(obj.a, j3f.t(-1, 48, 3, 8, 0, 8, 0));
        boolean[] zArr = new boolean[1];
        textView.setText(bm.V2(ii6.M0(2131752894, null)));
        obj.a.e(bm.Q2(ii6.M0(2131752895, null), -1, 0, new jh1(context, (byte) 28), null), "", false, false, false);
        alertDialog$Builder.n(i);
        alertDialog$Builder.j(ii6.M0(2131751730, null), new ye((byte) 1, zmcVar, zArr));
        alertDialog$Builder.g(ii6.M0(2131752564, null), new pfc((byte) 19));
        obj.b = deVar;
        deVar.show();
        TextView textView2 = (TextView) obj.b.d(-1);
        obj.c = textView2;
        textView2.setEnabled(false);
        obj.c.setAlpha(0.5f);
        obj.a.setOnClickListener(new n2d(obj, (byte) 4));
        obj.a.setBackground(eyb.c0(eyb.v0(null, eyb.c6, false), 7, -1));
        obj.b.setOnDismissListener(new qg(zArr, runnable));
    }
}
