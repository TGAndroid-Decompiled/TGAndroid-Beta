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
public final class t94 {
    public static volatile t94[] g = new t94[4];
    public static final Object[] h = new Object[4];
    public static ie i;
    public final int a;
    public final LongSparseArray b = new LongSparseArray();
    public final LongSparseArray c = new LongSparseArray();
    public final ArrayList d = new ArrayList();
    public final zw3 e = new zw3(this, (byte) 14);
    public boolean f;

    static {
        for (int i2 = 0; i2 < 4; i2++) {
            h[i2] = new Object();
        }
    }

    public t94(int i2) {
        this.a = i2;
    }

    public static t94 b(int i2) {
        t94 t94Var;
        t94 t94Var2 = g[i2];
        if (t94Var2 == null) {
            synchronized (h[i2]) {
                t94Var = g[i2];
                if (t94Var == null) {
                    t94[] t94VarArr = g;
                    t94 t94Var3 = new t94(i2);
                    t94VarArr[i2] = t94Var3;
                    t94Var = t94Var3;
                }
            }
            return t94Var;
        }
        return t94Var2;
    }

    public final void a(s67 s67Var, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        TLRPC.TL_editFactCheck tL_editFactCheck;
        if (TextUtils.isEmpty(tL_textWithEntities.text)) {
            if (z) {
                return;
            }
            TLRPC.TL_deleteFactCheck tL_deleteFactCheck = new TLRPC.TL_deleteFactCheck();
            tL_deleteFactCheck.peer = ye7.t1(this.a).k1(s67.B0(s67Var.k));
            tL_deleteFactCheck.msg_id = s67Var.e1();
            tL_editFactCheck = tL_deleteFactCheck;
        } else {
            TLRPC.TL_editFactCheck tL_editFactCheck2 = new TLRPC.TL_editFactCheck();
            tL_editFactCheck2.peer = ye7.t1(this.a).k1(s67.B0(s67Var.k));
            tL_editFactCheck2.msg_id = s67Var.e1();
            tL_editFactCheck2.text = tL_textWithEntities;
            tL_editFactCheck = tL_editFactCheck2;
        }
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        ie ieVar = new ie(3, null, context);
        ieVar.q(320L);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_editFactCheck, new sj1(this, tL_textWithEntities, z, ieVar, (byte) 6));
    }

    public final void c(Activity activity, wqb wqbVar, s67 s67Var) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        boolean z2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.Message message;
        e Q = LaunchActivity.Q();
        Activity W = hm.W(activity);
        if (W != null) {
            view = W.getCurrentFocus();
        } else {
            view = null;
        }
        if (Q != null && (Q.getFragmentView() instanceof rpa) && ((rpa) Q.getFragmentView()).Q() > hm.L(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        ie[] ieVarArr = new ie[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        TextView[] textViewArr = new TextView[1];
        if (s67Var != null && (message = s67Var.k) != null && message.factcheck != null) {
            z2 = false;
        } else {
            z2 = true;
        }
        String M0 = nd6.M0(2131750785, null);
        ie ieVar = alertDialog$Builder2.a;
        ieVar.S = M0;
        int i2 = this.a;
        int f = ye7.t1(i2).m4.e3.f();
        final p94 p94Var = new p94(activity, wqbVar, f, wqbVar);
        p94Var.s0 = true;
        boolean z3 = z2;
        p94Var.setOnEditorActionListener(new q94(this, p94Var, f, s67Var, z3, ieVarArr, view));
        iu6.d0(i2).O(hm.F0(), true);
        p94Var.setTextSize(1, 18.0f);
        asb.X(p94Var, brb.j5, wqbVar);
        asb.l(p94Var, 34, brb.Oi, wqbVar);
        p94Var.setHintText(nd6.M0(2131750782, null));
        p94Var.setFocusable(true);
        p94Var.setInputType(147457);
        asb.F(p94Var, brb.k6, brb.l6, brb.p7, wqbVar);
        p94Var.setImeOptions(6);
        p94Var.setBackgroundDrawable(null);
        p94Var.setPadding(0, hm.L(6.0f), 0, hm.L(6.0f));
        TLRPC.TL_factCheck R0 = s67Var.R0();
        if (R0 != null && (tL_textWithEntities = R0.text) != null) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(tL_textWithEntities.text);
            s67.b(valueOf, R0.text.entities, false, true, false, false, 0);
            p94Var.setText(valueOf);
        }
        p94Var.addTextChangedListener(new r94(f, p94Var, textViewArr, R0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.addView(p94Var, dve.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.b();
        alertDialog$Builder2.n(linearLayout);
        ieVar.a = hm.L(292.0f);
        alertDialog$Builder2.j(nd6.M0(2131751287, null), new tv1(this, p94Var, f, s67Var, z3));
        alertDialog$Builder2.g(nd6.M0(2131752538, "Cancel"), new et3((byte) 20));
        if (z) {
            i = ieVar;
            ieVarArr[0] = ieVar;
            ieVar.setOnDismissListener(new i51(view, (byte) 1));
            i.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    p94 p94Var2 = p94Var;
                    switch (b) {
                        case 0:
                            p94Var2.requestFocus();
                            hm.E3(p94Var2);
                            return;
                        default:
                            p94Var2.requestFocus();
                            hm.E3(p94Var2);
                            return;
                    }
                }
            });
            i.q(250L);
        } else {
            ieVarArr[0] = ieVar;
            ieVar.setOnDismissListener(new o1(p94Var, (byte) 20));
            ieVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    p94 p94Var2 = p94Var;
                    switch (b) {
                        case 0:
                            p94Var2.requestFocus();
                            hm.E3(p94Var2);
                            return;
                        default:
                            p94Var2.requestFocus();
                            hm.E3(p94Var2);
                            return;
                    }
                }
            });
            ieVarArr[0].show();
        }
        ie ieVar2 = ieVarArr[0];
        ieVar2.k0 = false;
        View c = ieVar2.c(-1);
        if (c instanceof TextView) {
            textViewArr[0] = (TextView) c;
        }
        p94Var.setSelection(p94Var.getText().length());
    }
}
