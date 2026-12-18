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
public final class e92 implements pm9 {
    public final byte a = 1;
    public final f6c b;
    public final Object c;
    public final Object d;
    public final Object e;

    public e92(y92 y92Var, f6c f6cVar, d42 d42Var, Context context) {
        this.c = y92Var;
        this.b = f6cVar;
        this.d = d42Var;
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
                y92 y92Var = (y92) obj3;
                d42 d42Var = (d42) obj2;
                Context context = (Context) obj;
                qr5 qr5Var = y92Var.S;
                boolean[] zArr = y92Var.d0;
                lwc lwcVar = y92Var.c1;
                n92 n92Var = y92Var.P;
                w92 w92Var = y92Var.N;
                a7c a7cVar = y92Var.O;
                int i4 = y92Var.a1;
                f6c f6cVar = this.b;
                if (i == i4) {
                    n23 n23Var = new n23(y92Var.getContext(), f6cVar);
                    n23Var.e2 = new ha5(y92Var);
                    ArrayList arrayList = y92Var.e1;
                    n23Var.W1 = null;
                    n23Var.i2 = new HashSet(arrayList);
                    n23Var.show();
                    return;
                } else if (i == y92Var.X0) {
                    y56 I = y56.I(d42Var.b, f6cVar, view);
                    int i5 = 0;
                    while (true) {
                        int[] iArr = y92Var.i1;
                        if (i5 < iArr.length) {
                            int i6 = iArr[i5];
                            mbc a = mbc.a(i6);
                            int i7 = j6c.z8;
                            m7c.x(y92Var, a, i7, f6cVar, PorterDuff.Mode.SRC_IN);
                            I.a(0, a, on6.G(i6 / 3600, "Hours", new Object[0]), null, i7, j6c.y8, new ir7(y92Var, i6, view, (byte) 16));
                            i5++;
                        } else {
                            I.b(2131232120, on6.M0(2131746737, null), new eq1(y92Var, context, view, f6cVar, (byte) 6), false);
                            I.t = false;
                            I.s = (short) 0;
                            I.c0();
                            return;
                        }
                    }
                } else if (i == y92Var.J0) {
                    y92Var.c0();
                    return;
                } else {
                    boolean z4 = view instanceof f3c;
                    if (z4 || (view instanceof lx8)) {
                        boolean z5 = y92Var.r0;
                        p92 p92Var = y92Var.R;
                        if (p92Var != null) {
                            p92Var.f();
                        }
                        lwc[] lwcVarArr = y92Var.d1;
                        int length = lwcVarArr.length;
                        int i8 = 0;
                        while (true) {
                            if (i8 < length) {
                                lwc lwcVar2 = lwcVarArr[i8];
                                int i9 = i2;
                                if (i == lwcVar2.b) {
                                    boolean z6 = lwcVar2.a;
                                    z2 = !z6;
                                    lwcVar2.a = z2;
                                    int i10 = lwcVar.b;
                                    y92 y92Var2 = (y92) lwcVar.c;
                                    w92 w92Var2 = y92Var2.N;
                                    if (i == i10) {
                                        a7cVar.setItemAnimator(n92Var);
                                        int i11 = lwcVar.b;
                                        if (i11 >= 0) {
                                            co9 N = y92Var2.O.N(i11);
                                            if (N != null) {
                                                View view2 = N.a;
                                                if (view2 instanceof lx8) {
                                                    ((lx8) view2).setDivider(z2);
                                                }
                                            }
                                            w92Var2.g(lwcVar.b);
                                        }
                                        if (!z6) {
                                            w92Var2.p(lwcVar.b + 1, i9);
                                        } else {
                                            w92Var2.q(lwcVar.b + i9, i9);
                                        }
                                        y92Var.C0();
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
                            if (i == y92Var.Q0) {
                                z2 = y92Var.p0;
                                y92Var.p0 = !z2;
                                y92Var.e0();
                            } else {
                                int i12 = y92Var.N0;
                                if (i == i12) {
                                    z2 = !y92Var.u0;
                                    y92Var.u0 = z2;
                                } else if (i == y92Var.R0) {
                                    if (!y92Var.r0 && !y92Var.p0) {
                                        y92Var.l0 = !y92Var.l0;
                                    }
                                    z2 = y92Var.l0;
                                } else if (i == y92Var.T0) {
                                    z2 = !y92Var.k0;
                                    y92Var.k0 = z2;
                                } else if (i == y92Var.W0) {
                                    if (y92Var.m0 == 0 && y92Var.n0 == 0) {
                                        y92Var.m0 = 86400;
                                        y92Var.n0 = 0;
                                        int i13 = y92Var.X0;
                                        y92Var.C0();
                                        if (i13 < 0) {
                                            co9 N2 = a7cVar.N(y92Var.W0);
                                            if (N2 != null) {
                                                View view3 = N2.a;
                                                if (view3 instanceof lx8) {
                                                    ((lx8) view3).setDivider(true);
                                                }
                                            }
                                            a7cVar.setItemAnimator(n92Var);
                                            w92Var.p(y92Var.X0, 3);
                                        }
                                    } else {
                                        y92Var.m0 = 0;
                                        y92Var.n0 = 0;
                                        int i14 = y92Var.X0;
                                        y92Var.C0();
                                        a7cVar.setItemAnimator(n92Var);
                                        w92Var.q(i14, 3);
                                        co9 N3 = a7cVar.N(y92Var.W0);
                                        if (N3 != null) {
                                            View view4 = N3.a;
                                            if (view4 instanceof lx8) {
                                                ((lx8) view4).setDivider(false);
                                            }
                                        }
                                    }
                                    if (y92Var.m0 == 0 && y92Var.n0 == 0) {
                                        z3 = false;
                                    } else {
                                        z3 = true;
                                    }
                                    z2 = z3;
                                } else if (i == y92Var.S0) {
                                    z2 = !y92Var.j0;
                                    y92Var.j0 = z2;
                                } else if (i == y92Var.O0) {
                                    z2 = !y92Var.v0;
                                    y92Var.v0 = z2;
                                    y92Var.C0();
                                    int i15 = y92Var.N0;
                                    if (i15 >= 0 && i12 < 0) {
                                        a7cVar.setItemAnimator(n92Var);
                                        w92Var.i(y92Var.N0);
                                    } else if (i12 >= 0 && i15 < 0) {
                                        a7cVar.setItemAnimator(n92Var);
                                        w92Var.s(i12);
                                    }
                                } else if (i == y92Var.U0) {
                                    boolean z7 = y92Var.q0;
                                    z2 = !z7;
                                    y92Var.q0 = z2;
                                    if (z7 && y92Var.r0) {
                                        boolean z8 = false;
                                        for (int i16 = 0; i16 < zArr.length; i16++) {
                                            if (z8) {
                                                zArr[i16] = false;
                                            } else if (zArr[i16]) {
                                                z8 = true;
                                            }
                                        }
                                    }
                                    int childCount = a7cVar.getChildCount();
                                    for (int i17 = 0; i17 < childCount; i17++) {
                                        co9 W = a7cVar.W(a7cVar.getChildAt(i17));
                                        if (W.f == 5) {
                                            ((nx8) W.a).a.a(y92Var.q0, true);
                                        }
                                    }
                                } else if (i == y92Var.Y0) {
                                    z2 = !y92Var.o0;
                                    y92Var.o0 = z2;
                                } else if (i == y92Var.V0) {
                                    if (!y92Var.t0) {
                                        a7cVar.setItemAnimator(n92Var);
                                        z2 = !y92Var.r0;
                                        y92Var.r0 = z2;
                                        int i18 = y92Var.D0;
                                        y92Var.C0();
                                        if (y92Var.r0) {
                                            w92Var.p(y92Var.D0, 3);
                                        } else {
                                            w92Var.q(i18, 3);
                                        }
                                        w92Var.g(y92Var.P0);
                                        if (y92Var.r0) {
                                            y92Var.j0 = false;
                                            int i19 = y92Var.S0;
                                            if (i19 >= 0) {
                                                co9 N4 = a7cVar.N(i19);
                                                if (N4 != null) {
                                                    ((lx8) N4.a).setChecked(false);
                                                } else {
                                                    w92Var.g(y92Var.S0);
                                                }
                                            }
                                        } else {
                                            int i20 = y92Var.S0;
                                            if (i20 >= 0 && a7cVar.N(i20) == null) {
                                                w92Var.g(y92Var.S0);
                                            }
                                        }
                                        y92Var.e0();
                                        if (y92Var.r0 && !y92Var.q0) {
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
                        if (y92Var.s0 && !y92Var.r0) {
                            a7cVar.getChildCount();
                            qr5Var.a();
                        }
                        for (int i22 = y92Var.I0; i22 < y92Var.I0 + y92Var.e0; i22++) {
                            co9 N5 = a7cVar.N(i22);
                            if (N5 != null) {
                                View view5 = N5.a;
                                if (view5 instanceof nx8) {
                                    nx8 nx8Var = (nx8) view5;
                                    nx8Var.n(y92Var.r0, true);
                                    nx8Var.r.a(zArr[i22 - y92Var.I0], z5);
                                    if (nx8Var.getTop() > cm.M(40.0f) && i == y92Var.V0 && !y92Var.s0) {
                                        qr5Var.setText(on6.M0(2131746761, null));
                                        qr5Var.c(nx8Var.getCheckBox());
                                        y92Var.s0 = true;
                                    }
                                }
                            }
                        }
                        if (z4) {
                            ((f3c) view).setChecked(z2);
                        } else if (view instanceof lx8) {
                            ((lx8) view).setChecked(z2);
                        }
                        y92Var.h0();
                        return;
                    }
                    return;
                }
                break;
            default:
                h44 h44Var = (h44) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                e eVar = (e) obj;
                u34 u34Var = h44Var.n1;
                if (arrayList2 != null && arrayList2.size() > 1) {
                    if (SystemClock.elapsedRealtime() - h44Var.J1 >= 250) {
                        int i23 = 0;
                        while (true) {
                            ArrayList[] arrayListArr = u34Var.c;
                            if (i3 < arrayListArr.length) {
                                int size = arrayListArr[i3].size();
                                if (u34Var.c.length > 1) {
                                    size = Math.min(h44Var.w1.J << 1, size);
                                }
                                i23 += size + 2;
                                if (i >= i23) {
                                    i3++;
                                }
                            }
                        }
                        ArrayList arrayList3 = u34Var.b;
                        if (arrayList3 != null && i3 < arrayList3.size()) {
                            tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) u34Var.b.get(i3);
                        }
                        if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                            ArrayList arrayList4 = new ArrayList();
                            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                            tL_inputStickerSetID.id = stickerSet.id;
                            tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                            arrayList4.add(tL_inputStickerSetID);
                            new v34(h44Var, eVar, h44Var.getContext(), this.b, arrayList4).show();
                            return;
                        }
                        return;
                    }
                    return;
                }
                o8 o8Var = h44Var.z1;
                if (o8Var != null) {
                    o8Var.d(true);
                    h44Var.z1 = null;
                    return;
                } else if ((eVar instanceof zw1) && ((zw1) eVar).d0.getVisibility() == 0 && (view instanceof a44)) {
                    cn cnVar = ((a44) view).a;
                    try {
                        TLRPC.Document document = cnVar.document;
                        if (document == null) {
                            document = rm.e(h44Var.a, cnVar.getDocumentId());
                        }
                        SpannableString spannableString = new SpannableString(ug7.U(document));
                        spannableString.setSpan(cnVar, 0, spannableString.length(), 33);
                        ((zw1) eVar).d0.I0.getText().append((CharSequence) spannableString);
                        h44Var.B0();
                        h44Var.dismiss();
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

    public e92(h44 h44Var, ArrayList arrayList, e eVar, f6c f6cVar) {
        this.c = h44Var;
        this.d = arrayList;
        this.e = eVar;
        this.b = f6cVar;
    }
}
