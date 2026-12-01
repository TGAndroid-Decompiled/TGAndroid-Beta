package defpackage;

import android.graphics.Canvas;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class c20 extends lx5 {
    public final byte e;
    public final Object f;

    public c20(Object obj, byte b) {
        this.e = b;
        this.f = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, yc9 yc9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, yc9Var);
                View view = yc9Var.a;
                view.setPressed(false);
                view.setTag(2131296421, null);
                return;
            case 1:
                super.a(recyclerView, yc9Var);
                yc9Var.a.setPressed(false);
                return;
            case 2:
                super.a(recyclerView, yc9Var);
                View view2 = yc9Var.a;
                view2.setPressed(false);
                view2.setTag(2131296421, null);
                return;
            case 3:
                super.a(recyclerView, yc9Var);
                View view3 = yc9Var.a;
                view3.setPressed(false);
                view3.setBackground(null);
                return;
            case 4:
                super.a(recyclerView, yc9Var);
                yc9Var.a.setPressed(false);
                return;
            case 5:
                super.a(recyclerView, yc9Var);
                yc9Var.a.setPressed(false);
                return;
            case 6:
                super.a(recyclerView, yc9Var);
                yc9Var.a.setPressed(false);
                return;
            case 7:
                super.a(recyclerView, yc9Var);
                yc9Var.a.setPressed(false);
                return;
            case 8:
                tec tecVar = (tec) this.f;
                super.a(recyclerView, yc9Var);
                View view4 = yc9Var.a;
                view4.setPressed(false);
                if (view4.getBackground() instanceof nl9) {
                    nl9 nl9Var = (nl9) view4.getBackground();
                    if (nl9Var.c) {
                        nl9Var.c = false;
                        nl9Var.invalidateSelf();
                    }
                }
                if (tecVar.J1()) {
                    tecVar.O1(yc9Var);
                    view4.animate().scaleX(0.5f).scaleY(0.5f).setDuration(200L).setInterpolator(q53.h).start();
                    return;
                }
                return;
            default:
                super.a(recyclerView, yc9Var);
                return;
        }
    }

    @Override
    public final int f(RecyclerView recyclerView, yc9 yc9Var) {
        fy9 v;
        byte b = this.e;
        int i = 15;
        Object obj = this.f;
        switch (b) {
            case 0:
                if (yc9Var.f != 0) {
                    return 0;
                }
                return lx5.m(3, 0);
            case 1:
                rr0 rr0Var = (rr0) obj;
                if (rr0Var.a0.H.F1 && rr0Var.w.L(yc9Var.b())) {
                    rr0Var.f.setItemAnimator(rr0Var.n);
                    return lx5.m(15, 0);
                }
                return lx5.m(0, 0);
            case 2:
                if (yc9Var.f == 4 && ((ff1) yc9Var.a).H) {
                    return lx5.m(3, 0);
                }
                return lx5.m(0, 0);
            case 3:
                if (yc9Var.f != 5) {
                    return lx5.m(0, 0);
                }
                return lx5.m(3, 0);
            case 4:
                if (yc9Var.f == 1 && ((ff1) yc9Var.a).H) {
                    return lx5.m(3, 0);
                }
                return lx5.m(0, 0);
            case 5:
                if (yc9Var.f == 5 && u(yc9Var.b())) {
                    return lx5.m(3, 0);
                }
                return lx5.m(0, 0);
            case 6:
                t0a t0aVar = (t0a) obj;
                if (yc9Var.b() >= t0aVar.w && yc9Var.b() < t0aVar.x) {
                    return lx5.m(3, 0);
                }
                return lx5.m(0, 0);
            case 7:
                int m = lx5.m(0, 0);
                eoa eoaVar = ((pna) obj).y;
                if (eoaVar.F1 && recyclerView.getAdapter() != eoaVar.V && (v = v(yc9Var)) != null && v.b) {
                    return lx5.m(3, 0);
                }
                return m;
            case 8:
                tec tecVar = (tec) obj;
                if (tecVar.k3 && tecVar.g3.H(yc9Var.b()) >= 0) {
                    boolean z = tecVar.f3.o;
                    boolean z2 = tecVar.j3;
                    if (!z) {
                        if (!z2) {
                            i = 12;
                        }
                    } else if (!z2) {
                        i = 3;
                    }
                    return lx5.m(i, 0);
                }
                return lx5.m(0, 0);
            default:
                if (((wnc) obj).E.B(yc9Var.b())) {
                    return lx5.m(12, 0);
                }
                return lx5.m(0, 0);
        }
    }

    @Override
    public final boolean l() {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 1:
                return ((rr0) obj).a0.H.F1;
            case 5:
                return true;
            case 6:
                return ((t0a) obj).J.j0();
            case 8:
                tec tecVar = (tec) obj;
                if (tecVar.k3 && tecVar.m3) {
                    return true;
                }
                return false;
            default:
                return super.l();
        }
    }

    @Override
    public final void n(Canvas canvas, RecyclerView recyclerView, yc9 yc9Var, float f, float f2, int i, boolean z) {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 8:
                tec tecVar = (tec) obj;
                if (i != 2 || z || !tecVar.J1()) {
                    super.n(canvas, recyclerView, yc9Var, f, f2, i, z);
                    if (i == 2 && z) {
                        tecVar.N1(yc9Var);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                super.n(canvas, recyclerView, yc9Var, f, f2, i, z);
                ((wnc) obj).invalidate();
                return;
            default:
                super.n(canvas, recyclerView, yc9Var, f, f2, i, z);
                return;
        }
    }

    @Override
    public final boolean o(RecyclerView recyclerView, yc9 yc9Var, yc9 yc9Var2) {
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        byte b = this.e;
        Object obj = this.f;
        int i4 = 0;
        switch (b) {
            case 0:
                int b2 = yc9Var.b();
                int b3 = yc9Var2.b();
                s20 s20Var = (s20) obj;
                if (s20Var.k2) {
                    if (b2 <= 0 || b3 <= 0) {
                        return false;
                    }
                    s20Var.l2.c(b2 - 1, b3 - 1);
                } else {
                    s20Var.l2.c(b2, b3);
                }
                s20Var.m2.clear();
                s20Var.m2.addAll(s20Var.l2.c);
                s20Var.p1.j(b2, b3);
                return true;
            case 1:
                mr0 mr0Var = ((rr0) obj).w;
                if (!mr0Var.L(yc9Var.b()) || !mr0Var.L(yc9Var2.b())) {
                    return false;
                }
                int b4 = yc9Var.b();
                int b5 = yc9Var2.b();
                ArrayList arrayList2 = mr0Var.n;
                qab qabVar = mr0Var.e;
                if (qabVar == null || b4 < 0 || b4 >= qabVar.i.size() || b5 < 0 || b5 >= mr0Var.e.i.size()) {
                    return true;
                }
                if (yo8.A(mr0Var.e)) {
                    arrayList = new ArrayList();
                    for (int i5 = 0; i5 < mr0Var.e.i.size(); i5++) {
                        arrayList.add(Integer.valueOf(((a87) mr0Var.e.i.get(i5)).e1()));
                    }
                } else {
                    arrayList = new ArrayList(mr0Var.e.g);
                }
                if (!mr0Var.r) {
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    mr0Var.r = true;
                }
                a87 a87Var = (a87) mr0Var.e.i.get(b4);
                a87 a87Var2 = (a87) mr0Var.e.i.get(b5);
                arrayList.remove(Integer.valueOf(a87Var.e1()));
                arrayList.add(Utilities.j(b5, arrayList.size(), 0), Integer.valueOf(a87Var.e1()));
                mr0Var.e.C(arrayList, false);
                mr0Var.j(b4, b5);
                return true;
            case 2:
                if (yc9Var.f == yc9Var2.f) {
                    View view = yc9Var2.a;
                    if (!(view instanceof ff1) || ((ff1) view).H) {
                        cf1 cf1Var = ((jf1) obj).c;
                        int b6 = yc9Var.b();
                        int b7 = yc9Var2.b();
                        int i6 = b6 - 4;
                        int i7 = b7 - 4;
                        jf1 jf1Var = cf1Var.c;
                        ArrayList arrayList3 = jf1Var.w;
                        if (i6 >= arrayList3.size() || i7 >= arrayList3.size()) {
                            return true;
                        }
                        if (b6 != b7) {
                            jf1Var.d = true;
                        }
                        arrayList3.add(i7, (TLRPC.TL_username) arrayList3.remove(i6));
                        cf1Var.j(b6, b7);
                        int size = arrayList3.size();
                        int i8 = size + 3;
                        if (b6 != i8 && b7 != i8) {
                            return true;
                        }
                        cf1Var.h(b7, 3);
                        if (b7 == i8) {
                            i8 = size + 2;
                        }
                        cf1Var.h(i8, 3);
                        return true;
                    }
                }
                return false;
            case 3:
                if (yc9Var.f != yc9Var2.f) {
                    return false;
                }
                c30 c30Var = ((b82) obj).K;
                int b8 = yc9Var.b();
                int b9 = yc9Var2.b();
                b82 b82Var = (b82) c30Var.e;
                int i9 = b82Var.F0;
                xl8 xl8Var = b82Var.z1;
                int i10 = b8 - i9;
                int i11 = b9 - i9;
                if (i10 < 0 || i11 < 0 || i10 >= (i = b82Var.b0) || i11 >= i) {
                    return true;
                }
                ol8 b10 = xl8Var.b(i10);
                SparseArray sparseArray = xl8Var.a;
                sparseArray.put(i10, xl8Var.b(i11));
                sparseArray.put(i11, b10);
                CharSequence[] charSequenceArr = b82Var.W;
                CharSequence charSequence = charSequenceArr[i10];
                charSequenceArr[i10] = charSequenceArr[i11];
                charSequenceArr[i11] = charSequence;
                boolean[] zArr = b82Var.a0;
                boolean z = zArr[i10];
                zArr[i10] = zArr[i11];
                zArr[i11] = z;
                c30Var.j(b8, b9);
                return true;
            case 4:
                if (yc9Var.f == yc9Var2.f) {
                    View view2 = yc9Var2.a;
                    if (!(view2 instanceof ff1) || ((ff1) view2).H) {
                        ua2 ua2Var = ((va2) obj).f3;
                        int b11 = yc9Var.b();
                        int b12 = yc9Var2.b();
                        int i12 = b11 - 1;
                        int i13 = b12 - 1;
                        va2 va2Var = ua2Var.c;
                        wa2 wa2Var = va2Var.i3;
                        ArrayList arrayList4 = wa2Var.O;
                        if (i12 >= wa2Var.O.size() || i13 >= arrayList4.size()) {
                            return true;
                        }
                        if (b11 != b12) {
                            va2Var.g3 = true;
                        }
                        arrayList4.set(i12, (TLRPC.TL_username) arrayList4.get(i13));
                        arrayList4.set(i13, (TLRPC.TL_username) arrayList4.get(i12));
                        ua2Var.j(b11, b12);
                        int size2 = arrayList4.size();
                        if (b11 != size2 && b12 != size2) {
                            return true;
                        }
                        ua2Var.h(b11, 3);
                        ua2Var.h(b12, 3);
                        return true;
                    }
                }
                return false;
            case 5:
                if (yc9Var.f != yc9Var2.f || !u(yc9Var.b()) || !u(yc9Var2.b())) {
                    return false;
                }
                jm8 jm8Var = ((lm8) obj).b;
                int b13 = yc9Var.b();
                int b14 = yc9Var2.b();
                lm8 lm8Var = jm8Var.d;
                int i14 = lm8Var.o0;
                int i15 = b13 - i14;
                int i16 = b14 - i14;
                if (i15 < 0 || i16 < 0 || i15 >= (i2 = lm8Var.E) || i16 >= i2) {
                    return true;
                }
                CharSequence[] charSequenceArr2 = lm8Var.w;
                CharSequence charSequence2 = charSequenceArr2[i15];
                charSequenceArr2[i15] = charSequenceArr2[i16];
                charSequenceArr2[i16] = charSequence2;
                int[] iArr = lm8Var.r;
                if (iArr != null) {
                    int i17 = iArr[i15];
                    iArr[i15] = iArr[i16];
                    iArr[i16] = i17;
                }
                boolean[] zArr2 = lm8Var.x;
                boolean z2 = zArr2[i15];
                zArr2[i15] = zArr2[i16];
                zArr2[i16] = z2;
                jm8Var.j(b13, b14);
                return true;
            case 6:
                int b15 = yc9Var2.b();
                t0a t0aVar = (t0a) obj;
                ArrayList arrayList5 = t0aVar.e;
                if (b15 >= t0aVar.w && yc9Var2.b() < t0aVar.x) {
                    int b16 = yc9Var.b();
                    int b17 = yc9Var2.b();
                    int i18 = t0aVar.w;
                    int i19 = b16 - i18;
                    int i20 = b17 - i18;
                    arrayList5.indexOf(Integer.valueOf(i19));
                    arrayList5.get(b16 - t0aVar.w);
                    a87 a87Var3 = (a87) arrayList5.get(i19);
                    a87 a87Var4 = (a87) arrayList5.get(i20);
                    arrayList5.set(i19, a87Var4);
                    arrayList5.set(i20, a87Var3);
                    tr3 q = tr3.q(t0aVar.d);
                    ArrayList arrayList6 = q.H;
                    int indexOf = arrayList6.indexOf(a87Var3);
                    int indexOf2 = arrayList6.indexOf(a87Var4);
                    if (indexOf >= 0 && indexOf2 >= 0) {
                        arrayList6.set(indexOf, a87Var4);
                        arrayList6.set(indexOf2, a87Var3);
                    }
                    q.y();
                    t0aVar.c.j(b16, b17);
                }
                return false;
            case 7:
                pna pnaVar = (pna) obj;
                ArrayList arrayList7 = pnaVar.f;
                eoa eoaVar = pnaVar.y;
                if (eoaVar.F1 && recyclerView.getAdapter() != eoaVar.V) {
                    fy9 v = v(yc9Var);
                    fy9 v2 = v(yc9Var2);
                    if (v != null && v2 != null && v.b && v2.b) {
                        int b18 = yc9Var.b();
                        int b19 = yc9Var2.b();
                        arrayList7.remove(b18);
                        arrayList7.add(b19, v);
                        pnaVar.j(b18, b19);
                        pnaVar.h = true;
                        return true;
                    }
                }
                return false;
            case 8:
                tec tecVar = (tec) obj;
                oec oecVar = tecVar.g3;
                if (oecVar.H(yc9Var.b()) < 0 || oecVar.H(yc9Var.b()) != oecVar.H(yc9Var2.b())) {
                    return false;
                }
                int b20 = yc9Var.b();
                int b21 = yc9Var2.b();
                ArrayList arrayList8 = oecVar.E;
                if (oecVar.N != null) {
                    int H = oecVar.H(b20);
                    int H2 = oecVar.H(b21);
                    if (H >= 0 && H == H2) {
                        boolean J = oecVar.J(b20);
                        boolean J2 = oecVar.J(b21);
                        arrayList8.add(b21, (fdc) arrayList8.remove(b20));
                        oecVar.j(b20, b21);
                        if (oecVar.J(b21) != J) {
                            oecVar.h(b21, 3);
                        }
                        if (oecVar.J(b20) != J2) {
                            oecVar.h(b20, 3);
                        }
                        if (oecVar.M && (i3 = oecVar.L) != H) {
                            oecVar.F(i3);
                        }
                        oecVar.M = true;
                        oecVar.L = H;
                    }
                }
                tecVar.Q1();
                return true;
            default:
                int b22 = yc9Var.b();
                int b23 = yc9Var2.b();
                wnc wncVar = (wnc) obj;
                ArrayList arrayList9 = wncVar.h;
                if (!wncVar.E.B(b22) || !wncVar.E.B(b23)) {
                    return false;
                }
                Pattern pattern = Utilities.a;
                Object obj2 = arrayList9.get(b22);
                arrayList9.set(b22, arrayList9.get(b23));
                arrayList9.set(b23, obj2);
                wncVar.y.j(b22, b23);
                ArrayList arrayList10 = new ArrayList();
                int size3 = arrayList9.size();
                while (i4 < size3) {
                    Object obj3 = arrayList9.get(i4);
                    i4++;
                    arrayList10.add(Integer.valueOf(((tnc) obj3).a));
                }
                wncVar.E.O(arrayList10);
                return true;
        }
    }

    @Override
    public final void p(RecyclerView recyclerView, yc9 yc9Var, yc9 yc9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 2:
            case 8:
                return;
            default:
                super.p(recyclerView, yc9Var, yc9Var2, i, i2, i3);
                return;
        }
    }

    @Override
    public final void q(yc9 yc9Var, int i) {
        boolean z;
        jla jlaVar;
        byte b = this.e;
        Boolean bool = null;
        Object obj = this.f;
        switch (b) {
            case 0:
                a20 a20Var = ((s20) obj).n1;
                if (yc9Var != null) {
                    a20Var.i1(false);
                }
                if (i != 0) {
                    a20Var.M0(false);
                    if (yc9Var != null) {
                        yc9Var.a.setPressed(true);
                    }
                }
                if (yc9Var != null) {
                    View view = yc9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view.setTag(2131296421, bool);
                    return;
                }
                return;
            case 1:
                rr0 rr0Var = (rr0) obj;
                jr0 jr0Var = rr0Var.f;
                if (yc9Var != null) {
                    jr0Var.i1(false);
                }
                if (i == 0) {
                    mr0 mr0Var = rr0Var.w;
                    ArrayList arrayList = mr0Var.n;
                    if (mr0Var.e != null && mr0Var.r) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < mr0Var.e.i.size(); i2++) {
                            arrayList2.add(Integer.valueOf(((a87) mr0Var.e.i.get(i2)).e1()));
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
                            mr0Var.e.C(arrayList2, true);
                        }
                        mr0Var.r = false;
                    }
                    jr0Var.setItemAnimator(null);
                    return;
                }
                jr0Var.M0(false);
                if (yc9Var != null) {
                    yc9Var.a.setPressed(true);
                    return;
                }
                return;
            case 2:
                jf1 jf1Var = (jf1) obj;
                if (i == 0) {
                    jf1Var.k0();
                } else {
                    jf1Var.b.M0(false);
                    yc9Var.a.setPressed(true);
                }
                if (yc9Var != null) {
                    View view2 = yc9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view2.setTag(2131296421, bool);
                    return;
                }
                return;
            case 3:
                b82 b82Var = (b82) obj;
                stb stbVar = b82Var.L;
                if (i != 0) {
                    stbVar.setItemAnimator(b82Var.M);
                    stbVar.M0(false);
                    yc9Var.a.setPressed(true);
                    aub.h(ctb.h5, b82Var.c, yc9Var.a);
                    return;
                }
                return;
            case 4:
                va2 va2Var = (va2) obj;
                wa2 wa2Var = va2Var.i3;
                if (i == 0) {
                    wa2Var.M = false;
                    if (va2Var.g3) {
                        TLRPC.Chat chat = wa2Var.Y;
                        ArrayList arrayList3 = wa2Var.O;
                        ArrayList arrayList4 = wa2Var.N;
                        if (chat != null) {
                            va2Var.g3 = false;
                            TLRPC.TL_channels_reorderUsernames tL_channels_reorderUsernames = new TLRPC.TL_channels_reorderUsernames();
                            TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                            TLRPC.Chat chat2 = wa2Var.Y;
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
                            wa2Var.getConnectionsManager().sendRequest(tL_channels_reorderUsernames, new ag2((byte) 0));
                            wa2Var.Y.usernames.clear();
                            wa2Var.Y.usernames.addAll(arrayList4);
                            wa2Var.Y.usernames.addAll(arrayList3);
                            wa2Var.getMessagesController().a4(wa2Var.Y, true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                wa2Var.M = true;
                va2Var.M0(false);
                yc9Var.a.setPressed(true);
                return;
            case 5:
                if (i != 0) {
                    ((lm8) obj).c.M0(false);
                    yc9Var.a.setPressed(true);
                    return;
                }
                return;
            case 6:
                if (i != 0) {
                    ((t0a) obj).b.M0(false);
                    yc9Var.a.setPressed(true);
                    return;
                }
                return;
            case 7:
                pna pnaVar = (pna) obj;
                w0a w0aVar = pnaVar.n;
                if (yc9Var != null && (jlaVar = pnaVar.s) != null) {
                    jlaVar.i1(false);
                }
                if (i == 0) {
                    gl.r(w0aVar);
                    gl.e3(w0aVar, 300L);
                    return;
                }
                return;
            case 8:
                tec tecVar = (tec) obj;
                if (yc9Var != null) {
                    tecVar.i1(false);
                }
                if (i == 0) {
                    oec oecVar = tecVar.g3;
                    if (oecVar.M) {
                        oecVar.F(oecVar.L);
                    }
                    if (tecVar.l3 != null) {
                        tecVar.M1();
                        tecVar.l3 = null;
                        return;
                    }
                    return;
                }
                tecVar.M0(false);
                if (yc9Var != null) {
                    View view3 = yc9Var.a;
                    view3.setPressed(true);
                    if (view3.getBackground() instanceof nl9) {
                        nl9 nl9Var = (nl9) view3.getBackground();
                        if (!nl9Var.c) {
                            nl9Var.c = true;
                            nl9Var.invalidateSelf();
                        }
                    }
                    if (i == 2) {
                        tecVar.l3 = yc9Var;
                        tecVar.P1(yc9Var);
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
    public final void r(yc9 yc9Var) {
        byte b = this.e;
    }

    public final boolean u(int i) {
        lm8 lm8Var = (lm8) this.f;
        if (!lm8Var.J || i - lm8Var.o0 >= lm8Var.y) {
            return true;
        }
        return false;
    }

    public final fy9 v(yc9 yc9Var) {
        int b;
        ArrayList arrayList = ((pna) this.f).f;
        if (yc9Var != null && (b = yc9Var.b()) >= 0 && b < arrayList.size()) {
            return (fy9) arrayList.get(b);
        }
        return null;
    }

    private final void A(yc9 yc9Var) {
    }

    private final void B(yc9 yc9Var) {
    }

    private final void C(yc9 yc9Var) {
    }

    private final void D(yc9 yc9Var) {
    }

    private final void E(yc9 yc9Var) {
    }

    private final void F(yc9 yc9Var) {
    }

    private final void G(yc9 yc9Var) {
    }

    private final void H(yc9 yc9Var) {
    }

    private final void y(yc9 yc9Var) {
    }

    private final void z(yc9 yc9Var) {
    }

    private final void w(RecyclerView recyclerView, yc9 yc9Var, yc9 yc9Var2, int i, int i2, int i3) {
    }

    private final void x(RecyclerView recyclerView, yc9 yc9Var, yc9 yc9Var2, int i, int i2, int i3) {
    }
}
