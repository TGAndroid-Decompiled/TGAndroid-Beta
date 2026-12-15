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
public final class b82 implements rf9 {
    public final byte a = 1;
    public final yxb b;
    public final Object c;
    public final Object d;
    public final Object e;

    public b82(v82 v82Var, yxb yxbVar, b32 b32Var, Context context) {
        this.c = v82Var;
        this.b = yxbVar;
        this.d = b32Var;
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
                v82 v82Var = (v82) obj3;
                b32 b32Var = (b32) obj2;
                Context context = (Context) obj;
                vm5 vm5Var = v82Var.P;
                boolean[] zArr = v82Var.a0;
                knc kncVar = v82Var.Z0;
                k82 k82Var = v82Var.M;
                t82 t82Var = v82Var.K;
                syb sybVar = v82Var.L;
                int i4 = v82Var.X0;
                yxb yxbVar = this.b;
                if (i == i4) {
                    i13 i13Var = new i13(v82Var.getContext(), yxbVar);
                    i13Var.b2 = new yv9(v82Var, (byte) 22);
                    ArrayList arrayList = v82Var.b1;
                    i13Var.T1 = null;
                    i13Var.f2 = new HashSet(arrayList);
                    i13Var.show();
                    return;
                } else if (i == v82Var.U0) {
                    s06 I = s06.I(b32Var.b, yxbVar, view);
                    int i5 = 0;
                    while (true) {
                        int[] iArr = v82Var.f1;
                        if (i5 < iArr.length) {
                            int i6 = iArr[i5];
                            z2c a = z2c.a(i6);
                            int i7 = cyb.z8;
                            ezb.x(v82Var, a, i7, yxbVar, PorterDuff.Mode.SRC_IN);
                            I.a(0, a, hi6.G(i6 / 3600, "Hours", new Object[0]), null, i7, cyb.y8, new pl7(v82Var, i6, view, (byte) 16));
                            i5++;
                        } else {
                            I.b(2131232116, hi6.M0(2131746773, null), new kp1(v82Var, context, view, yxbVar, (byte) 6), false);
                            I.t = false;
                            I.s = (short) 0;
                            I.c0();
                            return;
                        }
                    }
                } else if (i == v82Var.G0) {
                    v82Var.d0();
                    return;
                } else {
                    boolean z4 = view instanceof avb;
                    if (z4 || (view instanceof rq8)) {
                        boolean z5 = v82Var.o0;
                        m82 m82Var = v82Var.O;
                        if (m82Var != null) {
                            m82Var.f();
                        }
                        knc[] kncVarArr = v82Var.a1;
                        int length = kncVarArr.length;
                        int i8 = 0;
                        while (true) {
                            if (i8 < length) {
                                knc kncVar2 = kncVarArr[i8];
                                int i9 = i2;
                                if (i == kncVar2.b) {
                                    boolean z6 = kncVar2.a;
                                    z2 = !z6;
                                    kncVar2.a = z2;
                                    int i10 = kncVar.b;
                                    v82 v82Var2 = (v82) kncVar.c;
                                    t82 t82Var2 = v82Var2.K;
                                    if (i == i10) {
                                        sybVar.setItemAnimator(k82Var);
                                        int i11 = kncVar.b;
                                        if (i11 >= 0) {
                                            eh9 M = v82Var2.L.M(i11);
                                            if (M != null) {
                                                View view2 = M.a;
                                                if (view2 instanceof rq8) {
                                                    ((rq8) view2).setDivider(z2);
                                                }
                                            }
                                            t82Var2.g(kncVar.b);
                                        }
                                        if (!z6) {
                                            t82Var2.p(kncVar.b + 1, i9);
                                        } else {
                                            t82Var2.q(kncVar.b + i9, i9);
                                        }
                                        v82Var.C0();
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
                            if (i == v82Var.N0) {
                                z2 = v82Var.m0;
                                v82Var.m0 = !z2;
                                v82Var.f0();
                            } else {
                                int i12 = v82Var.K0;
                                if (i == i12) {
                                    z2 = !v82Var.r0;
                                    v82Var.r0 = z2;
                                } else if (i == v82Var.O0) {
                                    if (!v82Var.o0 && !v82Var.m0) {
                                        v82Var.i0 = !v82Var.i0;
                                    }
                                    z2 = v82Var.i0;
                                } else if (i == v82Var.Q0) {
                                    z2 = !v82Var.h0;
                                    v82Var.h0 = z2;
                                } else if (i == v82Var.T0) {
                                    if (v82Var.j0 == 0 && v82Var.k0 == 0) {
                                        v82Var.j0 = 86400;
                                        v82Var.k0 = 0;
                                        int i13 = v82Var.U0;
                                        v82Var.C0();
                                        if (i13 < 0) {
                                            eh9 M2 = sybVar.M(v82Var.T0);
                                            if (M2 != null) {
                                                View view3 = M2.a;
                                                if (view3 instanceof rq8) {
                                                    ((rq8) view3).setDivider(true);
                                                }
                                            }
                                            sybVar.setItemAnimator(k82Var);
                                            t82Var.p(v82Var.U0, 3);
                                        }
                                    } else {
                                        v82Var.j0 = 0;
                                        v82Var.k0 = 0;
                                        int i14 = v82Var.U0;
                                        v82Var.C0();
                                        sybVar.setItemAnimator(k82Var);
                                        t82Var.q(i14, 3);
                                        eh9 M3 = sybVar.M(v82Var.T0);
                                        if (M3 != null) {
                                            View view4 = M3.a;
                                            if (view4 instanceof rq8) {
                                                ((rq8) view4).setDivider(false);
                                            }
                                        }
                                    }
                                    if (v82Var.j0 == 0 && v82Var.k0 == 0) {
                                        z3 = false;
                                    } else {
                                        z3 = true;
                                    }
                                    z2 = z3;
                                } else if (i == v82Var.P0) {
                                    z2 = !v82Var.g0;
                                    v82Var.g0 = z2;
                                } else if (i == v82Var.L0) {
                                    z2 = !v82Var.s0;
                                    v82Var.s0 = z2;
                                    v82Var.C0();
                                    int i15 = v82Var.K0;
                                    if (i15 >= 0 && i12 < 0) {
                                        sybVar.setItemAnimator(k82Var);
                                        t82Var.i(v82Var.K0);
                                    } else if (i12 >= 0 && i15 < 0) {
                                        sybVar.setItemAnimator(k82Var);
                                        t82Var.s(i12);
                                    }
                                } else if (i == v82Var.R0) {
                                    boolean z7 = v82Var.n0;
                                    z2 = !z7;
                                    v82Var.n0 = z2;
                                    if (z7 && v82Var.o0) {
                                        boolean z8 = false;
                                        for (int i16 = 0; i16 < zArr.length; i16++) {
                                            if (z8) {
                                                zArr[i16] = false;
                                            } else if (zArr[i16]) {
                                                z8 = true;
                                            }
                                        }
                                    }
                                    int childCount = sybVar.getChildCount();
                                    for (int i17 = 0; i17 < childCount; i17++) {
                                        eh9 V = sybVar.V(sybVar.getChildAt(i17));
                                        if (V.f == 5) {
                                            ((tq8) V.a).a.a(v82Var.n0, true);
                                        }
                                    }
                                } else if (i == v82Var.V0) {
                                    z2 = !v82Var.l0;
                                    v82Var.l0 = z2;
                                } else if (i == v82Var.S0) {
                                    if (!v82Var.q0) {
                                        sybVar.setItemAnimator(k82Var);
                                        z2 = !v82Var.o0;
                                        v82Var.o0 = z2;
                                        int i18 = v82Var.A0;
                                        v82Var.C0();
                                        if (v82Var.o0) {
                                            t82Var.p(v82Var.A0, 3);
                                        } else {
                                            t82Var.q(i18, 3);
                                        }
                                        t82Var.g(v82Var.M0);
                                        if (v82Var.o0) {
                                            v82Var.g0 = false;
                                            int i19 = v82Var.P0;
                                            if (i19 >= 0) {
                                                eh9 M4 = sybVar.M(i19);
                                                if (M4 != null) {
                                                    ((rq8) M4.a).setChecked(false);
                                                } else {
                                                    t82Var.g(v82Var.P0);
                                                }
                                            }
                                        } else {
                                            int i20 = v82Var.P0;
                                            if (i20 >= 0 && sybVar.M(i20) == null) {
                                                t82Var.g(v82Var.P0);
                                            }
                                        }
                                        v82Var.f0();
                                        if (v82Var.o0 && !v82Var.n0) {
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
                        if (v82Var.p0 && !v82Var.o0) {
                            sybVar.getChildCount();
                            vm5Var.a();
                        }
                        for (int i22 = v82Var.F0; i22 < v82Var.F0 + v82Var.b0; i22++) {
                            eh9 M5 = sybVar.M(i22);
                            if (M5 != null) {
                                View view5 = M5.a;
                                if (view5 instanceof tq8) {
                                    tq8 tq8Var = (tq8) view5;
                                    tq8Var.n(v82Var.o0, true);
                                    tq8Var.r.a(zArr[i22 - v82Var.F0], z5);
                                    if (tq8Var.getTop() > bm.M(40.0f) && i == v82Var.S0 && !v82Var.p0) {
                                        vm5Var.setText(hi6.M0(2131746797, null));
                                        vm5Var.c(tq8Var.getCheckBox());
                                        v82Var.p0 = true;
                                    }
                                }
                            }
                        }
                        if (z4) {
                            ((avb) view).setChecked(z2);
                        } else if (view instanceof rq8) {
                            ((rq8) view).setChecked(z2);
                        }
                        v82Var.i0();
                        return;
                    }
                    return;
                }
                break;
            default:
                l14 l14Var = (l14) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                e eVar = (e) obj;
                x04 x04Var = l14Var.k1;
                if (arrayList2 != null && arrayList2.size() > 1) {
                    if (SystemClock.elapsedRealtime() - l14Var.G1 >= 250) {
                        int i23 = 0;
                        while (true) {
                            ArrayList[] arrayListArr = x04Var.c;
                            if (i3 < arrayListArr.length) {
                                int size = arrayListArr[i3].size();
                                if (x04Var.c.length > 1) {
                                    size = Math.min(l14Var.t1.J << 1, size);
                                }
                                i23 += size + 2;
                                if (i >= i23) {
                                    i3++;
                                }
                            }
                        }
                        ArrayList arrayList3 = x04Var.b;
                        if (arrayList3 != null && i3 < arrayList3.size()) {
                            tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) x04Var.b.get(i3);
                        }
                        if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                            ArrayList arrayList4 = new ArrayList();
                            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                            tL_inputStickerSetID.id = stickerSet.id;
                            tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                            arrayList4.add(tL_inputStickerSetID);
                            new y04(l14Var, eVar, l14Var.getContext(), this.b, arrayList4).show();
                            return;
                        }
                        return;
                    }
                    return;
                }
                o8 o8Var = l14Var.w1;
                if (o8Var != null) {
                    o8Var.d(true);
                    l14Var.w1 = null;
                    return;
                } else if ((eVar instanceof gw1) && ((gw1) eVar).a0.getVisibility() == 0 && (view instanceof e14)) {
                    bn bnVar = ((e14) view).c;
                    try {
                        TLRPC.Document document = bnVar.document;
                        if (document == null) {
                            document = qm.e(l14Var.a, bnVar.getDocumentId());
                        }
                        SpannableString spannableString = new SpannableString(ab7.U(document));
                        spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
                        ((gw1) eVar).a0.F0.getText().append((CharSequence) spannableString);
                        l14Var.B0();
                        l14Var.dismiss();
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

    public b82(l14 l14Var, ArrayList arrayList, e eVar, yxb yxbVar) {
        this.c = l14Var;
        this.d = arrayList;
        this.e = eVar;
        this.b = yxbVar;
    }
}
