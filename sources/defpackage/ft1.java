package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class ft1 implements d22 {
    public final ov1 a;

    public ft1(ov1 ov1Var) {
        this.a = ov1Var;
    }

    @Override
    public final boolean B0() {
        return false;
    }

    @Override
    public final void b0() {
        this.a.a0.V();
    }

    @Override
    public final void p(p1 p1Var) {
        this.a.y6(p1Var);
    }

    @Override
    public final void q0(TLRPC.User user) {
        String p = ogc.p(user);
        ov1 ov1Var = this.a;
        if (ov1Var.a0 != null && user != null && !TextUtils.isEmpty(p)) {
            as1 as1Var = ov1Var.a0;
            as1Var.setFieldText("@" + p + " ");
            ov1Var.a0.o1();
        }
    }

    @Override
    public final boolean x() {
        return this.a.da();
    }

    @Override
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        r41 r41Var;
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
        ov1 ov1Var = this.a;
        if (ov1Var.getParentActivity() != null && (r41Var = ov1Var.Y1) != null) {
            boolean z10 = r41Var.H0;
            a87 a87Var = r41Var.L2;
            ov1Var.H5 = a87Var;
            if (a87Var != null && (message = a87Var.k) != null) {
                message.invert_media = z3;
            }
            if (i != 8 && i != 7 && (i != 4 || r41Var.p1.getSelectedPhotos().isEmpty())) {
                r41 r41Var2 = ov1Var.Y1;
                if (r41Var2 != null) {
                    r41Var2.Y(i);
                }
                ov1Var.Ra(i);
                return;
            }
            r41 r41Var3 = ov1Var.Y1;
            if (r41Var3 != null && i != 8) {
                r41Var3.W(true);
            }
            HashMap<Object, Object> selectedPhotos = ov1Var.Y1.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = ov1Var.Y1.p1.getSelectedPhotosOrder();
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
                            sr6 sr6Var = (sr6) selectedPhotos.get(selectedPhotosOrder.get(i10));
                            ?? obj = new Object();
                            obj.b = sr6Var.h;
                            boolean d = sr6Var.d();
                            obj.p = d;
                            boolean z11 = sr6Var.b;
                            if (z10 && d) {
                                obj.p = false;
                                z11 = false;
                            }
                            if (!z11 && (str2 = sr6Var.h) != null) {
                                obj.c = str2;
                                if (!z10 && sr6Var.c()) {
                                    obj.y = sr6Var.clone();
                                }
                            } else {
                                String str3 = sr6Var.I;
                                if (str3 != null) {
                                    obj.c = str3;
                                }
                            }
                            obj.e = sr6Var.c;
                            obj.f = sr6Var.g;
                            obj.g = sr6Var.e;
                            obj.o = z11;
                            obj.q = sr6Var.i();
                            hashMap2 = selectedPhotos;
                            z8 = z10;
                            obj.z = sr6Var.m;
                            obj.A = sr6Var.P;
                            CharSequence charSequence = sr6Var.a;
                            if (charSequence != null) {
                                str = charSequence.toString();
                            } else {
                                str = null;
                            }
                            obj.d = str;
                            obj.i = sr6Var.n;
                            obj.j = sr6Var.r;
                            obj.h = sr6Var.x;
                            obj.k = sr6Var.s;
                            obj.r = sr6Var.L;
                            obj.t = nca.h(sr6Var.a);
                            obj.u = sr6Var.M;
                            obj.w = sr6Var.N;
                            if (!z8 && sr6Var.c()) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            obj.x = z9;
                            arrayList2.add(obj);
                            sr6Var.e();
                        }
                        i9++;
                        z10 = z8;
                        selectedPhotos = hashMap2;
                    }
                    HashMap<Object, Object> hashMap3 = selectedPhotos;
                    boolean z12 = z10;
                    if (i7 == 0) {
                        ov1Var.E6(((mca) arrayList2.get(0)).d, ((mca) arrayList2.get(0)).i);
                        z5 = ((mca) arrayList2.get(0)).t;
                    } else {
                        z5 = false;
                    }
                    a87 a87Var2 = ov1Var.H5;
                    if (a87Var2 != null && a87Var2.o5()) {
                        la7 la7Var = ov1Var.y5;
                        if (la7Var == null) {
                            la7Var = la7.b(ov1Var.H5.k.suggested_post);
                        }
                        la7 la7Var2 = la7Var;
                        k5 accountInstance = ov1Var.getAccountInstance();
                        int i11 = ceil;
                        long j3 = ov1Var.l6;
                        a87 a87Var3 = ov1Var.H5;
                        int i12 = i7;
                        a87 a87Var4 = ov1Var.m4;
                        dv1 dv1Var = ov1Var.D5;
                        if (i != 4 && !z4) {
                            arrayList = arrayList2;
                            z7 = false;
                        } else {
                            arrayList = arrayList2;
                            z7 = true;
                        }
                        i5 = i11;
                        i6 = i12;
                        nca.W(accountInstance, arrayList, j3, a87Var3, a87Var4, null, dv1Var, z7, z, null, null, z2, i2, i3, z5, null, ov1Var.W6(), j, z3, j2, ov1Var.i7(), la7Var2, null, false);
                    } else {
                        i5 = ceil;
                        i6 = i7;
                        k5 accountInstance2 = ov1Var.getAccountInstance();
                        long j4 = ov1Var.l6;
                        a87 a87Var5 = ov1Var.F5;
                        a87 a87Var6 = ov1Var.m4;
                        dv1 dv1Var2 = ov1Var.D5;
                        if (i != 4 && !z4) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        nca.W(accountInstance2, arrayList2, j4, a87Var5, a87Var6, null, dv1Var2, z6, z, ov1Var.H5, null, z2, i2, i3, z5, null, ov1Var.W6(), j, z3, j2, ov1Var.i7(), ov1Var.y5, null, false);
                    }
                    i7 = i6 + 1;
                    z10 = z12;
                    selectedPhotos = hashMap3;
                    ceil = i5;
                }
                hashMap = selectedPhotos;
                i4 = 0;
                ov1Var.D4();
                ov1Var.a0.setFieldText("");
            } else {
                hashMap = selectedPhotos;
                i4 = 0;
            }
            if (i2 != 0) {
                int i13 = ov1Var.h4;
                if (i13 == -1) {
                    ov1Var.h4 = i4;
                    i13 = i4;
                }
                ov1Var.h4 = hashMap.size() + i13;
                ov1Var.kd(true);
            }
        }
    }

    @Override
    public final void L() {
    }

    @Override
    public final void f0(Object obj) {
    }

    @Override
    public final void n0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
