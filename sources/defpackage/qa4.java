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
public final class qa4 {
    public static volatile qa4[] g = new qa4[4];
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

    public qa4(int i2) {
        this.a = i2;
    }

    public static qa4 b(int i2) {
        qa4 qa4Var;
        qa4 qa4Var2 = g[i2];
        if (qa4Var2 == null) {
            synchronized (h[i2]) {
                qa4Var = g[i2];
                if (qa4Var == null) {
                    qa4[] qa4VarArr = g;
                    qa4 qa4Var3 = new qa4(i2);
                    qa4VarArr[i2] = qa4Var3;
                    qa4Var = qa4Var3;
                }
            }
            return qa4Var;
        }
        return qa4Var2;
    }

    public final void a(s87 s87Var, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        TLRPC.TL_editFactCheck tL_editFactCheck;
        if (TextUtils.isEmpty(tL_textWithEntities.text)) {
            if (z) {
                return;
            }
            TLRPC.TL_deleteFactCheck tL_deleteFactCheck = new TLRPC.TL_deleteFactCheck();
            tL_deleteFactCheck.peer = yg7.s1(this.a).j1(s87.B0(s87Var.k));
            tL_deleteFactCheck.msg_id = s87Var.e1();
            tL_editFactCheck = tL_deleteFactCheck;
        } else {
            TLRPC.TL_editFactCheck tL_editFactCheck2 = new TLRPC.TL_editFactCheck();
            tL_editFactCheck2.peer = yg7.s1(this.a).j1(s87.B0(s87Var.k));
            tL_editFactCheck2.msg_id = s87Var.e1();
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

    public final void c(Activity activity, rtb rtbVar, s87 s87Var) {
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
        if (Q != null && (Q.getFragmentView() instanceof osa) && ((osa) Q.getFragmentView()).R() > ol.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        pd[] pdVarArr = new pd[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        TextView[] textViewArr = new TextView[1];
        if (s87Var != null && (message = s87Var.k) != null && message.factcheck != null) {
            z2 = false;
        } else {
            z2 = true;
        }
        String M0 = of6.M0(2131750809, null);
        pd pdVar = alertDialog$Builder2.a;
        pdVar.S = M0;
        int i2 = this.a;
        int f = yg7.s1(i2).l4.g3.f();
        final ma4 ma4Var = new ma4(activity, rtbVar, f, rtbVar);
        ma4Var.s0 = true;
        boolean z3 = z2;
        ma4Var.setOnEditorActionListener(new na4(this, ma4Var, f, s87Var, z3, pdVarArr, view));
        gw6.d0(i2).O(ol.G0(), true);
        ma4Var.setTextSize(1, 18.0f);
        uub.X(ma4Var, wtb.j5, rtbVar);
        uub.l(ma4Var, 34, wtb.Oi, rtbVar);
        ma4Var.setHintText(of6.M0(2131750806, null));
        ma4Var.setFocusable(true);
        ma4Var.setInputType(147457);
        uub.F(ma4Var, wtb.k6, wtb.l6, wtb.p7, rtbVar);
        ma4Var.setImeOptions(6);
        ma4Var.setBackgroundDrawable(null);
        ma4Var.setPadding(0, ol.M(6.0f), 0, ol.M(6.0f));
        TLRPC.TL_factCheck R0 = s87Var.R0();
        if (R0 != null && (tL_textWithEntities = R0.text) != null) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(tL_textWithEntities.text);
            s87.b(valueOf, R0.text.entities, false, true, false, false, 0);
            ma4Var.setText(valueOf);
        }
        ma4Var.addTextChangedListener(new oa4(f, ma4Var, textViewArr, R0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.addView(ma4Var, sye.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.b();
        alertDialog$Builder2.n(linearLayout);
        pdVar.a = ol.M(292.0f);
        alertDialog$Builder2.j(of6.M0(2131751311, null), new vv1(this, ma4Var, f, s87Var, z3));
        alertDialog$Builder2.g(of6.M0(2131752562, "Cancel"), new xt3((byte) 20));
        if (z) {
            i = pdVar;
            pdVarArr[0] = pdVar;
            pdVar.setOnDismissListener(new g51(view, (byte) 1));
            i.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    ma4 ma4Var2 = ma4Var;
                    switch (b) {
                        case 0:
                            ma4Var2.requestFocus();
                            ol.F3(ma4Var2);
                            return;
                        default:
                            ma4Var2.requestFocus();
                            ol.F3(ma4Var2);
                            return;
                    }
                }
            });
            i.q(250L);
        } else {
            pdVarArr[0] = pdVar;
            pdVar.setOnDismissListener(new o1(ma4Var, (byte) 21));
            pdVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    ma4 ma4Var2 = ma4Var;
                    switch (b) {
                        case 0:
                            ma4Var2.requestFocus();
                            ol.F3(ma4Var2);
                            return;
                        default:
                            ma4Var2.requestFocus();
                            ol.F3(ma4Var2);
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
        ma4Var.setSelection(ma4Var.getText().length());
    }
}
