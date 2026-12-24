package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class rt1 implements o22 {
    public final zv1 a;

    public rt1(zv1 zv1Var) {
        this.a = zv1Var;
    }

    @Override
    public final void E0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        l51 l51Var;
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
        if (zv1Var.getParentActivity() != null && (l51Var = zv1Var.Z1) != null) {
            boolean z10 = l51Var.H0;
            fc7 fc7Var = l51Var.L2;
            zv1Var.I5 = fc7Var;
            if (fc7Var != null && (message = fc7Var.k) != null) {
                message.invert_media = z3;
            }
            if (i != 8 && i != 7 && (i != 4 || l51Var.p1.getSelectedPhotos().isEmpty())) {
                l51 l51Var2 = zv1Var.Z1;
                if (l51Var2 != null) {
                    l51Var2.X(i);
                }
                zv1Var.Ra(i);
                return;
            }
            l51 l51Var3 = zv1Var.Z1;
            if (l51Var3 != null && i != 8) {
                l51Var3.V(true);
            }
            HashMap<Object, Object> selectedPhotos = zv1Var.Z1.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = zv1Var.Z1.p1.getSelectedPhotosOrder();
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
                            xv6 xv6Var = (xv6) selectedPhotos.get(selectedPhotosOrder.get(i10));
                            ?? obj = new Object();
                            obj.b = xv6Var.h;
                            boolean d = xv6Var.d();
                            obj.p = d;
                            boolean z11 = xv6Var.b;
                            if (z10 && d) {
                                obj.p = false;
                                z11 = false;
                            }
                            if (!z11 && (str2 = xv6Var.h) != null) {
                                obj.c = str2;
                                if (!z10 && xv6Var.c()) {
                                    obj.y = xv6Var.clone();
                                }
                            } else {
                                String str3 = xv6Var.I;
                                if (str3 != null) {
                                    obj.c = str3;
                                }
                            }
                            obj.e = xv6Var.c;
                            obj.f = xv6Var.g;
                            obj.g = xv6Var.e;
                            obj.o = z11;
                            obj.q = xv6Var.i();
                            hashMap2 = selectedPhotos;
                            z8 = z10;
                            obj.z = xv6Var.m;
                            obj.A = xv6Var.P;
                            CharSequence charSequence = xv6Var.a;
                            if (charSequence != null) {
                                str = charSequence.toString();
                            } else {
                                str = null;
                            }
                            obj.d = str;
                            obj.i = xv6Var.n;
                            obj.j = xv6Var.r;
                            obj.h = xv6Var.x;
                            obj.k = xv6Var.s;
                            obj.r = xv6Var.L;
                            obj.t = pia.h(xv6Var.a);
                            obj.u = xv6Var.M;
                            obj.w = xv6Var.N;
                            if (!z8 && xv6Var.c()) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            obj.x = z9;
                            arrayList2.add(obj);
                            xv6Var.e();
                        }
                        i9++;
                        z10 = z8;
                        selectedPhotos = hashMap2;
                    }
                    HashMap<Object, Object> hashMap3 = selectedPhotos;
                    boolean z12 = z10;
                    if (i7 == 0) {
                        zv1Var.E6(((oia) arrayList2.get(0)).d, ((oia) arrayList2.get(0)).i);
                        z5 = ((oia) arrayList2.get(0)).t;
                    } else {
                        z5 = false;
                    }
                    fc7 fc7Var2 = zv1Var.I5;
                    if (fc7Var2 != null && fc7Var2.B5()) {
                        te7 te7Var = zv1Var.z5;
                        if (te7Var == null) {
                            te7Var = te7.b(zv1Var.I5.k.suggested_post);
                        }
                        te7 te7Var2 = te7Var;
                        k5 accountInstance = zv1Var.getAccountInstance();
                        int i11 = ceil;
                        long j3 = zv1Var.m6;
                        fc7 fc7Var3 = zv1Var.I5;
                        int i12 = i7;
                        fc7 fc7Var4 = zv1Var.n4;
                        ov1 ov1Var = zv1Var.E5;
                        if (i != 4 && !z4) {
                            arrayList = arrayList2;
                            z7 = false;
                        } else {
                            arrayList = arrayList2;
                            z7 = true;
                        }
                        i5 = i11;
                        i6 = i12;
                        pia.W(accountInstance, arrayList, j3, fc7Var3, fc7Var4, null, ov1Var, z7, z, null, null, z2, i2, i3, z5, null, zv1Var.W6(), j, z3, j2, zv1Var.i7(), te7Var2, null, false);
                    } else {
                        i5 = ceil;
                        i6 = i7;
                        k5 accountInstance2 = zv1Var.getAccountInstance();
                        long j4 = zv1Var.m6;
                        fc7 fc7Var5 = zv1Var.G5;
                        fc7 fc7Var6 = zv1Var.n4;
                        ov1 ov1Var2 = zv1Var.E5;
                        if (i != 4 && !z4) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        pia.W(accountInstance2, arrayList2, j4, fc7Var5, fc7Var6, null, ov1Var2, z6, z, zv1Var.I5, null, z2, i2, i3, z5, null, zv1Var.W6(), j, z3, j2, zv1Var.i7(), zv1Var.z5, null, false);
                    }
                    i7 = i6 + 1;
                    z10 = z12;
                    selectedPhotos = hashMap3;
                    ceil = i5;
                }
                hashMap = selectedPhotos;
                i4 = 0;
                zv1Var.D4();
                zv1Var.b0.setFieldText("");
            } else {
                hashMap = selectedPhotos;
                i4 = 0;
            }
            if (i2 != 0) {
                int i13 = zv1Var.i4;
                if (i13 == -1) {
                    zv1Var.i4 = i4;
                    i13 = i4;
                }
                zv1Var.i4 = hashMap.size() + i13;
                zv1Var.rd(true);
            }
        }
    }

    @Override
    public final boolean I() {
        return this.a.da();
    }

    @Override
    public final boolean I0() {
        return false;
    }

    @Override
    public final void T() {
        this.a.b0.V();
    }

    @Override
    public final void s(p1 p1Var) {
        this.a.y6(p1Var);
    }

    @Override
    public final void u0(TLRPC.User user) {
        String p = moc.p(user);
        zv1 zv1Var = this.a;
        if (zv1Var.b0 != null && user != null && !TextUtils.isEmpty(p)) {
            ps1 ps1Var = zv1Var.b0;
            ps1Var.setFieldText("@" + p + " ");
            zv1Var.b0.o1();
        }
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void j0(Object obj) {
    }

    @Override
    public final void m0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
