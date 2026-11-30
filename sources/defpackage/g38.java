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
public abstract class g38 {
    public static void a(final int i, final hfc hfcVar, final nu0 nu0Var, final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, final f38 f38Var, final bfc bfcVar, final boolean z, final boolean z2, final l34 l34Var) {
        if (!l34Var.a) {
            final e S = LaunchActivity.S();
            if (S != null && S.getContext() != null) {
                final Activity parentActivity = S.getParentActivity();
                TLRPC.User f = pdc.h(i).f();
                if (parentActivity != null && f != null) {
                    final hd hdVar = new hd(3, null, S.getContext());
                    if (z2) {
                        hdVar.q(250L);
                    }
                    gfc gfcVar = new gfc() {
                        @Override
                        public final void a(Object obj) {
                            TLMethod tLMethod = (TLMethod) obj;
                            final l34 l34Var2 = l34Var;
                            boolean z3 = l34Var2.a;
                            final hd hdVar2 = hdVar;
                            if (!z3 && tLMethod != null) {
                                final int i2 = i;
                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                hc hcVar = new hc((byte) 0);
                                final nu0 nu0Var2 = nu0Var;
                                final f38 f38Var2 = f38Var;
                                final bfc bfcVar2 = bfcVar;
                                final hfc hfcVar2 = hfcVar;
                                final Activity activity = parentActivity;
                                final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                                final e eVar = S;
                                final boolean z4 = z;
                                final boolean z5 = z2;
                                connectionsManager.sendRequestTyped(tLMethod, hcVar, new zec() {
                                    @Override
                                    public final void a(Object obj2, Object obj3) {
                                        TLObject tLObject = (TLObject) obj2;
                                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                                        hdVar2.dismiss();
                                        final l34 l34Var3 = l34Var2;
                                        if (l34Var3.a) {
                                            return;
                                        }
                                        final f38 f38Var3 = f38Var2;
                                        final bfc bfcVar3 = bfcVar2;
                                        TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP3 = tL_inputCheckPasswordSRP2;
                                        if (tL_error != null) {
                                            boolean equals = "PASSWORD_MISSING".equals(tL_error.text);
                                            final int i3 = i2;
                                            final hfc hfcVar3 = hfcVar2;
                                            final nu0 nu0Var3 = nu0Var2;
                                            final boolean z6 = z4;
                                            final boolean z7 = z5;
                                            if (!equals && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                                                if ("SRP_ID_INVALID".equals(tL_error.text)) {
                                                    ConnectionsManager.getInstance(i3).sendRequestTyped(new TL_account.getPassword(), new hc((byte) 0), new zec() {
                                                        @Override
                                                        public final void a(Object obj4, Object obj5) {
                                                            nu0 nu0Var4;
                                                            hfc hfcVar4;
                                                            int i4;
                                                            f38 f38Var4;
                                                            TL_account.Password password = (TL_account.Password) obj4;
                                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                                                            l34 l34Var4 = l34.this;
                                                            if (l34Var4.a) {
                                                                return;
                                                            }
                                                            if (tL_error2 == null) {
                                                                f38 f38Var5 = f38Var3;
                                                                int i5 = i3;
                                                                hfc hfcVar5 = hfcVar3;
                                                                nu0 nu0Var5 = nu0Var3;
                                                                bfc bfcVar4 = bfcVar3;
                                                                boolean z8 = z6;
                                                                boolean z9 = z7;
                                                                if (f38Var5 == null) {
                                                                    f38Var4 = new f38(l34Var4);
                                                                    f38Var4.setCurrentAccount(i5);
                                                                    nu0Var4 = nu0Var5;
                                                                    hfcVar4 = hfcVar5;
                                                                    i4 = i5;
                                                                    a38 a38Var = new a38(i4, hfcVar4, nu0Var4, f38Var4, bfcVar4, z8, z9, l34Var4, (byte) 1);
                                                                    f38Var4.a0 = (byte) 1;
                                                                    f38Var4.c0 = a38Var;
                                                                    f38Var4.w0(new zs6(l34Var4, z8, f38Var4, (byte) 10));
                                                                } else {
                                                                    nu0Var4 = nu0Var5;
                                                                    hfcVar4 = hfcVar5;
                                                                    i4 = i5;
                                                                    f38Var4 = f38Var5;
                                                                }
                                                                f38Var4.J = password;
                                                                TwoStepVerificationActivity.d0(password);
                                                                g38.a(i4, hfcVar4, nu0Var4, f38Var4.c0(), f38Var4, bfcVar4, z8, z9, l34Var4);
                                                                return;
                                                            }
                                                            l34Var4.f();
                                                        }
                                                    }, 8);
                                                    return;
                                                }
                                                l34Var3.b = true;
                                                if (f38Var3 != null) {
                                                    try {
                                                        f38Var3.r0();
                                                        f38Var3.finishFragment();
                                                    } finally {
                                                    }
                                                }
                                                bfcVar3.a(tLObject, tL_error, tL_inputCheckPasswordSRP3);
                                                return;
                                            }
                                            if (f38Var3 != null) {
                                                f38Var3.r0();
                                            }
                                            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i3);
                                            TL_account.getPassword getpassword = new TL_account.getPassword();
                                            hc hcVar2 = new hc((byte) 0);
                                            final Activity activity2 = activity;
                                            final e eVar2 = eVar;
                                            connectionsManager2.sendRequestTyped(getpassword, hcVar2, new zec() {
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
                                                    l34 l34Var4 = l34.this;
                                                    if (l34Var4.a) {
                                                        return;
                                                    }
                                                    if (tL_error2 == null) {
                                                        f38 f38Var4 = new f38(l34Var4);
                                                        int i10 = i3;
                                                        f38Var4.setCurrentAccount(i10);
                                                        hfc hfcVar4 = hfcVar3;
                                                        nu0 nu0Var4 = nu0Var3;
                                                        bfc bfcVar4 = bfcVar3;
                                                        boolean z8 = z6;
                                                        a38 a38Var = new a38(i10, hfcVar4, nu0Var4, f38Var4, bfcVar4, z8, z7, l34Var4, (byte) 0);
                                                        f38Var4.a0 = (byte) 1;
                                                        f38Var4.c0 = a38Var;
                                                        f38Var4.J = password;
                                                        f38Var4.K = false;
                                                        e S2 = LaunchActivity.S();
                                                        if (S2 != 0 && S2.getContext() != null) {
                                                            if (z8) {
                                                                ?? obj6 = new Object();
                                                                obj6.a = true;
                                                                S2.showAsSheet(f38Var4, obj6);
                                                                return;
                                                            }
                                                            S2.presentFragment(f38Var4);
                                                            return;
                                                        }
                                                        l34Var4.f();
                                                        return;
                                                    }
                                                    l34Var4.f();
                                                    Activity activity3 = activity2;
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity3);
                                                    String M0 = sc6.M0(2131751254, null);
                                                    hd hdVar3 = alertDialog$Builder.a;
                                                    hdVar3.S = M0;
                                                    LinearLayout linearLayout = new LinearLayout(activity3);
                                                    linearLayout.setPadding(gl.M(24.0f), gl.M(2.0f), gl.M(24.0f), 0);
                                                    linearLayout.setOrientation(1);
                                                    alertDialog$Builder.n(linearLayout);
                                                    TextView textView = new TextView(activity3);
                                                    int i11 = pqb.j5;
                                                    nrb.X(textView, i11, null);
                                                    textView.setTextSize(1, 16.0f);
                                                    if (sc6.a0) {
                                                        i4 = 5;
                                                    } else {
                                                        i4 = 3;
                                                    }
                                                    textView.setGravity(i4 | 48);
                                                    textView.setText(gl.T2(sc6.M0(2131742487, null)));
                                                    linearLayout.addView(textView, que.o(-1, -2));
                                                    LinearLayout linearLayout2 = new LinearLayout(activity3);
                                                    linearLayout2.setOrientation(0);
                                                    linearLayout.addView(linearLayout2, que.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                    ImageView imageView = new ImageView(activity3);
                                                    imageView.setImageResource(2131231630);
                                                    if (sc6.a0) {
                                                        i5 = gl.M(11.0f);
                                                    } else {
                                                        i5 = 0;
                                                    }
                                                    int M3 = gl.M(9.0f);
                                                    if (sc6.a0) {
                                                        M = 0;
                                                    } else {
                                                        M = gl.M(11.0f);
                                                    }
                                                    imageView.setPadding(i5, M3, M, 0);
                                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                                    nrb.s(imageView, i11, null, mode);
                                                    TextView textView2 = new TextView(activity3);
                                                    nrb.X(textView2, i11, null);
                                                    textView2.setTextSize(1, 16.0f);
                                                    if (sc6.a0) {
                                                        i6 = 5;
                                                    } else {
                                                        i6 = 3;
                                                    }
                                                    textView2.setGravity(i6 | 48);
                                                    textView2.setText(gl.T2(sc6.M0(2131751257, null)));
                                                    if (sc6.a0) {
                                                        linearLayout2.addView(textView2, que.o(-1, -2));
                                                        linearLayout2.addView(imageView, que.r(-2, -2, 5));
                                                    } else {
                                                        linearLayout2.addView(imageView, que.o(-2, -2));
                                                        linearLayout2.addView(textView2, que.o(-1, -2));
                                                    }
                                                    LinearLayout m = ks2.m(activity3, 0);
                                                    linearLayout.addView(m, que.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                    ImageView imageView2 = new ImageView(activity3);
                                                    imageView2.setImageResource(2131231630);
                                                    if (sc6.a0) {
                                                        i7 = gl.M(11.0f);
                                                    } else {
                                                        i7 = 0;
                                                    }
                                                    int M4 = gl.M(9.0f);
                                                    if (sc6.a0) {
                                                        M2 = 0;
                                                    } else {
                                                        M2 = gl.M(11.0f);
                                                    }
                                                    imageView2.setPadding(i7, M4, M2, 0);
                                                    nrb.s(imageView2, i11, null, mode);
                                                    TextView textView3 = new TextView(activity3);
                                                    nrb.X(textView3, i11, null);
                                                    textView3.setTextSize(1, 16.0f);
                                                    if (sc6.a0) {
                                                        i8 = 5;
                                                    } else {
                                                        i8 = 3;
                                                    }
                                                    textView3.setGravity(i8 | 48);
                                                    textView3.setText(gl.T2(sc6.M0(2131751256, null)));
                                                    if (sc6.a0) {
                                                        m.addView(textView3, que.o(-1, -2));
                                                        m.addView(imageView2, que.r(-2, -2, 5));
                                                    } else {
                                                        m.addView(imageView2, que.o(-2, -2));
                                                        m.addView(textView3, que.o(-1, -2));
                                                    }
                                                    boolean equals2 = "PASSWORD_MISSING".equals(tL_error.text);
                                                    e eVar3 = eVar2;
                                                    if (equals2) {
                                                        alertDialog$Builder.j(sc6.M0(2131751248, null), new h6(eVar3, (byte) 5));
                                                        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                                    } else {
                                                        TextView textView4 = new TextView(activity3);
                                                        nrb.X(textView4, i11, null);
                                                        textView4.setTextSize(1, 16.0f);
                                                        if (sc6.a0) {
                                                            i9 = 5;
                                                        } else {
                                                            i9 = 3;
                                                        }
                                                        ck9.q(textView4, i9 | 48, null, 2131751255);
                                                        linearLayout.addView(textView4, que.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                        alertDialog$Builder.g(sc6.M0(2131747550, null), null);
                                                    }
                                                    f38 f38Var5 = f38Var3;
                                                    if (f38Var5 != null) {
                                                        f38Var5.showDialog(hdVar3);
                                                    } else {
                                                        eVar3.showDialog(hdVar3);
                                                    }
                                                }
                                            }, 8);
                                            return;
                                        }
                                        l34Var3.b = true;
                                        if (f38Var3 != null) {
                                            try {
                                                f38Var3.r0();
                                                f38Var3.finishFragment();
                                            } finally {
                                            }
                                        }
                                        bfcVar3.a(tLObject, tL_error, tL_inputCheckPasswordSRP3);
                                    }
                                });
                                return;
                            }
                            hdVar2.dismiss();
                            l34Var2.f();
                        }
                    };
                    if (hfcVar != null) {
                        gfcVar.a((TLMethod) hfcVar.a(tL_inputCheckPasswordSRP));
                        return;
                    } else if (nu0Var != null) {
                        nu0Var.a(tL_inputCheckPasswordSRP, gfcVar);
                        return;
                    } else {
                        return;
                    }
                }
                l34Var.f();
                return;
            }
            l34Var.f();
        }
    }
}
