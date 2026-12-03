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
public abstract class h68 {
    public static void a(final int i, final qic qicVar, final lv0 lv0Var, final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, final g68 g68Var, final kic kicVar, final boolean z, final boolean z2, final f54 f54Var) {
        if (!f54Var.a) {
            final e S = LaunchActivity.S();
            if (S != null && S.getContext() != null) {
                final Activity parentActivity = S.getParentActivity();
                TLRPC.User f = xgc.h(i).f();
                if (parentActivity != null && f != null) {
                    final pd pdVar = new pd(3, null, S.getContext());
                    if (z2) {
                        pdVar.q(250L);
                    }
                    pic picVar = new pic() {
                        @Override
                        public final void a(Object obj) {
                            TLMethod tLMethod = (TLMethod) obj;
                            final f54 f54Var2 = f54Var;
                            boolean z3 = f54Var2.a;
                            final pd pdVar2 = pdVar;
                            if (!z3 && tLMethod != null) {
                                final int i2 = i;
                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                pc pcVar = new pc((byte) 0);
                                final lv0 lv0Var2 = lv0Var;
                                final g68 g68Var2 = g68Var;
                                final kic kicVar2 = kicVar;
                                final qic qicVar2 = qicVar;
                                final Activity activity = parentActivity;
                                final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                                final e eVar = S;
                                final boolean z4 = z;
                                final boolean z5 = z2;
                                connectionsManager.sendRequestTyped(tLMethod, pcVar, new iic() {
                                    @Override
                                    public final void a(Object obj2, Object obj3) {
                                        TLObject tLObject = (TLObject) obj2;
                                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                                        pdVar2.dismiss();
                                        final f54 f54Var3 = f54Var2;
                                        if (f54Var3.a) {
                                            return;
                                        }
                                        final g68 g68Var3 = g68Var2;
                                        final kic kicVar3 = kicVar2;
                                        TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP3 = tL_inputCheckPasswordSRP2;
                                        if (tL_error != null) {
                                            boolean equals = "PASSWORD_MISSING".equals(tL_error.text);
                                            final int i3 = i2;
                                            final qic qicVar3 = qicVar2;
                                            final lv0 lv0Var3 = lv0Var2;
                                            final boolean z6 = z4;
                                            final boolean z7 = z5;
                                            if (!equals && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                                                if ("SRP_ID_INVALID".equals(tL_error.text)) {
                                                    ConnectionsManager.getInstance(i3).sendRequestTyped(new TL_account.getPassword(), new pc((byte) 0), new iic() {
                                                        @Override
                                                        public final void a(Object obj4, Object obj5) {
                                                            lv0 lv0Var4;
                                                            qic qicVar4;
                                                            int i4;
                                                            g68 g68Var4;
                                                            TL_account.Password password = (TL_account.Password) obj4;
                                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                                                            f54 f54Var4 = f54.this;
                                                            if (f54Var4.a) {
                                                                return;
                                                            }
                                                            if (tL_error2 == null) {
                                                                g68 g68Var5 = g68Var3;
                                                                int i5 = i3;
                                                                qic qicVar5 = qicVar3;
                                                                lv0 lv0Var5 = lv0Var3;
                                                                kic kicVar4 = kicVar3;
                                                                boolean z8 = z6;
                                                                boolean z9 = z7;
                                                                if (g68Var5 == null) {
                                                                    g68Var4 = new g68(f54Var4);
                                                                    g68Var4.setCurrentAccount(i5);
                                                                    lv0Var4 = lv0Var5;
                                                                    qicVar4 = qicVar5;
                                                                    i4 = i5;
                                                                    b68 b68Var = new b68(i4, qicVar4, lv0Var4, g68Var4, kicVar4, z8, z9, f54Var4, (byte) 1);
                                                                    g68Var4.a0 = (byte) 1;
                                                                    g68Var4.c0 = b68Var;
                                                                    g68Var4.x0(new rv6(f54Var4, z8, g68Var4, (byte) 10));
                                                                } else {
                                                                    lv0Var4 = lv0Var5;
                                                                    qicVar4 = qicVar5;
                                                                    i4 = i5;
                                                                    g68Var4 = g68Var5;
                                                                }
                                                                g68Var4.J = password;
                                                                TwoStepVerificationActivity.f0(password);
                                                                h68.a(i4, qicVar4, lv0Var4, g68Var4.e0(), g68Var4, kicVar4, z8, z9, f54Var4);
                                                                return;
                                                            }
                                                            f54Var4.f();
                                                        }
                                                    }, 8);
                                                    return;
                                                }
                                                f54Var3.b = true;
                                                if (g68Var3 != null) {
                                                    try {
                                                        g68Var3.t0();
                                                        g68Var3.finishFragment();
                                                    } finally {
                                                    }
                                                }
                                                kicVar3.a(tLObject, tL_error, tL_inputCheckPasswordSRP3);
                                                return;
                                            }
                                            if (g68Var3 != null) {
                                                g68Var3.t0();
                                            }
                                            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i3);
                                            TL_account.getPassword getpassword = new TL_account.getPassword();
                                            pc pcVar2 = new pc((byte) 0);
                                            final Activity activity2 = activity;
                                            final e eVar2 = eVar;
                                            connectionsManager2.sendRequestTyped(getpassword, pcVar2, new iic() {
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
                                                    f54 f54Var4 = f54.this;
                                                    if (f54Var4.a) {
                                                        return;
                                                    }
                                                    if (tL_error2 == null) {
                                                        g68 g68Var4 = new g68(f54Var4);
                                                        int i10 = i3;
                                                        g68Var4.setCurrentAccount(i10);
                                                        qic qicVar4 = qicVar3;
                                                        lv0 lv0Var4 = lv0Var3;
                                                        kic kicVar4 = kicVar3;
                                                        boolean z8 = z6;
                                                        b68 b68Var = new b68(i10, qicVar4, lv0Var4, g68Var4, kicVar4, z8, z7, f54Var4, (byte) 0);
                                                        g68Var4.a0 = (byte) 1;
                                                        g68Var4.c0 = b68Var;
                                                        g68Var4.J = password;
                                                        g68Var4.K = false;
                                                        e S2 = LaunchActivity.S();
                                                        if (S2 != 0 && S2.getContext() != null) {
                                                            if (z8) {
                                                                ?? obj6 = new Object();
                                                                obj6.a = true;
                                                                S2.showAsSheet(g68Var4, obj6);
                                                                return;
                                                            }
                                                            S2.presentFragment(g68Var4);
                                                            return;
                                                        }
                                                        f54Var4.f();
                                                        return;
                                                    }
                                                    f54Var4.f();
                                                    Activity activity3 = activity2;
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity3);
                                                    String M0 = of6.M0(2131751254, null);
                                                    pd pdVar3 = alertDialog$Builder.a;
                                                    pdVar3.S = M0;
                                                    LinearLayout linearLayout = new LinearLayout(activity3);
                                                    linearLayout.setPadding(ol.M(24.0f), ol.M(2.0f), ol.M(24.0f), 0);
                                                    linearLayout.setOrientation(1);
                                                    alertDialog$Builder.n(linearLayout);
                                                    TextView textView = new TextView(activity3);
                                                    int i11 = wtb.j5;
                                                    uub.X(textView, i11, null);
                                                    textView.setTextSize(1, 16.0f);
                                                    if (of6.a0) {
                                                        i4 = 5;
                                                    } else {
                                                        i4 = 3;
                                                    }
                                                    textView.setGravity(i4 | 48);
                                                    textView.setText(ol.T2(of6.M0(2131742408, null)));
                                                    linearLayout.addView(textView, sye.o(-1, -2));
                                                    LinearLayout linearLayout2 = new LinearLayout(activity3);
                                                    linearLayout2.setOrientation(0);
                                                    linearLayout.addView(linearLayout2, sye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                    ImageView imageView = new ImageView(activity3);
                                                    imageView.setImageResource(2131231630);
                                                    if (of6.a0) {
                                                        i5 = ol.M(11.0f);
                                                    } else {
                                                        i5 = 0;
                                                    }
                                                    int M3 = ol.M(9.0f);
                                                    if (of6.a0) {
                                                        M = 0;
                                                    } else {
                                                        M = ol.M(11.0f);
                                                    }
                                                    imageView.setPadding(i5, M3, M, 0);
                                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                                    uub.s(imageView, i11, null, mode);
                                                    TextView textView2 = new TextView(activity3);
                                                    uub.X(textView2, i11, null);
                                                    textView2.setTextSize(1, 16.0f);
                                                    if (of6.a0) {
                                                        i6 = 5;
                                                    } else {
                                                        i6 = 3;
                                                    }
                                                    textView2.setGravity(i6 | 48);
                                                    textView2.setText(ol.T2(of6.M0(2131751257, null)));
                                                    if (of6.a0) {
                                                        linearLayout2.addView(textView2, sye.o(-1, -2));
                                                        linearLayout2.addView(imageView, sye.r(-2, -2, 5));
                                                    } else {
                                                        linearLayout2.addView(imageView, sye.o(-2, -2));
                                                        linearLayout2.addView(textView2, sye.o(-1, -2));
                                                    }
                                                    LinearLayout m = wt2.m(activity3, 0);
                                                    linearLayout.addView(m, sye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                    ImageView imageView2 = new ImageView(activity3);
                                                    imageView2.setImageResource(2131231630);
                                                    if (of6.a0) {
                                                        i7 = ol.M(11.0f);
                                                    } else {
                                                        i7 = 0;
                                                    }
                                                    int M4 = ol.M(9.0f);
                                                    if (of6.a0) {
                                                        M2 = 0;
                                                    } else {
                                                        M2 = ol.M(11.0f);
                                                    }
                                                    imageView2.setPadding(i7, M4, M2, 0);
                                                    uub.s(imageView2, i11, null, mode);
                                                    TextView textView3 = new TextView(activity3);
                                                    uub.X(textView3, i11, null);
                                                    textView3.setTextSize(1, 16.0f);
                                                    if (of6.a0) {
                                                        i8 = 5;
                                                    } else {
                                                        i8 = 3;
                                                    }
                                                    textView3.setGravity(i8 | 48);
                                                    textView3.setText(ol.T2(of6.M0(2131751256, null)));
                                                    if (of6.a0) {
                                                        m.addView(textView3, sye.o(-1, -2));
                                                        m.addView(imageView2, sye.r(-2, -2, 5));
                                                    } else {
                                                        m.addView(imageView2, sye.o(-2, -2));
                                                        m.addView(textView3, sye.o(-1, -2));
                                                    }
                                                    boolean equals2 = "PASSWORD_MISSING".equals(tL_error.text);
                                                    e eVar3 = eVar2;
                                                    if (equals2) {
                                                        alertDialog$Builder.j(of6.M0(2131751248, null), new h6(eVar3, (byte) 5));
                                                        alertDialog$Builder.g(of6.M0(2131752562, null), null);
                                                    } else {
                                                        TextView textView4 = new TextView(activity3);
                                                        uub.X(textView4, i11, null);
                                                        textView4.setTextSize(1, 16.0f);
                                                        if (of6.a0) {
                                                            i9 = 5;
                                                        } else {
                                                            i9 = 3;
                                                        }
                                                        cn9.q(textView4, i9 | 48, null, 2131751255);
                                                        linearLayout.addView(textView4, sye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                        alertDialog$Builder.g(of6.M0(2131747545, null), null);
                                                    }
                                                    g68 g68Var5 = g68Var3;
                                                    if (g68Var5 != null) {
                                                        g68Var5.showDialog(pdVar3);
                                                    } else {
                                                        eVar3.showDialog(pdVar3);
                                                    }
                                                }
                                            }, 8);
                                            return;
                                        }
                                        f54Var3.b = true;
                                        if (g68Var3 != null) {
                                            try {
                                                g68Var3.t0();
                                                g68Var3.finishFragment();
                                            } finally {
                                            }
                                        }
                                        kicVar3.a(tLObject, tL_error, tL_inputCheckPasswordSRP3);
                                    }
                                });
                                return;
                            }
                            pdVar2.dismiss();
                            f54Var2.f();
                        }
                    };
                    if (qicVar != null) {
                        picVar.a((TLMethod) qicVar.a(tL_inputCheckPasswordSRP));
                        return;
                    } else if (lv0Var != null) {
                        lv0Var.a(tL_inputCheckPasswordSRP, picVar);
                        return;
                    } else {
                        return;
                    }
                }
                f54Var.f();
                return;
            }
            f54Var.f();
        }
    }
}
