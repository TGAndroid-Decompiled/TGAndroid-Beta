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
public abstract class d98 {
    public static void a(final int i, final hlc hlcVar, final wv0 wv0Var, final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, final c98 c98Var, final blc blcVar, final boolean z, final boolean z2, final o54 o54Var) {
        if (!o54Var.a) {
            final e S = LaunchActivity.S();
            if (S != null && S.getContext() != null) {
                final Activity parentActivity = S.getParentActivity();
                TLRPC.User f = njc.h(i).f();
                if (parentActivity != null && f != null) {
                    final de deVar = new de(3, null, S.getContext());
                    if (z2) {
                        deVar.r(250L);
                    }
                    glc glcVar = new glc() {
                        @Override
                        public final void a(Object obj) {
                            TLMethod tLMethod = (TLMethod) obj;
                            final o54 o54Var2 = o54Var;
                            boolean z3 = o54Var2.a;
                            final de deVar2 = deVar;
                            if (!z3 && tLMethod != null) {
                                final int i2 = i;
                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                tc tcVar = new tc((byte) 0);
                                final wv0 wv0Var2 = wv0Var;
                                final c98 c98Var2 = c98Var;
                                final blc blcVar2 = blcVar;
                                final hlc hlcVar2 = hlcVar;
                                final Activity activity = parentActivity;
                                final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                                final e eVar = S;
                                final boolean z4 = z;
                                final boolean z5 = z2;
                                connectionsManager.sendRequestTyped(tLMethod, tcVar, new zkc() {
                                    @Override
                                    public final void a(Object obj2, Object obj3) {
                                        TLObject tLObject = (TLObject) obj2;
                                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                                        deVar2.dismiss();
                                        final o54 o54Var3 = o54Var2;
                                        if (o54Var3.a) {
                                            return;
                                        }
                                        final c98 c98Var3 = c98Var2;
                                        final blc blcVar3 = blcVar2;
                                        TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP3 = tL_inputCheckPasswordSRP2;
                                        if (tL_error != null) {
                                            boolean equals = "PASSWORD_MISSING".equals(tL_error.text);
                                            final int i3 = i2;
                                            final hlc hlcVar3 = hlcVar2;
                                            final wv0 wv0Var3 = wv0Var2;
                                            final boolean z6 = z4;
                                            final boolean z7 = z5;
                                            if (!equals && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                                                if ("SRP_ID_INVALID".equals(tL_error.text)) {
                                                    ConnectionsManager.getInstance(i3).sendRequestTyped(new TL_account.getPassword(), new tc((byte) 0), new zkc() {
                                                        @Override
                                                        public final void a(Object obj4, Object obj5) {
                                                            wv0 wv0Var4;
                                                            hlc hlcVar4;
                                                            int i4;
                                                            c98 c98Var4;
                                                            TL_account.Password password = (TL_account.Password) obj4;
                                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                                                            o54 o54Var4 = o54.this;
                                                            if (o54Var4.a) {
                                                                return;
                                                            }
                                                            if (tL_error2 == null) {
                                                                c98 c98Var5 = c98Var3;
                                                                int i5 = i3;
                                                                hlc hlcVar5 = hlcVar3;
                                                                wv0 wv0Var5 = wv0Var3;
                                                                blc blcVar4 = blcVar3;
                                                                boolean z8 = z6;
                                                                boolean z9 = z7;
                                                                if (c98Var5 == null) {
                                                                    c98Var4 = new c98(o54Var4);
                                                                    c98Var4.setCurrentAccount(i5);
                                                                    wv0Var4 = wv0Var5;
                                                                    hlcVar4 = hlcVar5;
                                                                    i4 = i5;
                                                                    x88 x88Var = new x88(i4, hlcVar4, wv0Var4, c98Var4, blcVar4, z8, z9, o54Var4, (byte) 1);
                                                                    c98Var4.a0 = (byte) 1;
                                                                    c98Var4.c0 = x88Var;
                                                                    c98Var4.x0(new ox6(o54Var4, z8, c98Var4, (byte) 11));
                                                                } else {
                                                                    wv0Var4 = wv0Var5;
                                                                    hlcVar4 = hlcVar5;
                                                                    i4 = i5;
                                                                    c98Var4 = c98Var5;
                                                                }
                                                                c98Var4.J = password;
                                                                TwoStepVerificationActivity.f0(password);
                                                                d98.a(i4, hlcVar4, wv0Var4, c98Var4.e0(), c98Var4, blcVar4, z8, z9, o54Var4);
                                                                return;
                                                            }
                                                            o54Var4.f();
                                                        }
                                                    }, 8);
                                                    return;
                                                }
                                                o54Var3.b = true;
                                                if (c98Var3 != null) {
                                                    try {
                                                        c98Var3.t0();
                                                        c98Var3.finishFragment();
                                                    } finally {
                                                    }
                                                }
                                                blcVar3.a(tLObject, tL_error, tL_inputCheckPasswordSRP3);
                                                return;
                                            }
                                            if (c98Var3 != null) {
                                                c98Var3.t0();
                                            }
                                            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i3);
                                            TL_account.getPassword getpassword = new TL_account.getPassword();
                                            tc tcVar2 = new tc((byte) 0);
                                            final Activity activity2 = activity;
                                            final e eVar2 = eVar;
                                            connectionsManager2.sendRequestTyped(getpassword, tcVar2, new zkc() {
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
                                                    o54 o54Var4 = o54.this;
                                                    if (o54Var4.a) {
                                                        return;
                                                    }
                                                    if (tL_error2 == null) {
                                                        c98 c98Var4 = new c98(o54Var4);
                                                        int i10 = i3;
                                                        c98Var4.setCurrentAccount(i10);
                                                        hlc hlcVar4 = hlcVar3;
                                                        wv0 wv0Var4 = wv0Var3;
                                                        blc blcVar4 = blcVar3;
                                                        boolean z8 = z6;
                                                        x88 x88Var = new x88(i10, hlcVar4, wv0Var4, c98Var4, blcVar4, z8, z7, o54Var4, (byte) 0);
                                                        c98Var4.a0 = (byte) 1;
                                                        c98Var4.c0 = x88Var;
                                                        c98Var4.J = password;
                                                        c98Var4.K = false;
                                                        e S2 = LaunchActivity.S();
                                                        if (S2 != 0 && S2.getContext() != null) {
                                                            if (z8) {
                                                                ?? obj6 = new Object();
                                                                obj6.a = true;
                                                                S2.showAsSheet(c98Var4, obj6);
                                                                return;
                                                            }
                                                            S2.presentFragment(c98Var4);
                                                            return;
                                                        }
                                                        o54Var4.f();
                                                        return;
                                                    }
                                                    o54Var4.f();
                                                    Activity activity3 = activity2;
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity3);
                                                    String M0 = kh6.M0(2131751255, null);
                                                    de deVar3 = alertDialog$Builder.a;
                                                    deVar3.S = M0;
                                                    LinearLayout linearLayout = new LinearLayout(activity3);
                                                    linearLayout.setPadding(bm.M(24.0f), bm.M(2.0f), bm.M(24.0f), 0);
                                                    linearLayout.setOrientation(1);
                                                    alertDialog$Builder.n(linearLayout);
                                                    TextView textView = new TextView(activity3);
                                                    int i11 = nwb.j5;
                                                    lxb.X(textView, i11, null);
                                                    textView.setTextSize(1, 16.0f);
                                                    if (kh6.a0) {
                                                        i4 = 5;
                                                    } else {
                                                        i4 = 3;
                                                    }
                                                    textView.setGravity(i4 | 48);
                                                    textView.setText(bm.V2(kh6.M0(2131742355, null)));
                                                    linearLayout.addView(textView, k1f.o(-1, -2));
                                                    LinearLayout linearLayout2 = new LinearLayout(activity3);
                                                    linearLayout2.setOrientation(0);
                                                    linearLayout.addView(linearLayout2, k1f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                    ImageView imageView = new ImageView(activity3);
                                                    imageView.setImageResource(2131231630);
                                                    if (kh6.a0) {
                                                        i5 = bm.M(11.0f);
                                                    } else {
                                                        i5 = 0;
                                                    }
                                                    int M3 = bm.M(9.0f);
                                                    if (kh6.a0) {
                                                        M = 0;
                                                    } else {
                                                        M = bm.M(11.0f);
                                                    }
                                                    imageView.setPadding(i5, M3, M, 0);
                                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                                    lxb.s(imageView, i11, null, mode);
                                                    TextView textView2 = new TextView(activity3);
                                                    lxb.X(textView2, i11, null);
                                                    textView2.setTextSize(1, 16.0f);
                                                    if (kh6.a0) {
                                                        i6 = 5;
                                                    } else {
                                                        i6 = 3;
                                                    }
                                                    textView2.setGravity(i6 | 48);
                                                    textView2.setText(bm.V2(kh6.M0(2131751258, null)));
                                                    if (kh6.a0) {
                                                        linearLayout2.addView(textView2, k1f.o(-1, -2));
                                                        linearLayout2.addView(imageView, k1f.r(-2, -2, 5));
                                                    } else {
                                                        linearLayout2.addView(imageView, k1f.o(-2, -2));
                                                        linearLayout2.addView(textView2, k1f.o(-1, -2));
                                                    }
                                                    LinearLayout l = lu2.l(activity3, 0);
                                                    linearLayout.addView(l, k1f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                    ImageView imageView2 = new ImageView(activity3);
                                                    imageView2.setImageResource(2131231630);
                                                    if (kh6.a0) {
                                                        i7 = bm.M(11.0f);
                                                    } else {
                                                        i7 = 0;
                                                    }
                                                    int M4 = bm.M(9.0f);
                                                    if (kh6.a0) {
                                                        M2 = 0;
                                                    } else {
                                                        M2 = bm.M(11.0f);
                                                    }
                                                    imageView2.setPadding(i7, M4, M2, 0);
                                                    lxb.s(imageView2, i11, null, mode);
                                                    TextView textView3 = new TextView(activity3);
                                                    lxb.X(textView3, i11, null);
                                                    textView3.setTextSize(1, 16.0f);
                                                    if (kh6.a0) {
                                                        i8 = 5;
                                                    } else {
                                                        i8 = 3;
                                                    }
                                                    textView3.setGravity(i8 | 48);
                                                    textView3.setText(bm.V2(kh6.M0(2131751257, null)));
                                                    if (kh6.a0) {
                                                        l.addView(textView3, k1f.o(-1, -2));
                                                        l.addView(imageView2, k1f.r(-2, -2, 5));
                                                    } else {
                                                        l.addView(imageView2, k1f.o(-2, -2));
                                                        l.addView(textView3, k1f.o(-1, -2));
                                                    }
                                                    boolean equals2 = "PASSWORD_MISSING".equals(tL_error.text);
                                                    e eVar3 = eVar2;
                                                    if (equals2) {
                                                        alertDialog$Builder.j(kh6.M0(2131751249, null), new i6(eVar3, (byte) 5));
                                                        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                                                    } else {
                                                        TextView textView4 = new TextView(activity3);
                                                        lxb.X(textView4, i11, null);
                                                        textView4.setTextSize(1, 16.0f);
                                                        if (kh6.a0) {
                                                            i9 = 5;
                                                        } else {
                                                            i9 = 3;
                                                        }
                                                        op9.q(textView4, i9 | 48, null, 2131751256);
                                                        linearLayout.addView(textView4, k1f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                        alertDialog$Builder.g(kh6.M0(2131747497, null), null);
                                                    }
                                                    c98 c98Var5 = c98Var3;
                                                    if (c98Var5 != null) {
                                                        c98Var5.showDialog(deVar3);
                                                    } else {
                                                        eVar3.showDialog(deVar3);
                                                    }
                                                }
                                            }, 8);
                                            return;
                                        }
                                        o54Var3.b = true;
                                        if (c98Var3 != null) {
                                            try {
                                                c98Var3.t0();
                                                c98Var3.finishFragment();
                                            } finally {
                                            }
                                        }
                                        blcVar3.a(tLObject, tL_error, tL_inputCheckPasswordSRP3);
                                    }
                                });
                                return;
                            }
                            deVar2.dismiss();
                            o54Var2.f();
                        }
                    };
                    if (hlcVar != null) {
                        glcVar.a((TLMethod) hlcVar.a(tL_inputCheckPasswordSRP));
                        return;
                    } else if (wv0Var != null) {
                        wv0Var.a(tL_inputCheckPasswordSRP, glcVar);
                        return;
                    } else {
                        return;
                    }
                }
                o54Var.f();
                return;
            }
            o54Var.f();
        }
    }
}
