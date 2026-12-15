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
public abstract class v98 {
    public static void a(final int i, final rmc rmcVar, final wv0 wv0Var, final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, final u98 u98Var, final lmc lmcVar, final boolean z, final boolean z2, final a64 a64Var) {
        if (!a64Var.a) {
            final e S = LaunchActivity.S();
            if (S != null && S.getContext() != null) {
                final Activity parentActivity = S.getParentActivity();
                TLRPC.User f = wkc.h(i).f();
                if (parentActivity != null && f != null) {
                    final de deVar = new de(3, null, S.getContext());
                    if (z2) {
                        deVar.r(250L);
                    }
                    qmc qmcVar = new qmc() {
                        @Override
                        public final void a(Object obj) {
                            TLMethod tLMethod = (TLMethod) obj;
                            final a64 a64Var2 = a64Var;
                            boolean z3 = a64Var2.a;
                            final de deVar2 = deVar;
                            if (!z3 && tLMethod != null) {
                                final int i2 = i;
                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                tc tcVar = new tc((byte) 0);
                                final wv0 wv0Var2 = wv0Var;
                                final u98 u98Var2 = u98Var;
                                final lmc lmcVar2 = lmcVar;
                                final rmc rmcVar2 = rmcVar;
                                final Activity activity = parentActivity;
                                final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                                final e eVar = S;
                                final boolean z4 = z;
                                final boolean z5 = z2;
                                connectionsManager.sendRequestTyped(tLMethod, tcVar, new jmc() {
                                    @Override
                                    public final void a(Object obj2, Object obj3) {
                                        TLObject tLObject = (TLObject) obj2;
                                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                                        deVar2.dismiss();
                                        final a64 a64Var3 = a64Var2;
                                        if (a64Var3.a) {
                                            return;
                                        }
                                        final u98 u98Var3 = u98Var2;
                                        final lmc lmcVar3 = lmcVar2;
                                        TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP3 = tL_inputCheckPasswordSRP2;
                                        if (tL_error != null) {
                                            boolean equals = "PASSWORD_MISSING".equals(tL_error.text);
                                            final int i3 = i2;
                                            final rmc rmcVar3 = rmcVar2;
                                            final wv0 wv0Var3 = wv0Var2;
                                            final boolean z6 = z4;
                                            final boolean z7 = z5;
                                            if (!equals && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                                                if ("SRP_ID_INVALID".equals(tL_error.text)) {
                                                    ConnectionsManager.getInstance(i3).sendRequestTyped(new TL_account.getPassword(), new tc((byte) 0), new jmc() {
                                                        @Override
                                                        public final void a(Object obj4, Object obj5) {
                                                            wv0 wv0Var4;
                                                            rmc rmcVar4;
                                                            int i4;
                                                            u98 u98Var4;
                                                            TL_account.Password password = (TL_account.Password) obj4;
                                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                                                            a64 a64Var4 = a64.this;
                                                            if (a64Var4.a) {
                                                                return;
                                                            }
                                                            if (tL_error2 == null) {
                                                                u98 u98Var5 = u98Var3;
                                                                int i5 = i3;
                                                                rmc rmcVar5 = rmcVar3;
                                                                wv0 wv0Var5 = wv0Var3;
                                                                lmc lmcVar4 = lmcVar3;
                                                                boolean z8 = z6;
                                                                boolean z9 = z7;
                                                                if (u98Var5 == null) {
                                                                    u98Var4 = new u98(a64Var4);
                                                                    u98Var4.setCurrentAccount(i5);
                                                                    wv0Var4 = wv0Var5;
                                                                    rmcVar4 = rmcVar5;
                                                                    i4 = i5;
                                                                    p98 p98Var = new p98(i4, rmcVar4, wv0Var4, u98Var4, lmcVar4, z8, z9, a64Var4, (byte) 1);
                                                                    u98Var4.Z = (byte) 1;
                                                                    u98Var4.b0 = p98Var;
                                                                    u98Var4.y0(new ey6(a64Var4, z8, u98Var4, (byte) 10));
                                                                } else {
                                                                    wv0Var4 = wv0Var5;
                                                                    rmcVar4 = rmcVar5;
                                                                    i4 = i5;
                                                                    u98Var4 = u98Var5;
                                                                }
                                                                u98Var4.E = password;
                                                                TwoStepVerificationActivity.g0(password);
                                                                v98.a(i4, rmcVar4, wv0Var4, u98Var4.f0(), u98Var4, lmcVar4, z8, z9, a64Var4);
                                                                return;
                                                            }
                                                            a64Var4.f();
                                                        }
                                                    }, 8);
                                                    return;
                                                }
                                                a64Var3.b = true;
                                                if (u98Var3 != null) {
                                                    try {
                                                        u98Var3.u0();
                                                        u98Var3.finishFragment();
                                                    } finally {
                                                    }
                                                }
                                                lmcVar3.a(tLObject, tL_error, tL_inputCheckPasswordSRP3);
                                                return;
                                            }
                                            if (u98Var3 != null) {
                                                u98Var3.u0();
                                            }
                                            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i3);
                                            TL_account.getPassword getpassword = new TL_account.getPassword();
                                            tc tcVar2 = new tc((byte) 0);
                                            final Activity activity2 = activity;
                                            final e eVar2 = eVar;
                                            connectionsManager2.sendRequestTyped(getpassword, tcVar2, new jmc() {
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
                                                    a64 a64Var4 = a64.this;
                                                    if (a64Var4.a) {
                                                        return;
                                                    }
                                                    if (tL_error2 == null) {
                                                        u98 u98Var4 = new u98(a64Var4);
                                                        int i10 = i3;
                                                        u98Var4.setCurrentAccount(i10);
                                                        rmc rmcVar4 = rmcVar3;
                                                        wv0 wv0Var4 = wv0Var3;
                                                        lmc lmcVar4 = lmcVar3;
                                                        boolean z8 = z6;
                                                        p98 p98Var = new p98(i10, rmcVar4, wv0Var4, u98Var4, lmcVar4, z8, z7, a64Var4, (byte) 0);
                                                        u98Var4.Z = (byte) 1;
                                                        u98Var4.b0 = p98Var;
                                                        u98Var4.E = password;
                                                        u98Var4.F = false;
                                                        e S2 = LaunchActivity.S();
                                                        if (S2 != 0 && S2.getContext() != null) {
                                                            if (z8) {
                                                                ?? obj6 = new Object();
                                                                obj6.a = true;
                                                                S2.showAsSheet(u98Var4, obj6);
                                                                return;
                                                            }
                                                            S2.presentFragment(u98Var4);
                                                            return;
                                                        }
                                                        a64Var4.f();
                                                        return;
                                                    }
                                                    a64Var4.f();
                                                    Activity activity3 = activity2;
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity3);
                                                    String M0 = fi6.M0(2131751256, null);
                                                    de deVar3 = alertDialog$Builder.a;
                                                    deVar3.S = M0;
                                                    LinearLayout linearLayout = new LinearLayout(activity3);
                                                    linearLayout.setPadding(bm.M(24.0f), bm.M(2.0f), bm.M(24.0f), 0);
                                                    linearLayout.setOrientation(1);
                                                    alertDialog$Builder.n(linearLayout);
                                                    TextView textView = new TextView(activity3);
                                                    int i11 = vxb.d5;
                                                    xyb.X(textView, i11, null);
                                                    textView.setTextSize(1, 16.0f);
                                                    if (fi6.a0) {
                                                        i4 = 5;
                                                    } else {
                                                        i4 = 3;
                                                    }
                                                    textView.setGravity(i4 | 48);
                                                    textView.setText(bm.V2(fi6.M0(2131742321, null)));
                                                    linearLayout.addView(textView, x2f.o(-1, -2));
                                                    LinearLayout linearLayout2 = new LinearLayout(activity3);
                                                    linearLayout2.setOrientation(0);
                                                    linearLayout.addView(linearLayout2, x2f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                    ImageView imageView = new ImageView(activity3);
                                                    imageView.setImageResource(2131231630);
                                                    if (fi6.a0) {
                                                        i5 = bm.M(11.0f);
                                                    } else {
                                                        i5 = 0;
                                                    }
                                                    int M3 = bm.M(9.0f);
                                                    if (fi6.a0) {
                                                        M = 0;
                                                    } else {
                                                        M = bm.M(11.0f);
                                                    }
                                                    imageView.setPadding(i5, M3, M, 0);
                                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                                    xyb.s(imageView, i11, null, mode);
                                                    TextView textView2 = new TextView(activity3);
                                                    xyb.X(textView2, i11, null);
                                                    textView2.setTextSize(1, 16.0f);
                                                    if (fi6.a0) {
                                                        i6 = 5;
                                                    } else {
                                                        i6 = 3;
                                                    }
                                                    textView2.setGravity(i6 | 48);
                                                    textView2.setText(bm.V2(fi6.M0(2131751259, null)));
                                                    if (fi6.a0) {
                                                        linearLayout2.addView(textView2, x2f.o(-1, -2));
                                                        linearLayout2.addView(imageView, x2f.r(-2, -2, 5));
                                                    } else {
                                                        linearLayout2.addView(imageView, x2f.o(-2, -2));
                                                        linearLayout2.addView(textView2, x2f.o(-1, -2));
                                                    }
                                                    LinearLayout k = zu2.k(activity3, 0);
                                                    linearLayout.addView(k, x2f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                    ImageView imageView2 = new ImageView(activity3);
                                                    imageView2.setImageResource(2131231630);
                                                    if (fi6.a0) {
                                                        i7 = bm.M(11.0f);
                                                    } else {
                                                        i7 = 0;
                                                    }
                                                    int M4 = bm.M(9.0f);
                                                    if (fi6.a0) {
                                                        M2 = 0;
                                                    } else {
                                                        M2 = bm.M(11.0f);
                                                    }
                                                    imageView2.setPadding(i7, M4, M2, 0);
                                                    xyb.s(imageView2, i11, null, mode);
                                                    TextView textView3 = new TextView(activity3);
                                                    xyb.X(textView3, i11, null);
                                                    textView3.setTextSize(1, 16.0f);
                                                    if (fi6.a0) {
                                                        i8 = 5;
                                                    } else {
                                                        i8 = 3;
                                                    }
                                                    textView3.setGravity(i8 | 48);
                                                    textView3.setText(bm.V2(fi6.M0(2131751258, null)));
                                                    if (fi6.a0) {
                                                        k.addView(textView3, x2f.o(-1, -2));
                                                        i9 = 5;
                                                        k.addView(imageView2, x2f.r(-2, -2, 5));
                                                    } else {
                                                        i9 = 5;
                                                        k.addView(imageView2, x2f.o(-2, -2));
                                                        k.addView(textView3, x2f.o(-1, -2));
                                                    }
                                                    boolean equals2 = "PASSWORD_MISSING".equals(tL_error.text);
                                                    e eVar3 = eVar2;
                                                    if (equals2) {
                                                        alertDialog$Builder.j(fi6.M0(2131751250, null), new i6(eVar3, (byte) 4));
                                                        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                                                    } else {
                                                        TextView textView4 = new TextView(activity3);
                                                        xyb.X(textView4, i11, null);
                                                        textView4.setTextSize(1, 16.0f);
                                                        if (!fi6.a0) {
                                                            i9 = 3;
                                                        }
                                                        ms9.p(textView4, i9 | 48, null, 2131751257);
                                                        linearLayout.addView(textView4, x2f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                        alertDialog$Builder.g(fi6.M0(2131747473, null), null);
                                                    }
                                                    u98 u98Var5 = u98Var3;
                                                    if (u98Var5 != null) {
                                                        u98Var5.showDialog(deVar3);
                                                    } else {
                                                        eVar3.showDialog(deVar3);
                                                    }
                                                }
                                            }, 8);
                                            return;
                                        }
                                        a64Var3.b = true;
                                        if (u98Var3 != null) {
                                            try {
                                                u98Var3.u0();
                                                u98Var3.finishFragment();
                                            } finally {
                                            }
                                        }
                                        lmcVar3.a(tLObject, tL_error, tL_inputCheckPasswordSRP3);
                                    }
                                });
                                return;
                            }
                            deVar2.dismiss();
                            a64Var2.f();
                        }
                    };
                    if (rmcVar != null) {
                        qmcVar.a((TLMethod) rmcVar.a(tL_inputCheckPasswordSRP));
                        return;
                    } else if (wv0Var != null) {
                        wv0Var.a(tL_inputCheckPasswordSRP, qmcVar);
                        return;
                    } else {
                        return;
                    }
                }
                a64Var.f();
                return;
            }
            a64Var.f();
        }
    }
}
