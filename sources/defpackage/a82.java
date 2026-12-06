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
public final class a82 implements qd9 {
    public final byte a = 1;
    public final nvb b;
    public final Object c;
    public final Object d;
    public final Object e;

    public a82(t82 t82Var, nvb nvbVar, b32 b32Var, Context context) {
        this.c = t82Var;
        this.b = nvbVar;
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
                t82 t82Var = (t82) obj3;
                b32 b32Var = (b32) obj2;
                Context context = (Context) obj;
                vk5 vk5Var = t82Var.P;
                boolean[] zArr = t82Var.a0;
                zkc zkcVar = t82Var.Z0;
                j82 j82Var = t82Var.M;
                v30 v30Var = t82Var.K;
                iwb iwbVar = t82Var.L;
                int i4 = t82Var.X0;
                nvb nvbVar = this.b;
                if (i == i4) {
                    t03 t03Var = new t03(t82Var.getContext(), nvbVar);
                    t03Var.b2 = new in6(t82Var);
                    ArrayList arrayList = t82Var.b1;
                    t03Var.T1 = null;
                    t03Var.f2 = new HashSet(arrayList);
                    t03Var.show();
                    return;
                } else if (i == t82Var.U0) {
                    sy5 I = sy5.I(b32Var.b, nvbVar, view);
                    int i5 = 0;
                    while (true) {
                        int[] iArr = t82Var.f1;
                        if (i5 < iArr.length) {
                            int i6 = iArr[i5];
                            l0c a = l0c.a(i6);
                            int i7 = svb.F8;
                            qwb.x(t82Var, a, i7, nvbVar, PorterDuff.Mode.SRC_IN);
                            I.a(0, a, fg6.G(i6 / 3600, "Hours", new Object[0]), null, i7, svb.E8, new wj7(t82Var, i6, view, (byte) 16));
                            i5++;
                        } else {
                            I.b(2131232114, fg6.M0(2131746806, null), new jp1(t82Var, context, view, nvbVar, (byte) 6), false);
                            I.t = false;
                            I.s = (short) 0;
                            I.c0();
                            return;
                        }
                    }
                } else if (i == t82Var.G0) {
                    t82Var.c0();
                    return;
                } else {
                    boolean z4 = view instanceof osb;
                    if (z4 || (view instanceof ro8)) {
                        boolean z5 = t82Var.o0;
                        l82 l82Var = t82Var.O;
                        if (l82Var != null) {
                            l82Var.f();
                        }
                        zkc[] zkcVarArr = t82Var.a1;
                        int length = zkcVarArr.length;
                        int i8 = 0;
                        while (true) {
                            if (i8 < length) {
                                zkc zkcVar2 = zkcVarArr[i8];
                                int i9 = i2;
                                if (i == zkcVar2.b) {
                                    boolean z6 = zkcVar2.a;
                                    z2 = !z6;
                                    zkcVar2.a = z2;
                                    int i10 = zkcVar.b;
                                    t82 t82Var2 = (t82) zkcVar.c;
                                    v30 v30Var2 = t82Var2.K;
                                    if (i == i10) {
                                        iwbVar.setItemAnimator(j82Var);
                                        int i11 = zkcVar.b;
                                        if (i11 >= 0) {
                                            ef9 L = t82Var2.L.L(i11);
                                            if (L != null) {
                                                View view2 = L.a;
                                                if (view2 instanceof ro8) {
                                                    ((ro8) view2).setDivider(z2);
                                                }
                                            }
                                            v30Var2.g(zkcVar.b);
                                        }
                                        if (!z6) {
                                            v30Var2.p(zkcVar.b + 1, i9);
                                        } else {
                                            v30Var2.q(zkcVar.b + i9, i9);
                                        }
                                        t82Var.B0();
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
                            if (i == t82Var.N0) {
                                z2 = t82Var.m0;
                                t82Var.m0 = !z2;
                                t82Var.e0();
                            } else {
                                int i12 = t82Var.K0;
                                if (i == i12) {
                                    z2 = !t82Var.r0;
                                    t82Var.r0 = z2;
                                } else if (i == t82Var.O0) {
                                    if (!t82Var.o0 && !t82Var.m0) {
                                        t82Var.i0 = !t82Var.i0;
                                    }
                                    z2 = t82Var.i0;
                                } else if (i == t82Var.Q0) {
                                    z2 = !t82Var.h0;
                                    t82Var.h0 = z2;
                                } else if (i == t82Var.T0) {
                                    if (t82Var.j0 == 0 && t82Var.k0 == 0) {
                                        t82Var.j0 = 86400;
                                        t82Var.k0 = 0;
                                        int i13 = t82Var.U0;
                                        t82Var.B0();
                                        if (i13 < 0) {
                                            ef9 L2 = iwbVar.L(t82Var.T0);
                                            if (L2 != null) {
                                                View view3 = L2.a;
                                                if (view3 instanceof ro8) {
                                                    ((ro8) view3).setDivider(true);
                                                }
                                            }
                                            iwbVar.setItemAnimator(j82Var);
                                            v30Var.p(t82Var.U0, 3);
                                        }
                                    } else {
                                        t82Var.j0 = 0;
                                        t82Var.k0 = 0;
                                        int i14 = t82Var.U0;
                                        t82Var.B0();
                                        iwbVar.setItemAnimator(j82Var);
                                        v30Var.q(i14, 3);
                                        ef9 L3 = iwbVar.L(t82Var.T0);
                                        if (L3 != null) {
                                            View view4 = L3.a;
                                            if (view4 instanceof ro8) {
                                                ((ro8) view4).setDivider(false);
                                            }
                                        }
                                    }
                                    if (t82Var.j0 == 0 && t82Var.k0 == 0) {
                                        z3 = false;
                                    } else {
                                        z3 = true;
                                    }
                                    z2 = z3;
                                } else if (i == t82Var.P0) {
                                    z2 = !t82Var.g0;
                                    t82Var.g0 = z2;
                                } else if (i == t82Var.L0) {
                                    z2 = !t82Var.s0;
                                    t82Var.s0 = z2;
                                    t82Var.B0();
                                    int i15 = t82Var.K0;
                                    if (i15 >= 0 && i12 < 0) {
                                        iwbVar.setItemAnimator(j82Var);
                                        v30Var.i(t82Var.K0);
                                    } else if (i12 >= 0 && i15 < 0) {
                                        iwbVar.setItemAnimator(j82Var);
                                        v30Var.r(i12);
                                    }
                                } else if (i == t82Var.R0) {
                                    boolean z7 = t82Var.n0;
                                    z2 = !z7;
                                    t82Var.n0 = z2;
                                    if (z7 && t82Var.o0) {
                                        boolean z8 = false;
                                        for (int i16 = 0; i16 < zArr.length; i16++) {
                                            if (z8) {
                                                zArr[i16] = false;
                                            } else if (zArr[i16]) {
                                                z8 = true;
                                            }
                                        }
                                    }
                                    int childCount = iwbVar.getChildCount();
                                    for (int i17 = 0; i17 < childCount; i17++) {
                                        ef9 U = iwbVar.U(iwbVar.getChildAt(i17));
                                        if (U.f == 5) {
                                            ((to8) U.a).a.a(t82Var.n0, true);
                                        }
                                    }
                                } else if (i == t82Var.V0) {
                                    z2 = !t82Var.l0;
                                    t82Var.l0 = z2;
                                } else if (i == t82Var.S0) {
                                    if (!t82Var.q0) {
                                        iwbVar.setItemAnimator(j82Var);
                                        z2 = !t82Var.o0;
                                        t82Var.o0 = z2;
                                        int i18 = t82Var.A0;
                                        t82Var.B0();
                                        if (t82Var.o0) {
                                            v30Var.p(t82Var.A0, 3);
                                        } else {
                                            v30Var.q(i18, 3);
                                        }
                                        v30Var.g(t82Var.M0);
                                        if (t82Var.o0) {
                                            t82Var.g0 = false;
                                            int i19 = t82Var.P0;
                                            if (i19 >= 0) {
                                                ef9 L4 = iwbVar.L(i19);
                                                if (L4 != null) {
                                                    ((ro8) L4.a).setChecked(false);
                                                } else {
                                                    v30Var.g(t82Var.P0);
                                                }
                                            }
                                        } else {
                                            int i20 = t82Var.P0;
                                            if (i20 >= 0 && iwbVar.L(i20) == null) {
                                                v30Var.g(t82Var.P0);
                                            }
                                        }
                                        t82Var.e0();
                                        if (t82Var.o0 && !t82Var.n0) {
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
                        if (t82Var.p0 && !t82Var.o0) {
                            iwbVar.getChildCount();
                            vk5Var.a();
                        }
                        for (int i22 = t82Var.F0; i22 < t82Var.F0 + t82Var.b0; i22++) {
                            ef9 L5 = iwbVar.L(i22);
                            if (L5 != null) {
                                View view5 = L5.a;
                                if (view5 instanceof to8) {
                                    to8 to8Var = (to8) view5;
                                    to8Var.n(t82Var.o0, true);
                                    to8Var.r.a(zArr[i22 - t82Var.F0], z5);
                                    if (to8Var.getTop() > ul.M(40.0f) && i == t82Var.S0 && !t82Var.p0) {
                                        vk5Var.setText(fg6.M0(2131746830, null));
                                        vk5Var.c(to8Var.getCheckBox());
                                        t82Var.p0 = true;
                                    }
                                }
                            }
                        }
                        if (z4) {
                            ((osb) view).setChecked(z2);
                        } else if (view instanceof ro8) {
                            ((ro8) view).setChecked(z2);
                        }
                        t82Var.h0();
                        return;
                    }
                    return;
                }
                break;
            default:
                t04 t04Var = (t04) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                e eVar = (e) obj;
                f04 f04Var = t04Var.k1;
                if (arrayList2 != null && arrayList2.size() > 1) {
                    if (SystemClock.elapsedRealtime() - t04Var.G1 >= 250) {
                        int i23 = 0;
                        while (true) {
                            ArrayList[] arrayListArr = f04Var.c;
                            if (i3 < arrayListArr.length) {
                                int size = arrayListArr[i3].size();
                                if (f04Var.c.length > 1) {
                                    size = Math.min(t04Var.t1.J << 1, size);
                                }
                                i23 += size + 2;
                                if (i >= i23) {
                                    i3++;
                                }
                            }
                        }
                        ArrayList arrayList3 = f04Var.b;
                        if (arrayList3 != null && i3 < arrayList3.size()) {
                            tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) f04Var.b.get(i3);
                        }
                        if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                            ArrayList arrayList4 = new ArrayList();
                            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                            tL_inputStickerSetID.id = stickerSet.id;
                            tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                            arrayList4.add(tL_inputStickerSetID);
                            new g04(t04Var, eVar, t04Var.getContext(), this.b, arrayList4).show();
                            return;
                        }
                        return;
                    }
                    return;
                }
                o8 o8Var = t04Var.w1;
                if (o8Var != null) {
                    o8Var.d(true);
                    t04Var.w1 = null;
                    return;
                } else if ((eVar instanceof gw1) && ((gw1) eVar).a0.getVisibility() == 0 && (view instanceof m04)) {
                    um umVar = ((m04) view).c;
                    try {
                        TLRPC.Document document = umVar.document;
                        if (document == null) {
                            document = jm.e(t04Var.a, umVar.getDocumentId());
                        }
                        SpannableString spannableString = new SpannableString(k97.U(document));
                        spannableString.setSpan(umVar, 0, spannableString.length(), 33);
                        ((gw1) eVar).a0.F0.getText().append((CharSequence) spannableString);
                        t04Var.B0();
                        t04Var.dismiss();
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

    public a82(t04 t04Var, ArrayList arrayList, e eVar, nvb nvbVar) {
        this.c = t04Var;
        this.d = arrayList;
        this.e = eVar;
        this.b = nvbVar;
    }
}
