package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.SparseIntArray;
import android.view.View;
import j$.util.Objects;
import java.io.Serializable;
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
public final class fia implements Runnable {
    public final byte a;
    public final Object b;
    public final int c;
    public final Object d;
    public final Object e;

    public fia(byte b, int i, Serializable serializable, Object obj, Object obj2) {
        this.a = b;
        this.b = obj;
        this.c = i;
        this.d = obj2;
        this.e = serializable;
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
                ((sla) obj3).N0((y57) obj2, (View) obj, i2, false);
                return;
            case 1:
                ((sla) obj3).B0(i2, (TL_stories.StoryItem) obj2, (String) obj);
                return;
            case 2:
                pka pkaVar = (pka) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                String str = (String) obj;
                sla slaVar = pkaVar.w;
                if (pkaVar.h != 0) {
                    if (i2 == pkaVar.n) {
                        int b2 = pkaVar.b();
                        pkaVar.f = arrayList;
                        pkaVar.s--;
                        int b3 = pkaVar.b();
                        if (pkaVar.s == 0 || b3 != 0) {
                            slaVar.z1(false);
                        }
                        int i3 = 0;
                        while (true) {
                            nka[] nkaVarArr = slaVar.n0;
                            if (i3 < nkaVarArr.length) {
                                nka nkaVar = nkaVarArr[i3];
                                if (nkaVar.F == pkaVar.r) {
                                    if (pkaVar.s == 0 && b3 == 0) {
                                        nkaVar.w.d.setText(sc6.a0("NoResultFoundFor", null, 2131747889, str));
                                        nkaVarArr[i3].w.f.setVisibility(8);
                                        nkaVarArr[i3].w.e(false, true);
                                    } else if (b2 == 0) {
                                        slaVar.i(nkaVar.h, 0, null);
                                    }
                                }
                                i3++;
                            } else {
                                pkaVar.f();
                            }
                        }
                    }
                    pkaVar.h = 0;
                    return;
                }
                return;
            case 3:
                int i4 = this.c;
                kxa kxaVar = new kxa((Context) obj3, i4, pdc.h(i4).e(), (kqb) obj2, null);
                kxaVar.o2((TL_stars.SavedStarGift) obj, null);
                kxaVar.show();
                return;
            case 4:
                a6b a6bVar = (a6b) obj3;
                a6bVar.m((Bitmap) obj2, this.c, a6bVar.U, a6bVar.V, (ec8) obj);
                return;
            case 5:
                l8b l8bVar = (l8b) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) obj;
                AbstractSet abstractSet = l8bVar.k;
                int i5 = l8bVar.f;
                AbstractSet abstractSet2 = l8bVar.l;
                l8bVar.A = -1;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b4 = l8bVar.e;
                sb.append((int) b4);
                sb.append("{");
                long j = l8bVar.d;
                sb.append(j);
                sb.append("} loaded {");
                sb.append(s8b.k0(arrayList2));
                ck9.s("}", sb);
                ArrayList arrayList3 = l8bVar.g;
                arrayList3.clear();
                arrayList3.addAll(tL_stories_stories.pinned_to_top);
                int i6 = l8bVar.c;
                ce7.s1(i6).j4(tL_stories_stories.users, false);
                ce7.s1(i6).c4(tL_stories_stories.chats, false);
                rg7.a0(i6).n1(tL_stories_stories.users, tL_stories_stories.chats, true, true);
                l8bVar.u = false;
                l8bVar.s = tL_stories_stories.count;
                for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                    l8bVar.t((y57) arrayList2.get(i7), false);
                }
                if (abstractSet2.size() >= l8bVar.s) {
                    z = true;
                } else {
                    z = false;
                }
                l8bVar.r = z;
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
                        int n = l8bVar.n();
                        Iterator it = abstractSet.iterator();
                        while (it.hasNext()) {
                            Integer num2 = (Integer) it.next();
                            int intValue2 = num2.intValue();
                            if (!abstractSet2.contains(num2) && intValue2 >= i2 && intValue2 <= n) {
                                it.remove();
                                l8bVar.u(intValue2, false);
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
                            l8bVar.u(intValue3, false);
                        }
                    }
                }
                l8bVar.d(true);
                if (l8bVar.r) {
                    HashMap hashMap = l8b.B;
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        l8b.B = hashMap;
                    }
                    hashMap.put(Integer.valueOf(Objects.hash(Integer.valueOf(i6), Integer.valueOf(b4), Long.valueOf(j), Integer.valueOf(i5))), Long.valueOf(System.currentTimeMillis()));
                } else {
                    l8bVar.w();
                }
                l8bVar.x();
                return;
            case 6:
                qhb qhbVar = (qhb) obj3;
                String[] strArr = (String[]) obj2;
                String str2 = (String) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int i9 = qhbVar.a;
                ot6 d0 = ot6.d0(i9);
                dg dgVar = new dg(qhbVar, str2, this.c, hashSet, arrayList5);
                if (kha.E && pdc.h(i9).p()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                d0.W(strArr, str2, true, dgVar, z2);
                return;
            case 7:
                qhb qhbVar2 = (qhb) obj3;
                String str3 = (String) obj2;
                ArrayList arrayList6 = (ArrayList) obj;
                if (i2 == qhbVar2.L) {
                    qhbVar2.K = str3;
                    qhbVar2.J = (byte) 2;
                    arrayList6.remove(arrayList6.size() - 1);
                    if (!arrayList6.isEmpty()) {
                        qhbVar2.y = false;
                        qhbVar2.w = false;
                        qhbVar2.b();
                        wab wabVar = qhbVar2.d;
                        if (wabVar != null) {
                            wabVar.setVisibility(0);
                            qhbVar2.d.invalidate();
                        }
                        qhbVar2.x = arrayList6;
                        s20 s20Var = qhbVar2.f;
                        if (s20Var != null) {
                            s20Var.f();
                            return;
                        }
                        return;
                    }
                    qhbVar2.y = true;
                    qhbVar2.f();
                    return;
                }
                return;
            case 8:
                c1 c1Var = (c1) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj2;
                tc7 tc7Var = (tc7) obj;
                if (i2 != pqb.wm) {
                    c1Var.run();
                    return;
                }
                pqb.km = sparseIntArray;
                tc7Var.run();
                return;
            case 9:
                d0 d0Var = (d0) obj3;
                ArrayList arrayList7 = (ArrayList) obj2;
                ArrayList arrayList8 = (ArrayList) obj;
                ThemeEditorView.EditorAlert editorAlert = d0Var.r;
                v vVar = editorAlert.m1;
                if (i2 == d0Var.d) {
                    d0 d0Var2 = editorAlert.s1;
                    if (vVar.getAdapter() != d0Var2) {
                        editorAlert.z1 = editorAlert.E0();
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
                        editorAlert.z1 = editorAlert.E0();
                    }
                    d0Var.e = arrayList7;
                    d0Var.f = arrayList8;
                    d0Var.f();
                    if (!z4 && !z3 && (i = editorAlert.z1) > 0) {
                        editorAlert.q1.g1(0, -i);
                        editorAlert.z1 = -1000;
                    }
                    editorAlert.o1.c();
                    return;
                }
                return;
            case 10:
                ptb ptbVar = (ptb) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable drawable = ((we2) obj2).b;
                if (drawable instanceof pi7) {
                    pi7 pi7Var = (pi7) drawable;
                    pi7Var.r(i2, ptb.f(bitmap));
                    pi7Var.s(ptbVar.M);
                    ptbVar.invalidate();
                    return;
                }
                return;
            case 11:
                bwb bwbVar = (bwb) obj3;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) obj2;
                cv1 cv1Var = (cv1) obj;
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
                bwbVar.H.k.media = tL_messageMediaToDo;
                cv1Var.getSendMessagesHelper().s(bwbVar.H, null, null, null, null, null, null, null, false, false, null);
                cv1Var.Fd(false);
                bwbVar.b(false);
                return;
            case 12:
                qzb qzbVar = (qzb) obj3;
                ArrayList arrayList9 = (ArrayList) obj2;
                ArrayList arrayList10 = (ArrayList) obj;
                ArrayList arrayList11 = qzbVar.d;
                ArrayList arrayList12 = qzbVar.c;
                if (i2 == qzbVar.f) {
                    arrayList12.clear();
                    arrayList11.clear();
                    if (arrayList9 != null) {
                        arrayList12.addAll(arrayList9);
                        arrayList11.addAll(arrayList10);
                    }
                    qzbVar.f();
                    boolean isEmpty = arrayList12.isEmpty();
                    k34 k34Var = qzbVar.h.r;
                    if (isEmpty) {
                        k34Var.setVisibility(0);
                        return;
                    } else {
                        k34Var.setVisibility(8);
                        return;
                    }
                }
                return;
            default:
                ba0 ba0Var = (ba0) obj3;
                ta0 ta0Var = (ta0) obj2;
                Runnable runnable = (Runnable) obj;
                mu9 mu9Var = (mu9) ba0Var.f;
                try {
                    try {
                        mu9 mu9Var2 = (mu9) ba0Var.c;
                        Objects.requireNonNull(mu9Var2);
                        mu9Var.f(new fdc(mu9Var2, (byte) 1));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) ba0Var.a).getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                            ba0Var.a(ta0Var, i2);
                        } else {
                            mu9Var.f(new af(ba0Var, ta0Var, i2, (byte) 20));
                        }
                    } catch (hjb unused) {
                        ((zm3) ba0Var.d).E(ta0Var, i2 + 1, false);
                    }
                    return;
                } finally {
                    runnable.run();
                }
        }
    }

    public fia(int i, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = i;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public fia(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = i;
        this.e = obj3;
    }

    public fia(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = i;
    }
}
