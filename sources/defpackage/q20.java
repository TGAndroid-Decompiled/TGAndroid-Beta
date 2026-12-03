package defpackage;

import android.graphics.Canvas;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class q20 extends gy5 {
    public final byte e;
    public final Object f;

    public q20(Object obj, byte b) {
        this.e = b;
        this.f = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, pd9 pd9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, pd9Var);
                View view = pd9Var.a;
                view.setPressed(false);
                view.setTag(2131296421, null);
                return;
            case 1:
                super.a(recyclerView, pd9Var);
                pd9Var.a.setPressed(false);
                return;
            case 2:
                super.a(recyclerView, pd9Var);
                View view2 = pd9Var.a;
                view2.setPressed(false);
                view2.setTag(2131296421, null);
                return;
            case 3:
                super.a(recyclerView, pd9Var);
                View view3 = pd9Var.a;
                view3.setPressed(false);
                view3.setBackground(null);
                return;
            case 4:
                super.a(recyclerView, pd9Var);
                pd9Var.a.setPressed(false);
                return;
            case 5:
                super.a(recyclerView, pd9Var);
                pd9Var.a.setPressed(false);
                return;
            case 6:
                super.a(recyclerView, pd9Var);
                pd9Var.a.setPressed(false);
                return;
            case 7:
                super.a(recyclerView, pd9Var);
                pd9Var.a.setPressed(false);
                return;
            case 8:
                qfc qfcVar = (qfc) this.f;
                super.a(recyclerView, pd9Var);
                View view4 = pd9Var.a;
                view4.setPressed(false);
                if (view4.getBackground() instanceof em9) {
                    em9 em9Var = (em9) view4.getBackground();
                    if (em9Var.c) {
                        em9Var.c = false;
                        em9Var.invalidateSelf();
                    }
                }
                if (qfcVar.K1()) {
                    qfcVar.P1(pd9Var);
                    view4.animate().scaleX(0.5f).scaleY(0.5f).setDuration(200L).setInterpolator(k63.h).start();
                    return;
                }
                return;
            default:
                super.a(recyclerView, pd9Var);
                return;
        }
    }

    @Override
    public final int f(RecyclerView recyclerView, pd9 pd9Var) {
        wy9 v;
        byte b = this.e;
        int i = 15;
        Object obj = this.f;
        switch (b) {
            case 0:
                if (pd9Var.f != 0) {
                    return 0;
                }
                return gy5.m(3, 0);
            case 1:
                es0 es0Var = (es0) obj;
                if (es0Var.a0.H.F1 && es0Var.w.L(pd9Var.b())) {
                    es0Var.f.setItemAnimator(es0Var.n);
                    return gy5.m(15, 0);
                }
                return gy5.m(0, 0);
            case 2:
                if (pd9Var.f == 4 && ((tf1) pd9Var.a).H) {
                    return gy5.m(3, 0);
                }
                return gy5.m(0, 0);
            case 3:
                if (pd9Var.f != 5) {
                    return gy5.m(0, 0);
                }
                return gy5.m(3, 0);
            case 4:
                if (pd9Var.f == 1 && ((tf1) pd9Var.a).H) {
                    return gy5.m(3, 0);
                }
                return gy5.m(0, 0);
            case 5:
                if (pd9Var.f == 5 && u(pd9Var.b())) {
                    return gy5.m(3, 0);
                }
                return gy5.m(0, 0);
            case 6:
                l1a l1aVar = (l1a) obj;
                if (pd9Var.b() >= l1aVar.w && pd9Var.b() < l1aVar.x) {
                    return gy5.m(3, 0);
                }
                return gy5.m(0, 0);
            case 7:
                int m = gy5.m(0, 0);
                uoa uoaVar = ((foa) obj).y;
                if (uoaVar.F1 && recyclerView.getAdapter() != uoaVar.V && (v = v(pd9Var)) != null && v.b) {
                    return gy5.m(3, 0);
                }
                return m;
            case 8:
                qfc qfcVar = (qfc) obj;
                if (qfcVar.k3 && qfcVar.g3.H(pd9Var.b()) >= 0) {
                    boolean z = qfcVar.f3.o;
                    boolean z2 = qfcVar.j3;
                    if (!z) {
                        if (!z2) {
                            i = 12;
                        }
                    } else if (!z2) {
                        i = 3;
                    }
                    return gy5.m(i, 0);
                }
                return gy5.m(0, 0);
            default:
                if (((voc) obj).E.B(pd9Var.b())) {
                    return gy5.m(12, 0);
                }
                return gy5.m(0, 0);
        }
    }

    @Override
    public final boolean l() {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 1:
                return ((es0) obj).a0.H.F1;
            case 5:
                return true;
            case 6:
                return ((l1a) obj).J.x0();
            case 8:
                qfc qfcVar = (qfc) obj;
                if (qfcVar.k3 && qfcVar.m3) {
                    return true;
                }
                return false;
            default:
                return super.l();
        }
    }

    @Override
    public final void n(Canvas canvas, RecyclerView recyclerView, pd9 pd9Var, float f, float f2, int i, boolean z) {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 8:
                qfc qfcVar = (qfc) obj;
                if (i != 2 || z || !qfcVar.K1()) {
                    super.n(canvas, recyclerView, pd9Var, f, f2, i, z);
                    if (i == 2 && z) {
                        qfcVar.O1(pd9Var);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                super.n(canvas, recyclerView, pd9Var, f, f2, i, z);
                ((voc) obj).invalidate();
                return;
            default:
                super.n(canvas, recyclerView, pd9Var, f, f2, i, z);
                return;
        }
    }

    @Override
    public final boolean o(RecyclerView recyclerView, pd9 pd9Var, pd9 pd9Var2) {
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        byte b = this.e;
        Object obj = this.f;
        int i4 = 0;
        switch (b) {
            case 0:
                int b2 = pd9Var.b();
                int b3 = pd9Var2.b();
                g30 g30Var = (g30) obj;
                if (g30Var.k2) {
                    if (b2 <= 0 || b3 <= 0) {
                        return false;
                    }
                    g30Var.l2.c(b2 - 1, b3 - 1);
                } else {
                    g30Var.l2.c(b2, b3);
                }
                g30Var.m2.clear();
                g30Var.m2.addAll(g30Var.l2.c);
                g30Var.p1.j(b2, b3);
                return true;
            case 1:
                zr0 zr0Var = ((es0) obj).w;
                if (!zr0Var.L(pd9Var.b()) || !zr0Var.L(pd9Var2.b())) {
                    return false;
                }
                int b4 = pd9Var.b();
                int b5 = pd9Var2.b();
                ArrayList arrayList2 = zr0Var.n;
                kbb kbbVar = zr0Var.e;
                if (kbbVar == null || b4 < 0 || b4 >= kbbVar.i.size() || b5 < 0 || b5 >= zr0Var.e.i.size()) {
                    return true;
                }
                if (op8.A(zr0Var.e)) {
                    arrayList = new ArrayList();
                    for (int i5 = 0; i5 < zr0Var.e.i.size(); i5++) {
                        arrayList.add(Integer.valueOf(((u87) zr0Var.e.i.get(i5)).f1()));
                    }
                } else {
                    arrayList = new ArrayList(zr0Var.e.g);
                }
                if (!zr0Var.r) {
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    zr0Var.r = true;
                }
                u87 u87Var = (u87) zr0Var.e.i.get(b4);
                u87 u87Var2 = (u87) zr0Var.e.i.get(b5);
                arrayList.remove(Integer.valueOf(u87Var.f1()));
                arrayList.add(Utilities.j(b5, arrayList.size(), 0), Integer.valueOf(u87Var.f1()));
                zr0Var.e.C(arrayList, false);
                zr0Var.j(b4, b5);
                return true;
            case 2:
                if (pd9Var.f == pd9Var2.f) {
                    View view = pd9Var2.a;
                    if (!(view instanceof tf1) || ((tf1) view).H) {
                        qf1 qf1Var = ((xf1) obj).c;
                        int b6 = pd9Var.b();
                        int b7 = pd9Var2.b();
                        int i6 = b6 - 4;
                        int i7 = b7 - 4;
                        xf1 xf1Var = qf1Var.c;
                        ArrayList arrayList3 = xf1Var.w;
                        if (i6 >= arrayList3.size() || i7 >= arrayList3.size()) {
                            return true;
                        }
                        if (b6 != b7) {
                            xf1Var.d = true;
                        }
                        arrayList3.add(i7, (TLRPC.TL_username) arrayList3.remove(i6));
                        qf1Var.j(b6, b7);
                        int size = arrayList3.size();
                        int i8 = size + 3;
                        if (b6 != i8 && b7 != i8) {
                            return true;
                        }
                        qf1Var.h(b7, 3);
                        if (b7 == i8) {
                            i8 = size + 2;
                        }
                        qf1Var.h(i8, 3);
                        return true;
                    }
                }
                return false;
            case 3:
                if (pd9Var.f != pd9Var2.f) {
                    return false;
                }
                q30 q30Var = ((p82) obj).K;
                int b8 = pd9Var.b();
                int b9 = pd9Var2.b();
                p82 p82Var = (p82) q30Var.e;
                int i9 = p82Var.F0;
                om8 om8Var = p82Var.z1;
                int i10 = b8 - i9;
                int i11 = b9 - i9;
                if (i10 < 0 || i11 < 0 || i10 >= (i = p82Var.b0) || i11 >= i) {
                    return true;
                }
                fm8 b10 = om8Var.b(i10);
                SparseArray sparseArray = om8Var.a;
                sparseArray.put(i10, om8Var.b(i11));
                sparseArray.put(i11, b10);
                CharSequence[] charSequenceArr = p82Var.W;
                CharSequence charSequence = charSequenceArr[i10];
                charSequenceArr[i10] = charSequenceArr[i11];
                charSequenceArr[i11] = charSequence;
                boolean[] zArr = p82Var.a0;
                boolean z = zArr[i10];
                zArr[i10] = zArr[i11];
                zArr[i11] = z;
                q30Var.j(b8, b9);
                return true;
            case 4:
                if (pd9Var.f == pd9Var2.f) {
                    View view2 = pd9Var2.a;
                    if (!(view2 instanceof tf1) || ((tf1) view2).H) {
                        ib2 ib2Var = ((jb2) obj).f3;
                        int b11 = pd9Var.b();
                        int b12 = pd9Var2.b();
                        int i12 = b11 - 1;
                        int i13 = b12 - 1;
                        jb2 jb2Var = ib2Var.c;
                        kb2 kb2Var = jb2Var.i3;
                        ArrayList arrayList4 = kb2Var.O;
                        if (i12 >= kb2Var.O.size() || i13 >= arrayList4.size()) {
                            return true;
                        }
                        if (b11 != b12) {
                            jb2Var.g3 = true;
                        }
                        arrayList4.set(i12, (TLRPC.TL_username) arrayList4.get(i13));
                        arrayList4.set(i13, (TLRPC.TL_username) arrayList4.get(i12));
                        ib2Var.j(b11, b12);
                        int size2 = arrayList4.size();
                        if (b11 != size2 && b12 != size2) {
                            return true;
                        }
                        ib2Var.h(b11, 3);
                        ib2Var.h(b12, 3);
                        return true;
                    }
                }
                return false;
            case 5:
                if (pd9Var.f != pd9Var2.f || !u(pd9Var.b()) || !u(pd9Var2.b())) {
                    return false;
                }
                an8 an8Var = ((cn8) obj).b;
                int b13 = pd9Var.b();
                int b14 = pd9Var2.b();
                cn8 cn8Var = an8Var.d;
                int i14 = cn8Var.o0;
                int i15 = b13 - i14;
                int i16 = b14 - i14;
                if (i15 < 0 || i16 < 0 || i15 >= (i2 = cn8Var.E) || i16 >= i2) {
                    return true;
                }
                CharSequence[] charSequenceArr2 = cn8Var.w;
                CharSequence charSequence2 = charSequenceArr2[i15];
                charSequenceArr2[i15] = charSequenceArr2[i16];
                charSequenceArr2[i16] = charSequence2;
                int[] iArr = cn8Var.r;
                if (iArr != null) {
                    int i17 = iArr[i15];
                    iArr[i15] = iArr[i16];
                    iArr[i16] = i17;
                }
                boolean[] zArr2 = cn8Var.x;
                boolean z2 = zArr2[i15];
                zArr2[i15] = zArr2[i16];
                zArr2[i16] = z2;
                an8Var.j(b13, b14);
                return true;
            case 6:
                int b15 = pd9Var2.b();
                l1a l1aVar = (l1a) obj;
                ArrayList arrayList5 = l1aVar.e;
                if (b15 >= l1aVar.w && pd9Var2.b() < l1aVar.x) {
                    int b16 = pd9Var.b();
                    int b17 = pd9Var2.b();
                    int i18 = l1aVar.w;
                    int i19 = b16 - i18;
                    int i20 = b17 - i18;
                    arrayList5.indexOf(Integer.valueOf(i19));
                    arrayList5.get(b16 - l1aVar.w);
                    u87 u87Var3 = (u87) arrayList5.get(i19);
                    u87 u87Var4 = (u87) arrayList5.get(i20);
                    arrayList5.set(i19, u87Var4);
                    arrayList5.set(i20, u87Var3);
                    ns3 q = ns3.q(l1aVar.d);
                    ArrayList arrayList6 = q.H;
                    int indexOf = arrayList6.indexOf(u87Var3);
                    int indexOf2 = arrayList6.indexOf(u87Var4);
                    if (indexOf >= 0 && indexOf2 >= 0) {
                        arrayList6.set(indexOf, u87Var4);
                        arrayList6.set(indexOf2, u87Var3);
                    }
                    q.y();
                    l1aVar.c.j(b16, b17);
                }
                return false;
            case 7:
                foa foaVar = (foa) obj;
                ArrayList arrayList7 = foaVar.f;
                uoa uoaVar = foaVar.y;
                if (uoaVar.F1 && recyclerView.getAdapter() != uoaVar.V) {
                    wy9 v = v(pd9Var);
                    wy9 v2 = v(pd9Var2);
                    if (v != null && v2 != null && v.b && v2.b) {
                        int b18 = pd9Var.b();
                        int b19 = pd9Var2.b();
                        arrayList7.remove(b18);
                        arrayList7.add(b19, v);
                        foaVar.j(b18, b19);
                        foaVar.h = true;
                        return true;
                    }
                }
                return false;
            case 8:
                qfc qfcVar = (qfc) obj;
                lfc lfcVar = qfcVar.g3;
                if (lfcVar.H(pd9Var.b()) < 0 || lfcVar.H(pd9Var.b()) != lfcVar.H(pd9Var2.b())) {
                    return false;
                }
                int b20 = pd9Var.b();
                int b21 = pd9Var2.b();
                ArrayList arrayList8 = lfcVar.E;
                if (lfcVar.N != null) {
                    int H = lfcVar.H(b20);
                    int H2 = lfcVar.H(b21);
                    if (H >= 0 && H == H2) {
                        boolean J = lfcVar.J(b20);
                        boolean J2 = lfcVar.J(b21);
                        arrayList8.add(b21, (cec) arrayList8.remove(b20));
                        lfcVar.j(b20, b21);
                        if (lfcVar.J(b21) != J) {
                            lfcVar.h(b21, 3);
                        }
                        if (lfcVar.J(b20) != J2) {
                            lfcVar.h(b20, 3);
                        }
                        if (lfcVar.M && (i3 = lfcVar.L) != H) {
                            lfcVar.F(i3);
                        }
                        lfcVar.M = true;
                        lfcVar.L = H;
                    }
                }
                qfcVar.R1();
                return true;
            default:
                int b22 = pd9Var.b();
                int b23 = pd9Var2.b();
                voc vocVar = (voc) obj;
                ArrayList arrayList9 = vocVar.h;
                if (!vocVar.E.B(b22) || !vocVar.E.B(b23)) {
                    return false;
                }
                Pattern pattern = Utilities.a;
                Object obj2 = arrayList9.get(b22);
                arrayList9.set(b22, arrayList9.get(b23));
                arrayList9.set(b23, obj2);
                vocVar.y.j(b22, b23);
                ArrayList arrayList10 = new ArrayList();
                int size3 = arrayList9.size();
                while (i4 < size3) {
                    Object obj3 = arrayList9.get(i4);
                    i4++;
                    arrayList10.add(Integer.valueOf(((soc) obj3).a));
                }
                vocVar.E.L(arrayList10);
                return true;
        }
    }

    @Override
    public final void p(RecyclerView recyclerView, pd9 pd9Var, pd9 pd9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 2:
            case 8:
                return;
            default:
                super.p(recyclerView, pd9Var, pd9Var2, i, i2, i3);
                return;
        }
    }

    @Override
    public final void q(pd9 pd9Var, int i) {
        boolean z;
        zla zlaVar;
        byte b = this.e;
        Boolean bool = null;
        Object obj = this.f;
        switch (b) {
            case 0:
                o20 o20Var = ((g30) obj).n1;
                if (pd9Var != null) {
                    o20Var.i1(false);
                }
                if (i != 0) {
                    o20Var.M0(false);
                    if (pd9Var != null) {
                        pd9Var.a.setPressed(true);
                    }
                }
                if (pd9Var != null) {
                    View view = pd9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view.setTag(2131296421, bool);
                    return;
                }
                return;
            case 1:
                es0 es0Var = (es0) obj;
                wr0 wr0Var = es0Var.f;
                if (pd9Var != null) {
                    wr0Var.i1(false);
                }
                if (i == 0) {
                    zr0 zr0Var = es0Var.w;
                    ArrayList arrayList = zr0Var.n;
                    if (zr0Var.e != null && zr0Var.r) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < zr0Var.e.i.size(); i2++) {
                            arrayList2.add(Integer.valueOf(((u87) zr0Var.e.i.get(i2)).f1()));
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
                            zr0Var.e.C(arrayList2, true);
                        }
                        zr0Var.r = false;
                    }
                    wr0Var.setItemAnimator(null);
                    return;
                }
                wr0Var.M0(false);
                if (pd9Var != null) {
                    pd9Var.a.setPressed(true);
                    return;
                }
                return;
            case 2:
                xf1 xf1Var = (xf1) obj;
                if (i == 0) {
                    xf1Var.l0();
                } else {
                    xf1Var.b.M0(false);
                    pd9Var.a.setPressed(true);
                }
                if (pd9Var != null) {
                    View view2 = pd9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view2.setTag(2131296421, bool);
                    return;
                }
                return;
            case 3:
                p82 p82Var = (p82) obj;
                mub mubVar = p82Var.L;
                if (i != 0) {
                    mubVar.setItemAnimator(p82Var.M);
                    mubVar.M0(false);
                    pd9Var.a.setPressed(true);
                    uub.h(wtb.h5, p82Var.c, pd9Var.a);
                    return;
                }
                return;
            case 4:
                jb2 jb2Var = (jb2) obj;
                kb2 kb2Var = jb2Var.i3;
                if (i == 0) {
                    kb2Var.M = false;
                    if (jb2Var.g3) {
                        TLRPC.Chat chat = kb2Var.Y;
                        ArrayList arrayList3 = kb2Var.O;
                        ArrayList arrayList4 = kb2Var.N;
                        if (chat != null) {
                            jb2Var.g3 = false;
                            TLRPC.TL_channels_reorderUsernames tL_channels_reorderUsernames = new TLRPC.TL_channels_reorderUsernames();
                            TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                            TLRPC.Chat chat2 = kb2Var.Y;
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
                            kb2Var.getConnectionsManager().sendRequest(tL_channels_reorderUsernames, new og2((byte) 0));
                            kb2Var.Y.usernames.clear();
                            kb2Var.Y.usernames.addAll(arrayList4);
                            kb2Var.Y.usernames.addAll(arrayList3);
                            kb2Var.getMessagesController().b4(kb2Var.Y, true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                kb2Var.M = true;
                jb2Var.M0(false);
                pd9Var.a.setPressed(true);
                return;
            case 5:
                if (i != 0) {
                    ((cn8) obj).c.M0(false);
                    pd9Var.a.setPressed(true);
                    return;
                }
                return;
            case 6:
                if (i != 0) {
                    ((l1a) obj).b.M0(false);
                    pd9Var.a.setPressed(true);
                    return;
                }
                return;
            case 7:
                foa foaVar = (foa) obj;
                doa doaVar = foaVar.n;
                if (pd9Var != null && (zlaVar = foaVar.s) != null) {
                    zlaVar.i1(false);
                }
                if (i == 0) {
                    pl.r(doaVar);
                    pl.f3(doaVar, 300L);
                    return;
                }
                return;
            case 8:
                qfc qfcVar = (qfc) obj;
                if (pd9Var != null) {
                    qfcVar.i1(false);
                }
                if (i == 0) {
                    lfc lfcVar = qfcVar.g3;
                    if (lfcVar.M) {
                        lfcVar.F(lfcVar.L);
                    }
                    if (qfcVar.l3 != null) {
                        qfcVar.N1();
                        qfcVar.l3 = null;
                        return;
                    }
                    return;
                }
                qfcVar.M0(false);
                if (pd9Var != null) {
                    View view3 = pd9Var.a;
                    view3.setPressed(true);
                    if (view3.getBackground() instanceof em9) {
                        em9 em9Var = (em9) view3.getBackground();
                        if (!em9Var.c) {
                            em9Var.c = true;
                            em9Var.invalidateSelf();
                        }
                    }
                    if (i == 2) {
                        qfcVar.l3 = pd9Var;
                        qfcVar.Q1(pd9Var);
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
    public final void r(pd9 pd9Var) {
        byte b = this.e;
    }

    public final boolean u(int i) {
        cn8 cn8Var = (cn8) this.f;
        if (!cn8Var.J || i - cn8Var.o0 >= cn8Var.y) {
            return true;
        }
        return false;
    }

    public final wy9 v(pd9 pd9Var) {
        int b;
        ArrayList arrayList = ((foa) this.f).f;
        if (pd9Var != null && (b = pd9Var.b()) >= 0 && b < arrayList.size()) {
            return (wy9) arrayList.get(b);
        }
        return null;
    }

    private final void A(pd9 pd9Var) {
    }

    private final void B(pd9 pd9Var) {
    }

    private final void C(pd9 pd9Var) {
    }

    private final void D(pd9 pd9Var) {
    }

    private final void E(pd9 pd9Var) {
    }

    private final void F(pd9 pd9Var) {
    }

    private final void G(pd9 pd9Var) {
    }

    private final void H(pd9 pd9Var) {
    }

    private final void y(pd9 pd9Var) {
    }

    private final void z(pd9 pd9Var) {
    }

    private final void w(RecyclerView recyclerView, pd9 pd9Var, pd9 pd9Var2, int i, int i2, int i3) {
    }

    private final void x(RecyclerView recyclerView, pd9 pd9Var, pd9 pd9Var2, int i, int i2, int i3) {
    }
}
