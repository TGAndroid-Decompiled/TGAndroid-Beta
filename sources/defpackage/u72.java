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
public final class u72 implements ye9 {
    public final byte a = 1;
    public final wie b;
    public final Object c;
    public final Object d;
    public final Object e;

    public u72(o82 o82Var, wie wieVar, v22 v22Var, Context context) {
        this.c = o82Var;
        this.b = wieVar;
        this.d = v22Var;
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
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                o82 o82Var = (o82) obj3;
                v22 v22Var = (v22) obj2;
                Context context = (Context) obj;
                zm5 zm5Var = o82Var.S;
                boolean[] zArr = o82Var.d0;
                q8f q8fVar = o82Var.c1;
                d82 d82Var = o82Var.P;
                m82 m82Var = o82Var.N;
                qje qjeVar = o82Var.O;
                int i4 = o82Var.a1;
                wie wieVar = this.b;
                if (i == i4) {
                    m03 m03Var = new m03(o82Var.getContext(), wieVar);
                    m03Var.e2 = new i75(o82Var, (byte) 21);
                    ArrayList arrayList = o82Var.e1;
                    m03Var.W1 = null;
                    m03Var.i2 = new HashSet(arrayList);
                    m03Var.show();
                    return;
                } else if (i == o82Var.X0) {
                    g16 I = g16.I(v22Var.b, wieVar, view);
                    int i5 = 0;
                    while (true) {
                        int[] iArr = o82Var.i1;
                        if (i5 < iArr.length) {
                            int i6 = iArr[i5];
                            xne a = xne.a(i6);
                            int i7 = aje.z8;
                            cke.x(o82Var, a, i7, wieVar, PorterDuff.Mode.SRC_IN);
                            I.a(0, a, ki6.G(i6 / 3600, "Hours", new Object[0]), null, i7, aje.y8, new ll7(o82Var, i6, view, (byte) 16));
                            i5++;
                        } else {
                            I.b(2131232121, ki6.M0(2131746695, null), new mp1(o82Var, context, view, wieVar, (byte) 6), false);
                            I.t = false;
                            I.s = (short) 0;
                            I.c0();
                            return;
                        }
                    }
                } else if (i == o82Var.J0) {
                    o82Var.d0();
                    return;
                } else {
                    boolean z4 = view instanceof xfe;
                    if (z4 || (view instanceof jq8)) {
                        boolean z5 = o82Var.r0;
                        f82 f82Var = o82Var.R;
                        if (f82Var != null) {
                            f82Var.f();
                        }
                        q8f[] q8fVarArr = o82Var.d1;
                        int length = q8fVarArr.length;
                        int i8 = 0;
                        while (true) {
                            if (i8 < length) {
                                q8f q8fVar2 = q8fVarArr[i8];
                                int i9 = i2;
                                if (i == q8fVar2.b) {
                                    boolean z6 = q8fVar2.a;
                                    z2 = !z6;
                                    q8fVar2.a = z2;
                                    int i10 = q8fVar.b;
                                    o82 o82Var2 = (o82) q8fVar.c;
                                    m82 m82Var2 = o82Var2.N;
                                    if (i == i10) {
                                        qjeVar.setItemAnimator(d82Var);
                                        int i11 = q8fVar.b;
                                        if (i11 >= 0) {
                                            kg9 N = o82Var2.O.N(i11);
                                            if (N != null) {
                                                View view2 = N.a;
                                                if (view2 instanceof jq8) {
                                                    ((jq8) view2).setDivider(z2);
                                                }
                                            }
                                            m82Var2.g(q8fVar.b);
                                        }
                                        if (!z6) {
                                            m82Var2.p(q8fVar.b + 1, i9);
                                        } else {
                                            m82Var2.q(q8fVar.b + i9, i9);
                                        }
                                        o82Var.C0();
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
                            if (i == o82Var.Q0) {
                                z2 = o82Var.p0;
                                o82Var.p0 = !z2;
                                o82Var.f0();
                            } else {
                                int i12 = o82Var.N0;
                                if (i == i12) {
                                    z2 = !o82Var.u0;
                                    o82Var.u0 = z2;
                                } else if (i == o82Var.R0) {
                                    if (!o82Var.r0 && !o82Var.p0) {
                                        o82Var.l0 = !o82Var.l0;
                                    }
                                    z2 = o82Var.l0;
                                } else if (i == o82Var.T0) {
                                    z2 = !o82Var.k0;
                                    o82Var.k0 = z2;
                                } else if (i == o82Var.W0) {
                                    if (o82Var.m0 == 0 && o82Var.n0 == 0) {
                                        o82Var.m0 = 86400;
                                        o82Var.n0 = 0;
                                        int i13 = o82Var.X0;
                                        o82Var.C0();
                                        if (i13 < 0) {
                                            kg9 N2 = qjeVar.N(o82Var.W0);
                                            if (N2 != null) {
                                                View view3 = N2.a;
                                                if (view3 instanceof jq8) {
                                                    ((jq8) view3).setDivider(true);
                                                }
                                            }
                                            qjeVar.setItemAnimator(d82Var);
                                            m82Var.p(o82Var.X0, 3);
                                        }
                                    } else {
                                        o82Var.m0 = 0;
                                        o82Var.n0 = 0;
                                        int i14 = o82Var.X0;
                                        o82Var.C0();
                                        qjeVar.setItemAnimator(d82Var);
                                        m82Var.q(i14, 3);
                                        kg9 N3 = qjeVar.N(o82Var.W0);
                                        if (N3 != null) {
                                            View view4 = N3.a;
                                            if (view4 instanceof jq8) {
                                                ((jq8) view4).setDivider(false);
                                            }
                                        }
                                    }
                                    if (o82Var.m0 == 0 && o82Var.n0 == 0) {
                                        z3 = false;
                                    } else {
                                        z3 = true;
                                    }
                                    z2 = z3;
                                } else if (i == o82Var.S0) {
                                    z2 = !o82Var.j0;
                                    o82Var.j0 = z2;
                                } else if (i == o82Var.O0) {
                                    z2 = !o82Var.v0;
                                    o82Var.v0 = z2;
                                    o82Var.C0();
                                    int i15 = o82Var.N0;
                                    if (i15 >= 0 && i12 < 0) {
                                        qjeVar.setItemAnimator(d82Var);
                                        m82Var.i(o82Var.N0);
                                    } else if (i12 >= 0 && i15 < 0) {
                                        qjeVar.setItemAnimator(d82Var);
                                        m82Var.s(i12);
                                    }
                                } else if (i == o82Var.U0) {
                                    boolean z7 = o82Var.q0;
                                    z2 = !z7;
                                    o82Var.q0 = z2;
                                    if (z7 && o82Var.r0) {
                                        boolean z8 = false;
                                        for (int i16 = 0; i16 < zArr.length; i16++) {
                                            if (z8) {
                                                zArr[i16] = false;
                                            } else if (zArr[i16]) {
                                                z8 = true;
                                            }
                                        }
                                    }
                                    int childCount = qjeVar.getChildCount();
                                    for (int i17 = 0; i17 < childCount; i17++) {
                                        kg9 W = qjeVar.W(qjeVar.getChildAt(i17));
                                        if (W.f == 5) {
                                            ((lq8) W.a).a.a(o82Var.q0, true);
                                        }
                                    }
                                } else if (i == o82Var.Y0) {
                                    z2 = !o82Var.o0;
                                    o82Var.o0 = z2;
                                } else if (i == o82Var.V0) {
                                    if (!o82Var.t0) {
                                        qjeVar.setItemAnimator(d82Var);
                                        z2 = !o82Var.r0;
                                        o82Var.r0 = z2;
                                        int i18 = o82Var.D0;
                                        o82Var.C0();
                                        if (o82Var.r0) {
                                            m82Var.p(o82Var.D0, 3);
                                        } else {
                                            m82Var.q(i18, 3);
                                        }
                                        m82Var.g(o82Var.P0);
                                        if (o82Var.r0) {
                                            o82Var.j0 = false;
                                            int i19 = o82Var.S0;
                                            if (i19 >= 0) {
                                                kg9 N4 = qjeVar.N(i19);
                                                if (N4 != null) {
                                                    ((jq8) N4.a).setChecked(false);
                                                } else {
                                                    m82Var.g(o82Var.S0);
                                                }
                                            }
                                        } else {
                                            int i20 = o82Var.S0;
                                            if (i20 >= 0 && qjeVar.N(i20) == null) {
                                                m82Var.g(o82Var.S0);
                                            }
                                        }
                                        o82Var.f0();
                                        if (o82Var.r0 && !o82Var.q0) {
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
                        if (o82Var.s0 && !o82Var.r0) {
                            qjeVar.getChildCount();
                            zm5Var.a();
                        }
                        for (int i22 = o82Var.I0; i22 < o82Var.I0 + o82Var.e0; i22++) {
                            kg9 N5 = qjeVar.N(i22);
                            if (N5 != null) {
                                View view5 = N5.a;
                                if (view5 instanceof lq8) {
                                    lq8 lq8Var = (lq8) view5;
                                    lq8Var.n(o82Var.r0, true);
                                    lq8Var.r.a(zArr[i22 - o82Var.I0], z5);
                                    if (lq8Var.getTop() > nm.M(40.0f) && i == o82Var.V0 && !o82Var.s0) {
                                        zm5Var.setText(ki6.M0(2131746719, null));
                                        zm5Var.c(lq8Var.getCheckBox());
                                        o82Var.s0 = true;
                                    }
                                }
                            }
                        }
                        if (z4) {
                            ((xfe) view).setChecked(z2);
                        } else if (view instanceof jq8) {
                            ((jq8) view).setChecked(z2);
                        }
                        o82Var.i0();
                        return;
                    }
                    return;
                }
                break;
            default:
                e24 e24Var = (e24) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                e eVar = (e) obj;
                s14 s14Var = e24Var.n1;
                if (arrayList2 != null && arrayList2.size() > 1) {
                    if (SystemClock.elapsedRealtime() - e24Var.J1 >= 250) {
                        int i23 = 0;
                        while (true) {
                            ArrayList[] arrayListArr = s14Var.c;
                            if (i3 < arrayListArr.length) {
                                int size = arrayListArr[i3].size();
                                if (s14Var.c.length > 1) {
                                    size = Math.min(e24Var.w1.J << 1, size);
                                }
                                i23 += size + 2;
                                if (i >= i23) {
                                    i3++;
                                }
                            }
                        }
                        ArrayList arrayList3 = s14Var.b;
                        if (arrayList3 != null && i3 < arrayList3.size()) {
                            tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) s14Var.b.get(i3);
                        }
                        if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                            ArrayList arrayList4 = new ArrayList();
                            ?? tLObject = new TLObject();
                            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                            tLObject.id = stickerSet.id;
                            tLObject.access_hash = stickerSet.access_hash;
                            arrayList4.add(tLObject);
                            new wq1(e24Var, eVar, e24Var.getContext(), this.b, arrayList4, (byte) 1).show();
                            return;
                        }
                        return;
                    }
                    return;
                }
                m8 m8Var = e24Var.z1;
                if (m8Var != null) {
                    m8Var.d(true);
                    e24Var.z1 = null;
                    return;
                } else if ((eVar instanceof yv1) && ((yv1) eVar).e0.getVisibility() == 0 && (view instanceof x14)) {
                    nn nnVar = ((x14) view).a;
                    try {
                        TLRPC.Document document = nnVar.document;
                        if (document == null) {
                            document = cn.e(e24Var.a, nnVar.getDocumentId());
                        }
                        SpannableString spannableString = new SpannableString(xa7.V(document));
                        spannableString.setSpan(nnVar, 0, spannableString.length(), 33);
                        ((yv1) eVar).e0.I0.getText().append((CharSequence) spannableString);
                        e24Var.C0();
                        e24Var.dismiss();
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

    public u72(e24 e24Var, ArrayList arrayList, e eVar, wie wieVar) {
        this.c = e24Var;
        this.d = arrayList;
        this.e = eVar;
        this.b = wieVar;
    }
}
