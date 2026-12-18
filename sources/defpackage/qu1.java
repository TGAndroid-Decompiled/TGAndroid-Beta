package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class qu1 implements x32 {
    public final zw1 a;

    public qu1(zw1 zw1Var) {
        this.a = zw1Var;
    }

    @Override
    public final void C0(TLRPC.User user) {
        String p = muc.p(user);
        zw1 zw1Var = this.a;
        if (zw1Var.d0 != null && user != null && !TextUtils.isEmpty(p)) {
            ot1 ot1Var = zw1Var.d0;
            ot1Var.setFieldText("@" + p + " ");
            zw1Var.d0.q1();
        }
    }

    @Override
    public final boolean F() {
        return this.a.ia();
    }

    @Override
    public final void G0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        f61 f61Var;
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
        zw1 zw1Var = this.a;
        if (zw1Var.getParentActivity() != null && (f61Var = zw1Var.b2) != null) {
            boolean z10 = f61Var.K0;
            ug7 ug7Var = f61Var.O2;
            zw1Var.K5 = ug7Var;
            if (ug7Var != null && (message = ug7Var.k) != null) {
                message.invert_media = z3;
            }
            if (i != 8 && i != 7 && (i != 4 || f61Var.s1.getSelectedPhotos().isEmpty())) {
                f61 f61Var2 = zw1Var.b2;
                if (f61Var2 != null) {
                    f61Var2.X(i);
                }
                zw1Var.Wa(i);
                return;
            }
            f61 f61Var3 = zw1Var.b2;
            if (f61Var3 != null && i != 8) {
                f61Var3.V(true);
            }
            HashMap<Object, Object> selectedPhotos = zw1Var.b2.s1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = zw1Var.b2.s1.getSelectedPhotosOrder();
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
                            p07 p07Var = (p07) selectedPhotos.get(selectedPhotosOrder.get(i10));
                            ?? obj = new Object();
                            obj.b = p07Var.h;
                            boolean d = p07Var.d();
                            obj.p = d;
                            boolean z11 = p07Var.b;
                            if (z10 && d) {
                                obj.p = false;
                                z11 = false;
                            }
                            if (!z11 && (str2 = p07Var.h) != null) {
                                obj.c = str2;
                                if (!z10 && p07Var.c()) {
                                    obj.y = p07Var.clone();
                                }
                            } else {
                                String str3 = p07Var.I;
                                if (str3 != null) {
                                    obj.c = str3;
                                }
                            }
                            obj.e = p07Var.c;
                            obj.f = p07Var.g;
                            obj.g = p07Var.e;
                            obj.o = z11;
                            obj.q = p07Var.i();
                            hashMap2 = selectedPhotos;
                            z8 = z10;
                            obj.z = p07Var.m;
                            obj.A = p07Var.P;
                            CharSequence charSequence = p07Var.a;
                            if (charSequence != null) {
                                str = charSequence.toString();
                            } else {
                                str = null;
                            }
                            obj.d = str;
                            obj.i = p07Var.n;
                            obj.j = p07Var.r;
                            obj.h = p07Var.x;
                            obj.k = p07Var.s;
                            obj.r = p07Var.L;
                            obj.t = noa.h(p07Var.a);
                            obj.u = p07Var.M;
                            obj.w = p07Var.N;
                            if (!z8 && p07Var.c()) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            obj.x = z9;
                            arrayList2.add(obj);
                            p07Var.e();
                        }
                        i9++;
                        z10 = z8;
                        selectedPhotos = hashMap2;
                    }
                    HashMap<Object, Object> hashMap3 = selectedPhotos;
                    boolean z12 = z10;
                    if (i7 == 0) {
                        zw1Var.L6(((moa) arrayList2.get(0)).d, ((moa) arrayList2.get(0)).i);
                        z5 = ((moa) arrayList2.get(0)).t;
                    } else {
                        z5 = false;
                    }
                    ug7 ug7Var2 = zw1Var.K5;
                    if (ug7Var2 != null && ug7Var2.w5()) {
                        ij7 ij7Var = zw1Var.B5;
                        if (ij7Var == null) {
                            ij7Var = ij7.b(zw1Var.K5.k.suggested_post);
                        }
                        ij7 ij7Var2 = ij7Var;
                        k5 accountInstance = zw1Var.getAccountInstance();
                        int i11 = ceil;
                        long j3 = zw1Var.o6;
                        ug7 ug7Var3 = zw1Var.K5;
                        int i12 = i7;
                        ug7 ug7Var4 = zw1Var.p4;
                        ow1 ow1Var = zw1Var.G5;
                        if (i != 4 && !z4) {
                            arrayList = arrayList2;
                            z7 = false;
                        } else {
                            arrayList = arrayList2;
                            z7 = true;
                        }
                        i5 = i11;
                        i6 = i12;
                        noa.W(accountInstance, arrayList, j3, ug7Var3, ug7Var4, null, ow1Var, z7, z, null, null, z2, i2, i3, z5, null, zw1Var.d7(), j, z3, j2, zw1Var.p7(), ij7Var2, null, false);
                    } else {
                        i5 = ceil;
                        i6 = i7;
                        k5 accountInstance2 = zw1Var.getAccountInstance();
                        long j4 = zw1Var.o6;
                        ug7 ug7Var5 = zw1Var.I5;
                        ug7 ug7Var6 = zw1Var.p4;
                        ow1 ow1Var2 = zw1Var.G5;
                        if (i != 4 && !z4) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        noa.W(accountInstance2, arrayList2, j4, ug7Var5, ug7Var6, null, ow1Var2, z6, z, zw1Var.K5, null, z2, i2, i3, z5, null, zw1Var.d7(), j, z3, j2, zw1Var.p7(), zw1Var.B5, null, false);
                    }
                    i7 = i6 + 1;
                    z10 = z12;
                    selectedPhotos = hashMap3;
                    ceil = i5;
                }
                hashMap = selectedPhotos;
                i4 = 0;
                zw1Var.K4();
                zw1Var.d0.setFieldText("");
            } else {
                hashMap = selectedPhotos;
                i4 = 0;
            }
            if (i2 != 0) {
                int i13 = zw1Var.k4;
                if (i13 == -1) {
                    zw1Var.k4 = i4;
                    i13 = i4;
                }
                zw1Var.k4 = hashMap.size() + i13;
                zw1Var.ud(true);
            }
        }
    }

    @Override
    public final boolean J0() {
        return false;
    }

    @Override
    public final void s0() {
        this.a.d0.V();
    }

    @Override
    public final void u(o1 o1Var) {
        this.a.F6(o1Var);
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void w0(Object obj) {
    }

    @Override
    public final void x0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
