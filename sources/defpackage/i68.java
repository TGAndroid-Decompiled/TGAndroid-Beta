package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public abstract class i68 {
    public static void a(final int i, final ric ricVar, final mv0 mv0Var, final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, final h68 h68Var, final lic licVar, final boolean z, final boolean z2, final g54 g54Var) {
        if (!g54Var.a) {
            final e S = LaunchActivity.S();
            if (S != null && S.getContext() != null) {
                final Activity parentActivity = S.getParentActivity();
                TLRPC.User f = ygc.h(i).f();
                if (parentActivity != null && f != null) {
                    final qd qdVar = new qd(3, null, S.getContext());
                    if (z2) {
                        qdVar.q(250L);
                    }
                    qic qicVar = new qic() {
                        @Override
                        public final void a(Object obj) {
                            TLMethod tLMethod = (TLMethod) obj;
                            final g54 g54Var2 = g54Var;
                            boolean z3 = g54Var2.a;
                            final qd qdVar2 = qdVar;
                            if (!z3 && tLMethod != null) {
                                final int i2 = i;
                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                qc qcVar = new qc((byte) 0);
                                final mv0 mv0Var2 = mv0Var;
                                final h68 h68Var2 = h68Var;
                                final lic licVar2 = licVar;
                                final ric ricVar2 = ricVar;
                                final Activity activity = parentActivity;
                                final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                                final e eVar = S;
                                final boolean z4 = z;
                                final boolean z5 = z2;
                                connectionsManager.sendRequestTyped(tLMethod, qcVar, new jic() {
                                    @Override
                                    public final void a(Object obj2, Object obj3) {
                                        TLObject tLObject = (TLObject) obj2;
                                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                                        qdVar2.dismiss();
                                        final g54 g54Var3 = g54Var2;
                                        if (g54Var3.a) {
                                            return;
                                        }
                                        final h68 h68Var3 = h68Var2;
                                        final lic licVar3 = licVar2;
                                        TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP3 = tL_inputCheckPasswordSRP2;
                                        if (tL_error != null) {
                                            boolean equals = "PASSWORD_MISSING".equals(tL_error.text);
                                            final int i3 = i2;
                                            final ric ricVar3 = ricVar2;
                                            final mv0 mv0Var3 = mv0Var2;
                                            final boolean z6 = z4;
                                            final boolean z7 = z5;
                                            if (!equals && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                                                if ("SRP_ID_INVALID".equals(tL_error.text)) {
                                                    ConnectionsManager.getInstance(i3).sendRequestTyped(new TL_account.getPassword(), new qc((byte) 0), new jic() {
                                                        @Override
                                                        public final void a(Object obj4, Object obj5) {
                                                            mv0 mv0Var4;
                                                            ric ricVar4;
                                                            int i4;
                                                            h68 h68Var4;
                                                            TL_account.Password password = (TL_account.Password) obj4;
                                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                                                            g54 g54Var4 = g54.this;
                                                            if (g54Var4.a) {
                                                                return;
                                                            }
                                                            if (tL_error2 == null) {
                                                                h68 h68Var5 = h68Var3;
                                                                int i5 = i3;
                                                                ric ricVar5 = ricVar3;
                                                                mv0 mv0Var5 = mv0Var3;
                                                                lic licVar4 = licVar3;
                                                                boolean z8 = z6;
                                                                boolean z9 = z7;
                                                                if (h68Var5 == null) {
                                                                    h68Var4 = new h68(g54Var4);
                                                                    h68Var4.setCurrentAccount(i5);
                                                                    mv0Var4 = mv0Var5;
                                                                    ricVar4 = ricVar5;
                                                                    i4 = i5;
                                                                    c68 c68Var = new c68(i4, ricVar4, mv0Var4, h68Var4, licVar4, z8, z9, g54Var4, (byte) 1);
                                                                    h68Var4.a0 = (byte) 1;
                                                                    h68Var4.c0 = c68Var;
                                                                    h68Var4.x0(new tv6(g54Var4, z8, h68Var4, (byte) 10));
                                                                } else {
                                                                    mv0Var4 = mv0Var5;
                                                                    ricVar4 = ricVar5;
                                                                    i4 = i5;
                                                                    h68Var4 = h68Var5;
                                                                }
                                                                h68Var4.J = password;
                                                                TwoStepVerificationActivity.f0(password);
                                                                i68.a(i4, ricVar4, mv0Var4, h68Var4.e0(), h68Var4, licVar4, z8, z9, g54Var4);
                                                                return;
                                                            }
                                                            g54Var4.f();
                                                        }
                                                    }, 8);
                                                    return;
                                                }
                                                g54Var3.b = true;
                                                if (h68Var3 != null) {
                                                    try {
                                                        h68Var3.t0();
                                                        h68Var3.finishFragment();
                                                    } finally {
                                                    }
                                                }
                                                licVar3.a(tLObject, tL_error, tL_inputCheckPasswordSRP3);
                                                return;
                                            }
                                            if (h68Var3 != null) {
                                                h68Var3.t0();
                                            }
                                            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i3);
                                            TL_account.getPassword getpassword = new TL_account.getPassword();
                                            qc qcVar2 = new qc((byte) 0);
                                            final Activity activity2 = activity;
                                            final e eVar2 = eVar;
                                            connectionsManager2.sendRequestTyped(getpassword, qcVar2, new jic() {
                                                @Override
                                                public final void a(Object obj4, Object obj5) {
                                                    int i4;
                                                    int i5;
                                                    int M;
                                                    int i6;
                                                    int i7;
                                                    int M2;
                                                    int i8;
                                                    int i9;
                                                    TL_account.Password password = (TL_account.Password) obj4;
                                                    TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                                                    g54 g54Var4 = g54.this;
                                                    if (g54Var4.a) {
                                                        return;
                                                    }
                                                    if (tL_error2 == null) {
                                                        h68 h68Var4 = new h68(g54Var4);
                                                        int i10 = i3;
                                                        h68Var4.setCurrentAccount(i10);
                                                        ric ricVar4 = ricVar3;
                                                        mv0 mv0Var4 = mv0Var3;
                                                        lic licVar4 = licVar3;
                                                        boolean z8 = z6;
                                                        c68 c68Var = new c68(i10, ricVar4, mv0Var4, h68Var4, licVar4, z8, z7, g54Var4, (byte) 0);
                                                        h68Var4.a0 = (byte) 1;
                                                        h68Var4.c0 = c68Var;
                                                        h68Var4.J = password;
                                                        h68Var4.K = false;
                                                        e S2 = LaunchActivity.S();
                                                        if (S2 != 0 && S2.getContext() != null) {
                                                            if (z8) {
                                                                ?? obj6 = new Object();
                                                                obj6.a = true;
                                                                S2.showAsSheet(h68Var4, obj6);
                                                                return;
                                                            }
                                                            S2.presentFragment(h68Var4);
                                                            return;
                                                        }
                                                        g54Var4.f();
                                                        return;
                                                    }
                                                    g54Var4.f();
                                                    Activity activity3 = activity2;
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity3);
                                                    String M0 = qf6.M0(2131751254, null);
                                                    qd qdVar3 = alertDialog$Builder.a;
                                                    qdVar3.S = M0;
                                                    LinearLayout linearLayout = new LinearLayout(activity3);
                                                    linearLayout.setPadding(pl.M(24.0f), pl.M(2.0f), pl.M(24.0f), 0);
                                                    linearLayout.setOrientation(1);
                                                    alertDialog$Builder.n(linearLayout);
                                                    TextView textView = new TextView(activity3);
                                                    int i11 = wtb.j5;
                                                    uub.X(textView, i11, null);
                                                    textView.setTextSize(1, 16.0f);
                                                    if (qf6.a0) {
                                                        i4 = 5;
                                                    } else {
                                                        i4 = 3;
                                                    }
                                                    textView.setGravity(i4 | 48);
                                                    textView.setText(pl.U2(qf6.M0(2131742406, null)));
                                                    linearLayout.addView(textView, sye.o(-1, -2));
                                                    LinearLayout linearLayout2 = new LinearLayout(activity3);
                                                    linearLayout2.setOrientation(0);
                                                    linearLayout.addView(linearLayout2, sye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                    ImageView imageView = new ImageView(activity3);
                                                    imageView.setImageResource(2131231630);
                                                    if (qf6.a0) {
                                                        i5 = pl.M(11.0f);
                                                    } else {
                                                        i5 = 0;
                                                    }
                                                    int M3 = pl.M(9.0f);
                                                    if (qf6.a0) {
                                                        M = 0;
                                                    } else {
                                                        M = pl.M(11.0f);
                                                    }
                                                    imageView.setPadding(i5, M3, M, 0);
                                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                                    uub.s(imageView, i11, null, mode);
                                                    TextView textView2 = new TextView(activity3);
                                                    uub.X(textView2, i11, null);
                                                    textView2.setTextSize(1, 16.0f);
                                                    if (qf6.a0) {
                                                        i6 = 5;
                                                    } else {
                                                        i6 = 3;
                                                    }
                                                    textView2.setGravity(i6 | 48);
                                                    textView2.setText(pl.U2(qf6.M0(2131751257, null)));
                                                    if (qf6.a0) {
                                                        linearLayout2.addView(textView2, sye.o(-1, -2));
                                                        linearLayout2.addView(imageView, sye.r(-2, -2, 5));
                                                    } else {
                                                        linearLayout2.addView(imageView, sye.o(-2, -2));
                                                        linearLayout2.addView(textView2, sye.o(-1, -2));
                                                    }
                                                    LinearLayout l = zt2.l(activity3, 0);
                                                    linearLayout.addView(l, sye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                    ImageView imageView2 = new ImageView(activity3);
                                                    imageView2.setImageResource(2131231630);
                                                    if (qf6.a0) {
                                                        i7 = pl.M(11.0f);
                                                    } else {
                                                        i7 = 0;
                                                    }
                                                    int M4 = pl.M(9.0f);
                                                    if (qf6.a0) {
                                                        M2 = 0;
                                                    } else {
                                                        M2 = pl.M(11.0f);
                                                    }
                                                    imageView2.setPadding(i7, M4, M2, 0);
                                                    uub.s(imageView2, i11, null, mode);
                                                    TextView textView3 = new TextView(activity3);
                                                    uub.X(textView3, i11, null);
                                                    textView3.setTextSize(1, 16.0f);
                                                    if (qf6.a0) {
                                                        i8 = 5;
                                                    } else {
                                                        i8 = 3;
                                                    }
                                                    textView3.setGravity(i8 | 48);
                                                    textView3.setText(pl.U2(qf6.M0(2131751256, null)));
                                                    if (qf6.a0) {
                                                        l.addView(textView3, sye.o(-1, -2));
                                                        l.addView(imageView2, sye.r(-2, -2, 5));
                                                    } else {
                                                        l.addView(imageView2, sye.o(-2, -2));
                                                        l.addView(textView3, sye.o(-1, -2));
                                                    }
                                                    boolean equals2 = "PASSWORD_MISSING".equals(tL_error.text);
                                                    e eVar3 = eVar2;
                                                    if (equals2) {
                                                        alertDialog$Builder.j(qf6.M0(2131751248, null), new h6(eVar3, (byte) 5));
                                                        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                                                    } else {
                                                        TextView textView4 = new TextView(activity3);
                                                        uub.X(textView4, i11, null);
                                                        textView4.setTextSize(1, 16.0f);
                                                        if (qf6.a0) {
                                                            i9 = 5;
                                                        } else {
                                                            i9 = 3;
                                                        }
                                                        ep9.p(textView4, i9 | 48, null, 2131751255);
                                                        linearLayout.addView(textView4, sye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                        alertDialog$Builder.g(qf6.M0(2131747545, null), null);
                                                    }
                                                    h68 h68Var5 = h68Var3;
                                                    if (h68Var5 != null) {
                                                        h68Var5.showDialog(qdVar3);
                                                    } else {
                                                        eVar3.showDialog(qdVar3);
                                                    }
                                                }
                                            }, 8);
                                            return;
                                        }
                                        g54Var3.b = true;
                                        if (h68Var3 != null) {
                                            try {
                                                h68Var3.t0();
                                                h68Var3.finishFragment();
                                            } finally {
                                            }
                                        }
                                        licVar3.a(tLObject, tL_error, tL_inputCheckPasswordSRP3);
                                    }
                                });
                                return;
                            }
                            qdVar2.dismiss();
                            g54Var2.f();
                        }
                    };
                    if (ricVar != null) {
                        qicVar.a((TLMethod) ricVar.a(tL_inputCheckPasswordSRP));
                        return;
                    } else if (mv0Var != null) {
                        mv0Var.a(tL_inputCheckPasswordSRP, qicVar);
                        return;
                    } else {
                        return;
                    }
                }
                g54Var.f();
                return;
            }
            g54Var.f();
        }
    }
}
