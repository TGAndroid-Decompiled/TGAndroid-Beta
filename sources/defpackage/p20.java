package defpackage;

import android.graphics.Canvas;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class p20 extends ey5 {
    public final byte e;
    public final Object f;

    public p20(Object obj, byte b) {
        this.e = b;
        this.f = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, od9 od9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, od9Var);
                View view = od9Var.a;
                view.setPressed(false);
                view.setTag(2131296421, null);
                return;
            case 1:
                super.a(recyclerView, od9Var);
                od9Var.a.setPressed(false);
                return;
            case 2:
                super.a(recyclerView, od9Var);
                View view2 = od9Var.a;
                view2.setPressed(false);
                view2.setTag(2131296421, null);
                return;
            case 3:
                super.a(recyclerView, od9Var);
                View view3 = od9Var.a;
                view3.setPressed(false);
                view3.setBackground(null);
                return;
            case 4:
                super.a(recyclerView, od9Var);
                od9Var.a.setPressed(false);
                return;
            case 5:
                super.a(recyclerView, od9Var);
                od9Var.a.setPressed(false);
                return;
            case 6:
                super.a(recyclerView, od9Var);
                od9Var.a.setPressed(false);
                return;
            case 7:
                super.a(recyclerView, od9Var);
                od9Var.a.setPressed(false);
                return;
            case 8:
                pfc pfcVar = (pfc) this.f;
                super.a(recyclerView, od9Var);
                View view4 = od9Var.a;
                view4.setPressed(false);
                if (view4.getBackground() instanceof dm9) {
                    dm9 dm9Var = (dm9) view4.getBackground();
                    if (dm9Var.c) {
                        dm9Var.c = false;
                        dm9Var.invalidateSelf();
                    }
                }
                if (pfcVar.K1()) {
                    pfcVar.P1(od9Var);
                    view4.animate().scaleX(0.5f).scaleY(0.5f).setDuration(200L).setInterpolator(j63.h).start();
                    return;
                }
                return;
            default:
                super.a(recyclerView, od9Var);
                return;
        }
    }

    @Override
    public final int f(RecyclerView recyclerView, od9 od9Var) {
        vy9 v;
        byte b = this.e;
        int i = 15;
        Object obj = this.f;
        switch (b) {
            case 0:
                if (od9Var.f != 0) {
                    return 0;
                }
                return ey5.m(3, 0);
            case 1:
                ds0 ds0Var = (ds0) obj;
                if (ds0Var.a0.H.F1 && ds0Var.w.L(od9Var.b())) {
                    ds0Var.f.setItemAnimator(ds0Var.n);
                    return ey5.m(15, 0);
                }
                return ey5.m(0, 0);
            case 2:
                if (od9Var.f == 4 && ((sf1) od9Var.a).H) {
                    return ey5.m(3, 0);
                }
                return ey5.m(0, 0);
            case 3:
                if (od9Var.f != 5) {
                    return ey5.m(0, 0);
                }
                return ey5.m(3, 0);
            case 4:
                if (od9Var.f == 1 && ((sf1) od9Var.a).H) {
                    return ey5.m(3, 0);
                }
                return ey5.m(0, 0);
            case 5:
                if (od9Var.f == 5 && u(od9Var.b())) {
                    return ey5.m(3, 0);
                }
                return ey5.m(0, 0);
            case 6:
                k1a k1aVar = (k1a) obj;
                if (od9Var.b() >= k1aVar.w && od9Var.b() < k1aVar.x) {
                    return ey5.m(3, 0);
                }
                return ey5.m(0, 0);
            case 7:
                int m = ey5.m(0, 0);
                toa toaVar = ((doa) obj).y;
                if (toaVar.F1 && recyclerView.getAdapter() != toaVar.V && (v = v(od9Var)) != null && v.b) {
                    return ey5.m(3, 0);
                }
                return m;
            case 8:
                pfc pfcVar = (pfc) obj;
                if (pfcVar.k3 && pfcVar.g3.H(od9Var.b()) >= 0) {
                    boolean z = pfcVar.f3.o;
                    boolean z2 = pfcVar.j3;
                    if (!z) {
                        if (!z2) {
                            i = 12;
                        }
                    } else if (!z2) {
                        i = 3;
                    }
                    return ey5.m(i, 0);
                }
                return ey5.m(0, 0);
            default:
                if (((uoc) obj).E.B(od9Var.b())) {
                    return ey5.m(12, 0);
                }
                return ey5.m(0, 0);
        }
    }

    @Override
    public final boolean l() {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 1:
                return ((ds0) obj).a0.H.F1;
            case 5:
                return true;
            case 6:
                return ((k1a) obj).J.x0();
            case 8:
                pfc pfcVar = (pfc) obj;
                if (pfcVar.k3 && pfcVar.m3) {
                    return true;
                }
                return false;
            default:
                return super.l();
        }
    }

    @Override
    public final void n(Canvas canvas, RecyclerView recyclerView, od9 od9Var, float f, float f2, int i, boolean z) {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 8:
                pfc pfcVar = (pfc) obj;
                if (i != 2 || z || !pfcVar.K1()) {
                    super.n(canvas, recyclerView, od9Var, f, f2, i, z);
                    if (i == 2 && z) {
                        pfcVar.O1(od9Var);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                super.n(canvas, recyclerView, od9Var, f, f2, i, z);
                ((uoc) obj).invalidate();
                return;
            default:
                super.n(canvas, recyclerView, od9Var, f, f2, i, z);
                return;
        }
    }

    @Override
    public final boolean o(RecyclerView recyclerView, od9 od9Var, od9 od9Var2) {
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        byte b = this.e;
        Object obj = this.f;
        int i4 = 0;
        switch (b) {
            case 0:
                int b2 = od9Var.b();
                int b3 = od9Var2.b();
                f30 f30Var = (f30) obj;
                if (f30Var.k2) {
                    if (b2 <= 0 || b3 <= 0) {
                        return false;
                    }
                    f30Var.l2.c(b2 - 1, b3 - 1);
                } else {
                    f30Var.l2.c(b2, b3);
                }
                f30Var.m2.clear();
                f30Var.m2.addAll(f30Var.l2.c);
                f30Var.p1.j(b2, b3);
                return true;
            case 1:
                yr0 yr0Var = ((ds0) obj).w;
                if (!yr0Var.L(od9Var.b()) || !yr0Var.L(od9Var2.b())) {
                    return false;
                }
                int b4 = od9Var.b();
                int b5 = od9Var2.b();
                ArrayList arrayList2 = yr0Var.n;
                jbb jbbVar = yr0Var.e;
                if (jbbVar == null || b4 < 0 || b4 >= jbbVar.i.size() || b5 < 0 || b5 >= yr0Var.e.i.size()) {
                    return true;
                }
                if (np8.A(yr0Var.e)) {
                    arrayList = new ArrayList();
                    for (int i5 = 0; i5 < yr0Var.e.i.size(); i5++) {
                        arrayList.add(Integer.valueOf(((s87) yr0Var.e.i.get(i5)).e1()));
                    }
                } else {
                    arrayList = new ArrayList(yr0Var.e.g);
                }
                if (!yr0Var.r) {
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    yr0Var.r = true;
                }
                s87 s87Var = (s87) yr0Var.e.i.get(b4);
                s87 s87Var2 = (s87) yr0Var.e.i.get(b5);
                arrayList.remove(Integer.valueOf(s87Var.e1()));
                arrayList.add(Utilities.j(b5, arrayList.size(), 0), Integer.valueOf(s87Var.e1()));
                yr0Var.e.C(arrayList, false);
                yr0Var.j(b4, b5);
                return true;
            case 2:
                if (od9Var.f == od9Var2.f) {
                    View view = od9Var2.a;
                    if (!(view instanceof sf1) || ((sf1) view).H) {
                        pf1 pf1Var = ((wf1) obj).c;
                        int b6 = od9Var.b();
                        int b7 = od9Var2.b();
                        int i6 = b6 - 4;
                        int i7 = b7 - 4;
                        wf1 wf1Var = pf1Var.c;
                        ArrayList arrayList3 = wf1Var.w;
                        if (i6 >= arrayList3.size() || i7 >= arrayList3.size()) {
                            return true;
                        }
                        if (b6 != b7) {
                            wf1Var.d = true;
                        }
                        arrayList3.add(i7, (TLRPC.TL_username) arrayList3.remove(i6));
                        pf1Var.j(b6, b7);
                        int size = arrayList3.size();
                        int i8 = size + 3;
                        if (b6 != i8 && b7 != i8) {
                            return true;
                        }
                        pf1Var.h(b7, 3);
                        if (b7 == i8) {
                            i8 = size + 2;
                        }
                        pf1Var.h(i8, 3);
                        return true;
                    }
                }
                return false;
            case 3:
                if (od9Var.f != od9Var2.f) {
                    return false;
                }
                p30 p30Var = ((o82) obj).K;
                int b8 = od9Var.b();
                int b9 = od9Var2.b();
                o82 o82Var = (o82) p30Var.e;
                int i9 = o82Var.F0;
                nm8 nm8Var = o82Var.z1;
                int i10 = b8 - i9;
                int i11 = b9 - i9;
                if (i10 < 0 || i11 < 0 || i10 >= (i = o82Var.b0) || i11 >= i) {
                    return true;
                }
                em8 b10 = nm8Var.b(i10);
                SparseArray sparseArray = nm8Var.a;
                sparseArray.put(i10, nm8Var.b(i11));
                sparseArray.put(i11, b10);
                CharSequence[] charSequenceArr = o82Var.W;
                CharSequence charSequence = charSequenceArr[i10];
                charSequenceArr[i10] = charSequenceArr[i11];
                charSequenceArr[i11] = charSequence;
                boolean[] zArr = o82Var.a0;
                boolean z = zArr[i10];
                zArr[i10] = zArr[i11];
                zArr[i11] = z;
                p30Var.j(b8, b9);
                return true;
            case 4:
                if (od9Var.f == od9Var2.f) {
                    View view2 = od9Var2.a;
                    if (!(view2 instanceof sf1) || ((sf1) view2).H) {
                        hb2 hb2Var = ((ib2) obj).f3;
                        int b11 = od9Var.b();
                        int b12 = od9Var2.b();
                        int i12 = b11 - 1;
                        int i13 = b12 - 1;
                        ib2 ib2Var = hb2Var.c;
                        jb2 jb2Var = ib2Var.i3;
                        ArrayList arrayList4 = jb2Var.O;
                        if (i12 >= jb2Var.O.size() || i13 >= arrayList4.size()) {
                            return true;
                        }
                        if (b11 != b12) {
                            ib2Var.g3 = true;
                        }
                        arrayList4.set(i12, (TLRPC.TL_username) arrayList4.get(i13));
                        arrayList4.set(i13, (TLRPC.TL_username) arrayList4.get(i12));
                        hb2Var.j(b11, b12);
                        int size2 = arrayList4.size();
                        if (b11 != size2 && b12 != size2) {
                            return true;
                        }
                        hb2Var.h(b11, 3);
                        hb2Var.h(b12, 3);
                        return true;
                    }
                }
                return false;
            case 5:
                if (od9Var.f != od9Var2.f || !u(od9Var.b()) || !u(od9Var2.b())) {
                    return false;
                }
                zm8 zm8Var = ((bn8) obj).b;
                int b13 = od9Var.b();
                int b14 = od9Var2.b();
                bn8 bn8Var = zm8Var.d;
                int i14 = bn8Var.o0;
                int i15 = b13 - i14;
                int i16 = b14 - i14;
                if (i15 < 0 || i16 < 0 || i15 >= (i2 = bn8Var.E) || i16 >= i2) {
                    return true;
                }
                CharSequence[] charSequenceArr2 = bn8Var.w;
                CharSequence charSequence2 = charSequenceArr2[i15];
                charSequenceArr2[i15] = charSequenceArr2[i16];
                charSequenceArr2[i16] = charSequence2;
                int[] iArr = bn8Var.r;
                if (iArr != null) {
                    int i17 = iArr[i15];
                    iArr[i15] = iArr[i16];
                    iArr[i16] = i17;
                }
                boolean[] zArr2 = bn8Var.x;
                boolean z2 = zArr2[i15];
                zArr2[i15] = zArr2[i16];
                zArr2[i16] = z2;
                zm8Var.j(b13, b14);
                return true;
            case 6:
                int b15 = od9Var2.b();
                k1a k1aVar = (k1a) obj;
                ArrayList arrayList5 = k1aVar.e;
                if (b15 >= k1aVar.w && od9Var2.b() < k1aVar.x) {
                    int b16 = od9Var.b();
                    int b17 = od9Var2.b();
                    int i18 = k1aVar.w;
                    int i19 = b16 - i18;
                    int i20 = b17 - i18;
                    arrayList5.indexOf(Integer.valueOf(i19));
                    arrayList5.get(b16 - k1aVar.w);
                    s87 s87Var3 = (s87) arrayList5.get(i19);
                    s87 s87Var4 = (s87) arrayList5.get(i20);
                    arrayList5.set(i19, s87Var4);
                    arrayList5.set(i20, s87Var3);
                    ms3 q = ms3.q(k1aVar.d);
                    ArrayList arrayList6 = q.H;
                    int indexOf = arrayList6.indexOf(s87Var3);
                    int indexOf2 = arrayList6.indexOf(s87Var4);
                    if (indexOf >= 0 && indexOf2 >= 0) {
                        arrayList6.set(indexOf, s87Var4);
                        arrayList6.set(indexOf2, s87Var3);
                    }
                    q.y();
                    k1aVar.c.j(b16, b17);
                }
                return false;
            case 7:
                doa doaVar = (doa) obj;
                ArrayList arrayList7 = doaVar.f;
                toa toaVar = doaVar.y;
                if (toaVar.F1 && recyclerView.getAdapter() != toaVar.V) {
                    vy9 v = v(od9Var);
                    vy9 v2 = v(od9Var2);
                    if (v != null && v2 != null && v.b && v2.b) {
                        int b18 = od9Var.b();
                        int b19 = od9Var2.b();
                        arrayList7.remove(b18);
                        arrayList7.add(b19, v);
                        doaVar.j(b18, b19);
                        doaVar.h = true;
                        return true;
                    }
                }
                return false;
            case 8:
                pfc pfcVar = (pfc) obj;
                kfc kfcVar = pfcVar.g3;
                if (kfcVar.H(od9Var.b()) < 0 || kfcVar.H(od9Var.b()) != kfcVar.H(od9Var2.b())) {
                    return false;
                }
                int b20 = od9Var.b();
                int b21 = od9Var2.b();
                ArrayList arrayList8 = kfcVar.E;
                if (kfcVar.N != null) {
                    int H = kfcVar.H(b20);
                    int H2 = kfcVar.H(b21);
                    if (H >= 0 && H == H2) {
                        boolean J = kfcVar.J(b20);
                        boolean J2 = kfcVar.J(b21);
                        arrayList8.add(b21, (bec) arrayList8.remove(b20));
                        kfcVar.j(b20, b21);
                        if (kfcVar.J(b21) != J) {
                            kfcVar.h(b21, 3);
                        }
                        if (kfcVar.J(b20) != J2) {
                            kfcVar.h(b20, 3);
                        }
                        if (kfcVar.M && (i3 = kfcVar.L) != H) {
                            kfcVar.F(i3);
                        }
                        kfcVar.M = true;
                        kfcVar.L = H;
                    }
                }
                pfcVar.R1();
                return true;
            default:
                int b22 = od9Var.b();
                int b23 = od9Var2.b();
                uoc uocVar = (uoc) obj;
                ArrayList arrayList9 = uocVar.h;
                if (!uocVar.E.B(b22) || !uocVar.E.B(b23)) {
                    return false;
                }
                Pattern pattern = Utilities.a;
                Object obj2 = arrayList9.get(b22);
                arrayList9.set(b22, arrayList9.get(b23));
                arrayList9.set(b23, obj2);
                uocVar.y.j(b22, b23);
                ArrayList arrayList10 = new ArrayList();
                int size3 = arrayList9.size();
                while (i4 < size3) {
                    Object obj3 = arrayList9.get(i4);
                    i4++;
                    arrayList10.add(Integer.valueOf(((roc) obj3).a));
                }
                uocVar.E.L(arrayList10);
                return true;
        }
    }

    @Override
    public final void p(RecyclerView recyclerView, od9 od9Var, od9 od9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 2:
            case 8:
                return;
            default:
                super.p(recyclerView, od9Var, od9Var2, i, i2, i3);
                return;
        }
    }

    @Override
    public final void q(od9 od9Var, int i) {
        boolean z;
        xla xlaVar;
        byte b = this.e;
        Boolean bool = null;
        Object obj = this.f;
        switch (b) {
            case 0:
                n20 n20Var = ((f30) obj).n1;
                if (od9Var != null) {
                    n20Var.i1(false);
                }
                if (i != 0) {
                    n20Var.M0(false);
                    if (od9Var != null) {
                        od9Var.a.setPressed(true);
                    }
                }
                if (od9Var != null) {
                    View view = od9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view.setTag(2131296421, bool);
                    return;
                }
                return;
            case 1:
                ds0 ds0Var = (ds0) obj;
                vr0 vr0Var = ds0Var.f;
                if (od9Var != null) {
                    vr0Var.i1(false);
                }
                if (i == 0) {
                    yr0 yr0Var = ds0Var.w;
                    ArrayList arrayList = yr0Var.n;
                    if (yr0Var.e != null && yr0Var.r) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < yr0Var.e.i.size(); i2++) {
                            arrayList2.add(Integer.valueOf(((s87) yr0Var.e.i.get(i2)).e1()));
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
                            yr0Var.e.C(arrayList2, true);
                        }
                        yr0Var.r = false;
                    }
                    vr0Var.setItemAnimator(null);
                    return;
                }
                vr0Var.M0(false);
                if (od9Var != null) {
                    od9Var.a.setPressed(true);
                    return;
                }
                return;
            case 2:
                wf1 wf1Var = (wf1) obj;
                if (i == 0) {
                    wf1Var.l0();
                } else {
                    wf1Var.b.M0(false);
                    od9Var.a.setPressed(true);
                }
                if (od9Var != null) {
                    View view2 = od9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view2.setTag(2131296421, bool);
                    return;
                }
                return;
            case 3:
                o82 o82Var = (o82) obj;
                mub mubVar = o82Var.L;
                if (i != 0) {
                    mubVar.setItemAnimator(o82Var.M);
                    mubVar.M0(false);
                    od9Var.a.setPressed(true);
                    uub.h(wtb.h5, o82Var.c, od9Var.a);
                    return;
                }
                return;
            case 4:
                ib2 ib2Var = (ib2) obj;
                jb2 jb2Var = ib2Var.i3;
                if (i == 0) {
                    jb2Var.M = false;
                    if (ib2Var.g3) {
                        TLRPC.Chat chat = jb2Var.Y;
                        ArrayList arrayList3 = jb2Var.O;
                        ArrayList arrayList4 = jb2Var.N;
                        if (chat != null) {
                            ib2Var.g3 = false;
                            TLRPC.TL_channels_reorderUsernames tL_channels_reorderUsernames = new TLRPC.TL_channels_reorderUsernames();
                            TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                            TLRPC.Chat chat2 = jb2Var.Y;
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
                            jb2Var.getConnectionsManager().sendRequest(tL_channels_reorderUsernames, new ng2((byte) 0));
                            jb2Var.Y.usernames.clear();
                            jb2Var.Y.usernames.addAll(arrayList4);
                            jb2Var.Y.usernames.addAll(arrayList3);
                            jb2Var.getMessagesController().Z3(jb2Var.Y, true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                jb2Var.M = true;
                ib2Var.M0(false);
                od9Var.a.setPressed(true);
                return;
            case 5:
                if (i != 0) {
                    ((bn8) obj).c.M0(false);
                    od9Var.a.setPressed(true);
                    return;
                }
                return;
            case 6:
                if (i != 0) {
                    ((k1a) obj).b.M0(false);
                    od9Var.a.setPressed(true);
                    return;
                }
                return;
            case 7:
                doa doaVar = (doa) obj;
                e1a e1aVar = doaVar.n;
                if (od9Var != null && (xlaVar = doaVar.s) != null) {
                    xlaVar.i1(false);
                }
                if (i == 0) {
                    ol.r(e1aVar);
                    ol.e3(e1aVar, 300L);
                    return;
                }
                return;
            case 8:
                pfc pfcVar = (pfc) obj;
                if (od9Var != null) {
                    pfcVar.i1(false);
                }
                if (i == 0) {
                    kfc kfcVar = pfcVar.g3;
                    if (kfcVar.M) {
                        kfcVar.F(kfcVar.L);
                    }
                    if (pfcVar.l3 != null) {
                        pfcVar.N1();
                        pfcVar.l3 = null;
                        return;
                    }
                    return;
                }
                pfcVar.M0(false);
                if (od9Var != null) {
                    View view3 = od9Var.a;
                    view3.setPressed(true);
                    if (view3.getBackground() instanceof dm9) {
                        dm9 dm9Var = (dm9) view3.getBackground();
                        if (!dm9Var.c) {
                            dm9Var.c = true;
                            dm9Var.invalidateSelf();
                        }
                    }
                    if (i == 2) {
                        pfcVar.l3 = od9Var;
                        pfcVar.Q1(od9Var);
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
    public final void r(od9 od9Var) {
        byte b = this.e;
    }

    public final boolean u(int i) {
        bn8 bn8Var = (bn8) this.f;
        if (!bn8Var.J || i - bn8Var.o0 >= bn8Var.y) {
            return true;
        }
        return false;
    }

    public final vy9 v(od9 od9Var) {
        int b;
        ArrayList arrayList = ((doa) this.f).f;
        if (od9Var != null && (b = od9Var.b()) >= 0 && b < arrayList.size()) {
            return (vy9) arrayList.get(b);
        }
        return null;
    }

    private final void A(od9 od9Var) {
    }

    private final void B(od9 od9Var) {
    }

    private final void C(od9 od9Var) {
    }

    private final void D(od9 od9Var) {
    }

    private final void E(od9 od9Var) {
    }

    private final void F(od9 od9Var) {
    }

    private final void G(od9 od9Var) {
    }

    private final void H(od9 od9Var) {
    }

    private final void y(od9 od9Var) {
    }

    private final void z(od9 od9Var) {
    }

    private final void w(RecyclerView recyclerView, od9 od9Var, od9 od9Var2, int i, int i2, int i3) {
    }

    private final void x(RecyclerView recyclerView, od9 od9Var, od9 od9Var2, int i, int i2, int i3) {
    }
}
