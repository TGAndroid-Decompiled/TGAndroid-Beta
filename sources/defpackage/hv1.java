package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class hv1 implements n42 {
    public final rx1 a;

    public hv1(rx1 rx1Var) {
        this.a = rx1Var;
    }

    @Override
    public final void E0(TLRPC.User user) {
        String p = zfe.p(user);
        rx1 rx1Var = this.a;
        if (rx1Var.e0 != null && user != null && !TextUtils.isEmpty(p)) {
            eu1 eu1Var = rx1Var.e0;
            eu1Var.setFieldText("@" + p + " ");
            rx1Var.e0.u1();
        }
    }

    @Override
    public final boolean I() {
        return this.a.pa();
    }

    @Override
    public final void J0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        z61 z61Var;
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
        rx1 rx1Var = this.a;
        if (rx1Var.getParentActivity() != null && (z61Var = rx1Var.c2) != null) {
            boolean z10 = z61Var.K0;
            vh7 vh7Var = z61Var.O2;
            rx1Var.M5 = vh7Var;
            if (vh7Var != null && (message = vh7Var.k) != null) {
                message.invert_media = z3;
            }
            if (i != 8 && i != 7 && (i != 4 || z61Var.s1.getSelectedPhotos().isEmpty())) {
                z61 z61Var2 = rx1Var.c2;
                if (z61Var2 != null) {
                    z61Var2.X(i);
                }
                rx1Var.db(i);
                return;
            }
            z61 z61Var3 = rx1Var.c2;
            if (z61Var3 != null && i != 8) {
                z61Var3.V(true);
            }
            HashMap<Object, Object> selectedPhotos = rx1Var.c2.s1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = rx1Var.c2.s1.getSelectedPhotosOrder();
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
                            t17 t17Var = (t17) selectedPhotos.get(selectedPhotosOrder.get(i10));
                            ?? obj = new Object();
                            obj.b = t17Var.h;
                            boolean d = t17Var.d();
                            obj.p = d;
                            boolean z11 = t17Var.b;
                            if (z10 && d) {
                                obj.p = false;
                                z11 = false;
                            }
                            if (!z11 && (str2 = t17Var.h) != null) {
                                obj.c = str2;
                                if (!z10 && t17Var.c()) {
                                    obj.y = t17Var.clone();
                                }
                            } else {
                                String str3 = t17Var.I;
                                if (str3 != null) {
                                    obj.c = str3;
                                }
                            }
                            obj.e = t17Var.c;
                            obj.f = t17Var.g;
                            obj.g = t17Var.e;
                            obj.o = z11;
                            obj.q = t17Var.i();
                            hashMap2 = selectedPhotos;
                            z8 = z10;
                            obj.z = t17Var.m;
                            obj.A = t17Var.P;
                            CharSequence charSequence = t17Var.a;
                            if (charSequence != null) {
                                str = charSequence.toString();
                            } else {
                                str = null;
                            }
                            obj.d = str;
                            obj.i = t17Var.n;
                            obj.j = t17Var.r;
                            obj.h = t17Var.x;
                            obj.k = t17Var.s;
                            obj.r = t17Var.L;
                            obj.t = wpa.h(t17Var.a);
                            obj.u = t17Var.M;
                            obj.w = t17Var.N;
                            if (!z8 && t17Var.c()) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            obj.x = z9;
                            arrayList2.add(obj);
                            t17Var.e();
                        }
                        i9++;
                        z10 = z8;
                        selectedPhotos = hashMap2;
                    }
                    HashMap<Object, Object> hashMap3 = selectedPhotos;
                    boolean z12 = z10;
                    if (i7 == 0) {
                        rx1Var.N6(((vpa) arrayList2.get(0)).d, ((vpa) arrayList2.get(0)).i);
                        z5 = ((vpa) arrayList2.get(0)).t;
                    } else {
                        z5 = false;
                    }
                    vh7 vh7Var2 = rx1Var.M5;
                    if (vh7Var2 != null && vh7Var2.D5()) {
                        kk7 kk7Var = rx1Var.D5;
                        if (kk7Var == null) {
                            kk7Var = kk7.b(rx1Var.M5.k.suggested_post);
                        }
                        kk7 kk7Var2 = kk7Var;
                        k5 accountInstance = rx1Var.getAccountInstance();
                        int i11 = ceil;
                        long j3 = rx1Var.q6;
                        vh7 vh7Var3 = rx1Var.M5;
                        int i12 = i7;
                        vh7 vh7Var4 = rx1Var.q4;
                        gx1 gx1Var = rx1Var.I5;
                        if (i != 4 && !z4) {
                            arrayList = arrayList2;
                            z7 = false;
                        } else {
                            arrayList = arrayList2;
                            z7 = true;
                        }
                        i5 = i11;
                        i6 = i12;
                        wpa.W(accountInstance, arrayList, j3, vh7Var3, vh7Var4, null, gx1Var, z7, z, null, null, z2, i2, i3, z5, null, rx1Var.h7(), j, z3, j2, rx1Var.t7(), kk7Var2, null, false);
                    } else {
                        i5 = ceil;
                        i6 = i7;
                        k5 accountInstance2 = rx1Var.getAccountInstance();
                        long j4 = rx1Var.q6;
                        vh7 vh7Var5 = rx1Var.K5;
                        vh7 vh7Var6 = rx1Var.q4;
                        gx1 gx1Var2 = rx1Var.I5;
                        if (i != 4 && !z4) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        wpa.W(accountInstance2, arrayList2, j4, vh7Var5, vh7Var6, null, gx1Var2, z6, z, rx1Var.M5, null, z2, i2, i3, z5, null, rx1Var.h7(), j, z3, j2, rx1Var.t7(), rx1Var.D5, null, false);
                    }
                    i7 = i6 + 1;
                    z10 = z12;
                    selectedPhotos = hashMap3;
                    ceil = i5;
                }
                hashMap = selectedPhotos;
                i4 = 0;
                rx1Var.K4();
                rx1Var.e0.setFieldText("");
            } else {
                hashMap = selectedPhotos;
                i4 = 0;
            }
            if (i2 != 0) {
                int i13 = rx1Var.l4;
                if (i13 == -1) {
                    rx1Var.l4 = i4;
                    i13 = i4;
                }
                rx1Var.l4 = hashMap.size() + i13;
                rx1Var.Fd(true);
            }
        }
    }

    @Override
    public final boolean K0() {
        return false;
    }

    @Override
    public final void m0() {
        this.a.e0.W();
    }

    @Override
    public final void s(o1 o1Var) {
        this.a.G6(o1Var);
    }

    @Override
    public final void N() {
    }

    @Override
    public final void z0(Object obj) {
    }

    @Override
    public final void A0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
