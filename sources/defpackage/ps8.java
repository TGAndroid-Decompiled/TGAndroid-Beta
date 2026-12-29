package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class ps8 implements nbf {
    public final byte a;
    public final Object b;

    public ps8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        l4a l4aVar = (l4a) this.b;
        l4aVar.c = (Bitmap) obj;
        Paint paint = new Paint(1);
        l4aVar.e = paint;
        Bitmap bitmap = l4aVar.c;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        l4aVar.d = bitmapShader;
        paint.setShader(bitmapShader);
        l4aVar.f = new Matrix();
        z65 z65Var = l4aVar.h;
        z65Var.b((Bitmap) obj2);
        vm0.d(z65Var, l4aVar.s);
        ViewGroup viewGroup = l4aVar.H;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }

    private final void c(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        boolean z4;
        boolean z5;
        int i3;
        int i4;
        boolean z6;
        boolean z7;
        yba ybaVar = (yba) this.b;
        ArrayList arrayList = (ArrayList) obj;
        f8f f8fVar = (f8f) obj2;
        xba xbaVar = ybaVar.a2;
        xba xbaVar2 = ybaVar.Z1;
        k2d k2dVar = ybaVar.S1;
        xba xbaVar3 = ybaVar.Y1;
        if (xbaVar3 != null) {
            ArrayList arrayList2 = xbaVar3.d;
            if (xbaVar2 != null) {
                ArrayList arrayList3 = xbaVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(t9f.h(ybaVar.a).e()));
                arrayList.add(v6f.G(3, nm.M(64.0f)));
                int i5 = 29;
                if (xbaVar != null && !TextUtils.isEmpty(xbaVar.c.q)) {
                    ArrayList arrayList4 = xbaVar.d;
                    int size = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj3 = arrayList4.get(i6);
                        i6++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(gj3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(gj3.d(tLObject)));
                            v6f x = v6f.x(tLObject);
                            if (gj3.d(tLObject) == gj3.d(ybaVar.U1)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            x.N(z7);
                            arrayList.add(x);
                        }
                    }
                    if (xbaVar.f) {
                        arrayList.add(v6f.p(29));
                        arrayList.add(v6f.p(29));
                        arrayList.add(v6f.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(v6f.k(ybaVar.X1));
                        return;
                    }
                    return;
                }
                if (k2dVar != null) {
                    int size2 = arrayList2.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 >= size2) {
                            break;
                        }
                        Object obj4 = arrayList2.get(i7);
                        i7++;
                        if (gj3.d((TLObject) obj4) == gj3.d(k2dVar)) {
                            if (!hashSet.contains(Long.valueOf(gj3.d(k2dVar)))) {
                                if (qe2.V(ybaVar.R1)) {
                                    i4 = 2131752453;
                                } else {
                                    i4 = 2131749141;
                                }
                                arrayList.add(v6f.s(fj6.M0(i4, null)));
                                hashSet.add(Long.valueOf(gj3.d(k2dVar)));
                                v6f x2 = v6f.x(k2dVar);
                                if (gj3.d(k2dVar) == gj3.d(ybaVar.U1)) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                x2.N(z6);
                                arrayList.add(x2);
                                z = false;
                            }
                        }
                    }
                }
                z = true;
                int size3 = arrayList2.size();
                int i8 = 0;
                while (i8 < size3) {
                    Object obj5 = arrayList2.get(i8);
                    i8++;
                    TLObject tLObject2 = (TLObject) obj5;
                    int i9 = i5;
                    if (!hashSet.contains(Long.valueOf(gj3.d(tLObject2)))) {
                        if (z) {
                            if (qe2.V(ybaVar.R1)) {
                                i3 = 2131752453;
                            } else {
                                i3 = 2131749141;
                            }
                            arrayList.add(v6f.s(fj6.M0(i3, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(gj3.d(tLObject2)));
                        v6f x3 = v6f.x(tLObject2);
                        if (gj3.d(tLObject2) == gj3.d(ybaVar.U1)) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        x3.N(z5);
                        arrayList.add(x3);
                    }
                    i5 = i9;
                }
                int i10 = i5;
                if (xbaVar3.f) {
                    arrayList.add(v6f.p(i10));
                    arrayList.add(v6f.p(i10));
                    arrayList.add(v6f.p(i10));
                }
                if (k2dVar != null && !hashSet.contains(Long.valueOf(gj3.d(k2dVar)))) {
                    if (qe2.V(ybaVar.R1)) {
                        i2 = 2131752213;
                    } else {
                        i2 = 2131749070;
                    }
                    arrayList.add(v6f.s(fj6.M0(i2, null)));
                    hashSet.add(Long.valueOf(gj3.d(k2dVar)));
                    v6f x4 = v6f.x(k2dVar);
                    if (gj3.d(k2dVar) == gj3.d(ybaVar.U1)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    x4.N(z4);
                    arrayList.add(x4);
                    z2 = false;
                } else {
                    z2 = true;
                }
                int size4 = arrayList3.size();
                int i11 = 0;
                while (i11 < size4) {
                    Object obj6 = arrayList3.get(i11);
                    i11++;
                    TLObject tLObject3 = (TLObject) obj6;
                    if (!hashSet.contains(Long.valueOf(gj3.d(tLObject3)))) {
                        if (z2) {
                            if (qe2.V(ybaVar.R1)) {
                                i = 2131752213;
                            } else {
                                i = 2131749070;
                            }
                            arrayList.add(v6f.s(fj6.M0(i, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(gj3.d(tLObject3)));
                        v6f x5 = v6f.x(tLObject3);
                        if (gj3.d(tLObject3) == gj3.d(ybaVar.U1)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        x5.N(z3);
                        arrayList.add(x5);
                    }
                }
                if (!arrayList3.isEmpty() && xbaVar2.f) {
                    arrayList.add(v6f.p(i10));
                    arrayList.add(v6f.p(i10));
                    arrayList.add(v6f.p(i10));
                }
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        xba xbaVar = (xba) this.b;
        ArrayList arrayList = xbaVar.e;
        f9d f9dVar = (f9d) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        int i = xbaVar.a;
        ArrayList arrayList2 = xbaVar.d;
        int i2 = 0;
        if (tL_error != null) {
            if (xbaVar.r) {
                arrayList2.clear();
                xbaVar.r = false;
            }
            xbaVar.h = true;
            xbaVar.f = false;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                ((Runnable) obj3).run();
            }
            return;
        }
        mk7.w1(i).o4(f9dVar.users, false);
        mk7.w1(i).h4(f9dVar.chats, false);
        if (xbaVar.r) {
            arrayList2.clear();
            xbaVar.r = false;
        }
        ArrayList<TLRPC.ChannelParticipant> arrayList3 = f9dVar.participants;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            TLRPC.ChannelParticipant channelParticipant = arrayList3.get(i3);
            i3++;
            TLObject f2 = mk7.w1(i).f2(gj3.n(channelParticipant.peer));
            if (f2 != null) {
                arrayList2.add(f2);
            }
        }
        if (f9dVar.participants.size() < 30) {
            xbaVar.h = true;
        }
        xbaVar.f = false;
        int size3 = arrayList.size();
        while (i2 < size3) {
            Object obj4 = arrayList.get(i2);
            i2++;
            ((Runnable) obj4).run();
        }
    }

    private final void e(Object obj, Object obj2) {
        int i;
        long j;
        dca dcaVar = (dca) this.b;
        ArrayList arrayList = (ArrayList) obj;
        f8f f8fVar = (f8f) obj2;
        y6b y6bVar = dcaVar.S1;
        if (y6bVar == null) {
            return;
        }
        ArrayList arrayList2 = y6bVar.l;
        arrayList.add(v6f.F(nm.M(16.0f)));
        if (y6bVar.i && arrayList2.isEmpty()) {
            v6f q = v6f.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            v6f q2 = v6f.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            v6f q3 = v6f.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            v6f q4 = v6f.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            v6f q5 = v6f.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            v6f q6 = v6f.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            v6f q7 = v6f.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            v6f q8 = v6f.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            v6f q9 = v6f.q(9, 34);
            q9.v = 1;
            arrayList.add(q9);
        } else {
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 3;
            int i4 = 0;
            while (i4 < size) {
                Object obj3 = arrayList2.get(i4);
                i4++;
                voc vocVar = (voc) obj3;
                if (!vocVar.collection_id.contains(Integer.valueOf(dcaVar.R1))) {
                    v6f j2 = p45.j(vocVar, true, false);
                    HashSet hashSet = dcaVar.T1;
                    int i5 = vocVar.msg_id;
                    if (i5 == 0) {
                        j = vocVar.saved_id;
                    } else {
                        j = i5;
                    }
                    j2.N(hashSet.contains(Long.valueOf(j)));
                    j2.v = 1;
                    arrayList.add(j2);
                    i3--;
                    if (i3 == 0) {
                        i3 = 3;
                    }
                }
            }
            if (y6bVar.i || !y6bVar.j) {
                while (true) {
                    if (i3 <= 0) {
                        i = 3;
                    } else {
                        i = i3;
                    }
                    if (i2 >= i) {
                        break;
                    }
                    i2++;
                    v6f q10 = v6f.q(i2, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(v6f.F(nm.M(68.0f)));
    }

    private final void f(Object obj, Object obj2) {
        int i;
        long j;
        TL_stories.StoryItem storyItem;
        gca gcaVar = (gca) this.b;
        ArrayList arrayList = (ArrayList) obj;
        f8f f8fVar = (f8f) obj2;
        int i2 = gcaVar.V1;
        pfb pfbVar = gcaVar.T1;
        if (pfbVar == null) {
            return;
        }
        arrayList.add(v6f.F(nm.M(16.0f)));
        ArrayList arrayList2 = pfbVar.i;
        int size = arrayList2.size();
        int i3 = 0;
        int i4 = i2;
        int i5 = 0;
        while (i5 < size) {
            Object obj3 = arrayList2.get(i5);
            i5++;
            dc7 dc7Var = (dc7) obj3;
            int i6 = vhb.c;
            v6f M = v6f.M(vhb.class);
            M.v = 1;
            M.A = 0;
            M.H = dc7Var;
            if (dc7Var != null && (storyItem = dc7Var.l) != null) {
                j = storyItem.id;
            } else {
                j = -1;
            }
            M.C = j;
            M.f = true;
            M.w = i2;
            M.N(gcaVar.U1.containsKey(Integer.valueOf(dc7Var.j1())));
            M.v = 1;
            arrayList.add(M);
            i4--;
            if (i4 == 0) {
                i4 = i2;
            }
        }
        if (pfbVar.k() || !pfbVar.r) {
            while (true) {
                if (i4 <= 0) {
                    i = i2;
                } else {
                    i = i4;
                }
                if (i3 >= i) {
                    break;
                }
                i3++;
                v6f q = v6f.q(i3, 34);
                q.v = 1;
                arrayList.add(q);
            }
        }
        arrayList.add(v6f.F(nm.M(68.0f)));
    }

    private final void g(Object obj, Object obj2) {
        f8f f8fVar = (f8f) obj2;
        ((ula) this.b).j0((ArrayList) obj);
    }

    private final void h(Object obj, Object obj2) {
        n0b n0bVar = (n0b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        f8f f8fVar = (f8f) obj2;
        LinearLayout linearLayout = n0bVar.S1;
        if (linearLayout != null) {
            arrayList.add(v6f.k(linearLayout));
        }
        LinearLayout linearLayout2 = n0bVar.T1;
        if (linearLayout2 != null) {
            arrayList.add(v6f.k(linearLayout2));
        }
    }

    private final void i(Object obj, Object obj2) {
        String str;
        a1b a1bVar = (a1b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        f8f f8fVar = (f8f) obj2;
        ArrayList arrayList2 = a1bVar.X1;
        boolean z = a1bVar.o2;
        fg0 fg0Var = a1bVar.a2;
        ArrayList arrayList3 = a1bVar.V1;
        ArrayList arrayList4 = a1bVar.U1;
        fg0 fg0Var2 = a1bVar.Z1;
        fg0 fg0Var3 = a1bVar.Y1;
        ArrayList arrayList5 = a1bVar.W1;
        if (arrayList5 != null && arrayList4 != null && arrayList3 != null) {
            arrayList.add(v6f.F(nm.M(315.0f)));
            int i = 0;
            fg0Var3.a = 0;
            fg0Var3.e();
            fg0Var2.a = 0;
            fg0Var2.e();
            fg0Var.a = 0;
            fg0Var.e();
            int i2 = a1bVar.d2.s;
            if (i2 == 0) {
                String str2 = "GiftPreviewCountModels";
                if (!z) {
                    str = "GiftPreviewCountModels";
                } else {
                    str = "GiftPreviewCountModelsCrafting";
                }
                arrayList.add(v6f.g(nm.X2(fj6.H(',', str, arrayList5.size()))));
                int size = arrayList5.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj3 = arrayList5.get(i3);
                    i3++;
                    arrayList.add(x0b.i(i2, new w0b((jsc) fg0Var3.e(), (psc) fg0Var2.e(), (lsc) obj3)));
                }
                if (!arrayList2.isEmpty()) {
                    if (z) {
                        str2 = "GiftPreviewCountModelsCrafting2";
                    }
                    arrayList.add(v6f.g(nm.X2(fj6.H(',', str2, arrayList5.size()))));
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj4 = arrayList2.get(i);
                        i++;
                        arrayList.add(x0b.i(i2, new w0b((jsc) fg0Var3.e(), (psc) fg0Var2.e(), (lsc) obj4)));
                    }
                }
            } else if (i2 == 1) {
                arrayList.add(v6f.g(nm.X2(fj6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
                int size3 = arrayList4.size();
                while (i < size3) {
                    Object obj5 = arrayList4.get(i);
                    i++;
                    arrayList.add(x0b.i(i2, new w0b((jsc) obj5, (psc) fg0Var2.e(), (lsc) fg0Var.e())));
                }
            } else if (i2 == 2) {
                arrayList.add(v6f.g(nm.X2(fj6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
                int size4 = arrayList3.size();
                while (i < size4) {
                    Object obj6 = arrayList3.get(i);
                    i++;
                    arrayList.add(x0b.i(i2, new w0b((jsc) fg0Var3.e(), (psc) obj6, (lsc) fg0Var.e())));
                }
            }
        }
    }

    private final void j(Object obj, Object obj2) {
        ((l9b) this.b).N0((ArrayList) obj, (f8f) obj2);
    }

    private final void k(Object obj, Object obj2) {
        int i;
        String e;
        w8b w8bVar = (w8b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        f8f f8fVar = (f8f) obj2;
        arrayList.add(v6f.k(w8bVar.R1));
        arrayList.add(v6f.v(fj6.M0(2131743629, null)));
        ArrayList r = h7b.v(w8bVar.a, false).r();
        if (r != null && !r.isEmpty()) {
            int i2 = 0;
            int i3 = 1;
            for (int i4 = 0; i4 < r.size(); i4++) {
                dtc dtcVar = (dtc) r.get(i4);
                if (!w8bVar.W1 && dtcVar.extended) {
                    i2++;
                } else {
                    int i5 = i3 + 1;
                    int i6 = x8b.b;
                    v6f M = v6f.M(x8b.class);
                    M.d = i4;
                    M.A = i3;
                    long j = dtcVar.stars;
                    M.C = j;
                    M.m = fj6.H(' ', "StarsCount", (int) j);
                    if (dtcVar.loadingStorePrice) {
                        e = null;
                    } else {
                        e = ck0.h().e(dtcVar.amount, dtcVar.currency);
                    }
                    M.n = e;
                    M.H = dtcVar;
                    arrayList.add(M);
                    i3 = i5;
                }
            }
            boolean z = w8bVar.W1;
            if (!z && i2 > 0) {
                if (z) {
                    i = 2131747377;
                } else {
                    i = 2131747368;
                }
                String M0 = fj6.M0(i, null);
                int i7 = t8b.b;
                v6f M2 = v6f.M(t8b.class);
                M2.d = -1;
                M2.m = M0;
                M2.f = !w8bVar.W1;
                M2.r = true;
                arrayList.add(M2);
            }
        } else {
            arrayList.add(v6f.p(31));
            arrayList.add(v6f.p(31));
            arrayList.add(v6f.p(31));
        }
        arrayList.add(v6f.k(w8bVar.S1));
    }

    private final void l(Object obj, Object obj2) {
        a9b a9bVar = (a9b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        f8f f8fVar = (f8f) obj2;
        long j = a9bVar.R1;
        ys0 ys0Var = a9bVar.S1;
        arrayList.add(v6f.m(ys0Var));
        boolean z = a9bVar.X1;
        if (z) {
            arrayList.add(v6f.v(fj6.M0(2131743629, null)));
        }
        ArrayList w = h7b.v(a9bVar.a, false).w();
        if (z) {
            if (w != null && !w.isEmpty()) {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    mtc mtcVar = (mtc) w.get(i4);
                    if (mtcVar.stars >= j) {
                        if (mtcVar.extended && !a9bVar.Z1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(x8b.i(i4, i3, mtcVar));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                int i5 = 2131747368;
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(v6f.k(ys0Var));
                    arrayList.add(v6f.v(fj6.M0(2131743629, null)));
                    int i6 = 0;
                    for (int i7 = 0; i7 < w.size(); i7++) {
                        mtc mtcVar2 = (mtc) w.get(i7);
                        if (mtcVar2.stars >= j) {
                            arrayList.add(x8b.i(i7, i3, mtcVar2));
                            i6++;
                            i3++;
                        }
                    }
                    if (i6 == 0) {
                        int i8 = 0;
                        while (i8 < w.size()) {
                            arrayList.add(x8b.i(i8, i3, (mtc) w.get(i8)));
                            i8++;
                            i3++;
                        }
                        boolean z3 = a9bVar.Z1;
                        if (!z3 && i2 > 0) {
                            if (z3) {
                                i5 = 2131747377;
                            }
                            String M0 = fj6.M0(i5, null);
                            int i9 = t8b.b;
                            v6f M = v6f.M(t8b.class);
                            M.d = -1;
                            M.m = M0;
                            M.f = !a9bVar.Z1;
                            M.r = true;
                            arrayList.add(M);
                        }
                    } else {
                        a9bVar.Z1 = true;
                    }
                } else if (i > 0) {
                    boolean z4 = a9bVar.Z1;
                    if (!z4 && i2 > 0) {
                        if (z4) {
                            i5 = 2131747377;
                        }
                        String M02 = fj6.M0(i5, null);
                        int i10 = t8b.b;
                        v6f M2 = v6f.M(t8b.class);
                        M2.d = -1;
                        M2.m = M02;
                        M2.f = !a9bVar.Z1;
                        M2.r = true;
                        arrayList.add(M2);
                    }
                } else {
                    int i11 = 0;
                    while (i11 < w.size()) {
                        arrayList.add(x8b.i(i11, i3, (mtc) w.get(i11)));
                        i11++;
                        i3++;
                    }
                }
            } else {
                arrayList.add(v6f.p(31));
                arrayList.add(v6f.p(31));
                arrayList.add(v6f.p(31));
            }
        }
        arrayList.add(v6f.k(a9bVar.T1));
    }

    @Override
    public final void a(java.lang.Object r30, java.lang.Object r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ps8.a(java.lang.Object, java.lang.Object):void");
    }
}
