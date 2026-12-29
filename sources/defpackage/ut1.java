package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class ut1 implements q22 {
    public final yv1 a;

    public ut1(yv1 yv1Var) {
        this.a = yv1Var;
    }

    @Override
    public final void B0() {
        this.a.e0.X();
    }

    @Override
    public final boolean L1() {
        return false;
    }

    @Override
    public final void V(k2d k2dVar) {
        String p = faf.p(k2dVar);
        yv1 yv1Var = this.a;
        if (yv1Var.e0 != null && k2dVar != null && !TextUtils.isEmpty(p)) {
            ts1 ts1Var = yv1Var.e0;
            ts1Var.setFieldText("@" + p + " ");
            yv1Var.e0.u1();
        }
    }

    @Override
    public final boolean Z() {
        return this.a.pa();
    }

    @Override
    public final void k(o1 o1Var) {
        this.a.G6(o1Var);
    }

    @Override
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        x51 x51Var;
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
        yv1 yv1Var = this.a;
        if (yv1Var.getParentActivity() != null && (x51Var = yv1Var.c2) != null) {
            boolean z10 = x51Var.K0;
            dc7 dc7Var = x51Var.O2;
            yv1Var.M5 = dc7Var;
            if (dc7Var != null && (message = dc7Var.k) != null) {
                message.invert_media = z3;
            }
            if (i != 8 && i != 7 && (i != 4 || x51Var.s1.getSelectedPhotos().isEmpty())) {
                x51 x51Var2 = yv1Var.c2;
                if (x51Var2 != null) {
                    x51Var2.Y(i);
                }
                yv1Var.db(i);
                return;
            }
            x51 x51Var3 = yv1Var.c2;
            if (x51Var3 != null && i != 8) {
                x51Var3.W(true);
            }
            HashMap<Object, Object> selectedPhotos = yv1Var.c2.s1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = yv1Var.c2.s1.getSelectedPhotosOrder();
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
                            bw6 bw6Var = (bw6) selectedPhotos.get(selectedPhotosOrder.get(i10));
                            ?? obj = new Object();
                            obj.b = bw6Var.h;
                            boolean d = bw6Var.d();
                            obj.p = d;
                            boolean z11 = bw6Var.b;
                            if (z10 && d) {
                                obj.p = false;
                                z11 = false;
                            }
                            if (!z11 && (str2 = bw6Var.h) != null) {
                                obj.c = str2;
                                if (!z10 && bw6Var.c()) {
                                    obj.y = bw6Var.clone();
                                }
                            } else {
                                String str3 = bw6Var.I;
                                if (str3 != null) {
                                    obj.c = str3;
                                }
                            }
                            obj.e = bw6Var.c;
                            obj.f = bw6Var.g;
                            obj.g = bw6Var.e;
                            obj.o = z11;
                            obj.q = bw6Var.i();
                            hashMap2 = selectedPhotos;
                            z8 = z10;
                            obj.z = bw6Var.m;
                            obj.A = bw6Var.P;
                            CharSequence charSequence = bw6Var.a;
                            if (charSequence != null) {
                                str = charSequence.toString();
                            } else {
                                str = null;
                            }
                            obj.d = str;
                            obj.i = bw6Var.n;
                            obj.j = bw6Var.r;
                            obj.h = bw6Var.x;
                            obj.k = bw6Var.s;
                            obj.r = bw6Var.L;
                            obj.t = oha.h(bw6Var.a);
                            obj.u = bw6Var.M;
                            obj.w = bw6Var.N;
                            if (!z8 && bw6Var.c()) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            obj.x = z9;
                            arrayList2.add(obj);
                            bw6Var.e();
                        }
                        i9++;
                        z10 = z8;
                        selectedPhotos = hashMap2;
                    }
                    HashMap<Object, Object> hashMap3 = selectedPhotos;
                    boolean z12 = z10;
                    if (i7 == 0) {
                        yv1Var.N6(((nha) arrayList2.get(0)).d, ((nha) arrayList2.get(0)).i);
                        z5 = ((nha) arrayList2.get(0)).t;
                    } else {
                        z5 = false;
                    }
                    dc7 dc7Var2 = yv1Var.M5;
                    if (dc7Var2 != null && dc7Var2.F5()) {
                        ne7 ne7Var = yv1Var.D5;
                        if (ne7Var == null) {
                            ne7Var = ne7.b(yv1Var.M5.k.suggested_post);
                        }
                        ne7 ne7Var2 = ne7Var;
                        j5 accountInstance = yv1Var.getAccountInstance();
                        int i11 = ceil;
                        long j3 = yv1Var.q6;
                        dc7 dc7Var3 = yv1Var.M5;
                        int i12 = i7;
                        dc7 dc7Var4 = yv1Var.q4;
                        pv1 pv1Var = yv1Var.I5;
                        if (i != 4 && !z4) {
                            arrayList = arrayList2;
                            z7 = false;
                        } else {
                            arrayList = arrayList2;
                            z7 = true;
                        }
                        i5 = i11;
                        i6 = i12;
                        oha.W(accountInstance, arrayList, j3, dc7Var3, dc7Var4, null, pv1Var, z7, z, null, null, z2, i2, i3, z5, null, yv1Var.h7(), j, z3, j2, yv1Var.t7(), ne7Var2, null, false);
                    } else {
                        i5 = ceil;
                        i6 = i7;
                        j5 accountInstance2 = yv1Var.getAccountInstance();
                        long j4 = yv1Var.q6;
                        dc7 dc7Var5 = yv1Var.K5;
                        dc7 dc7Var6 = yv1Var.q4;
                        pv1 pv1Var2 = yv1Var.I5;
                        if (i != 4 && !z4) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        oha.W(accountInstance2, arrayList2, j4, dc7Var5, dc7Var6, null, pv1Var2, z6, z, yv1Var.M5, null, z2, i2, i3, z5, null, yv1Var.h7(), j, z3, j2, yv1Var.t7(), yv1Var.D5, null, false);
                    }
                    i7 = i6 + 1;
                    z10 = z12;
                    selectedPhotos = hashMap3;
                    ceil = i5;
                }
                hashMap = selectedPhotos;
                i4 = 0;
                yv1Var.K4();
                yv1Var.e0.setFieldText("");
            } else {
                hashMap = selectedPhotos;
                i4 = 0;
            }
            if (i2 != 0) {
                int i13 = yv1Var.l4;
                if (i13 == -1) {
                    yv1Var.l4 = i4;
                    i13 = i4;
                }
                yv1Var.l4 = hashMap.size() + i13;
                yv1Var.Hd(true);
            }
        }
    }

    @Override
    public final void o0() {
    }

    @Override
    public final void K0(Object obj) {
    }

    @Override
    public final void N0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
