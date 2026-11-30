package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.os.SystemClock;
import android.text.SpannableString;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class n62 implements z89 {
    public final byte a = 0;
    public final kqb b;
    public final Object c;
    public final Object d;
    public final Object e;

    public n62(g72 g72Var, kqb kqbVar, s12 s12Var, Context context) {
        this.c = g72Var;
        this.b = kqbVar;
        this.d = s12Var;
        this.e = context;
    }

    @Override
    public final void e(int i, View view) {
        boolean z;
        boolean z2;
        boolean z3;
        byte b = this.a;
        int i2 = 1;
        int i3 = 0;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                g72 g72Var = (g72) obj3;
                s12 s12Var = (s12) obj2;
                Context context = (Context) obj;
                kh5 kh5Var = g72Var.E;
                boolean[] zArr = g72Var.M;
                tfc tfcVar = g72Var.O0;
                w62 w62Var = g72Var.w;
                s20 s20Var = g72Var.r;
                frb frbVar = g72Var.s;
                int i4 = g72Var.M0;
                kqb kqbVar = this.b;
                if (i == i4) {
                    az2 az2Var = new az2(g72Var.getContext(), kqbVar);
                    az2Var.f2 = new t05(g72Var);
                    ArrayList arrayList = g72Var.Q0;
                    az2Var.X1 = null;
                    az2Var.j2 = new HashSet(arrayList);
                    az2Var.show();
                    return;
                } else if (i == g72Var.J0) {
                    gv5 I = gv5.I(s12Var.c, kqbVar, view);
                    int i5 = 0;
                    while (true) {
                        int[] iArr = g72Var.U0;
                        if (i5 < iArr.length) {
                            int i6 = iArr[i5];
                            hvb a = hvb.a(i6);
                            int i7 = pqb.F8;
                            nrb.x(g72Var, a, i7, kqbVar, PorterDuff.Mode.SRC_IN);
                            I.a(0, a, sc6.G(i6 / 3600, "Hours", new Object[0]), null, i7, pqb.E8, new ig7(g72Var, i6, view, (byte) 16));
                            i5++;
                        } else {
                            I.b(2131232114, sc6.M0(2131746850, null), new co1(g72Var, context, view, kqbVar, (byte) 6), false);
                            I.t = false;
                            I.s = (short) 0;
                            I.c0();
                            return;
                        }
                    }
                } else if (i == g72Var.v0) {
                    g72Var.O();
                    return;
                } else {
                    boolean z4 = view instanceof lnb;
                    if (z4 || (view instanceof zj8)) {
                        boolean z5 = g72Var.d0;
                        y62 y62Var = g72Var.y;
                        if (y62Var != null) {
                            y62Var.f();
                        }
                        tfc[] tfcVarArr = g72Var.P0;
                        int length = tfcVarArr.length;
                        int i8 = 0;
                        while (true) {
                            if (i8 < length) {
                                tfc tfcVar2 = tfcVarArr[i8];
                                int i9 = i2;
                                if (i == tfcVar2.b) {
                                    boolean z6 = tfcVar2.a;
                                    z2 = !z6;
                                    tfcVar2.a = z2;
                                    int i10 = tfcVar.b;
                                    g72 g72Var2 = (g72) tfcVar.c;
                                    s20 s20Var2 = g72Var2.r;
                                    if (i == i10) {
                                        frbVar.setItemAnimator(w62Var);
                                        int i11 = tfcVar.b;
                                        if (i11 >= 0) {
                                            na9 L = g72Var2.s.L(i11);
                                            if (L != null) {
                                                View view2 = L.a;
                                                if (view2 instanceof zj8) {
                                                    ((zj8) view2).setDivider(z2);
                                                }
                                            }
                                            s20Var2.g(tfcVar.b);
                                        }
                                        if (!z6) {
                                            s20Var2.p(tfcVar.b + 1, i9);
                                        } else {
                                            s20Var2.q(tfcVar.b + i9, i9);
                                        }
                                        g72Var.m0();
                                    }
                                    z = true;
                                } else {
                                    i8++;
                                    i2 = 1;
                                }
                            } else {
                                z = false;
                                z2 = false;
                            }
                        }
                        if (!z) {
                            if (i == g72Var.C0) {
                                z2 = g72Var.b0;
                                g72Var.b0 = !z2;
                                g72Var.Q();
                            } else {
                                int i12 = g72Var.z0;
                                if (i == i12) {
                                    z2 = !g72Var.g0;
                                    g72Var.g0 = z2;
                                } else if (i == g72Var.D0) {
                                    if (!g72Var.d0 && !g72Var.b0) {
                                        g72Var.U = !g72Var.U;
                                    }
                                    z2 = g72Var.U;
                                } else if (i == g72Var.F0) {
                                    z2 = !g72Var.T;
                                    g72Var.T = z2;
                                } else if (i == g72Var.I0) {
                                    if (g72Var.V == 0 && g72Var.W == 0) {
                                        g72Var.V = 86400;
                                        g72Var.W = 0;
                                        int i13 = g72Var.J0;
                                        g72Var.m0();
                                        if (i13 < 0) {
                                            na9 L2 = frbVar.L(g72Var.I0);
                                            if (L2 != null) {
                                                View view3 = L2.a;
                                                if (view3 instanceof zj8) {
                                                    ((zj8) view3).setDivider(true);
                                                }
                                            }
                                            frbVar.setItemAnimator(w62Var);
                                            s20Var.p(g72Var.J0, 3);
                                        }
                                    } else {
                                        g72Var.V = 0;
                                        g72Var.W = 0;
                                        int i14 = g72Var.J0;
                                        g72Var.m0();
                                        frbVar.setItemAnimator(w62Var);
                                        s20Var.q(i14, 3);
                                        na9 L3 = frbVar.L(g72Var.I0);
                                        if (L3 != null) {
                                            View view4 = L3.a;
                                            if (view4 instanceof zj8) {
                                                ((zj8) view4).setDivider(false);
                                            }
                                        }
                                    }
                                    if (g72Var.V == 0 && g72Var.W == 0) {
                                        z3 = false;
                                    } else {
                                        z3 = true;
                                    }
                                    z2 = z3;
                                } else if (i == g72Var.E0) {
                                    z2 = !g72Var.S;
                                    g72Var.S = z2;
                                } else if (i == g72Var.A0) {
                                    z2 = !g72Var.h0;
                                    g72Var.h0 = z2;
                                    g72Var.m0();
                                    int i15 = g72Var.z0;
                                    if (i15 >= 0 && i12 < 0) {
                                        frbVar.setItemAnimator(w62Var);
                                        s20Var.i(g72Var.z0);
                                    } else if (i12 >= 0 && i15 < 0) {
                                        frbVar.setItemAnimator(w62Var);
                                        s20Var.s(i12);
                                    }
                                } else if (i == g72Var.G0) {
                                    boolean z7 = g72Var.c0;
                                    z2 = !z7;
                                    g72Var.c0 = z2;
                                    if (z7 && g72Var.d0) {
                                        boolean z8 = false;
                                        for (int i16 = 0; i16 < zArr.length; i16++) {
                                            if (z8) {
                                                zArr[i16] = false;
                                            } else if (zArr[i16]) {
                                                z8 = true;
                                            }
                                        }
                                    }
                                    int childCount = frbVar.getChildCount();
                                    for (int i17 = 0; i17 < childCount; i17++) {
                                        na9 U = frbVar.U(frbVar.getChildAt(i17));
                                        if (U.f == 5) {
                                            ((bk8) U.a).a.a(g72Var.c0, true);
                                        }
                                    }
                                } else if (i == g72Var.K0) {
                                    z2 = !g72Var.a0;
                                    g72Var.a0 = z2;
                                } else if (i == g72Var.H0) {
                                    if (!g72Var.f0) {
                                        frbVar.setItemAnimator(w62Var);
                                        z2 = !g72Var.d0;
                                        g72Var.d0 = z2;
                                        int i18 = g72Var.p0;
                                        g72Var.m0();
                                        if (g72Var.d0) {
                                            s20Var.p(g72Var.p0, 3);
                                        } else {
                                            s20Var.q(i18, 3);
                                        }
                                        s20Var.g(g72Var.B0);
                                        if (g72Var.d0) {
                                            g72Var.S = false;
                                            int i19 = g72Var.E0;
                                            if (i19 >= 0) {
                                                na9 L4 = frbVar.L(i19);
                                                if (L4 != null) {
                                                    ((zj8) L4.a).setChecked(false);
                                                } else {
                                                    s20Var.g(g72Var.E0);
                                                }
                                            }
                                        } else {
                                            int i20 = g72Var.E0;
                                            if (i20 >= 0 && frbVar.L(i20) == null) {
                                                s20Var.g(g72Var.E0);
                                            }
                                        }
                                        g72Var.Q();
                                        if (g72Var.d0 && !g72Var.c0) {
                                            boolean z9 = false;
                                            for (int i21 = 0; i21 < zArr.length; i21++) {
                                                if (z9) {
                                                    zArr[i21] = false;
                                                } else if (zArr[i21]) {
                                                    z9 = true;
                                                }
                                            }
                                        }
                                    } else {
                                        return;
                                    }
                                }
                            }
                        }
                        if (g72Var.e0 && !g72Var.d0) {
                            frbVar.getChildCount();
                            kh5Var.a();
                        }
                        for (int i22 = g72Var.u0; i22 < g72Var.u0 + g72Var.N; i22++) {
                            na9 L5 = frbVar.L(i22);
                            if (L5 != null) {
                                View view5 = L5.a;
                                if (view5 instanceof bk8) {
                                    bk8 bk8Var = (bk8) view5;
                                    bk8Var.n(g72Var.d0, true);
                                    bk8Var.r.a(zArr[i22 - g72Var.u0], z5);
                                    if (bk8Var.getTop() > gl.M(40.0f) && i == g72Var.H0 && !g72Var.e0) {
                                        kh5Var.setText(sc6.M0(2131746874, null));
                                        kh5Var.c(bk8Var.getCheckBox());
                                        g72Var.e0 = true;
                                    }
                                }
                            }
                        }
                        if (z4) {
                            ((lnb) view).setChecked(z2);
                        } else if (view instanceof zj8) {
                            ((zj8) view).setChecked(z2);
                        }
                        g72Var.S();
                        return;
                    }
                    return;
                }
                break;
            default:
                uy3 uy3Var = (uy3) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                e eVar = (e) obj;
                gy3 gy3Var = uy3Var.o1;
                if (arrayList2 != null && arrayList2.size() > 1) {
                    if (SystemClock.elapsedRealtime() - uy3Var.K1 >= 250) {
                        int i23 = 0;
                        while (true) {
                            ArrayList[] arrayListArr = gy3Var.c;
                            if (i3 < arrayListArr.length) {
                                int size = arrayListArr[i3].size();
                                if (gy3Var.c.length > 1) {
                                    size = Math.min(uy3Var.x1.J << 1, size);
                                }
                                i23 += size + 2;
                                if (i >= i23) {
                                    i3++;
                                }
                            }
                        }
                        ArrayList arrayList3 = gy3Var.b;
                        if (arrayList3 != null && i3 < arrayList3.size()) {
                            tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) gy3Var.b.get(i3);
                        }
                        if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                            ArrayList arrayList4 = new ArrayList();
                            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                            tL_inputStickerSetID.id = stickerSet.id;
                            tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                            arrayList4.add(tL_inputStickerSetID);
                            new hy3(uy3Var, eVar, uy3Var.getContext(), this.b, arrayList4).show();
                            return;
                        }
                        return;
                    }
                    return;
                }
                m8 m8Var = uy3Var.A1;
                if (m8Var != null) {
                    m8Var.d(true);
                    uy3Var.A1 = null;
                    return;
                } else if ((eVar instanceof cv1) && ((cv1) eVar).a0.getVisibility() == 0 && (view instanceof ny3)) {
                    gm gmVar = ((ny3) view).c;
                    try {
                        TLRPC.Document document = gmVar.document;
                        if (document == null) {
                            document = vl.e(uy3Var.a, gmVar.getDocumentId());
                        }
                        SpannableString spannableString = new SpannableString(y57.U(document));
                        spannableString.setSpan(gmVar, 0, spannableString.length(), 33);
                        ((cv1) eVar).a0.F0.getText().append((CharSequence) spannableString);
                        uy3Var.H0();
                        uy3Var.dismiss();
                    } catch (Exception unused) {
                    }
                    try {
                        view.performHapticFeedback(3, 1);
                        return;
                    } catch (Exception unused2) {
                        return;
                    }
                } else {
                    return;
                }
        }
    }

    public n62(uy3 uy3Var, ArrayList arrayList, e eVar, kqb kqbVar) {
        this.c = uy3Var;
        this.d = arrayList;
        this.e = eVar;
        this.b = kqbVar;
    }
}
