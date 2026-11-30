package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class b94 {
    public static volatile b94[] g = new b94[4];
    public static final Object[] h = new Object[4];
    public static id i;
    public final int a;
    public final LongSparseArray b = new LongSparseArray();
    public final LongSparseArray c = new LongSparseArray();
    public final ArrayList d = new ArrayList();
    public final xw3 e = new xw3(this, (byte) 12);
    public boolean f;

    static {
        for (int i2 = 0; i2 < 4; i2++) {
            h[i2] = new Object();
        }
    }

    public b94(int i2) {
        this.a = i2;
    }

    public static b94 b(int i2) {
        b94 b94Var;
        b94 b94Var2 = g[i2];
        if (b94Var2 == null) {
            synchronized (h[i2]) {
                b94Var = g[i2];
                if (b94Var == null) {
                    b94[] b94VarArr = g;
                    b94 b94Var3 = new b94(i2);
                    b94VarArr[i2] = b94Var3;
                    b94Var = b94Var3;
                }
            }
            return b94Var;
        }
        return b94Var2;
    }

    public final void a(a77 a77Var, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        TLRPC.TL_editFactCheck tL_editFactCheck;
        if (TextUtils.isEmpty(tL_textWithEntities.text)) {
            if (z) {
                return;
            }
            TLRPC.TL_deleteFactCheck tL_deleteFactCheck = new TLRPC.TL_deleteFactCheck();
            tL_deleteFactCheck.peer = ef7.s1(this.a).j1(a77.B0(a77Var.k));
            tL_deleteFactCheck.msg_id = a77Var.e1();
            tL_editFactCheck = tL_deleteFactCheck;
        } else {
            TLRPC.TL_editFactCheck tL_editFactCheck2 = new TLRPC.TL_editFactCheck();
            tL_editFactCheck2.peer = ef7.s1(this.a).j1(a77.B0(a77Var.k));
            tL_editFactCheck2.msg_id = a77Var.e1();
            tL_editFactCheck2.text = tL_textWithEntities;
            tL_editFactCheck = tL_editFactCheck2;
        }
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        id idVar = new id(3, null, context);
        idVar.q(320L);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_editFactCheck, new ui1(this, tL_textWithEntities, z, idVar, (byte) 6));
    }

    public final void c(Activity activity, trb trbVar, a77 a77Var) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        boolean z2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.Message message;
        e Q = LaunchActivity.Q();
        Activity X = hl.X(activity);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (Q != null && (Q.getFragmentView() instanceof rqa) && ((rqa) Q.getFragmentView()).Q() > hl.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        id[] idVarArr = new id[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, trbVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, trbVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        TextView[] textViewArr = new TextView[1];
        if (a77Var != null && (message = a77Var.k) != null && message.factcheck != null) {
            z2 = false;
        } else {
            z2 = true;
        }
        String M0 = xd6.M0(2131750809, null);
        id idVar = alertDialog$Builder2.a;
        idVar.S = M0;
        int i2 = this.a;
        int f = ef7.s1(i2).l4.f3.f();
        final x84 x84Var = new x84(activity, trbVar, f, trbVar);
        x84Var.s0 = true;
        boolean z3 = z2;
        x84Var.setOnEditorActionListener(new y84(this, x84Var, f, a77Var, z3, idVarArr, view));
        qu6.d0(i2).O(hl.G0(), true);
        x84Var.setTextSize(1, 18.0f);
        vsb.X(x84Var, xrb.j5, trbVar);
        vsb.l(x84Var, 34, xrb.Oi, trbVar);
        x84Var.setHintText(xd6.M0(2131750806, null));
        x84Var.setFocusable(true);
        x84Var.setInputType(147457);
        vsb.F(x84Var, xrb.k6, xrb.l6, xrb.p7, trbVar);
        x84Var.setImeOptions(6);
        x84Var.setBackgroundDrawable(null);
        x84Var.setPadding(0, hl.M(6.0f), 0, hl.M(6.0f));
        TLRPC.TL_factCheck R0 = a77Var.R0();
        if (R0 != null && (tL_textWithEntities = R0.text) != null) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(tL_textWithEntities.text);
            a77.b(valueOf, R0.text.entities, false, true, false, false, 0);
            x84Var.setText(valueOf);
        }
        x84Var.addTextChangedListener(new z84(f, x84Var, textViewArr, R0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.addView(x84Var, rwe.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.b();
        alertDialog$Builder2.n(linearLayout);
        idVar.a = hl.M(292.0f);
        alertDialog$Builder2.j(xd6.M0(2131751311, null), new wu1(this, x84Var, f, a77Var, z3));
        alertDialog$Builder2.g(xd6.M0(2131752562, "Cancel"), new js3((byte) 20));
        if (z) {
            i = idVar;
            idVarArr[0] = idVar;
            idVar.setOnDismissListener(new j41(view, (byte) 1));
            i.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    x84 x84Var2 = x84Var;
                    switch (b) {
                        case 0:
                            x84Var2.requestFocus();
                            hl.F3(x84Var2);
                            return;
                        default:
                            x84Var2.requestFocus();
                            hl.F3(x84Var2);
                            return;
                    }
                }
            });
            i.q(250L);
        } else {
            idVarArr[0] = idVar;
            idVar.setOnDismissListener(new o1(x84Var, (byte) 20));
            idVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    x84 x84Var2 = x84Var;
                    switch (b) {
                        case 0:
                            x84Var2.requestFocus();
                            hl.F3(x84Var2);
                            return;
                        default:
                            x84Var2.requestFocus();
                            hl.F3(x84Var2);
                            return;
                    }
                }
            });
            idVarArr[0].show();
        }
        id idVar2 = idVarArr[0];
        idVar2.k0 = false;
        View c = idVar2.c(-1);
        if (c instanceof TextView) {
            textViewArr[0] = (TextView) c;
        }
        x84Var.setSelection(x84Var.getText().length());
    }
}
