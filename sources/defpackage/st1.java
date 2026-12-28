package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class st1 implements p22 {
    public final yv1 a;

    public st1(yv1 yv1Var) {
        this.a = yv1Var;
    }

    @Override
    public final void B0() {
        this.a.e0.W();
    }

    @Override
    public final boolean K1() {
        return false;
    }

    @Override
    public final void W(qzc qzcVar) {
        String p = n6f.p(qzcVar);
        yv1 yv1Var = this.a;
        if (yv1Var.e0 != null && qzcVar != null && !TextUtils.isEmpty(p)) {
            rs1 rs1Var = yv1Var.e0;
            rs1Var.setFieldText("@" + p + " ");
            yv1Var.e0.u1();
        }
    }

    @Override
    public final boolean a0() {
        return this.a.pa();
    }

    @Override
    public final void k(o1 o1Var) {
        this.a.G6(o1Var);
    }

    @Override
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        w51 w51Var;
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
        if (yv1Var.getParentActivity() != null && (w51Var = yv1Var.c2) != null) {
            boolean z10 = w51Var.K0;
            xa7 xa7Var = w51Var.O2;
            yv1Var.M5 = xa7Var;
            if (xa7Var != null && (message = xa7Var.k) != null) {
                message.invert_media = z3;
            }
            if (i != 8 && i != 7 && (i != 4 || w51Var.s1.getSelectedPhotos().isEmpty())) {
                w51 w51Var2 = yv1Var.c2;
                if (w51Var2 != null) {
                    w51Var2.X(i);
                }
                yv1Var.db(i);
                return;
            }
            w51 w51Var3 = yv1Var.c2;
            if (w51Var3 != null && i != 8) {
                w51Var3.V(true);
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
                            uu6 uu6Var = (uu6) selectedPhotos.get(selectedPhotosOrder.get(i10));
                            ?? obj = new Object();
                            obj.b = uu6Var.h;
                            boolean d = uu6Var.d();
                            obj.p = d;
                            boolean z11 = uu6Var.b;
                            if (z10 && d) {
                                obj.p = false;
                                z11 = false;
                            }
                            if (!z11 && (str2 = uu6Var.h) != null) {
                                obj.c = str2;
                                if (!z10 && uu6Var.c()) {
                                    obj.y = uu6Var.clone();
                                }
                            } else {
                                String str3 = uu6Var.I;
                                if (str3 != null) {
                                    obj.c = str3;
                                }
                            }
                            obj.e = uu6Var.c;
                            obj.f = uu6Var.g;
                            obj.g = uu6Var.e;
                            obj.o = z11;
                            obj.q = uu6Var.i();
                            hashMap2 = selectedPhotos;
                            z8 = z10;
                            obj.z = uu6Var.m;
                            obj.A = uu6Var.P;
                            CharSequence charSequence = uu6Var.a;
                            if (charSequence != null) {
                                str = charSequence.toString();
                            } else {
                                str = null;
                            }
                            obj.d = str;
                            obj.i = uu6Var.n;
                            obj.j = uu6Var.r;
                            obj.h = uu6Var.x;
                            obj.k = uu6Var.s;
                            obj.r = uu6Var.L;
                            obj.t = vfa.h(uu6Var.a);
                            obj.u = uu6Var.M;
                            obj.w = uu6Var.N;
                            if (!z8 && uu6Var.c()) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            obj.x = z9;
                            arrayList2.add(obj);
                            uu6Var.e();
                        }
                        i9++;
                        z10 = z8;
                        selectedPhotos = hashMap2;
                    }
                    HashMap<Object, Object> hashMap3 = selectedPhotos;
                    boolean z12 = z10;
                    if (i7 == 0) {
                        yv1Var.N6(((ufa) arrayList2.get(0)).d, ((ufa) arrayList2.get(0)).i);
                        z5 = ((ufa) arrayList2.get(0)).t;
                    } else {
                        z5 = false;
                    }
                    xa7 xa7Var2 = yv1Var.M5;
                    if (xa7Var2 != null && xa7Var2.E5()) {
                        hd7 hd7Var = yv1Var.D5;
                        if (hd7Var == null) {
                            hd7Var = hd7.b(yv1Var.M5.k.suggested_post);
                        }
                        hd7 hd7Var2 = hd7Var;
                        j5 accountInstance = yv1Var.getAccountInstance();
                        int i11 = ceil;
                        long j3 = yv1Var.q6;
                        xa7 xa7Var3 = yv1Var.M5;
                        int i12 = i7;
                        xa7 xa7Var4 = yv1Var.q4;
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
                        vfa.W(accountInstance, arrayList, j3, xa7Var3, xa7Var4, null, pv1Var, z7, z, null, null, z2, i2, i3, z5, null, yv1Var.h7(), j, z3, j2, yv1Var.t7(), hd7Var2, null, false);
                    } else {
                        i5 = ceil;
                        i6 = i7;
                        j5 accountInstance2 = yv1Var.getAccountInstance();
                        long j4 = yv1Var.q6;
                        xa7 xa7Var5 = yv1Var.K5;
                        xa7 xa7Var6 = yv1Var.q4;
                        pv1 pv1Var2 = yv1Var.I5;
                        if (i != 4 && !z4) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        vfa.W(accountInstance2, arrayList2, j4, xa7Var5, xa7Var6, null, pv1Var2, z6, z, yv1Var.M5, null, z2, i2, i3, z5, null, yv1Var.h7(), j, z3, j2, yv1Var.t7(), yv1Var.D5, null, false);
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
                yv1Var.Fd(true);
            }
        }
    }

    @Override
    public final void p0() {
    }

    @Override
    public final void K0(Object obj) {
    }

    @Override
    public final void N0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
