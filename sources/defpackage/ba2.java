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
public final class ba2 implements io9 {
    public final byte a = 1;
    public final h8c b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ba2(va2 va2Var, h8c h8cVar, a52 a52Var, Context context) {
        this.c = va2Var;
        this.b = h8cVar;
        this.d = a52Var;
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
                va2 va2Var = (va2) obj3;
                a52 a52Var = (a52) obj2;
                Context context = (Context) obj;
                xs5 xs5Var = va2Var.S;
                boolean[] zArr = va2Var.d0;
                xyc xycVar = va2Var.c1;
                ka2 ka2Var = va2Var.P;
                ta2 ta2Var = va2Var.N;
                b9c b9cVar = va2Var.O;
                int i4 = va2Var.a1;
                h8c h8cVar = this.b;
                if (i == i4) {
                    p33 p33Var = new p33(va2Var.getContext(), h8cVar);
                    p33Var.e2 = new qb5(va2Var);
                    ArrayList arrayList = va2Var.e1;
                    p33Var.W1 = null;
                    p33Var.i2 = new HashSet(arrayList);
                    p33Var.show();
                    return;
                } else if (i == va2Var.X0) {
                    g76 I = g76.I(a52Var.b, h8cVar, view);
                    int i5 = 0;
                    while (true) {
                        int[] iArr = va2Var.i1;
                        if (i5 < iArr.length) {
                            int i6 = iArr[i5];
                            rdc a = rdc.a(i6);
                            int i7 = l8c.z8;
                            n9c.x(va2Var, a, i7, h8cVar, PorterDuff.Mode.SRC_IN);
                            I.a(0, a, xo6.G(i6 / 3600, "Hours", new Object[0]), null, i7, l8c.y8, new us7(va2Var, i6, view, (byte) 16));
                            i5++;
                        } else {
                            I.b(2131232121, xo6.M0(2131746692, null), new dr1(va2Var, context, view, h8cVar, (byte) 6), false);
                            I.t = false;
                            I.s = (short) 0;
                            I.c0();
                            return;
                        }
                    }
                } else if (i == va2Var.J0) {
                    va2Var.c0();
                    return;
                } else {
                    boolean z4 = view instanceof g5c;
                    if (z4 || (view instanceof yy8)) {
                        boolean z5 = va2Var.r0;
                        ma2 ma2Var = va2Var.R;
                        if (ma2Var != null) {
                            ma2Var.f();
                        }
                        xyc[] xycVarArr = va2Var.d1;
                        int length = xycVarArr.length;
                        int i8 = 0;
                        while (true) {
                            if (i8 < length) {
                                xyc xycVar2 = xycVarArr[i8];
                                int i9 = i2;
                                if (i == xycVar2.b) {
                                    boolean z6 = xycVar2.a;
                                    z2 = !z6;
                                    xycVar2.a = z2;
                                    int i10 = xycVar.b;
                                    va2 va2Var2 = (va2) xycVar.c;
                                    ta2 ta2Var2 = va2Var2.N;
                                    if (i == i10) {
                                        b9cVar.setItemAnimator(ka2Var);
                                        int i11 = xycVar.b;
                                        if (i11 >= 0) {
                                            vp9 N = va2Var2.O.N(i11);
                                            if (N != null) {
                                                View view2 = N.a;
                                                if (view2 instanceof yy8) {
                                                    ((yy8) view2).setDivider(z2);
                                                }
                                            }
                                            ta2Var2.g(xycVar.b);
                                        }
                                        if (!z6) {
                                            ta2Var2.p(xycVar.b + 1, i9);
                                        } else {
                                            ta2Var2.q(xycVar.b + i9, i9);
                                        }
                                        va2Var.C0();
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
                            if (i == va2Var.Q0) {
                                z2 = va2Var.p0;
                                va2Var.p0 = !z2;
                                va2Var.e0();
                            } else {
                                int i12 = va2Var.N0;
                                if (i == i12) {
                                    z2 = !va2Var.u0;
                                    va2Var.u0 = z2;
                                } else if (i == va2Var.R0) {
                                    if (!va2Var.r0 && !va2Var.p0) {
                                        va2Var.l0 = !va2Var.l0;
                                    }
                                    z2 = va2Var.l0;
                                } else if (i == va2Var.T0) {
                                    z2 = !va2Var.k0;
                                    va2Var.k0 = z2;
                                } else if (i == va2Var.W0) {
                                    if (va2Var.m0 == 0 && va2Var.n0 == 0) {
                                        va2Var.m0 = 86400;
                                        va2Var.n0 = 0;
                                        int i13 = va2Var.X0;
                                        va2Var.C0();
                                        if (i13 < 0) {
                                            vp9 N2 = b9cVar.N(va2Var.W0);
                                            if (N2 != null) {
                                                View view3 = N2.a;
                                                if (view3 instanceof yy8) {
                                                    ((yy8) view3).setDivider(true);
                                                }
                                            }
                                            b9cVar.setItemAnimator(ka2Var);
                                            ta2Var.p(va2Var.X0, 3);
                                        }
                                    } else {
                                        va2Var.m0 = 0;
                                        va2Var.n0 = 0;
                                        int i14 = va2Var.X0;
                                        va2Var.C0();
                                        b9cVar.setItemAnimator(ka2Var);
                                        ta2Var.q(i14, 3);
                                        vp9 N3 = b9cVar.N(va2Var.W0);
                                        if (N3 != null) {
                                            View view4 = N3.a;
                                            if (view4 instanceof yy8) {
                                                ((yy8) view4).setDivider(false);
                                            }
                                        }
                                    }
                                    if (va2Var.m0 == 0 && va2Var.n0 == 0) {
                                        z3 = false;
                                    } else {
                                        z3 = true;
                                    }
                                    z2 = z3;
                                } else if (i == va2Var.S0) {
                                    z2 = !va2Var.j0;
                                    va2Var.j0 = z2;
                                } else if (i == va2Var.O0) {
                                    z2 = !va2Var.v0;
                                    va2Var.v0 = z2;
                                    va2Var.C0();
                                    int i15 = va2Var.N0;
                                    if (i15 >= 0 && i12 < 0) {
                                        b9cVar.setItemAnimator(ka2Var);
                                        ta2Var.i(va2Var.N0);
                                    } else if (i12 >= 0 && i15 < 0) {
                                        b9cVar.setItemAnimator(ka2Var);
                                        ta2Var.s(i12);
                                    }
                                } else if (i == va2Var.U0) {
                                    boolean z7 = va2Var.q0;
                                    z2 = !z7;
                                    va2Var.q0 = z2;
                                    if (z7 && va2Var.r0) {
                                        boolean z8 = false;
                                        for (int i16 = 0; i16 < zArr.length; i16++) {
                                            if (z8) {
                                                zArr[i16] = false;
                                            } else if (zArr[i16]) {
                                                z8 = true;
                                            }
                                        }
                                    }
                                    int childCount = b9cVar.getChildCount();
                                    for (int i17 = 0; i17 < childCount; i17++) {
                                        vp9 W = b9cVar.W(b9cVar.getChildAt(i17));
                                        if (W.f == 5) {
                                            ((az8) W.a).a.a(va2Var.q0, true);
                                        }
                                    }
                                } else if (i == va2Var.Y0) {
                                    z2 = !va2Var.o0;
                                    va2Var.o0 = z2;
                                } else if (i == va2Var.V0) {
                                    if (!va2Var.t0) {
                                        b9cVar.setItemAnimator(ka2Var);
                                        z2 = !va2Var.r0;
                                        va2Var.r0 = z2;
                                        int i18 = va2Var.D0;
                                        va2Var.C0();
                                        if (va2Var.r0) {
                                            ta2Var.p(va2Var.D0, 3);
                                        } else {
                                            ta2Var.q(i18, 3);
                                        }
                                        ta2Var.g(va2Var.P0);
                                        if (va2Var.r0) {
                                            va2Var.j0 = false;
                                            int i19 = va2Var.S0;
                                            if (i19 >= 0) {
                                                vp9 N4 = b9cVar.N(i19);
                                                if (N4 != null) {
                                                    ((yy8) N4.a).setChecked(false);
                                                } else {
                                                    ta2Var.g(va2Var.S0);
                                                }
                                            }
                                        } else {
                                            int i20 = va2Var.S0;
                                            if (i20 >= 0 && b9cVar.N(i20) == null) {
                                                ta2Var.g(va2Var.S0);
                                            }
                                        }
                                        va2Var.e0();
                                        if (va2Var.r0 && !va2Var.q0) {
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
                        if (va2Var.s0 && !va2Var.r0) {
                            b9cVar.getChildCount();
                            xs5Var.a();
                        }
                        for (int i22 = va2Var.I0; i22 < va2Var.I0 + va2Var.e0; i22++) {
                            vp9 N5 = b9cVar.N(i22);
                            if (N5 != null) {
                                View view5 = N5.a;
                                if (view5 instanceof az8) {
                                    az8 az8Var = (az8) view5;
                                    az8Var.n(va2Var.r0, true);
                                    az8Var.r.a(zArr[i22 - va2Var.I0], z5);
                                    if (az8Var.getTop() > cn.M(40.0f) && i == va2Var.V0 && !va2Var.s0) {
                                        xs5Var.setText(xo6.M0(2131746716, null));
                                        xs5Var.c(az8Var.getCheckBox());
                                        va2Var.s0 = true;
                                    }
                                }
                            }
                        }
                        if (z4) {
                            ((g5c) view).setChecked(z2);
                        } else if (view instanceof yy8) {
                            ((yy8) view).setChecked(z2);
                        }
                        va2Var.h0();
                        return;
                    }
                    return;
                }
                break;
            default:
                o54 o54Var = (o54) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                e eVar = (e) obj;
                b54 b54Var = o54Var.n1;
                if (arrayList2 != null && arrayList2.size() > 1) {
                    if (SystemClock.elapsedRealtime() - o54Var.J1 >= 250) {
                        int i23 = 0;
                        while (true) {
                            ArrayList[] arrayListArr = b54Var.c;
                            if (i3 < arrayListArr.length) {
                                int size = arrayListArr[i3].size();
                                if (b54Var.c.length > 1) {
                                    size = Math.min(o54Var.w1.J << 1, size);
                                }
                                i23 += size + 2;
                                if (i >= i23) {
                                    i3++;
                                }
                            }
                        }
                        ArrayList arrayList3 = b54Var.b;
                        if (arrayList3 != null && i3 < arrayList3.size()) {
                            tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) b54Var.b.get(i3);
                        }
                        if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                            ArrayList arrayList4 = new ArrayList();
                            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                            tL_inputStickerSetID.id = stickerSet.id;
                            tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                            arrayList4.add(tL_inputStickerSetID);
                            new c54(o54Var, eVar, o54Var.getContext(), this.b, arrayList4).show();
                            return;
                        }
                        return;
                    }
                    return;
                }
                o8 o8Var = o54Var.z1;
                if (o8Var != null) {
                    o8Var.d(true);
                    o54Var.z1 = null;
                    return;
                } else if ((eVar instanceof yx1) && ((yx1) eVar).e0.getVisibility() == 0 && (view instanceof h54)) {
                    co coVar = ((h54) view).a;
                    try {
                        TLRPC.Document document = coVar.document;
                        if (document == null) {
                            document = rn.e(o54Var.a, coVar.getDocumentId());
                        }
                        SpannableString spannableString = new SpannableString(fi7.V(document));
                        spannableString.setSpan(coVar, 0, spannableString.length(), 33);
                        ((yx1) eVar).e0.I0.getText().append((CharSequence) spannableString);
                        o54Var.C0();
                        o54Var.dismiss();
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

    public ba2(o54 o54Var, ArrayList arrayList, e eVar, h8c h8cVar) {
        this.c = o54Var;
        this.d = arrayList;
        this.e = eVar;
        this.b = h8cVar;
    }
}
