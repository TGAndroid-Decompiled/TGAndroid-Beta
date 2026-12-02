package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.SparseIntArray;
import android.view.View;
import j$.util.Objects;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.d0;
import org.telegram.ui.Components.v;
public final class tka implements Runnable {
    public final byte a;
    public final Object b;
    public final int c;
    public final Object d;
    public final Object e;

    public tka(int i, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = i;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        byte b = this.a;
        boolean z4 = true;
        int i2 = this.c;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                qj.c0(i2, (TLRPC.TL_error) obj2, ((uoa) obj3).y1, (TLRPC.TL_messages_editMessage) obj, new Object[0]);
                return;
            case 1:
                ((uoa) obj3).N0((t87) obj2, (View) obj, i2, false);
                return;
            case 2:
                ((uoa) obj3).B0(i2, (TL_stories.StoryItem) obj2, (String) obj);
                return;
            case 3:
                qna qnaVar = (qna) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                String str = (String) obj;
                uoa uoaVar = qnaVar.w;
                if (qnaVar.h != 0) {
                    if (i2 == qnaVar.n) {
                        int b2 = qnaVar.b();
                        qnaVar.f = arrayList;
                        qnaVar.s--;
                        int b3 = qnaVar.b();
                        if (qnaVar.s == 0 || b3 != 0) {
                            uoaVar.z1(false);
                        }
                        int i3 = 0;
                        while (true) {
                            ona[] onaVarArr = uoaVar.n0;
                            if (i3 < onaVarArr.length) {
                                ona onaVar = onaVarArr[i3];
                                if (onaVar.F == qnaVar.r) {
                                    if (qnaVar.s == 0 && b3 == 0) {
                                        onaVar.w.d.setText(pf6.a0("NoResultFoundFor", null, 2131747884, str));
                                        onaVarArr[i3].w.f.setVisibility(8);
                                        onaVarArr[i3].w.e(false, true);
                                    } else if (b2 == 0) {
                                        uoaVar.i(onaVar.h, 0, null);
                                    }
                                }
                                i3++;
                            } else {
                                qnaVar.f();
                            }
                        }
                    }
                    qnaVar.h = 0;
                    return;
                }
                return;
            case 4:
                int i4 = this.c;
                q0b q0bVar = new q0b((Context) obj3, i4, ygc.h(i4).e(), (stb) obj2, null);
                q0bVar.i2((TL_stars.SavedStarGift) obj, null);
                q0bVar.show();
                return;
            case 5:
                f9b f9bVar = (f9b) obj3;
                f9bVar.m((Bitmap) obj2, this.c, f9bVar.U, f9bVar.V, (ff8) obj);
                return;
            case 6:
                qbb qbbVar = (qbb) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) obj;
                AbstractSet abstractSet = qbbVar.k;
                int i5 = qbbVar.f;
                AbstractSet abstractSet2 = qbbVar.l;
                qbbVar.A = -1;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b4 = qbbVar.e;
                sb.append((int) b4);
                sb.append("{");
                long j = qbbVar.d;
                sb.append(j);
                sb.append("} loaded {");
                sb.append(xbb.k0(arrayList2));
                dn9.s("}", sb);
                ArrayList arrayList3 = qbbVar.g;
                arrayList3.clear();
                arrayList3.addAll(tL_stories_stories.pinned_to_top);
                int i6 = qbbVar.c;
                zg7.s1(i6).i4(tL_stories_stories.users, false);
                zg7.s1(i6).b4(tL_stories_stories.chats, false);
                pj7.a0(i6).n1(tL_stories_stories.users, tL_stories_stories.chats, true, true);
                qbbVar.u = false;
                qbbVar.s = tL_stories_stories.count;
                for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                    qbbVar.t((t87) arrayList2.get(i7), false);
                }
                if (abstractSet2.size() >= qbbVar.s) {
                    z = true;
                } else {
                    z = false;
                }
                qbbVar.r = z;
                if (!z) {
                    if (i5 <= 0) {
                        if (i2 == -1) {
                            if (!abstractSet2.isEmpty()) {
                                ArrayList arrayList4 = new ArrayList(abstractSet2);
                                for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                                    Integer num = (Integer) arrayList4.get(i8);
                                    int intValue = num.intValue();
                                    if (!arrayList3.contains(num)) {
                                        i2 = intValue;
                                    }
                                }
                            }
                            i2 = -1;
                        }
                        int n = qbbVar.n();
                        Iterator it = abstractSet.iterator();
                        while (it.hasNext()) {
                            Integer num2 = (Integer) it.next();
                            int intValue2 = num2.intValue();
                            if (!abstractSet2.contains(num2) && intValue2 >= i2 && intValue2 <= n) {
                                it.remove();
                                qbbVar.u(intValue2, false);
                            }
                        }
                    }
                } else {
                    Iterator it2 = abstractSet.iterator();
                    while (it2.hasNext()) {
                        Integer num3 = (Integer) it2.next();
                        int intValue3 = num3.intValue();
                        if (!abstractSet2.contains(num3)) {
                            it2.remove();
                            qbbVar.u(intValue3, false);
                        }
                    }
                }
                qbbVar.d(true);
                if (qbbVar.r) {
                    HashMap hashMap = qbb.B;
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        qbb.B = hashMap;
                    }
                    hashMap.put(Integer.valueOf(Objects.hash(Integer.valueOf(i6), Integer.valueOf(b4), Long.valueOf(j), Integer.valueOf(i5))), Long.valueOf(System.currentTimeMillis()));
                } else {
                    qbbVar.w();
                }
                qbbVar.x();
                return;
            case 7:
                wkb wkbVar = (wkb) obj3;
                String[] strArr = (String[]) obj2;
                String str2 = (String) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int i9 = wkbVar.a;
                hw6 d0 = hw6.d0(i9);
                lg lgVar = new lg(wkbVar, str2, this.c, hashSet, arrayList5);
                if (mka.D && ygc.h(i9).p()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                d0.W(strArr, str2, true, lgVar, z2);
                return;
            case 8:
                wkb wkbVar2 = (wkb) obj3;
                String str3 = (String) obj2;
                ArrayList arrayList6 = (ArrayList) obj;
                if (i2 == wkbVar2.L) {
                    wkbVar2.K = str3;
                    wkbVar2.J = (byte) 2;
                    arrayList6.remove(arrayList6.size() - 1);
                    if (!arrayList6.isEmpty()) {
                        wkbVar2.y = false;
                        wkbVar2.w = false;
                        wkbVar2.b();
                        beb bebVar = wkbVar2.d;
                        if (bebVar != null) {
                            bebVar.setVisibility(0);
                            wkbVar2.d.invalidate();
                        }
                        wkbVar2.x = arrayList6;
                        p30 p30Var = wkbVar2.f;
                        if (p30Var != null) {
                            p30Var.f();
                            return;
                        }
                        return;
                    }
                    wkbVar2.y = true;
                    wkbVar2.f();
                    return;
                }
                return;
            case 9:
                c1 c1Var = (c1) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj2;
                qf7 qf7Var = (qf7) obj;
                if (i2 != xtb.wm) {
                    c1Var.run();
                    return;
                }
                xtb.km = sparseIntArray;
                qf7Var.run();
                return;
            case 10:
                d0 d0Var = (d0) obj3;
                ArrayList arrayList7 = (ArrayList) obj2;
                ArrayList arrayList8 = (ArrayList) obj;
                ThemeEditorView.EditorAlert editorAlert = d0Var.r;
                v vVar = editorAlert.i1;
                if (i2 == d0Var.d) {
                    d0 d0Var2 = editorAlert.o1;
                    if (vVar.getAdapter() != d0Var2) {
                        editorAlert.v1 = editorAlert.y0();
                        vVar.setAdapter(d0Var2);
                        d0Var2.f();
                    }
                    if (!d0Var.e.isEmpty() && arrayList7.isEmpty()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = (d0Var.e.isEmpty() && arrayList7.isEmpty()) ? false : false;
                    if (z3) {
                        editorAlert.v1 = editorAlert.y0();
                    }
                    d0Var.e = arrayList7;
                    d0Var.f = arrayList8;
                    d0Var.f();
                    if (!z4 && !z3 && (i = editorAlert.v1) > 0) {
                        editorAlert.m1.g1(0, -i);
                        editorAlert.v1 = -1000;
                    }
                    editorAlert.k1.c();
                    return;
                }
                return;
            case 11:
                xwb xwbVar = (xwb) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable drawable = ((dg2) obj2).b;
                if (drawable instanceof nl7) {
                    nl7 nl7Var = (nl7) drawable;
                    nl7Var.u(i2, xwb.f(bitmap));
                    nl7Var.v(xwbVar.M);
                    xwbVar.invalidate();
                    return;
                }
                return;
            case 12:
                jzb jzbVar = (jzb) obj3;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) obj2;
                bw1 bw1Var = (bw1) obj;
                int i10 = 0;
                while (i10 < tL_messageMediaToDo.todo.list.size()) {
                    if (tL_messageMediaToDo.todo.list.get(i10).id == i2) {
                        tL_messageMediaToDo.todo.list.remove(i10);
                        i10--;
                    }
                    i10++;
                }
                int i11 = 0;
                while (i11 < tL_messageMediaToDo.completions.size()) {
                    if (tL_messageMediaToDo.completions.get(i11).id == i2) {
                        tL_messageMediaToDo.completions.remove(i11);
                        if (tL_messageMediaToDo.completions.isEmpty()) {
                            tL_messageMediaToDo.flags &= -2;
                        }
                        i11--;
                    }
                    i11++;
                }
                jzbVar.H.k.media = tL_messageMediaToDo;
                bw1Var.getSendMessagesHelper().s(jzbVar.H, null, null, null, null, null, null, null, false, false, null);
                bw1Var.Gd(false);
                jzbVar.b(false);
                return;
            case 13:
                z2c z2cVar = (z2c) obj3;
                ArrayList arrayList9 = (ArrayList) obj2;
                ArrayList arrayList10 = (ArrayList) obj;
                ArrayList arrayList11 = z2cVar.d;
                ArrayList arrayList12 = z2cVar.c;
                if (i2 == z2cVar.f) {
                    arrayList12.clear();
                    arrayList11.clear();
                    if (arrayList9 != null) {
                        arrayList12.addAll(arrayList9);
                        arrayList11.addAll(arrayList10);
                    }
                    z2cVar.f();
                    boolean isEmpty = arrayList12.isEmpty();
                    e54 e54Var = z2cVar.h.r;
                    if (isEmpty) {
                        e54Var.setVisibility(0);
                        return;
                    } else {
                        e54Var.setVisibility(8);
                        return;
                    }
                }
                return;
            default:
                ya0 ya0Var = (ya0) obj3;
                qb0 qb0Var = (qb0) obj2;
                Runnable runnable = (Runnable) obj;
                nx9 nx9Var = (nx9) ya0Var.f;
                try {
                    try {
                        nx9 nx9Var2 = (nx9) ya0Var.c;
                        Objects.requireNonNull(nx9Var2);
                        nx9Var.f(new ogc(nx9Var2, (byte) 1));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) ya0Var.a).getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                            ya0Var.a(qb0Var, i2);
                        } else {
                            nx9Var.f(new jf(ya0Var, qb0Var, i2, (byte) 20));
                        }
                    } catch (nmb unused) {
                        ((no3) ya0Var.d).F(qb0Var, i2 + 1, false);
                    }
                    return;
                } finally {
                    runnable.run();
                }
        }
    }

    public tka(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = i;
        this.d = obj2;
        this.e = obj3;
    }

    public tka(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = i;
        this.e = obj3;
    }

    public tka(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = i;
    }
}
