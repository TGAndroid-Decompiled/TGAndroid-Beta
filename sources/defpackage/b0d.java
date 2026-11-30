package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class b0d {
    public bh2 a;
    public hd b;
    public TextView c;

    public static void a(Context context, gfc gfcVar, Runnable runnable) {
        ?? obj = new Object();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = sc6.M0(2131743840, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        LinearLayout j = ck9.j(context, 1);
        TextView textView = new TextView(context);
        textView.setLetterSpacing(0.025f);
        nrb.X(textView, pqb.j5, null);
        textView.setTextSize(1, 14.0f);
        j.addView(textView, que.t(-1, -2, 0, 24, 0, 24, 0));
        bh2 bh2Var = new bh2(1, null, context);
        obj.a = bh2Var;
        bh2Var.getTextView().getLayoutParams().width = -1;
        obj.a.getTextView().setTextSize(1, 14.0f);
        j.addView(obj.a, que.t(-1, 48, 3, 8, 0, 8, 0));
        boolean[] zArr = new boolean[1];
        textView.setText(gl.T2(sc6.M0(2131752892, null)));
        obj.a.e(gl.O2(sc6.M0(2131752893, null), -1, 0, new zf1(context, (byte) 28), null), "", false, false, false);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(sc6.M0(2131751728, null), new de((byte) 1, gfcVar, zArr));
        alertDialog$Builder.g(sc6.M0(2131752562, null), new wtb((byte) 29));
        obj.b = hdVar;
        hdVar.show();
        TextView textView2 = (TextView) obj.b.c(-1);
        obj.c = textView2;
        textView2.setEnabled(false);
        obj.c.setAlpha(0.5f);
        obj.a.setOnClickListener(new ava(obj, (byte) 29));
        obj.a.setBackground(pqb.f0(pqb.w0(null, pqb.i6, false), 7, -1));
        obj.b.setOnDismissListener(new vf(zArr, runnable));
    }
}
