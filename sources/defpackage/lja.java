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
public final class lja implements Runnable {
    public final byte a;
    public final Object b;
    public final int c;
    public final Object d;
    public final Object e;

    public lja(byte b, int i, Serializable serializable, Object obj, Object obj2) {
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
                ((yma) obj3).N0((a77) obj2, (View) obj, i2, false);
                return;
            case 1:
                ((yma) obj3).B0(i2, (TL_stories.StoryItem) obj2, (String) obj);
                return;
            case 2:
                vla vlaVar = (vla) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                String str = (String) obj;
                yma ymaVar = vlaVar.w;
                if (vlaVar.h != 0) {
                    if (i2 == vlaVar.n) {
                        int b2 = vlaVar.b();
                        vlaVar.f = arrayList;
                        vlaVar.s--;
                        int b3 = vlaVar.b();
                        if (vlaVar.s == 0 || b3 != 0) {
                            ymaVar.z1(false);
                        }
                        int i3 = 0;
                        while (true) {
                            tla[] tlaVarArr = ymaVar.n0;
                            if (i3 < tlaVarArr.length) {
                                tla tlaVar = tlaVarArr[i3];
                                if (tlaVar.F == vlaVar.r) {
                                    if (vlaVar.s == 0 && b3 == 0) {
                                        tlaVar.w.d.setText(xd6.a0("NoResultFoundFor", null, 2131747889, str));
                                        tlaVarArr[i3].w.f.setVisibility(8);
                                        tlaVarArr[i3].w.e(false, true);
                                    } else if (b2 == 0) {
                                        ymaVar.i(tlaVar.h, 0, null);
                                    }
                                }
                                i3++;
                            } else {
                                vlaVar.f();
                            }
                        }
                    }
                    vlaVar.h = 0;
                    return;
                }
                return;
            case 3:
                int i4 = this.c;
                sya syaVar = new sya((Context) obj3, i4, wec.h(i4).e(), (trb) obj2, null);
                syaVar.o2((TL_stars.SavedStarGift) obj, null);
                syaVar.show();
                return;
            case 4:
                g7b g7bVar = (g7b) obj3;
                g7bVar.m((Bitmap) obj2, this.c, g7bVar.U, g7bVar.V, (ld8) obj);
                return;
            case 5:
                s9b s9bVar = (s9b) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) obj;
                AbstractSet abstractSet = s9bVar.k;
                int i5 = s9bVar.f;
                AbstractSet abstractSet2 = s9bVar.l;
                s9bVar.A = -1;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b4 = s9bVar.e;
                sb.append((int) b4);
                sb.append("{");
                long j = s9bVar.d;
                sb.append(j);
                sb.append("} loaded {");
                sb.append(z9b.k0(arrayList2));
                jl9.r("}", sb);
                ArrayList arrayList3 = s9bVar.g;
                arrayList3.clear();
                arrayList3.addAll(tL_stories_stories.pinned_to_top);
                int i6 = s9bVar.c;
                ef7.s1(i6).j4(tL_stories_stories.users, false);
                ef7.s1(i6).c4(tL_stories_stories.chats, false);
                uh7.a0(i6).n1(tL_stories_stories.users, tL_stories_stories.chats, true, true);
                s9bVar.u = false;
                s9bVar.s = tL_stories_stories.count;
                for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                    s9bVar.t((a77) arrayList2.get(i7), false);
                }
                if (abstractSet2.size() >= s9bVar.s) {
                    z = true;
                } else {
                    z = false;
                }
                s9bVar.r = z;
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
                        int n = s9bVar.n();
                        Iterator it = abstractSet.iterator();
                        while (it.hasNext()) {
                            Integer num2 = (Integer) it.next();
                            int intValue2 = num2.intValue();
                            if (!abstractSet2.contains(num2) && intValue2 >= i2 && intValue2 <= n) {
                                it.remove();
                                s9bVar.u(intValue2, false);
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
                            s9bVar.u(intValue3, false);
                        }
                    }
                }
                s9bVar.d(true);
                if (s9bVar.r) {
                    HashMap hashMap = s9b.B;
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        s9b.B = hashMap;
                    }
                    hashMap.put(Integer.valueOf(Objects.hash(Integer.valueOf(i6), Integer.valueOf(b4), Long.valueOf(j), Integer.valueOf(i5))), Long.valueOf(System.currentTimeMillis()));
                } else {
                    s9bVar.w();
                }
                s9bVar.x();
                return;
            case 6:
                xib xibVar = (xib) obj3;
                String[] strArr = (String[]) obj2;
                String str2 = (String) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int i9 = xibVar.a;
                qu6 d0 = qu6.d0(i9);
                eg egVar = new eg(xibVar, str2, this.c, hashSet, arrayList5);
                if (qia.E && wec.h(i9).p()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                d0.W(strArr, str2, true, egVar, z2);
                return;
            case 7:
                xib xibVar2 = (xib) obj3;
                String str3 = (String) obj2;
                ArrayList arrayList6 = (ArrayList) obj;
                if (i2 == xibVar2.L) {
                    xibVar2.K = str3;
                    xibVar2.J = (byte) 2;
                    arrayList6.remove(arrayList6.size() - 1);
                    if (!arrayList6.isEmpty()) {
                        xibVar2.y = false;
                        xibVar2.w = false;
                        xibVar2.b();
                        ecb ecbVar = xibVar2.d;
                        if (ecbVar != null) {
                            ecbVar.setVisibility(0);
                            xibVar2.d.invalidate();
                        }
                        xibVar2.x = arrayList6;
                        s20 s20Var = xibVar2.f;
                        if (s20Var != null) {
                            s20Var.f();
                            return;
                        }
                        return;
                    }
                    xibVar2.y = true;
                    xibVar2.f();
                    return;
                }
                return;
            case 8:
                c1 c1Var = (c1) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj2;
                vd7 vd7Var = (vd7) obj;
                if (i2 != xrb.wm) {
                    c1Var.run();
                    return;
                }
                xrb.km = sparseIntArray;
                vd7Var.run();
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
                xub xubVar = (xub) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable drawable = ((xe2) obj2).b;
                if (drawable instanceof sj7) {
                    sj7 sj7Var = (sj7) drawable;
                    sj7Var.r(i2, xub.f(bitmap));
                    sj7Var.s(xubVar.M);
                    xubVar.invalidate();
                    return;
                }
                return;
            case 11:
                ixb ixbVar = (ixb) obj3;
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
                ixbVar.H.k.media = tL_messageMediaToDo;
                cv1Var.getSendMessagesHelper().s(ixbVar.H, null, null, null, null, null, null, null, false, false, null);
                cv1Var.Fd(false);
                ixbVar.b(false);
                return;
            case 12:
                x0c x0cVar = (x0c) obj3;
                ArrayList arrayList9 = (ArrayList) obj2;
                ArrayList arrayList10 = (ArrayList) obj;
                ArrayList arrayList11 = x0cVar.d;
                ArrayList arrayList12 = x0cVar.c;
                if (i2 == x0cVar.f) {
                    arrayList12.clear();
                    arrayList11.clear();
                    if (arrayList9 != null) {
                        arrayList12.addAll(arrayList9);
                        arrayList11.addAll(arrayList10);
                    }
                    x0cVar.f();
                    boolean isEmpty = arrayList12.isEmpty();
                    n34 n34Var = x0cVar.h.r;
                    if (isEmpty) {
                        n34Var.setVisibility(0);
                        return;
                    } else {
                        n34Var.setVisibility(8);
                        return;
                    }
                }
                return;
            default:
                ba0 ba0Var = (ba0) obj3;
                ta0 ta0Var = (ta0) obj2;
                Runnable runnable = (Runnable) obj;
                uv9 uv9Var = (uv9) ba0Var.f;
                try {
                    try {
                        uv9 uv9Var2 = (uv9) ba0Var.c;
                        Objects.requireNonNull(uv9Var2);
                        uv9Var.f(new mec(uv9Var2, (byte) 1));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) ba0Var.a).getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                            ba0Var.a(ta0Var, i2);
                        } else {
                            uv9Var.f(new bf(ba0Var, ta0Var, i2, (byte) 20));
                        }
                    } catch (okb unused) {
                        ((cn3) ba0Var.d).E(ta0Var, i2 + 1, false);
                    }
                    return;
                } finally {
                    runnable.run();
                }
        }
    }

    public lja(int i, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = i;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public lja(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = i;
        this.e = obj3;
    }

    public lja(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = i;
    }
}
