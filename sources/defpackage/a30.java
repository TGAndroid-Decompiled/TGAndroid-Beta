package defpackage;

import android.graphics.Canvas;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class a30 extends zz5 {
    public final byte e;
    public final Object f;

    public a30(Object obj, byte b) {
        this.e = b;
        this.f = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, ig9 ig9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, ig9Var);
                View view = ig9Var.a;
                view.setPressed(false);
                view.setTag(2131296421, null);
                return;
            case 1:
                super.a(recyclerView, ig9Var);
                ig9Var.a.setPressed(false);
                return;
            case 2:
                super.a(recyclerView, ig9Var);
                View view2 = ig9Var.a;
                view2.setPressed(false);
                view2.setTag(2131296421, null);
                return;
            case 3:
                super.a(recyclerView, ig9Var);
                View view3 = ig9Var.a;
                view3.setPressed(false);
                view3.setBackground(null);
                return;
            case 4:
                super.a(recyclerView, ig9Var);
                ig9Var.a.setPressed(false);
                return;
            case 5:
                super.a(recyclerView, ig9Var);
                ig9Var.a.setPressed(false);
                return;
            case 6:
                super.a(recyclerView, ig9Var);
                ig9Var.a.setPressed(false);
                return;
            case 7:
                super.a(recyclerView, ig9Var);
                ig9Var.a.setPressed(false);
                return;
            case 8:
                gic gicVar = (gic) this.f;
                super.a(recyclerView, ig9Var);
                View view4 = ig9Var.a;
                view4.setPressed(false);
                if (view4.getBackground() instanceof po9) {
                    po9 po9Var = (po9) view4.getBackground();
                    if (po9Var.c) {
                        po9Var.c = false;
                        po9Var.invalidateSelf();
                    }
                }
                if (gicVar.K1()) {
                    gicVar.P1(ig9Var);
                    view4.animate().scaleX(0.5f).scaleY(0.5f).setDuration(200L).setInterpolator(t63.h).start();
                    return;
                }
                return;
            default:
                super.a(recyclerView, ig9Var);
                return;
        }
    }

    @Override
    public final int f(RecyclerView recyclerView, ig9 ig9Var) {
        j1a v;
        byte b = this.e;
        int i = 15;
        Object obj = this.f;
        switch (b) {
            case 0:
                if (ig9Var.f != 0) {
                    return 0;
                }
                return zz5.m(3, 0);
            case 1:
                os0 os0Var = (os0) obj;
                if (os0Var.a0.H.F1 && os0Var.w.L(ig9Var.b())) {
                    os0Var.f.setItemAnimator(os0Var.n);
                    return zz5.m(15, 0);
                }
                return zz5.m(0, 0);
            case 2:
                if (ig9Var.f == 4 && ((cg1) ig9Var.a).H) {
                    return zz5.m(3, 0);
                }
                return zz5.m(0, 0);
            case 3:
                if (ig9Var.f != 5) {
                    return zz5.m(0, 0);
                }
                return zz5.m(3, 0);
            case 4:
                if (ig9Var.f == 1 && ((cg1) ig9Var.a).H) {
                    return zz5.m(3, 0);
                }
                return zz5.m(0, 0);
            case 5:
                if (ig9Var.f == 5 && u(ig9Var.b())) {
                    return zz5.m(3, 0);
                }
                return zz5.m(0, 0);
            case 6:
                y3a y3aVar = (y3a) obj;
                if (ig9Var.b() >= y3aVar.w && ig9Var.b() < y3aVar.x) {
                    return zz5.m(3, 0);
                }
                return zz5.m(0, 0);
            case 7:
                int m = zz5.m(0, 0);
                kra kraVar = ((vqa) obj).y;
                if (kraVar.F1 && recyclerView.getAdapter() != kraVar.V && (v = v(ig9Var)) != null && v.b) {
                    return zz5.m(3, 0);
                }
                return m;
            case 8:
                gic gicVar = (gic) obj;
                if (gicVar.l3 && gicVar.h3.H(ig9Var.b()) >= 0) {
                    boolean z = gicVar.g3.o;
                    boolean z2 = gicVar.k3;
                    if (!z) {
                        if (!z2) {
                            i = 12;
                        }
                    } else if (!z2) {
                        i = 3;
                    }
                    return zz5.m(i, 0);
                }
                return zz5.m(0, 0);
            default:
                if (((lrc) obj).E.z(ig9Var.b())) {
                    return zz5.m(12, 0);
                }
                return zz5.m(0, 0);
        }
    }

    @Override
    public final boolean l() {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 1:
                return ((os0) obj).a0.H.F1;
            case 5:
                return true;
            case 6:
                return ((y3a) obj).J.x();
            case 8:
                gic gicVar = (gic) obj;
                if (gicVar.l3 && gicVar.n3) {
                    return true;
                }
                return false;
            default:
                return super.l();
        }
    }

    @Override
    public final void n(Canvas canvas, RecyclerView recyclerView, ig9 ig9Var, float f, float f2, int i, boolean z) {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 8:
                gic gicVar = (gic) obj;
                if (i != 2 || z || !gicVar.K1()) {
                    super.n(canvas, recyclerView, ig9Var, f, f2, i, z);
                    if (i == 2 && z) {
                        gicVar.O1(ig9Var);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                super.n(canvas, recyclerView, ig9Var, f, f2, i, z);
                ((lrc) obj).invalidate();
                return;
            default:
                super.n(canvas, recyclerView, ig9Var, f, f2, i, z);
                return;
        }
    }

    @Override
    public final boolean o(RecyclerView recyclerView, ig9 ig9Var, ig9 ig9Var2) {
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        byte b = this.e;
        Object obj = this.f;
        int i4 = 0;
        switch (b) {
            case 0:
                int b2 = ig9Var.b();
                int b3 = ig9Var2.b();
                q30 q30Var = (q30) obj;
                if (q30Var.k2) {
                    if (b2 <= 0 || b3 <= 0) {
                        return false;
                    }
                    q30Var.l2.c(b2 - 1, b3 - 1);
                } else {
                    q30Var.l2.c(b2, b3);
                }
                q30Var.m2.clear();
                q30Var.m2.addAll(q30Var.l2.c);
                q30Var.p1.j(b2, b3);
                return true;
            case 1:
                js0 js0Var = ((os0) obj).w;
                if (!js0Var.L(ig9Var.b()) || !js0Var.L(ig9Var2.b())) {
                    return false;
                }
                int b4 = ig9Var.b();
                int b5 = ig9Var2.b();
                ArrayList arrayList2 = js0Var.n;
                eeb eebVar = js0Var.e;
                if (eebVar == null || b4 < 0 || b4 >= eebVar.i.size() || b5 < 0 || b5 >= js0Var.e.i.size()) {
                    return true;
                }
                if (js8.A(js0Var.e)) {
                    arrayList = new ArrayList();
                    for (int i5 = 0; i5 < js0Var.e.i.size(); i5++) {
                        arrayList.add(Integer.valueOf(((pa7) js0Var.e.i.get(i5)).f1()));
                    }
                } else {
                    arrayList = new ArrayList(js0Var.e.g);
                }
                if (!js0Var.r) {
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    js0Var.r = true;
                }
                pa7 pa7Var = (pa7) js0Var.e.i.get(b4);
                pa7 pa7Var2 = (pa7) js0Var.e.i.get(b5);
                arrayList.remove(Integer.valueOf(pa7Var.f1()));
                arrayList.add(Utilities.j(b5, arrayList.size(), 0), Integer.valueOf(pa7Var.f1()));
                js0Var.e.C(arrayList, false);
                js0Var.j(b4, b5);
                return true;
            case 2:
                if (ig9Var.f == ig9Var2.f) {
                    View view = ig9Var2.a;
                    if (!(view instanceof cg1) || ((cg1) view).H) {
                        zf1 zf1Var = ((gg1) obj).c;
                        int b6 = ig9Var.b();
                        int b7 = ig9Var2.b();
                        int i6 = b6 - 4;
                        int i7 = b7 - 4;
                        gg1 gg1Var = zf1Var.c;
                        ArrayList arrayList3 = gg1Var.w;
                        if (i6 >= arrayList3.size() || i7 >= arrayList3.size()) {
                            return true;
                        }
                        if (b6 != b7) {
                            gg1Var.d = true;
                        }
                        arrayList3.add(i7, (TLRPC.TL_username) arrayList3.remove(i6));
                        zf1Var.j(b6, b7);
                        int size = arrayList3.size();
                        int i8 = size + 3;
                        if (b6 != i8 && b7 != i8) {
                            return true;
                        }
                        zf1Var.h(b7, 3);
                        if (b7 == i8) {
                            i8 = size + 2;
                        }
                        zf1Var.h(i8, 3);
                        return true;
                    }
                }
                return false;
            case 3:
                if (ig9Var.f != ig9Var2.f) {
                    return false;
                }
                a40 a40Var = ((x82) obj).K;
                int b8 = ig9Var.b();
                int b9 = ig9Var2.b();
                x82 x82Var = (x82) a40Var.e;
                int i9 = x82Var.F0;
                jp8 jp8Var = x82Var.z1;
                int i10 = b8 - i9;
                int i11 = b9 - i9;
                if (i10 < 0 || i11 < 0 || i10 >= (i = x82Var.b0) || i11 >= i) {
                    return true;
                }
                ap8 b10 = jp8Var.b(i10);
                SparseArray sparseArray = jp8Var.a;
                sparseArray.put(i10, jp8Var.b(i11));
                sparseArray.put(i11, b10);
                CharSequence[] charSequenceArr = x82Var.W;
                CharSequence charSequence = charSequenceArr[i10];
                charSequenceArr[i10] = charSequenceArr[i11];
                charSequenceArr[i11] = charSequence;
                boolean[] zArr = x82Var.a0;
                boolean z = zArr[i10];
                zArr[i10] = zArr[i11];
                zArr[i11] = z;
                a40Var.j(b8, b9);
                return true;
            case 4:
                if (ig9Var.f == ig9Var2.f) {
                    View view2 = ig9Var2.a;
                    if (!(view2 instanceof cg1) || ((cg1) view2).H) {
                        rb2 rb2Var = ((sb2) obj).g3;
                        int b11 = ig9Var.b();
                        int b12 = ig9Var2.b();
                        int i12 = b11 - 1;
                        int i13 = b12 - 1;
                        sb2 sb2Var = rb2Var.c;
                        tb2 tb2Var = sb2Var.j3;
                        ArrayList arrayList4 = tb2Var.O;
                        if (i12 >= tb2Var.O.size() || i13 >= arrayList4.size()) {
                            return true;
                        }
                        if (b11 != b12) {
                            sb2Var.h3 = true;
                        }
                        arrayList4.set(i12, (TLRPC.TL_username) arrayList4.get(i13));
                        arrayList4.set(i13, (TLRPC.TL_username) arrayList4.get(i12));
                        rb2Var.j(b11, b12);
                        int size2 = arrayList4.size();
                        if (b11 != size2 && b12 != size2) {
                            return true;
                        }
                        rb2Var.h(b11, 3);
                        rb2Var.h(b12, 3);
                        return true;
                    }
                }
                return false;
            case 5:
                if (ig9Var.f != ig9Var2.f || !u(ig9Var.b()) || !u(ig9Var2.b())) {
                    return false;
                }
                vp8 vp8Var = ((xp8) obj).b;
                int b13 = ig9Var.b();
                int b14 = ig9Var2.b();
                xp8 xp8Var = vp8Var.d;
                int i14 = xp8Var.o0;
                int i15 = b13 - i14;
                int i16 = b14 - i14;
                if (i15 < 0 || i16 < 0 || i15 >= (i2 = xp8Var.E) || i16 >= i2) {
                    return true;
                }
                CharSequence[] charSequenceArr2 = xp8Var.w;
                CharSequence charSequence2 = charSequenceArr2[i15];
                charSequenceArr2[i15] = charSequenceArr2[i16];
                charSequenceArr2[i16] = charSequence2;
                int[] iArr = xp8Var.r;
                if (iArr != null) {
                    int i17 = iArr[i15];
                    iArr[i15] = iArr[i16];
                    iArr[i16] = i17;
                }
                boolean[] zArr2 = xp8Var.x;
                boolean z2 = zArr2[i15];
                zArr2[i15] = zArr2[i16];
                zArr2[i16] = z2;
                vp8Var.j(b13, b14);
                return true;
            case 6:
                int b15 = ig9Var2.b();
                y3a y3aVar = (y3a) obj;
                ArrayList arrayList5 = y3aVar.e;
                if (b15 >= y3aVar.w && ig9Var2.b() < y3aVar.x) {
                    int b16 = ig9Var.b();
                    int b17 = ig9Var2.b();
                    int i18 = y3aVar.w;
                    int i19 = b16 - i18;
                    int i20 = b17 - i18;
                    arrayList5.indexOf(Integer.valueOf(i19));
                    arrayList5.get(b16 - y3aVar.w);
                    pa7 pa7Var3 = (pa7) arrayList5.get(i19);
                    pa7 pa7Var4 = (pa7) arrayList5.get(i20);
                    arrayList5.set(i19, pa7Var4);
                    arrayList5.set(i20, pa7Var3);
                    ws3 q = ws3.q(y3aVar.d);
                    ArrayList arrayList6 = q.H;
                    int indexOf = arrayList6.indexOf(pa7Var3);
                    int indexOf2 = arrayList6.indexOf(pa7Var4);
                    if (indexOf >= 0 && indexOf2 >= 0) {
                        arrayList6.set(indexOf, pa7Var4);
                        arrayList6.set(indexOf2, pa7Var3);
                    }
                    q.y();
                    y3aVar.c.j(b16, b17);
                }
                return false;
            case 7:
                vqa vqaVar = (vqa) obj;
                ArrayList arrayList7 = vqaVar.f;
                kra kraVar = vqaVar.y;
                if (kraVar.F1 && recyclerView.getAdapter() != kraVar.V) {
                    j1a v = v(ig9Var);
                    j1a v2 = v(ig9Var2);
                    if (v != null && v2 != null && v.b && v2.b) {
                        int b18 = ig9Var.b();
                        int b19 = ig9Var2.b();
                        arrayList7.remove(b18);
                        arrayList7.add(b19, v);
                        vqaVar.j(b18, b19);
                        vqaVar.h = true;
                        return true;
                    }
                }
                return false;
            case 8:
                gic gicVar = (gic) obj;
                bic bicVar = gicVar.h3;
                if (bicVar.H(ig9Var.b()) < 0 || bicVar.H(ig9Var.b()) != bicVar.H(ig9Var2.b())) {
                    return false;
                }
                int b20 = ig9Var.b();
                int b21 = ig9Var2.b();
                ArrayList arrayList8 = bicVar.E;
                if (bicVar.N != null) {
                    int H = bicVar.H(b20);
                    int H2 = bicVar.H(b21);
                    if (H >= 0 && H == H2) {
                        boolean J = bicVar.J(b20);
                        boolean J2 = bicVar.J(b21);
                        arrayList8.add(b21, (sgc) arrayList8.remove(b20));
                        bicVar.j(b20, b21);
                        if (bicVar.J(b21) != J) {
                            bicVar.h(b21, 3);
                        }
                        if (bicVar.J(b20) != J2) {
                            bicVar.h(b20, 3);
                        }
                        if (bicVar.M && (i3 = bicVar.L) != H) {
                            bicVar.F(i3);
                        }
                        bicVar.M = true;
                        bicVar.L = H;
                    }
                }
                gicVar.R1();
                return true;
            default:
                int b22 = ig9Var.b();
                int b23 = ig9Var2.b();
                lrc lrcVar = (lrc) obj;
                ArrayList arrayList9 = lrcVar.h;
                if (!lrcVar.E.z(b22) || !lrcVar.E.z(b23)) {
                    return false;
                }
                Pattern pattern = Utilities.a;
                Object obj2 = arrayList9.get(b22);
                arrayList9.set(b22, arrayList9.get(b23));
                arrayList9.set(b23, obj2);
                lrcVar.y.j(b22, b23);
                ArrayList arrayList10 = new ArrayList();
                int size3 = arrayList9.size();
                while (i4 < size3) {
                    Object obj3 = arrayList9.get(i4);
                    i4++;
                    arrayList10.add(Integer.valueOf(((irc) obj3).a));
                }
                lrcVar.E.N(arrayList10);
                return true;
        }
    }

    @Override
    public final void p(RecyclerView recyclerView, ig9 ig9Var, ig9 ig9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 2:
            case 8:
                return;
            default:
                super.p(recyclerView, ig9Var, ig9Var2, i, i2, i3);
                return;
        }
    }

    @Override
    public final void q(ig9 ig9Var, int i) {
        boolean z;
        ooa ooaVar;
        byte b = this.e;
        Boolean bool = null;
        Object obj = this.f;
        switch (b) {
            case 0:
                y20 y20Var = ((q30) obj).n1;
                if (ig9Var != null) {
                    y20Var.i1(false);
                }
                if (i != 0) {
                    y20Var.N0(false);
                    if (ig9Var != null) {
                        ig9Var.a.setPressed(true);
                    }
                }
                if (ig9Var != null) {
                    View view = ig9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view.setTag(2131296421, bool);
                    return;
                }
                return;
            case 1:
                os0 os0Var = (os0) obj;
                gs0 gs0Var = os0Var.f;
                if (ig9Var != null) {
                    gs0Var.i1(false);
                }
                if (i == 0) {
                    js0 js0Var = os0Var.w;
                    ArrayList arrayList = js0Var.n;
                    if (js0Var.e != null && js0Var.r) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < js0Var.e.i.size(); i2++) {
                            arrayList2.add(Integer.valueOf(((pa7) js0Var.e.i.get(i2)).f1()));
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
                            js0Var.e.C(arrayList2, true);
                        }
                        js0Var.r = false;
                    }
                    gs0Var.setItemAnimator(null);
                    return;
                }
                gs0Var.N0(false);
                if (ig9Var != null) {
                    ig9Var.a.setPressed(true);
                    return;
                }
                return;
            case 2:
                gg1 gg1Var = (gg1) obj;
                if (i == 0) {
                    gg1Var.l0();
                } else {
                    gg1Var.b.N0(false);
                    ig9Var.a.setPressed(true);
                }
                if (ig9Var != null) {
                    View view2 = ig9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view2.setTag(2131296421, bool);
                    return;
                }
                return;
            case 3:
                x82 x82Var = (x82) obj;
                dxb dxbVar = x82Var.L;
                if (i != 0) {
                    dxbVar.setItemAnimator(x82Var.M);
                    dxbVar.N0(false);
                    ig9Var.a.setPressed(true);
                    lxb.h(nwb.h5, x82Var.c, ig9Var.a);
                    return;
                }
                return;
            case 4:
                sb2 sb2Var = (sb2) obj;
                tb2 tb2Var = sb2Var.j3;
                if (i == 0) {
                    tb2Var.M = false;
                    if (sb2Var.h3) {
                        TLRPC.Chat chat = tb2Var.Y;
                        ArrayList arrayList3 = tb2Var.O;
                        ArrayList arrayList4 = tb2Var.N;
                        if (chat != null) {
                            sb2Var.h3 = false;
                            TLRPC.TL_channels_reorderUsernames tL_channels_reorderUsernames = new TLRPC.TL_channels_reorderUsernames();
                            TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                            TLRPC.Chat chat2 = tb2Var.Y;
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
                            tb2Var.getConnectionsManager().sendRequest(tL_channels_reorderUsernames, new wg2((byte) 0));
                            tb2Var.Y.usernames.clear();
                            tb2Var.Y.usernames.addAll(arrayList4);
                            tb2Var.Y.usernames.addAll(arrayList3);
                            tb2Var.getMessagesController().b4(tb2Var.Y, true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                tb2Var.M = true;
                sb2Var.N0(false);
                ig9Var.a.setPressed(true);
                return;
            case 5:
                if (i != 0) {
                    ((xp8) obj).c.N0(false);
                    ig9Var.a.setPressed(true);
                    return;
                }
                return;
            case 6:
                if (i != 0) {
                    ((y3a) obj).b.N0(false);
                    ig9Var.a.setPressed(true);
                    return;
                }
                return;
            case 7:
                vqa vqaVar = (vqa) obj;
                jea jeaVar = vqaVar.n;
                if (ig9Var != null && (ooaVar = vqaVar.s) != null) {
                    ooaVar.i1(false);
                }
                if (i == 0) {
                    bm.r(jeaVar);
                    bm.g3(jeaVar, 300L);
                    return;
                }
                return;
            case 8:
                gic gicVar = (gic) obj;
                if (ig9Var != null) {
                    gicVar.i1(false);
                }
                if (i == 0) {
                    bic bicVar = gicVar.h3;
                    if (bicVar.M) {
                        bicVar.F(bicVar.L);
                    }
                    if (gicVar.m3 != null) {
                        gicVar.N1();
                        gicVar.m3 = null;
                        return;
                    }
                    return;
                }
                gicVar.N0(false);
                if (ig9Var != null) {
                    View view3 = ig9Var.a;
                    view3.setPressed(true);
                    if (view3.getBackground() instanceof po9) {
                        po9 po9Var = (po9) view3.getBackground();
                        if (!po9Var.c) {
                            po9Var.c = true;
                            po9Var.invalidateSelf();
                        }
                    }
                    if (i == 2) {
                        gicVar.m3 = ig9Var;
                        gicVar.Q1(ig9Var);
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
    public final void r(ig9 ig9Var) {
        byte b = this.e;
    }

    public final boolean u(int i) {
        xp8 xp8Var = (xp8) this.f;
        if (!xp8Var.J || i - xp8Var.o0 >= xp8Var.y) {
            return true;
        }
        return false;
    }

    public final j1a v(ig9 ig9Var) {
        int b;
        ArrayList arrayList = ((vqa) this.f).f;
        if (ig9Var != null && (b = ig9Var.b()) >= 0 && b < arrayList.size()) {
            return (j1a) arrayList.get(b);
        }
        return null;
    }

    private final void A(ig9 ig9Var) {
    }

    private final void B(ig9 ig9Var) {
    }

    private final void C(ig9 ig9Var) {
    }

    private final void D(ig9 ig9Var) {
    }

    private final void E(ig9 ig9Var) {
    }

    private final void F(ig9 ig9Var) {
    }

    private final void G(ig9 ig9Var) {
    }

    private final void H(ig9 ig9Var) {
    }

    private final void y(ig9 ig9Var) {
    }

    private final void z(ig9 ig9Var) {
    }

    private final void w(RecyclerView recyclerView, ig9 ig9Var, ig9 ig9Var2, int i, int i2, int i3) {
    }

    private final void x(RecyclerView recyclerView, ig9 ig9Var, ig9 ig9Var2, int i, int i2, int i3) {
    }
}
