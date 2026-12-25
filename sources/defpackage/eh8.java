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
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public abstract class eh8 {
    public static void a(final int i, final dxc dxcVar, final ix0 ix0Var, final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, final dh8 dh8Var, final xwc xwcVar, final boolean z, final boolean z2, final ba4 ba4Var) {
        if (!ba4Var.b) {
            final e T = LaunchActivity.T();
            if (T != null && T.getContext() != null) {
                final Activity parentActivity = T.getParentActivity();
                TLRPC.User f = yuc.h(i).f();
                if (parentActivity != null && f != null) {
                    final ef efVar = new ef(3, null, T.getContext());
                    if (z2) {
                        efVar.r(250L);
                    }
                    cxc cxcVar = new cxc() {
                        @Override
                        public final void a(Object obj) {
                            TLMethod tLMethod = (TLMethod) obj;
                            final ba4 ba4Var2 = ba4Var;
                            boolean z3 = ba4Var2.b;
                            final ef efVar2 = efVar;
                            if (!z3 && tLMethod != null) {
                                final int i2 = i;
                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                oc ocVar = new oc((byte) 0);
                                final ix0 ix0Var2 = ix0Var;
                                final dh8 dh8Var2 = dh8Var;
                                final xwc xwcVar2 = xwcVar;
                                final dxc dxcVar2 = dxcVar;
                                final Activity activity = parentActivity;
                                final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                                final e eVar = T;
                                final boolean z4 = z;
                                final boolean z5 = z2;
                                connectionsManager.sendRequestTyped(tLMethod, ocVar, new vwc() {
                                    @Override
                                    public final void a(Object obj2, Object obj3) {
                                        TLObject tLObject = (TLObject) obj2;
                                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                                        efVar2.dismiss();
                                        final ba4 ba4Var3 = ba4Var2;
                                        if (ba4Var3.b) {
                                            return;
                                        }
                                        final dh8 dh8Var3 = dh8Var2;
                                        final xwc xwcVar3 = xwcVar2;
                                        TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP3 = tL_inputCheckPasswordSRP2;
                                        if (tL_error != null) {
                                            boolean equals = "PASSWORD_MISSING".equals(tL_error.text);
                                            final int i3 = i2;
                                            final dxc dxcVar3 = dxcVar2;
                                            final ix0 ix0Var3 = ix0Var2;
                                            final boolean z6 = z4;
                                            final boolean z7 = z5;
                                            if (!equals && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                                                if ("SRP_ID_INVALID".equals(tL_error.text)) {
                                                    ConnectionsManager.getInstance(i3).sendRequestTyped(new TLMethod_account_getPassword(), new oc((byte) 0), new vwc() {
                                                        @Override
                                                        public final void a(Object obj4, Object obj5) {
                                                            ix0 ix0Var4;
                                                            dxc dxcVar4;
                                                            int i4;
                                                            dh8 dh8Var4;
                                                            TL_account.Password password = (TL_account.Password) obj4;
                                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                                                            ba4 ba4Var4 = ba4.this;
                                                            if (ba4Var4.b) {
                                                                return;
                                                            }
                                                            if (tL_error2 == null) {
                                                                dh8 dh8Var5 = dh8Var3;
                                                                int i5 = i3;
                                                                dxc dxcVar5 = dxcVar3;
                                                                ix0 ix0Var5 = ix0Var3;
                                                                xwc xwcVar4 = xwcVar3;
                                                                boolean z8 = z6;
                                                                boolean z9 = z7;
                                                                if (dh8Var5 == null) {
                                                                    dh8Var4 = new dh8(ba4Var4);
                                                                    dh8Var4.setCurrentAccount(i5);
                                                                    ix0Var4 = ix0Var5;
                                                                    dxcVar4 = dxcVar5;
                                                                    i4 = i5;
                                                                    yg8 yg8Var = new yg8(i4, dxcVar4, ix0Var4, dh8Var4, xwcVar4, z8, z9, ba4Var4, (byte) 1);
                                                                    dh8Var4.c0 = (byte) 1;
                                                                    dh8Var4.e0 = yg8Var;
                                                                    dh8Var4.F0(new r47(ba4Var4, z8, dh8Var4, (byte) 11));
                                                                } else {
                                                                    ix0Var4 = ix0Var5;
                                                                    dxcVar4 = dxcVar5;
                                                                    i4 = i5;
                                                                    dh8Var4 = dh8Var5;
                                                                }
                                                                dh8Var4.H = password;
                                                                TwoStepVerificationActivity.m0(password);
                                                                eh8.a(i4, dxcVar4, ix0Var4, dh8Var4.l0(), dh8Var4, xwcVar4, z8, z9, ba4Var4);
                                                                return;
                                                            }
                                                            ba4Var4.f();
                                                        }
                                                    }, 8);
                                                    return;
                                                }
                                                ba4Var3.c = true;
                                                if (dh8Var3 != null) {
                                                    try {
                                                        dh8Var3.B0();
                                                        dh8Var3.finishFragment();
                                                    } finally {
                                                    }
                                                }
                                                xwcVar3.a(tLObject, tL_error, tL_inputCheckPasswordSRP3);
                                                return;
                                            }
                                            if (dh8Var3 != null) {
                                                dh8Var3.B0();
                                            }
                                            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i3);
                                            TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                                            oc ocVar2 = new oc((byte) 0);
                                            final Activity activity2 = activity;
                                            final e eVar2 = eVar;
                                            connectionsManager2.sendRequestTyped(tLMethod_account_getPassword, ocVar2, new vwc() {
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
                                                    ba4 ba4Var4 = ba4.this;
                                                    if (ba4Var4.b) {
                                                        return;
                                                    }
                                                    if (tL_error2 == null) {
                                                        dh8 dh8Var4 = new dh8(ba4Var4);
                                                        int i10 = i3;
                                                        dh8Var4.setCurrentAccount(i10);
                                                        dxc dxcVar4 = dxcVar3;
                                                        ix0 ix0Var4 = ix0Var3;
                                                        xwc xwcVar4 = xwcVar3;
                                                        boolean z8 = z6;
                                                        yg8 yg8Var = new yg8(i10, dxcVar4, ix0Var4, dh8Var4, xwcVar4, z8, z7, ba4Var4, (byte) 0);
                                                        dh8Var4.c0 = (byte) 1;
                                                        dh8Var4.e0 = yg8Var;
                                                        dh8Var4.H = password;
                                                        dh8Var4.I = false;
                                                        e T2 = LaunchActivity.T();
                                                        if (T2 != 0 && T2.getContext() != null) {
                                                            if (z8) {
                                                                ?? obj6 = new Object();
                                                                obj6.a = true;
                                                                T2.showAsSheet(dh8Var4, obj6);
                                                                return;
                                                            }
                                                            T2.presentFragment(dh8Var4);
                                                            return;
                                                        }
                                                        ba4Var4.f();
                                                        return;
                                                    }
                                                    ba4Var4.f();
                                                    Activity activity3 = activity2;
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity3);
                                                    String M0 = uo6.M0(2131751220, null);
                                                    ef efVar3 = alertDialog$Builder.a;
                                                    efVar3.V = M0;
                                                    LinearLayout linearLayout = new LinearLayout(activity3);
                                                    linearLayout.setPadding(cn.M(24.0f), cn.M(2.0f), cn.M(24.0f), 0);
                                                    linearLayout.setOrientation(1);
                                                    alertDialog$Builder.n(linearLayout);
                                                    TextView textView = new TextView(activity3);
                                                    int i11 = d7c.d5;
                                                    f8c.X(textView, i11, null);
                                                    textView.setTextSize(1, 16.0f);
                                                    if (uo6.a0) {
                                                        i4 = 5;
                                                    } else {
                                                        i4 = 3;
                                                    }
                                                    textView.setGravity(i4 | 48);
                                                    textView.setText(cn.W2(uo6.M0(2131742210, null)));
                                                    linearLayout.addView(textView, eff.o(-1, -2));
                                                    LinearLayout linearLayout2 = new LinearLayout(activity3);
                                                    linearLayout2.setOrientation(0);
                                                    linearLayout.addView(linearLayout2, eff.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                    ImageView imageView = new ImageView(activity3);
                                                    imageView.setImageResource(2131231633);
                                                    if (uo6.a0) {
                                                        i5 = cn.M(11.0f);
                                                    } else {
                                                        i5 = 0;
                                                    }
                                                    int M3 = cn.M(9.0f);
                                                    if (uo6.a0) {
                                                        M = 0;
                                                    } else {
                                                        M = cn.M(11.0f);
                                                    }
                                                    imageView.setPadding(i5, M3, M, 0);
                                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                                    f8c.s(imageView, i11, null, mode);
                                                    TextView textView2 = new TextView(activity3);
                                                    f8c.X(textView2, i11, null);
                                                    textView2.setTextSize(1, 16.0f);
                                                    if (uo6.a0) {
                                                        i6 = 5;
                                                    } else {
                                                        i6 = 3;
                                                    }
                                                    textView2.setGravity(i6 | 48);
                                                    textView2.setText(cn.W2(uo6.M0(2131751223, null)));
                                                    if (uo6.a0) {
                                                        linearLayout2.addView(textView2, eff.o(-1, -2));
                                                        linearLayout2.addView(imageView, eff.r(-2, -2, 5));
                                                    } else {
                                                        linearLayout2.addView(imageView, eff.o(-2, -2));
                                                        linearLayout2.addView(textView2, eff.o(-1, -2));
                                                    }
                                                    LinearLayout m = pl4.m(activity3, 0);
                                                    linearLayout.addView(m, eff.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                    ImageView imageView2 = new ImageView(activity3);
                                                    imageView2.setImageResource(2131231633);
                                                    if (uo6.a0) {
                                                        i7 = cn.M(11.0f);
                                                    } else {
                                                        i7 = 0;
                                                    }
                                                    int M4 = cn.M(9.0f);
                                                    if (uo6.a0) {
                                                        M2 = 0;
                                                    } else {
                                                        M2 = cn.M(11.0f);
                                                    }
                                                    imageView2.setPadding(i7, M4, M2, 0);
                                                    f8c.s(imageView2, i11, null, mode);
                                                    TextView textView3 = new TextView(activity3);
                                                    f8c.X(textView3, i11, null);
                                                    textView3.setTextSize(1, 16.0f);
                                                    if (uo6.a0) {
                                                        i8 = 5;
                                                    } else {
                                                        i8 = 3;
                                                    }
                                                    textView3.setGravity(i8 | 48);
                                                    textView3.setText(cn.W2(uo6.M0(2131751222, null)));
                                                    if (uo6.a0) {
                                                        m.addView(textView3, eff.o(-1, -2));
                                                        m.addView(imageView2, eff.r(-2, -2, 5));
                                                    } else {
                                                        m.addView(imageView2, eff.o(-2, -2));
                                                        m.addView(textView3, eff.o(-1, -2));
                                                    }
                                                    boolean equals2 = "PASSWORD_MISSING".equals(tL_error.text);
                                                    e eVar3 = eVar2;
                                                    if (equals2) {
                                                        alertDialog$Builder.j(uo6.M0(2131751214, null), new i6(eVar3, (byte) 5));
                                                        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                                    } else {
                                                        TextView textView4 = new TextView(activity3);
                                                        f8c.X(textView4, i11, null);
                                                        textView4.setTextSize(1, 16.0f);
                                                        if (uo6.a0) {
                                                            i9 = 5;
                                                        } else {
                                                            i9 = 3;
                                                        }
                                                        hd9.p(textView4, i9 | 48, null, 2131751221);
                                                        linearLayout.addView(textView4, eff.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                        alertDialog$Builder.g(uo6.M0(2131747396, null), null);
                                                    }
                                                    dh8 dh8Var5 = dh8Var3;
                                                    if (dh8Var5 != null) {
                                                        dh8Var5.showDialog(efVar3);
                                                    } else {
                                                        eVar3.showDialog(efVar3);
                                                    }
                                                }
                                            }, 8);
                                            return;
                                        }
                                        ba4Var3.c = true;
                                        if (dh8Var3 != null) {
                                            try {
                                                dh8Var3.B0();
                                                dh8Var3.finishFragment();
                                            } finally {
                                            }
                                        }
                                        xwcVar3.a(tLObject, tL_error, tL_inputCheckPasswordSRP3);
                                    }
                                });
                                return;
                            }
                            efVar2.dismiss();
                            ba4Var2.f();
                        }
                    };
                    if (dxcVar != null) {
                        cxcVar.a((TLMethod) dxcVar.a(tL_inputCheckPasswordSRP));
                        return;
                    } else if (ix0Var != null) {
                        ix0Var.a(tL_inputCheckPasswordSRP, cxcVar);
                        return;
                    } else {
                        return;
                    }
                }
                ba4Var.f();
                return;
            }
            ba4Var.f();
        }
    }
}
