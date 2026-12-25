package defpackage;

import android.graphics.Canvas;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_reorderUsernames;
public final class k40 extends g76 {
    public final byte e;
    public final Object f;

    public k40(Object obj, byte b) {
        this.e = b;
        this.f = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, vo9 vo9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, vo9Var);
                View view = vo9Var.a;
                view.setPressed(false);
                view.setTag(2131296421, null);
                return;
            case 1:
                super.a(recyclerView, vo9Var);
                vo9Var.a.setPressed(false);
                return;
            case 2:
                super.a(recyclerView, vo9Var);
                View view2 = vo9Var.a;
                view2.setPressed(false);
                view2.setTag(2131296421, null);
                return;
            case 3:
                super.a(recyclerView, vo9Var);
                View view3 = vo9Var.a;
                view3.setPressed(false);
                view3.setBackground(null);
                return;
            case 4:
                super.a(recyclerView, vo9Var);
                vo9Var.a.setPressed(false);
                return;
            case 5:
                super.a(recyclerView, vo9Var);
                vo9Var.a.setPressed(false);
                return;
            case 6:
                super.a(recyclerView, vo9Var);
                vo9Var.a.setPressed(false);
                return;
            case 7:
                super.a(recyclerView, vo9Var);
                vo9Var.a.setPressed(false);
                return;
            case 8:
                ptc ptcVar = (ptc) this.f;
                super.a(recyclerView, vo9Var);
                View view4 = vo9Var.a;
                view4.setPressed(false);
                if (view4.getBackground() instanceof hx9) {
                    hx9 hx9Var = (hx9) view4.getBackground();
                    if (hx9Var.c) {
                        hx9Var.c = false;
                        hx9Var.invalidateSelf();
                    }
                }
                if (ptcVar.M1()) {
                    ptcVar.R1(vo9Var);
                    view4.animate().scaleX(0.5f).scaleY(0.5f).setDuration(200L).setInterpolator(k93.h).start();
                    return;
                }
                return;
            default:
                super.a(recyclerView, vo9Var);
                return;
        }
    }

    @Override
    public final int f(RecyclerView recyclerView, vo9 vo9Var) {
        paa v;
        byte b = this.e;
        int i = 15;
        Object obj = this.f;
        switch (b) {
            case 0:
                if (vo9Var.f != 0) {
                    return 0;
                }
                return g76.m(3, 0);
            case 1:
                cu0 cu0Var = (cu0) obj;
                if (cu0Var.J.L.r1 && cu0Var.n.L(vo9Var.b())) {
                    cu0Var.c.setItemAnimator(cu0Var.e);
                    return g76.m(15, 0);
                }
                return g76.m(0, 0);
            case 2:
                if (vo9Var.f == 4 && ((uh1) vo9Var.a).L) {
                    return g76.m(3, 0);
                }
                return g76.m(0, 0);
            case 3:
                if (vo9Var.f != 5) {
                    return g76.m(0, 0);
                }
                return g76.m(3, 0);
            case 4:
                if (vo9Var.f == 1 && ((uh1) vo9Var.a).L) {
                    return g76.m(3, 0);
                }
                return g76.m(0, 0);
            case 5:
                if (vo9Var.f == 5 && u(vo9Var.b())) {
                    return g76.m(3, 0);
                }
                return g76.m(0, 0);
            case 6:
                gda gdaVar = (gda) obj;
                if (vo9Var.b() >= gdaVar.w && vo9Var.b() < gdaVar.x) {
                    return g76.m(3, 0);
                }
                return g76.m(0, 0);
            case 7:
                int m = g76.m(0, 0);
                a1b a1bVar = ((l0b) obj).y;
                if (a1bVar.r1 && recyclerView.getAdapter() != a1bVar.L && (v = v(vo9Var)) != null && v.b) {
                    return g76.m(3, 0);
                }
                return m;
            case 8:
                ptc ptcVar = (ptc) obj;
                if (ptcVar.n3 && ptcVar.j3.H(vo9Var.b()) >= 0) {
                    boolean z = ptcVar.i3.o;
                    boolean z2 = ptcVar.m3;
                    if (!z) {
                        if (!z2) {
                            i = 12;
                        }
                    } else if (!z2) {
                        i = 3;
                    }
                    return g76.m(i, 0);
                }
                return g76.m(0, 0);
            default:
                if (((n4d) obj).H.j(vo9Var.b())) {
                    return g76.m(12, 0);
                }
                return g76.m(0, 0);
        }
    }

    @Override
    public final boolean l() {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 1:
                return ((cu0) obj).J.L.r1;
            case 2:
            case 3:
            case 7:
            default:
                return super.l();
            case 4:
                return !((wd2) obj).l3.u0;
            case 5:
                return true;
            case 6:
                return ((gda) obj).M.r();
            case 8:
                ptc ptcVar = (ptc) obj;
                if (ptcVar.n3 && ptcVar.p3) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final void n(Canvas canvas, RecyclerView recyclerView, vo9 vo9Var, float f, float f2, int i, boolean z) {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 8:
                ptc ptcVar = (ptc) obj;
                if (i != 2 || z || !ptcVar.M1()) {
                    super.n(canvas, recyclerView, vo9Var, f, f2, i, z);
                    if (i == 2 && z) {
                        ptcVar.Q1(vo9Var);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                super.n(canvas, recyclerView, vo9Var, f, f2, i, z);
                ((n4d) obj).invalidate();
                return;
            default:
                super.n(canvas, recyclerView, vo9Var, f, f2, i, z);
                return;
        }
    }

    @Override
    public final boolean o(RecyclerView recyclerView, vo9 vo9Var, vo9 vo9Var2) {
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        byte b = this.e;
        Object obj = this.f;
        int i4 = 0;
        switch (b) {
            case 0:
                int b2 = vo9Var.b();
                int b3 = vo9Var2.b();
                a50 a50Var = (a50) obj;
                if (a50Var.n2) {
                    if (b2 <= 0 || b3 <= 0) {
                        return false;
                    }
                    a50Var.o2.c(b2 - 1, b3 - 1);
                } else {
                    a50Var.o2.c(b2, b3);
                }
                a50Var.p2.clear();
                a50Var.p2.addAll(a50Var.o2.c);
                a50Var.s1.j(b2, b3);
                return true;
            case 1:
                xt0 xt0Var = ((cu0) obj).n;
                if (!xt0Var.L(vo9Var.b()) || !xt0Var.L(vo9Var2.b())) {
                    return false;
                }
                int b4 = vo9Var.b();
                int b5 = vo9Var2.b();
                ArrayList arrayList2 = xt0Var.h;
                hob hobVar = xt0Var.e;
                if (hobVar == null || b4 < 0 || b4 >= hobVar.i.size() || b5 < 0 || b5 >= xt0Var.e.i.size()) {
                    return true;
                }
                if (k09.B(xt0Var.e)) {
                    arrayList = new ArrayList();
                    for (int i5 = 0; i5 < xt0Var.e.i.size(); i5++) {
                        arrayList.add(Integer.valueOf(((qh7) xt0Var.e.i.get(i5)).i1()));
                    }
                } else {
                    arrayList = new ArrayList(xt0Var.e.g);
                }
                if (!xt0Var.n) {
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    xt0Var.n = true;
                }
                qh7 qh7Var = (qh7) xt0Var.e.i.get(b4);
                qh7 qh7Var2 = (qh7) xt0Var.e.i.get(b5);
                arrayList.remove(Integer.valueOf(qh7Var.i1()));
                arrayList.add(Utilities.j(b5, arrayList.size(), 0), Integer.valueOf(qh7Var.i1()));
                xt0Var.e.C(arrayList, false);
                xt0Var.j(b4, b5);
                return true;
            case 2:
                if (vo9Var.f == vo9Var2.f) {
                    View view = vo9Var2.a;
                    if (!(view instanceof uh1) || ((uh1) view).L) {
                        rh1 rh1Var = ((yh1) obj).c;
                        int b6 = vo9Var.b();
                        int b7 = vo9Var2.b();
                        int i6 = b6 - 4;
                        int i7 = b7 - 4;
                        yh1 yh1Var = rh1Var.c;
                        ArrayList arrayList3 = yh1Var.w;
                        if (i6 >= arrayList3.size() || i7 >= arrayList3.size()) {
                            return true;
                        }
                        if (b6 != b7) {
                            yh1Var.d = true;
                        }
                        arrayList3.add(i7, (TLRPC.TL_username) arrayList3.remove(i6));
                        rh1Var.j(b6, b7);
                        int size = arrayList3.size();
                        int i8 = size + 3;
                        if (b6 != i8 && b7 != i8) {
                            return true;
                        }
                        rh1Var.h(b7, 3);
                        if (b7 == i8) {
                            i8 = size + 2;
                        }
                        rh1Var.h(i8, 3);
                        return true;
                    }
                }
                return false;
            case 3:
                if (vo9Var.f != vo9Var2.f) {
                    return false;
                }
                ra2 ra2Var = ((ta2) obj).N;
                int b8 = vo9Var.b();
                int b9 = vo9Var2.b();
                ta2 ta2Var = (ta2) ra2Var.e;
                int i9 = ta2Var.I0;
                jx8 jx8Var = ta2Var.C1;
                int i10 = b8 - i9;
                int i11 = b9 - i9;
                if (i10 < 0 || i11 < 0 || i10 >= (i = ta2Var.e0) || i11 >= i) {
                    return true;
                }
                ax8 b10 = jx8Var.b(i10);
                SparseArray sparseArray = jx8Var.a;
                sparseArray.put(i10, jx8Var.b(i11));
                sparseArray.put(i11, b10);
                CharSequence[] charSequenceArr = ta2Var.c0;
                CharSequence charSequence = charSequenceArr[i10];
                charSequenceArr[i10] = charSequenceArr[i11];
                charSequenceArr[i11] = charSequence;
                boolean[] zArr = ta2Var.d0;
                boolean z = zArr[i10];
                zArr[i10] = zArr[i11];
                zArr[i11] = z;
                ra2Var.j(b8, b9);
                return true;
            case 4:
                if (vo9Var.f == vo9Var2.f) {
                    View view2 = vo9Var2.a;
                    if (!(view2 instanceof uh1) || ((uh1) view2).L) {
                        vd2 vd2Var = ((wd2) obj).i3;
                        int b11 = vo9Var.b();
                        int b12 = vo9Var2.b();
                        int i12 = b11 - 1;
                        int i13 = b12 - 1;
                        wd2 wd2Var = vd2Var.c;
                        xd2 xd2Var = wd2Var.l3;
                        ArrayList arrayList4 = xd2Var.R;
                        if (i12 >= xd2Var.R.size() || i13 >= arrayList4.size()) {
                            return true;
                        }
                        if (b11 != b12) {
                            wd2Var.j3 = true;
                        }
                        arrayList4.set(i12, (TLRPC.TL_username) arrayList4.get(i13));
                        arrayList4.set(i13, (TLRPC.TL_username) arrayList4.get(i12));
                        vd2Var.j(b11, b12);
                        int size2 = arrayList4.size();
                        if (b11 != size2 && b12 != size2) {
                            return true;
                        }
                        vd2Var.h(b11, 3);
                        vd2Var.h(b12, 3);
                        return true;
                    }
                }
                return false;
            case 5:
                if (vo9Var.f != vo9Var2.f || !u(vo9Var.b()) || !u(vo9Var2.b())) {
                    return false;
                }
                vx8 vx8Var = ((xx8) obj).b;
                int b13 = vo9Var.b();
                int b14 = vo9Var2.b();
                xx8 xx8Var = vx8Var.d;
                int i14 = xx8Var.r0;
                int i15 = b13 - i14;
                int i16 = b14 - i14;
                if (i15 < 0 || i16 < 0 || i15 >= (i2 = xx8Var.H) || i16 >= i2) {
                    return true;
                }
                CharSequence[] charSequenceArr2 = xx8Var.w;
                CharSequence charSequence2 = charSequenceArr2[i15];
                charSequenceArr2[i15] = charSequenceArr2[i16];
                charSequenceArr2[i16] = charSequence2;
                int[] iArr = xx8Var.r;
                if (iArr != null) {
                    int i17 = iArr[i15];
                    iArr[i15] = iArr[i16];
                    iArr[i16] = i17;
                }
                boolean[] zArr2 = xx8Var.x;
                boolean z2 = zArr2[i15];
                zArr2[i15] = zArr2[i16];
                zArr2[i16] = z2;
                vx8Var.j(b13, b14);
                return true;
            case 6:
                int b15 = vo9Var2.b();
                gda gdaVar = (gda) obj;
                ArrayList arrayList5 = gdaVar.e;
                if (b15 >= gdaVar.w && vo9Var2.b() < gdaVar.x) {
                    int b16 = vo9Var.b();
                    int b17 = vo9Var2.b();
                    int i18 = gdaVar.w;
                    int i19 = b16 - i18;
                    int i20 = b17 - i18;
                    arrayList5.indexOf(Integer.valueOf(i19));
                    arrayList5.get(b16 - gdaVar.w);
                    qh7 qh7Var3 = (qh7) arrayList5.get(i19);
                    qh7 qh7Var4 = (qh7) arrayList5.get(i20);
                    arrayList5.set(i19, qh7Var4);
                    arrayList5.set(i20, qh7Var3);
                    gx3 q = gx3.q(gdaVar.d);
                    ArrayList arrayList6 = q.K;
                    int indexOf = arrayList6.indexOf(qh7Var3);
                    int indexOf2 = arrayList6.indexOf(qh7Var4);
                    if (indexOf >= 0 && indexOf2 >= 0) {
                        arrayList6.set(indexOf, qh7Var4);
                        arrayList6.set(indexOf2, qh7Var3);
                    }
                    q.y();
                    gdaVar.c.j(b16, b17);
                }
                return false;
            case 7:
                l0b l0bVar = (l0b) obj;
                ArrayList arrayList7 = l0bVar.f;
                a1b a1bVar = l0bVar.y;
                if (a1bVar.r1 && recyclerView.getAdapter() != a1bVar.L) {
                    paa v = v(vo9Var);
                    paa v2 = v(vo9Var2);
                    if (v != null && v2 != null && v.b && v2.b) {
                        int b18 = vo9Var.b();
                        int b19 = vo9Var2.b();
                        arrayList7.remove(b18);
                        arrayList7.add(b19, v);
                        l0bVar.j(b18, b19);
                        l0bVar.h = true;
                        return true;
                    }
                }
                return false;
            case 8:
                ptc ptcVar = (ptc) obj;
                jtc jtcVar = ptcVar.j3;
                if (jtcVar.H(vo9Var.b()) < 0 || jtcVar.H(vo9Var.b()) != jtcVar.H(vo9Var2.b())) {
                    return false;
                }
                int b20 = vo9Var.b();
                int b21 = vo9Var2.b();
                ArrayList arrayList8 = jtcVar.H;
                if (jtcVar.Q != null) {
                    int H = jtcVar.H(b20);
                    int H2 = jtcVar.H(b21);
                    if (H >= 0 && H == H2) {
                        boolean J = jtcVar.J(b20);
                        boolean J2 = jtcVar.J(b21);
                        arrayList8.add(b21, (yrc) arrayList8.remove(b20));
                        jtcVar.j(b20, b21);
                        if (jtcVar.J(b21) != J) {
                            jtcVar.h(b21, 3);
                        }
                        if (jtcVar.J(b20) != J2) {
                            jtcVar.h(b20, 3);
                        }
                        if (jtcVar.P && (i3 = jtcVar.O) != H) {
                            jtcVar.F(i3);
                        }
                        jtcVar.P = true;
                        jtcVar.O = H;
                    }
                }
                ptcVar.T1();
                return true;
            default:
                int b22 = vo9Var.b();
                int b23 = vo9Var2.b();
                n4d n4dVar = (n4d) obj;
                ArrayList arrayList9 = n4dVar.h;
                if (!n4dVar.H.j(b22) || !n4dVar.H.j(b23)) {
                    return false;
                }
                Pattern pattern = Utilities.a;
                Object obj2 = arrayList9.get(b22);
                arrayList9.set(b22, arrayList9.get(b23));
                arrayList9.set(b23, obj2);
                n4dVar.y.j(b22, b23);
                ArrayList arrayList10 = new ArrayList();
                int size3 = arrayList9.size();
                while (i4 < size3) {
                    Object obj3 = arrayList9.get(i4);
                    i4++;
                    arrayList10.add(Integer.valueOf(((k4d) obj3).a));
                }
                n4dVar.H.x(arrayList10);
                return true;
        }
    }

    @Override
    public final void p(RecyclerView recyclerView, vo9 vo9Var, vo9 vo9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 2:
            case 8:
                return;
            default:
                super.p(recyclerView, vo9Var, vo9Var2, i, i2, i3);
                return;
        }
    }

    @Override
    public final void q(vo9 vo9Var, int i) {
        boolean z;
        kya kyaVar;
        byte b = this.e;
        Boolean bool = null;
        Object obj = this.f;
        switch (b) {
            case 0:
                i40 i40Var = ((a50) obj).q1;
                if (vo9Var != null) {
                    i40Var.j1(false);
                }
                if (i != 0) {
                    i40Var.P0(false);
                    if (vo9Var != null) {
                        vo9Var.a.setPressed(true);
                    }
                }
                if (vo9Var != null) {
                    View view = vo9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view.setTag(2131296421, bool);
                    return;
                }
                return;
            case 1:
                cu0 cu0Var = (cu0) obj;
                wt0 wt0Var = cu0Var.c;
                if (vo9Var != null) {
                    wt0Var.j1(false);
                }
                if (i == 0) {
                    xt0 xt0Var = cu0Var.n;
                    ArrayList arrayList = xt0Var.h;
                    if (xt0Var.e != null && xt0Var.n) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < xt0Var.e.i.size(); i2++) {
                            arrayList2.add(Integer.valueOf(((qh7) xt0Var.e.i.get(i2)).i1()));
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
                            xt0Var.e.C(arrayList2, true);
                        }
                        xt0Var.n = false;
                    }
                    wt0Var.setItemAnimator(null);
                    return;
                }
                wt0Var.P0(false);
                if (vo9Var != null) {
                    vo9Var.a.setPressed(true);
                    return;
                }
                return;
            case 2:
                yh1 yh1Var = (yh1) obj;
                if (i == 0) {
                    yh1Var.s0();
                } else {
                    yh1Var.b.P0(false);
                    vo9Var.a.setPressed(true);
                }
                if (vo9Var != null) {
                    View view2 = vo9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view2.setTag(2131296421, bool);
                    return;
                }
                return;
            case 3:
                ta2 ta2Var = (ta2) obj;
                t7c t7cVar = ta2Var.O;
                if (i != 0) {
                    t7cVar.setItemAnimator(ta2Var.P);
                    t7cVar.P0(false);
                    vo9Var.a.setPressed(true);
                    f8c.h(d7c.b5, ta2Var.c, vo9Var.a);
                    return;
                }
                return;
            case 4:
                wd2 wd2Var = (wd2) obj;
                xd2 xd2Var = wd2Var.l3;
                if (i == 0) {
                    xd2Var.P = false;
                    if (wd2Var.j3) {
                        TLRPC.Chat chat = xd2Var.b0;
                        ArrayList arrayList3 = xd2Var.R;
                        ArrayList arrayList4 = xd2Var.Q;
                        if (chat != null) {
                            wd2Var.j3 = false;
                            TLMethod_channels_reorderUsernames tLMethod_channels_reorderUsernames = new TLMethod_channels_reorderUsernames();
                            TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                            TLRPC.Chat chat2 = xd2Var.b0;
                            tL_inputChannel.channel_id = chat2.id;
                            tL_inputChannel.access_hash = chat2.access_hash;
                            tLMethod_channels_reorderUsernames.channel = tL_inputChannel;
                            ArrayList<String> arrayList5 = new ArrayList<>();
                            for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                                if (((TLRPC.TL_username) arrayList4.get(i4)).active) {
                                    arrayList5.add(((TLRPC.TL_username) arrayList4.get(i4)).username);
                                }
                            }
                            for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                if (((TLRPC.TL_username) arrayList3.get(i5)).active) {
                                    arrayList5.add(((TLRPC.TL_username) arrayList3.get(i5)).username);
                                }
                            }
                            tLMethod_channels_reorderUsernames.order = arrayList5;
                            xd2Var.getConnectionsManager().sendRequest(tLMethod_channels_reorderUsernames, new jj2((byte) 0));
                            xd2Var.b0.usernames.clear();
                            xd2Var.b0.usernames.addAll(arrayList4);
                            xd2Var.b0.usernames.addAll(arrayList3);
                            xd2Var.getMessagesController().g4(xd2Var.b0, true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                xd2Var.P = true;
                wd2Var.P0(false);
                vo9Var.a.setPressed(true);
                return;
            case 5:
                if (i != 0) {
                    ((xx8) obj).c.P0(false);
                    vo9Var.a.setPressed(true);
                    return;
                }
                return;
            case 6:
                if (i != 0) {
                    ((gda) obj).b.P0(false);
                    vo9Var.a.setPressed(true);
                    return;
                }
                return;
            case 7:
                l0b l0bVar = (l0b) obj;
                kia kiaVar = l0bVar.n;
                if (vo9Var != null && (kyaVar = l0bVar.s) != null) {
                    kyaVar.j1(false);
                }
                if (i == 0) {
                    cn.r(kiaVar);
                    cn.h3(kiaVar, 300L);
                    return;
                }
                return;
            case 8:
                ptc ptcVar = (ptc) obj;
                if (vo9Var != null) {
                    ptcVar.j1(false);
                }
                if (i == 0) {
                    jtc jtcVar = ptcVar.j3;
                    if (jtcVar.P) {
                        jtcVar.F(jtcVar.O);
                    }
                    if (ptcVar.o3 != null) {
                        ptcVar.P1();
                        ptcVar.o3 = null;
                        return;
                    }
                    return;
                }
                ptcVar.P0(false);
                if (vo9Var != null) {
                    View view3 = vo9Var.a;
                    view3.setPressed(true);
                    if (view3.getBackground() instanceof hx9) {
                        hx9 hx9Var = (hx9) view3.getBackground();
                        if (!hx9Var.c) {
                            hx9Var.c = true;
                            hx9Var.invalidateSelf();
                        }
                    }
                    if (i == 2) {
                        ptcVar.o3 = vo9Var;
                        ptcVar.S1(vo9Var);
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
    public final void r(vo9 vo9Var) {
        byte b = this.e;
    }

    public final boolean u(int i) {
        xx8 xx8Var = (xx8) this.f;
        if (!xx8Var.M || i - xx8Var.r0 >= xx8Var.y) {
            return true;
        }
        return false;
    }

    public final paa v(vo9 vo9Var) {
        int b;
        ArrayList arrayList = ((l0b) this.f).f;
        if (vo9Var != null && (b = vo9Var.b()) >= 0 && b < arrayList.size()) {
            return (paa) arrayList.get(b);
        }
        return null;
    }

    private final void A(vo9 vo9Var) {
    }

    private final void B(vo9 vo9Var) {
    }

    private final void C(vo9 vo9Var) {
    }

    private final void D(vo9 vo9Var) {
    }

    private final void E(vo9 vo9Var) {
    }

    private final void F(vo9 vo9Var) {
    }

    private final void G(vo9 vo9Var) {
    }

    private final void H(vo9 vo9Var) {
    }

    private final void y(vo9 vo9Var) {
    }

    private final void z(vo9 vo9Var) {
    }

    private final void w(RecyclerView recyclerView, vo9 vo9Var, vo9 vo9Var2, int i, int i2, int i3) {
    }

    private final void x(RecyclerView recyclerView, vo9 vo9Var, vo9 vo9Var2, int i, int i2, int i3) {
    }
}
