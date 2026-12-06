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
public final class ua4 {
    public static volatile ua4[] g = new ua4[4];
    public static final Object[] h = new Object[4];
    public static wd i;
    public final int a;
    public final LongSparseArray b = new LongSparseArray();
    public final LongSparseArray c = new LongSparseArray();
    public final ArrayList d = new ArrayList();
    public final dy3 e = new dy3(this, (byte) 14);
    public boolean f;

    static {
        for (int i2 = 0; i2 < 4; i2++) {
            h[i2] = new Object();
        }
    }

    public ua4(int i2) {
        this.a = i2;
    }

    public static ua4 b(int i2) {
        ua4 ua4Var;
        ua4 ua4Var2 = g[i2];
        if (ua4Var2 == null) {
            synchronized (h[i2]) {
                ua4Var = g[i2];
                if (ua4Var == null) {
                    ua4[] ua4VarArr = g;
                    ua4 ua4Var3 = new ua4(i2);
                    ua4VarArr[i2] = ua4Var3;
                    ua4Var = ua4Var3;
                }
            }
            return ua4Var;
        }
        return ua4Var2;
    }

    public final void a(k97 k97Var, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        TLRPC.TL_editFactCheck tL_editFactCheck;
        if (TextUtils.isEmpty(tL_textWithEntities.text)) {
            if (z) {
                return;
            }
            TLRPC.TL_deleteFactCheck tL_deleteFactCheck = new TLRPC.TL_deleteFactCheck();
            tL_deleteFactCheck.peer = qh7.s1(this.a).j1(k97.B0(k97Var.k));
            tL_deleteFactCheck.msg_id = k97Var.f1();
            tL_editFactCheck = tL_deleteFactCheck;
        } else {
            TLRPC.TL_editFactCheck tL_editFactCheck2 = new TLRPC.TL_editFactCheck();
            tL_editFactCheck2.peer = qh7.s1(this.a).j1(k97.B0(k97Var.k));
            tL_editFactCheck2.msg_id = k97Var.f1();
            tL_editFactCheck2.text = tL_textWithEntities;
            tL_editFactCheck = tL_editFactCheck2;
        }
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        wd wdVar = new wd(3, null, context);
        wdVar.t(320L);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_editFactCheck, new zj1(this, tL_textWithEntities, z, wdVar, (byte) 6));
    }

    public final void c(Activity activity, nvb nvbVar, k97 k97Var) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        boolean z2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.Message message;
        e Q = LaunchActivity.Q();
        Activity X = ul.X(activity);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (Q != null && (Q.getFragmentView() instanceof kua) && ((kua) Q.getFragmentView()).J() > ul.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        wd[] wdVarArr = new wd[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        TextView[] textViewArr = new TextView[1];
        if (k97Var != null && (message = k97Var.k) != null && message.factcheck != null) {
            z2 = false;
        } else {
            z2 = true;
        }
        String M0 = fg6.M0(2131750810, null);
        wd wdVar = alertDialog$Builder2.a;
        wdVar.S = M0;
        int i2 = this.a;
        int f = qh7.s1(i2).n4.h3.f();
        final qa4 qa4Var = new qa4(activity, nvbVar, f, nvbVar);
        qa4Var.s0 = true;
        boolean z3 = z2;
        qa4Var.setOnEditorActionListener(new ra4(this, qa4Var, f, k97Var, z3, wdVarArr, view));
        yw6.d0(i2).O(ul.G0(), true);
        qa4Var.setTextSize(1, 18.0f);
        qwb.X(qa4Var, svb.j5, nvbVar);
        qwb.l(qa4Var, 34, svb.Mi, nvbVar);
        qa4Var.setHintText(fg6.M0(2131750807, null));
        qa4Var.setFocusable(true);
        qa4Var.setInputType(147457);
        qwb.F(qa4Var, svb.k6, svb.l6, svb.p7, nvbVar);
        qa4Var.setImeOptions(6);
        qa4Var.setBackgroundDrawable(null);
        qa4Var.setPadding(0, ul.M(6.0f), 0, ul.M(6.0f));
        TLRPC.TL_factCheck S0 = k97Var.S0();
        if (S0 != null && (tL_textWithEntities = S0.text) != null) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(tL_textWithEntities.text);
            k97.b(valueOf, S0.text.entities, false, true, false, false, 0);
            qa4Var.setText(valueOf);
        }
        qa4Var.addTextChangedListener(new sa4(f, qa4Var, textViewArr, S0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.addView(qa4Var, n0f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.b();
        alertDialog$Builder2.n(linearLayout);
        wdVar.a = ul.M(292.0f);
        alertDialog$Builder2.j(fg6.M0(2131751312, null), new aw1(this, qa4Var, f, k97Var, z3));
        alertDialog$Builder2.g(fg6.M0(2131752563, "Cancel"), new du3((byte) 20));
        if (z) {
            i = wdVar;
            wdVarArr[0] = wdVar;
            wdVar.setOnDismissListener(new m51(view, (byte) 1));
            i.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    qa4 qa4Var2 = qa4Var;
                    switch (b) {
                        case 0:
                            qa4Var2.requestFocus();
                            ul.G3(qa4Var2);
                            return;
                        default:
                            qa4Var2.requestFocus();
                            ul.G3(qa4Var2);
                            return;
                    }
                }
            });
            i.t(250L);
        } else {
            wdVarArr[0] = wdVar;
            wdVar.setOnDismissListener(new o1(qa4Var, (byte) 21));
            wdVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    qa4 qa4Var2 = qa4Var;
                    switch (b) {
                        case 0:
                            qa4Var2.requestFocus();
                            ul.G3(qa4Var2);
                            return;
                        default:
                            qa4Var2.requestFocus();
                            ul.G3(qa4Var2);
                            return;
                    }
                }
            });
            wdVarArr[0].show();
        }
        wd wdVar2 = wdVarArr[0];
        wdVar2.k0 = false;
        View f2 = wdVar2.f(-1);
        if (f2 instanceof TextView) {
            textViewArr[0] = (TextView) f2;
        }
        qa4Var.setSelection(qa4Var.getText().length());
    }
}
