package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class ts1 implements q12 {
    public final cv1 a;

    public ts1(cv1 cv1Var) {
        this.a = cv1Var;
    }

    @Override
    public final void E0(TLRPC.User user) {
        String p = jfc.p(user);
        cv1 cv1Var = this.a;
        if (cv1Var.a0 != null && user != null && !TextUtils.isEmpty(p)) {
            pr1 pr1Var = cv1Var.a0;
            pr1Var.setFieldText("@" + p + " ");
            cv1Var.a0.o1();
        }
    }

    @Override
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        g41 g41Var;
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
        cv1 cv1Var = this.a;
        if (cv1Var.getParentActivity() != null && (g41Var = cv1Var.Y1) != null) {
            boolean z10 = g41Var.A1;
            a77 a77Var = g41Var.E3;
            cv1Var.H5 = a77Var;
            if (a77Var != null && (message = a77Var.k) != null) {
                message.invert_media = z3;
            }
            if (i != 8 && i != 7 && (i != 4 || g41Var.d2.getSelectedPhotos().isEmpty())) {
                g41 g41Var2 = cv1Var.Y1;
                if (g41Var2 != null) {
                    g41Var2.I(i);
                }
                cv1Var.Ra(i);
                return;
            }
            g41 g41Var3 = cv1Var.Y1;
            if (g41Var3 != null && i != 8) {
                g41Var3.a(true);
            }
            HashMap<Object, Object> selectedPhotos = cv1Var.Y1.d2.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = cv1Var.Y1.d2.getSelectedPhotosOrder();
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
                            uq6 uq6Var = (uq6) selectedPhotos.get(selectedPhotosOrder.get(i10));
                            ?? obj = new Object();
                            obj.b = uq6Var.h;
                            boolean d = uq6Var.d();
                            obj.p = d;
                            boolean z11 = uq6Var.b;
                            if (z10 && d) {
                                obj.p = false;
                                z11 = false;
                            }
                            if (!z11 && (str2 = uq6Var.h) != null) {
                                obj.c = str2;
                                if (!z10 && uq6Var.c()) {
                                    obj.y = uq6Var.clone();
                                }
                            } else {
                                String str3 = uq6Var.I;
                                if (str3 != null) {
                                    obj.c = str3;
                                }
                            }
                            obj.e = uq6Var.c;
                            obj.f = uq6Var.g;
                            obj.g = uq6Var.e;
                            obj.o = z11;
                            obj.q = uq6Var.i();
                            hashMap2 = selectedPhotos;
                            z8 = z10;
                            obj.z = uq6Var.m;
                            obj.A = uq6Var.P;
                            CharSequence charSequence = uq6Var.a;
                            if (charSequence != null) {
                                str = charSequence.toString();
                            } else {
                                str = null;
                            }
                            obj.d = str;
                            obj.i = uq6Var.n;
                            obj.j = uq6Var.r;
                            obj.h = uq6Var.x;
                            obj.k = uq6Var.s;
                            obj.r = uq6Var.L;
                            obj.t = kba.h(uq6Var.a);
                            obj.u = uq6Var.M;
                            obj.w = uq6Var.N;
                            if (!z8 && uq6Var.c()) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            obj.x = z9;
                            arrayList2.add(obj);
                            uq6Var.e();
                        }
                        i9++;
                        z10 = z8;
                        selectedPhotos = hashMap2;
                    }
                    HashMap<Object, Object> hashMap3 = selectedPhotos;
                    boolean z12 = z10;
                    if (i7 == 0) {
                        cv1Var.E6(((jba) arrayList2.get(0)).d, ((jba) arrayList2.get(0)).i);
                        z5 = ((jba) arrayList2.get(0)).t;
                    } else {
                        z5 = false;
                    }
                    a77 a77Var2 = cv1Var.H5;
                    if (a77Var2 != null && a77Var2.o5()) {
                        k97 k97Var = cv1Var.y5;
                        if (k97Var == null) {
                            k97Var = k97.b(cv1Var.H5.k.suggested_post);
                        }
                        k97 k97Var2 = k97Var;
                        k5 accountInstance = cv1Var.getAccountInstance();
                        int i11 = ceil;
                        long j3 = cv1Var.l6;
                        a77 a77Var3 = cv1Var.H5;
                        int i12 = i7;
                        a77 a77Var4 = cv1Var.m4;
                        ru1 ru1Var = cv1Var.D5;
                        if (i != 4 && !z4) {
                            arrayList = arrayList2;
                            z7 = false;
                        } else {
                            arrayList = arrayList2;
                            z7 = true;
                        }
                        i5 = i11;
                        i6 = i12;
                        kba.W(accountInstance, arrayList, j3, a77Var3, a77Var4, null, ru1Var, z7, z, null, null, z2, i2, i3, z5, null, cv1Var.W6(), j, z3, j2, cv1Var.i7(), k97Var2, null, false);
                    } else {
                        i5 = ceil;
                        i6 = i7;
                        k5 accountInstance2 = cv1Var.getAccountInstance();
                        long j4 = cv1Var.l6;
                        a77 a77Var5 = cv1Var.F5;
                        a77 a77Var6 = cv1Var.m4;
                        ru1 ru1Var2 = cv1Var.D5;
                        if (i != 4 && !z4) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        kba.W(accountInstance2, arrayList2, j4, a77Var5, a77Var6, null, ru1Var2, z6, z, cv1Var.H5, null, z2, i2, i3, z5, null, cv1Var.W6(), j, z3, j2, cv1Var.i7(), cv1Var.y5, null, false);
                    }
                    i7 = i6 + 1;
                    z10 = z12;
                    selectedPhotos = hashMap3;
                    ceil = i5;
                }
                hashMap = selectedPhotos;
                i4 = 0;
                cv1Var.D4();
                cv1Var.a0.setFieldText("");
            } else {
                hashMap = selectedPhotos;
                i4 = 0;
            }
            if (i2 != 0) {
                int i13 = cv1Var.h4;
                if (i13 == -1) {
                    cv1Var.h4 = i4;
                    i13 = i4;
                }
                cv1Var.h4 = hashMap.size() + i13;
                cv1Var.ld(true);
            }
        }
    }

    @Override
    public final boolean J() {
        return this.a.da();
    }

    @Override
    public final boolean O0() {
        return false;
    }

    @Override
    public final void b1(vq0 vq0Var) {
        this.a.y6(vq0Var);
    }

    @Override
    public final void m0() {
        this.a.a0.U();
    }

    @Override
    public final void f0() {
    }

    @Override
    public final void v0(Object obj) {
    }

    @Override
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
