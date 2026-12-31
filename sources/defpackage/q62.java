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
public final class q62 implements fb9 {
    public final byte a = 0;
    public final wue b;
    public final Object c;
    public final Object d;
    public final Object e;

    public q62(i72 i72Var, wue wueVar, s12 s12Var, Context context) {
        this.c = i72Var;
        this.b = wueVar;
        this.d = s12Var;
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
        dpd dpdVar = null;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                i72 i72Var = (i72) obj3;
                s12 s12Var = (s12) obj2;
                Context context = (Context) obj;
                xj5 xj5Var = i72Var.S;
                boolean[] zArr = i72Var.d0;
                lkf lkfVar = i72Var.c1;
                y62 y62Var = i72Var.P;
                st stVar = i72Var.N;
                pve pveVar = i72Var.O;
                int i4 = i72Var.a1;
                wue wueVar = this.b;
                if (i == i4) {
                    zy2 zy2Var = new zy2(i72Var.getContext(), wueVar);
                    zy2Var.e2 = new tq9(i72Var, (byte) 20);
                    ArrayList arrayList = i72Var.e1;
                    zy2Var.W1 = null;
                    zy2Var.i2 = new HashSet(arrayList);
                    zy2Var.show();
                    return;
                } else if (i == i72Var.X0) {
                    wx5 I = wx5.I(s12Var.b, wueVar, view);
                    int i5 = 0;
                    while (true) {
                        int[] iArr = i72Var.i1;
                        if (i5 < iArr.length) {
                            int i6 = iArr[i5];
                            vze a = vze.a(i6);
                            int i7 = ave.z8;
                            bwe.x(i72Var, a, i7, wueVar, PorterDuff.Mode.SRC_IN);
                            I.a(0, a, rf6.G(i6 / 3600, "Hours", new Object[0]), null, i7, ave.y8, new rg7(i72Var, i6, view, (byte) 16));
                            i5++;
                        } else {
                            I.b(2131232121, rf6.M0(2131746662, null), new wo1(i72Var, context, view, wueVar, (byte) 6), false);
                            I.t = false;
                            I.s = (short) 0;
                            I.c0();
                            return;
                        }
                    }
                } else if (i == i72Var.J0) {
                    i72Var.c0();
                    return;
                } else {
                    boolean z4 = view instanceof vre;
                    if (z4 || (view instanceof gn8)) {
                        boolean z5 = i72Var.r0;
                        a72 a72Var = i72Var.R;
                        if (a72Var != null) {
                            a72Var.f();
                        }
                        lkf[] lkfVarArr = i72Var.d1;
                        int length = lkfVarArr.length;
                        int i8 = 0;
                        while (true) {
                            if (i8 < length) {
                                lkf lkfVar2 = lkfVarArr[i8];
                                int i9 = i2;
                                if (i == lkfVar2.b) {
                                    boolean z6 = lkfVar2.a;
                                    z2 = !z6;
                                    lkfVar2.a = z2;
                                    int i10 = lkfVar.b;
                                    i72 i72Var2 = (i72) lkfVar.c;
                                    st stVar2 = i72Var2.N;
                                    if (i == i10) {
                                        pveVar.setItemAnimator(y62Var);
                                        int i11 = lkfVar.b;
                                        if (i11 >= 0) {
                                            rc9 N = i72Var2.O.N(i11);
                                            if (N != null) {
                                                View view2 = N.a;
                                                if (view2 instanceof gn8) {
                                                    ((gn8) view2).setDivider(z2);
                                                }
                                            }
                                            stVar2.g(lkfVar.b);
                                        }
                                        if (!z6) {
                                            stVar2.p(lkfVar.b + 1, i9);
                                        } else {
                                            stVar2.q(lkfVar.b + i9, i9);
                                        }
                                        i72Var.B0();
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
                            if (i == i72Var.Q0) {
                                z2 = i72Var.p0;
                                i72Var.p0 = !z2;
                                i72Var.e0();
                            } else {
                                int i12 = i72Var.N0;
                                if (i == i12) {
                                    z2 = !i72Var.u0;
                                    i72Var.u0 = z2;
                                } else if (i == i72Var.R0) {
                                    if (!i72Var.r0 && !i72Var.p0) {
                                        i72Var.l0 = !i72Var.l0;
                                    }
                                    z2 = i72Var.l0;
                                } else if (i == i72Var.T0) {
                                    z2 = !i72Var.k0;
                                    i72Var.k0 = z2;
                                } else if (i == i72Var.W0) {
                                    if (i72Var.m0 == 0 && i72Var.n0 == 0) {
                                        i72Var.m0 = 86400;
                                        i72Var.n0 = 0;
                                        int i13 = i72Var.X0;
                                        i72Var.B0();
                                        if (i13 < 0) {
                                            rc9 N2 = pveVar.N(i72Var.W0);
                                            if (N2 != null) {
                                                View view3 = N2.a;
                                                if (view3 instanceof gn8) {
                                                    ((gn8) view3).setDivider(true);
                                                }
                                            }
                                            pveVar.setItemAnimator(y62Var);
                                            stVar.p(i72Var.X0, 3);
                                        }
                                    } else {
                                        i72Var.m0 = 0;
                                        i72Var.n0 = 0;
                                        int i14 = i72Var.X0;
                                        i72Var.B0();
                                        pveVar.setItemAnimator(y62Var);
                                        stVar.q(i14, 3);
                                        rc9 N3 = pveVar.N(i72Var.W0);
                                        if (N3 != null) {
                                            View view4 = N3.a;
                                            if (view4 instanceof gn8) {
                                                ((gn8) view4).setDivider(false);
                                            }
                                        }
                                    }
                                    if (i72Var.m0 == 0 && i72Var.n0 == 0) {
                                        z3 = false;
                                    } else {
                                        z3 = true;
                                    }
                                    z2 = z3;
                                } else if (i == i72Var.S0) {
                                    z2 = !i72Var.j0;
                                    i72Var.j0 = z2;
                                } else if (i == i72Var.O0) {
                                    z2 = !i72Var.v0;
                                    i72Var.v0 = z2;
                                    i72Var.B0();
                                    int i15 = i72Var.N0;
                                    if (i15 >= 0 && i12 < 0) {
                                        pveVar.setItemAnimator(y62Var);
                                        stVar.i(i72Var.N0);
                                    } else if (i12 >= 0 && i15 < 0) {
                                        pveVar.setItemAnimator(y62Var);
                                        stVar.s(i12);
                                    }
                                } else if (i == i72Var.U0) {
                                    boolean z7 = i72Var.q0;
                                    z2 = !z7;
                                    i72Var.q0 = z2;
                                    if (z7 && i72Var.r0) {
                                        boolean z8 = false;
                                        for (int i16 = 0; i16 < zArr.length; i16++) {
                                            if (z8) {
                                                zArr[i16] = false;
                                            } else if (zArr[i16]) {
                                                z8 = true;
                                            }
                                        }
                                    }
                                    int childCount = pveVar.getChildCount();
                                    for (int i17 = 0; i17 < childCount; i17++) {
                                        rc9 W = pveVar.W(pveVar.getChildAt(i17));
                                        if (W.f == 5) {
                                            ((in8) W.a).a.a(i72Var.q0, true);
                                        }
                                    }
                                } else if (i == i72Var.Y0) {
                                    z2 = !i72Var.o0;
                                    i72Var.o0 = z2;
                                } else if (i == i72Var.V0) {
                                    if (!i72Var.t0) {
                                        pveVar.setItemAnimator(y62Var);
                                        z2 = !i72Var.r0;
                                        i72Var.r0 = z2;
                                        int i18 = i72Var.D0;
                                        i72Var.B0();
                                        if (i72Var.r0) {
                                            stVar.p(i72Var.D0, 3);
                                        } else {
                                            stVar.q(i18, 3);
                                        }
                                        stVar.g(i72Var.P0);
                                        if (i72Var.r0) {
                                            i72Var.j0 = false;
                                            int i19 = i72Var.S0;
                                            if (i19 >= 0) {
                                                rc9 N4 = pveVar.N(i19);
                                                if (N4 != null) {
                                                    ((gn8) N4.a).setChecked(false);
                                                } else {
                                                    stVar.g(i72Var.S0);
                                                }
                                            }
                                        } else {
                                            int i20 = i72Var.S0;
                                            if (i20 >= 0 && pveVar.N(i20) == null) {
                                                stVar.g(i72Var.S0);
                                            }
                                        }
                                        i72Var.e0();
                                        if (i72Var.r0 && !i72Var.q0) {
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
                        if (i72Var.s0 && !i72Var.r0) {
                            pveVar.getChildCount();
                            xj5Var.a();
                        }
                        for (int i22 = i72Var.I0; i22 < i72Var.I0 + i72Var.e0; i22++) {
                            rc9 N5 = pveVar.N(i22);
                            if (N5 != null) {
                                View view5 = N5.a;
                                if (view5 instanceof in8) {
                                    in8 in8Var = (in8) view5;
                                    in8Var.n(i72Var.r0, true);
                                    in8Var.r.a(zArr[i22 - i72Var.I0], z5);
                                    if (in8Var.getTop() > pm.M(40.0f) && i == i72Var.V0 && !i72Var.s0) {
                                        xj5Var.setText(rf6.M0(2131746686, null));
                                        xj5Var.c(in8Var.getCheckBox());
                                        i72Var.s0 = true;
                                    }
                                }
                            }
                        }
                        if (z4) {
                            ((vre) view).setChecked(z2);
                        } else if (view instanceof gn8) {
                            ((gn8) view).setChecked(z2);
                        }
                        i72Var.h0();
                        return;
                    }
                    return;
                }
                break;
            default:
                l04 l04Var = (l04) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                e eVar = (e) obj;
                c04 c04Var = l04Var.n1;
                if (arrayList2 != null && arrayList2.size() > 1) {
                    if (SystemClock.elapsedRealtime() - l04Var.J1 >= 250) {
                        int i23 = 0;
                        while (true) {
                            ArrayList[] arrayListArr = c04Var.c;
                            if (i3 < arrayListArr.length) {
                                int size = arrayListArr[i3].size();
                                if (c04Var.c.length > 1) {
                                    size = Math.min(l04Var.w1.J << 1, size);
                                }
                                i23 += size + 2;
                                if (i >= i23) {
                                    i3++;
                                }
                            }
                        }
                        ArrayList arrayList3 = c04Var.b;
                        if (arrayList3 != null && i3 < arrayList3.size()) {
                            dpdVar = (dpd) c04Var.b.get(i3);
                        }
                        if (dpdVar != null && dpdVar.set != null) {
                            ArrayList arrayList4 = new ArrayList();
                            ?? tLObject = new TLObject();
                            rzc rzcVar = dpdVar.set;
                            tLObject.id = rzcVar.id;
                            tLObject.access_hash = rzcVar.access_hash;
                            arrayList4.add(tLObject);
                            new fq1(l04Var, eVar, l04Var.getContext(), this.b, arrayList4, (byte) 1).show();
                            return;
                        }
                        return;
                    }
                    return;
                }
                o8 o8Var = l04Var.z1;
                if (o8Var != null) {
                    o8Var.d(true);
                    l04Var.z1 = null;
                    return;
                } else if ((eVar instanceof wu1) && ((wu1) eVar).e0.getVisibility() == 0 && (view instanceof f04)) {
                    pn pnVar = ((f04) view).a;
                    try {
                        TLRPC.Document document = pnVar.document;
                        if (document == null) {
                            document = en.e(l04Var.a, pnVar.getDocumentId());
                        }
                        SpannableString spannableString = new SpannableString(z77.V(document));
                        spannableString.setSpan(pnVar, 0, spannableString.length(), 33);
                        ((wu1) eVar).e0.I0.getText().append((CharSequence) spannableString);
                        l04Var.B0();
                        l04Var.dismiss();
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

    public q62(l04 l04Var, ArrayList arrayList, e eVar, wue wueVar) {
        this.c = l04Var;
        this.d = arrayList;
        this.e = eVar;
        this.b = wueVar;
    }
}
