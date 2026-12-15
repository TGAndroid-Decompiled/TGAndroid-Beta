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
public final class lb4 {
    public static volatile lb4[] g = new lb4[4];
    public static final Object[] h = new Object[4];
    public static de i;
    public final int a;
    public final LongSparseArray b = new LongSparseArray();
    public final LongSparseArray c = new LongSparseArray();
    public final ArrayList d = new ArrayList();
    public final ty3 e = new ty3(this, (byte) 14);
    public boolean f;

    static {
        for (int i2 = 0; i2 < 4; i2++) {
            h[i2] = new Object();
        }
    }

    public lb4(int i2) {
        this.a = i2;
    }

    public static lb4 b(int i2) {
        lb4 lb4Var;
        lb4 lb4Var2 = g[i2];
        if (lb4Var2 == null) {
            synchronized (h[i2]) {
                lb4Var = g[i2];
                if (lb4Var == null) {
                    lb4[] lb4VarArr = g;
                    lb4 lb4Var3 = new lb4(i2);
                    lb4VarArr[i2] = lb4Var3;
                    lb4Var = lb4Var3;
                }
            }
            return lb4Var;
        }
        return lb4Var2;
    }

    public final void a(xa7 xa7Var, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        TLRPC.TL_editFactCheck tL_editFactCheck;
        if (TextUtils.isEmpty(tL_textWithEntities.text)) {
            if (z) {
                return;
            }
            TLRPC.TL_deleteFactCheck tL_deleteFactCheck = new TLRPC.TL_deleteFactCheck();
            tL_deleteFactCheck.peer = ij7.s1(this.a).j1(xa7.B0(xa7Var.k));
            tL_deleteFactCheck.msg_id = xa7Var.f1();
            tL_editFactCheck = tL_deleteFactCheck;
        } else {
            TLRPC.TL_editFactCheck tL_editFactCheck2 = new TLRPC.TL_editFactCheck();
            tL_editFactCheck2.peer = ij7.s1(this.a).j1(xa7.B0(xa7Var.k));
            tL_editFactCheck2.msg_id = xa7Var.f1();
            tL_editFactCheck2.text = tL_textWithEntities;
            tL_editFactCheck = tL_editFactCheck2;
        }
        Context context = LaunchActivity.I1;
        if (context == null) {
            context = a.b;
        }
        de deVar = new de(3, null, context);
        deVar.r(320L);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_editFactCheck, new ek1(this, tL_textWithEntities, z, deVar, (byte) 6));
    }

    public final void c(Activity activity, rxb rxbVar, xa7 xa7Var) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        boolean z2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.Message message;
        e Q = LaunchActivity.Q();
        Activity X = bm.X(activity);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (Q != null && (Q.getFragmentView() instanceof jwa) && ((jwa) Q.getFragmentView()).J() > bm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        de[] deVarArr = new de[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        TextView[] textViewArr = new TextView[1];
        if (xa7Var != null && (message = xa7Var.k) != null && message.factcheck != null) {
            z2 = false;
        } else {
            z2 = true;
        }
        String M0 = fi6.M0(2131750811, null);
        de deVar = alertDialog$Builder2.a;
        deVar.S = M0;
        int i2 = this.a;
        int f = ij7.s1(i2).n4.f3.f();
        final hb4 hb4Var = new hb4(activity, rxbVar, f, rxbVar);
        hb4Var.s0 = true;
        boolean z3 = z2;
        hb4Var.setOnEditorActionListener(new ib4(this, hb4Var, f, xa7Var, z3, deVarArr, view));
        my6.d0(i2).O(bm.G0(), true);
        hb4Var.setTextSize(1, 18.0f);
        xyb.X(hb4Var, vxb.d5, rxbVar);
        xyb.l(hb4Var, 34, vxb.Gi, rxbVar);
        hb4Var.setHintText(fi6.M0(2131750808, null));
        hb4Var.setFocusable(true);
        hb4Var.setInputType(147457);
        xyb.F(hb4Var, vxb.e6, vxb.f6, vxb.j7, rxbVar);
        hb4Var.setImeOptions(6);
        hb4Var.setBackgroundDrawable(null);
        hb4Var.setPadding(0, bm.M(6.0f), 0, bm.M(6.0f));
        TLRPC.TL_factCheck S0 = xa7Var.S0();
        if (S0 != null && (tL_textWithEntities = S0.text) != null) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(tL_textWithEntities.text);
            xa7.b(valueOf, S0.text.entities, false, true, false, false, 0);
            hb4Var.setText(valueOf);
        }
        hb4Var.addTextChangedListener(new jb4(f, hb4Var, textViewArr, S0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.addView(hb4Var, x2f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.b();
        alertDialog$Builder2.n(linearLayout);
        deVar.a = bm.M(292.0f);
        alertDialog$Builder2.j(fi6.M0(2131751313, null), new aw1(this, hb4Var, f, xa7Var, z3));
        alertDialog$Builder2.g(fi6.M0(2131752564, "Cancel"), new tu3((byte) 20));
        if (z) {
            i = deVar;
            deVarArr[0] = deVar;
            deVar.setOnDismissListener(new r51(view, (byte) 1));
            i.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    hb4 hb4Var2 = hb4Var;
                    switch (b) {
                        case 0:
                            hb4Var2.requestFocus();
                            bm.H3(hb4Var2);
                            return;
                        default:
                            hb4Var2.requestFocus();
                            bm.H3(hb4Var2);
                            return;
                    }
                }
            });
            i.r(250L);
        } else {
            deVarArr[0] = deVar;
            deVar.setOnDismissListener(new o1(hb4Var, (byte) 21));
            deVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    hb4 hb4Var2 = hb4Var;
                    switch (b) {
                        case 0:
                            hb4Var2.requestFocus();
                            bm.H3(hb4Var2);
                            return;
                        default:
                            hb4Var2.requestFocus();
                            bm.H3(hb4Var2);
                            return;
                    }
                }
            });
            deVarArr[0].show();
        }
        de deVar2 = deVarArr[0];
        deVar2.k0 = false;
        View d = deVar2.d(-1);
        if (d instanceof TextView) {
            textViewArr[0] = (TextView) d;
        }
        hb4Var.setSelection(hb4Var.getText().length());
    }
}
