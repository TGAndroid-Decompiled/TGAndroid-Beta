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
public final class ra4 {
    public static volatile ra4[] g = new ra4[4];
    public static final Object[] h = new Object[4];
    public static pd i;
    public final int a;
    public final LongSparseArray b = new LongSparseArray();
    public final LongSparseArray c = new LongSparseArray();
    public final ArrayList d = new ArrayList();
    public final xx3 e = new xx3(this, (byte) 14);
    public boolean f;

    static {
        for (int i2 = 0; i2 < 4; i2++) {
            h[i2] = new Object();
        }
    }

    public ra4(int i2) {
        this.a = i2;
    }

    public static ra4 b(int i2) {
        ra4 ra4Var;
        ra4 ra4Var2 = g[i2];
        if (ra4Var2 == null) {
            synchronized (h[i2]) {
                ra4Var = g[i2];
                if (ra4Var == null) {
                    ra4[] ra4VarArr = g;
                    ra4 ra4Var3 = new ra4(i2);
                    ra4VarArr[i2] = ra4Var3;
                    ra4Var = ra4Var3;
                }
            }
            return ra4Var;
        }
        return ra4Var2;
    }

    public final void a(t87 t87Var, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        TLRPC.TL_editFactCheck tL_editFactCheck;
        if (TextUtils.isEmpty(tL_textWithEntities.text)) {
            if (z) {
                return;
            }
            TLRPC.TL_deleteFactCheck tL_deleteFactCheck = new TLRPC.TL_deleteFactCheck();
            tL_deleteFactCheck.peer = zg7.s1(this.a).j1(t87.B0(t87Var.k));
            tL_deleteFactCheck.msg_id = t87Var.e1();
            tL_editFactCheck = tL_deleteFactCheck;
        } else {
            TLRPC.TL_editFactCheck tL_editFactCheck2 = new TLRPC.TL_editFactCheck();
            tL_editFactCheck2.peer = zg7.s1(this.a).j1(t87.B0(t87Var.k));
            tL_editFactCheck2.msg_id = t87Var.e1();
            tL_editFactCheck2.text = tL_textWithEntities;
            tL_editFactCheck = tL_editFactCheck2;
        }
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        pd pdVar = new pd(3, null, context);
        pdVar.q(320L);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_editFactCheck, new tj1(this, tL_textWithEntities, z, pdVar, (byte) 6));
    }

    public final void c(Activity activity, stb stbVar, t87 t87Var) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        boolean z2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.Message message;
        e Q = LaunchActivity.Q();
        Activity X = ol.X(activity);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (Q != null && (Q.getFragmentView() instanceof psa) && ((psa) Q.getFragmentView()).R() > ol.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        pd[] pdVarArr = new pd[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, stbVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, stbVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        TextView[] textViewArr = new TextView[1];
        if (t87Var != null && (message = t87Var.k) != null && message.factcheck != null) {
            z2 = false;
        } else {
            z2 = true;
        }
        String M0 = pf6.M0(2131750809, null);
        pd pdVar = alertDialog$Builder2.a;
        pdVar.S = M0;
        int i2 = this.a;
        int f = zg7.s1(i2).l4.f3.f();
        final na4 na4Var = new na4(activity, stbVar, f, stbVar);
        na4Var.s0 = true;
        boolean z3 = z2;
        na4Var.setOnEditorActionListener(new oa4(this, na4Var, f, t87Var, z3, pdVarArr, view));
        hw6.d0(i2).O(ol.G0(), true);
        na4Var.setTextSize(1, 18.0f);
        vub.X(na4Var, xtb.j5, stbVar);
        vub.l(na4Var, 34, xtb.Oi, stbVar);
        na4Var.setHintText(pf6.M0(2131750806, null));
        na4Var.setFocusable(true);
        na4Var.setInputType(147457);
        vub.F(na4Var, xtb.k6, xtb.l6, xtb.p7, stbVar);
        na4Var.setImeOptions(6);
        na4Var.setBackgroundDrawable(null);
        na4Var.setPadding(0, ol.M(6.0f), 0, ol.M(6.0f));
        TLRPC.TL_factCheck R0 = t87Var.R0();
        if (R0 != null && (tL_textWithEntities = R0.text) != null) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(tL_textWithEntities.text);
            t87.b(valueOf, R0.text.entities, false, true, false, false, 0);
            na4Var.setText(valueOf);
        }
        na4Var.addTextChangedListener(new pa4(f, na4Var, textViewArr, R0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.addView(na4Var, tye.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.b();
        alertDialog$Builder2.n(linearLayout);
        pdVar.a = ol.M(292.0f);
        alertDialog$Builder2.j(pf6.M0(2131751311, null), new vv1(this, na4Var, f, t87Var, z3));
        alertDialog$Builder2.g(pf6.M0(2131752562, "Cancel"), new xt3((byte) 20));
        if (z) {
            i = pdVar;
            pdVarArr[0] = pdVar;
            pdVar.setOnDismissListener(new g51(view, (byte) 1));
            i.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    na4 na4Var2 = na4Var;
                    switch (b) {
                        case 0:
                            na4Var2.requestFocus();
                            ol.F3(na4Var2);
                            return;
                        default:
                            na4Var2.requestFocus();
                            ol.F3(na4Var2);
                            return;
                    }
                }
            });
            i.q(250L);
        } else {
            pdVarArr[0] = pdVar;
            pdVar.setOnDismissListener(new o1(na4Var, (byte) 21));
            pdVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    na4 na4Var2 = na4Var;
                    switch (b) {
                        case 0:
                            na4Var2.requestFocus();
                            ol.F3(na4Var2);
                            return;
                        default:
                            na4Var2.requestFocus();
                            ol.F3(na4Var2);
                            return;
                    }
                }
            });
            pdVarArr[0].show();
        }
        pd pdVar2 = pdVarArr[0];
        pdVar2.k0 = false;
        View c = pdVar2.c(-1);
        if (c instanceof TextView) {
            textViewArr[0] = (TextView) c;
        }
        na4Var.setSelection(na4Var.getText().length());
    }
}
