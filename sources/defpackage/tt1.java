package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class tt1 implements r22 {
    public final cw1 a;

    public tt1(cw1 cw1Var) {
        this.a = cw1Var;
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
        String p = mhc.p(user);
        cw1 cw1Var = this.a;
        if (cw1Var.a0 != null && user != null && !TextUtils.isEmpty(p)) {
            os1 os1Var = cw1Var.a0;
            os1Var.setFieldText("@" + p + " ");
            cw1Var.a0.n1();
        }
    }

    @Override
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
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
        cw1 cw1Var = this.a;
        if (cw1Var.getParentActivity() != null && (e51Var = cw1Var.Y1) != null) {
            boolean z10 = e51Var.H0;
            u87 u87Var = e51Var.L2;
            cw1Var.H5 = u87Var;
            if (u87Var != null && (message = u87Var.k) != null) {
                message.invert_media = z3;
            }
            if (i != 8 && i != 7 && (i != 4 || e51Var.p1.getSelectedPhotos().isEmpty())) {
                e51 e51Var2 = cw1Var.Y1;
                if (e51Var2 != null) {
                    e51Var2.Y(i);
                }
                cw1Var.Sa(i);
                return;
            }
            e51 e51Var3 = cw1Var.Y1;
            if (e51Var3 != null && i != 8) {
                e51Var3.W(true);
            }
            HashMap<Object, Object> selectedPhotos = cw1Var.Y1.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = cw1Var.Y1.p1.getSelectedPhotosOrder();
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
                            ms6 ms6Var = (ms6) selectedPhotos.get(selectedPhotosOrder.get(i10));
                            ?? obj = new Object();
                            obj.b = ms6Var.h;
                            boolean d = ms6Var.d();
                            obj.p = d;
                            boolean z11 = ms6Var.b;
                            if (z10 && d) {
                                obj.p = false;
                                z11 = false;
                            }
                            if (!z11 && (str2 = ms6Var.h) != null) {
                                obj.c = str2;
                                if (!z10 && ms6Var.c()) {
                                    obj.y = ms6Var.clone();
                                }
                            } else {
                                String str3 = ms6Var.I;
                                if (str3 != null) {
                                    obj.c = str3;
                                }
                            }
                            obj.e = ms6Var.c;
                            obj.f = ms6Var.g;
                            obj.g = ms6Var.e;
                            obj.o = z11;
                            obj.q = ms6Var.i();
                            hashMap2 = selectedPhotos;
                            z8 = z10;
                            obj.z = ms6Var.m;
                            obj.A = ms6Var.P;
                            CharSequence charSequence = ms6Var.a;
                            if (charSequence != null) {
                                str = charSequence.toString();
                            } else {
                                str = null;
                            }
                            obj.d = str;
                            obj.i = ms6Var.n;
                            obj.j = ms6Var.r;
                            obj.h = ms6Var.x;
                            obj.k = ms6Var.s;
                            obj.r = ms6Var.L;
                            obj.t = dda.h(ms6Var.a);
                            obj.u = ms6Var.M;
                            obj.w = ms6Var.N;
                            if (!z8 && ms6Var.c()) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            obj.x = z9;
                            arrayList2.add(obj);
                            ms6Var.e();
                        }
                        i9++;
                        z10 = z8;
                        selectedPhotos = hashMap2;
                    }
                    HashMap<Object, Object> hashMap3 = selectedPhotos;
                    boolean z12 = z10;
                    if (i7 == 0) {
                        cw1Var.F6(((cda) arrayList2.get(0)).d, ((cda) arrayList2.get(0)).i);
                        z5 = ((cda) arrayList2.get(0)).t;
                    } else {
                        z5 = false;
                    }
                    u87 u87Var2 = cw1Var.H5;
                    if (u87Var2 != null && u87Var2.q5()) {
                        fb7 fb7Var = cw1Var.y5;
                        if (fb7Var == null) {
                            fb7Var = fb7.b(cw1Var.H5.k.suggested_post);
                        }
                        fb7 fb7Var2 = fb7Var;
                        k5 accountInstance = cw1Var.getAccountInstance();
                        int i11 = ceil;
                        long j3 = cw1Var.l6;
                        u87 u87Var3 = cw1Var.H5;
                        int i12 = i7;
                        u87 u87Var4 = cw1Var.m4;
                        rv1 rv1Var = cw1Var.D5;
                        if (i != 4 && !z4) {
                            arrayList = arrayList2;
                            z7 = false;
                        } else {
                            arrayList = arrayList2;
                            z7 = true;
                        }
                        i5 = i11;
                        i6 = i12;
                        dda.W(accountInstance, arrayList, j3, u87Var3, u87Var4, null, rv1Var, z7, z, null, null, z2, i2, i3, z5, null, cw1Var.X6(), j, z3, j2, cw1Var.j7(), fb7Var2, null, false);
                    } else {
                        i5 = ceil;
                        i6 = i7;
                        k5 accountInstance2 = cw1Var.getAccountInstance();
                        long j4 = cw1Var.l6;
                        u87 u87Var5 = cw1Var.F5;
                        u87 u87Var6 = cw1Var.m4;
                        rv1 rv1Var2 = cw1Var.D5;
                        if (i != 4 && !z4) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        dda.W(accountInstance2, arrayList2, j4, u87Var5, u87Var6, null, rv1Var2, z6, z, cw1Var.H5, null, z2, i2, i3, z5, null, cw1Var.X6(), j, z3, j2, cw1Var.j7(), cw1Var.y5, null, false);
                    }
                    i7 = i6 + 1;
                    z10 = z12;
                    selectedPhotos = hashMap3;
                    ceil = i5;
                }
                hashMap = selectedPhotos;
                i4 = 0;
                cw1Var.E4();
                cw1Var.a0.setFieldText("");
            } else {
                hashMap = selectedPhotos;
                i4 = 0;
            }
            if (i2 != 0) {
                int i13 = cw1Var.h4;
                if (i13 == -1) {
                    cw1Var.h4 = i4;
                    i13 = i4;
                }
                cw1Var.h4 = hashMap.size() + i13;
                cw1Var.md(true);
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
