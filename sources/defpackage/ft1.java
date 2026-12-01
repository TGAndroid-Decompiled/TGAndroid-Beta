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
        String p = lgc.p(user);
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
            z77 z77Var = r41Var.L2;
            ov1Var.H5 = z77Var;
            if (z77Var != null && (message = z77Var.k) != null) {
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
                            rr6 rr6Var = (rr6) selectedPhotos.get(selectedPhotosOrder.get(i10));
                            ?? obj = new Object();
                            obj.b = rr6Var.h;
                            boolean d = rr6Var.d();
                            obj.p = d;
                            boolean z11 = rr6Var.b;
                            if (z10 && d) {
                                obj.p = false;
                                z11 = false;
                            }
                            if (!z11 && (str2 = rr6Var.h) != null) {
                                obj.c = str2;
                                if (!z10 && rr6Var.c()) {
                                    obj.y = rr6Var.clone();
                                }
                            } else {
                                String str3 = rr6Var.I;
                                if (str3 != null) {
                                    obj.c = str3;
                                }
                            }
                            obj.e = rr6Var.c;
                            obj.f = rr6Var.g;
                            obj.g = rr6Var.e;
                            obj.o = z11;
                            obj.q = rr6Var.i();
                            hashMap2 = selectedPhotos;
                            z8 = z10;
                            obj.z = rr6Var.m;
                            obj.A = rr6Var.P;
                            CharSequence charSequence = rr6Var.a;
                            if (charSequence != null) {
                                str = charSequence.toString();
                            } else {
                                str = null;
                            }
                            obj.d = str;
                            obj.i = rr6Var.n;
                            obj.j = rr6Var.r;
                            obj.h = rr6Var.x;
                            obj.k = rr6Var.s;
                            obj.r = rr6Var.L;
                            obj.t = kca.h(rr6Var.a);
                            obj.u = rr6Var.M;
                            obj.w = rr6Var.N;
                            if (!z8 && rr6Var.c()) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            obj.x = z9;
                            arrayList2.add(obj);
                            rr6Var.e();
                        }
                        i9++;
                        z10 = z8;
                        selectedPhotos = hashMap2;
                    }
                    HashMap<Object, Object> hashMap3 = selectedPhotos;
                    boolean z12 = z10;
                    if (i7 == 0) {
                        ov1Var.E6(((jca) arrayList2.get(0)).d, ((jca) arrayList2.get(0)).i);
                        z5 = ((jca) arrayList2.get(0)).t;
                    } else {
                        z5 = false;
                    }
                    z77 z77Var2 = ov1Var.H5;
                    if (z77Var2 != null && z77Var2.o5()) {
                        la7 la7Var = ov1Var.y5;
                        if (la7Var == null) {
                            la7Var = la7.b(ov1Var.H5.k.suggested_post);
                        }
                        la7 la7Var2 = la7Var;
                        k5 accountInstance = ov1Var.getAccountInstance();
                        int i11 = ceil;
                        long j3 = ov1Var.l6;
                        z77 z77Var3 = ov1Var.H5;
                        int i12 = i7;
                        z77 z77Var4 = ov1Var.m4;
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
                        kca.W(accountInstance, arrayList, j3, z77Var3, z77Var4, null, dv1Var, z7, z, null, null, z2, i2, i3, z5, null, ov1Var.W6(), j, z3, j2, ov1Var.i7(), la7Var2, null, false);
                    } else {
                        i5 = ceil;
                        i6 = i7;
                        k5 accountInstance2 = ov1Var.getAccountInstance();
                        long j4 = ov1Var.l6;
                        z77 z77Var5 = ov1Var.F5;
                        z77 z77Var6 = ov1Var.m4;
                        dv1 dv1Var2 = ov1Var.D5;
                        if (i != 4 && !z4) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        kca.W(accountInstance2, arrayList2, j4, z77Var5, z77Var6, null, dv1Var2, z6, z, ov1Var.H5, null, z2, i2, i3, z5, null, ov1Var.W6(), j, z3, j2, ov1Var.i7(), ov1Var.y5, null, false);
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
