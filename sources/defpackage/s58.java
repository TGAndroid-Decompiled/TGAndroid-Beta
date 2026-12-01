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
public abstract class s58 {
    public static void a(final int i, final whc whcVar, final zu0 zu0Var, final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, final r58 r58Var, final qhc qhcVar, final boolean z, final boolean z2, final k44 k44Var) {
        if (!k44Var.a) {
            final e S = LaunchActivity.S();
            if (S != null && S.getContext() != null) {
                final Activity parentActivity = S.getParentActivity();
                TLRPC.User f = dgc.h(i).f();
                if (parentActivity != null && f != null) {
                    final hd hdVar = new hd(3, null, S.getContext());
                    if (z2) {
                        hdVar.q(250L);
                    }
                    vhc vhcVar = new vhc() {
                        @Override
                        public final void a(Object obj) {
                            TLMethod tLMethod = (TLMethod) obj;
                            final k44 k44Var2 = k44Var;
                            boolean z3 = k44Var2.a;
                            final hd hdVar2 = hdVar;
                            if (!z3 && tLMethod != null) {
                                final int i2 = i;
                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                hc hcVar = new hc((byte) 0);
                                final zu0 zu0Var2 = zu0Var;
                                final r58 r58Var2 = r58Var;
                                final qhc qhcVar2 = qhcVar;
                                final whc whcVar2 = whcVar;
                                final Activity activity = parentActivity;
                                final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                                final e eVar = S;
                                final boolean z4 = z;
                                final boolean z5 = z2;
                                connectionsManager.sendRequestTyped(tLMethod, hcVar, new ohc() {
                                    @Override
                                    public final void a(Object obj2, Object obj3) {
                                        TLObject tLObject = (TLObject) obj2;
                                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                                        hdVar2.dismiss();
                                        final k44 k44Var3 = k44Var2;
                                        if (k44Var3.a) {
                                            return;
                                        }
                                        final r58 r58Var3 = r58Var2;
                                        final qhc qhcVar3 = qhcVar2;
                                        TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP3 = tL_inputCheckPasswordSRP2;
                                        if (tL_error != null) {
                                            boolean equals = "PASSWORD_MISSING".equals(tL_error.text);
                                            final int i3 = i2;
                                            final whc whcVar3 = whcVar2;
                                            final zu0 zu0Var3 = zu0Var2;
                                            final boolean z6 = z4;
                                            final boolean z7 = z5;
                                            if (!equals && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                                                if ("SRP_ID_INVALID".equals(tL_error.text)) {
                                                    ConnectionsManager.getInstance(i3).sendRequestTyped(new TL_account.getPassword(), new hc((byte) 0), new ohc() {
                                                        @Override
                                                        public final void a(Object obj4, Object obj5) {
                                                            zu0 zu0Var4;
                                                            whc whcVar4;
                                                            int i4;
                                                            r58 r58Var4;
                                                            TL_account.Password password = (TL_account.Password) obj4;
                                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                                                            k44 k44Var4 = k44.this;
                                                            if (k44Var4.a) {
                                                                return;
                                                            }
                                                            if (tL_error2 == null) {
                                                                r58 r58Var5 = r58Var3;
                                                                int i5 = i3;
                                                                whc whcVar5 = whcVar3;
                                                                zu0 zu0Var5 = zu0Var3;
                                                                qhc qhcVar4 = qhcVar3;
                                                                boolean z8 = z6;
                                                                boolean z9 = z7;
                                                                if (r58Var5 == null) {
                                                                    r58Var4 = new r58(k44Var4);
                                                                    r58Var4.setCurrentAccount(i5);
                                                                    zu0Var4 = zu0Var5;
                                                                    whcVar4 = whcVar5;
                                                                    i4 = i5;
                                                                    m58 m58Var = new m58(i4, whcVar4, zu0Var4, r58Var4, qhcVar4, z8, z9, k44Var4, (byte) 1);
                                                                    r58Var4.a0 = (byte) 1;
                                                                    r58Var4.c0 = m58Var;
                                                                    r58Var4.x0(new yu6(k44Var4, z8, r58Var4, (byte) 10));
                                                                } else {
                                                                    zu0Var4 = zu0Var5;
                                                                    whcVar4 = whcVar5;
                                                                    i4 = i5;
                                                                    r58Var4 = r58Var5;
                                                                }
                                                                r58Var4.J = password;
                                                                TwoStepVerificationActivity.f0(password);
                                                                s58.a(i4, whcVar4, zu0Var4, r58Var4.e0(), r58Var4, qhcVar4, z8, z9, k44Var4);
                                                                return;
                                                            }
                                                            k44Var4.f();
                                                        }
                                                    }, 8);
                                                    return;
                                                }
                                                k44Var3.b = true;
                                                if (r58Var3 != null) {
                                                    try {
                                                        r58Var3.t0();
                                                        r58Var3.finishFragment();
                                                    } finally {
                                                    }
                                                }
                                                qhcVar3.a(tLObject, tL_error, tL_inputCheckPasswordSRP3);
                                                return;
                                            }
                                            if (r58Var3 != null) {
                                                r58Var3.t0();
                                            }
                                            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i3);
                                            TL_account.getPassword getpassword = new TL_account.getPassword();
                                            hc hcVar2 = new hc((byte) 0);
                                            final Activity activity2 = activity;
                                            final e eVar2 = eVar;
                                            connectionsManager2.sendRequestTyped(getpassword, hcVar2, new ohc() {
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
                                                    k44 k44Var4 = k44.this;
                                                    if (k44Var4.a) {
                                                        return;
                                                    }
                                                    if (tL_error2 == null) {
                                                        r58 r58Var4 = new r58(k44Var4);
                                                        int i10 = i3;
                                                        r58Var4.setCurrentAccount(i10);
                                                        whc whcVar4 = whcVar3;
                                                        zu0 zu0Var4 = zu0Var3;
                                                        qhc qhcVar4 = qhcVar3;
                                                        boolean z8 = z6;
                                                        m58 m58Var = new m58(i10, whcVar4, zu0Var4, r58Var4, qhcVar4, z8, z7, k44Var4, (byte) 0);
                                                        r58Var4.a0 = (byte) 1;
                                                        r58Var4.c0 = m58Var;
                                                        r58Var4.J = password;
                                                        r58Var4.K = false;
                                                        e S2 = LaunchActivity.S();
                                                        if (S2 != 0 && S2.getContext() != null) {
                                                            if (z8) {
                                                                ?? obj6 = new Object();
                                                                obj6.a = true;
                                                                S2.showAsSheet(r58Var4, obj6);
                                                                return;
                                                            }
                                                            S2.presentFragment(r58Var4);
                                                            return;
                                                        }
                                                        k44Var4.f();
                                                        return;
                                                    }
                                                    k44Var4.f();
                                                    Activity activity3 = activity2;
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity3);
                                                    String M0 = ue6.M0(2131751254, null);
                                                    hd hdVar3 = alertDialog$Builder.a;
                                                    hdVar3.S = M0;
                                                    LinearLayout linearLayout = new LinearLayout(activity3);
                                                    linearLayout.setPadding(gl.M(24.0f), gl.M(2.0f), gl.M(24.0f), 0);
                                                    linearLayout.setOrientation(1);
                                                    alertDialog$Builder.n(linearLayout);
                                                    TextView textView = new TextView(activity3);
                                                    int i11 = etb.j5;
                                                    cub.X(textView, i11, null);
                                                    textView.setTextSize(1, 16.0f);
                                                    if (ue6.a0) {
                                                        i4 = 5;
                                                    } else {
                                                        i4 = 3;
                                                    }
                                                    textView.setGravity(i4 | 48);
                                                    textView.setText(gl.T2(ue6.M0(2131742412, null)));
                                                    linearLayout.addView(textView, vxe.o(-1, -2));
                                                    LinearLayout linearLayout2 = new LinearLayout(activity3);
                                                    linearLayout2.setOrientation(0);
                                                    linearLayout.addView(linearLayout2, vxe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                    ImageView imageView = new ImageView(activity3);
                                                    imageView.setImageResource(2131231630);
                                                    if (ue6.a0) {
                                                        i5 = gl.M(11.0f);
                                                    } else {
                                                        i5 = 0;
                                                    }
                                                    int M3 = gl.M(9.0f);
                                                    if (ue6.a0) {
                                                        M = 0;
                                                    } else {
                                                        M = gl.M(11.0f);
                                                    }
                                                    imageView.setPadding(i5, M3, M, 0);
                                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                                    cub.s(imageView, i11, null, mode);
                                                    TextView textView2 = new TextView(activity3);
                                                    cub.X(textView2, i11, null);
                                                    textView2.setTextSize(1, 16.0f);
                                                    if (ue6.a0) {
                                                        i6 = 5;
                                                    } else {
                                                        i6 = 3;
                                                    }
                                                    textView2.setGravity(i6 | 48);
                                                    textView2.setText(gl.T2(ue6.M0(2131751257, null)));
                                                    if (ue6.a0) {
                                                        linearLayout2.addView(textView2, vxe.o(-1, -2));
                                                        linearLayout2.addView(imageView, vxe.r(-2, -2, 5));
                                                    } else {
                                                        linearLayout2.addView(imageView, vxe.o(-2, -2));
                                                        linearLayout2.addView(textView2, vxe.o(-1, -2));
                                                    }
                                                    LinearLayout l = nf4.l(activity3, 0);
                                                    linearLayout.addView(l, vxe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                    ImageView imageView2 = new ImageView(activity3);
                                                    imageView2.setImageResource(2131231630);
                                                    if (ue6.a0) {
                                                        i7 = gl.M(11.0f);
                                                    } else {
                                                        i7 = 0;
                                                    }
                                                    int M4 = gl.M(9.0f);
                                                    if (ue6.a0) {
                                                        M2 = 0;
                                                    } else {
                                                        M2 = gl.M(11.0f);
                                                    }
                                                    imageView2.setPadding(i7, M4, M2, 0);
                                                    cub.s(imageView2, i11, null, mode);
                                                    TextView textView3 = new TextView(activity3);
                                                    cub.X(textView3, i11, null);
                                                    textView3.setTextSize(1, 16.0f);
                                                    if (ue6.a0) {
                                                        i8 = 5;
                                                    } else {
                                                        i8 = 3;
                                                    }
                                                    textView3.setGravity(i8 | 48);
                                                    textView3.setText(gl.T2(ue6.M0(2131751256, null)));
                                                    if (ue6.a0) {
                                                        l.addView(textView3, vxe.o(-1, -2));
                                                        l.addView(imageView2, vxe.r(-2, -2, 5));
                                                    } else {
                                                        l.addView(imageView2, vxe.o(-2, -2));
                                                        l.addView(textView3, vxe.o(-1, -2));
                                                    }
                                                    boolean equals2 = "PASSWORD_MISSING".equals(tL_error.text);
                                                    e eVar3 = eVar2;
                                                    if (equals2) {
                                                        alertDialog$Builder.j(ue6.M0(2131751248, null), new h6(eVar3, (byte) 5));
                                                        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                                                    } else {
                                                        TextView textView4 = new TextView(activity3);
                                                        cub.X(textView4, i11, null);
                                                        textView4.setTextSize(1, 16.0f);
                                                        if (ue6.a0) {
                                                            i9 = 5;
                                                        } else {
                                                            i9 = 3;
                                                        }
                                                        nm9.p(textView4, i9 | 48, null, 2131751255);
                                                        linearLayout.addView(textView4, vxe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                        alertDialog$Builder.g(ue6.M0(2131747548, null), null);
                                                    }
                                                    r58 r58Var5 = r58Var3;
                                                    if (r58Var5 != null) {
                                                        r58Var5.showDialog(hdVar3);
                                                    } else {
                                                        eVar3.showDialog(hdVar3);
                                                    }
                                                }
                                            }, 8);
                                            return;
                                        }
                                        k44Var3.b = true;
                                        if (r58Var3 != null) {
                                            try {
                                                r58Var3.t0();
                                                r58Var3.finishFragment();
                                            } finally {
                                            }
                                        }
                                        qhcVar3.a(tLObject, tL_error, tL_inputCheckPasswordSRP3);
                                    }
                                });
                                return;
                            }
                            hdVar2.dismiss();
                            k44Var2.f();
                        }
                    };
                    if (whcVar != null) {
                        vhcVar.a((TLMethod) whcVar.a(tL_inputCheckPasswordSRP));
                        return;
                    } else if (zu0Var != null) {
                        zu0Var.a(tL_inputCheckPasswordSRP, vhcVar);
                        return;
                    } else {
                        return;
                    }
                }
                k44Var.f();
                return;
            }
            k44Var.f();
        }
    }
}
