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
import org.telegram.tlgen.TLMethod_messages_deleteFactCheck;
import org.telegram.tlgen.TLMethod_messages_editFactCheck;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class fg4 {
    public static volatile fg4[] g = new fg4[4];
    public static final Object[] h = new Object[4];
    public static ef i;
    public final int a;
    public final LongSparseArray b = new LongSparseArray();
    public final LongSparseArray c = new LongSparseArray();
    public final ArrayList d = new ArrayList();
    public final j24 e = new j24(this, (byte) 18);
    public boolean f;

    static {
        for (int i2 = 0; i2 < 4; i2++) {
            h[i2] = new Object();
        }
    }

    public fg4(int i2) {
        this.a = i2;
    }

    public static fg4 b(int i2) {
        fg4 fg4Var;
        fg4 fg4Var2 = g[i2];
        if (fg4Var2 == null) {
            synchronized (h[i2]) {
                fg4Var = g[i2];
                if (fg4Var == null) {
                    fg4[] fg4VarArr = g;
                    fg4 fg4Var3 = new fg4(i2);
                    fg4VarArr[i2] = fg4Var3;
                    fg4Var = fg4Var3;
                }
            }
            return fg4Var;
        }
        return fg4Var2;
    }

    public final void a(fi7 fi7Var, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        TLMethod_messages_editFactCheck tLMethod_messages_editFactCheck;
        if (TextUtils.isEmpty(tL_textWithEntities.text)) {
            if (z) {
                return;
            }
            TLMethod_messages_deleteFactCheck tLMethod_messages_deleteFactCheck = new TLMethod_messages_deleteFactCheck();
            tLMethod_messages_deleteFactCheck.peer = pq7.v1(this.a).m1(fi7.E0(fi7Var.k));
            tLMethod_messages_deleteFactCheck.msg_id = fi7Var.i1();
            tLMethod_messages_editFactCheck = tLMethod_messages_deleteFactCheck;
        } else {
            TLMethod_messages_editFactCheck tLMethod_messages_editFactCheck2 = new TLMethod_messages_editFactCheck();
            tLMethod_messages_editFactCheck2.peer = pq7.v1(this.a).m1(fi7.E0(fi7Var.k));
            tLMethod_messages_editFactCheck2.msg_id = fi7Var.i1();
            tLMethod_messages_editFactCheck2.text = tL_textWithEntities;
            tLMethod_messages_editFactCheck = tLMethod_messages_editFactCheck2;
        }
        Context context = LaunchActivity.O1;
        if (context == null) {
            context = a.b;
        }
        ef efVar = new ef(3, null, context);
        efVar.r(320L);
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_messages_editFactCheck, new zl1(this, tL_textWithEntities, z, efVar, (byte) 6));
    }

    public final void c(Activity activity, h8c h8cVar, fi7 fi7Var) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        boolean z2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.Message message;
        e R = LaunchActivity.R();
        Activity X = cn.X(activity);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (R != null && (R.getFragmentView() instanceof i6b) && ((i6b) R.getFragmentView()).J() > cn.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        ef[] efVarArr = new ef[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        TextView[] textViewArr = new TextView[1];
        if (fi7Var != null && (message = fi7Var.k) != null && message.factcheck != null) {
            z2 = false;
        } else {
            z2 = true;
        }
        String M0 = xo6.M0(2131750775, null);
        ef efVar = alertDialog$Builder2.a;
        efVar.V = M0;
        int i2 = this.a;
        int f = pq7.v1(i2).r4.l3.f();
        final bg4 bg4Var = new bg4(activity, h8cVar, f, h8cVar);
        bg4Var.v0 = true;
        boolean z3 = z2;
        bg4Var.setOnEditorActionListener(new cg4(this, bg4Var, f, fi7Var, z3, efVarArr, view));
        x57.e0(i2).P(cn.H0(), true);
        bg4Var.setTextSize(1, 18.0f);
        n9c.X(bg4Var, l8c.d5, h8cVar);
        n9c.l(bg4Var, 34, l8c.Gi, h8cVar);
        bg4Var.setHintText(xo6.M0(2131750772, null));
        bg4Var.setFocusable(true);
        bg4Var.setInputType(147457);
        n9c.F(bg4Var, l8c.e6, l8c.f6, l8c.j7, h8cVar);
        bg4Var.setImeOptions(6);
        bg4Var.setBackgroundDrawable(null);
        bg4Var.setPadding(0, cn.M(6.0f), 0, cn.M(6.0f));
        TLRPC.TL_factCheck V0 = fi7Var.V0();
        if (V0 != null && (tL_textWithEntities = V0.text) != null) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(tL_textWithEntities.text);
            fi7.b(valueOf, V0.text.entities, false, true, false, false, 0);
            bg4Var.setText(valueOf);
        }
        bg4Var.addTextChangedListener(new dg4(f, bg4Var, textViewArr, V0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.addView(bg4Var, mgf.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.b();
        alertDialog$Builder2.n(linearLayout);
        efVar.a = cn.M(292.0f);
        alertDialog$Builder2.j(xo6.M0(2131751277, null), new sx1(this, bg4Var, f, fi7Var, z3));
        alertDialog$Builder2.g(xo6.M0(2131752532, "Cancel"), new hv3((byte) 24));
        if (z) {
            i = efVar;
            efVarArr[0] = efVar;
            efVar.setOnDismissListener(new i71(view, (byte) 1));
            i.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    bg4 bg4Var2 = bg4Var;
                    switch (b) {
                        case 0:
                            bg4Var2.requestFocus();
                            cn.I3(bg4Var2);
                            return;
                        default:
                            bg4Var2.requestFocus();
                            cn.I3(bg4Var2);
                            return;
                    }
                }
            });
            i.r(250L);
        } else {
            efVarArr[0] = efVar;
            efVar.setOnDismissListener(new n1(bg4Var, (byte) 21));
            efVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    bg4 bg4Var2 = bg4Var;
                    switch (b) {
                        case 0:
                            bg4Var2.requestFocus();
                            cn.I3(bg4Var2);
                            return;
                        default:
                            bg4Var2.requestFocus();
                            cn.I3(bg4Var2);
                            return;
                    }
                }
            });
            efVarArr[0].show();
        }
        ef efVar2 = efVarArr[0];
        efVar2.n0 = false;
        View d = efVar2.d(-1);
        if (d instanceof TextView) {
            textViewArr[0] = (TextView) d;
        }
        bg4Var.setSelection(bg4Var.getText().length());
    }
}
