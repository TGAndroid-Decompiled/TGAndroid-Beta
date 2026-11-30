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
public final class o62 implements fa9 {
    public final byte a = 0;
    public final trb b;
    public final Object c;
    public final Object d;
    public final Object e;

    public o62(h72 h72Var, trb trbVar, s12 s12Var, Context context) {
        this.c = h72Var;
        this.b = trbVar;
        this.d = s12Var;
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
                h72 h72Var = (h72) obj3;
                s12 s12Var = (s12) obj2;
                Context context = (Context) obj;
                oi5 oi5Var = h72Var.E;
                boolean[] zArr = h72Var.M;
                ahc ahcVar = h72Var.O0;
                x62 x62Var = h72Var.w;
                s20 s20Var = h72Var.r;
                nsb nsbVar = h72Var.s;
                int i4 = h72Var.M0;
                trb trbVar = this.b;
                if (i == i4) {
                    cz2 cz2Var = new cz2(h72Var.getContext(), trbVar);
                    cz2Var.f2 = new o15(h72Var);
                    ArrayList arrayList = h72Var.Q0;
                    cz2Var.X1 = null;
                    cz2Var.j2 = new HashSet(arrayList);
                    cz2Var.show();
                    return;
                } else if (i == h72Var.J0) {
                    jw5 I = jw5.I(s12Var.c, trbVar, view);
                    int i5 = 0;
                    while (true) {
                        int[] iArr = h72Var.U0;
                        if (i5 < iArr.length) {
                            int i6 = iArr[i5];
                            owb a = owb.a(i6);
                            int i7 = xrb.F8;
                            vsb.x(h72Var, a, i7, trbVar, PorterDuff.Mode.SRC_IN);
                            I.a(0, a, xd6.G(i6 / 3600, "Hours", new Object[0]), null, i7, xrb.E8, new lh7(h72Var, i6, view, (byte) 16));
                            i5++;
                        } else {
                            I.b(2131232114, xd6.M0(2131746850, null), new co1(h72Var, context, view, trbVar, (byte) 6), false);
                            I.t = false;
                            I.s = (short) 0;
                            I.c0();
                            return;
                        }
                    }
                } else if (i == h72Var.v0) {
                    h72Var.O();
                    return;
                } else {
                    boolean z4 = view instanceof tob;
                    if (z4 || (view instanceof il8)) {
                        boolean z5 = h72Var.d0;
                        z62 z62Var = h72Var.y;
                        if (z62Var != null) {
                            z62Var.f();
                        }
                        ahc[] ahcVarArr = h72Var.P0;
                        int length = ahcVarArr.length;
                        int i8 = 0;
                        while (true) {
                            if (i8 < length) {
                                ahc ahcVar2 = ahcVarArr[i8];
                                int i9 = i2;
                                if (i == ahcVar2.b) {
                                    boolean z6 = ahcVar2.a;
                                    z2 = !z6;
                                    ahcVar2.a = z2;
                                    int i10 = ahcVar.b;
                                    h72 h72Var2 = (h72) ahcVar.c;
                                    s20 s20Var2 = h72Var2.r;
                                    if (i == i10) {
                                        nsbVar.setItemAnimator(x62Var);
                                        int i11 = ahcVar.b;
                                        if (i11 >= 0) {
                                            ub9 L = h72Var2.s.L(i11);
                                            if (L != null) {
                                                View view2 = L.a;
                                                if (view2 instanceof il8) {
                                                    ((il8) view2).setDivider(z2);
                                                }
                                            }
                                            s20Var2.g(ahcVar.b);
                                        }
                                        if (!z6) {
                                            s20Var2.p(ahcVar.b + 1, i9);
                                        } else {
                                            s20Var2.q(ahcVar.b + i9, i9);
                                        }
                                        h72Var.n0();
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
                            if (i == h72Var.C0) {
                                z2 = h72Var.b0;
                                h72Var.b0 = !z2;
                                h72Var.Q();
                            } else {
                                int i12 = h72Var.z0;
                                if (i == i12) {
                                    z2 = !h72Var.g0;
                                    h72Var.g0 = z2;
                                } else if (i == h72Var.D0) {
                                    if (!h72Var.d0 && !h72Var.b0) {
                                        h72Var.U = !h72Var.U;
                                    }
                                    z2 = h72Var.U;
                                } else if (i == h72Var.F0) {
                                    z2 = !h72Var.T;
                                    h72Var.T = z2;
                                } else if (i == h72Var.I0) {
                                    if (h72Var.V == 0 && h72Var.W == 0) {
                                        h72Var.V = 86400;
                                        h72Var.W = 0;
                                        int i13 = h72Var.J0;
                                        h72Var.n0();
                                        if (i13 < 0) {
                                            ub9 L2 = nsbVar.L(h72Var.I0);
                                            if (L2 != null) {
                                                View view3 = L2.a;
                                                if (view3 instanceof il8) {
                                                    ((il8) view3).setDivider(true);
                                                }
                                            }
                                            nsbVar.setItemAnimator(x62Var);
                                            s20Var.p(h72Var.J0, 3);
                                        }
                                    } else {
                                        h72Var.V = 0;
                                        h72Var.W = 0;
                                        int i14 = h72Var.J0;
                                        h72Var.n0();
                                        nsbVar.setItemAnimator(x62Var);
                                        s20Var.q(i14, 3);
                                        ub9 L3 = nsbVar.L(h72Var.I0);
                                        if (L3 != null) {
                                            View view4 = L3.a;
                                            if (view4 instanceof il8) {
                                                ((il8) view4).setDivider(false);
                                            }
                                        }
                                    }
                                    if (h72Var.V == 0 && h72Var.W == 0) {
                                        z3 = false;
                                    } else {
                                        z3 = true;
                                    }
                                    z2 = z3;
                                } else if (i == h72Var.E0) {
                                    z2 = !h72Var.S;
                                    h72Var.S = z2;
                                } else if (i == h72Var.A0) {
                                    z2 = !h72Var.h0;
                                    h72Var.h0 = z2;
                                    h72Var.n0();
                                    int i15 = h72Var.z0;
                                    if (i15 >= 0 && i12 < 0) {
                                        nsbVar.setItemAnimator(x62Var);
                                        s20Var.i(h72Var.z0);
                                    } else if (i12 >= 0 && i15 < 0) {
                                        nsbVar.setItemAnimator(x62Var);
                                        s20Var.s(i12);
                                    }
                                } else if (i == h72Var.G0) {
                                    boolean z7 = h72Var.c0;
                                    z2 = !z7;
                                    h72Var.c0 = z2;
                                    if (z7 && h72Var.d0) {
                                        boolean z8 = false;
                                        for (int i16 = 0; i16 < zArr.length; i16++) {
                                            if (z8) {
                                                zArr[i16] = false;
                                            } else if (zArr[i16]) {
                                                z8 = true;
                                            }
                                        }
                                    }
                                    int childCount = nsbVar.getChildCount();
                                    for (int i17 = 0; i17 < childCount; i17++) {
                                        ub9 U = nsbVar.U(nsbVar.getChildAt(i17));
                                        if (U.f == 5) {
                                            ((kl8) U.a).a.a(h72Var.c0, true);
                                        }
                                    }
                                } else if (i == h72Var.K0) {
                                    z2 = !h72Var.a0;
                                    h72Var.a0 = z2;
                                } else if (i == h72Var.H0) {
                                    if (!h72Var.f0) {
                                        nsbVar.setItemAnimator(x62Var);
                                        z2 = !h72Var.d0;
                                        h72Var.d0 = z2;
                                        int i18 = h72Var.p0;
                                        h72Var.n0();
                                        if (h72Var.d0) {
                                            s20Var.p(h72Var.p0, 3);
                                        } else {
                                            s20Var.q(i18, 3);
                                        }
                                        s20Var.g(h72Var.B0);
                                        if (h72Var.d0) {
                                            h72Var.S = false;
                                            int i19 = h72Var.E0;
                                            if (i19 >= 0) {
                                                ub9 L4 = nsbVar.L(i19);
                                                if (L4 != null) {
                                                    ((il8) L4.a).setChecked(false);
                                                } else {
                                                    s20Var.g(h72Var.E0);
                                                }
                                            }
                                        } else {
                                            int i20 = h72Var.E0;
                                            if (i20 >= 0 && nsbVar.L(i20) == null) {
                                                s20Var.g(h72Var.E0);
                                            }
                                        }
                                        h72Var.Q();
                                        if (h72Var.d0 && !h72Var.c0) {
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
                        if (h72Var.e0 && !h72Var.d0) {
                            nsbVar.getChildCount();
                            oi5Var.a();
                        }
                        for (int i22 = h72Var.u0; i22 < h72Var.u0 + h72Var.N; i22++) {
                            ub9 L5 = nsbVar.L(i22);
                            if (L5 != null) {
                                View view5 = L5.a;
                                if (view5 instanceof kl8) {
                                    kl8 kl8Var = (kl8) view5;
                                    kl8Var.n(h72Var.d0, true);
                                    kl8Var.r.a(zArr[i22 - h72Var.u0], z5);
                                    if (kl8Var.getTop() > hl.M(40.0f) && i == h72Var.H0 && !h72Var.e0) {
                                        oi5Var.setText(xd6.M0(2131746874, null));
                                        oi5Var.c(kl8Var.getCheckBox());
                                        h72Var.e0 = true;
                                    }
                                }
                            }
                        }
                        if (z4) {
                            ((tob) view).setChecked(z2);
                        } else if (view instanceof il8) {
                            ((il8) view).setChecked(z2);
                        }
                        h72Var.S();
                        return;
                    }
                    return;
                }
                break;
            default:
                xy3 xy3Var = (xy3) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                e eVar = (e) obj;
                jy3 jy3Var = xy3Var.o1;
                if (arrayList2 != null && arrayList2.size() > 1) {
                    if (SystemClock.elapsedRealtime() - xy3Var.K1 >= 250) {
                        int i23 = 0;
                        while (true) {
                            ArrayList[] arrayListArr = jy3Var.c;
                            if (i3 < arrayListArr.length) {
                                int size = arrayListArr[i3].size();
                                if (jy3Var.c.length > 1) {
                                    size = Math.min(xy3Var.x1.J << 1, size);
                                }
                                i23 += size + 2;
                                if (i >= i23) {
                                    i3++;
                                }
                            }
                        }
                        ArrayList arrayList3 = jy3Var.b;
                        if (arrayList3 != null && i3 < arrayList3.size()) {
                            tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) jy3Var.b.get(i3);
                        }
                        if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                            ArrayList arrayList4 = new ArrayList();
                            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                            tL_inputStickerSetID.id = stickerSet.id;
                            tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                            arrayList4.add(tL_inputStickerSetID);
                            new ky3(xy3Var, eVar, xy3Var.getContext(), this.b, arrayList4).show();
                            return;
                        }
                        return;
                    }
                    return;
                }
                m8 m8Var = xy3Var.A1;
                if (m8Var != null) {
                    m8Var.d(true);
                    xy3Var.A1 = null;
                    return;
                } else if ((eVar instanceof cv1) && ((cv1) eVar).a0.getVisibility() == 0 && (view instanceof qy3)) {
                    hm hmVar = ((qy3) view).c;
                    try {
                        TLRPC.Document document = hmVar.document;
                        if (document == null) {
                            document = wl.e(xy3Var.a, hmVar.getDocumentId());
                        }
                        SpannableString spannableString = new SpannableString(a77.U(document));
                        spannableString.setSpan(hmVar, 0, spannableString.length(), 33);
                        ((cv1) eVar).a0.F0.getText().append((CharSequence) spannableString);
                        xy3Var.H0();
                        xy3Var.dismiss();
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

    public o62(xy3 xy3Var, ArrayList arrayList, e eVar, trb trbVar) {
        this.c = xy3Var;
        this.d = arrayList;
        this.e = eVar;
        this.b = trbVar;
    }
}
