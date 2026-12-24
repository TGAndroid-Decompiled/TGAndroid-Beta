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
public final class k40 extends j76 {
    public final byte e;
    public final Object f;

    public k40(Object obj, byte b) {
        this.e = b;
        this.f = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, vp9 vp9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, vp9Var);
                View view = vp9Var.a;
                view.setPressed(false);
                view.setTag(2131296421, null);
                return;
            case 1:
                super.a(recyclerView, vp9Var);
                vp9Var.a.setPressed(false);
                return;
            case 2:
                super.a(recyclerView, vp9Var);
                View view2 = vp9Var.a;
                view2.setPressed(false);
                view2.setTag(2131296421, null);
                return;
            case 3:
                super.a(recyclerView, vp9Var);
                View view3 = vp9Var.a;
                view3.setPressed(false);
                view3.setBackground(null);
                return;
            case 4:
                super.a(recyclerView, vp9Var);
                vp9Var.a.setPressed(false);
                return;
            case 5:
                super.a(recyclerView, vp9Var);
                vp9Var.a.setPressed(false);
                return;
            case 6:
                super.a(recyclerView, vp9Var);
                vp9Var.a.setPressed(false);
                return;
            case 7:
                super.a(recyclerView, vp9Var);
                vp9Var.a.setPressed(false);
                return;
            case 8:
                yuc yucVar = (yuc) this.f;
                super.a(recyclerView, vp9Var);
                View view4 = vp9Var.a;
                view4.setPressed(false);
                if (view4.getBackground() instanceof iy9) {
                    iy9 iy9Var = (iy9) view4.getBackground();
                    if (iy9Var.c) {
                        iy9Var.c = false;
                        iy9Var.invalidateSelf();
                    }
                }
                if (yucVar.L1()) {
                    yucVar.Q1(vp9Var);
                    view4.animate().scaleX(0.5f).scaleY(0.5f).setDuration(200L).setInterpolator(m93.h).start();
                    return;
                }
                return;
            default:
                super.a(recyclerView, vp9Var);
                return;
        }
    }

    @Override
    public final int f(RecyclerView recyclerView, vp9 vp9Var) {
        pba v;
        byte b = this.e;
        int i = 15;
        Object obj = this.f;
        switch (b) {
            case 0:
                if (vp9Var.f != 0) {
                    return 0;
                }
                return j76.m(3, 0);
            case 1:
                du0 du0Var = (du0) obj;
                if (du0Var.J.L.r1 && du0Var.n.L(vp9Var.b())) {
                    du0Var.c.setItemAnimator(du0Var.e);
                    return j76.m(15, 0);
                }
                return j76.m(0, 0);
            case 2:
                if (vp9Var.f == 4 && ((wh1) vp9Var.a).L) {
                    return j76.m(3, 0);
                }
                return j76.m(0, 0);
            case 3:
                if (vp9Var.f != 5) {
                    return j76.m(0, 0);
                }
                return j76.m(3, 0);
            case 4:
                if (vp9Var.f == 1 && ((wh1) vp9Var.a).L) {
                    return j76.m(3, 0);
                }
                return j76.m(0, 0);
            case 5:
                if (vp9Var.f == 5 && u(vp9Var.b())) {
                    return j76.m(3, 0);
                }
                return j76.m(0, 0);
            case 6:
                gea geaVar = (gea) obj;
                if (vp9Var.b() >= geaVar.w && vp9Var.b() < geaVar.x) {
                    return j76.m(3, 0);
                }
                return j76.m(0, 0);
            case 7:
                int m = j76.m(0, 0);
                a2b a2bVar = ((l1b) obj).y;
                if (a2bVar.r1 && recyclerView.getAdapter() != a2bVar.L && (v = v(vp9Var)) != null && v.b) {
                    return j76.m(3, 0);
                }
                return m;
            case 8:
                yuc yucVar = (yuc) obj;
                if (yucVar.n3 && yucVar.j3.H(vp9Var.b()) >= 0) {
                    boolean z = yucVar.i3.o;
                    boolean z2 = yucVar.m3;
                    if (!z) {
                        if (!z2) {
                            i = 12;
                        }
                    } else if (!z2) {
                        i = 3;
                    }
                    return j76.m(i, 0);
                }
                return j76.m(0, 0);
            default:
                if (((y5d) obj).H.j(vp9Var.b())) {
                    return j76.m(12, 0);
                }
                return j76.m(0, 0);
        }
    }

    @Override
    public final boolean l() {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 1:
                return ((du0) obj).J.L.r1;
            case 2:
            case 3:
            case 7:
            default:
                return super.l();
            case 4:
                return !((xd2) obj).l3.u0;
            case 5:
                return true;
            case 6:
                return ((gea) obj).M.r();
            case 8:
                yuc yucVar = (yuc) obj;
                if (yucVar.n3 && yucVar.p3) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final void n(Canvas canvas, RecyclerView recyclerView, vp9 vp9Var, float f, float f2, int i, boolean z) {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 8:
                yuc yucVar = (yuc) obj;
                if (i != 2 || z || !yucVar.L1()) {
                    super.n(canvas, recyclerView, vp9Var, f, f2, i, z);
                    if (i == 2 && z) {
                        yucVar.P1(vp9Var);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                super.n(canvas, recyclerView, vp9Var, f, f2, i, z);
                ((y5d) obj).invalidate();
                return;
            default:
                super.n(canvas, recyclerView, vp9Var, f, f2, i, z);
                return;
        }
    }

    @Override
    public final boolean o(RecyclerView recyclerView, vp9 vp9Var, vp9 vp9Var2) {
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        byte b = this.e;
        Object obj = this.f;
        int i4 = 0;
        switch (b) {
            case 0:
                int b2 = vp9Var.b();
                int b3 = vp9Var2.b();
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
                yt0 yt0Var = ((du0) obj).n;
                if (!yt0Var.L(vp9Var.b()) || !yt0Var.L(vp9Var2.b())) {
                    return false;
                }
                int b4 = vp9Var.b();
                int b5 = vp9Var2.b();
                ArrayList arrayList2 = yt0Var.h;
                gpb gpbVar = yt0Var.e;
                if (gpbVar == null || b4 < 0 || b4 >= gpbVar.i.size() || b5 < 0 || b5 >= yt0Var.e.i.size()) {
                    return true;
                }
                if (j19.B(yt0Var.e)) {
                    arrayList = new ArrayList();
                    for (int i5 = 0; i5 < yt0Var.e.i.size(); i5++) {
                        arrayList.add(Integer.valueOf(((fi7) yt0Var.e.i.get(i5)).i1()));
                    }
                } else {
                    arrayList = new ArrayList(yt0Var.e.g);
                }
                if (!yt0Var.n) {
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    yt0Var.n = true;
                }
                fi7 fi7Var = (fi7) yt0Var.e.i.get(b4);
                fi7 fi7Var2 = (fi7) yt0Var.e.i.get(b5);
                arrayList.remove(Integer.valueOf(fi7Var.i1()));
                arrayList.add(Utilities.j(b5, arrayList.size(), 0), Integer.valueOf(fi7Var.i1()));
                yt0Var.e.C(arrayList, false);
                yt0Var.j(b4, b5);
                return true;
            case 2:
                if (vp9Var.f == vp9Var2.f) {
                    View view = vp9Var2.a;
                    if (!(view instanceof wh1) || ((wh1) view).L) {
                        th1 th1Var = ((ai1) obj).c;
                        int b6 = vp9Var.b();
                        int b7 = vp9Var2.b();
                        int i6 = b6 - 4;
                        int i7 = b7 - 4;
                        ai1 ai1Var = th1Var.c;
                        ArrayList arrayList3 = ai1Var.w;
                        if (i6 >= arrayList3.size() || i7 >= arrayList3.size()) {
                            return true;
                        }
                        if (b6 != b7) {
                            ai1Var.d = true;
                        }
                        arrayList3.add(i7, (TLRPC.TL_username) arrayList3.remove(i6));
                        th1Var.j(b6, b7);
                        int size = arrayList3.size();
                        int i8 = size + 3;
                        if (b6 != i8 && b7 != i8) {
                            return true;
                        }
                        th1Var.h(b7, 3);
                        if (b7 == i8) {
                            i8 = size + 2;
                        }
                        th1Var.h(i8, 3);
                        return true;
                    }
                }
                return false;
            case 3:
                if (vp9Var.f != vp9Var2.f) {
                    return false;
                }
                ta2 ta2Var = ((va2) obj).N;
                int b8 = vp9Var.b();
                int b9 = vp9Var2.b();
                va2 va2Var = (va2) ta2Var.e;
                int i9 = va2Var.I0;
                jy8 jy8Var = va2Var.C1;
                int i10 = b8 - i9;
                int i11 = b9 - i9;
                if (i10 < 0 || i11 < 0 || i10 >= (i = va2Var.e0) || i11 >= i) {
                    return true;
                }
                ay8 b10 = jy8Var.b(i10);
                SparseArray sparseArray = jy8Var.a;
                sparseArray.put(i10, jy8Var.b(i11));
                sparseArray.put(i11, b10);
                CharSequence[] charSequenceArr = va2Var.c0;
                CharSequence charSequence = charSequenceArr[i10];
                charSequenceArr[i10] = charSequenceArr[i11];
                charSequenceArr[i11] = charSequence;
                boolean[] zArr = va2Var.d0;
                boolean z = zArr[i10];
                zArr[i10] = zArr[i11];
                zArr[i11] = z;
                ta2Var.j(b8, b9);
                return true;
            case 4:
                if (vp9Var.f == vp9Var2.f) {
                    View view2 = vp9Var2.a;
                    if (!(view2 instanceof wh1) || ((wh1) view2).L) {
                        wd2 wd2Var = ((xd2) obj).i3;
                        int b11 = vp9Var.b();
                        int b12 = vp9Var2.b();
                        int i12 = b11 - 1;
                        int i13 = b12 - 1;
                        xd2 xd2Var = wd2Var.c;
                        yd2 yd2Var = xd2Var.l3;
                        ArrayList arrayList4 = yd2Var.R;
                        if (i12 >= yd2Var.R.size() || i13 >= arrayList4.size()) {
                            return true;
                        }
                        if (b11 != b12) {
                            xd2Var.j3 = true;
                        }
                        arrayList4.set(i12, (TLRPC.TL_username) arrayList4.get(i13));
                        arrayList4.set(i13, (TLRPC.TL_username) arrayList4.get(i12));
                        wd2Var.j(b11, b12);
                        int size2 = arrayList4.size();
                        if (b11 != size2 && b12 != size2) {
                            return true;
                        }
                        wd2Var.h(b11, 3);
                        wd2Var.h(b12, 3);
                        return true;
                    }
                }
                return false;
            case 5:
                if (vp9Var.f != vp9Var2.f || !u(vp9Var.b()) || !u(vp9Var2.b())) {
                    return false;
                }
                vy8 vy8Var = ((xy8) obj).b;
                int b13 = vp9Var.b();
                int b14 = vp9Var2.b();
                xy8 xy8Var = vy8Var.d;
                int i14 = xy8Var.r0;
                int i15 = b13 - i14;
                int i16 = b14 - i14;
                if (i15 < 0 || i16 < 0 || i15 >= (i2 = xy8Var.H) || i16 >= i2) {
                    return true;
                }
                CharSequence[] charSequenceArr2 = xy8Var.w;
                CharSequence charSequence2 = charSequenceArr2[i15];
                charSequenceArr2[i15] = charSequenceArr2[i16];
                charSequenceArr2[i16] = charSequence2;
                int[] iArr = xy8Var.r;
                if (iArr != null) {
                    int i17 = iArr[i15];
                    iArr[i15] = iArr[i16];
                    iArr[i16] = i17;
                }
                boolean[] zArr2 = xy8Var.x;
                boolean z2 = zArr2[i15];
                zArr2[i15] = zArr2[i16];
                zArr2[i16] = z2;
                vy8Var.j(b13, b14);
                return true;
            case 6:
                int b15 = vp9Var2.b();
                gea geaVar = (gea) obj;
                ArrayList arrayList5 = geaVar.e;
                if (b15 >= geaVar.w && vp9Var2.b() < geaVar.x) {
                    int b16 = vp9Var.b();
                    int b17 = vp9Var2.b();
                    int i18 = geaVar.w;
                    int i19 = b16 - i18;
                    int i20 = b17 - i18;
                    arrayList5.indexOf(Integer.valueOf(i19));
                    arrayList5.get(b16 - geaVar.w);
                    fi7 fi7Var3 = (fi7) arrayList5.get(i19);
                    fi7 fi7Var4 = (fi7) arrayList5.get(i20);
                    arrayList5.set(i19, fi7Var4);
                    arrayList5.set(i20, fi7Var3);
                    ix3 q = ix3.q(geaVar.d);
                    ArrayList arrayList6 = q.K;
                    int indexOf = arrayList6.indexOf(fi7Var3);
                    int indexOf2 = arrayList6.indexOf(fi7Var4);
                    if (indexOf >= 0 && indexOf2 >= 0) {
                        arrayList6.set(indexOf, fi7Var4);
                        arrayList6.set(indexOf2, fi7Var3);
                    }
                    q.y();
                    geaVar.c.j(b16, b17);
                }
                return false;
            case 7:
                l1b l1bVar = (l1b) obj;
                ArrayList arrayList7 = l1bVar.f;
                a2b a2bVar = l1bVar.y;
                if (a2bVar.r1 && recyclerView.getAdapter() != a2bVar.L) {
                    pba v = v(vp9Var);
                    pba v2 = v(vp9Var2);
                    if (v != null && v2 != null && v.b && v2.b) {
                        int b18 = vp9Var.b();
                        int b19 = vp9Var2.b();
                        arrayList7.remove(b18);
                        arrayList7.add(b19, v);
                        l1bVar.j(b18, b19);
                        l1bVar.h = true;
                        return true;
                    }
                }
                return false;
            case 8:
                yuc yucVar = (yuc) obj;
                suc sucVar = yucVar.j3;
                if (sucVar.H(vp9Var.b()) < 0 || sucVar.H(vp9Var.b()) != sucVar.H(vp9Var2.b())) {
                    return false;
                }
                int b20 = vp9Var.b();
                int b21 = vp9Var2.b();
                ArrayList arrayList8 = sucVar.H;
                if (sucVar.Q != null) {
                    int H = sucVar.H(b20);
                    int H2 = sucVar.H(b21);
                    if (H >= 0 && H == H2) {
                        boolean J = sucVar.J(b20);
                        boolean J2 = sucVar.J(b21);
                        arrayList8.add(b21, (htc) arrayList8.remove(b20));
                        sucVar.j(b20, b21);
                        if (sucVar.J(b21) != J) {
                            sucVar.h(b21, 3);
                        }
                        if (sucVar.J(b20) != J2) {
                            sucVar.h(b20, 3);
                        }
                        if (sucVar.P && (i3 = sucVar.O) != H) {
                            sucVar.F(i3);
                        }
                        sucVar.P = true;
                        sucVar.O = H;
                    }
                }
                yucVar.S1();
                return true;
            default:
                int b22 = vp9Var.b();
                int b23 = vp9Var2.b();
                y5d y5dVar = (y5d) obj;
                ArrayList arrayList9 = y5dVar.h;
                if (!y5dVar.H.j(b22) || !y5dVar.H.j(b23)) {
                    return false;
                }
                Pattern pattern = Utilities.a;
                Object obj2 = arrayList9.get(b22);
                arrayList9.set(b22, arrayList9.get(b23));
                arrayList9.set(b23, obj2);
                y5dVar.y.j(b22, b23);
                ArrayList arrayList10 = new ArrayList();
                int size3 = arrayList9.size();
                while (i4 < size3) {
                    Object obj3 = arrayList9.get(i4);
                    i4++;
                    arrayList10.add(Integer.valueOf(((v5d) obj3).a));
                }
                y5dVar.H.x(arrayList10);
                return true;
        }
    }

    @Override
    public final void p(RecyclerView recyclerView, vp9 vp9Var, vp9 vp9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 2:
            case 8:
                return;
            default:
                super.p(recyclerView, vp9Var, vp9Var2, i, i2, i3);
                return;
        }
    }

    @Override
    public final void q(vp9 vp9Var, int i) {
        boolean z;
        kza kzaVar;
        byte b = this.e;
        Boolean bool = null;
        Object obj = this.f;
        switch (b) {
            case 0:
                i40 i40Var = ((a50) obj).q1;
                if (vp9Var != null) {
                    i40Var.j1(false);
                }
                if (i != 0) {
                    i40Var.P0(false);
                    if (vp9Var != null) {
                        vp9Var.a.setPressed(true);
                    }
                }
                if (vp9Var != null) {
                    View view = vp9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view.setTag(2131296421, bool);
                    return;
                }
                return;
            case 1:
                du0 du0Var = (du0) obj;
                xt0 xt0Var = du0Var.c;
                if (vp9Var != null) {
                    xt0Var.j1(false);
                }
                if (i == 0) {
                    yt0 yt0Var = du0Var.n;
                    ArrayList arrayList = yt0Var.h;
                    if (yt0Var.e != null && yt0Var.n) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < yt0Var.e.i.size(); i2++) {
                            arrayList2.add(Integer.valueOf(((fi7) yt0Var.e.i.get(i2)).i1()));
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
                            yt0Var.e.C(arrayList2, true);
                        }
                        yt0Var.n = false;
                    }
                    xt0Var.setItemAnimator(null);
                    return;
                }
                xt0Var.P0(false);
                if (vp9Var != null) {
                    vp9Var.a.setPressed(true);
                    return;
                }
                return;
            case 2:
                ai1 ai1Var = (ai1) obj;
                if (i == 0) {
                    ai1Var.s0();
                } else {
                    ai1Var.b.P0(false);
                    vp9Var.a.setPressed(true);
                }
                if (vp9Var != null) {
                    View view2 = vp9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view2.setTag(2131296421, bool);
                    return;
                }
                return;
            case 3:
                va2 va2Var = (va2) obj;
                b9c b9cVar = va2Var.O;
                if (i != 0) {
                    b9cVar.setItemAnimator(va2Var.P);
                    b9cVar.P0(false);
                    vp9Var.a.setPressed(true);
                    n9c.h(l8c.b5, va2Var.c, vp9Var.a);
                    return;
                }
                return;
            case 4:
                xd2 xd2Var = (xd2) obj;
                yd2 yd2Var = xd2Var.l3;
                if (i == 0) {
                    yd2Var.P = false;
                    if (xd2Var.j3) {
                        TLRPC.Chat chat = yd2Var.b0;
                        ArrayList arrayList3 = yd2Var.R;
                        ArrayList arrayList4 = yd2Var.Q;
                        if (chat != null) {
                            xd2Var.j3 = false;
                            TLMethod_channels_reorderUsernames tLMethod_channels_reorderUsernames = new TLMethod_channels_reorderUsernames();
                            TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                            TLRPC.Chat chat2 = yd2Var.b0;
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
                            yd2Var.getConnectionsManager().sendRequest(tLMethod_channels_reorderUsernames, new lj2((byte) 0));
                            yd2Var.b0.usernames.clear();
                            yd2Var.b0.usernames.addAll(arrayList4);
                            yd2Var.b0.usernames.addAll(arrayList3);
                            yd2Var.getMessagesController().f4(yd2Var.b0, true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                yd2Var.P = true;
                xd2Var.P0(false);
                vp9Var.a.setPressed(true);
                return;
            case 5:
                if (i != 0) {
                    ((xy8) obj).c.P0(false);
                    vp9Var.a.setPressed(true);
                    return;
                }
                return;
            case 6:
                if (i != 0) {
                    ((gea) obj).b.P0(false);
                    vp9Var.a.setPressed(true);
                    return;
                }
                return;
            case 7:
                l1b l1bVar = (l1b) obj;
                fka fkaVar = l1bVar.n;
                if (vp9Var != null && (kzaVar = l1bVar.s) != null) {
                    kzaVar.j1(false);
                }
                if (i == 0) {
                    cn.r(fkaVar);
                    cn.h3(fkaVar, 300L);
                    return;
                }
                return;
            case 8:
                yuc yucVar = (yuc) obj;
                if (vp9Var != null) {
                    yucVar.j1(false);
                }
                if (i == 0) {
                    suc sucVar = yucVar.j3;
                    if (sucVar.P) {
                        sucVar.F(sucVar.O);
                    }
                    if (yucVar.o3 != null) {
                        yucVar.O1();
                        yucVar.o3 = null;
                        return;
                    }
                    return;
                }
                yucVar.P0(false);
                if (vp9Var != null) {
                    View view3 = vp9Var.a;
                    view3.setPressed(true);
                    if (view3.getBackground() instanceof iy9) {
                        iy9 iy9Var = (iy9) view3.getBackground();
                        if (!iy9Var.c) {
                            iy9Var.c = true;
                            iy9Var.invalidateSelf();
                        }
                    }
                    if (i == 2) {
                        yucVar.o3 = vp9Var;
                        yucVar.R1(vp9Var);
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
    public final void r(vp9 vp9Var) {
        byte b = this.e;
    }

    public final boolean u(int i) {
        xy8 xy8Var = (xy8) this.f;
        if (!xy8Var.M || i - xy8Var.r0 >= xy8Var.y) {
            return true;
        }
        return false;
    }

    public final pba v(vp9 vp9Var) {
        int b;
        ArrayList arrayList = ((l1b) this.f).f;
        if (vp9Var != null && (b = vp9Var.b()) >= 0 && b < arrayList.size()) {
            return (pba) arrayList.get(b);
        }
        return null;
    }

    private final void A(vp9 vp9Var) {
    }

    private final void B(vp9 vp9Var) {
    }

    private final void C(vp9 vp9Var) {
    }

    private final void D(vp9 vp9Var) {
    }

    private final void E(vp9 vp9Var) {
    }

    private final void F(vp9 vp9Var) {
    }

    private final void G(vp9 vp9Var) {
    }

    private final void H(vp9 vp9Var) {
    }

    private final void y(vp9 vp9Var) {
    }

    private final void z(vp9 vp9Var) {
    }

    private final void w(RecyclerView recyclerView, vp9 vp9Var, vp9 vp9Var2, int i, int i2, int i3) {
    }

    private final void x(RecyclerView recyclerView, vp9 vp9Var, vp9 vp9Var2, int i, int i2, int i3) {
    }
}
