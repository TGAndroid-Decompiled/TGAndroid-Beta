package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class bu1 implements z22 {
    public final kw1 a;

    public bu1(kw1 kw1Var) {
        this.a = kw1Var;
    }

    @Override
    public final void I() {
        this.a.a0.V();
    }

    @Override
    public final void i0(TLRPC.User user) {
        String p = bkc.p(user);
        kw1 kw1Var = this.a;
        if (kw1Var.a0 != null && user != null && !TextUtils.isEmpty(p)) {
            ys1 ys1Var = kw1Var.a0;
            ys1Var.setFieldText("@" + p + " ");
            kw1Var.a0.n1();
        }
    }

    @Override
    public final void l(p1 p1Var) {
        this.a.z6(p1Var);
    }

    @Override
    public final boolean w() {
        return this.a.ea();
    }

    @Override
    public final void x0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        o51 o51Var;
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
        kw1 kw1Var = this.a;
        if (kw1Var.getParentActivity() != null && (o51Var = kw1Var.Y1) != null) {
            boolean z10 = o51Var.H0;
            pa7 pa7Var = o51Var.L2;
            kw1Var.H5 = pa7Var;
            if (pa7Var != null && (message = pa7Var.k) != null) {
                message.invert_media = z3;
            }
            if (i != 8 && i != 7 && (i != 4 || o51Var.p1.getSelectedPhotos().isEmpty())) {
                o51 o51Var2 = kw1Var.Y1;
                if (o51Var2 != null) {
                    o51Var2.Y(i);
                }
                kw1Var.Sa(i);
                return;
            }
            o51 o51Var3 = kw1Var.Y1;
            if (o51Var3 != null && i != 8) {
                o51Var3.W(true);
            }
            HashMap<Object, Object> selectedPhotos = kw1Var.Y1.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = kw1Var.Y1.p1.getSelectedPhotosOrder();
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
                            hu6 hu6Var = (hu6) selectedPhotos.get(selectedPhotosOrder.get(i10));
                            ?? obj = new Object();
                            obj.b = hu6Var.h;
                            boolean d = hu6Var.d();
                            obj.p = d;
                            boolean z11 = hu6Var.b;
                            if (z10 && d) {
                                obj.p = false;
                                z11 = false;
                            }
                            if (!z11 && (str2 = hu6Var.h) != null) {
                                obj.c = str2;
                                if (!z10 && hu6Var.c()) {
                                    obj.y = hu6Var.clone();
                                }
                            } else {
                                String str3 = hu6Var.I;
                                if (str3 != null) {
                                    obj.c = str3;
                                }
                            }
                            obj.e = hu6Var.c;
                            obj.f = hu6Var.g;
                            obj.g = hu6Var.e;
                            obj.o = z11;
                            obj.q = hu6Var.i();
                            hashMap2 = selectedPhotos;
                            z8 = z10;
                            obj.z = hu6Var.m;
                            obj.A = hu6Var.P;
                            CharSequence charSequence = hu6Var.a;
                            if (charSequence != null) {
                                str = charSequence.toString();
                            } else {
                                str = null;
                            }
                            obj.d = str;
                            obj.i = hu6Var.n;
                            obj.j = hu6Var.r;
                            obj.h = hu6Var.x;
                            obj.k = hu6Var.s;
                            obj.r = hu6Var.L;
                            obj.t = qfa.h(hu6Var.a);
                            obj.u = hu6Var.M;
                            obj.w = hu6Var.N;
                            if (!z8 && hu6Var.c()) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            obj.x = z9;
                            arrayList2.add(obj);
                            hu6Var.e();
                        }
                        i9++;
                        z10 = z8;
                        selectedPhotos = hashMap2;
                    }
                    HashMap<Object, Object> hashMap3 = selectedPhotos;
                    boolean z12 = z10;
                    if (i7 == 0) {
                        kw1Var.F6(((pfa) arrayList2.get(0)).d, ((pfa) arrayList2.get(0)).i);
                        z5 = ((pfa) arrayList2.get(0)).t;
                    } else {
                        z5 = false;
                    }
                    pa7 pa7Var2 = kw1Var.H5;
                    if (pa7Var2 != null && pa7Var2.q5()) {
                        bd7 bd7Var = kw1Var.y5;
                        if (bd7Var == null) {
                            bd7Var = bd7.b(kw1Var.H5.k.suggested_post);
                        }
                        bd7 bd7Var2 = bd7Var;
                        k5 accountInstance = kw1Var.getAccountInstance();
                        int i11 = ceil;
                        long j3 = kw1Var.l6;
                        pa7 pa7Var3 = kw1Var.H5;
                        int i12 = i7;
                        pa7 pa7Var4 = kw1Var.m4;
                        zv1 zv1Var = kw1Var.D5;
                        if (i != 4 && !z4) {
                            arrayList = arrayList2;
                            z7 = false;
                        } else {
                            arrayList = arrayList2;
                            z7 = true;
                        }
                        i5 = i11;
                        i6 = i12;
                        qfa.W(accountInstance, arrayList, j3, pa7Var3, pa7Var4, null, zv1Var, z7, z, null, null, z2, i2, i3, z5, null, kw1Var.X6(), j, z3, j2, kw1Var.j7(), bd7Var2, null, false);
                    } else {
                        i5 = ceil;
                        i6 = i7;
                        k5 accountInstance2 = kw1Var.getAccountInstance();
                        long j4 = kw1Var.l6;
                        pa7 pa7Var5 = kw1Var.F5;
                        pa7 pa7Var6 = kw1Var.m4;
                        zv1 zv1Var2 = kw1Var.D5;
                        if (i != 4 && !z4) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        qfa.W(accountInstance2, arrayList2, j4, pa7Var5, pa7Var6, null, zv1Var2, z6, z, kw1Var.H5, null, z2, i2, i3, z5, null, kw1Var.X6(), j, z3, j2, kw1Var.j7(), kw1Var.y5, null, false);
                    }
                    i7 = i6 + 1;
                    z10 = z12;
                    selectedPhotos = hashMap3;
                    ceil = i5;
                }
                hashMap = selectedPhotos;
                i4 = 0;
                kw1Var.E4();
                kw1Var.a0.setFieldText("");
            } else {
                hashMap = selectedPhotos;
                i4 = 0;
            }
            if (i2 != 0) {
                int i13 = kw1Var.h4;
                if (i13 == -1) {
                    kw1Var.h4 = i4;
                    i13 = i4;
                }
                kw1Var.h4 = hashMap.size() + i13;
                kw1Var.od(true);
            }
        }
    }

    @Override
    public final boolean z0() {
        return false;
    }

    @Override
    public final void H() {
    }

    @Override
    public final void K(Object obj) {
    }

    @Override
    public final void a0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
