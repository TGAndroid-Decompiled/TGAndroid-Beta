package defpackage;

import android.graphics.Canvas;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class j30 extends b66 {
    public final byte e;
    public final Object f;

    public j30(Object obj, byte b) {
        this.e = b;
        this.f = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, co9 co9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, co9Var);
                View view = co9Var.a;
                view.setPressed(false);
                view.setTag(2131296421, null);
                return;
            case 1:
                super.a(recyclerView, co9Var);
                co9Var.a.setPressed(false);
                return;
            case 2:
                super.a(recyclerView, co9Var);
                View view2 = co9Var.a;
                view2.setPressed(false);
                view2.setTag(2131296421, null);
                return;
            case 3:
                super.a(recyclerView, co9Var);
                View view3 = co9Var.a;
                view3.setPressed(false);
                view3.setBackground(null);
                return;
            case 4:
                super.a(recyclerView, co9Var);
                co9Var.a.setPressed(false);
                return;
            case 5:
                super.a(recyclerView, co9Var);
                co9Var.a.setPressed(false);
                return;
            case 6:
                super.a(recyclerView, co9Var);
                co9Var.a.setPressed(false);
                return;
            case 7:
                super.a(recyclerView, co9Var);
                co9Var.a.setPressed(false);
                return;
            case 8:
                qsc qscVar = (qsc) this.f;
                super.a(recyclerView, co9Var);
                View view4 = co9Var.a;
                view4.setPressed(false);
                if (view4.getBackground() instanceof qw9) {
                    qw9 qw9Var = (qw9) view4.getBackground();
                    if (qw9Var.c) {
                        qw9Var.c = false;
                        qw9Var.invalidateSelf();
                    }
                }
                if (qscVar.K1()) {
                    qscVar.P1(co9Var);
                    view4.animate().scaleX(0.5f).scaleY(0.5f).setDuration(200L).setInterpolator(i83.h).start();
                    return;
                }
                return;
            default:
                super.a(recyclerView, co9Var);
                return;
        }
    }

    @Override
    public final int f(RecyclerView recyclerView, co9 co9Var) {
        baa v;
        byte b = this.e;
        int i = 15;
        Object obj = this.f;
        switch (b) {
            case 0:
                if (co9Var.f != 0) {
                    return 0;
                }
                return b66.m(3, 0);
            case 1:
                dt0 dt0Var = (dt0) obj;
                if (dt0Var.J.L.p1 && dt0Var.n.L(co9Var.b())) {
                    dt0Var.c.setItemAnimator(dt0Var.e);
                    return b66.m(15, 0);
                }
                return b66.m(0, 0);
            case 2:
                if (co9Var.f == 4 && ((yg1) co9Var.a).K) {
                    return b66.m(3, 0);
                }
                return b66.m(0, 0);
            case 3:
                if (co9Var.f != 5) {
                    return b66.m(0, 0);
                }
                return b66.m(3, 0);
            case 4:
                if (co9Var.f == 1 && ((yg1) co9Var.a).K) {
                    return b66.m(3, 0);
                }
                return b66.m(0, 0);
            case 5:
                if (co9Var.f == 5 && u(co9Var.b())) {
                    return b66.m(3, 0);
                }
                return b66.m(0, 0);
            case 6:
                rca rcaVar = (rca) obj;
                if (co9Var.b() >= rcaVar.w && co9Var.b() < rcaVar.x) {
                    return b66.m(3, 0);
                }
                return b66.m(0, 0);
            case 7:
                int m = b66.m(0, 0);
                m0b m0bVar = ((xza) obj).y;
                if (m0bVar.p1 && recyclerView.getAdapter() != m0bVar.L && (v = v(co9Var)) != null && v.b) {
                    return b66.m(3, 0);
                }
                return m;
            case 8:
                qsc qscVar = (qsc) obj;
                if (qscVar.o3 && qscVar.k3.H(co9Var.b()) >= 0) {
                    boolean z = qscVar.j3.o;
                    boolean z2 = qscVar.n3;
                    if (!z) {
                        if (!z2) {
                            i = 12;
                        }
                    } else if (!z2) {
                        i = 3;
                    }
                    return b66.m(i, 0);
                }
                return b66.m(0, 0);
            default:
                if (((o3d) obj).H.q(co9Var.b())) {
                    return b66.m(12, 0);
                }
                return b66.m(0, 0);
        }
    }

    @Override
    public final boolean l() {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 1:
                return ((dt0) obj).J.L.p1;
            case 5:
                return true;
            case 6:
                return ((rca) obj).M.k();
            case 8:
                qsc qscVar = (qsc) obj;
                if (qscVar.o3 && qscVar.q3) {
                    return true;
                }
                return false;
            default:
                return super.l();
        }
    }

    @Override
    public final void n(Canvas canvas, RecyclerView recyclerView, co9 co9Var, float f, float f2, int i, boolean z) {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 8:
                qsc qscVar = (qsc) obj;
                if (i != 2 || z || !qscVar.K1()) {
                    super.n(canvas, recyclerView, co9Var, f, f2, i, z);
                    if (i == 2 && z) {
                        qscVar.O1(co9Var);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                super.n(canvas, recyclerView, co9Var, f, f2, i, z);
                ((o3d) obj).invalidate();
                return;
            default:
                super.n(canvas, recyclerView, co9Var, f, f2, i, z);
                return;
        }
    }

    @Override
    public final boolean o(RecyclerView recyclerView, co9 co9Var, co9 co9Var2) {
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        byte b = this.e;
        Object obj = this.f;
        int i4 = 0;
        switch (b) {
            case 0:
                int b2 = co9Var.b();
                int b3 = co9Var2.b();
                z30 z30Var = (z30) obj;
                if (z30Var.n2) {
                    if (b2 <= 0 || b3 <= 0) {
                        return false;
                    }
                    z30Var.o2.c(b2 - 1, b3 - 1);
                } else {
                    z30Var.o2.c(b2, b3);
                }
                z30Var.p2.clear();
                z30Var.p2.addAll(z30Var.o2.c);
                z30Var.s1.j(b2, b3);
                return true;
            case 1:
                ys0 ys0Var = ((dt0) obj).n;
                if (!ys0Var.L(co9Var.b()) || !ys0Var.L(co9Var2.b())) {
                    return false;
                }
                int b4 = co9Var.b();
                int b5 = co9Var2.b();
                ArrayList arrayList2 = ys0Var.h;
                inb inbVar = ys0Var.e;
                if (inbVar == null || b4 < 0 || b4 >= inbVar.i.size() || b5 < 0 || b5 >= ys0Var.e.i.size()) {
                    return true;
                }
                if (wz8.B(ys0Var.e)) {
                    arrayList = new ArrayList();
                    for (int i5 = 0; i5 < ys0Var.e.i.size(); i5++) {
                        arrayList.add(Integer.valueOf(((ug7) ys0Var.e.i.get(i5)).f1()));
                    }
                } else {
                    arrayList = new ArrayList(ys0Var.e.g);
                }
                if (!ys0Var.n) {
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    ys0Var.n = true;
                }
                ug7 ug7Var = (ug7) ys0Var.e.i.get(b4);
                ug7 ug7Var2 = (ug7) ys0Var.e.i.get(b5);
                arrayList.remove(Integer.valueOf(ug7Var.f1()));
                arrayList.add(Utilities.j(b5, arrayList.size(), 0), Integer.valueOf(ug7Var.f1()));
                ys0Var.e.C(arrayList, false);
                ys0Var.j(b4, b5);
                return true;
            case 2:
                if (co9Var.f == co9Var2.f) {
                    View view = co9Var2.a;
                    if (!(view instanceof yg1) || ((yg1) view).K) {
                        vg1 vg1Var = ((ch1) obj).c;
                        int b6 = co9Var.b();
                        int b7 = co9Var2.b();
                        int i6 = b6 - 4;
                        int i7 = b7 - 4;
                        ch1 ch1Var = vg1Var.c;
                        ArrayList arrayList3 = ch1Var.w;
                        if (i6 >= arrayList3.size() || i7 >= arrayList3.size()) {
                            return true;
                        }
                        if (b6 != b7) {
                            ch1Var.d = true;
                        }
                        arrayList3.add(i7, (TLRPC.TL_username) arrayList3.remove(i6));
                        vg1Var.j(b6, b7);
                        int size = arrayList3.size();
                        int i8 = size + 3;
                        if (b6 != i8 && b7 != i8) {
                            return true;
                        }
                        vg1Var.h(b7, 3);
                        if (b7 == i8) {
                            i8 = size + 2;
                        }
                        vg1Var.h(i8, 3);
                        return true;
                    }
                }
                return false;
            case 3:
                if (co9Var.f != co9Var2.f) {
                    return false;
                }
                w92 w92Var = ((y92) obj).N;
                int b8 = co9Var.b();
                int b9 = co9Var2.b();
                y92 y92Var = (y92) w92Var.e;
                int i9 = y92Var.I0;
                ww8 ww8Var = y92Var.C1;
                int i10 = b8 - i9;
                int i11 = b9 - i9;
                if (i10 < 0 || i11 < 0 || i10 >= (i = y92Var.e0) || i11 >= i) {
                    return true;
                }
                nw8 b10 = ww8Var.b(i10);
                SparseArray sparseArray = ww8Var.a;
                sparseArray.put(i10, ww8Var.b(i11));
                sparseArray.put(i11, b10);
                CharSequence[] charSequenceArr = y92Var.c0;
                CharSequence charSequence = charSequenceArr[i10];
                charSequenceArr[i10] = charSequenceArr[i11];
                charSequenceArr[i11] = charSequence;
                boolean[] zArr = y92Var.d0;
                boolean z = zArr[i10];
                zArr[i10] = zArr[i11];
                zArr[i11] = z;
                w92Var.j(b8, b9);
                return true;
            case 4:
                if (co9Var.f == co9Var2.f) {
                    View view2 = co9Var2.a;
                    if (!(view2 instanceof yg1) || ((yg1) view2).K) {
                        vc2 vc2Var = ((wc2) obj).j3;
                        int b11 = co9Var.b();
                        int b12 = co9Var2.b();
                        int i12 = b11 - 1;
                        int i13 = b12 - 1;
                        wc2 wc2Var = vc2Var.c;
                        xc2 xc2Var = wc2Var.m3;
                        ArrayList arrayList4 = xc2Var.R;
                        if (i12 >= xc2Var.R.size() || i13 >= arrayList4.size()) {
                            return true;
                        }
                        if (b11 != b12) {
                            wc2Var.k3 = true;
                        }
                        arrayList4.set(i12, (TLRPC.TL_username) arrayList4.get(i13));
                        arrayList4.set(i13, (TLRPC.TL_username) arrayList4.get(i12));
                        vc2Var.j(b11, b12);
                        int size2 = arrayList4.size();
                        if (b11 != size2 && b12 != size2) {
                            return true;
                        }
                        vc2Var.h(b11, 3);
                        vc2Var.h(b12, 3);
                        return true;
                    }
                }
                return false;
            case 5:
                if (co9Var.f != co9Var2.f || !u(co9Var.b()) || !u(co9Var2.b())) {
                    return false;
                }
                ix8 ix8Var = ((kx8) obj).b;
                int b13 = co9Var.b();
                int b14 = co9Var2.b();
                kx8 kx8Var = ix8Var.d;
                int i14 = kx8Var.r0;
                int i15 = b13 - i14;
                int i16 = b14 - i14;
                if (i15 < 0 || i16 < 0 || i15 >= (i2 = kx8Var.H) || i16 >= i2) {
                    return true;
                }
                CharSequence[] charSequenceArr2 = kx8Var.w;
                CharSequence charSequence2 = charSequenceArr2[i15];
                charSequenceArr2[i15] = charSequenceArr2[i16];
                charSequenceArr2[i16] = charSequence2;
                int[] iArr = kx8Var.r;
                if (iArr != null) {
                    int i17 = iArr[i15];
                    iArr[i15] = iArr[i16];
                    iArr[i16] = i17;
                }
                boolean[] zArr2 = kx8Var.x;
                boolean z2 = zArr2[i15];
                zArr2[i15] = zArr2[i16];
                zArr2[i16] = z2;
                ix8Var.j(b13, b14);
                return true;
            case 6:
                int b15 = co9Var2.b();
                rca rcaVar = (rca) obj;
                ArrayList arrayList5 = rcaVar.e;
                if (b15 >= rcaVar.w && co9Var2.b() < rcaVar.x) {
                    int b16 = co9Var.b();
                    int b17 = co9Var2.b();
                    int i18 = rcaVar.w;
                    int i19 = b16 - i18;
                    int i20 = b17 - i18;
                    arrayList5.indexOf(Integer.valueOf(i19));
                    arrayList5.get(b16 - rcaVar.w);
                    ug7 ug7Var3 = (ug7) arrayList5.get(i19);
                    ug7 ug7Var4 = (ug7) arrayList5.get(i20);
                    arrayList5.set(i19, ug7Var4);
                    arrayList5.set(i20, ug7Var3);
                    bw3 q = bw3.q(rcaVar.d);
                    ArrayList arrayList6 = q.K;
                    int indexOf = arrayList6.indexOf(ug7Var3);
                    int indexOf2 = arrayList6.indexOf(ug7Var4);
                    if (indexOf >= 0 && indexOf2 >= 0) {
                        arrayList6.set(indexOf, ug7Var4);
                        arrayList6.set(indexOf2, ug7Var3);
                    }
                    q.y();
                    rcaVar.c.j(b16, b17);
                }
                return false;
            case 7:
                xza xzaVar = (xza) obj;
                ArrayList arrayList7 = xzaVar.f;
                m0b m0bVar = xzaVar.y;
                if (m0bVar.p1 && recyclerView.getAdapter() != m0bVar.L) {
                    baa v = v(co9Var);
                    baa v2 = v(co9Var2);
                    if (v != null && v2 != null && v.b && v2.b) {
                        int b18 = co9Var.b();
                        int b19 = co9Var2.b();
                        arrayList7.remove(b18);
                        arrayList7.add(b19, v);
                        xzaVar.j(b18, b19);
                        xzaVar.h = true;
                        return true;
                    }
                }
                return false;
            case 8:
                qsc qscVar = (qsc) obj;
                ksc kscVar = qscVar.k3;
                if (kscVar.H(co9Var.b()) < 0 || kscVar.H(co9Var.b()) != kscVar.H(co9Var2.b())) {
                    return false;
                }
                int b20 = co9Var.b();
                int b21 = co9Var2.b();
                ArrayList arrayList8 = kscVar.H;
                if (kscVar.Q != null) {
                    int H = kscVar.H(b20);
                    int H2 = kscVar.H(b21);
                    if (H >= 0 && H == H2) {
                        boolean J = kscVar.J(b20);
                        boolean J2 = kscVar.J(b21);
                        arrayList8.add(b21, (zqc) arrayList8.remove(b20));
                        kscVar.j(b20, b21);
                        if (kscVar.J(b21) != J) {
                            kscVar.h(b21, 3);
                        }
                        if (kscVar.J(b20) != J2) {
                            kscVar.h(b20, 3);
                        }
                        if (kscVar.P && (i3 = kscVar.O) != H) {
                            kscVar.F(i3);
                        }
                        kscVar.P = true;
                        kscVar.O = H;
                    }
                }
                qscVar.R1();
                return true;
            default:
                int b22 = co9Var.b();
                int b23 = co9Var2.b();
                o3d o3dVar = (o3d) obj;
                ArrayList arrayList9 = o3dVar.h;
                if (!o3dVar.H.q(b22) || !o3dVar.H.q(b23)) {
                    return false;
                }
                Pattern pattern = Utilities.a;
                Object obj2 = arrayList9.get(b22);
                arrayList9.set(b22, arrayList9.get(b23));
                arrayList9.set(b23, obj2);
                o3dVar.y.j(b22, b23);
                ArrayList arrayList10 = new ArrayList();
                int size3 = arrayList9.size();
                while (i4 < size3) {
                    Object obj3 = arrayList9.get(i4);
                    i4++;
                    arrayList10.add(Integer.valueOf(((l3d) obj3).a));
                }
                o3dVar.H.J(arrayList10);
                return true;
        }
    }

    @Override
    public final void p(RecyclerView recyclerView, co9 co9Var, co9 co9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 2:
            case 8:
                return;
            default:
                super.p(recyclerView, co9Var, co9Var2, i, i2, i3);
                return;
        }
    }

    @Override
    public final void q(co9 co9Var, int i) {
        boolean z;
        txa txaVar;
        byte b = this.e;
        Boolean bool = null;
        Object obj = this.f;
        switch (b) {
            case 0:
                h30 h30Var = ((z30) obj).q1;
                if (co9Var != null) {
                    h30Var.i1(false);
                }
                if (i != 0) {
                    h30Var.O0(false);
                    if (co9Var != null) {
                        co9Var.a.setPressed(true);
                    }
                }
                if (co9Var != null) {
                    View view = co9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view.setTag(2131296421, bool);
                    return;
                }
                return;
            case 1:
                dt0 dt0Var = (dt0) obj;
                xs0 xs0Var = dt0Var.c;
                if (co9Var != null) {
                    xs0Var.i1(false);
                }
                if (i == 0) {
                    ys0 ys0Var = dt0Var.n;
                    ArrayList arrayList = ys0Var.h;
                    if (ys0Var.e != null && ys0Var.n) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < ys0Var.e.i.size(); i2++) {
                            arrayList2.add(Integer.valueOf(((ug7) ys0Var.e.i.get(i2)).f1()));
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
                            ys0Var.e.C(arrayList2, true);
                        }
                        ys0Var.n = false;
                    }
                    xs0Var.setItemAnimator(null);
                    return;
                }
                xs0Var.O0(false);
                if (co9Var != null) {
                    co9Var.a.setPressed(true);
                    return;
                }
                return;
            case 2:
                ch1 ch1Var = (ch1) obj;
                if (i == 0) {
                    ch1Var.s0();
                } else {
                    ch1Var.b.O0(false);
                    co9Var.a.setPressed(true);
                }
                if (co9Var != null) {
                    View view2 = co9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view2.setTag(2131296421, bool);
                    return;
                }
                return;
            case 3:
                y92 y92Var = (y92) obj;
                a7c a7cVar = y92Var.O;
                if (i != 0) {
                    a7cVar.setItemAnimator(y92Var.P);
                    a7cVar.O0(false);
                    co9Var.a.setPressed(true);
                    m7c.h(j6c.b5, y92Var.c, co9Var.a);
                    return;
                }
                return;
            case 4:
                wc2 wc2Var = (wc2) obj;
                xc2 xc2Var = wc2Var.m3;
                if (i == 0) {
                    xc2Var.P = false;
                    if (wc2Var.k3) {
                        TLRPC.Chat chat = xc2Var.b0;
                        ArrayList arrayList3 = xc2Var.R;
                        ArrayList arrayList4 = xc2Var.Q;
                        if (chat != null) {
                            wc2Var.k3 = false;
                            TLRPC.TL_channels_reorderUsernames tL_channels_reorderUsernames = new TLRPC.TL_channels_reorderUsernames();
                            TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                            TLRPC.Chat chat2 = xc2Var.b0;
                            tL_inputChannel.channel_id = chat2.id;
                            tL_inputChannel.access_hash = chat2.access_hash;
                            tL_channels_reorderUsernames.channel = tL_inputChannel;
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
                            tL_channels_reorderUsernames.order = arrayList5;
                            xc2Var.getConnectionsManager().sendRequest(tL_channels_reorderUsernames, new hi2((byte) 0));
                            xc2Var.b0.usernames.clear();
                            xc2Var.b0.usernames.addAll(arrayList4);
                            xc2Var.b0.usernames.addAll(arrayList3);
                            xc2Var.getMessagesController().b4(xc2Var.b0, true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                xc2Var.P = true;
                wc2Var.O0(false);
                co9Var.a.setPressed(true);
                return;
            case 5:
                if (i != 0) {
                    ((kx8) obj).c.O0(false);
                    co9Var.a.setPressed(true);
                    return;
                }
                return;
            case 6:
                if (i != 0) {
                    ((rca) obj).b.O0(false);
                    co9Var.a.setPressed(true);
                    return;
                }
                return;
            case 7:
                xza xzaVar = (xza) obj;
                cla claVar = xzaVar.n;
                if (co9Var != null && (txaVar = xzaVar.s) != null) {
                    txaVar.i1(false);
                }
                if (i == 0) {
                    cm.r(claVar);
                    cm.g3(claVar, 300L);
                    return;
                }
                return;
            case 8:
                qsc qscVar = (qsc) obj;
                if (co9Var != null) {
                    qscVar.i1(false);
                }
                if (i == 0) {
                    ksc kscVar = qscVar.k3;
                    if (kscVar.P) {
                        kscVar.F(kscVar.O);
                    }
                    if (qscVar.p3 != null) {
                        qscVar.N1();
                        qscVar.p3 = null;
                        return;
                    }
                    return;
                }
                qscVar.O0(false);
                if (co9Var != null) {
                    View view3 = co9Var.a;
                    view3.setPressed(true);
                    if (view3.getBackground() instanceof qw9) {
                        qw9 qw9Var = (qw9) view3.getBackground();
                        if (!qw9Var.c) {
                            qw9Var.c = true;
                            qw9Var.invalidateSelf();
                        }
                    }
                    if (i == 2) {
                        qscVar.p3 = co9Var;
                        qscVar.Q1(co9Var);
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
    public final void r(co9 co9Var) {
        byte b = this.e;
    }

    public final boolean u(int i) {
        kx8 kx8Var = (kx8) this.f;
        if (!kx8Var.M || i - kx8Var.r0 >= kx8Var.y) {
            return true;
        }
        return false;
    }

    public final baa v(co9 co9Var) {
        int b;
        ArrayList arrayList = ((xza) this.f).f;
        if (co9Var != null && (b = co9Var.b()) >= 0 && b < arrayList.size()) {
            return (baa) arrayList.get(b);
        }
        return null;
    }

    private final void A(co9 co9Var) {
    }

    private final void B(co9 co9Var) {
    }

    private final void C(co9 co9Var) {
    }

    private final void D(co9 co9Var) {
    }

    private final void E(co9 co9Var) {
    }

    private final void F(co9 co9Var) {
    }

    private final void G(co9 co9Var) {
    }

    private final void H(co9 co9Var) {
    }

    private final void y(co9 co9Var) {
    }

    private final void z(co9 co9Var) {
    }

    private final void w(RecyclerView recyclerView, co9 co9Var, co9 co9Var2, int i, int i2, int i3) {
    }

    private final void x(RecyclerView recyclerView, co9 co9Var, co9 co9Var2, int i, int i2, int i3) {
    }
}
