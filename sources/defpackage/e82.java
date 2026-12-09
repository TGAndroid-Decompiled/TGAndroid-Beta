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
public final class e82 implements ve9 {
    public final byte a = 0;
    public final iwb b;
    public final Object c;
    public final Object d;
    public final Object e;

    public e82(x82 x82Var, iwb iwbVar, f32 f32Var, Context context) {
        this.c = x82Var;
        this.b = iwbVar;
        this.d = f32Var;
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
                x82 x82Var = (x82) obj3;
                f32 f32Var = (f32) obj2;
                Context context = (Context) obj;
                zl5 zl5Var = x82Var.P;
                boolean[] zArr = x82Var.a0;
                tlc tlcVar = x82Var.Z0;
                n82 n82Var = x82Var.M;
                a40 a40Var = x82Var.K;
                dxb dxbVar = x82Var.L;
                int i4 = x82Var.X0;
                iwb iwbVar = this.b;
                if (i == i4) {
                    y03 y03Var = new y03(x82Var.getContext(), iwbVar);
                    y03Var.b2 = new oo6(x82Var);
                    ArrayList arrayList = x82Var.b1;
                    y03Var.T1 = null;
                    y03Var.f2 = new HashSet(arrayList);
                    y03Var.show();
                    return;
                } else if (i == x82Var.U0) {
                    wz5 I = wz5.I(f32Var.b, iwbVar, view);
                    int i5 = 0;
                    while (true) {
                        int[] iArr = x82Var.f1;
                        if (i5 < iArr.length) {
                            int i6 = iArr[i5];
                            f1c a = f1c.a(i6);
                            int i7 = nwb.F8;
                            lxb.x(x82Var, a, i7, iwbVar, PorterDuff.Mode.SRC_IN);
                            I.a(0, a, kh6.G(i6 / 3600, "Hours", new Object[0]), null, i7, nwb.E8, new cl7(x82Var, i6, view, (byte) 16));
                            i5++;
                        } else {
                            I.b(2131232116, kh6.M0(2131746797, null), new np1(x82Var, context, view, iwbVar, (byte) 6), false);
                            I.t = false;
                            I.s = (short) 0;
                            I.c0();
                            return;
                        }
                    }
                } else if (i == x82Var.G0) {
                    x82Var.c0();
                    return;
                } else {
                    boolean z4 = view instanceof ktb;
                    if (z4 || (view instanceof yp8)) {
                        boolean z5 = x82Var.o0;
                        p82 p82Var = x82Var.O;
                        if (p82Var != null) {
                            p82Var.f();
                        }
                        tlc[] tlcVarArr = x82Var.a1;
                        int length = tlcVarArr.length;
                        int i8 = 0;
                        while (true) {
                            if (i8 < length) {
                                tlc tlcVar2 = tlcVarArr[i8];
                                int i9 = i2;
                                if (i == tlcVar2.b) {
                                    boolean z6 = tlcVar2.a;
                                    z2 = !z6;
                                    tlcVar2.a = z2;
                                    int i10 = tlcVar.b;
                                    x82 x82Var2 = (x82) tlcVar.c;
                                    a40 a40Var2 = x82Var2.K;
                                    if (i == i10) {
                                        dxbVar.setItemAnimator(n82Var);
                                        int i11 = tlcVar.b;
                                        if (i11 >= 0) {
                                            ig9 L = x82Var2.L.L(i11);
                                            if (L != null) {
                                                View view2 = L.a;
                                                if (view2 instanceof yp8) {
                                                    ((yp8) view2).setDivider(z2);
                                                }
                                            }
                                            a40Var2.g(tlcVar.b);
                                        }
                                        if (!z6) {
                                            a40Var2.p(tlcVar.b + 1, i9);
                                        } else {
                                            a40Var2.q(tlcVar.b + i9, i9);
                                        }
                                        x82Var.B0();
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
                            if (i == x82Var.N0) {
                                z2 = x82Var.m0;
                                x82Var.m0 = !z2;
                                x82Var.e0();
                            } else {
                                int i12 = x82Var.K0;
                                if (i == i12) {
                                    z2 = !x82Var.r0;
                                    x82Var.r0 = z2;
                                } else if (i == x82Var.O0) {
                                    if (!x82Var.o0 && !x82Var.m0) {
                                        x82Var.i0 = !x82Var.i0;
                                    }
                                    z2 = x82Var.i0;
                                } else if (i == x82Var.Q0) {
                                    z2 = !x82Var.h0;
                                    x82Var.h0 = z2;
                                } else if (i == x82Var.T0) {
                                    if (x82Var.j0 == 0 && x82Var.k0 == 0) {
                                        x82Var.j0 = 86400;
                                        x82Var.k0 = 0;
                                        int i13 = x82Var.U0;
                                        x82Var.B0();
                                        if (i13 < 0) {
                                            ig9 L2 = dxbVar.L(x82Var.T0);
                                            if (L2 != null) {
                                                View view3 = L2.a;
                                                if (view3 instanceof yp8) {
                                                    ((yp8) view3).setDivider(true);
                                                }
                                            }
                                            dxbVar.setItemAnimator(n82Var);
                                            a40Var.p(x82Var.U0, 3);
                                        }
                                    } else {
                                        x82Var.j0 = 0;
                                        x82Var.k0 = 0;
                                        int i14 = x82Var.U0;
                                        x82Var.B0();
                                        dxbVar.setItemAnimator(n82Var);
                                        a40Var.q(i14, 3);
                                        ig9 L3 = dxbVar.L(x82Var.T0);
                                        if (L3 != null) {
                                            View view4 = L3.a;
                                            if (view4 instanceof yp8) {
                                                ((yp8) view4).setDivider(false);
                                            }
                                        }
                                    }
                                    if (x82Var.j0 == 0 && x82Var.k0 == 0) {
                                        z3 = false;
                                    } else {
                                        z3 = true;
                                    }
                                    z2 = z3;
                                } else if (i == x82Var.P0) {
                                    z2 = !x82Var.g0;
                                    x82Var.g0 = z2;
                                } else if (i == x82Var.L0) {
                                    z2 = !x82Var.s0;
                                    x82Var.s0 = z2;
                                    x82Var.B0();
                                    int i15 = x82Var.K0;
                                    if (i15 >= 0 && i12 < 0) {
                                        dxbVar.setItemAnimator(n82Var);
                                        a40Var.i(x82Var.K0);
                                    } else if (i12 >= 0 && i15 < 0) {
                                        dxbVar.setItemAnimator(n82Var);
                                        a40Var.s(i12);
                                    }
                                } else if (i == x82Var.R0) {
                                    boolean z7 = x82Var.n0;
                                    z2 = !z7;
                                    x82Var.n0 = z2;
                                    if (z7 && x82Var.o0) {
                                        boolean z8 = false;
                                        for (int i16 = 0; i16 < zArr.length; i16++) {
                                            if (z8) {
                                                zArr[i16] = false;
                                            } else if (zArr[i16]) {
                                                z8 = true;
                                            }
                                        }
                                    }
                                    int childCount = dxbVar.getChildCount();
                                    for (int i17 = 0; i17 < childCount; i17++) {
                                        ig9 U = dxbVar.U(dxbVar.getChildAt(i17));
                                        if (U.f == 5) {
                                            ((aq8) U.a).a.a(x82Var.n0, true);
                                        }
                                    }
                                } else if (i == x82Var.V0) {
                                    z2 = !x82Var.l0;
                                    x82Var.l0 = z2;
                                } else if (i == x82Var.S0) {
                                    if (!x82Var.q0) {
                                        dxbVar.setItemAnimator(n82Var);
                                        z2 = !x82Var.o0;
                                        x82Var.o0 = z2;
                                        int i18 = x82Var.A0;
                                        x82Var.B0();
                                        if (x82Var.o0) {
                                            a40Var.p(x82Var.A0, 3);
                                        } else {
                                            a40Var.q(i18, 3);
                                        }
                                        a40Var.g(x82Var.M0);
                                        if (x82Var.o0) {
                                            x82Var.g0 = false;
                                            int i19 = x82Var.P0;
                                            if (i19 >= 0) {
                                                ig9 L4 = dxbVar.L(i19);
                                                if (L4 != null) {
                                                    ((yp8) L4.a).setChecked(false);
                                                } else {
                                                    a40Var.g(x82Var.P0);
                                                }
                                            }
                                        } else {
                                            int i20 = x82Var.P0;
                                            if (i20 >= 0 && dxbVar.L(i20) == null) {
                                                a40Var.g(x82Var.P0);
                                            }
                                        }
                                        x82Var.e0();
                                        if (x82Var.o0 && !x82Var.n0) {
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
                        if (x82Var.p0 && !x82Var.o0) {
                            dxbVar.getChildCount();
                            zl5Var.a();
                        }
                        for (int i22 = x82Var.F0; i22 < x82Var.F0 + x82Var.b0; i22++) {
                            ig9 L5 = dxbVar.L(i22);
                            if (L5 != null) {
                                View view5 = L5.a;
                                if (view5 instanceof aq8) {
                                    aq8 aq8Var = (aq8) view5;
                                    aq8Var.n(x82Var.o0, true);
                                    aq8Var.r.a(zArr[i22 - x82Var.F0], z5);
                                    if (aq8Var.getTop() > bm.M(40.0f) && i == x82Var.S0 && !x82Var.p0) {
                                        zl5Var.setText(kh6.M0(2131746821, null));
                                        zl5Var.c(aq8Var.getCheckBox());
                                        x82Var.p0 = true;
                                    }
                                }
                            }
                        }
                        if (z4) {
                            ((ktb) view).setChecked(z2);
                        } else if (view instanceof yp8) {
                            ((yp8) view).setChecked(z2);
                        }
                        x82Var.h0();
                        return;
                    }
                    return;
                }
                break;
            default:
                y04 y04Var = (y04) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                e eVar = (e) obj;
                k04 k04Var = y04Var.k1;
                if (arrayList2 != null && arrayList2.size() > 1) {
                    if (SystemClock.elapsedRealtime() - y04Var.G1 >= 250) {
                        int i23 = 0;
                        while (true) {
                            ArrayList[] arrayListArr = k04Var.c;
                            if (i3 < arrayListArr.length) {
                                int size = arrayListArr[i3].size();
                                if (k04Var.c.length > 1) {
                                    size = Math.min(y04Var.t1.J << 1, size);
                                }
                                i23 += size + 2;
                                if (i >= i23) {
                                    i3++;
                                }
                            }
                        }
                        ArrayList arrayList3 = k04Var.b;
                        if (arrayList3 != null && i3 < arrayList3.size()) {
                            tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) k04Var.b.get(i3);
                        }
                        if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                            ArrayList arrayList4 = new ArrayList();
                            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                            tL_inputStickerSetID.id = stickerSet.id;
                            tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                            arrayList4.add(tL_inputStickerSetID);
                            new l04(y04Var, eVar, y04Var.getContext(), this.b, arrayList4).show();
                            return;
                        }
                        return;
                    }
                    return;
                }
                o8 o8Var = y04Var.w1;
                if (o8Var != null) {
                    o8Var.d(true);
                    y04Var.w1 = null;
                    return;
                } else if ((eVar instanceof kw1) && ((kw1) eVar).a0.getVisibility() == 0 && (view instanceof r04)) {
                    bn bnVar = ((r04) view).c;
                    try {
                        TLRPC.Document document = bnVar.document;
                        if (document == null) {
                            document = qm.e(y04Var.a, bnVar.getDocumentId());
                        }
                        SpannableString spannableString = new SpannableString(pa7.U(document));
                        spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
                        ((kw1) eVar).a0.F0.getText().append((CharSequence) spannableString);
                        y04Var.B0();
                        y04Var.dismiss();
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

    public e82(y04 y04Var, ArrayList arrayList, e eVar, iwb iwbVar) {
        this.c = y04Var;
        this.d = arrayList;
        this.e = eVar;
        this.b = iwbVar;
    }
}
