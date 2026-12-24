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
public final class lb4 {
    public static volatile lb4[] g = new lb4[4];
    public static final Object[] h = new Object[4];
    public static de i;
    public final int a;
    public final LongSparseArray b = new LongSparseArray();
    public final LongSparseArray c = new LongSparseArray();
    public final ArrayList d = new ArrayList();
    public final nz3 e = new nz3(this, (byte) 12);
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

    public final void a(fc7 fc7Var, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        TLMethod_messages_editFactCheck tLMethod_messages_editFactCheck;
        if (TextUtils.isEmpty(tL_textWithEntities.text)) {
            if (z) {
                return;
            }
            TLMethod_messages_deleteFactCheck tLMethod_messages_deleteFactCheck = new TLMethod_messages_deleteFactCheck();
            tLMethod_messages_deleteFactCheck.peer = pk7.u1(this.a).l1(fc7.E0(fc7Var.k));
            tLMethod_messages_deleteFactCheck.msg_id = fc7Var.i1();
            tLMethod_messages_editFactCheck = tLMethod_messages_deleteFactCheck;
        } else {
            TLMethod_messages_editFactCheck tLMethod_messages_editFactCheck2 = new TLMethod_messages_editFactCheck();
            tLMethod_messages_editFactCheck2.peer = pk7.u1(this.a).l1(fc7.E0(fc7Var.k));
            tLMethod_messages_editFactCheck2.msg_id = fc7Var.i1();
            tLMethod_messages_editFactCheck2.text = tL_textWithEntities;
            tLMethod_messages_editFactCheck = tLMethod_messages_editFactCheck2;
        }
        Context context = LaunchActivity.L1;
        if (context == null) {
            context = a.b;
        }
        de deVar = new de(3, null, context);
        deVar.r(320L);
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_messages_editFactCheck, new bk1(this, tL_textWithEntities, z, deVar, (byte) 6));
    }

    public final void c(Activity activity, k0c k0cVar, fc7 fc7Var) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        boolean z2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.Message message;
        e R = LaunchActivity.R();
        Activity X = bm.X(activity);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (R != null && (R.getFragmentView() instanceof oya) && ((oya) R.getFragmentView()).J() > bm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        de[] deVarArr = new de[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        TextView[] textViewArr = new TextView[1];
        if (fc7Var != null && (message = fc7Var.k) != null && message.factcheck != null) {
            z2 = false;
        } else {
            z2 = true;
        }
        String M0 = wi6.M0(2131750808, null);
        de deVar = alertDialog$Builder2.a;
        deVar.S = M0;
        int i2 = this.a;
        int f = pk7.u1(i2).n4.l3.f();
        final hb4 hb4Var = new hb4(activity, k0cVar, f, k0cVar);
        hb4Var.s0 = true;
        boolean z3 = z2;
        hb4Var.setOnEditorActionListener(new ib4(this, hb4Var, f, fc7Var, z3, deVarArr, view));
        uz6.e0(i2).P(bm.H0(), true);
        hb4Var.setTextSize(1, 18.0f);
        r1c.X(hb4Var, p0c.d5, k0cVar);
        r1c.l(hb4Var, 34, p0c.Gi, k0cVar);
        hb4Var.setHintText(wi6.M0(2131750805, null));
        hb4Var.setFocusable(true);
        hb4Var.setInputType(147457);
        r1c.F(hb4Var, p0c.e6, p0c.f6, p0c.j7, k0cVar);
        hb4Var.setImeOptions(6);
        hb4Var.setBackgroundDrawable(null);
        hb4Var.setPadding(0, bm.M(6.0f), 0, bm.M(6.0f));
        TLRPC.TL_factCheck V0 = fc7Var.V0();
        if (V0 != null && (tL_textWithEntities = V0.text) != null) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(tL_textWithEntities.text);
            fc7.b(valueOf, V0.text.entities, false, true, false, false, 0);
            hb4Var.setText(valueOf);
        }
        hb4Var.addTextChangedListener(new jb4(f, hb4Var, textViewArr, V0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.addView(hb4Var, n6f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.b();
        alertDialog$Builder2.n(linearLayout);
        deVar.a = bm.M(292.0f);
        alertDialog$Builder2.j(wi6.M0(2131751310, null), new tv1(this, hb4Var, f, fc7Var, z3));
        alertDialog$Builder2.g(wi6.M0(2131752564, "Cancel"), new xu3((byte) 19));
        if (z) {
            i = deVar;
            deVarArr[0] = deVar;
            deVar.setOnDismissListener(new o51(view, (byte) 1));
            i.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    hb4 hb4Var2 = hb4Var;
                    switch (b) {
                        case 0:
                            hb4Var2.requestFocus();
                            bm.I3(hb4Var2);
                            return;
                        default:
                            hb4Var2.requestFocus();
                            bm.I3(hb4Var2);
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
                            bm.I3(hb4Var2);
                            return;
                        default:
                            hb4Var2.requestFocus();
                            bm.I3(hb4Var2);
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
