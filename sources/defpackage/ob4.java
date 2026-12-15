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
public final class ob4 {
    public static volatile ob4[] g = new ob4[4];
    public static final Object[] h = new Object[4];
    public static de i;
    public final int a;
    public final LongSparseArray b = new LongSparseArray();
    public final LongSparseArray c = new LongSparseArray();
    public final ArrayList d = new ArrayList();
    public final wy3 e = new wy3(this, (byte) 14);
    public boolean f;

    static {
        for (int i2 = 0; i2 < 4; i2++) {
            h[i2] = new Object();
        }
    }

    public ob4(int i2) {
        this.a = i2;
    }

    public static ob4 b(int i2) {
        ob4 ob4Var;
        ob4 ob4Var2 = g[i2];
        if (ob4Var2 == null) {
            synchronized (h[i2]) {
                ob4Var = g[i2];
                if (ob4Var == null) {
                    ob4[] ob4VarArr = g;
                    ob4 ob4Var3 = new ob4(i2);
                    ob4VarArr[i2] = ob4Var3;
                    ob4Var = ob4Var3;
                }
            }
            return ob4Var;
        }
        return ob4Var2;
    }

    public final void a(db7 db7Var, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        TLRPC.TL_editFactCheck tL_editFactCheck;
        if (TextUtils.isEmpty(tL_textWithEntities.text)) {
            if (z) {
                return;
            }
            TLRPC.TL_deleteFactCheck tL_deleteFactCheck = new TLRPC.TL_deleteFactCheck();
            tL_deleteFactCheck.peer = oj7.s1(this.a).j1(db7.B0(db7Var.k));
            tL_deleteFactCheck.msg_id = db7Var.f1();
            tL_editFactCheck = tL_deleteFactCheck;
        } else {
            TLRPC.TL_editFactCheck tL_editFactCheck2 = new TLRPC.TL_editFactCheck();
            tL_editFactCheck2.peer = oj7.s1(this.a).j1(db7.B0(db7Var.k));
            tL_editFactCheck2.msg_id = db7Var.f1();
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

    public final void c(Activity activity, cyb cybVar, db7 db7Var) {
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
        if (Q != null && (Q.getFragmentView() instanceof pwa) && ((pwa) Q.getFragmentView()).J() > bm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        de[] deVarArr = new de[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, cybVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, cybVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        TextView[] textViewArr = new TextView[1];
        if (db7Var != null && (message = db7Var.k) != null && message.factcheck != null) {
            z2 = false;
        } else {
            z2 = true;
        }
        String M0 = ki6.M0(2131750811, null);
        de deVar = alertDialog$Builder2.a;
        deVar.S = M0;
        int i2 = this.a;
        int f = oj7.s1(i2).n4.f3.f();
        final kb4 kb4Var = new kb4(activity, cybVar, f, cybVar);
        kb4Var.s0 = true;
        boolean z3 = z2;
        kb4Var.setOnEditorActionListener(new lb4(this, kb4Var, f, db7Var, z3, deVarArr, view));
        sy6.d0(i2).O(bm.G0(), true);
        kb4Var.setTextSize(1, 18.0f);
        izb.X(kb4Var, gyb.d5, cybVar);
        izb.l(kb4Var, 34, gyb.Gi, cybVar);
        kb4Var.setHintText(ki6.M0(2131750808, null));
        kb4Var.setFocusable(true);
        kb4Var.setInputType(147457);
        izb.F(kb4Var, gyb.e6, gyb.f6, gyb.j7, cybVar);
        kb4Var.setImeOptions(6);
        kb4Var.setBackgroundDrawable(null);
        kb4Var.setPadding(0, bm.M(6.0f), 0, bm.M(6.0f));
        TLRPC.TL_factCheck S0 = db7Var.S0();
        if (S0 != null && (tL_textWithEntities = S0.text) != null) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(tL_textWithEntities.text);
            db7.b(valueOf, S0.text.entities, false, true, false, false, 0);
            kb4Var.setText(valueOf);
        }
        kb4Var.addTextChangedListener(new mb4(f, kb4Var, textViewArr, S0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.addView(kb4Var, l3f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.b();
        alertDialog$Builder2.n(linearLayout);
        deVar.a = bm.M(292.0f);
        alertDialog$Builder2.j(ki6.M0(2131751313, null), new aw1(this, kb4Var, f, db7Var, z3));
        alertDialog$Builder2.g(ki6.M0(2131752564, "Cancel"), new wu3((byte) 20));
        if (z) {
            i = deVar;
            deVarArr[0] = deVar;
            deVar.setOnDismissListener(new r51(view, (byte) 1));
            i.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    kb4 kb4Var2 = kb4Var;
                    switch (b) {
                        case 0:
                            kb4Var2.requestFocus();
                            bm.H3(kb4Var2);
                            return;
                        default:
                            kb4Var2.requestFocus();
                            bm.H3(kb4Var2);
                            return;
                    }
                }
            });
            i.r(250L);
        } else {
            deVarArr[0] = deVar;
            deVar.setOnDismissListener(new o1(kb4Var, (byte) 21));
            deVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    kb4 kb4Var2 = kb4Var;
                    switch (b) {
                        case 0:
                            kb4Var2.requestFocus();
                            bm.H3(kb4Var2);
                            return;
                        default:
                            kb4Var2.requestFocus();
                            bm.H3(kb4Var2);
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
        kb4Var.setSelection(kb4Var.getText().length());
    }
}
