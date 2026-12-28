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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public abstract class ba8 {
    public static void a(final int i, final e8f e8fVar, final ew0 ew0Var, final y2c y2cVar, final aa8 aa8Var, final y7f y7fVar, final boolean z, final boolean z2, final h64 h64Var) {
        if (!h64Var.b) {
            final e T = LaunchActivity.T();
            if (T != null && T.getContext() != null) {
                final Activity parentActivity = T.getParentActivity();
                qzc f = b6f.h(i).f();
                if (parentActivity != null && f != null) {
                    final ze zeVar = new ze(3, null, T.getContext());
                    if (z2) {
                        zeVar.r(250L);
                    }
                    d8f d8fVar = new d8f() {
                        @Override
                        public final void a(Object obj) {
                            TLMethod tLMethod = (TLMethod) obj;
                            final h64 h64Var2 = h64Var;
                            boolean z3 = h64Var2.b;
                            final ze zeVar2 = zeVar;
                            if (!z3 && tLMethod != null) {
                                final int i2 = i;
                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                lc lcVar = new lc((byte) 0);
                                final ew0 ew0Var2 = ew0Var;
                                final aa8 aa8Var2 = aa8Var;
                                final y2c y2cVar2 = y2cVar;
                                final y7f y7fVar2 = y7fVar;
                                final e8f e8fVar2 = e8fVar;
                                final Activity activity = parentActivity;
                                final e eVar = T;
                                final boolean z4 = z;
                                final boolean z5 = z2;
                                connectionsManager.sendRequestTyped(tLMethod, lcVar, new w7f() {
                                    @Override
                                    public final void a(Object obj2, Object obj3) {
                                        TLObject tLObject = (TLObject) obj2;
                                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                                        zeVar2.dismiss();
                                        final h64 h64Var3 = h64Var2;
                                        if (h64Var3.b) {
                                            return;
                                        }
                                        final aa8 aa8Var3 = aa8Var2;
                                        final y7f y7fVar3 = y7fVar2;
                                        y2c y2cVar3 = y2cVar2;
                                        if (tL_error != null) {
                                            boolean equals = "PASSWORD_MISSING".equals(tL_error.text);
                                            final int i3 = i2;
                                            final e8f e8fVar3 = e8fVar2;
                                            final ew0 ew0Var3 = ew0Var2;
                                            final boolean z6 = z4;
                                            final boolean z7 = z5;
                                            if (!equals && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                                                if ("SRP_ID_INVALID".equals(tL_error.text)) {
                                                    ConnectionsManager.getInstance(i3).sendRequestTyped(new TLMethod(), new lc((byte) 0), new w7f() {
                                                        @Override
                                                        public final void a(Object obj4, Object obj5) {
                                                            ew0 ew0Var4;
                                                            e8f e8fVar4;
                                                            int i4;
                                                            aa8 aa8Var4;
                                                            p3d p3dVar = (p3d) obj4;
                                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                                                            h64 h64Var4 = h64.this;
                                                            if (h64Var4.b) {
                                                                return;
                                                            }
                                                            if (tL_error2 == null) {
                                                                aa8 aa8Var5 = aa8Var3;
                                                                int i5 = i3;
                                                                e8f e8fVar5 = e8fVar3;
                                                                ew0 ew0Var5 = ew0Var3;
                                                                y7f y7fVar4 = y7fVar3;
                                                                boolean z8 = z6;
                                                                boolean z9 = z7;
                                                                if (aa8Var5 == null) {
                                                                    aa8Var4 = new aa8(h64Var4);
                                                                    aa8Var4.setCurrentAccount(i5);
                                                                    ew0Var4 = ew0Var5;
                                                                    e8fVar4 = e8fVar5;
                                                                    i4 = i5;
                                                                    v98 v98Var = new v98(i4, e8fVar4, ew0Var4, aa8Var4, y7fVar4, z8, z9, h64Var4, (byte) 0);
                                                                    aa8Var4.c0 = (byte) 1;
                                                                    aa8Var4.e0 = v98Var;
                                                                    aa8Var4.F0(new dy6(h64Var4, z8, aa8Var4, (byte) 11));
                                                                } else {
                                                                    ew0Var4 = ew0Var5;
                                                                    e8fVar4 = e8fVar5;
                                                                    i4 = i5;
                                                                    aa8Var4 = aa8Var5;
                                                                }
                                                                aa8Var4.H = p3dVar;
                                                                TwoStepVerificationActivity.n0(p3dVar);
                                                                ba8.a(i4, e8fVar4, ew0Var4, aa8Var4.m0(), aa8Var4, y7fVar4, z8, z9, h64Var4);
                                                                return;
                                                            }
                                                            h64Var4.f();
                                                        }
                                                    }, 8);
                                                    return;
                                                }
                                                h64Var3.c = true;
                                                if (aa8Var3 != null) {
                                                    try {
                                                        aa8Var3.B0();
                                                        aa8Var3.finishFragment();
                                                    } finally {
                                                    }
                                                }
                                                y7fVar3.a(tLObject, tL_error, y2cVar3);
                                                return;
                                            }
                                            if (aa8Var3 != null) {
                                                aa8Var3.B0();
                                            }
                                            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i3);
                                            TLMethod tLMethod2 = new TLMethod();
                                            lc lcVar2 = new lc((byte) 0);
                                            final Activity activity2 = activity;
                                            final e eVar2 = eVar;
                                            connectionsManager2.sendRequestTyped(tLMethod2, lcVar2, new w7f() {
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
                                                    p3d p3dVar = (p3d) obj4;
                                                    TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                                                    h64 h64Var4 = h64.this;
                                                    if (h64Var4.b) {
                                                        return;
                                                    }
                                                    if (tL_error2 == null) {
                                                        aa8 aa8Var4 = new aa8(h64Var4);
                                                        int i10 = i3;
                                                        aa8Var4.setCurrentAccount(i10);
                                                        e8f e8fVar4 = e8fVar3;
                                                        ew0 ew0Var4 = ew0Var3;
                                                        y7f y7fVar4 = y7fVar3;
                                                        boolean z8 = z6;
                                                        v98 v98Var = new v98(i10, e8fVar4, ew0Var4, aa8Var4, y7fVar4, z8, z7, h64Var4, (byte) 1);
                                                        aa8Var4.c0 = (byte) 1;
                                                        aa8Var4.e0 = v98Var;
                                                        aa8Var4.H = p3dVar;
                                                        aa8Var4.I = false;
                                                        e T2 = LaunchActivity.T();
                                                        if (T2 != 0 && T2.getContext() != null) {
                                                            if (z8) {
                                                                ?? obj6 = new Object();
                                                                obj6.a = true;
                                                                T2.showAsSheet(aa8Var4, obj6);
                                                                return;
                                                            }
                                                            T2.presentFragment(aa8Var4);
                                                            return;
                                                        }
                                                        h64Var4.f();
                                                        return;
                                                    }
                                                    h64Var4.f();
                                                    Activity activity3 = activity2;
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity3);
                                                    String M0 = ki6.M0(2131751220, null);
                                                    ze zeVar3 = alertDialog$Builder.a;
                                                    zeVar3.V = M0;
                                                    LinearLayout linearLayout = new LinearLayout(activity3);
                                                    linearLayout.setPadding(nm.M(24.0f), nm.M(2.0f), nm.M(24.0f), 0);
                                                    linearLayout.setOrientation(1);
                                                    alertDialog$Builder.n(linearLayout);
                                                    TextView textView = new TextView(activity3);
                                                    int i11 = aje.d5;
                                                    cke.X(textView, i11, null);
                                                    textView.setTextSize(1, 16.0f);
                                                    if (ki6.a0) {
                                                        i4 = 5;
                                                    } else {
                                                        i4 = 3;
                                                    }
                                                    textView.setGravity(i4 | 48);
                                                    textView.setText(nm.X2(ki6.M0(2131742210, null)));
                                                    linearLayout.addView(textView, nqh.o(-1, -2));
                                                    LinearLayout linearLayout2 = new LinearLayout(activity3);
                                                    linearLayout2.setOrientation(0);
                                                    linearLayout.addView(linearLayout2, nqh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                    ImageView imageView = new ImageView(activity3);
                                                    imageView.setImageResource(2131231633);
                                                    if (ki6.a0) {
                                                        i5 = nm.M(11.0f);
                                                    } else {
                                                        i5 = 0;
                                                    }
                                                    int M3 = nm.M(9.0f);
                                                    if (ki6.a0) {
                                                        M = 0;
                                                    } else {
                                                        M = nm.M(11.0f);
                                                    }
                                                    imageView.setPadding(i5, M3, M, 0);
                                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                                    cke.s(imageView, i11, null, mode);
                                                    TextView textView2 = new TextView(activity3);
                                                    cke.X(textView2, i11, null);
                                                    textView2.setTextSize(1, 16.0f);
                                                    if (ki6.a0) {
                                                        i6 = 5;
                                                    } else {
                                                        i6 = 3;
                                                    }
                                                    textView2.setGravity(i6 | 48);
                                                    textView2.setText(nm.X2(ki6.M0(2131751223, null)));
                                                    if (ki6.a0) {
                                                        linearLayout2.addView(textView2, nqh.o(-1, -2));
                                                        linearLayout2.addView(imageView, nqh.r(-2, -2, 5));
                                                    } else {
                                                        linearLayout2.addView(imageView, nqh.o(-2, -2));
                                                        linearLayout2.addView(textView2, nqh.o(-1, -2));
                                                    }
                                                    LinearLayout m = rh4.m(activity3, 0);
                                                    linearLayout.addView(m, nqh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                    ImageView imageView2 = new ImageView(activity3);
                                                    imageView2.setImageResource(2131231633);
                                                    if (ki6.a0) {
                                                        i7 = nm.M(11.0f);
                                                    } else {
                                                        i7 = 0;
                                                    }
                                                    int M4 = nm.M(9.0f);
                                                    if (ki6.a0) {
                                                        M2 = 0;
                                                    } else {
                                                        M2 = nm.M(11.0f);
                                                    }
                                                    imageView2.setPadding(i7, M4, M2, 0);
                                                    cke.s(imageView2, i11, null, mode);
                                                    TextView textView3 = new TextView(activity3);
                                                    cke.X(textView3, i11, null);
                                                    textView3.setTextSize(1, 16.0f);
                                                    if (ki6.a0) {
                                                        i8 = 5;
                                                    } else {
                                                        i8 = 3;
                                                    }
                                                    textView3.setGravity(i8 | 48);
                                                    textView3.setText(nm.X2(ki6.M0(2131751222, null)));
                                                    if (ki6.a0) {
                                                        m.addView(textView3, nqh.o(-1, -2));
                                                        m.addView(imageView2, nqh.r(-2, -2, 5));
                                                    } else {
                                                        m.addView(imageView2, nqh.o(-2, -2));
                                                        m.addView(textView3, nqh.o(-1, -2));
                                                    }
                                                    boolean equals2 = "PASSWORD_MISSING".equals(tL_error.text);
                                                    e eVar3 = eVar2;
                                                    if (equals2) {
                                                        alertDialog$Builder.j(ki6.M0(2131751214, null), new h6(eVar3, (byte) 5));
                                                        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                                                    } else {
                                                        TextView textView4 = new TextView(activity3);
                                                        cke.X(textView4, i11, null);
                                                        textView4.setTextSize(1, 16.0f);
                                                        if (ki6.a0) {
                                                            i9 = 5;
                                                        } else {
                                                            i9 = 3;
                                                        }
                                                        g59.p(textView4, i9 | 48, null, 2131751221);
                                                        linearLayout.addView(textView4, nqh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                        alertDialog$Builder.g(ki6.M0(2131747396, null), null);
                                                    }
                                                    aa8 aa8Var5 = aa8Var3;
                                                    if (aa8Var5 != null) {
                                                        aa8Var5.showDialog(zeVar3);
                                                    } else {
                                                        eVar3.showDialog(zeVar3);
                                                    }
                                                }
                                            }, 8);
                                            return;
                                        }
                                        h64Var3.c = true;
                                        if (aa8Var3 != null) {
                                            try {
                                                aa8Var3.B0();
                                                aa8Var3.finishFragment();
                                            } finally {
                                            }
                                        }
                                        y7fVar3.a(tLObject, tL_error, y2cVar3);
                                    }
                                });
                                return;
                            }
                            zeVar2.dismiss();
                            h64Var2.f();
                        }
                    };
                    if (e8fVar != null) {
                        d8fVar.a((TLMethod) e8fVar.a(y2cVar));
                        return;
                    } else if (ew0Var != null) {
                        ew0Var.a(y2cVar, d8fVar);
                        return;
                    } else {
                        return;
                    }
                }
                h64Var.f();
                return;
            }
            h64Var.f();
        }
    }
}
