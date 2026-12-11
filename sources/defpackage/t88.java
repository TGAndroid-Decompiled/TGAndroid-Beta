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
public abstract class t88 {
    public static void a(final int i, final ykc ykcVar, final wv0 wv0Var, final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, final s88 s88Var, final skc skcVar, final boolean z, final boolean z2, final m54 m54Var) {
        if (!m54Var.a) {
            final e S = LaunchActivity.S();
            if (S != null && S.getContext() != null) {
                final Activity parentActivity = S.getParentActivity();
                TLRPC.User f = djc.h(i).f();
                if (parentActivity != null && f != null) {
                    final ce ceVar = new ce(3, null, S.getContext());
                    if (z2) {
                        ceVar.r(250L);
                    }
                    xkc xkcVar = new xkc() {
                        @Override
                        public final void a(Object obj) {
                            TLMethod tLMethod = (TLMethod) obj;
                            final m54 m54Var2 = m54Var;
                            boolean z3 = m54Var2.a;
                            final ce ceVar2 = ceVar;
                            if (!z3 && tLMethod != null) {
                                final int i2 = i;
                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                sc scVar = new sc((byte) 0);
                                final wv0 wv0Var2 = wv0Var;
                                final s88 s88Var2 = s88Var;
                                final skc skcVar2 = skcVar;
                                final ykc ykcVar2 = ykcVar;
                                final Activity activity = parentActivity;
                                final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                                final e eVar = S;
                                final boolean z4 = z;
                                final boolean z5 = z2;
                                connectionsManager.sendRequestTyped(tLMethod, scVar, new qkc() {
                                    @Override
                                    public final void a(Object obj2, Object obj3) {
                                        TLObject tLObject = (TLObject) obj2;
                                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                                        ceVar2.dismiss();
                                        final m54 m54Var3 = m54Var2;
                                        if (m54Var3.a) {
                                            return;
                                        }
                                        final s88 s88Var3 = s88Var2;
                                        final skc skcVar3 = skcVar2;
                                        TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP3 = tL_inputCheckPasswordSRP2;
                                        if (tL_error != null) {
                                            boolean equals = "PASSWORD_MISSING".equals(tL_error.text);
                                            final int i3 = i2;
                                            final ykc ykcVar3 = ykcVar2;
                                            final wv0 wv0Var3 = wv0Var2;
                                            final boolean z6 = z4;
                                            final boolean z7 = z5;
                                            if (!equals && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                                                if ("SRP_ID_INVALID".equals(tL_error.text)) {
                                                    ConnectionsManager.getInstance(i3).sendRequestTyped(new TL_account.getPassword(), new sc((byte) 0), new qkc() {
                                                        @Override
                                                        public final void a(Object obj4, Object obj5) {
                                                            wv0 wv0Var4;
                                                            ykc ykcVar4;
                                                            int i4;
                                                            s88 s88Var4;
                                                            TL_account.Password password = (TL_account.Password) obj4;
                                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                                                            m54 m54Var4 = m54.this;
                                                            if (m54Var4.a) {
                                                                return;
                                                            }
                                                            if (tL_error2 == null) {
                                                                s88 s88Var5 = s88Var3;
                                                                int i5 = i3;
                                                                ykc ykcVar5 = ykcVar3;
                                                                wv0 wv0Var5 = wv0Var3;
                                                                skc skcVar4 = skcVar3;
                                                                boolean z8 = z6;
                                                                boolean z9 = z7;
                                                                if (s88Var5 == null) {
                                                                    s88Var4 = new s88(m54Var4);
                                                                    s88Var4.setCurrentAccount(i5);
                                                                    wv0Var4 = wv0Var5;
                                                                    ykcVar4 = ykcVar5;
                                                                    i4 = i5;
                                                                    n88 n88Var = new n88(i4, ykcVar4, wv0Var4, s88Var4, skcVar4, z8, z9, m54Var4, (byte) 1);
                                                                    s88Var4.Z = (byte) 1;
                                                                    s88Var4.b0 = n88Var;
                                                                    s88Var4.y0(new jx6(m54Var4, z8, s88Var4, (byte) 10));
                                                                } else {
                                                                    wv0Var4 = wv0Var5;
                                                                    ykcVar4 = ykcVar5;
                                                                    i4 = i5;
                                                                    s88Var4 = s88Var5;
                                                                }
                                                                s88Var4.E = password;
                                                                TwoStepVerificationActivity.g0(password);
                                                                t88.a(i4, ykcVar4, wv0Var4, s88Var4.f0(), s88Var4, skcVar4, z8, z9, m54Var4);
                                                                return;
                                                            }
                                                            m54Var4.f();
                                                        }
                                                    }, 8);
                                                    return;
                                                }
                                                m54Var3.b = true;
                                                if (s88Var3 != null) {
                                                    try {
                                                        s88Var3.u0();
                                                        s88Var3.finishFragment();
                                                    } finally {
                                                    }
                                                }
                                                skcVar3.a(tLObject, tL_error, tL_inputCheckPasswordSRP3);
                                                return;
                                            }
                                            if (s88Var3 != null) {
                                                s88Var3.u0();
                                            }
                                            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i3);
                                            TL_account.getPassword getpassword = new TL_account.getPassword();
                                            sc scVar2 = new sc((byte) 0);
                                            final Activity activity2 = activity;
                                            final e eVar2 = eVar;
                                            connectionsManager2.sendRequestTyped(getpassword, scVar2, new qkc() {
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
                                                    m54 m54Var4 = m54.this;
                                                    if (m54Var4.a) {
                                                        return;
                                                    }
                                                    if (tL_error2 == null) {
                                                        s88 s88Var4 = new s88(m54Var4);
                                                        int i10 = i3;
                                                        s88Var4.setCurrentAccount(i10);
                                                        ykc ykcVar4 = ykcVar3;
                                                        wv0 wv0Var4 = wv0Var3;
                                                        skc skcVar4 = skcVar3;
                                                        boolean z8 = z6;
                                                        n88 n88Var = new n88(i10, ykcVar4, wv0Var4, s88Var4, skcVar4, z8, z7, m54Var4, (byte) 0);
                                                        s88Var4.Z = (byte) 1;
                                                        s88Var4.b0 = n88Var;
                                                        s88Var4.E = password;
                                                        s88Var4.F = false;
                                                        e S2 = LaunchActivity.S();
                                                        if (S2 != 0 && S2.getContext() != null) {
                                                            if (z8) {
                                                                ?? obj6 = new Object();
                                                                obj6.a = true;
                                                                S2.showAsSheet(s88Var4, obj6);
                                                                return;
                                                            }
                                                            S2.presentFragment(s88Var4);
                                                            return;
                                                        }
                                                        m54Var4.f();
                                                        return;
                                                    }
                                                    m54Var4.f();
                                                    Activity activity3 = activity2;
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity3);
                                                    String M0 = jh6.M0(2131751256, null);
                                                    ce ceVar3 = alertDialog$Builder.a;
                                                    ceVar3.S = M0;
                                                    LinearLayout linearLayout = new LinearLayout(activity3);
                                                    linearLayout.setPadding(am.M(24.0f), am.M(2.0f), am.M(24.0f), 0);
                                                    linearLayout.setOrientation(1);
                                                    alertDialog$Builder.n(linearLayout);
                                                    TextView textView = new TextView(activity3);
                                                    int i11 = jwb.j5;
                                                    hxb.X(textView, i11, null);
                                                    textView.setTextSize(1, 16.0f);
                                                    if (jh6.a0) {
                                                        i4 = 5;
                                                    } else {
                                                        i4 = 3;
                                                    }
                                                    textView.setGravity(i4 | 48);
                                                    textView.setText(am.V2(jh6.M0(2131742341, null)));
                                                    linearLayout.addView(textView, b1f.o(-1, -2));
                                                    LinearLayout linearLayout2 = new LinearLayout(activity3);
                                                    linearLayout2.setOrientation(0);
                                                    linearLayout.addView(linearLayout2, b1f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                    ImageView imageView = new ImageView(activity3);
                                                    imageView.setImageResource(2131231630);
                                                    if (jh6.a0) {
                                                        i5 = am.M(11.0f);
                                                    } else {
                                                        i5 = 0;
                                                    }
                                                    int M3 = am.M(9.0f);
                                                    if (jh6.a0) {
                                                        M = 0;
                                                    } else {
                                                        M = am.M(11.0f);
                                                    }
                                                    imageView.setPadding(i5, M3, M, 0);
                                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                                    hxb.s(imageView, i11, null, mode);
                                                    TextView textView2 = new TextView(activity3);
                                                    hxb.X(textView2, i11, null);
                                                    textView2.setTextSize(1, 16.0f);
                                                    if (jh6.a0) {
                                                        i6 = 5;
                                                    } else {
                                                        i6 = 3;
                                                    }
                                                    textView2.setGravity(i6 | 48);
                                                    textView2.setText(am.V2(jh6.M0(2131751259, null)));
                                                    if (jh6.a0) {
                                                        linearLayout2.addView(textView2, b1f.o(-1, -2));
                                                        linearLayout2.addView(imageView, b1f.r(-2, -2, 5));
                                                    } else {
                                                        linearLayout2.addView(imageView, b1f.o(-2, -2));
                                                        linearLayout2.addView(textView2, b1f.o(-1, -2));
                                                    }
                                                    LinearLayout l = ku2.l(activity3, 0);
                                                    linearLayout.addView(l, b1f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                    ImageView imageView2 = new ImageView(activity3);
                                                    imageView2.setImageResource(2131231630);
                                                    if (jh6.a0) {
                                                        i7 = am.M(11.0f);
                                                    } else {
                                                        i7 = 0;
                                                    }
                                                    int M4 = am.M(9.0f);
                                                    if (jh6.a0) {
                                                        M2 = 0;
                                                    } else {
                                                        M2 = am.M(11.0f);
                                                    }
                                                    imageView2.setPadding(i7, M4, M2, 0);
                                                    hxb.s(imageView2, i11, null, mode);
                                                    TextView textView3 = new TextView(activity3);
                                                    hxb.X(textView3, i11, null);
                                                    textView3.setTextSize(1, 16.0f);
                                                    if (jh6.a0) {
                                                        i8 = 5;
                                                    } else {
                                                        i8 = 3;
                                                    }
                                                    textView3.setGravity(i8 | 48);
                                                    textView3.setText(am.V2(jh6.M0(2131751258, null)));
                                                    if (jh6.a0) {
                                                        l.addView(textView3, b1f.o(-1, -2));
                                                        i9 = 5;
                                                        l.addView(imageView2, b1f.r(-2, -2, 5));
                                                    } else {
                                                        i9 = 5;
                                                        l.addView(imageView2, b1f.o(-2, -2));
                                                        l.addView(textView3, b1f.o(-1, -2));
                                                    }
                                                    boolean equals2 = "PASSWORD_MISSING".equals(tL_error.text);
                                                    e eVar3 = eVar2;
                                                    if (equals2) {
                                                        alertDialog$Builder.j(jh6.M0(2131751250, null), new i6(eVar3, (byte) 4));
                                                        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                                    } else {
                                                        TextView textView4 = new TextView(activity3);
                                                        hxb.X(textView4, i11, null);
                                                        textView4.setTextSize(1, 16.0f);
                                                        if (!jh6.a0) {
                                                            i9 = 3;
                                                        }
                                                        gp9.q(textView4, i9 | 48, null, 2131751257);
                                                        linearLayout.addView(textView4, b1f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                        alertDialog$Builder.g(jh6.M0(2131747489, null), null);
                                                    }
                                                    s88 s88Var5 = s88Var3;
                                                    if (s88Var5 != null) {
                                                        s88Var5.showDialog(ceVar3);
                                                    } else {
                                                        eVar3.showDialog(ceVar3);
                                                    }
                                                }
                                            }, 8);
                                            return;
                                        }
                                        m54Var3.b = true;
                                        if (s88Var3 != null) {
                                            try {
                                                s88Var3.u0();
                                                s88Var3.finishFragment();
                                            } finally {
                                            }
                                        }
                                        skcVar3.a(tLObject, tL_error, tL_inputCheckPasswordSRP3);
                                    }
                                });
                                return;
                            }
                            ceVar2.dismiss();
                            m54Var2.f();
                        }
                    };
                    if (ykcVar != null) {
                        xkcVar.a((TLMethod) ykcVar.a(tL_inputCheckPasswordSRP));
                        return;
                    } else if (wv0Var != null) {
                        wv0Var.a(tL_inputCheckPasswordSRP, xkcVar);
                        return;
                    } else {
                        return;
                    }
                }
                m54Var.f();
                return;
            }
            m54Var.f();
        }
    }
}
