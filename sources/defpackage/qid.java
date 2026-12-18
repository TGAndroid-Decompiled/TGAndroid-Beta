package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class qid {
    public gk2 a;
    public ee b;
    public TextView c;

    public static void a(Context context, yvc yvcVar, Runnable runnable) {
        ?? obj = new Object();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = on6.M0(2131743715, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        LinearLayout k = le9.k(context, 1);
        TextView textView = new TextView(context);
        textView.setLetterSpacing(0.025f);
        m7c.X(textView, j6c.d5, null);
        textView.setTextSize(1, 14.0f);
        k.addView(textView, zdf.t(-1, -2, 0, 24, 0, 24, 0));
        gk2 gk2Var = new gk2(1, null, context);
        obj.a = gk2Var;
        gk2Var.getTextView().getLayoutParams().width = -1;
        obj.a.getTextView().setTextSize(1, 14.0f);
        k.addView(obj.a, zdf.t(-1, 48, 3, 8, 0, 8, 0));
        boolean[] zArr = new boolean[1];
        textView.setText(cm.V2(on6.M0(2131752894, null)));
        obj.a.e(cm.Q2(on6.M0(2131752895, null), -1, 0, new di1(context, (byte) 28), null), "", false, false, false);
        alertDialog$Builder.n(k);
        alertDialog$Builder.j(on6.M0(2131751730, null), new ze((byte) 1, yvcVar, zArr));
        alertDialog$Builder.g(on6.M0(2131752564, null), new nhc((byte) 27));
        obj.b = eeVar;
        eeVar.show();
        TextView textView2 = (TextView) obj.b.d(-1);
        obj.c = textView2;
        textView2.setEnabled(false);
        obj.c.setAlpha(0.5f);
        obj.a.setOnClickListener(new avc(obj, (byte) 7));
        obj.a.setBackground(j6c.c0(j6c.v0(null, j6c.c6, false), 7, -1));
        obj.b.setOnDismissListener(new rg(zArr, runnable));
    }
}
