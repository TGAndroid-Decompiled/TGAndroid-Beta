package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class st1 implements q22 {
    public final bw1 a;

    public st1(bw1 bw1Var) {
        this.a = bw1Var;
    }

    @Override
    public final void b0() {
        this.a.a0.V();
    }

    @Override
    public final void o(p1 p1Var) {
        this.a.z6(p1Var);
    }

    @Override
    public final void p0(TLRPC.User user) {
        String p = bjc.p(user);
        bw1 bw1Var = this.a;
        if (bw1Var.a0 != null && user != null && !TextUtils.isEmpty(p)) {
            ns1 ns1Var = bw1Var.a0;
            ns1Var.setFieldText("@" + p + " ");
            bw1Var.a0.n1();
        }
    }

    @Override
    public final void u0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        e51 e51Var;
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
        bw1 bw1Var = this.a;
        if (bw1Var.getParentActivity() != null && (e51Var = bw1Var.Y1) != null) {
            boolean z10 = e51Var.H0;
            e97 e97Var = e51Var.L2;
            bw1Var.H5 = e97Var;
            if (e97Var != null && (message = e97Var.k) != null) {
                message.invert_media = z3;
            }
            if (i != 8 && i != 7 && (i != 4 || e51Var.p1.getSelectedPhotos().isEmpty())) {
                e51 e51Var2 = bw1Var.Y1;
                if (e51Var2 != null) {
                    e51Var2.Y(i);
                }
                bw1Var.Sa(i);
                return;
            }
            e51 e51Var3 = bw1Var.Y1;
            if (e51Var3 != null && i != 8) {
                e51Var3.W(true);
            }
            HashMap<Object, Object> selectedPhotos = bw1Var.Y1.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = bw1Var.Y1.p1.getSelectedPhotosOrder();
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
                            ws6 ws6Var = (ws6) selectedPhotos.get(selectedPhotosOrder.get(i10));
                            ?? obj = new Object();
                            obj.b = ws6Var.h;
                            boolean d = ws6Var.d();
                            obj.p = d;
                            boolean z11 = ws6Var.b;
                            if (z10 && d) {
                                obj.p = false;
                                z11 = false;
                            }
                            if (!z11 && (str2 = ws6Var.h) != null) {
                                obj.c = str2;
                                if (!z10 && ws6Var.c()) {
                                    obj.y = ws6Var.clone();
                                }
                            } else {
                                String str3 = ws6Var.I;
                                if (str3 != null) {
                                    obj.c = str3;
                                }
                            }
                            obj.e = ws6Var.c;
                            obj.f = ws6Var.g;
                            obj.g = ws6Var.e;
                            obj.o = z11;
                            obj.q = ws6Var.i();
                            hashMap2 = selectedPhotos;
                            z8 = z10;
                            obj.z = ws6Var.m;
                            obj.A = ws6Var.P;
                            CharSequence charSequence = ws6Var.a;
                            if (charSequence != null) {
                                str = charSequence.toString();
                            } else {
                                str = null;
                            }
                            obj.d = str;
                            obj.i = ws6Var.n;
                            obj.j = ws6Var.r;
                            obj.h = ws6Var.x;
                            obj.k = ws6Var.s;
                            obj.r = ws6Var.L;
                            obj.t = kea.h(ws6Var.a);
                            obj.u = ws6Var.M;
                            obj.w = ws6Var.N;
                            if (!z8 && ws6Var.c()) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            obj.x = z9;
                            arrayList2.add(obj);
                            ws6Var.e();
                        }
                        i9++;
                        z10 = z8;
                        selectedPhotos = hashMap2;
                    }
                    HashMap<Object, Object> hashMap3 = selectedPhotos;
                    boolean z12 = z10;
                    if (i7 == 0) {
                        bw1Var.F6(((jea) arrayList2.get(0)).d, ((jea) arrayList2.get(0)).i);
                        z5 = ((jea) arrayList2.get(0)).t;
                    } else {
                        z5 = false;
                    }
                    e97 e97Var2 = bw1Var.H5;
                    if (e97Var2 != null && e97Var2.q5()) {
                        qb7 qb7Var = bw1Var.y5;
                        if (qb7Var == null) {
                            qb7Var = qb7.b(bw1Var.H5.k.suggested_post);
                        }
                        qb7 qb7Var2 = qb7Var;
                        k5 accountInstance = bw1Var.getAccountInstance();
                        int i11 = ceil;
                        long j3 = bw1Var.l6;
                        e97 e97Var3 = bw1Var.H5;
                        int i12 = i7;
                        e97 e97Var4 = bw1Var.m4;
                        qv1 qv1Var = bw1Var.D5;
                        if (i != 4 && !z4) {
                            arrayList = arrayList2;
                            z7 = false;
                        } else {
                            arrayList = arrayList2;
                            z7 = true;
                        }
                        i5 = i11;
                        i6 = i12;
                        kea.W(accountInstance, arrayList, j3, e97Var3, e97Var4, null, qv1Var, z7, z, null, null, z2, i2, i3, z5, null, bw1Var.X6(), j, z3, j2, bw1Var.j7(), qb7Var2, null, false);
                    } else {
                        i5 = ceil;
                        i6 = i7;
                        k5 accountInstance2 = bw1Var.getAccountInstance();
                        long j4 = bw1Var.l6;
                        e97 e97Var5 = bw1Var.F5;
                        e97 e97Var6 = bw1Var.m4;
                        qv1 qv1Var2 = bw1Var.D5;
                        if (i != 4 && !z4) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        kea.W(accountInstance2, arrayList2, j4, e97Var5, e97Var6, null, qv1Var2, z6, z, bw1Var.H5, null, z2, i2, i3, z5, null, bw1Var.X6(), j, z3, j2, bw1Var.j7(), bw1Var.y5, null, false);
                    }
                    i7 = i6 + 1;
                    z10 = z12;
                    selectedPhotos = hashMap3;
                    ceil = i5;
                }
                hashMap = selectedPhotos;
                i4 = 0;
                bw1Var.E4();
                bw1Var.a0.setFieldText("");
            } else {
                hashMap = selectedPhotos;
                i4 = 0;
            }
            if (i2 != 0) {
                int i13 = bw1Var.h4;
                if (i13 == -1) {
                    bw1Var.h4 = i4;
                    i13 = i4;
                }
                bw1Var.h4 = hashMap.size() + i13;
                bw1Var.nd(true);
            }
        }
    }

    @Override
    public final boolean x() {
        return this.a.ea();
    }

    @Override
    public final boolean z0() {
        return false;
    }

    @Override
    public final void L() {
    }

    @Override
    public final void e0(Object obj) {
    }

    @Override
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
