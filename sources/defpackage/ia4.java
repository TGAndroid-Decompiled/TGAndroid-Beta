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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ia4 {
    public static volatile ia4[] g = new ia4[4];
    public static final Object[] h = new Object[4];
    public static bf i;
    public final int a;
    public final LongSparseArray b = new LongSparseArray();
    public final LongSparseArray c = new LongSparseArray();
    public final ArrayList d = new ArrayList();
    public final xx3 e = new xx3(this, (byte) 16);
    public boolean f;

    static {
        for (int i2 = 0; i2 < 4; i2++) {
            h[i2] = new Object();
        }
    }

    public ia4(int i2) {
        this.a = i2;
    }

    public static ia4 b(int i2) {
        ia4 ia4Var;
        ia4 ia4Var2 = g[i2];
        if (ia4Var2 == null) {
            synchronized (h[i2]) {
                ia4Var = g[i2];
                if (ia4Var == null) {
                    ia4[] ia4VarArr = g;
                    ia4 ia4Var3 = new ia4(i2);
                    ia4VarArr[i2] = ia4Var3;
                    ia4Var = ia4Var3;
                }
            }
            return ia4Var;
        }
        return ia4Var2;
    }

    public final void a(z77 z77Var, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        TLMethod<?> tLMethod;
        if (TextUtils.isEmpty(tL_textWithEntities.text)) {
            if (z) {
                return;
            }
            ?? tLMethod2 = new TLMethod();
            tLMethod2.peer = gg7.w1(this.a).n1(z77.E0(z77Var.k));
            tLMethod2.msg_id = z77Var.j1();
            tLMethod = tLMethod2;
        } else {
            ?? tLMethod3 = new TLMethod();
            tLMethod3.peer = gg7.w1(this.a).n1(z77.E0(z77Var.k));
            tLMethod3.msg_id = z77Var.j1();
            tLMethod3.text = tL_textWithEntities;
            tLMethod = tLMethod3;
        }
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        bf bfVar = new bf(3, null, context);
        bfVar.r(320L);
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new tj1(this, tL_textWithEntities, z, bfVar, (byte) 6));
    }

    public final void c(Activity activity, wue wueVar, z77 z77Var) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        boolean z2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        fac facVar;
        e R = LaunchActivity.R();
        Activity X = pm.X(activity);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (R != null && (R.getFragmentView() instanceof cqa) && ((cqa) R.getFragmentView()).J() > pm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        bf[] bfVarArr = new bf[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, wueVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, wueVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        TextView[] textViewArr = new TextView[1];
        if (z77Var != null && (facVar = z77Var.k) != null && facVar.factcheck != null) {
            z2 = false;
        } else {
            z2 = true;
        }
        String M0 = rf6.M0(2131750775, null);
        bf bfVar = alertDialog$Builder2.a;
        bfVar.V = M0;
        int i2 = this.a;
        int f = gg7.w1(i2).r4.o3.f();
        final ea4 ea4Var = new ea4(activity, wueVar, f, wueVar);
        ea4Var.v0 = true;
        boolean z3 = z2;
        ea4Var.setOnEditorActionListener(new fa4(this, ea4Var, f, z77Var, z3, bfVarArr, view));
        cw6.e0(i2).P(pm.H0(), true);
        ea4Var.setTextSize(1, 18.0f);
        bwe.X(ea4Var, ave.d5, wueVar);
        bwe.l(ea4Var, 34, ave.Gi, wueVar);
        ea4Var.setHintText(rf6.M0(2131750772, null));
        ea4Var.setFocusable(true);
        ea4Var.setInputType(147457);
        bwe.F(ea4Var, ave.e6, ave.f6, ave.j7, wueVar);
        ea4Var.setImeOptions(6);
        ea4Var.setBackgroundDrawable(null);
        ea4Var.setPadding(0, pm.M(6.0f), 0, pm.M(6.0f));
        uxb V0 = z77Var.V0();
        if (V0 != null && (tL_textWithEntities = V0.text) != null) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(tL_textWithEntities.text);
            z77.b(valueOf, V0.text.entities, false, true, false, false, 0);
            ea4Var.setText(valueOf);
        }
        ea4Var.addTextChangedListener(new ga4(f, ea4Var, textViewArr, V0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.addView(ea4Var, g2i.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.b();
        alertDialog$Builder2.n(linearLayout);
        bfVar.a = pm.M(292.0f);
        alertDialog$Builder2.j(rf6.M0(2131751277, null), new su1(this, ea4Var, f, z77Var, z3));
        alertDialog$Builder2.g(rf6.M0(2131752532, "Cancel"), new lq3((byte) 24));
        if (z) {
            i = bfVar;
            bfVarArr[0] = bfVar;
            bfVar.setOnDismissListener(new o51(view, (byte) 1));
            i.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    ea4 ea4Var2 = ea4Var;
                    switch (b) {
                        case 0:
                            ea4Var2.requestFocus();
                            pm.J3(ea4Var2);
                            return;
                        default:
                            ea4Var2.requestFocus();
                            pm.J3(ea4Var2);
                            return;
                    }
                }
            });
            i.r(250L);
        } else {
            bfVarArr[0] = bfVar;
            bfVar.setOnDismissListener(new n1(ea4Var, (byte) 21));
            bfVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    ea4 ea4Var2 = ea4Var;
                    switch (b) {
                        case 0:
                            ea4Var2.requestFocus();
                            pm.J3(ea4Var2);
                            return;
                        default:
                            ea4Var2.requestFocus();
                            pm.J3(ea4Var2);
                            return;
                    }
                }
            });
            bfVarArr[0].show();
        }
        bf bfVar2 = bfVarArr[0];
        bfVar2.n0 = false;
        View d = bfVar2.d(-1);
        if (d instanceof TextView) {
            textViewArr[0] = (TextView) d;
        }
        ea4Var.setSelection(ea4Var.getText().length());
    }
}
