package defpackage;

import android.graphics.Canvas;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class t30 extends k16 {
    public final byte e;
    public final Object f;

    public t30(Object obj, byte b) {
        this.e = b;
        this.f = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, ci9 ci9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, ci9Var);
                View view = ci9Var.a;
                view.setPressed(false);
                view.setTag(2131296421, null);
                return;
            case 1:
                super.a(recyclerView, ci9Var);
                ci9Var.a.setPressed(false);
                return;
            case 2:
                super.a(recyclerView, ci9Var);
                View view2 = ci9Var.a;
                view2.setPressed(false);
                view2.setTag(2131296421, null);
                return;
            case 3:
                super.a(recyclerView, ci9Var);
                View view3 = ci9Var.a;
                view3.setPressed(false);
                view3.setBackground(null);
                return;
            case 4:
                super.a(recyclerView, ci9Var);
                ci9Var.a.setPressed(false);
                return;
            case 5:
                super.a(recyclerView, ci9Var);
                ci9Var.a.setPressed(false);
                return;
            case 6:
                super.a(recyclerView, ci9Var);
                ci9Var.a.setPressed(false);
                return;
            case 7:
                super.a(recyclerView, ci9Var);
                ci9Var.a.setPressed(false);
                return;
            case 8:
                l8f l8fVar = (l8f) this.f;
                super.a(recyclerView, ci9Var);
                View view4 = ci9Var.a;
                view4.setPressed(false);
                if (view4.getBackground() instanceof nq9) {
                    nq9 nq9Var = (nq9) view4.getBackground();
                    if (nq9Var.c) {
                        nq9Var.c = false;
                        nq9Var.invalidateSelf();
                    }
                }
                if (l8fVar.M1()) {
                    l8fVar.R1(ci9Var);
                    view4.animate().scaleX(0.5f).scaleY(0.5f).setDuration(200L).setInterpolator(i63.h).start();
                    return;
                }
                return;
            default:
                super.a(recyclerView, ci9Var);
                return;
        }
    }

    @Override
    public final int f(RecyclerView recyclerView, ci9 ci9Var) {
        m3a v;
        byte b = this.e;
        int i = 15;
        Object obj = this.f;
        switch (b) {
            case 0:
                if (ci9Var.f != 0) {
                    return 0;
                }
                return k16.m(3, 0);
            case 1:
                bt0 bt0Var = (bt0) obj;
                if (bt0Var.J.L.r1 && bt0Var.n.L(ci9Var.b())) {
                    bt0Var.c.setItemAnimator(bt0Var.e);
                    return k16.m(15, 0);
                }
                return k16.m(0, 0);
            case 2:
                if (ci9Var.f == 4 && ((jg1) ci9Var.a).L) {
                    return k16.m(3, 0);
                }
                return k16.m(0, 0);
            case 3:
                if (ci9Var.f != 5) {
                    return k16.m(0, 0);
                }
                return k16.m(3, 0);
            case 4:
                if (ci9Var.f == 1 && ((jg1) ci9Var.a).L) {
                    return k16.m(3, 0);
                }
                return k16.m(0, 0);
            case 5:
                if (ci9Var.f == 5 && u(ci9Var.b())) {
                    return k16.m(3, 0);
                }
                return k16.m(0, 0);
            case 6:
                z5a z5aVar = (z5a) obj;
                if (ci9Var.b() >= z5aVar.w && ci9Var.b() < z5aVar.x) {
                    return k16.m(3, 0);
                }
                return k16.m(0, 0);
            case 7:
                int m = k16.m(0, 0);
                nsa nsaVar = ((zra) obj).y;
                if (nsaVar.r1 && recyclerView.getAdapter() != nsaVar.L && (v = v(ci9Var)) != null && v.b) {
                    return k16.m(3, 0);
                }
                return m;
            case 8:
                l8f l8fVar = (l8f) obj;
                if (l8fVar.n3 && l8fVar.j3.H(ci9Var.b()) >= 0) {
                    boolean z = l8fVar.i3.o;
                    boolean z2 = l8fVar.m3;
                    if (!z) {
                        if (!z2) {
                            i = 12;
                        }
                    } else if (!z2) {
                        i = 3;
                    }
                    return k16.m(i, 0);
                }
                return k16.m(0, 0);
            default:
                if (((pjf) obj).H.l(ci9Var.b())) {
                    return k16.m(12, 0);
                }
                return k16.m(0, 0);
        }
    }

    @Override
    public final boolean l() {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 1:
                return ((bt0) obj).J.L.r1;
            case 2:
            case 3:
            case 7:
            default:
                return super.l();
            case 4:
                return !((nb2) obj).l3.u0;
            case 5:
                return true;
            case 6:
                return ((z5a) obj).M.q();
            case 8:
                l8f l8fVar = (l8f) obj;
                if (l8fVar.n3 && l8fVar.p3) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final void n(Canvas canvas, RecyclerView recyclerView, ci9 ci9Var, float f, float f2, int i, boolean z) {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 8:
                l8f l8fVar = (l8f) obj;
                if (i != 2 || z || !l8fVar.M1()) {
                    super.n(canvas, recyclerView, ci9Var, f, f2, i, z);
                    if (i == 2 && z) {
                        l8fVar.Q1(ci9Var);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                super.n(canvas, recyclerView, ci9Var, f, f2, i, z);
                ((pjf) obj).invalidate();
                return;
            default:
                super.n(canvas, recyclerView, ci9Var, f, f2, i, z);
                return;
        }
    }

    @Override
    public final boolean o(RecyclerView recyclerView, ci9 ci9Var, ci9 ci9Var2) {
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        byte b = this.e;
        Object obj = this.f;
        int i4 = 0;
        switch (b) {
            case 0:
                int b2 = ci9Var.b();
                int b3 = ci9Var2.b();
                j40 j40Var = (j40) obj;
                if (j40Var.n2) {
                    if (b2 <= 0 || b3 <= 0) {
                        return false;
                    }
                    j40Var.o2.c(b2 - 1, b3 - 1);
                } else {
                    j40Var.o2.c(b2, b3);
                }
                j40Var.p2.clear();
                j40Var.p2.addAll(j40Var.o2.c);
                j40Var.s1.j(b2, b3);
                return true;
            case 1:
                vs0 vs0Var = ((bt0) obj).n;
                if (!vs0Var.L(ci9Var.b()) || !vs0Var.L(ci9Var2.b())) {
                    return false;
                }
                int b4 = ci9Var.b();
                int b5 = ci9Var2.b();
                ArrayList arrayList2 = vs0Var.h;
                jfb jfbVar = vs0Var.e;
                if (jfbVar == null || b4 < 0 || b4 >= jfbVar.i.size() || b5 < 0 || b5 >= vs0Var.e.i.size()) {
                    return true;
                }
                if (nu8.B(vs0Var.e)) {
                    arrayList = new ArrayList();
                    for (int i5 = 0; i5 < vs0Var.e.i.size(); i5++) {
                        arrayList.add(Integer.valueOf(((dc7) vs0Var.e.i.get(i5)).j1()));
                    }
                } else {
                    arrayList = new ArrayList(vs0Var.e.g);
                }
                if (!vs0Var.n) {
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    vs0Var.n = true;
                }
                dc7 dc7Var = (dc7) vs0Var.e.i.get(b4);
                dc7 dc7Var2 = (dc7) vs0Var.e.i.get(b5);
                arrayList.remove(Integer.valueOf(dc7Var.j1()));
                arrayList.add(Utilities.j(b5, arrayList.size(), 0), Integer.valueOf(dc7Var.j1()));
                vs0Var.e.C(arrayList, false);
                vs0Var.j(b4, b5);
                return true;
            case 2:
                if (ci9Var.f == ci9Var2.f) {
                    View view = ci9Var2.a;
                    if (!(view instanceof jg1) || ((jg1) view).L) {
                        vc vcVar = ((ng1) obj).c;
                        int b6 = ci9Var.b();
                        int b7 = ci9Var2.b();
                        int i6 = b6 - 4;
                        int i7 = b7 - 4;
                        ng1 ng1Var = (ng1) vcVar.d;
                        ArrayList arrayList3 = ng1Var.w;
                        if (i6 >= arrayList3.size() || i7 >= arrayList3.size()) {
                            return true;
                        }
                        if (b6 != b7) {
                            ng1Var.d = true;
                        }
                        arrayList3.add(i7, (a4d) arrayList3.remove(i6));
                        vcVar.j(b6, b7);
                        int size = arrayList3.size();
                        int i8 = size + 3;
                        if (b6 != i8 && b7 != i8) {
                            return true;
                        }
                        vcVar.h(b7, 3);
                        if (b7 == i8) {
                            i8 = size + 2;
                        }
                        vcVar.h(i8, 3);
                        return true;
                    }
                }
                return false;
            case 3:
                if (ci9Var.f != ci9Var2.f) {
                    return false;
                }
                n82 n82Var = ((p82) obj).N;
                int b8 = ci9Var.b();
                int b9 = ci9Var2.b();
                p82 p82Var = (p82) n82Var.e;
                int i9 = p82Var.I0;
                mr8 mr8Var = p82Var.C1;
                int i10 = b8 - i9;
                int i11 = b9 - i9;
                if (i10 < 0 || i11 < 0 || i10 >= (i = p82Var.e0) || i11 >= i) {
                    return true;
                }
                dr8 b10 = mr8Var.b(i10);
                SparseArray sparseArray = mr8Var.a;
                sparseArray.put(i10, mr8Var.b(i11));
                sparseArray.put(i11, b10);
                CharSequence[] charSequenceArr = p82Var.c0;
                CharSequence charSequence = charSequenceArr[i10];
                charSequenceArr[i10] = charSequenceArr[i11];
                charSequenceArr[i11] = charSequence;
                boolean[] zArr = p82Var.d0;
                boolean z = zArr[i10];
                zArr[i10] = zArr[i11];
                zArr[i11] = z;
                n82Var.j(b8, b9);
                return true;
            case 4:
                if (ci9Var.f == ci9Var2.f) {
                    View view2 = ci9Var2.a;
                    if (!(view2 instanceof jg1) || ((jg1) view2).L) {
                        vc vcVar2 = ((nb2) obj).i3;
                        int b11 = ci9Var.b();
                        int b12 = ci9Var2.b();
                        int i12 = b11 - 1;
                        int i13 = b12 - 1;
                        nb2 nb2Var = (nb2) vcVar2.d;
                        ob2 ob2Var = nb2Var.l3;
                        ArrayList arrayList4 = ob2Var.R;
                        if (i12 >= ob2Var.R.size() || i13 >= arrayList4.size()) {
                            return true;
                        }
                        if (b11 != b12) {
                            nb2Var.j3 = true;
                        }
                        arrayList4.set(i12, (a4d) arrayList4.get(i13));
                        arrayList4.set(i13, (a4d) arrayList4.get(i12));
                        vcVar2.j(b11, b12);
                        int size2 = arrayList4.size();
                        if (b11 != size2 && b12 != size2) {
                            return true;
                        }
                        vcVar2.h(b11, 3);
                        vcVar2.h(b12, 3);
                        return true;
                    }
                }
                return false;
            case 5:
                if (ci9Var.f != ci9Var2.f || !u(ci9Var.b()) || !u(ci9Var2.b())) {
                    return false;
                }
                yr8 yr8Var = ((as8) obj).b;
                int b13 = ci9Var.b();
                int b14 = ci9Var2.b();
                as8 as8Var = yr8Var.d;
                int i14 = as8Var.r0;
                int i15 = b13 - i14;
                int i16 = b14 - i14;
                if (i15 < 0 || i16 < 0 || i15 >= (i2 = as8Var.H) || i16 >= i2) {
                    return true;
                }
                CharSequence[] charSequenceArr2 = as8Var.w;
                CharSequence charSequence2 = charSequenceArr2[i15];
                charSequenceArr2[i15] = charSequenceArr2[i16];
                charSequenceArr2[i16] = charSequence2;
                int[] iArr = as8Var.r;
                if (iArr != null) {
                    int i17 = iArr[i15];
                    iArr[i15] = iArr[i16];
                    iArr[i16] = i17;
                }
                boolean[] zArr2 = as8Var.x;
                boolean z2 = zArr2[i15];
                zArr2[i15] = zArr2[i16];
                zArr2[i16] = z2;
                yr8Var.j(b13, b14);
                return true;
            case 6:
                int b15 = ci9Var2.b();
                z5a z5aVar = (z5a) obj;
                ArrayList arrayList5 = z5aVar.e;
                if (b15 >= z5aVar.w && ci9Var2.b() < z5aVar.x) {
                    int b16 = ci9Var.b();
                    int b17 = ci9Var2.b();
                    int i18 = z5aVar.w;
                    int i19 = b16 - i18;
                    int i20 = b17 - i18;
                    arrayList5.indexOf(Integer.valueOf(i19));
                    arrayList5.get(b16 - z5aVar.w);
                    dc7 dc7Var3 = (dc7) arrayList5.get(i19);
                    dc7 dc7Var4 = (dc7) arrayList5.get(i20);
                    arrayList5.set(i19, dc7Var4);
                    arrayList5.set(i20, dc7Var3);
                    bu3 q = bu3.q(z5aVar.d);
                    ArrayList arrayList6 = q.K;
                    int indexOf = arrayList6.indexOf(dc7Var3);
                    int indexOf2 = arrayList6.indexOf(dc7Var4);
                    if (indexOf >= 0 && indexOf2 >= 0) {
                        arrayList6.set(indexOf, dc7Var4);
                        arrayList6.set(indexOf2, dc7Var3);
                    }
                    q.y();
                    z5aVar.c.j(b16, b17);
                }
                return false;
            case 7:
                zra zraVar = (zra) obj;
                ArrayList arrayList7 = zraVar.f;
                nsa nsaVar = zraVar.y;
                if (nsaVar.r1 && recyclerView.getAdapter() != nsaVar.L) {
                    m3a v = v(ci9Var);
                    m3a v2 = v(ci9Var2);
                    if (v != null && v2 != null && v.b && v2.b) {
                        int b18 = ci9Var.b();
                        int b19 = ci9Var2.b();
                        arrayList7.remove(b18);
                        arrayList7.add(b19, v);
                        zraVar.j(b18, b19);
                        zraVar.h = true;
                        return true;
                    }
                }
                return false;
            case 8:
                l8f l8fVar = (l8f) obj;
                f8f f8fVar = l8fVar.j3;
                if (f8fVar.H(ci9Var.b()) < 0 || f8fVar.H(ci9Var.b()) != f8fVar.H(ci9Var2.b())) {
                    return false;
                }
                int b20 = ci9Var.b();
                int b21 = ci9Var2.b();
                ArrayList arrayList8 = f8fVar.H;
                if (f8fVar.Q != null) {
                    int H = f8fVar.H(b20);
                    int H2 = f8fVar.H(b21);
                    if (H >= 0 && H == H2) {
                        boolean J = f8fVar.J(b20);
                        boolean J2 = f8fVar.J(b21);
                        arrayList8.add(b21, (v6f) arrayList8.remove(b20));
                        f8fVar.j(b20, b21);
                        if (f8fVar.J(b21) != J) {
                            f8fVar.h(b21, 3);
                        }
                        if (f8fVar.J(b20) != J2) {
                            f8fVar.h(b20, 3);
                        }
                        if (f8fVar.P && (i3 = f8fVar.O) != H) {
                            f8fVar.F(i3);
                        }
                        f8fVar.P = true;
                        f8fVar.O = H;
                    }
                }
                l8fVar.T1();
                return true;
            default:
                int b22 = ci9Var.b();
                int b23 = ci9Var2.b();
                pjf pjfVar = (pjf) obj;
                ArrayList arrayList9 = pjfVar.h;
                if (!pjfVar.H.l(b22) || !pjfVar.H.l(b23)) {
                    return false;
                }
                Pattern pattern = Utilities.a;
                Object obj2 = arrayList9.get(b22);
                arrayList9.set(b22, arrayList9.get(b23));
                arrayList9.set(b23, obj2);
                pjfVar.y.j(b22, b23);
                ArrayList arrayList10 = new ArrayList();
                int size3 = arrayList9.size();
                while (i4 < size3) {
                    Object obj3 = arrayList9.get(i4);
                    i4++;
                    arrayList10.add(Integer.valueOf(((mjf) obj3).a));
                }
                pjfVar.H.Z(arrayList10);
                return true;
        }
    }

    @Override
    public final void p(RecyclerView recyclerView, ci9 ci9Var, ci9 ci9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 2:
            case 8:
                return;
            default:
                super.p(recyclerView, ci9Var, ci9Var2, i, i2, i3);
                return;
        }
    }

    @Override
    public final void q(ci9 ci9Var, int i) {
        boolean z;
        kqa kqaVar;
        byte b = this.e;
        Boolean bool = null;
        Object obj = this.f;
        switch (b) {
            case 0:
                r30 r30Var = ((j40) obj).q1;
                if (ci9Var != null) {
                    r30Var.j1(false);
                }
                if (i != 0) {
                    r30Var.P0(false);
                    if (ci9Var != null) {
                        ci9Var.a.setPressed(true);
                    }
                }
                if (ci9Var != null) {
                    View view = ci9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view.setTag(2131296421, bool);
                    return;
                }
                return;
            case 1:
                bt0 bt0Var = (bt0) obj;
                us0 us0Var = bt0Var.c;
                if (ci9Var != null) {
                    us0Var.j1(false);
                }
                if (i == 0) {
                    vs0 vs0Var = bt0Var.n;
                    ArrayList arrayList = vs0Var.h;
                    if (vs0Var.e != null && vs0Var.n) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < vs0Var.e.i.size(); i2++) {
                            arrayList2.add(Integer.valueOf(((dc7) vs0Var.e.i.get(i2)).j1()));
                        }
                        if (arrayList.size() != arrayList2.size()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            int i3 = 0;
                            while (true) {
                                if (i3 < arrayList.size()) {
                                    if (arrayList.get(i3) != arrayList2.get(i3)) {
                                        z = true;
                                    } else {
                                        i3++;
                                    }
                                }
                            }
                        }
                        if (z) {
                            vs0Var.e.C(arrayList2, true);
                        }
                        vs0Var.n = false;
                    }
                    us0Var.setItemAnimator(null);
                    return;
                }
                us0Var.P0(false);
                if (ci9Var != null) {
                    ci9Var.a.setPressed(true);
                    return;
                }
                return;
            case 2:
                ng1 ng1Var = (ng1) obj;
                if (i == 0) {
                    ng1Var.t0();
                } else {
                    ng1Var.b.P0(false);
                    ci9Var.a.setPressed(true);
                }
                if (ci9Var != null) {
                    View view2 = ci9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view2.setTag(2131296421, bool);
                    return;
                }
                return;
            case 3:
                p82 p82Var = (p82) obj;
                ome omeVar = p82Var.O;
                if (i != 0) {
                    omeVar.setItemAnimator(p82Var.P);
                    omeVar.P0(false);
                    ci9Var.a.setPressed(true);
                    ane.h(yle.b5, p82Var.c, ci9Var.a);
                    return;
                }
                return;
            case 4:
                nb2 nb2Var = (nb2) obj;
                ob2 ob2Var = nb2Var.l3;
                if (i == 0) {
                    ob2Var.P = false;
                    if (nb2Var.j3) {
                        bxb bxbVar = ob2Var.b0;
                        ArrayList arrayList3 = ob2Var.R;
                        ArrayList arrayList4 = ob2Var.Q;
                        if (bxbVar != null) {
                            nb2Var.j3 = false;
                            ?? tLMethod = new TLMethod();
                            tLMethod.order = new ArrayList<>();
                            ?? tLObject = new TLObject();
                            bxb bxbVar2 = ob2Var.b0;
                            tLObject.channel_id = bxbVar2.id;
                            tLObject.access_hash = bxbVar2.access_hash;
                            tLMethod.channel = tLObject;
                            ArrayList<String> arrayList5 = new ArrayList<>();
                            for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                                if (((a4d) arrayList4.get(i4)).active) {
                                    arrayList5.add(((a4d) arrayList4.get(i4)).username);
                                }
                            }
                            for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                if (((a4d) arrayList3.get(i5)).active) {
                                    arrayList5.add(((a4d) arrayList3.get(i5)).username);
                                }
                            }
                            tLMethod.order = arrayList5;
                            ob2Var.getConnectionsManager().sendRequest(tLMethod, new bg1((byte) 1));
                            ob2Var.b0.usernames.clear();
                            ob2Var.b0.usernames.addAll(arrayList4);
                            ob2Var.b0.usernames.addAll(arrayList3);
                            ob2Var.getMessagesController().f4(ob2Var.b0, true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                ob2Var.P = true;
                nb2Var.P0(false);
                ci9Var.a.setPressed(true);
                return;
            case 5:
                if (i != 0) {
                    ((as8) obj).c.P0(false);
                    ci9Var.a.setPressed(true);
                    return;
                }
                return;
            case 6:
                if (i != 0) {
                    ((z5a) obj).b.P0(false);
                    ci9Var.a.setPressed(true);
                    return;
                }
                return;
            case 7:
                zra zraVar = (zra) obj;
                l8a l8aVar = zraVar.n;
                if (ci9Var != null && (kqaVar = zraVar.s) != null) {
                    kqaVar.j1(false);
                }
                if (i == 0) {
                    nm.r(l8aVar);
                    nm.i3(l8aVar, 300L);
                    return;
                }
                return;
            case 8:
                l8f l8fVar = (l8f) obj;
                if (ci9Var != null) {
                    l8fVar.j1(false);
                }
                if (i == 0) {
                    f8f f8fVar = l8fVar.j3;
                    if (f8fVar.P) {
                        f8fVar.F(f8fVar.O);
                    }
                    if (l8fVar.o3 != null) {
                        l8fVar.P1();
                        l8fVar.o3 = null;
                        return;
                    }
                    return;
                }
                l8fVar.P0(false);
                if (ci9Var != null) {
                    View view3 = ci9Var.a;
                    view3.setPressed(true);
                    if (view3.getBackground() instanceof nq9) {
                        nq9 nq9Var = (nq9) view3.getBackground();
                        if (!nq9Var.c) {
                            nq9Var.c = true;
                            nq9Var.invalidateSelf();
                        }
                    }
                    if (i == 2) {
                        l8fVar.o3 = ci9Var;
                        l8fVar.S1(ci9Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void r(ci9 ci9Var) {
        byte b = this.e;
    }

    public final boolean u(int i) {
        as8 as8Var = (as8) this.f;
        if (!as8Var.M || i - as8Var.r0 >= as8Var.y) {
            return true;
        }
        return false;
    }

    public final m3a v(ci9 ci9Var) {
        int b;
        ArrayList arrayList = ((zra) this.f).f;
        if (ci9Var != null && (b = ci9Var.b()) >= 0 && b < arrayList.size()) {
            return (m3a) arrayList.get(b);
        }
        return null;
    }

    private final void A(ci9 ci9Var) {
    }

    private final void B(ci9 ci9Var) {
    }

    private final void C(ci9 ci9Var) {
    }

    private final void D(ci9 ci9Var) {
    }

    private final void E(ci9 ci9Var) {
    }

    private final void F(ci9 ci9Var) {
    }

    private final void G(ci9 ci9Var) {
    }

    private final void H(ci9 ci9Var) {
    }

    private final void y(ci9 ci9Var) {
    }

    private final void z(ci9 ci9Var) {
    }

    private final void w(RecyclerView recyclerView, ci9 ci9Var, ci9 ci9Var2, int i, int i2, int i3) {
    }

    private final void x(RecyclerView recyclerView, ci9 ci9Var, ci9 ci9Var2, int i, int i2, int i3) {
    }
}
