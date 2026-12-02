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
public final class v72 implements ac9 {
    public final byte a = 1;
    public final stb b;
    public final Object c;
    public final Object d;
    public final Object e;

    public v72(o82 o82Var, stb stbVar, w22 w22Var, Context context) {
        this.c = o82Var;
        this.b = stbVar;
        this.d = w22Var;
        this.e = context;
    }

    @Override
    public final void c(int i, View view) {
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
                o82 o82Var = (o82) obj3;
                w22 w22Var = (w22) obj2;
                Context context = (Context) obj;
                gk5 gk5Var = o82Var.P;
                boolean[] zArr = o82Var.a0;
                djc djcVar = o82Var.Z0;
                e82 e82Var = o82Var.M;
                p30 p30Var = o82Var.K;
                nub nubVar = o82Var.L;
                int i4 = o82Var.X0;
                stb stbVar = this.b;
                if (i == i4) {
                    o03 o03Var = new o03(o82Var.getContext(), stbVar);
                    o03Var.b2 = new sfd(o82Var);
                    ArrayList arrayList = o82Var.b1;
                    o03Var.T1 = null;
                    o03Var.f2 = new HashSet(arrayList);
                    o03Var.show();
                    return;
                } else if (i == o82Var.U0) {
                    cy5 I = cy5.I(w22Var.b, stbVar, view);
                    int i5 = 0;
                    while (true) {
                        int[] iArr = o82Var.f1;
                        if (i5 < iArr.length) {
                            int i6 = iArr[i5];
                            pyb a = pyb.a(i6);
                            int i7 = xtb.F8;
                            vub.x(o82Var, a, i7, stbVar, PorterDuff.Mode.SRC_IN);
                            I.a(0, a, pf6.G(i6 / 3600, "Hours", new Object[0]), null, i7, xtb.E8, new fj7(o82Var, i6, view, (byte) 16));
                            i5++;
                        } else {
                            I.b(2131232114, pf6.M0(2131746845, null), new cp1(o82Var, context, view, stbVar, (byte) 6), false);
                            I.t = false;
                            I.s = (short) 0;
                            I.c0();
                            return;
                        }
                    }
                } else if (i == o82Var.G0) {
                    o82Var.c0();
                    return;
                } else {
                    boolean z4 = view instanceof uqb;
                    if (z4 || (view instanceof dn8)) {
                        boolean z5 = o82Var.o0;
                        g82 g82Var = o82Var.O;
                        if (g82Var != null) {
                            g82Var.f();
                        }
                        djc[] djcVarArr = o82Var.a1;
                        int length = djcVarArr.length;
                        int i8 = 0;
                        while (true) {
                            if (i8 < length) {
                                djc djcVar2 = djcVarArr[i8];
                                int i9 = i2;
                                if (i == djcVar2.b) {
                                    boolean z6 = djcVar2.a;
                                    z2 = !z6;
                                    djcVar2.a = z2;
                                    int i10 = djcVar.b;
                                    o82 o82Var2 = (o82) djcVar.c;
                                    p30 p30Var2 = o82Var2.K;
                                    if (i == i10) {
                                        nubVar.setItemAnimator(e82Var);
                                        int i11 = djcVar.b;
                                        if (i11 >= 0) {
                                            pd9 L = o82Var2.L.L(i11);
                                            if (L != null) {
                                                View view2 = L.a;
                                                if (view2 instanceof dn8) {
                                                    ((dn8) view2).setDivider(z2);
                                                }
                                            }
                                            p30Var2.g(djcVar.b);
                                        }
                                        if (!z6) {
                                            p30Var2.p(djcVar.b + 1, i9);
                                        } else {
                                            p30Var2.q(djcVar.b + i9, i9);
                                        }
                                        o82Var.B0();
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
                            if (i == o82Var.N0) {
                                z2 = o82Var.m0;
                                o82Var.m0 = !z2;
                                o82Var.e0();
                            } else {
                                int i12 = o82Var.K0;
                                if (i == i12) {
                                    z2 = !o82Var.r0;
                                    o82Var.r0 = z2;
                                } else if (i == o82Var.O0) {
                                    if (!o82Var.o0 && !o82Var.m0) {
                                        o82Var.i0 = !o82Var.i0;
                                    }
                                    z2 = o82Var.i0;
                                } else if (i == o82Var.Q0) {
                                    z2 = !o82Var.h0;
                                    o82Var.h0 = z2;
                                } else if (i == o82Var.T0) {
                                    if (o82Var.j0 == 0 && o82Var.k0 == 0) {
                                        o82Var.j0 = 86400;
                                        o82Var.k0 = 0;
                                        int i13 = o82Var.U0;
                                        o82Var.B0();
                                        if (i13 < 0) {
                                            pd9 L2 = nubVar.L(o82Var.T0);
                                            if (L2 != null) {
                                                View view3 = L2.a;
                                                if (view3 instanceof dn8) {
                                                    ((dn8) view3).setDivider(true);
                                                }
                                            }
                                            nubVar.setItemAnimator(e82Var);
                                            p30Var.p(o82Var.U0, 3);
                                        }
                                    } else {
                                        o82Var.j0 = 0;
                                        o82Var.k0 = 0;
                                        int i14 = o82Var.U0;
                                        o82Var.B0();
                                        nubVar.setItemAnimator(e82Var);
                                        p30Var.q(i14, 3);
                                        pd9 L3 = nubVar.L(o82Var.T0);
                                        if (L3 != null) {
                                            View view4 = L3.a;
                                            if (view4 instanceof dn8) {
                                                ((dn8) view4).setDivider(false);
                                            }
                                        }
                                    }
                                    if (o82Var.j0 == 0 && o82Var.k0 == 0) {
                                        z3 = false;
                                    } else {
                                        z3 = true;
                                    }
                                    z2 = z3;
                                } else if (i == o82Var.P0) {
                                    z2 = !o82Var.g0;
                                    o82Var.g0 = z2;
                                } else if (i == o82Var.L0) {
                                    z2 = !o82Var.s0;
                                    o82Var.s0 = z2;
                                    o82Var.B0();
                                    int i15 = o82Var.K0;
                                    if (i15 >= 0 && i12 < 0) {
                                        nubVar.setItemAnimator(e82Var);
                                        p30Var.i(o82Var.K0);
                                    } else if (i12 >= 0 && i15 < 0) {
                                        nubVar.setItemAnimator(e82Var);
                                        p30Var.s(i12);
                                    }
                                } else if (i == o82Var.R0) {
                                    boolean z7 = o82Var.n0;
                                    z2 = !z7;
                                    o82Var.n0 = z2;
                                    if (z7 && o82Var.o0) {
                                        boolean z8 = false;
                                        for (int i16 = 0; i16 < zArr.length; i16++) {
                                            if (z8) {
                                                zArr[i16] = false;
                                            } else if (zArr[i16]) {
                                                z8 = true;
                                            }
                                        }
                                    }
                                    int childCount = nubVar.getChildCount();
                                    for (int i17 = 0; i17 < childCount; i17++) {
                                        pd9 U = nubVar.U(nubVar.getChildAt(i17));
                                        if (U.f == 5) {
                                            ((fn8) U.a).a.a(o82Var.n0, true);
                                        }
                                    }
                                } else if (i == o82Var.V0) {
                                    z2 = !o82Var.l0;
                                    o82Var.l0 = z2;
                                } else if (i == o82Var.S0) {
                                    if (!o82Var.q0) {
                                        nubVar.setItemAnimator(e82Var);
                                        z2 = !o82Var.o0;
                                        o82Var.o0 = z2;
                                        int i18 = o82Var.A0;
                                        o82Var.B0();
                                        if (o82Var.o0) {
                                            p30Var.p(o82Var.A0, 3);
                                        } else {
                                            p30Var.q(i18, 3);
                                        }
                                        p30Var.g(o82Var.M0);
                                        if (o82Var.o0) {
                                            o82Var.g0 = false;
                                            int i19 = o82Var.P0;
                                            if (i19 >= 0) {
                                                pd9 L4 = nubVar.L(i19);
                                                if (L4 != null) {
                                                    ((dn8) L4.a).setChecked(false);
                                                } else {
                                                    p30Var.g(o82Var.P0);
                                                }
                                            }
                                        } else {
                                            int i20 = o82Var.P0;
                                            if (i20 >= 0 && nubVar.L(i20) == null) {
                                                p30Var.g(o82Var.P0);
                                            }
                                        }
                                        o82Var.e0();
                                        if (o82Var.o0 && !o82Var.n0) {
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
                        if (o82Var.p0 && !o82Var.o0) {
                            nubVar.getChildCount();
                            gk5Var.a();
                        }
                        for (int i22 = o82Var.F0; i22 < o82Var.F0 + o82Var.b0; i22++) {
                            pd9 L5 = nubVar.L(i22);
                            if (L5 != null) {
                                View view5 = L5.a;
                                if (view5 instanceof fn8) {
                                    fn8 fn8Var = (fn8) view5;
                                    fn8Var.n(o82Var.o0, true);
                                    fn8Var.r.a(zArr[i22 - o82Var.F0], z5);
                                    if (fn8Var.getTop() > ol.M(40.0f) && i == o82Var.S0 && !o82Var.p0) {
                                        gk5Var.setText(pf6.M0(2131746869, null));
                                        gk5Var.c(fn8Var.getCheckBox());
                                        o82Var.p0 = true;
                                    }
                                }
                            }
                        }
                        if (z4) {
                            ((uqb) view).setChecked(z2);
                        } else if (view instanceof dn8) {
                            ((dn8) view).setChecked(z2);
                        }
                        o82Var.h0();
                        return;
                    }
                    return;
                }
                break;
            default:
                o04 o04Var = (o04) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                e eVar = (e) obj;
                a04 a04Var = o04Var.k1;
                if (arrayList2 != null && arrayList2.size() > 1) {
                    if (SystemClock.elapsedRealtime() - o04Var.G1 >= 250) {
                        int i23 = 0;
                        while (true) {
                            ArrayList[] arrayListArr = a04Var.c;
                            if (i3 < arrayListArr.length) {
                                int size = arrayListArr[i3].size();
                                if (a04Var.c.length > 1) {
                                    size = Math.min(o04Var.t1.J << 1, size);
                                }
                                i23 += size + 2;
                                if (i >= i23) {
                                    i3++;
                                }
                            }
                        }
                        ArrayList arrayList3 = a04Var.b;
                        if (arrayList3 != null && i3 < arrayList3.size()) {
                            tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) a04Var.b.get(i3);
                        }
                        if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                            ArrayList arrayList4 = new ArrayList();
                            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                            tL_inputStickerSetID.id = stickerSet.id;
                            tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                            arrayList4.add(tL_inputStickerSetID);
                            new b04(o04Var, eVar, o04Var.getContext(), this.b, arrayList4).show();
                            return;
                        }
                        return;
                    }
                    return;
                }
                m8 m8Var = o04Var.w1;
                if (m8Var != null) {
                    m8Var.d(true);
                    o04Var.w1 = null;
                    return;
                } else if ((eVar instanceof bw1) && ((bw1) eVar).a0.getVisibility() == 0 && (view instanceof h04)) {
                    om omVar = ((h04) view).c;
                    try {
                        TLRPC.Document document = omVar.document;
                        if (document == null) {
                            document = dm.e(o04Var.a, omVar.getDocumentId());
                        }
                        SpannableString spannableString = new SpannableString(t87.U(document));
                        spannableString.setSpan(omVar, 0, spannableString.length(), 33);
                        ((bw1) eVar).a0.F0.getText().append((CharSequence) spannableString);
                        o04Var.B0();
                        o04Var.dismiss();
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

    public v72(o04 o04Var, ArrayList arrayList, e eVar, stb stbVar) {
        this.c = o04Var;
        this.d = arrayList;
        this.e = eVar;
        this.b = stbVar;
    }
}
