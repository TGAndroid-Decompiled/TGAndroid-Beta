package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class mv1 implements s42 {
    public final wx1 a;

    public mv1(wx1 wx1Var) {
        this.a = wx1Var;
    }

    @Override
    public final void A0(TLRPC.User user) {
        String p = lvc.p(user);
        wx1 wx1Var = this.a;
        if (wx1Var.e0 != null && user != null && !TextUtils.isEmpty(p)) {
            ju1 ju1Var = wx1Var.e0;
            ju1Var.setFieldText("@" + p + " ");
            wx1Var.e0.u1();
        }
    }

    @Override
    public final void I0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        d71 d71Var;
        HashMap<Object, Object> hashMap;
        int i4;
        boolean z5;
        int i5;
        int i6;
        boolean z6;
        ArrayList arrayList;
        boolean z7;
        HashMap<Object, Object> hashMap2;
        boolean z8;
        String str;
        boolean z9;
        String str2;
        TLRPC.Message message;
        wx1 wx1Var = this.a;
        if (wx1Var.getParentActivity() != null && (d71Var = wx1Var.c2) != null) {
            boolean z10 = d71Var.K0;
            qh7 qh7Var = d71Var.O2;
            wx1Var.L5 = qh7Var;
            if (qh7Var != null && (message = qh7Var.k) != null) {
                message.invert_media = z3;
            }
            if (i != 8 && i != 7 && (i != 4 || d71Var.s1.getSelectedPhotos().isEmpty())) {
                d71 d71Var2 = wx1Var.c2;
                if (d71Var2 != null) {
                    d71Var2.X(i);
                }
                wx1Var.ab(i);
                return;
            }
            d71 d71Var3 = wx1Var.c2;
            if (d71Var3 != null && i != 8) {
                d71Var3.V(true);
            }
            HashMap<Object, Object> selectedPhotos = wx1Var.c2.s1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = wx1Var.c2.s1.getSelectedPhotosOrder();
            if (!selectedPhotos.isEmpty()) {
                int ceil = (int) Math.ceil(selectedPhotos.size() / 10.0f);
                int i7 = 0;
                while (i7 < ceil) {
                    int i8 = i7 * 10;
                    int min = Math.min(10, selectedPhotos.size() - i8);
                    ArrayList arrayList2 = new ArrayList();
                    int i9 = 0;
                    while (i9 < min) {
                        int i10 = i8 + i9;
                        if (i10 >= selectedPhotosOrder.size()) {
                            hashMap2 = selectedPhotos;
                            z8 = z10;
                        } else {
                            l17 l17Var = (l17) selectedPhotos.get(selectedPhotosOrder.get(i10));
                            ?? obj = new Object();
                            obj.b = l17Var.h;
                            boolean d = l17Var.d();
                            obj.p = d;
                            boolean z11 = l17Var.b;
                            if (z10 && d) {
                                obj.p = false;
                                z11 = false;
                            }
                            if (!z11 && (str2 = l17Var.h) != null) {
                                obj.c = str2;
                                if (!z10 && l17Var.c()) {
                                    obj.y = l17Var.clone();
                                }
                            } else {
                                String str3 = l17Var.I;
                                if (str3 != null) {
                                    obj.c = str3;
                                }
                            }
                            obj.e = l17Var.c;
                            obj.f = l17Var.g;
                            obj.g = l17Var.e;
                            obj.o = z11;
                            obj.q = l17Var.i();
                            hashMap2 = selectedPhotos;
                            z8 = z10;
                            obj.z = l17Var.m;
                            obj.A = l17Var.P;
                            CharSequence charSequence = l17Var.a;
                            if (charSequence != null) {
                                str = charSequence.toString();
                            } else {
                                str = null;
                            }
                            obj.d = str;
                            obj.i = l17Var.n;
                            obj.j = l17Var.r;
                            obj.h = l17Var.x;
                            obj.k = l17Var.s;
                            obj.r = l17Var.L;
                            obj.t = epa.h(l17Var.a);
                            obj.u = l17Var.M;
                            obj.w = l17Var.N;
                            if (!z8 && l17Var.c()) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            obj.x = z9;
                            arrayList2.add(obj);
                            l17Var.e();
                        }
                        i9++;
                        z10 = z8;
                        selectedPhotos = hashMap2;
                    }
                    HashMap<Object, Object> hashMap3 = selectedPhotos;
                    boolean z12 = z10;
                    if (i7 == 0) {
                        wx1Var.M6(((dpa) arrayList2.get(0)).d, ((dpa) arrayList2.get(0)).i);
                        z5 = ((dpa) arrayList2.get(0)).t;
                    } else {
                        z5 = false;
                    }
                    qh7 qh7Var2 = wx1Var.L5;
                    if (qh7Var2 != null && qh7Var2.D5()) {
                        fk7 fk7Var = wx1Var.C5;
                        if (fk7Var == null) {
                            fk7Var = fk7.b(wx1Var.L5.k.suggested_post);
                        }
                        fk7 fk7Var2 = fk7Var;
                        k5 accountInstance = wx1Var.getAccountInstance();
                        int i11 = ceil;
                        long j3 = wx1Var.p6;
                        qh7 qh7Var3 = wx1Var.L5;
                        int i12 = i7;
                        qh7 qh7Var4 = wx1Var.q4;
                        lx1 lx1Var = wx1Var.H5;
                        if (i != 4 && !z4) {
                            arrayList = arrayList2;
                            z7 = false;
                        } else {
                            arrayList = arrayList2;
                            z7 = true;
                        }
                        i5 = i11;
                        i6 = i12;
                        epa.W(accountInstance, arrayList, j3, qh7Var3, qh7Var4, null, lx1Var, z7, z, null, null, z2, i2, i3, z5, null, wx1Var.e7(), j, z3, j2, wx1Var.q7(), fk7Var2, null, false);
                    } else {
                        i5 = ceil;
                        i6 = i7;
                        k5 accountInstance2 = wx1Var.getAccountInstance();
                        long j4 = wx1Var.p6;
                        qh7 qh7Var5 = wx1Var.J5;
                        qh7 qh7Var6 = wx1Var.q4;
                        lx1 lx1Var2 = wx1Var.H5;
                        if (i != 4 && !z4) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        epa.W(accountInstance2, arrayList2, j4, qh7Var5, qh7Var6, null, lx1Var2, z6, z, wx1Var.L5, null, z2, i2, i3, z5, null, wx1Var.e7(), j, z3, j2, wx1Var.q7(), wx1Var.C5, null, false);
                    }
                    i7 = i6 + 1;
                    z10 = z12;
                    selectedPhotos = hashMap3;
                    ceil = i5;
                }
                hashMap = selectedPhotos;
                i4 = 0;
                wx1Var.K4();
                wx1Var.e0.setFieldText("");
            } else {
                hashMap = selectedPhotos;
                i4 = 0;
            }
            if (i2 != 0) {
                int i13 = wx1Var.l4;
                if (i13 == -1) {
                    wx1Var.l4 = i4;
                    i13 = i4;
                }
                wx1Var.l4 = hashMap.size() + i13;
                wx1Var.Bd(true);
            }
        }
    }

    @Override
    public final boolean K() {
        return this.a.ma();
    }

    @Override
    public final boolean M0() {
        return false;
    }

    @Override
    public final void j0() {
        this.a.e0.W();
    }

    @Override
    public final void u(o1 o1Var) {
        this.a.F6(o1Var);
    }

    @Override
    public final void g0() {
    }

    @Override
    public final void x0(Object obj) {
    }

    @Override
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
