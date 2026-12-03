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
    public final void n(p1 p1Var) {
        this.a.z6(p1Var);
    }

    @Override
    public final void p0(TLRPC.User user) {
        String p = lhc.p(user);
        bw1 bw1Var = this.a;
        if (bw1Var.a0 != null && user != null && !TextUtils.isEmpty(p)) {
            ns1 ns1Var = bw1Var.a0;
            ns1Var.setFieldText("@" + p + " ");
            bw1Var.a0.o1();
        }
    }

    @Override
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        d51 d51Var;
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
        if (bw1Var.getParentActivity() != null && (d51Var = bw1Var.Y1) != null) {
            boolean z10 = d51Var.H0;
            s87 s87Var = d51Var.L2;
            bw1Var.H5 = s87Var;
            if (s87Var != null && (message = s87Var.k) != null) {
                message.invert_media = z3;
            }
            if (i != 8 && i != 7 && (i != 4 || d51Var.p1.getSelectedPhotos().isEmpty())) {
                d51 d51Var2 = bw1Var.Y1;
                if (d51Var2 != null) {
                    d51Var2.Y(i);
                }
                bw1Var.Sa(i);
                return;
            }
            d51 d51Var3 = bw1Var.Y1;
            if (d51Var3 != null && i != 8) {
                d51Var3.W(true);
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
                            ks6 ks6Var = (ks6) selectedPhotos.get(selectedPhotosOrder.get(i10));
                            ?? obj = new Object();
                            obj.b = ks6Var.h;
                            boolean d = ks6Var.d();
                            obj.p = d;
                            boolean z11 = ks6Var.b;
                            if (z10 && d) {
                                obj.p = false;
                                z11 = false;
                            }
                            if (!z11 && (str2 = ks6Var.h) != null) {
                                obj.c = str2;
                                if (!z10 && ks6Var.c()) {
                                    obj.y = ks6Var.clone();
                                }
                            } else {
                                String str3 = ks6Var.I;
                                if (str3 != null) {
                                    obj.c = str3;
                                }
                            }
                            obj.e = ks6Var.c;
                            obj.f = ks6Var.g;
                            obj.g = ks6Var.e;
                            obj.o = z11;
                            obj.q = ks6Var.i();
                            hashMap2 = selectedPhotos;
                            z8 = z10;
                            obj.z = ks6Var.m;
                            obj.A = ks6Var.P;
                            CharSequence charSequence = ks6Var.a;
                            if (charSequence != null) {
                                str = charSequence.toString();
                            } else {
                                str = null;
                            }
                            obj.d = str;
                            obj.i = ks6Var.n;
                            obj.j = ks6Var.r;
                            obj.h = ks6Var.x;
                            obj.k = ks6Var.s;
                            obj.r = ks6Var.L;
                            obj.t = cda.h(ks6Var.a);
                            obj.u = ks6Var.M;
                            obj.w = ks6Var.N;
                            if (!z8 && ks6Var.c()) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            obj.x = z9;
                            arrayList2.add(obj);
                            ks6Var.e();
                        }
                        i9++;
                        z10 = z8;
                        selectedPhotos = hashMap2;
                    }
                    HashMap<Object, Object> hashMap3 = selectedPhotos;
                    boolean z12 = z10;
                    if (i7 == 0) {
                        bw1Var.F6(((bda) arrayList2.get(0)).d, ((bda) arrayList2.get(0)).i);
                        z5 = ((bda) arrayList2.get(0)).t;
                    } else {
                        z5 = false;
                    }
                    s87 s87Var2 = bw1Var.H5;
                    if (s87Var2 != null && s87Var2.p5()) {
                        db7 db7Var = bw1Var.y5;
                        if (db7Var == null) {
                            db7Var = db7.b(bw1Var.H5.k.suggested_post);
                        }
                        db7 db7Var2 = db7Var;
                        k5 accountInstance = bw1Var.getAccountInstance();
                        int i11 = ceil;
                        long j3 = bw1Var.l6;
                        s87 s87Var3 = bw1Var.H5;
                        int i12 = i7;
                        s87 s87Var4 = bw1Var.m4;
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
                        cda.W(accountInstance, arrayList, j3, s87Var3, s87Var4, null, qv1Var, z7, z, null, null, z2, i2, i3, z5, null, bw1Var.X6(), j, z3, j2, bw1Var.j7(), db7Var2, null, false);
                    } else {
                        i5 = ceil;
                        i6 = i7;
                        k5 accountInstance2 = bw1Var.getAccountInstance();
                        long j4 = bw1Var.l6;
                        s87 s87Var5 = bw1Var.F5;
                        s87 s87Var6 = bw1Var.m4;
                        qv1 qv1Var2 = bw1Var.D5;
                        if (i != 4 && !z4) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        cda.W(accountInstance2, arrayList2, j4, s87Var5, s87Var6, null, qv1Var2, z6, z, bw1Var.H5, null, z2, i2, i3, z5, null, bw1Var.X6(), j, z3, j2, bw1Var.j7(), bw1Var.y5, null, false);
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
                bw1Var.md(true);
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
    public final void R() {
    }

    @Override
    public final void e0(Object obj) {
    }

    @Override
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
