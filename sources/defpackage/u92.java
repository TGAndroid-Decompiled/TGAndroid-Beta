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
public final class u92 implements co9 {
    public final byte a = 1;
    public final krd b;
    public final Object c;
    public final Object d;
    public final Object e;

    public u92(oa2 oa2Var, krd krdVar, t42 t42Var, Context context) {
        this.c = oa2Var;
        this.b = krdVar;
        this.d = t42Var;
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
                oa2 oa2Var = (oa2) obj3;
                t42 t42Var = (t42) obj2;
                Context context = (Context) obj;
                os5 os5Var = oa2Var.S;
                boolean[] zArr = oa2Var.d0;
                die dieVar = oa2Var.c1;
                da2 da2Var = oa2Var.P;
                ma2 ma2Var = oa2Var.N;
                esd esdVar = oa2Var.O;
                int i4 = oa2Var.a1;
                krd krdVar = this.b;
                if (i == i4) {
                    h33 h33Var = new h33(oa2Var.getContext(), krdVar);
                    h33Var.e2 = new kb5(oa2Var);
                    ArrayList arrayList = oa2Var.e1;
                    h33Var.W1 = null;
                    h33Var.i2 = new HashSet(arrayList);
                    h33Var.show();
                    return;
                } else if (i == oa2Var.X0) {
                    y66 I = y66.I(t42Var.b, krdVar, view);
                    int i5 = 0;
                    while (true) {
                        int[] iArr = oa2Var.i1;
                        if (i5 < iArr.length) {
                            int i6 = iArr[i5];
                            vwd a = vwd.a(i6);
                            int i7 = ord.z8;
                            qsd.x(oa2Var, a, i7, krdVar, PorterDuff.Mode.SRC_IN);
                            I.a(0, a, qo6.G(i6 / 3600, "Hours", new Object[0]), null, i7, ord.y8, new ps7(oa2Var, i6, view, (byte) 16));
                            i5++;
                        } else {
                            I.b(2131232121, qo6.M0(2131746695, null), new xq1(oa2Var, context, view, krdVar, (byte) 6), false);
                            I.t = false;
                            I.s = (short) 0;
                            I.c0();
                            return;
                        }
                    }
                } else if (i == oa2Var.J0) {
                    oa2Var.c0();
                    return;
                } else {
                    boolean z4 = view instanceof lod;
                    if (z4 || (view instanceof ty8)) {
                        boolean z5 = oa2Var.r0;
                        fa2 fa2Var = oa2Var.R;
                        if (fa2Var != null) {
                            fa2Var.f();
                        }
                        die[] dieVarArr = oa2Var.d1;
                        int length = dieVarArr.length;
                        int i8 = 0;
                        while (true) {
                            if (i8 < length) {
                                die dieVar2 = dieVarArr[i8];
                                int i9 = i2;
                                if (i == dieVar2.b) {
                                    boolean z6 = dieVar2.a;
                                    z2 = !z6;
                                    dieVar2.a = z2;
                                    int i10 = dieVar.b;
                                    oa2 oa2Var2 = (oa2) dieVar.c;
                                    ma2 ma2Var2 = oa2Var2.N;
                                    if (i == i10) {
                                        esdVar.setItemAnimator(da2Var);
                                        int i11 = dieVar.b;
                                        if (i11 >= 0) {
                                            pp9 N = oa2Var2.O.N(i11);
                                            if (N != null) {
                                                View view2 = N.a;
                                                if (view2 instanceof ty8) {
                                                    ((ty8) view2).setDivider(z2);
                                                }
                                            }
                                            ma2Var2.g(dieVar.b);
                                        }
                                        if (!z6) {
                                            ma2Var2.p(dieVar.b + 1, i9);
                                        } else {
                                            ma2Var2.q(dieVar.b + i9, i9);
                                        }
                                        oa2Var.C0();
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
                            if (i == oa2Var.Q0) {
                                z2 = oa2Var.p0;
                                oa2Var.p0 = !z2;
                                oa2Var.f0();
                            } else {
                                int i12 = oa2Var.N0;
                                if (i == i12) {
                                    z2 = !oa2Var.u0;
                                    oa2Var.u0 = z2;
                                } else if (i == oa2Var.R0) {
                                    if (!oa2Var.r0 && !oa2Var.p0) {
                                        oa2Var.l0 = !oa2Var.l0;
                                    }
                                    z2 = oa2Var.l0;
                                } else if (i == oa2Var.T0) {
                                    z2 = !oa2Var.k0;
                                    oa2Var.k0 = z2;
                                } else if (i == oa2Var.W0) {
                                    if (oa2Var.m0 == 0 && oa2Var.n0 == 0) {
                                        oa2Var.m0 = 86400;
                                        oa2Var.n0 = 0;
                                        int i13 = oa2Var.X0;
                                        oa2Var.C0();
                                        if (i13 < 0) {
                                            pp9 N2 = esdVar.N(oa2Var.W0);
                                            if (N2 != null) {
                                                View view3 = N2.a;
                                                if (view3 instanceof ty8) {
                                                    ((ty8) view3).setDivider(true);
                                                }
                                            }
                                            esdVar.setItemAnimator(da2Var);
                                            ma2Var.p(oa2Var.X0, 3);
                                        }
                                    } else {
                                        oa2Var.m0 = 0;
                                        oa2Var.n0 = 0;
                                        int i14 = oa2Var.X0;
                                        oa2Var.C0();
                                        esdVar.setItemAnimator(da2Var);
                                        ma2Var.q(i14, 3);
                                        pp9 N3 = esdVar.N(oa2Var.W0);
                                        if (N3 != null) {
                                            View view4 = N3.a;
                                            if (view4 instanceof ty8) {
                                                ((ty8) view4).setDivider(false);
                                            }
                                        }
                                    }
                                    if (oa2Var.m0 == 0 && oa2Var.n0 == 0) {
                                        z3 = false;
                                    } else {
                                        z3 = true;
                                    }
                                    z2 = z3;
                                } else if (i == oa2Var.S0) {
                                    z2 = !oa2Var.j0;
                                    oa2Var.j0 = z2;
                                } else if (i == oa2Var.O0) {
                                    z2 = !oa2Var.v0;
                                    oa2Var.v0 = z2;
                                    oa2Var.C0();
                                    int i15 = oa2Var.N0;
                                    if (i15 >= 0 && i12 < 0) {
                                        esdVar.setItemAnimator(da2Var);
                                        ma2Var.i(oa2Var.N0);
                                    } else if (i12 >= 0 && i15 < 0) {
                                        esdVar.setItemAnimator(da2Var);
                                        ma2Var.s(i12);
                                    }
                                } else if (i == oa2Var.U0) {
                                    boolean z7 = oa2Var.q0;
                                    z2 = !z7;
                                    oa2Var.q0 = z2;
                                    if (z7 && oa2Var.r0) {
                                        boolean z8 = false;
                                        for (int i16 = 0; i16 < zArr.length; i16++) {
                                            if (z8) {
                                                zArr[i16] = false;
                                            } else if (zArr[i16]) {
                                                z8 = true;
                                            }
                                        }
                                    }
                                    int childCount = esdVar.getChildCount();
                                    for (int i17 = 0; i17 < childCount; i17++) {
                                        pp9 W = esdVar.W(esdVar.getChildAt(i17));
                                        if (W.f == 5) {
                                            ((vy8) W.a).a.a(oa2Var.q0, true);
                                        }
                                    }
                                } else if (i == oa2Var.Y0) {
                                    z2 = !oa2Var.o0;
                                    oa2Var.o0 = z2;
                                } else if (i == oa2Var.V0) {
                                    if (!oa2Var.t0) {
                                        esdVar.setItemAnimator(da2Var);
                                        z2 = !oa2Var.r0;
                                        oa2Var.r0 = z2;
                                        int i18 = oa2Var.D0;
                                        oa2Var.C0();
                                        if (oa2Var.r0) {
                                            ma2Var.p(oa2Var.D0, 3);
                                        } else {
                                            ma2Var.q(i18, 3);
                                        }
                                        ma2Var.g(oa2Var.P0);
                                        if (oa2Var.r0) {
                                            oa2Var.j0 = false;
                                            int i19 = oa2Var.S0;
                                            if (i19 >= 0) {
                                                pp9 N4 = esdVar.N(i19);
                                                if (N4 != null) {
                                                    ((ty8) N4.a).setChecked(false);
                                                } else {
                                                    ma2Var.g(oa2Var.S0);
                                                }
                                            }
                                        } else {
                                            int i20 = oa2Var.S0;
                                            if (i20 >= 0 && esdVar.N(i20) == null) {
                                                ma2Var.g(oa2Var.S0);
                                            }
                                        }
                                        oa2Var.f0();
                                        if (oa2Var.r0 && !oa2Var.q0) {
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
                        if (oa2Var.s0 && !oa2Var.r0) {
                            esdVar.getChildCount();
                            os5Var.a();
                        }
                        for (int i22 = oa2Var.I0; i22 < oa2Var.I0 + oa2Var.e0; i22++) {
                            pp9 N5 = esdVar.N(i22);
                            if (N5 != null) {
                                View view5 = N5.a;
                                if (view5 instanceof vy8) {
                                    vy8 vy8Var = (vy8) view5;
                                    vy8Var.n(oa2Var.r0, true);
                                    vy8Var.r.a(zArr[i22 - oa2Var.I0], z5);
                                    if (vy8Var.getTop() > an.M(40.0f) && i == oa2Var.V0 && !oa2Var.s0) {
                                        os5Var.setText(qo6.M0(2131746719, null));
                                        os5Var.c(vy8Var.getCheckBox());
                                        oa2Var.s0 = true;
                                    }
                                }
                            }
                        }
                        if (z4) {
                            ((lod) view).setChecked(z2);
                        } else if (view instanceof ty8) {
                            ((ty8) view).setChecked(z2);
                        }
                        oa2Var.i0();
                        return;
                    }
                    return;
                }
                break;
            default:
                i54 i54Var = (i54) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                e eVar = (e) obj;
                v44 v44Var = i54Var.n1;
                if (arrayList2 != null && arrayList2.size() > 1) {
                    if (SystemClock.elapsedRealtime() - i54Var.J1 >= 250) {
                        int i23 = 0;
                        while (true) {
                            ArrayList[] arrayListArr = v44Var.c;
                            if (i3 < arrayListArr.length) {
                                int size = arrayListArr[i3].size();
                                if (v44Var.c.length > 1) {
                                    size = Math.min(i54Var.w1.J << 1, size);
                                }
                                i23 += size + 2;
                                if (i >= i23) {
                                    i3++;
                                }
                            }
                        }
                        ArrayList arrayList3 = v44Var.b;
                        if (arrayList3 != null && i3 < arrayList3.size()) {
                            tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) v44Var.b.get(i3);
                        }
                        if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                            ArrayList arrayList4 = new ArrayList();
                            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                            tL_inputStickerSetID.id = stickerSet.id;
                            tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                            arrayList4.add(tL_inputStickerSetID);
                            new w44(i54Var, eVar, i54Var.getContext(), this.b, arrayList4).show();
                            return;
                        }
                        return;
                    }
                    return;
                }
                o8 o8Var = i54Var.z1;
                if (o8Var != null) {
                    o8Var.d(true);
                    i54Var.z1 = null;
                    return;
                } else if ((eVar instanceof rx1) && ((rx1) eVar).e0.getVisibility() == 0 && (view instanceof b54)) {
                    ao aoVar = ((b54) view).a;
                    try {
                        TLRPC.Document document = aoVar.document;
                        if (document == null) {
                            document = pn.e(i54Var.a, aoVar.getDocumentId());
                        }
                        SpannableString spannableString = new SpannableString(vh7.V(document));
                        spannableString.setSpan(aoVar, 0, spannableString.length(), 33);
                        ((rx1) eVar).e0.I0.getText().append((CharSequence) spannableString);
                        i54Var.C0();
                        i54Var.dismiss();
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

    public u92(i54 i54Var, ArrayList arrayList, e eVar, krd krdVar) {
        this.c = i54Var;
        this.d = arrayList;
        this.e = eVar;
        this.b = krdVar;
    }
}
