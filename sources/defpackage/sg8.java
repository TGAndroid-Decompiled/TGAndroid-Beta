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
public abstract class sg8 {
    public static void a(final int i, final zvc zvcVar, final kw0 kw0Var, final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, final rg8 rg8Var, final tvc tvcVar, final boolean z, final boolean z2, final w84 w84Var) {
        if (!w84Var.b) {
            final e S = LaunchActivity.S();
            if (S != null && S.getContext() != null) {
                final Activity parentActivity = S.getParentActivity();
                TLRPC.User f = ztc.h(i).f();
                if (parentActivity != null && f != null) {
                    final ee eeVar = new ee(3, null, S.getContext());
                    if (z2) {
                        eeVar.r(250L);
                    }
                    yvc yvcVar = new yvc() {
                        @Override
                        public final void a(Object obj) {
                            TLMethod tLMethod = (TLMethod) obj;
                            final w84 w84Var2 = w84Var;
                            boolean z3 = w84Var2.b;
                            final ee eeVar2 = eeVar;
                            if (!z3 && tLMethod != null) {
                                final int i2 = i;
                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                tc tcVar = new tc((byte) 0);
                                final kw0 kw0Var2 = kw0Var;
                                final rg8 rg8Var2 = rg8Var;
                                final tvc tvcVar2 = tvcVar;
                                final zvc zvcVar2 = zvcVar;
                                final Activity activity = parentActivity;
                                final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                                final e eVar = S;
                                final boolean z4 = z;
                                final boolean z5 = z2;
                                connectionsManager.sendRequestTyped(tLMethod, tcVar, new rvc() {
                                    @Override
                                    public final void a(Object obj2, Object obj3) {
                                        TLObject tLObject = (TLObject) obj2;
                                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                                        eeVar2.dismiss();
                                        final w84 w84Var3 = w84Var2;
                                        if (w84Var3.b) {
                                            return;
                                        }
                                        final rg8 rg8Var3 = rg8Var2;
                                        final tvc tvcVar3 = tvcVar2;
                                        TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP3 = tL_inputCheckPasswordSRP2;
                                        if (tL_error != null) {
                                            boolean equals = "PASSWORD_MISSING".equals(tL_error.text);
                                            final int i3 = i2;
                                            final zvc zvcVar3 = zvcVar2;
                                            final kw0 kw0Var3 = kw0Var2;
                                            final boolean z6 = z4;
                                            final boolean z7 = z5;
                                            if (!equals && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                                                if ("SRP_ID_INVALID".equals(tL_error.text)) {
                                                    ConnectionsManager.getInstance(i3).sendRequestTyped(new TL_account.getPassword(), new tc((byte) 0), new rvc() {
                                                        @Override
                                                        public final void a(Object obj4, Object obj5) {
                                                            kw0 kw0Var4;
                                                            zvc zvcVar4;
                                                            int i4;
                                                            rg8 rg8Var4;
                                                            TL_account.Password password = (TL_account.Password) obj4;
                                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                                                            w84 w84Var4 = w84.this;
                                                            if (w84Var4.b) {
                                                                return;
                                                            }
                                                            if (tL_error2 == null) {
                                                                rg8 rg8Var5 = rg8Var3;
                                                                int i5 = i3;
                                                                zvc zvcVar5 = zvcVar3;
                                                                kw0 kw0Var5 = kw0Var3;
                                                                tvc tvcVar4 = tvcVar3;
                                                                boolean z8 = z6;
                                                                boolean z9 = z7;
                                                                if (rg8Var5 == null) {
                                                                    rg8Var4 = new rg8(w84Var4);
                                                                    rg8Var4.setCurrentAccount(i5);
                                                                    kw0Var4 = kw0Var5;
                                                                    zvcVar4 = zvcVar5;
                                                                    i4 = i5;
                                                                    mg8 mg8Var = new mg8(i4, zvcVar4, kw0Var4, rg8Var4, tvcVar4, z8, z9, w84Var4, (byte) 1);
                                                                    rg8Var4.c0 = (byte) 1;
                                                                    rg8Var4.e0 = mg8Var;
                                                                    rg8Var4.F0(new w37(w84Var4, z8, rg8Var4, (byte) 11));
                                                                } else {
                                                                    kw0Var4 = kw0Var5;
                                                                    zvcVar4 = zvcVar5;
                                                                    i4 = i5;
                                                                    rg8Var4 = rg8Var5;
                                                                }
                                                                rg8Var4.H = password;
                                                                TwoStepVerificationActivity.m0(password);
                                                                sg8.a(i4, zvcVar4, kw0Var4, rg8Var4.l0(), rg8Var4, tvcVar4, z8, z9, w84Var4);
                                                                return;
                                                            }
                                                            w84Var4.f();
                                                        }
                                                    }, 8);
                                                    return;
                                                }
                                                w84Var3.c = true;
                                                if (rg8Var3 != null) {
                                                    try {
                                                        rg8Var3.B0();
                                                        rg8Var3.finishFragment();
                                                    } finally {
                                                    }
                                                }
                                                tvcVar3.a(tLObject, tL_error, tL_inputCheckPasswordSRP3);
                                                return;
                                            }
                                            if (rg8Var3 != null) {
                                                rg8Var3.B0();
                                            }
                                            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i3);
                                            TL_account.getPassword getpassword = new TL_account.getPassword();
                                            tc tcVar2 = new tc((byte) 0);
                                            final Activity activity2 = activity;
                                            final e eVar2 = eVar;
                                            connectionsManager2.sendRequestTyped(getpassword, tcVar2, new rvc() {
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
                                                    w84 w84Var4 = w84.this;
                                                    if (w84Var4.b) {
                                                        return;
                                                    }
                                                    if (tL_error2 == null) {
                                                        rg8 rg8Var4 = new rg8(w84Var4);
                                                        int i10 = i3;
                                                        rg8Var4.setCurrentAccount(i10);
                                                        zvc zvcVar4 = zvcVar3;
                                                        kw0 kw0Var4 = kw0Var3;
                                                        tvc tvcVar4 = tvcVar3;
                                                        boolean z8 = z6;
                                                        mg8 mg8Var = new mg8(i10, zvcVar4, kw0Var4, rg8Var4, tvcVar4, z8, z7, w84Var4, (byte) 0);
                                                        rg8Var4.c0 = (byte) 1;
                                                        rg8Var4.e0 = mg8Var;
                                                        rg8Var4.H = password;
                                                        rg8Var4.I = false;
                                                        e S2 = LaunchActivity.S();
                                                        if (S2 != 0 && S2.getContext() != null) {
                                                            if (z8) {
                                                                ?? obj6 = new Object();
                                                                obj6.a = true;
                                                                S2.showAsSheet(rg8Var4, obj6);
                                                                return;
                                                            }
                                                            S2.presentFragment(rg8Var4);
                                                            return;
                                                        }
                                                        w84Var4.f();
                                                        return;
                                                    }
                                                    w84Var4.f();
                                                    Activity activity3 = activity2;
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity3);
                                                    String M0 = on6.M0(2131751256, null);
                                                    ee eeVar3 = alertDialog$Builder.a;
                                                    eeVar3.V = M0;
                                                    LinearLayout linearLayout = new LinearLayout(activity3);
                                                    linearLayout.setPadding(cm.M(24.0f), cm.M(2.0f), cm.M(24.0f), 0);
                                                    linearLayout.setOrientation(1);
                                                    alertDialog$Builder.n(linearLayout);
                                                    TextView textView = new TextView(activity3);
                                                    int i11 = j6c.d5;
                                                    m7c.X(textView, i11, null);
                                                    textView.setTextSize(1, 16.0f);
                                                    if (on6.a0) {
                                                        i4 = 5;
                                                    } else {
                                                        i4 = 3;
                                                    }
                                                    textView.setGravity(i4 | 48);
                                                    textView.setText(cm.V2(on6.M0(2131742283, null)));
                                                    linearLayout.addView(textView, zdf.o(-1, -2));
                                                    LinearLayout linearLayout2 = new LinearLayout(activity3);
                                                    linearLayout2.setOrientation(0);
                                                    linearLayout.addView(linearLayout2, zdf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                    ImageView imageView = new ImageView(activity3);
                                                    imageView.setImageResource(2131231632);
                                                    if (on6.a0) {
                                                        i5 = cm.M(11.0f);
                                                    } else {
                                                        i5 = 0;
                                                    }
                                                    int M3 = cm.M(9.0f);
                                                    if (on6.a0) {
                                                        M = 0;
                                                    } else {
                                                        M = cm.M(11.0f);
                                                    }
                                                    imageView.setPadding(i5, M3, M, 0);
                                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                                    m7c.s(imageView, i11, null, mode);
                                                    TextView textView2 = new TextView(activity3);
                                                    m7c.X(textView2, i11, null);
                                                    textView2.setTextSize(1, 16.0f);
                                                    if (on6.a0) {
                                                        i6 = 5;
                                                    } else {
                                                        i6 = 3;
                                                    }
                                                    textView2.setGravity(i6 | 48);
                                                    textView2.setText(cm.V2(on6.M0(2131751259, null)));
                                                    if (on6.a0) {
                                                        linearLayout2.addView(textView2, zdf.o(-1, -2));
                                                        linearLayout2.addView(imageView, zdf.r(-2, -2, 5));
                                                    } else {
                                                        linearLayout2.addView(imageView, zdf.o(-2, -2));
                                                        linearLayout2.addView(textView2, zdf.o(-1, -2));
                                                    }
                                                    LinearLayout m = nk4.m(activity3, 0);
                                                    linearLayout.addView(m, zdf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                    ImageView imageView2 = new ImageView(activity3);
                                                    imageView2.setImageResource(2131231632);
                                                    if (on6.a0) {
                                                        i7 = cm.M(11.0f);
                                                    } else {
                                                        i7 = 0;
                                                    }
                                                    int M4 = cm.M(9.0f);
                                                    if (on6.a0) {
                                                        M2 = 0;
                                                    } else {
                                                        M2 = cm.M(11.0f);
                                                    }
                                                    imageView2.setPadding(i7, M4, M2, 0);
                                                    m7c.s(imageView2, i11, null, mode);
                                                    TextView textView3 = new TextView(activity3);
                                                    m7c.X(textView3, i11, null);
                                                    textView3.setTextSize(1, 16.0f);
                                                    if (on6.a0) {
                                                        i8 = 5;
                                                    } else {
                                                        i8 = 3;
                                                    }
                                                    textView3.setGravity(i8 | 48);
                                                    textView3.setText(cm.V2(on6.M0(2131751258, null)));
                                                    if (on6.a0) {
                                                        m.addView(textView3, zdf.o(-1, -2));
                                                        i9 = 5;
                                                        m.addView(imageView2, zdf.r(-2, -2, 5));
                                                    } else {
                                                        i9 = 5;
                                                        m.addView(imageView2, zdf.o(-2, -2));
                                                        m.addView(textView3, zdf.o(-1, -2));
                                                    }
                                                    boolean equals2 = "PASSWORD_MISSING".equals(tL_error.text);
                                                    e eVar3 = eVar2;
                                                    if (equals2) {
                                                        alertDialog$Builder.j(on6.M0(2131751250, null), new i6(eVar3, (byte) 4));
                                                        alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                                    } else {
                                                        TextView textView4 = new TextView(activity3);
                                                        m7c.X(textView4, i11, null);
                                                        textView4.setTextSize(1, 16.0f);
                                                        if (!on6.a0) {
                                                            i9 = 3;
                                                        }
                                                        le9.q(textView4, i9 | 48, null, 2131751257);
                                                        linearLayout.addView(textView4, zdf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                        alertDialog$Builder.g(on6.M0(2131747437, null), null);
                                                    }
                                                    rg8 rg8Var5 = rg8Var3;
                                                    if (rg8Var5 != null) {
                                                        rg8Var5.showDialog(eeVar3);
                                                    } else {
                                                        eVar3.showDialog(eeVar3);
                                                    }
                                                }
                                            }, 8);
                                            return;
                                        }
                                        w84Var3.c = true;
                                        if (rg8Var3 != null) {
                                            try {
                                                rg8Var3.B0();
                                                rg8Var3.finishFragment();
                                            } finally {
                                            }
                                        }
                                        tvcVar3.a(tLObject, tL_error, tL_inputCheckPasswordSRP3);
                                    }
                                });
                                return;
                            }
                            eeVar2.dismiss();
                            w84Var2.f();
                        }
                    };
                    if (zvcVar != null) {
                        yvcVar.a((TLMethod) zvcVar.a(tL_inputCheckPasswordSRP));
                        return;
                    } else if (kw0Var != null) {
                        kw0Var.a(tL_inputCheckPasswordSRP, yvcVar);
                        return;
                    } else {
                        return;
                    }
                }
                w84Var.f();
                return;
            }
            w84Var.f();
        }
    }
}
