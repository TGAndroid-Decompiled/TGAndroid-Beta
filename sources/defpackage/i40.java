package defpackage;

import android.graphics.Canvas;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class i40 extends b76 {
    public final byte e;
    public final Object f;

    public i40(Object obj, byte b) {
        this.e = b;
        this.f = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, pp9 pp9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, pp9Var);
                View view = pp9Var.a;
                view.setPressed(false);
                view.setTag(2131296421, null);
                return;
            case 1:
                super.a(recyclerView, pp9Var);
                pp9Var.a.setPressed(false);
                return;
            case 2:
                super.a(recyclerView, pp9Var);
                View view2 = pp9Var.a;
                view2.setPressed(false);
                view2.setTag(2131296421, null);
                return;
            case 3:
                super.a(recyclerView, pp9Var);
                View view3 = pp9Var.a;
                view3.setPressed(false);
                view3.setBackground(null);
                return;
            case 4:
                super.a(recyclerView, pp9Var);
                pp9Var.a.setPressed(false);
                return;
            case 5:
                super.a(recyclerView, pp9Var);
                pp9Var.a.setPressed(false);
                return;
            case 6:
                super.a(recyclerView, pp9Var);
                pp9Var.a.setPressed(false);
                return;
            case 7:
                super.a(recyclerView, pp9Var);
                pp9Var.a.setPressed(false);
                return;
            case 8:
                cee ceeVar = (cee) this.f;
                super.a(recyclerView, pp9Var);
                View view4 = pp9Var.a;
                view4.setPressed(false);
                if (view4.getBackground() instanceof by9) {
                    by9 by9Var = (by9) view4.getBackground();
                    if (by9Var.c) {
                        by9Var.c = false;
                        by9Var.invalidateSelf();
                    }
                }
                if (ceeVar.M1()) {
                    ceeVar.R1(pp9Var);
                    view4.animate().scaleX(0.5f).scaleY(0.5f).setDuration(200L).setInterpolator(d93.h).start();
                    return;
                }
                return;
            default:
                super.a(recyclerView, pp9Var);
                return;
        }
    }

    @Override
    public final int f(RecyclerView recyclerView, pp9 pp9Var) {
        hba v;
        byte b = this.e;
        int i = 15;
        Object obj = this.f;
        switch (b) {
            case 0:
                if (pp9Var.f != 0) {
                    return 0;
                }
                return b76.m(3, 0);
            case 1:
                yt0 yt0Var = (yt0) obj;
                if (yt0Var.J.L.r1 && yt0Var.n.L(pp9Var.b())) {
                    yt0Var.c.setItemAnimator(yt0Var.e);
                    return b76.m(15, 0);
                }
                return b76.m(0, 0);
            case 2:
                if (pp9Var.f == 4 && ((qh1) pp9Var.a).L) {
                    return b76.m(3, 0);
                }
                return b76.m(0, 0);
            case 3:
                if (pp9Var.f != 5) {
                    return b76.m(0, 0);
                }
                return b76.m(3, 0);
            case 4:
                if (pp9Var.f == 1 && ((qh1) pp9Var.a).L) {
                    return b76.m(3, 0);
                }
                return b76.m(0, 0);
            case 5:
                if (pp9Var.f == 5 && u(pp9Var.b())) {
                    return b76.m(3, 0);
                }
                return b76.m(0, 0);
            case 6:
                yda ydaVar = (yda) obj;
                if (pp9Var.b() >= ydaVar.w && pp9Var.b() < ydaVar.x) {
                    return b76.m(3, 0);
                }
                return b76.m(0, 0);
            case 7:
                int m = b76.m(0, 0);
                s1b s1bVar = ((d1b) obj).y;
                if (s1bVar.r1 && recyclerView.getAdapter() != s1bVar.L && (v = v(pp9Var)) != null && v.b) {
                    return b76.m(3, 0);
                }
                return m;
            case 8:
                cee ceeVar = (cee) obj;
                if (ceeVar.n3 && ceeVar.j3.H(pp9Var.b()) >= 0) {
                    boolean z = ceeVar.i3.o;
                    boolean z2 = ceeVar.m3;
                    if (!z) {
                        if (!z2) {
                            i = 12;
                        }
                    } else if (!z2) {
                        i = 3;
                    }
                    return b76.m(i, 0);
                }
                return b76.m(0, 0);
            default:
                if (((epe) obj).H.S(pp9Var.b())) {
                    return b76.m(12, 0);
                }
                return b76.m(0, 0);
        }
    }

    @Override
    public final boolean l() {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 1:
                return ((yt0) obj).J.L.r1;
            case 2:
            case 3:
            case 7:
            default:
                return super.l();
            case 4:
                return !((pd2) obj).l3.u0;
            case 5:
                return true;
            case 6:
                return ((yda) obj).M.z();
            case 8:
                cee ceeVar = (cee) obj;
                if (ceeVar.n3 && ceeVar.p3) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final void n(Canvas canvas, RecyclerView recyclerView, pp9 pp9Var, float f, float f2, int i, boolean z) {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 8:
                cee ceeVar = (cee) obj;
                if (i != 2 || z || !ceeVar.M1()) {
                    super.n(canvas, recyclerView, pp9Var, f, f2, i, z);
                    if (i == 2 && z) {
                        ceeVar.Q1(pp9Var);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                super.n(canvas, recyclerView, pp9Var, f, f2, i, z);
                ((epe) obj).invalidate();
                return;
            default:
                super.n(canvas, recyclerView, pp9Var, f, f2, i, z);
                return;
        }
    }

    @Override
    public final boolean o(RecyclerView recyclerView, pp9 pp9Var, pp9 pp9Var2) {
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        byte b = this.e;
        Object obj = this.f;
        int i4 = 0;
        switch (b) {
            case 0:
                int b2 = pp9Var.b();
                int b3 = pp9Var2.b();
                y40 y40Var = (y40) obj;
                if (y40Var.n2) {
                    if (b2 <= 0 || b3 <= 0) {
                        return false;
                    }
                    y40Var.o2.c(b2 - 1, b3 - 1);
                } else {
                    y40Var.o2.c(b2, b3);
                }
                y40Var.p2.clear();
                y40Var.p2.addAll(y40Var.o2.c);
                y40Var.s1.j(b2, b3);
                return true;
            case 1:
                tt0 tt0Var = ((yt0) obj).n;
                if (!tt0Var.L(pp9Var.b()) || !tt0Var.L(pp9Var2.b())) {
                    return false;
                }
                int b4 = pp9Var.b();
                int b5 = pp9Var2.b();
                ArrayList arrayList2 = tt0Var.h;
                zob zobVar = tt0Var.e;
                if (zobVar == null || b4 < 0 || b4 >= zobVar.i.size() || b5 < 0 || b5 >= tt0Var.e.i.size()) {
                    return true;
                }
                if (g19.B(tt0Var.e)) {
                    arrayList = new ArrayList();
                    for (int i5 = 0; i5 < tt0Var.e.i.size(); i5++) {
                        arrayList.add(Integer.valueOf(((vh7) tt0Var.e.i.get(i5)).i1()));
                    }
                } else {
                    arrayList = new ArrayList(tt0Var.e.g);
                }
                if (!tt0Var.n) {
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    tt0Var.n = true;
                }
                vh7 vh7Var = (vh7) tt0Var.e.i.get(b4);
                vh7 vh7Var2 = (vh7) tt0Var.e.i.get(b5);
                arrayList.remove(Integer.valueOf(vh7Var.i1()));
                arrayList.add(Utilities.j(b5, arrayList.size(), 0), Integer.valueOf(vh7Var.i1()));
                tt0Var.e.C(arrayList, false);
                tt0Var.j(b4, b5);
                return true;
            case 2:
                if (pp9Var.f == pp9Var2.f) {
                    View view = pp9Var2.a;
                    if (!(view instanceof qh1) || ((qh1) view).L) {
                        zc zcVar = ((uh1) obj).c;
                        int b6 = pp9Var.b();
                        int b7 = pp9Var2.b();
                        int i6 = b6 - 4;
                        int i7 = b7 - 4;
                        uh1 uh1Var = (uh1) zcVar.d;
                        ArrayList arrayList3 = uh1Var.w;
                        if (i6 >= arrayList3.size() || i7 >= arrayList3.size()) {
                            return true;
                        }
                        if (b6 != b7) {
                            uh1Var.d = true;
                        }
                        arrayList3.add(i7, (cgc) arrayList3.remove(i6));
                        zcVar.j(b6, b7);
                        int size = arrayList3.size();
                        int i8 = size + 3;
                        if (b6 != i8 && b7 != i8) {
                            return true;
                        }
                        zcVar.h(b7, 3);
                        if (b7 == i8) {
                            i8 = size + 2;
                        }
                        zcVar.h(i8, 3);
                        return true;
                    }
                }
                return false;
            case 3:
                if (pp9Var.f != pp9Var2.f) {
                    return false;
                }
                ma2 ma2Var = ((oa2) obj).N;
                int b8 = pp9Var.b();
                int b9 = pp9Var2.b();
                oa2 oa2Var = (oa2) ma2Var.e;
                int i9 = oa2Var.I0;
                ey8 ey8Var = oa2Var.C1;
                int i10 = b8 - i9;
                int i11 = b9 - i9;
                if (i10 < 0 || i11 < 0 || i10 >= (i = oa2Var.e0) || i11 >= i) {
                    return true;
                }
                vx8 b10 = ey8Var.b(i10);
                SparseArray sparseArray = ey8Var.a;
                sparseArray.put(i10, ey8Var.b(i11));
                sparseArray.put(i11, b10);
                CharSequence[] charSequenceArr = oa2Var.c0;
                CharSequence charSequence = charSequenceArr[i10];
                charSequenceArr[i10] = charSequenceArr[i11];
                charSequenceArr[i11] = charSequence;
                boolean[] zArr = oa2Var.d0;
                boolean z = zArr[i10];
                zArr[i10] = zArr[i11];
                zArr[i11] = z;
                ma2Var.j(b8, b9);
                return true;
            case 4:
                if (pp9Var.f == pp9Var2.f) {
                    View view2 = pp9Var2.a;
                    if (!(view2 instanceof qh1) || ((qh1) view2).L) {
                        zc zcVar2 = ((pd2) obj).i3;
                        int b11 = pp9Var.b();
                        int b12 = pp9Var2.b();
                        int i12 = b11 - 1;
                        int i13 = b12 - 1;
                        pd2 pd2Var = (pd2) zcVar2.d;
                        qd2 qd2Var = pd2Var.l3;
                        ArrayList arrayList4 = qd2Var.R;
                        if (i12 >= qd2Var.R.size() || i13 >= arrayList4.size()) {
                            return true;
                        }
                        if (b11 != b12) {
                            pd2Var.j3 = true;
                        }
                        arrayList4.set(i12, (cgc) arrayList4.get(i13));
                        arrayList4.set(i13, (cgc) arrayList4.get(i12));
                        zcVar2.j(b11, b12);
                        int size2 = arrayList4.size();
                        if (b11 != size2 && b12 != size2) {
                            return true;
                        }
                        zcVar2.h(b11, 3);
                        zcVar2.h(b12, 3);
                        return true;
                    }
                }
                return false;
            case 5:
                if (pp9Var.f != pp9Var2.f || !u(pp9Var.b()) || !u(pp9Var2.b())) {
                    return false;
                }
                qy8 qy8Var = ((sy8) obj).b;
                int b13 = pp9Var.b();
                int b14 = pp9Var2.b();
                sy8 sy8Var = qy8Var.d;
                int i14 = sy8Var.r0;
                int i15 = b13 - i14;
                int i16 = b14 - i14;
                if (i15 < 0 || i16 < 0 || i15 >= (i2 = sy8Var.H) || i16 >= i2) {
                    return true;
                }
                CharSequence[] charSequenceArr2 = sy8Var.w;
                CharSequence charSequence2 = charSequenceArr2[i15];
                charSequenceArr2[i15] = charSequenceArr2[i16];
                charSequenceArr2[i16] = charSequence2;
                int[] iArr = sy8Var.r;
                if (iArr != null) {
                    int i17 = iArr[i15];
                    iArr[i15] = iArr[i16];
                    iArr[i16] = i17;
                }
                boolean[] zArr2 = sy8Var.x;
                boolean z2 = zArr2[i15];
                zArr2[i15] = zArr2[i16];
                zArr2[i16] = z2;
                qy8Var.j(b13, b14);
                return true;
            case 6:
                int b15 = pp9Var2.b();
                yda ydaVar = (yda) obj;
                ArrayList arrayList5 = ydaVar.e;
                if (b15 >= ydaVar.w && pp9Var2.b() < ydaVar.x) {
                    int b16 = pp9Var.b();
                    int b17 = pp9Var2.b();
                    int i18 = ydaVar.w;
                    int i19 = b16 - i18;
                    int i20 = b17 - i18;
                    arrayList5.indexOf(Integer.valueOf(i19));
                    arrayList5.get(b16 - ydaVar.w);
                    vh7 vh7Var3 = (vh7) arrayList5.get(i19);
                    vh7 vh7Var4 = (vh7) arrayList5.get(i20);
                    arrayList5.set(i19, vh7Var4);
                    arrayList5.set(i20, vh7Var3);
                    cx3 q = cx3.q(ydaVar.d);
                    ArrayList arrayList6 = q.K;
                    int indexOf = arrayList6.indexOf(vh7Var3);
                    int indexOf2 = arrayList6.indexOf(vh7Var4);
                    if (indexOf >= 0 && indexOf2 >= 0) {
                        arrayList6.set(indexOf, vh7Var4);
                        arrayList6.set(indexOf2, vh7Var3);
                    }
                    q.y();
                    ydaVar.c.j(b16, b17);
                }
                return false;
            case 7:
                d1b d1bVar = (d1b) obj;
                ArrayList arrayList7 = d1bVar.f;
                s1b s1bVar = d1bVar.y;
                if (s1bVar.r1 && recyclerView.getAdapter() != s1bVar.L) {
                    hba v = v(pp9Var);
                    hba v2 = v(pp9Var2);
                    if (v != null && v2 != null && v.b && v2.b) {
                        int b18 = pp9Var.b();
                        int b19 = pp9Var2.b();
                        arrayList7.remove(b18);
                        arrayList7.add(b19, v);
                        d1bVar.j(b18, b19);
                        d1bVar.h = true;
                        return true;
                    }
                }
                return false;
            case 8:
                cee ceeVar = (cee) obj;
                wde wdeVar = ceeVar.j3;
                if (wdeVar.H(pp9Var.b()) < 0 || wdeVar.H(pp9Var.b()) != wdeVar.H(pp9Var2.b())) {
                    return false;
                }
                int b20 = pp9Var.b();
                int b21 = pp9Var2.b();
                ArrayList arrayList8 = wdeVar.H;
                if (wdeVar.Q != null) {
                    int H = wdeVar.H(b20);
                    int H2 = wdeVar.H(b21);
                    if (H >= 0 && H == H2) {
                        boolean J = wdeVar.J(b20);
                        boolean J2 = wdeVar.J(b21);
                        arrayList8.add(b21, (lce) arrayList8.remove(b20));
                        wdeVar.j(b20, b21);
                        if (wdeVar.J(b21) != J) {
                            wdeVar.h(b21, 3);
                        }
                        if (wdeVar.J(b20) != J2) {
                            wdeVar.h(b20, 3);
                        }
                        if (wdeVar.P && (i3 = wdeVar.O) != H) {
                            wdeVar.F(i3);
                        }
                        wdeVar.P = true;
                        wdeVar.O = H;
                    }
                }
                ceeVar.T1();
                return true;
            default:
                int b22 = pp9Var.b();
                int b23 = pp9Var2.b();
                epe epeVar = (epe) obj;
                ArrayList arrayList9 = epeVar.h;
                if (!epeVar.H.S(b22) || !epeVar.H.S(b23)) {
                    return false;
                }
                Pattern pattern = Utilities.a;
                Object obj2 = arrayList9.get(b22);
                arrayList9.set(b22, arrayList9.get(b23));
                arrayList9.set(b23, obj2);
                epeVar.y.j(b22, b23);
                ArrayList arrayList10 = new ArrayList();
                int size3 = arrayList9.size();
                while (i4 < size3) {
                    Object obj3 = arrayList9.get(i4);
                    i4++;
                    arrayList10.add(Integer.valueOf(((bpe) obj3).a));
                }
                epeVar.H.X0(arrayList10);
                return true;
        }
    }

    @Override
    public final void p(RecyclerView recyclerView, pp9 pp9Var, pp9 pp9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 2:
            case 8:
                return;
            default:
                super.p(recyclerView, pp9Var, pp9Var2, i, i2, i3);
                return;
        }
    }

    @Override
    public final void q(pp9 pp9Var, int i) {
        boolean z;
        bza bzaVar;
        byte b = this.e;
        Boolean bool = null;
        Object obj = this.f;
        switch (b) {
            case 0:
                g40 g40Var = ((y40) obj).q1;
                if (pp9Var != null) {
                    g40Var.j1(false);
                }
                if (i != 0) {
                    g40Var.P0(false);
                    if (pp9Var != null) {
                        pp9Var.a.setPressed(true);
                    }
                }
                if (pp9Var != null) {
                    View view = pp9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view.setTag(2131296421, bool);
                    return;
                }
                return;
            case 1:
                yt0 yt0Var = (yt0) obj;
                st0 st0Var = yt0Var.c;
                if (pp9Var != null) {
                    st0Var.j1(false);
                }
                if (i == 0) {
                    tt0 tt0Var = yt0Var.n;
                    ArrayList arrayList = tt0Var.h;
                    if (tt0Var.e != null && tt0Var.n) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < tt0Var.e.i.size(); i2++) {
                            arrayList2.add(Integer.valueOf(((vh7) tt0Var.e.i.get(i2)).i1()));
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
                            tt0Var.e.C(arrayList2, true);
                        }
                        tt0Var.n = false;
                    }
                    st0Var.setItemAnimator(null);
                    return;
                }
                st0Var.P0(false);
                if (pp9Var != null) {
                    pp9Var.a.setPressed(true);
                    return;
                }
                return;
            case 2:
                uh1 uh1Var = (uh1) obj;
                if (i == 0) {
                    uh1Var.t0();
                } else {
                    uh1Var.b.P0(false);
                    pp9Var.a.setPressed(true);
                }
                if (pp9Var != null) {
                    View view2 = pp9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view2.setTag(2131296421, bool);
                    return;
                }
                return;
            case 3:
                oa2 oa2Var = (oa2) obj;
                esd esdVar = oa2Var.O;
                if (i != 0) {
                    esdVar.setItemAnimator(oa2Var.P);
                    esdVar.P0(false);
                    pp9Var.a.setPressed(true);
                    qsd.h(ord.b5, oa2Var.c, pp9Var.a);
                    return;
                }
                return;
            case 4:
                pd2 pd2Var = (pd2) obj;
                qd2 qd2Var = pd2Var.l3;
                if (i == 0) {
                    qd2Var.P = false;
                    if (pd2Var.j3) {
                        TLRPC.Chat chat = qd2Var.b0;
                        ArrayList arrayList3 = qd2Var.R;
                        ArrayList arrayList4 = qd2Var.Q;
                        if (chat != null) {
                            pd2Var.j3 = false;
                            ?? tLMethod = new TLMethod();
                            tLMethod.order = new ArrayList<>();
                            TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                            TLRPC.Chat chat2 = qd2Var.b0;
                            tL_inputChannel.channel_id = chat2.id;
                            tL_inputChannel.access_hash = chat2.access_hash;
                            tLMethod.channel = tL_inputChannel;
                            ArrayList<String> arrayList5 = new ArrayList<>();
                            for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                                if (((cgc) arrayList4.get(i4)).active) {
                                    arrayList5.add(((cgc) arrayList4.get(i4)).username);
                                }
                            }
                            for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                if (((cgc) arrayList3.get(i5)).active) {
                                    arrayList5.add(((cgc) arrayList3.get(i5)).username);
                                }
                            }
                            tLMethod.order = arrayList5;
                            qd2Var.getConnectionsManager().sendRequest(tLMethod, new cj2((byte) 0));
                            qd2Var.b0.usernames.clear();
                            qd2Var.b0.usernames.addAll(arrayList4);
                            qd2Var.b0.usernames.addAll(arrayList3);
                            qd2Var.getMessagesController().h4(qd2Var.b0, true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                qd2Var.P = true;
                pd2Var.P0(false);
                pp9Var.a.setPressed(true);
                return;
            case 5:
                if (i != 0) {
                    ((sy8) obj).c.P0(false);
                    pp9Var.a.setPressed(true);
                    return;
                }
                return;
            case 6:
                if (i != 0) {
                    ((yda) obj).b.P0(false);
                    pp9Var.a.setPressed(true);
                    return;
                }
                return;
            case 7:
                d1b d1bVar = (d1b) obj;
                yja yjaVar = d1bVar.n;
                if (pp9Var != null && (bzaVar = d1bVar.s) != null) {
                    bzaVar.j1(false);
                }
                if (i == 0) {
                    an.r(yjaVar);
                    an.i3(yjaVar, 300L);
                    return;
                }
                return;
            case 8:
                cee ceeVar = (cee) obj;
                if (pp9Var != null) {
                    ceeVar.j1(false);
                }
                if (i == 0) {
                    wde wdeVar = ceeVar.j3;
                    if (wdeVar.P) {
                        wdeVar.F(wdeVar.O);
                    }
                    if (ceeVar.o3 != null) {
                        ceeVar.P1();
                        ceeVar.o3 = null;
                        return;
                    }
                    return;
                }
                ceeVar.P0(false);
                if (pp9Var != null) {
                    View view3 = pp9Var.a;
                    view3.setPressed(true);
                    if (view3.getBackground() instanceof by9) {
                        by9 by9Var = (by9) view3.getBackground();
                        if (!by9Var.c) {
                            by9Var.c = true;
                            by9Var.invalidateSelf();
                        }
                    }
                    if (i == 2) {
                        ceeVar.o3 = pp9Var;
                        ceeVar.S1(pp9Var);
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
    public final void r(pp9 pp9Var) {
        byte b = this.e;
    }

    public final boolean u(int i) {
        sy8 sy8Var = (sy8) this.f;
        if (!sy8Var.M || i - sy8Var.r0 >= sy8Var.y) {
            return true;
        }
        return false;
    }

    public final hba v(pp9 pp9Var) {
        int b;
        ArrayList arrayList = ((d1b) this.f).f;
        if (pp9Var != null && (b = pp9Var.b()) >= 0 && b < arrayList.size()) {
            return (hba) arrayList.get(b);
        }
        return null;
    }

    private final void A(pp9 pp9Var) {
    }

    private final void B(pp9 pp9Var) {
    }

    private final void C(pp9 pp9Var) {
    }

    private final void D(pp9 pp9Var) {
    }

    private final void E(pp9 pp9Var) {
    }

    private final void F(pp9 pp9Var) {
    }

    private final void G(pp9 pp9Var) {
    }

    private final void H(pp9 pp9Var) {
    }

    private final void y(pp9 pp9Var) {
    }

    private final void z(pp9 pp9Var) {
    }

    private final void w(RecyclerView recyclerView, pp9 pp9Var, pp9 pp9Var2, int i, int i2, int i3) {
    }

    private final void x(RecyclerView recyclerView, pp9 pp9Var, pp9 pp9Var2, int i, int i2, int i3) {
    }
}
