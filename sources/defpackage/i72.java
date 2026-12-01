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
public final class i72 implements hb9 {
    public final byte a = 0;
    public final ysb b;
    public final Object c;
    public final Object d;
    public final Object e;

    public i72(b82 b82Var, ysb ysbVar, j22 j22Var, Context context) {
        this.c = b82Var;
        this.b = ysbVar;
        this.d = j22Var;
        this.e = context;
    }

    @Override
    public final void c(int i, View view) {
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
                b82 b82Var = (b82) obj3;
                j22 j22Var = (j22) obj2;
                Context context = (Context) obj;
                mj5 mj5Var = b82Var.P;
                boolean[] zArr = b82Var.a0;
                fic ficVar = b82Var.Z0;
                r72 r72Var = b82Var.M;
                c30 c30Var = b82Var.K;
                stb stbVar = b82Var.L;
                int i4 = b82Var.X0;
                ysb ysbVar = this.b;
                if (i == i4) {
                    vz2 vz2Var = new vz2(b82Var.getContext(), ysbVar);
                    vz2Var.b2 = new red(b82Var);
                    ArrayList arrayList = b82Var.b1;
                    vz2Var.T1 = null;
                    vz2Var.f2 = new HashSet(arrayList);
                    vz2Var.show();
                    return;
                } else if (i == b82Var.U0) {
                    ix5 I = ix5.I(j22Var.b, ysbVar, view);
                    int i5 = 0;
                    while (true) {
                        int[] iArr = b82Var.f1;
                        if (i5 < iArr.length) {
                            int i6 = iArr[i5];
                            uxb a = uxb.a(i6);
                            int i7 = ctb.F8;
                            aub.x(b82Var, a, i7, ysbVar, PorterDuff.Mode.SRC_IN);
                            I.a(0, a, ve6.G(i6 / 3600, "Hours", new Object[0]), null, i7, ctb.E8, new mi7(b82Var, i6, view, (byte) 16));
                            i5++;
                        } else {
                            I.b(2131232114, ve6.M0(2131746850, null), new po1(b82Var, context, view, ysbVar, (byte) 6), false);
                            I.t = false;
                            I.s = (short) 0;
                            I.c0();
                            return;
                        }
                    }
                } else if (i == b82Var.G0) {
                    b82Var.c0();
                    return;
                } else {
                    boolean z4 = view instanceof zpb;
                    if (z4 || (view instanceof mm8)) {
                        boolean z5 = b82Var.o0;
                        t72 t72Var = b82Var.O;
                        if (t72Var != null) {
                            t72Var.f();
                        }
                        fic[] ficVarArr = b82Var.a1;
                        int length = ficVarArr.length;
                        int i8 = 0;
                        while (true) {
                            if (i8 < length) {
                                fic ficVar2 = ficVarArr[i8];
                                int i9 = i2;
                                if (i == ficVar2.b) {
                                    boolean z6 = ficVar2.a;
                                    z2 = !z6;
                                    ficVar2.a = z2;
                                    int i10 = ficVar.b;
                                    b82 b82Var2 = (b82) ficVar.c;
                                    c30 c30Var2 = b82Var2.K;
                                    if (i == i10) {
                                        stbVar.setItemAnimator(r72Var);
                                        int i11 = ficVar.b;
                                        if (i11 >= 0) {
                                            yc9 L = b82Var2.L.L(i11);
                                            if (L != null) {
                                                View view2 = L.a;
                                                if (view2 instanceof mm8) {
                                                    ((mm8) view2).setDivider(z2);
                                                }
                                            }
                                            c30Var2.g(ficVar.b);
                                        }
                                        if (!z6) {
                                            c30Var2.p(ficVar.b + 1, i9);
                                        } else {
                                            c30Var2.q(ficVar.b + i9, i9);
                                        }
                                        b82Var.B0();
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
                            if (i == b82Var.N0) {
                                z2 = b82Var.m0;
                                b82Var.m0 = !z2;
                                b82Var.e0();
                            } else {
                                int i12 = b82Var.K0;
                                if (i == i12) {
                                    z2 = !b82Var.r0;
                                    b82Var.r0 = z2;
                                } else if (i == b82Var.O0) {
                                    if (!b82Var.o0 && !b82Var.m0) {
                                        b82Var.i0 = !b82Var.i0;
                                    }
                                    z2 = b82Var.i0;
                                } else if (i == b82Var.Q0) {
                                    z2 = !b82Var.h0;
                                    b82Var.h0 = z2;
                                } else if (i == b82Var.T0) {
                                    if (b82Var.j0 == 0 && b82Var.k0 == 0) {
                                        b82Var.j0 = 86400;
                                        b82Var.k0 = 0;
                                        int i13 = b82Var.U0;
                                        b82Var.B0();
                                        if (i13 < 0) {
                                            yc9 L2 = stbVar.L(b82Var.T0);
                                            if (L2 != null) {
                                                View view3 = L2.a;
                                                if (view3 instanceof mm8) {
                                                    ((mm8) view3).setDivider(true);
                                                }
                                            }
                                            stbVar.setItemAnimator(r72Var);
                                            c30Var.p(b82Var.U0, 3);
                                        }
                                    } else {
                                        b82Var.j0 = 0;
                                        b82Var.k0 = 0;
                                        int i14 = b82Var.U0;
                                        b82Var.B0();
                                        stbVar.setItemAnimator(r72Var);
                                        c30Var.q(i14, 3);
                                        yc9 L3 = stbVar.L(b82Var.T0);
                                        if (L3 != null) {
                                            View view4 = L3.a;
                                            if (view4 instanceof mm8) {
                                                ((mm8) view4).setDivider(false);
                                            }
                                        }
                                    }
                                    if (b82Var.j0 == 0 && b82Var.k0 == 0) {
                                        z3 = false;
                                    } else {
                                        z3 = true;
                                    }
                                    z2 = z3;
                                } else if (i == b82Var.P0) {
                                    z2 = !b82Var.g0;
                                    b82Var.g0 = z2;
                                } else if (i == b82Var.L0) {
                                    z2 = !b82Var.s0;
                                    b82Var.s0 = z2;
                                    b82Var.B0();
                                    int i15 = b82Var.K0;
                                    if (i15 >= 0 && i12 < 0) {
                                        stbVar.setItemAnimator(r72Var);
                                        c30Var.i(b82Var.K0);
                                    } else if (i12 >= 0 && i15 < 0) {
                                        stbVar.setItemAnimator(r72Var);
                                        c30Var.s(i12);
                                    }
                                } else if (i == b82Var.R0) {
                                    boolean z7 = b82Var.n0;
                                    z2 = !z7;
                                    b82Var.n0 = z2;
                                    if (z7 && b82Var.o0) {
                                        boolean z8 = false;
                                        for (int i16 = 0; i16 < zArr.length; i16++) {
                                            if (z8) {
                                                zArr[i16] = false;
                                            } else if (zArr[i16]) {
                                                z8 = true;
                                            }
                                        }
                                    }
                                    int childCount = stbVar.getChildCount();
                                    for (int i17 = 0; i17 < childCount; i17++) {
                                        yc9 U = stbVar.U(stbVar.getChildAt(i17));
                                        if (U.f == 5) {
                                            ((om8) U.a).a.a(b82Var.n0, true);
                                        }
                                    }
                                } else if (i == b82Var.V0) {
                                    z2 = !b82Var.l0;
                                    b82Var.l0 = z2;
                                } else if (i == b82Var.S0) {
                                    if (!b82Var.q0) {
                                        stbVar.setItemAnimator(r72Var);
                                        z2 = !b82Var.o0;
                                        b82Var.o0 = z2;
                                        int i18 = b82Var.A0;
                                        b82Var.B0();
                                        if (b82Var.o0) {
                                            c30Var.p(b82Var.A0, 3);
                                        } else {
                                            c30Var.q(i18, 3);
                                        }
                                        c30Var.g(b82Var.M0);
                                        if (b82Var.o0) {
                                            b82Var.g0 = false;
                                            int i19 = b82Var.P0;
                                            if (i19 >= 0) {
                                                yc9 L4 = stbVar.L(i19);
                                                if (L4 != null) {
                                                    ((mm8) L4.a).setChecked(false);
                                                } else {
                                                    c30Var.g(b82Var.P0);
                                                }
                                            }
                                        } else {
                                            int i20 = b82Var.P0;
                                            if (i20 >= 0 && stbVar.L(i20) == null) {
                                                c30Var.g(b82Var.P0);
                                            }
                                        }
                                        b82Var.e0();
                                        if (b82Var.o0 && !b82Var.n0) {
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
                        if (b82Var.p0 && !b82Var.o0) {
                            stbVar.getChildCount();
                            mj5Var.a();
                        }
                        for (int i22 = b82Var.F0; i22 < b82Var.F0 + b82Var.b0; i22++) {
                            yc9 L5 = stbVar.L(i22);
                            if (L5 != null) {
                                View view5 = L5.a;
                                if (view5 instanceof om8) {
                                    om8 om8Var = (om8) view5;
                                    om8Var.n(b82Var.o0, true);
                                    om8Var.r.a(zArr[i22 - b82Var.F0], z5);
                                    if (om8Var.getTop() > gl.M(40.0f) && i == b82Var.S0 && !b82Var.p0) {
                                        mj5Var.setText(ve6.M0(2131746874, null));
                                        mj5Var.c(om8Var.getCheckBox());
                                        b82Var.p0 = true;
                                    }
                                }
                            }
                        }
                        if (z4) {
                            ((zpb) view).setChecked(z2);
                        } else if (view instanceof mm8) {
                            ((mm8) view).setChecked(z2);
                        }
                        b82Var.h0();
                        return;
                    }
                    return;
                }
                break;
            default:
                uz3 uz3Var = (uz3) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                e eVar = (e) obj;
                gz3 gz3Var = uz3Var.k1;
                if (arrayList2 != null && arrayList2.size() > 1) {
                    if (SystemClock.elapsedRealtime() - uz3Var.G1 >= 250) {
                        int i23 = 0;
                        while (true) {
                            ArrayList[] arrayListArr = gz3Var.c;
                            if (i3 < arrayListArr.length) {
                                int size = arrayListArr[i3].size();
                                if (gz3Var.c.length > 1) {
                                    size = Math.min(uz3Var.t1.J << 1, size);
                                }
                                i23 += size + 2;
                                if (i >= i23) {
                                    i3++;
                                }
                            }
                        }
                        ArrayList arrayList3 = gz3Var.b;
                        if (arrayList3 != null && i3 < arrayList3.size()) {
                            tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) gz3Var.b.get(i3);
                        }
                        if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                            ArrayList arrayList4 = new ArrayList();
                            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                            tL_inputStickerSetID.id = stickerSet.id;
                            tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                            arrayList4.add(tL_inputStickerSetID);
                            new hz3(uz3Var, eVar, uz3Var.getContext(), this.b, arrayList4).show();
                            return;
                        }
                        return;
                    }
                    return;
                }
                m8 m8Var = uz3Var.w1;
                if (m8Var != null) {
                    m8Var.d(true);
                    uz3Var.w1 = null;
                    return;
                } else if ((eVar instanceof ov1) && ((ov1) eVar).a0.getVisibility() == 0 && (view instanceof nz3)) {
                    gm gmVar = ((nz3) view).c;
                    try {
                        TLRPC.Document document = gmVar.document;
                        if (document == null) {
                            document = vl.e(uz3Var.a, gmVar.getDocumentId());
                        }
                        SpannableString spannableString = new SpannableString(a87.U(document));
                        spannableString.setSpan(gmVar, 0, spannableString.length(), 33);
                        ((ov1) eVar).a0.F0.getText().append((CharSequence) spannableString);
                        uz3Var.B0();
                        uz3Var.dismiss();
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

    public i72(uz3 uz3Var, ArrayList arrayList, e eVar, ysb ysbVar) {
        this.c = uz3Var;
        this.d = arrayList;
        this.e = eVar;
        this.b = ysbVar;
    }
}
