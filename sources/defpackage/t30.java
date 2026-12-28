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
public final class t30 extends j16 {
    public final byte e;
    public final Object f;

    public t30(Object obj, byte b) {
        this.e = b;
        this.f = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, kg9 kg9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, kg9Var);
                View view = kg9Var.a;
                view.setPressed(false);
                view.setTag(2131296421, null);
                return;
            case 1:
                super.a(recyclerView, kg9Var);
                kg9Var.a.setPressed(false);
                return;
            case 2:
                super.a(recyclerView, kg9Var);
                View view2 = kg9Var.a;
                view2.setPressed(false);
                view2.setTag(2131296421, null);
                return;
            case 3:
                super.a(recyclerView, kg9Var);
                View view3 = kg9Var.a;
                view3.setPressed(false);
                view3.setBackground(null);
                return;
            case 4:
                super.a(recyclerView, kg9Var);
                kg9Var.a.setPressed(false);
                return;
            case 5:
                super.a(recyclerView, kg9Var);
                kg9Var.a.setPressed(false);
                return;
            case 6:
                super.a(recyclerView, kg9Var);
                kg9Var.a.setPressed(false);
                return;
            case 7:
                super.a(recyclerView, kg9Var);
                kg9Var.a.setPressed(false);
                return;
            case 8:
                t4f t4fVar = (t4f) this.f;
                super.a(recyclerView, kg9Var);
                View view4 = kg9Var.a;
                view4.setPressed(false);
                if (view4.getBackground() instanceof uo9) {
                    uo9 uo9Var = (uo9) view4.getBackground();
                    if (uo9Var.c) {
                        uo9Var.c = false;
                        uo9Var.invalidateSelf();
                    }
                }
                if (t4fVar.M1()) {
                    t4fVar.R1(kg9Var);
                    view4.animate().scaleX(0.5f).scaleY(0.5f).setDuration(200L).setInterpolator(h63.h).start();
                    return;
                }
                return;
            default:
                super.a(recyclerView, kg9Var);
                return;
        }
    }

    @Override
    public final int f(RecyclerView recyclerView, kg9 kg9Var) {
        r1a v;
        byte b = this.e;
        int i = 15;
        Object obj = this.f;
        switch (b) {
            case 0:
                if (kg9Var.f != 0) {
                    return 0;
                }
                return j16.m(3, 0);
            case 1:
                bt0 bt0Var = (bt0) obj;
                if (bt0Var.J.L.r1 && bt0Var.n.L(kg9Var.b())) {
                    bt0Var.c.setItemAnimator(bt0Var.e);
                    return j16.m(15, 0);
                }
                return j16.m(0, 0);
            case 2:
                if (kg9Var.f == 4 && ((ig1) kg9Var.a).L) {
                    return j16.m(3, 0);
                }
                return j16.m(0, 0);
            case 3:
                if (kg9Var.f != 5) {
                    return j16.m(0, 0);
                }
                return j16.m(3, 0);
            case 4:
                if (kg9Var.f == 1 && ((ig1) kg9Var.a).L) {
                    return j16.m(3, 0);
                }
                return j16.m(0, 0);
            case 5:
                if (kg9Var.f == 5 && u(kg9Var.b())) {
                    return j16.m(3, 0);
                }
                return j16.m(0, 0);
            case 6:
                e4a e4aVar = (e4a) obj;
                if (kg9Var.b() >= e4aVar.w && kg9Var.b() < e4aVar.x) {
                    return j16.m(3, 0);
                }
                return j16.m(0, 0);
            case 7:
                int m = j16.m(0, 0);
                uqa uqaVar = ((gqa) obj).y;
                if (uqaVar.r1 && recyclerView.getAdapter() != uqaVar.L && (v = v(kg9Var)) != null && v.b) {
                    return j16.m(3, 0);
                }
                return m;
            case 8:
                t4f t4fVar = (t4f) obj;
                if (t4fVar.n3 && t4fVar.j3.H(kg9Var.b()) >= 0) {
                    boolean z = t4fVar.i3.o;
                    boolean z2 = t4fVar.m3;
                    if (!z) {
                        if (!z2) {
                            i = 12;
                        }
                    } else if (!z2) {
                        i = 3;
                    }
                    return j16.m(i, 0);
                }
                return j16.m(0, 0);
            default:
                if (((sff) obj).H.l(kg9Var.b())) {
                    return j16.m(12, 0);
                }
                return j16.m(0, 0);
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
                return !((mb2) obj).l3.u0;
            case 5:
                return true;
            case 6:
                return ((e4a) obj).M.q();
            case 8:
                t4f t4fVar = (t4f) obj;
                if (t4fVar.n3 && t4fVar.p3) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final void n(Canvas canvas, RecyclerView recyclerView, kg9 kg9Var, float f, float f2, int i, boolean z) {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 8:
                t4f t4fVar = (t4f) obj;
                if (i != 2 || z || !t4fVar.M1()) {
                    super.n(canvas, recyclerView, kg9Var, f, f2, i, z);
                    if (i == 2 && z) {
                        t4fVar.Q1(kg9Var);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                super.n(canvas, recyclerView, kg9Var, f, f2, i, z);
                ((sff) obj).invalidate();
                return;
            default:
                super.n(canvas, recyclerView, kg9Var, f, f2, i, z);
                return;
        }
    }

    @Override
    public final boolean o(RecyclerView recyclerView, kg9 kg9Var, kg9 kg9Var2) {
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        byte b = this.e;
        Object obj = this.f;
        int i4 = 0;
        switch (b) {
            case 0:
                int b2 = kg9Var.b();
                int b3 = kg9Var2.b();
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
                if (!vs0Var.L(kg9Var.b()) || !vs0Var.L(kg9Var2.b())) {
                    return false;
                }
                int b4 = kg9Var.b();
                int b5 = kg9Var2.b();
                ArrayList arrayList2 = vs0Var.h;
                qdb qdbVar = vs0Var.e;
                if (qdbVar == null || b4 < 0 || b4 >= qdbVar.i.size() || b5 < 0 || b5 >= vs0Var.e.i.size()) {
                    return true;
                }
                if (vs8.B(vs0Var.e)) {
                    arrayList = new ArrayList();
                    for (int i5 = 0; i5 < vs0Var.e.i.size(); i5++) {
                        arrayList.add(Integer.valueOf(((xa7) vs0Var.e.i.get(i5)).j1()));
                    }
                } else {
                    arrayList = new ArrayList(vs0Var.e.g);
                }
                if (!vs0Var.n) {
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    vs0Var.n = true;
                }
                xa7 xa7Var = (xa7) vs0Var.e.i.get(b4);
                xa7 xa7Var2 = (xa7) vs0Var.e.i.get(b5);
                arrayList.remove(Integer.valueOf(xa7Var.j1()));
                arrayList.add(Utilities.j(b5, arrayList.size(), 0), Integer.valueOf(xa7Var.j1()));
                vs0Var.e.C(arrayList, false);
                vs0Var.j(b4, b5);
                return true;
            case 2:
                if (kg9Var.f == kg9Var2.f) {
                    View view = kg9Var2.a;
                    if (!(view instanceof ig1) || ((ig1) view).L) {
                        vc vcVar = ((mg1) obj).c;
                        int b6 = kg9Var.b();
                        int b7 = kg9Var2.b();
                        int i6 = b6 - 4;
                        int i7 = b7 - 4;
                        mg1 mg1Var = (mg1) vcVar.d;
                        ArrayList arrayList3 = mg1Var.w;
                        if (i6 >= arrayList3.size() || i7 >= arrayList3.size()) {
                            return true;
                        }
                        if (b6 != b7) {
                            mg1Var.d = true;
                        }
                        arrayList3.add(i7, (g1d) arrayList3.remove(i6));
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
                if (kg9Var.f != kg9Var2.f) {
                    return false;
                }
                m82 m82Var = ((o82) obj).N;
                int b8 = kg9Var.b();
                int b9 = kg9Var2.b();
                o82 o82Var = (o82) m82Var.e;
                int i9 = o82Var.I0;
                up8 up8Var = o82Var.C1;
                int i10 = b8 - i9;
                int i11 = b9 - i9;
                if (i10 < 0 || i11 < 0 || i10 >= (i = o82Var.e0) || i11 >= i) {
                    return true;
                }
                lp8 b10 = up8Var.b(i10);
                SparseArray sparseArray = up8Var.a;
                sparseArray.put(i10, up8Var.b(i11));
                sparseArray.put(i11, b10);
                CharSequence[] charSequenceArr = o82Var.c0;
                CharSequence charSequence = charSequenceArr[i10];
                charSequenceArr[i10] = charSequenceArr[i11];
                charSequenceArr[i11] = charSequence;
                boolean[] zArr = o82Var.d0;
                boolean z = zArr[i10];
                zArr[i10] = zArr[i11];
                zArr[i11] = z;
                m82Var.j(b8, b9);
                return true;
            case 4:
                if (kg9Var.f == kg9Var2.f) {
                    View view2 = kg9Var2.a;
                    if (!(view2 instanceof ig1) || ((ig1) view2).L) {
                        vc vcVar2 = ((mb2) obj).i3;
                        int b11 = kg9Var.b();
                        int b12 = kg9Var2.b();
                        int i12 = b11 - 1;
                        int i13 = b12 - 1;
                        mb2 mb2Var = (mb2) vcVar2.d;
                        nb2 nb2Var = mb2Var.l3;
                        ArrayList arrayList4 = nb2Var.R;
                        if (i12 >= nb2Var.R.size() || i13 >= arrayList4.size()) {
                            return true;
                        }
                        if (b11 != b12) {
                            mb2Var.j3 = true;
                        }
                        arrayList4.set(i12, (g1d) arrayList4.get(i13));
                        arrayList4.set(i13, (g1d) arrayList4.get(i12));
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
                if (kg9Var.f != kg9Var2.f || !u(kg9Var.b()) || !u(kg9Var2.b())) {
                    return false;
                }
                gq8 gq8Var = ((iq8) obj).b;
                int b13 = kg9Var.b();
                int b14 = kg9Var2.b();
                iq8 iq8Var = gq8Var.d;
                int i14 = iq8Var.r0;
                int i15 = b13 - i14;
                int i16 = b14 - i14;
                if (i15 < 0 || i16 < 0 || i15 >= (i2 = iq8Var.H) || i16 >= i2) {
                    return true;
                }
                CharSequence[] charSequenceArr2 = iq8Var.w;
                CharSequence charSequence2 = charSequenceArr2[i15];
                charSequenceArr2[i15] = charSequenceArr2[i16];
                charSequenceArr2[i16] = charSequence2;
                int[] iArr = iq8Var.r;
                if (iArr != null) {
                    int i17 = iArr[i15];
                    iArr[i15] = iArr[i16];
                    iArr[i16] = i17;
                }
                boolean[] zArr2 = iq8Var.x;
                boolean z2 = zArr2[i15];
                zArr2[i15] = zArr2[i16];
                zArr2[i16] = z2;
                gq8Var.j(b13, b14);
                return true;
            case 6:
                int b15 = kg9Var2.b();
                e4a e4aVar = (e4a) obj;
                ArrayList arrayList5 = e4aVar.e;
                if (b15 >= e4aVar.w && kg9Var2.b() < e4aVar.x) {
                    int b16 = kg9Var.b();
                    int b17 = kg9Var2.b();
                    int i18 = e4aVar.w;
                    int i19 = b16 - i18;
                    int i20 = b17 - i18;
                    arrayList5.indexOf(Integer.valueOf(i19));
                    arrayList5.get(b16 - e4aVar.w);
                    xa7 xa7Var3 = (xa7) arrayList5.get(i19);
                    xa7 xa7Var4 = (xa7) arrayList5.get(i20);
                    arrayList5.set(i19, xa7Var4);
                    arrayList5.set(i20, xa7Var3);
                    au3 q = au3.q(e4aVar.d);
                    ArrayList arrayList6 = q.K;
                    int indexOf = arrayList6.indexOf(xa7Var3);
                    int indexOf2 = arrayList6.indexOf(xa7Var4);
                    if (indexOf >= 0 && indexOf2 >= 0) {
                        arrayList6.set(indexOf, xa7Var4);
                        arrayList6.set(indexOf2, xa7Var3);
                    }
                    q.y();
                    e4aVar.c.j(b16, b17);
                }
                return false;
            case 7:
                gqa gqaVar = (gqa) obj;
                ArrayList arrayList7 = gqaVar.f;
                uqa uqaVar = gqaVar.y;
                if (uqaVar.r1 && recyclerView.getAdapter() != uqaVar.L) {
                    r1a v = v(kg9Var);
                    r1a v2 = v(kg9Var2);
                    if (v != null && v2 != null && v.b && v2.b) {
                        int b18 = kg9Var.b();
                        int b19 = kg9Var2.b();
                        arrayList7.remove(b18);
                        arrayList7.add(b19, v);
                        gqaVar.j(b18, b19);
                        gqaVar.h = true;
                        return true;
                    }
                }
                return false;
            case 8:
                t4f t4fVar = (t4f) obj;
                o4f o4fVar = t4fVar.j3;
                if (o4fVar.H(kg9Var.b()) < 0 || o4fVar.H(kg9Var.b()) != o4fVar.H(kg9Var2.b())) {
                    return false;
                }
                int b20 = kg9Var.b();
                int b21 = kg9Var2.b();
                ArrayList arrayList8 = o4fVar.H;
                if (o4fVar.Q != null) {
                    int H = o4fVar.H(b20);
                    int H2 = o4fVar.H(b21);
                    if (H >= 0 && H == H2) {
                        boolean J = o4fVar.J(b20);
                        boolean J2 = o4fVar.J(b21);
                        arrayList8.add(b21, (d3f) arrayList8.remove(b20));
                        o4fVar.j(b20, b21);
                        if (o4fVar.J(b21) != J) {
                            o4fVar.h(b21, 3);
                        }
                        if (o4fVar.J(b20) != J2) {
                            o4fVar.h(b20, 3);
                        }
                        if (o4fVar.P && (i3 = o4fVar.O) != H) {
                            o4fVar.F(i3);
                        }
                        o4fVar.P = true;
                        o4fVar.O = H;
                    }
                }
                t4fVar.T1();
                return true;
            default:
                int b22 = kg9Var.b();
                int b23 = kg9Var2.b();
                sff sffVar = (sff) obj;
                ArrayList arrayList9 = sffVar.h;
                if (!sffVar.H.l(b22) || !sffVar.H.l(b23)) {
                    return false;
                }
                Pattern pattern = Utilities.a;
                Object obj2 = arrayList9.get(b22);
                arrayList9.set(b22, arrayList9.get(b23));
                arrayList9.set(b23, obj2);
                sffVar.y.j(b22, b23);
                ArrayList arrayList10 = new ArrayList();
                int size3 = arrayList9.size();
                while (i4 < size3) {
                    Object obj3 = arrayList9.get(i4);
                    i4++;
                    arrayList10.add(Integer.valueOf(((pff) obj3).a));
                }
                sffVar.H.W(arrayList10);
                return true;
        }
    }

    @Override
    public final void p(RecyclerView recyclerView, kg9 kg9Var, kg9 kg9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 2:
            case 8:
                return;
            default:
                super.p(recyclerView, kg9Var, kg9Var2, i, i2, i3);
                return;
        }
    }

    @Override
    public final void q(kg9 kg9Var, int i) {
        boolean z;
        roa roaVar;
        byte b = this.e;
        Boolean bool = null;
        Object obj = this.f;
        switch (b) {
            case 0:
                r30 r30Var = ((j40) obj).q1;
                if (kg9Var != null) {
                    r30Var.j1(false);
                }
                if (i != 0) {
                    r30Var.P0(false);
                    if (kg9Var != null) {
                        kg9Var.a.setPressed(true);
                    }
                }
                if (kg9Var != null) {
                    View view = kg9Var.a;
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
                if (kg9Var != null) {
                    us0Var.j1(false);
                }
                if (i == 0) {
                    vs0 vs0Var = bt0Var.n;
                    ArrayList arrayList = vs0Var.h;
                    if (vs0Var.e != null && vs0Var.n) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < vs0Var.e.i.size(); i2++) {
                            arrayList2.add(Integer.valueOf(((xa7) vs0Var.e.i.get(i2)).j1()));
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
                if (kg9Var != null) {
                    kg9Var.a.setPressed(true);
                    return;
                }
                return;
            case 2:
                mg1 mg1Var = (mg1) obj;
                if (i == 0) {
                    mg1Var.t0();
                } else {
                    mg1Var.b.P0(false);
                    kg9Var.a.setPressed(true);
                }
                if (kg9Var != null) {
                    View view2 = kg9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view2.setTag(2131296421, bool);
                    return;
                }
                return;
            case 3:
                o82 o82Var = (o82) obj;
                qje qjeVar = o82Var.O;
                if (i != 0) {
                    qjeVar.setItemAnimator(o82Var.P);
                    qjeVar.P0(false);
                    kg9Var.a.setPressed(true);
                    cke.h(aje.b5, o82Var.c, kg9Var.a);
                    return;
                }
                return;
            case 4:
                mb2 mb2Var = (mb2) obj;
                nb2 nb2Var = mb2Var.l3;
                if (i == 0) {
                    nb2Var.P = false;
                    if (mb2Var.j3) {
                        tub tubVar = nb2Var.b0;
                        ArrayList arrayList3 = nb2Var.R;
                        ArrayList arrayList4 = nb2Var.Q;
                        if (tubVar != null) {
                            mb2Var.j3 = false;
                            ?? tLMethod = new TLMethod();
                            tLMethod.order = new ArrayList<>();
                            ?? tLObject = new TLObject();
                            tub tubVar2 = nb2Var.b0;
                            tLObject.channel_id = tubVar2.id;
                            tLObject.access_hash = tubVar2.access_hash;
                            tLMethod.channel = tLObject;
                            ArrayList<String> arrayList5 = new ArrayList<>();
                            for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                                if (((g1d) arrayList4.get(i4)).active) {
                                    arrayList5.add(((g1d) arrayList4.get(i4)).username);
                                }
                            }
                            for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                if (((g1d) arrayList3.get(i5)).active) {
                                    arrayList5.add(((g1d) arrayList3.get(i5)).username);
                                }
                            }
                            tLMethod.order = arrayList5;
                            nb2Var.getConnectionsManager().sendRequest(tLMethod, new ag1((byte) 1));
                            nb2Var.b0.usernames.clear();
                            nb2Var.b0.usernames.addAll(arrayList4);
                            nb2Var.b0.usernames.addAll(arrayList3);
                            nb2Var.getMessagesController().h4(nb2Var.b0, true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                nb2Var.P = true;
                mb2Var.P0(false);
                kg9Var.a.setPressed(true);
                return;
            case 5:
                if (i != 0) {
                    ((iq8) obj).c.P0(false);
                    kg9Var.a.setPressed(true);
                    return;
                }
                return;
            case 6:
                if (i != 0) {
                    ((e4a) obj).b.P0(false);
                    kg9Var.a.setPressed(true);
                    return;
                }
                return;
            case 7:
                gqa gqaVar = (gqa) obj;
                i7a i7aVar = gqaVar.n;
                if (kg9Var != null && (roaVar = gqaVar.s) != null) {
                    roaVar.j1(false);
                }
                if (i == 0) {
                    nm.r(i7aVar);
                    nm.i3(i7aVar, 300L);
                    return;
                }
                return;
            case 8:
                t4f t4fVar = (t4f) obj;
                if (kg9Var != null) {
                    t4fVar.j1(false);
                }
                if (i == 0) {
                    o4f o4fVar = t4fVar.j3;
                    if (o4fVar.P) {
                        o4fVar.F(o4fVar.O);
                    }
                    if (t4fVar.o3 != null) {
                        t4fVar.P1();
                        t4fVar.o3 = null;
                        return;
                    }
                    return;
                }
                t4fVar.P0(false);
                if (kg9Var != null) {
                    View view3 = kg9Var.a;
                    view3.setPressed(true);
                    if (view3.getBackground() instanceof uo9) {
                        uo9 uo9Var = (uo9) view3.getBackground();
                        if (!uo9Var.c) {
                            uo9Var.c = true;
                            uo9Var.invalidateSelf();
                        }
                    }
                    if (i == 2) {
                        t4fVar.o3 = kg9Var;
                        t4fVar.S1(kg9Var);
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
    public final void r(kg9 kg9Var) {
        byte b = this.e;
    }

    public final boolean u(int i) {
        iq8 iq8Var = (iq8) this.f;
        if (!iq8Var.M || i - iq8Var.r0 >= iq8Var.y) {
            return true;
        }
        return false;
    }

    public final r1a v(kg9 kg9Var) {
        int b;
        ArrayList arrayList = ((gqa) this.f).f;
        if (kg9Var != null && (b = kg9Var.b()) >= 0 && b < arrayList.size()) {
            return (r1a) arrayList.get(b);
        }
        return null;
    }

    private final void A(kg9 kg9Var) {
    }

    private final void B(kg9 kg9Var) {
    }

    private final void C(kg9 kg9Var) {
    }

    private final void D(kg9 kg9Var) {
    }

    private final void E(kg9 kg9Var) {
    }

    private final void F(kg9 kg9Var) {
    }

    private final void G(kg9 kg9Var) {
    }

    private final void H(kg9 kg9Var) {
    }

    private final void y(kg9 kg9Var) {
    }

    private final void z(kg9 kg9Var) {
    }

    private final void w(RecyclerView recyclerView, kg9 kg9Var, kg9 kg9Var2, int i, int i2, int i3) {
    }

    private final void x(RecyclerView recyclerView, kg9 kg9Var, kg9 kg9Var2, int i, int i2, int i3) {
    }
}
