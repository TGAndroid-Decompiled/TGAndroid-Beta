package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.os.SystemClock;
import android.text.SpannableString;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class v72 implements qg9 {
    public final byte a = 1;
    public final ule b;
    public final Object c;
    public final Object d;
    public final Object e;

    public v72(p82 p82Var, ule uleVar, w22 w22Var, Context context) {
        this.c = p82Var;
        this.b = uleVar;
        this.d = w22Var;
        this.e = context;
    }

    @Override
    public final void f(int i, View view) {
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
                p82 p82Var = (p82) obj3;
                w22 w22Var = (w22) obj2;
                Context context = (Context) obj;
                bn5 bn5Var = p82Var.S;
                boolean[] zArr = p82Var.d0;
                hcf hcfVar = p82Var.c1;
                e82 e82Var = p82Var.P;
                n82 n82Var = p82Var.N;
                ome omeVar = p82Var.O;
                int i4 = p82Var.a1;
                ule uleVar = this.b;
                if (i == i4) {
                    o03 o03Var = new o03(p82Var.getContext(), uleVar);
                    o03Var.e2 = new j75(p82Var, (byte) 21);
                    ArrayList arrayList = p82Var.e1;
                    o03Var.W1 = null;
                    o03Var.i2 = new HashSet(arrayList);
                    o03Var.show();
                    return;
                } else if (i == p82Var.X0) {
                    h16 I = h16.I(w22Var.b, uleVar, view);
                    int i5 = 0;
                    while (true) {
                        int[] iArr = p82Var.i1;
                        if (i5 < iArr.length) {
                            int i6 = iArr[i5];
                            yqe a = yqe.a(i6);
                            int i7 = yle.z8;
                            ane.x(p82Var, a, i7, uleVar, PorterDuff.Mode.SRC_IN);
                            I.a(0, a, fj6.G(i6 / 3600, "Hours", new Object[0]), null, i7, yle.y8, new qm7(p82Var, i6, view, (byte) 16));
                            i5++;
                        } else {
                            I.b(2131232121, fj6.M0(2131746662, null), new qp1(p82Var, context, view, uleVar, (byte) 6), false);
                            I.t = false;
                            I.s = (short) 0;
                            I.c0();
                            return;
                        }
                    }
                } else if (i == p82Var.J0) {
                    p82Var.d0();
                    return;
                } else {
                    boolean z4 = view instanceof tie;
                    if (z4 || (view instanceof bs8)) {
                        boolean z5 = p82Var.r0;
                        g82 g82Var = p82Var.R;
                        if (g82Var != null) {
                            g82Var.f();
                        }
                        hcf[] hcfVarArr = p82Var.d1;
                        int length = hcfVarArr.length;
                        int i8 = 0;
                        while (true) {
                            if (i8 < length) {
                                hcf hcfVar2 = hcfVarArr[i8];
                                int i9 = i2;
                                if (i == hcfVar2.b) {
                                    boolean z6 = hcfVar2.a;
                                    z2 = !z6;
                                    hcfVar2.a = z2;
                                    int i10 = hcfVar.b;
                                    p82 p82Var2 = (p82) hcfVar.c;
                                    n82 n82Var2 = p82Var2.N;
                                    if (i == i10) {
                                        omeVar.setItemAnimator(e82Var);
                                        int i11 = hcfVar.b;
                                        if (i11 >= 0) {
                                            ci9 N = p82Var2.O.N(i11);
                                            if (N != null) {
                                                View view2 = N.a;
                                                if (view2 instanceof bs8) {
                                                    ((bs8) view2).setDivider(z2);
                                                }
                                            }
                                            n82Var2.g(hcfVar.b);
                                        }
                                        if (!z6) {
                                            n82Var2.p(hcfVar.b + 1, i9);
                                        } else {
                                            n82Var2.q(hcfVar.b + i9, i9);
                                        }
                                        p82Var.C0();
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
                            if (i == p82Var.Q0) {
                                z2 = p82Var.p0;
                                p82Var.p0 = !z2;
                                p82Var.f0();
                            } else {
                                int i12 = p82Var.N0;
                                if (i == i12) {
                                    z2 = !p82Var.u0;
                                    p82Var.u0 = z2;
                                } else if (i == p82Var.R0) {
                                    if (!p82Var.r0 && !p82Var.p0) {
                                        p82Var.l0 = !p82Var.l0;
                                    }
                                    z2 = p82Var.l0;
                                } else if (i == p82Var.T0) {
                                    z2 = !p82Var.k0;
                                    p82Var.k0 = z2;
                                } else if (i == p82Var.W0) {
                                    if (p82Var.m0 == 0 && p82Var.n0 == 0) {
                                        p82Var.m0 = 86400;
                                        p82Var.n0 = 0;
                                        int i13 = p82Var.X0;
                                        p82Var.C0();
                                        if (i13 < 0) {
                                            ci9 N2 = omeVar.N(p82Var.W0);
                                            if (N2 != null) {
                                                View view3 = N2.a;
                                                if (view3 instanceof bs8) {
                                                    ((bs8) view3).setDivider(true);
                                                }
                                            }
                                            omeVar.setItemAnimator(e82Var);
                                            n82Var.p(p82Var.X0, 3);
                                        }
                                    } else {
                                        p82Var.m0 = 0;
                                        p82Var.n0 = 0;
                                        int i14 = p82Var.X0;
                                        p82Var.C0();
                                        omeVar.setItemAnimator(e82Var);
                                        n82Var.q(i14, 3);
                                        ci9 N3 = omeVar.N(p82Var.W0);
                                        if (N3 != null) {
                                            View view4 = N3.a;
                                            if (view4 instanceof bs8) {
                                                ((bs8) view4).setDivider(false);
                                            }
                                        }
                                    }
                                    if (p82Var.m0 == 0 && p82Var.n0 == 0) {
                                        z3 = false;
                                    } else {
                                        z3 = true;
                                    }
                                    z2 = z3;
                                } else if (i == p82Var.S0) {
                                    z2 = !p82Var.j0;
                                    p82Var.j0 = z2;
                                } else if (i == p82Var.O0) {
                                    z2 = !p82Var.v0;
                                    p82Var.v0 = z2;
                                    p82Var.C0();
                                    int i15 = p82Var.N0;
                                    if (i15 >= 0 && i12 < 0) {
                                        omeVar.setItemAnimator(e82Var);
                                        n82Var.i(p82Var.N0);
                                    } else if (i12 >= 0 && i15 < 0) {
                                        omeVar.setItemAnimator(e82Var);
                                        n82Var.s(i12);
                                    }
                                } else if (i == p82Var.U0) {
                                    boolean z7 = p82Var.q0;
                                    z2 = !z7;
                                    p82Var.q0 = z2;
                                    if (z7 && p82Var.r0) {
                                        boolean z8 = false;
                                        for (int i16 = 0; i16 < zArr.length; i16++) {
                                            if (z8) {
                                                zArr[i16] = false;
                                            } else if (zArr[i16]) {
                                                z8 = true;
                                            }
                                        }
                                    }
                                    int childCount = omeVar.getChildCount();
                                    for (int i17 = 0; i17 < childCount; i17++) {
                                        ci9 W = omeVar.W(omeVar.getChildAt(i17));
                                        if (W.f == 5) {
                                            ((ds8) W.a).a.a(p82Var.q0, true);
                                        }
                                    }
                                } else if (i == p82Var.Y0) {
                                    z2 = !p82Var.o0;
                                    p82Var.o0 = z2;
                                } else if (i == p82Var.V0) {
                                    if (!p82Var.t0) {
                                        omeVar.setItemAnimator(e82Var);
                                        z2 = !p82Var.r0;
                                        p82Var.r0 = z2;
                                        int i18 = p82Var.D0;
                                        p82Var.C0();
                                        if (p82Var.r0) {
                                            n82Var.p(p82Var.D0, 3);
                                        } else {
                                            n82Var.q(i18, 3);
                                        }
                                        n82Var.g(p82Var.P0);
                                        if (p82Var.r0) {
                                            p82Var.j0 = false;
                                            int i19 = p82Var.S0;
                                            if (i19 >= 0) {
                                                ci9 N4 = omeVar.N(i19);
                                                if (N4 != null) {
                                                    ((bs8) N4.a).setChecked(false);
                                                } else {
                                                    n82Var.g(p82Var.S0);
                                                }
                                            }
                                        } else {
                                            int i20 = p82Var.S0;
                                            if (i20 >= 0 && omeVar.N(i20) == null) {
                                                n82Var.g(p82Var.S0);
                                            }
                                        }
                                        p82Var.f0();
                                        if (p82Var.r0 && !p82Var.q0) {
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
                        if (p82Var.s0 && !p82Var.r0) {
                            omeVar.getChildCount();
                            bn5Var.a();
                        }
                        for (int i22 = p82Var.I0; i22 < p82Var.I0 + p82Var.e0; i22++) {
                            ci9 N5 = omeVar.N(i22);
                            if (N5 != null) {
                                View view5 = N5.a;
                                if (view5 instanceof ds8) {
                                    ds8 ds8Var = (ds8) view5;
                                    ds8Var.n(p82Var.r0, true);
                                    ds8Var.r.a(zArr[i22 - p82Var.I0], z5);
                                    if (ds8Var.getTop() > nm.M(40.0f) && i == p82Var.V0 && !p82Var.s0) {
                                        bn5Var.setText(fj6.M0(2131746686, null));
                                        bn5Var.c(ds8Var.getCheckBox());
                                        p82Var.s0 = true;
                                    }
                                }
                            }
                        }
                        if (z4) {
                            ((tie) view).setChecked(z2);
                        } else if (view instanceof bs8) {
                            ((bs8) view).setChecked(z2);
                        }
                        p82Var.i0();
                        return;
                    }
                    return;
                }
                break;
            default:
                f24 f24Var = (f24) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                e eVar = (e) obj;
                t14 t14Var = f24Var.n1;
                if (arrayList2 != null && arrayList2.size() > 1) {
                    if (SystemClock.elapsedRealtime() - f24Var.J1 >= 250) {
                        int i23 = 0;
                        while (true) {
                            ArrayList[] arrayListArr = t14Var.c;
                            if (i3 < arrayListArr.length) {
                                int size = arrayListArr[i3].size();
                                if (t14Var.c.length > 1) {
                                    size = Math.min(f24Var.w1.J << 1, size);
                                }
                                i23 += size + 2;
                                if (i >= i23) {
                                    i3++;
                                }
                            }
                        }
                        ArrayList arrayList3 = t14Var.b;
                        if (arrayList3 != null && i3 < arrayList3.size()) {
                            tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) t14Var.b.get(i3);
                        }
                        if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                            ArrayList arrayList4 = new ArrayList();
                            ?? tLObject = new TLObject();
                            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                            tLObject.id = stickerSet.id;
                            tLObject.access_hash = stickerSet.access_hash;
                            arrayList4.add(tLObject);
                            new yq1(f24Var, eVar, f24Var.getContext(), this.b, arrayList4, (byte) 1).show();
                            return;
                        }
                        return;
                    }
                    return;
                }
                m8 m8Var = f24Var.z1;
                if (m8Var != null) {
                    m8Var.d(true);
                    f24Var.z1 = null;
                    return;
                } else if ((eVar instanceof yv1) && ((yv1) eVar).e0.getVisibility() == 0 && (view instanceof y14)) {
                    nn nnVar = ((y14) view).a;
                    try {
                        TLRPC.Document document = nnVar.document;
                        if (document == null) {
                            document = cn.e(f24Var.a, nnVar.getDocumentId());
                        }
                        SpannableString spannableString = new SpannableString(dc7.V(document));
                        spannableString.setSpan(nnVar, 0, spannableString.length(), 33);
                        ((yv1) eVar).e0.I0.getText().append((CharSequence) spannableString);
                        f24Var.C0();
                        f24Var.dismiss();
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

    public v72(f24 f24Var, ArrayList arrayList, e eVar, ule uleVar) {
        this.c = f24Var;
        this.d = arrayList;
        this.e = eVar;
        this.b = uleVar;
    }
}
