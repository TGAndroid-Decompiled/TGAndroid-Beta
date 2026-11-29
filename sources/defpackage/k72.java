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
public final class k72 implements i99 {
    public final byte a = 0;
    public final wqb b;
    public final Object c;
    public final Object d;
    public final Object e;

    public k72(d82 d82Var, wqb wqbVar, o22 o22Var, Context context) {
        this.c = d82Var;
        this.b = wqbVar;
        this.d = o22Var;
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
                d82 d82Var = (d82) obj3;
                o22 o22Var = (o22) obj2;
                Context context = (Context) obj;
                fi5 fi5Var = d82Var.E;
                boolean[] zArr = d82Var.M;
                egc egcVar = d82Var.O0;
                t72 t72Var = d82Var.w;
                s30 s30Var = d82Var.r;
                srb srbVar = d82Var.s;
                int i4 = d82Var.M0;
                wqb wqbVar = this.b;
                if (i == i4) {
                    xz2 xz2Var = new xz2(d82Var.getContext(), wqbVar);
                    xz2Var.f2 = new p15(d82Var);
                    ArrayList arrayList = d82Var.Q0;
                    xz2Var.X1 = null;
                    xz2Var.j2 = new HashSet(arrayList);
                    xz2Var.show();
                    return;
                } else if (i == d82Var.J0) {
                    bw5 G = bw5.G(o22Var.c, wqbVar, view);
                    int i5 = 0;
                    while (true) {
                        int[] iArr = d82Var.U0;
                        if (i5 < iArr.length) {
                            int i6 = iArr[i5];
                            tvb a = tvb.a(i6);
                            int i7 = brb.F8;
                            asb.x(d82Var, a, i7, wqbVar, PorterDuff.Mode.SRC_IN);
                            G.a(0, a, nd6.G(i6 / 3600, "Hours", new Object[0]), null, i7, brb.E8, new eh7(d82Var, i6, view, (byte) 16));
                            i5++;
                        } else {
                            G.b(2131232112, nd6.M0(2131746826, null), new bp1(d82Var, context, view, wqbVar, (byte) 6), false);
                            G.t = false;
                            G.s = (short) 0;
                            G.a0();
                            return;
                        }
                    }
                } else if (i == d82Var.v0) {
                    d82Var.O();
                    return;
                } else {
                    boolean z4 = view instanceof xnb;
                    if (z4 || (view instanceof jk8)) {
                        boolean z5 = d82Var.d0;
                        v72 v72Var = d82Var.y;
                        if (v72Var != null) {
                            v72Var.f();
                        }
                        egc[] egcVarArr = d82Var.P0;
                        int length = egcVarArr.length;
                        int i8 = 0;
                        while (true) {
                            if (i8 < length) {
                                egc egcVar2 = egcVarArr[i8];
                                int i9 = i2;
                                if (i == egcVar2.b) {
                                    boolean z6 = egcVar2.a;
                                    z2 = !z6;
                                    egcVar2.a = z2;
                                    int i10 = egcVar.b;
                                    d82 d82Var2 = (d82) egcVar.c;
                                    s30 s30Var2 = d82Var2.r;
                                    if (i == i10) {
                                        srbVar.setItemAnimator(t72Var);
                                        int i11 = egcVar.b;
                                        if (i11 >= 0) {
                                            xa9 L = d82Var2.s.L(i11);
                                            if (L != null) {
                                                View view2 = L.a;
                                                if (view2 instanceof jk8) {
                                                    ((jk8) view2).setDivider(z2);
                                                }
                                            }
                                            s30Var2.g(egcVar.b);
                                        }
                                        if (!z6) {
                                            s30Var2.p(egcVar.b + 1, i9);
                                        } else {
                                            s30Var2.q(egcVar.b + i9, i9);
                                        }
                                        d82Var.n0();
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
                            if (i == d82Var.C0) {
                                z2 = d82Var.b0;
                                d82Var.b0 = !z2;
                                d82Var.Q();
                            } else {
                                int i12 = d82Var.z0;
                                if (i == i12) {
                                    z2 = !d82Var.g0;
                                    d82Var.g0 = z2;
                                } else if (i == d82Var.D0) {
                                    if (!d82Var.d0 && !d82Var.b0) {
                                        d82Var.U = !d82Var.U;
                                    }
                                    z2 = d82Var.U;
                                } else if (i == d82Var.F0) {
                                    z2 = !d82Var.T;
                                    d82Var.T = z2;
                                } else if (i == d82Var.I0) {
                                    if (d82Var.V == 0 && d82Var.W == 0) {
                                        d82Var.V = 86400;
                                        d82Var.W = 0;
                                        int i13 = d82Var.J0;
                                        d82Var.n0();
                                        if (i13 < 0) {
                                            xa9 L2 = srbVar.L(d82Var.I0);
                                            if (L2 != null) {
                                                View view3 = L2.a;
                                                if (view3 instanceof jk8) {
                                                    ((jk8) view3).setDivider(true);
                                                }
                                            }
                                            srbVar.setItemAnimator(t72Var);
                                            s30Var.p(d82Var.J0, 3);
                                        }
                                    } else {
                                        d82Var.V = 0;
                                        d82Var.W = 0;
                                        int i14 = d82Var.J0;
                                        d82Var.n0();
                                        srbVar.setItemAnimator(t72Var);
                                        s30Var.q(i14, 3);
                                        xa9 L3 = srbVar.L(d82Var.I0);
                                        if (L3 != null) {
                                            View view4 = L3.a;
                                            if (view4 instanceof jk8) {
                                                ((jk8) view4).setDivider(false);
                                            }
                                        }
                                    }
                                    if (d82Var.V == 0 && d82Var.W == 0) {
                                        z3 = false;
                                    } else {
                                        z3 = true;
                                    }
                                    z2 = z3;
                                } else if (i == d82Var.E0) {
                                    z2 = !d82Var.S;
                                    d82Var.S = z2;
                                } else if (i == d82Var.A0) {
                                    z2 = !d82Var.h0;
                                    d82Var.h0 = z2;
                                    d82Var.n0();
                                    int i15 = d82Var.z0;
                                    if (i15 >= 0 && i12 < 0) {
                                        srbVar.setItemAnimator(t72Var);
                                        s30Var.i(d82Var.z0);
                                    } else if (i12 >= 0 && i15 < 0) {
                                        srbVar.setItemAnimator(t72Var);
                                        s30Var.s(i12);
                                    }
                                } else if (i == d82Var.G0) {
                                    boolean z7 = d82Var.c0;
                                    z2 = !z7;
                                    d82Var.c0 = z2;
                                    if (z7 && d82Var.d0) {
                                        boolean z8 = false;
                                        for (int i16 = 0; i16 < zArr.length; i16++) {
                                            if (z8) {
                                                zArr[i16] = false;
                                            } else if (zArr[i16]) {
                                                z8 = true;
                                            }
                                        }
                                    }
                                    int childCount = srbVar.getChildCount();
                                    for (int i17 = 0; i17 < childCount; i17++) {
                                        xa9 U = srbVar.U(srbVar.getChildAt(i17));
                                        if (U.f == 5) {
                                            ((lk8) U.a).a.a(d82Var.c0, true);
                                        }
                                    }
                                } else if (i == d82Var.K0) {
                                    z2 = !d82Var.a0;
                                    d82Var.a0 = z2;
                                } else if (i == d82Var.H0) {
                                    if (!d82Var.f0) {
                                        srbVar.setItemAnimator(t72Var);
                                        z2 = !d82Var.d0;
                                        d82Var.d0 = z2;
                                        int i18 = d82Var.p0;
                                        d82Var.n0();
                                        if (d82Var.d0) {
                                            s30Var.p(d82Var.p0, 3);
                                        } else {
                                            s30Var.q(i18, 3);
                                        }
                                        s30Var.g(d82Var.B0);
                                        if (d82Var.d0) {
                                            d82Var.S = false;
                                            int i19 = d82Var.E0;
                                            if (i19 >= 0) {
                                                xa9 L4 = srbVar.L(i19);
                                                if (L4 != null) {
                                                    ((jk8) L4.a).setChecked(false);
                                                } else {
                                                    s30Var.g(d82Var.E0);
                                                }
                                            }
                                        } else {
                                            int i20 = d82Var.E0;
                                            if (i20 >= 0 && srbVar.L(i20) == null) {
                                                s30Var.g(d82Var.E0);
                                            }
                                        }
                                        d82Var.Q();
                                        if (d82Var.d0 && !d82Var.c0) {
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
                        if (d82Var.e0 && !d82Var.d0) {
                            srbVar.getChildCount();
                            fi5Var.a();
                        }
                        for (int i22 = d82Var.u0; i22 < d82Var.u0 + d82Var.N; i22++) {
                            xa9 L5 = srbVar.L(i22);
                            if (L5 != null) {
                                View view5 = L5.a;
                                if (view5 instanceof lk8) {
                                    lk8 lk8Var = (lk8) view5;
                                    lk8Var.n(d82Var.d0, true);
                                    lk8Var.r.a(zArr[i22 - d82Var.u0], z5);
                                    if (lk8Var.getTop() > hm.L(40.0f) && i == d82Var.H0 && !d82Var.e0) {
                                        fi5Var.setText(nd6.M0(2131746850, null));
                                        fi5Var.c(lk8Var.getCheckBox());
                                        d82Var.e0 = true;
                                    }
                                }
                            }
                        }
                        if (z4) {
                            ((xnb) view).setChecked(z2);
                        } else if (view instanceof jk8) {
                            ((jk8) view).setChecked(z2);
                        }
                        d82Var.S();
                        return;
                    }
                    return;
                }
                break;
            default:
                qz3 qz3Var = (qz3) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                e eVar = (e) obj;
                cz3 cz3Var = qz3Var.o1;
                if (arrayList2 != null && arrayList2.size() > 1) {
                    if (SystemClock.elapsedRealtime() - qz3Var.K1 >= 250) {
                        int i23 = 0;
                        while (true) {
                            ArrayList[] arrayListArr = cz3Var.c;
                            if (i3 < arrayListArr.length) {
                                int size = arrayListArr[i3].size();
                                if (cz3Var.c.length > 1) {
                                    size = Math.min(qz3Var.x1.J << 1, size);
                                }
                                i23 += size + 2;
                                if (i >= i23) {
                                    i3++;
                                }
                            }
                        }
                        ArrayList arrayList3 = cz3Var.b;
                        if (arrayList3 != null && i3 < arrayList3.size()) {
                            tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) cz3Var.b.get(i3);
                        }
                        if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                            ArrayList arrayList4 = new ArrayList();
                            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                            tL_inputStickerSetID.id = stickerSet.id;
                            tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                            arrayList4.add(tL_inputStickerSetID);
                            new dz3(qz3Var, eVar, qz3Var.getContext(), this.b, arrayList4).show();
                            return;
                        }
                        return;
                    }
                    return;
                }
                m8 m8Var = qz3Var.A1;
                if (m8Var != null) {
                    m8Var.d(true);
                    qz3Var.A1 = null;
                    return;
                } else if ((eVar instanceof zv1) && ((zv1) eVar).a0.getVisibility() == 0 && (view instanceof jz3)) {
                    hn hnVar = ((jz3) view).c;
                    try {
                        TLRPC.Document document = hnVar.document;
                        if (document == null) {
                            document = wm.e(qz3Var.a, hnVar.getDocumentId());
                        }
                        SpannableString spannableString = new SpannableString(s67.U(document));
                        spannableString.setSpan(hnVar, 0, spannableString.length(), 33);
                        ((zv1) eVar).a0.F0.getText().append((CharSequence) spannableString);
                        qz3Var.H0();
                        qz3Var.dismiss();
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

    public k72(qz3 qz3Var, ArrayList arrayList, e eVar, wqb wqbVar) {
        this.c = qz3Var;
        this.d = arrayList;
        this.e = eVar;
        this.b = wqbVar;
    }
}
