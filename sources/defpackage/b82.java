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
public final class b82 implements me9 {
    public final byte a = 0;
    public final ewb b;
    public final Object c;
    public final Object d;
    public final Object e;

    public b82(v82 v82Var, ewb ewbVar, b32 b32Var, Context context) {
        this.c = v82Var;
        this.b = ewbVar;
        this.d = b32Var;
        this.e = context;
    }

    @Override
    public final void d(int i, View view) {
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
                yl5 yl5Var = v82Var.P;
                boolean[] zArr = v82Var.a0;
                klc klcVar = v82Var.Z0;
                k82 k82Var = v82Var.M;
                t82 t82Var = v82Var.K;
                zwb zwbVar = v82Var.L;
                int i4 = v82Var.X0;
                ewb ewbVar = this.b;
                if (i == i4) {
                    v03 v03Var = new v03(v82Var.getContext(), ewbVar);
                    v03Var.b2 = new xhd(v82Var);
                    ArrayList arrayList = v82Var.b1;
                    v03Var.T1 = null;
                    v03Var.f2 = new HashSet(arrayList);
                    v03Var.show();
                    return;
                } else if (i == v82Var.U0) {
                    uz5 I = uz5.I(b32Var.b, ewbVar, view);
                    int i5 = 0;
                    while (true) {
                        int[] iArr = v82Var.f1;
                        if (i5 < iArr.length) {
                            int i6 = iArr[i5];
                            a1c a = a1c.a(i6);
                            int i7 = jwb.F8;
                            hxb.x(v82Var, a, i7, ewbVar, PorterDuff.Mode.SRC_IN);
                            I.a(0, a, jh6.G(i6 / 3600, "Hours", new Object[0]), null, i7, jwb.E8, new pk7(v82Var, i6, view, (byte) 16));
                            i5++;
                        } else {
                            I.b(2131232116, jh6.M0(2131746789, null), new lp1(v82Var, context, view, ewbVar, (byte) 6), false);
                            I.t = false;
                            I.s = (short) 0;
                            I.c0();
                            return;
                        }
                    }
                } else if (i == v82Var.G0) {
                    v82Var.c0();
                    return;
                } else {
                    boolean z4 = view instanceof ftb;
                    if (z4 || (view instanceof op8)) {
                        boolean z5 = v82Var.o0;
                        m82 m82Var = v82Var.O;
                        if (m82Var != null) {
                            m82Var.f();
                        }
                        klc[] klcVarArr = v82Var.a1;
                        int length = klcVarArr.length;
                        int i8 = 0;
                        while (true) {
                            if (i8 < length) {
                                klc klcVar2 = klcVarArr[i8];
                                int i9 = i2;
                                if (i == klcVar2.b) {
                                    boolean z6 = klcVar2.a;
                                    z2 = !z6;
                                    klcVar2.a = z2;
                                    int i10 = klcVar.b;
                                    v82 v82Var2 = (v82) klcVar.c;
                                    t82 t82Var2 = v82Var2.K;
                                    if (i == i10) {
                                        zwbVar.setItemAnimator(k82Var);
                                        int i11 = klcVar.b;
                                        if (i11 >= 0) {
                                            zf9 L = v82Var2.L.L(i11);
                                            if (L != null) {
                                                View view2 = L.a;
                                                if (view2 instanceof op8) {
                                                    ((op8) view2).setDivider(z2);
                                                }
                                            }
                                            t82Var2.g(klcVar.b);
                                        }
                                        if (!z6) {
                                            t82Var2.p(klcVar.b + 1, i9);
                                        } else {
                                            t82Var2.q(klcVar.b + i9, i9);
                                        }
                                        v82Var.B0();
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
                                v82Var.e0();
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
                                        v82Var.B0();
                                        if (i13 < 0) {
                                            zf9 L2 = zwbVar.L(v82Var.T0);
                                            if (L2 != null) {
                                                View view3 = L2.a;
                                                if (view3 instanceof op8) {
                                                    ((op8) view3).setDivider(true);
                                                }
                                            }
                                            zwbVar.setItemAnimator(k82Var);
                                            t82Var.p(v82Var.U0, 3);
                                        }
                                    } else {
                                        v82Var.j0 = 0;
                                        v82Var.k0 = 0;
                                        int i14 = v82Var.U0;
                                        v82Var.B0();
                                        zwbVar.setItemAnimator(k82Var);
                                        t82Var.q(i14, 3);
                                        zf9 L3 = zwbVar.L(v82Var.T0);
                                        if (L3 != null) {
                                            View view4 = L3.a;
                                            if (view4 instanceof op8) {
                                                ((op8) view4).setDivider(false);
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
                                    v82Var.B0();
                                    int i15 = v82Var.K0;
                                    if (i15 >= 0 && i12 < 0) {
                                        zwbVar.setItemAnimator(k82Var);
                                        t82Var.i(v82Var.K0);
                                    } else if (i12 >= 0 && i15 < 0) {
                                        zwbVar.setItemAnimator(k82Var);
                                        t82Var.r(i12);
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
                                    int childCount = zwbVar.getChildCount();
                                    for (int i17 = 0; i17 < childCount; i17++) {
                                        zf9 U = zwbVar.U(zwbVar.getChildAt(i17));
                                        if (U.f == 5) {
                                            ((qp8) U.a).a.a(v82Var.n0, true);
                                        }
                                    }
                                } else if (i == v82Var.V0) {
                                    z2 = !v82Var.l0;
                                    v82Var.l0 = z2;
                                } else if (i == v82Var.S0) {
                                    if (!v82Var.q0) {
                                        zwbVar.setItemAnimator(k82Var);
                                        z2 = !v82Var.o0;
                                        v82Var.o0 = z2;
                                        int i18 = v82Var.A0;
                                        v82Var.B0();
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
                                                zf9 L4 = zwbVar.L(i19);
                                                if (L4 != null) {
                                                    ((op8) L4.a).setChecked(false);
                                                } else {
                                                    t82Var.g(v82Var.P0);
                                                }
                                            }
                                        } else {
                                            int i20 = v82Var.P0;
                                            if (i20 >= 0 && zwbVar.L(i20) == null) {
                                                t82Var.g(v82Var.P0);
                                            }
                                        }
                                        v82Var.e0();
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
                            zwbVar.getChildCount();
                            yl5Var.a();
                        }
                        for (int i22 = v82Var.F0; i22 < v82Var.F0 + v82Var.b0; i22++) {
                            zf9 L5 = zwbVar.L(i22);
                            if (L5 != null) {
                                View view5 = L5.a;
                                if (view5 instanceof qp8) {
                                    qp8 qp8Var = (qp8) view5;
                                    qp8Var.n(v82Var.o0, true);
                                    qp8Var.r.a(zArr[i22 - v82Var.F0], z5);
                                    if (qp8Var.getTop() > am.M(40.0f) && i == v82Var.S0 && !v82Var.p0) {
                                        yl5Var.setText(jh6.M0(2131746813, null));
                                        yl5Var.c(qp8Var.getCheckBox());
                                        v82Var.p0 = true;
                                    }
                                }
                            }
                        }
                        if (z4) {
                            ((ftb) view).setChecked(z2);
                        } else if (view instanceof op8) {
                            ((op8) view).setChecked(z2);
                        }
                        v82Var.h0();
                        return;
                    }
                    return;
                }
                break;
            default:
                w04 w04Var = (w04) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                e eVar = (e) obj;
                i04 i04Var = w04Var.k1;
                if (arrayList2 != null && arrayList2.size() > 1) {
                    if (SystemClock.elapsedRealtime() - w04Var.G1 >= 250) {
                        int i23 = 0;
                        while (true) {
                            ArrayList[] arrayListArr = i04Var.c;
                            if (i3 < arrayListArr.length) {
                                int size = arrayListArr[i3].size();
                                if (i04Var.c.length > 1) {
                                    size = Math.min(w04Var.t1.J << 1, size);
                                }
                                i23 += size + 2;
                                if (i >= i23) {
                                    i3++;
                                }
                            }
                        }
                        ArrayList arrayList3 = i04Var.b;
                        if (arrayList3 != null && i3 < arrayList3.size()) {
                            tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) i04Var.b.get(i3);
                        }
                        if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                            ArrayList arrayList4 = new ArrayList();
                            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                            tL_inputStickerSetID.id = stickerSet.id;
                            tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                            arrayList4.add(tL_inputStickerSetID);
                            new j04(w04Var, eVar, w04Var.getContext(), this.b, arrayList4).show();
                            return;
                        }
                        return;
                    }
                    return;
                }
                o8 o8Var = w04Var.w1;
                if (o8Var != null) {
                    o8Var.d(true);
                    w04Var.w1 = null;
                    return;
                } else if ((eVar instanceof hw1) && ((hw1) eVar).a0.getVisibility() == 0 && (view instanceof p04)) {
                    an anVar = ((p04) view).c;
                    try {
                        TLRPC.Document document = anVar.document;
                        if (document == null) {
                            document = pm.e(w04Var.a, anVar.getDocumentId());
                        }
                        SpannableString spannableString = new SpannableString(ca7.U(document));
                        spannableString.setSpan(anVar, 0, spannableString.length(), 33);
                        ((hw1) eVar).a0.F0.getText().append((CharSequence) spannableString);
                        w04Var.B0();
                        w04Var.dismiss();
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

    public b82(w04 w04Var, ArrayList arrayList, e eVar, ewb ewbVar) {
        this.c = w04Var;
        this.d = arrayList;
        this.e = eVar;
        this.b = ewbVar;
    }
}
