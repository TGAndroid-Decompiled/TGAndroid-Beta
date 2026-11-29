package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class rt1 implements m22 {
    public final zv1 a;

    public rt1(zv1 zv1Var) {
        this.a = zv1Var;
    }

    @Override
    public final void E0(TLRPC.User user) {
        String p = nec.p(user);
        zv1 zv1Var = this.a;
        if (zv1Var.a0 != null && user != null && !TextUtils.isEmpty(p)) {
            ns1 ns1Var = zv1Var.a0;
            ns1Var.setFieldText("@" + p + " ");
            zv1Var.a0.q1();
        }
    }

    @Override
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        f51 f51Var;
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
        zv1 zv1Var = this.a;
        if (zv1Var.getParentActivity() != null && (f51Var = zv1Var.Y1) != null) {
            boolean z10 = f51Var.A1;
            s67 s67Var = f51Var.E3;
            zv1Var.H5 = s67Var;
            if (s67Var != null && (message = s67Var.k) != null) {
                message.invert_media = z3;
            }
            if (i != 8 && i != 7 && (i != 4 || f51Var.d2.getSelectedPhotos().isEmpty())) {
                f51 f51Var2 = zv1Var.Y1;
                if (f51Var2 != null) {
                    f51Var2.I(i);
                }
                zv1Var.Ta(i);
                return;
            }
            f51 f51Var3 = zv1Var.Y1;
            if (f51Var3 != null && i != 8) {
                f51Var3.a(true);
            }
            HashMap<Object, Object> selectedPhotos = zv1Var.Y1.d2.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = zv1Var.Y1.d2.getSelectedPhotosOrder();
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
                            lq6 lq6Var = (lq6) selectedPhotos.get(selectedPhotosOrder.get(i10));
                            ?? obj = new Object();
                            obj.b = lq6Var.h;
                            boolean d = lq6Var.d();
                            obj.p = d;
                            boolean z11 = lq6Var.b;
                            if (z10 && d) {
                                obj.p = false;
                                z11 = false;
                            }
                            if (!z11 && (str2 = lq6Var.h) != null) {
                                obj.c = str2;
                                if (!z10 && lq6Var.c()) {
                                    obj.y = lq6Var.clone();
                                }
                            } else {
                                String str3 = lq6Var.I;
                                if (str3 != null) {
                                    obj.c = str3;
                                }
                            }
                            obj.e = lq6Var.c;
                            obj.f = lq6Var.g;
                            obj.g = lq6Var.e;
                            obj.o = z11;
                            obj.q = lq6Var.i();
                            hashMap2 = selectedPhotos;
                            z8 = z10;
                            obj.z = lq6Var.m;
                            obj.A = lq6Var.P;
                            CharSequence charSequence = lq6Var.a;
                            if (charSequence != null) {
                                str = charSequence.toString();
                            } else {
                                str = null;
                            }
                            obj.d = str;
                            obj.i = lq6Var.n;
                            obj.j = lq6Var.r;
                            obj.h = lq6Var.x;
                            obj.k = lq6Var.s;
                            obj.r = lq6Var.L;
                            obj.t = jaa.h(lq6Var.a);
                            obj.u = lq6Var.M;
                            obj.w = lq6Var.N;
                            if (!z8 && lq6Var.c()) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            obj.x = z9;
                            arrayList2.add(obj);
                            lq6Var.e();
                        }
                        i9++;
                        z10 = z8;
                        selectedPhotos = hashMap2;
                    }
                    HashMap<Object, Object> hashMap3 = selectedPhotos;
                    boolean z12 = z10;
                    if (i7 == 0) {
                        zv1Var.F6(((iaa) arrayList2.get(0)).d, ((iaa) arrayList2.get(0)).i);
                        z5 = ((iaa) arrayList2.get(0)).t;
                    } else {
                        z5 = false;
                    }
                    s67 s67Var2 = zv1Var.H5;
                    if (s67Var2 != null && s67Var2.o5()) {
                        e97 e97Var = zv1Var.y5;
                        if (e97Var == null) {
                            e97Var = e97.b(zv1Var.H5.k.suggested_post);
                        }
                        e97 e97Var2 = e97Var;
                        k5 accountInstance = zv1Var.getAccountInstance();
                        int i11 = ceil;
                        long j3 = zv1Var.l6;
                        s67 s67Var3 = zv1Var.H5;
                        int i12 = i7;
                        s67 s67Var4 = zv1Var.m4;
                        ov1 ov1Var = zv1Var.D5;
                        if (i != 4 && !z4) {
                            arrayList = arrayList2;
                            z7 = false;
                        } else {
                            arrayList = arrayList2;
                            z7 = true;
                        }
                        i5 = i11;
                        i6 = i12;
                        jaa.W(accountInstance, arrayList, j3, s67Var3, s67Var4, null, ov1Var, z7, z, null, null, z2, i2, i3, z5, null, zv1Var.X6(), j, z3, j2, zv1Var.k7(), e97Var2, null, false);
                    } else {
                        i5 = ceil;
                        i6 = i7;
                        k5 accountInstance2 = zv1Var.getAccountInstance();
                        long j4 = zv1Var.l6;
                        s67 s67Var5 = zv1Var.F5;
                        s67 s67Var6 = zv1Var.m4;
                        ov1 ov1Var2 = zv1Var.D5;
                        if (i != 4 && !z4) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        jaa.W(accountInstance2, arrayList2, j4, s67Var5, s67Var6, null, ov1Var2, z6, z, zv1Var.H5, null, z2, i2, i3, z5, null, zv1Var.X6(), j, z3, j2, zv1Var.k7(), zv1Var.y5, null, false);
                    }
                    i7 = i6 + 1;
                    z10 = z12;
                    selectedPhotos = hashMap3;
                    ceil = i5;
                }
                hashMap = selectedPhotos;
                i4 = 0;
                zv1Var.E4();
                zv1Var.a0.setFieldText("");
            } else {
                hashMap = selectedPhotos;
                i4 = 0;
            }
            if (i2 != 0) {
                int i13 = zv1Var.h4;
                if (i13 == -1) {
                    zv1Var.h4 = i4;
                    i13 = i4;
                }
                zv1Var.h4 = hashMap.size() + i13;
                zv1Var.nd(true);
            }
        }
    }

    @Override
    public final boolean J() {
        return this.a.fa();
    }

    @Override
    public final boolean O0() {
        return false;
    }

    @Override
    public final void c1(vr0 vr0Var) {
        this.a.z6(vr0Var);
    }

    @Override
    public final void m0() {
        this.a.a0.U();
    }

    @Override
    public final void f0() {
    }

    @Override
    public final void v0(Object obj) {
    }

    @Override
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
