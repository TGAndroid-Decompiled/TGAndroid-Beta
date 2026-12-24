package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class ov1 implements u42 {
    public final yx1 a;

    public ov1(yx1 yx1Var) {
        this.a = yx1Var;
    }

    @Override
    public final void B0(TLRPC.User user) {
        String p = uwc.p(user);
        yx1 yx1Var = this.a;
        if (yx1Var.e0 != null && user != null && !TextUtils.isEmpty(p)) {
            lu1 lu1Var = yx1Var.e0;
            lu1Var.setFieldText("@" + p + " ");
            yx1Var.e0.u1();
        }
    }

    @Override
    public final void J0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        f71 f71Var;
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
        yx1 yx1Var = this.a;
        if (yx1Var.getParentActivity() != null && (f71Var = yx1Var.c2) != null) {
            boolean z10 = f71Var.K0;
            fi7 fi7Var = f71Var.O2;
            yx1Var.L5 = fi7Var;
            if (fi7Var != null && (message = fi7Var.k) != null) {
                message.invert_media = z3;
            }
            if (i != 8 && i != 7 && (i != 4 || f71Var.s1.getSelectedPhotos().isEmpty())) {
                f71 f71Var2 = yx1Var.c2;
                if (f71Var2 != null) {
                    f71Var2.X(i);
                }
                yx1Var.Za(i);
                return;
            }
            f71 f71Var3 = yx1Var.c2;
            if (f71Var3 != null && i != 8) {
                f71Var3.V(true);
            }
            HashMap<Object, Object> selectedPhotos = yx1Var.c2.s1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = yx1Var.c2.s1.getSelectedPhotosOrder();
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
                            a27 a27Var = (a27) selectedPhotos.get(selectedPhotosOrder.get(i10));
                            ?? obj = new Object();
                            obj.b = a27Var.h;
                            boolean d = a27Var.d();
                            obj.p = d;
                            boolean z11 = a27Var.b;
                            if (z10 && d) {
                                obj.p = false;
                                z11 = false;
                            }
                            if (!z11 && (str2 = a27Var.h) != null) {
                                obj.c = str2;
                                if (!z10 && a27Var.c()) {
                                    obj.y = a27Var.clone();
                                }
                            } else {
                                String str3 = a27Var.I;
                                if (str3 != null) {
                                    obj.c = str3;
                                }
                            }
                            obj.e = a27Var.c;
                            obj.f = a27Var.g;
                            obj.g = a27Var.e;
                            obj.o = z11;
                            obj.q = a27Var.i();
                            hashMap2 = selectedPhotos;
                            z8 = z10;
                            obj.z = a27Var.m;
                            obj.A = a27Var.P;
                            CharSequence charSequence = a27Var.a;
                            if (charSequence != null) {
                                str = charSequence.toString();
                            } else {
                                str = null;
                            }
                            obj.d = str;
                            obj.i = a27Var.n;
                            obj.j = a27Var.r;
                            obj.h = a27Var.x;
                            obj.k = a27Var.s;
                            obj.r = a27Var.L;
                            obj.t = eqa.h(a27Var.a);
                            obj.u = a27Var.M;
                            obj.w = a27Var.N;
                            if (!z8 && a27Var.c()) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            obj.x = z9;
                            arrayList2.add(obj);
                            a27Var.e();
                        }
                        i9++;
                        z10 = z8;
                        selectedPhotos = hashMap2;
                    }
                    HashMap<Object, Object> hashMap3 = selectedPhotos;
                    boolean z12 = z10;
                    if (i7 == 0) {
                        yx1Var.M6(((dqa) arrayList2.get(0)).d, ((dqa) arrayList2.get(0)).i);
                        z5 = ((dqa) arrayList2.get(0)).t;
                    } else {
                        z5 = false;
                    }
                    fi7 fi7Var2 = yx1Var.L5;
                    if (fi7Var2 != null && fi7Var2.D5()) {
                        uk7 uk7Var = yx1Var.C5;
                        if (uk7Var == null) {
                            uk7Var = uk7.b(yx1Var.L5.k.suggested_post);
                        }
                        uk7 uk7Var2 = uk7Var;
                        k5 accountInstance = yx1Var.getAccountInstance();
                        int i11 = ceil;
                        long j3 = yx1Var.p6;
                        fi7 fi7Var3 = yx1Var.L5;
                        int i12 = i7;
                        fi7 fi7Var4 = yx1Var.q4;
                        nx1 nx1Var = yx1Var.H5;
                        if (i != 4 && !z4) {
                            arrayList = arrayList2;
                            z7 = false;
                        } else {
                            arrayList = arrayList2;
                            z7 = true;
                        }
                        i5 = i11;
                        i6 = i12;
                        eqa.W(accountInstance, arrayList, j3, fi7Var3, fi7Var4, null, nx1Var, z7, z, null, null, z2, i2, i3, z5, null, yx1Var.e7(), j, z3, j2, yx1Var.q7(), uk7Var2, null, false);
                    } else {
                        i5 = ceil;
                        i6 = i7;
                        k5 accountInstance2 = yx1Var.getAccountInstance();
                        long j4 = yx1Var.p6;
                        fi7 fi7Var5 = yx1Var.J5;
                        fi7 fi7Var6 = yx1Var.q4;
                        nx1 nx1Var2 = yx1Var.H5;
                        if (i != 4 && !z4) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        eqa.W(accountInstance2, arrayList2, j4, fi7Var5, fi7Var6, null, nx1Var2, z6, z, yx1Var.L5, null, z2, i2, i3, z5, null, yx1Var.e7(), j, z3, j2, yx1Var.q7(), yx1Var.C5, null, false);
                    }
                    i7 = i6 + 1;
                    z10 = z12;
                    selectedPhotos = hashMap3;
                    ceil = i5;
                }
                hashMap = selectedPhotos;
                i4 = 0;
                yx1Var.K4();
                yx1Var.e0.setFieldText("");
            } else {
                hashMap = selectedPhotos;
                i4 = 0;
            }
            if (i2 != 0) {
                int i13 = yx1Var.l4;
                if (i13 == -1) {
                    yx1Var.l4 = i4;
                    i13 = i4;
                }
                yx1Var.l4 = hashMap.size() + i13;
                yx1Var.Ad(true);
            }
        }
    }

    @Override
    public final boolean K() {
        return this.a.la();
    }

    @Override
    public final boolean N0() {
        return false;
    }

    @Override
    public final void k0() {
        this.a.e0.W();
    }

    @Override
    public final void u(o1 o1Var) {
        this.a.F6(o1Var);
    }

    @Override
    public final void h0() {
    }

    @Override
    public final void y0(Object obj) {
    }

    @Override
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
