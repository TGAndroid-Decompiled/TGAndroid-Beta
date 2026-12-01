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
public final class dka implements Runnable {
    public final byte a;
    public final Object b;
    public final int c;
    public final Object d;
    public final Object e;

    public dka(int i, Object obj, Object obj2, Object obj3, byte b) {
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
                ij.c0(i2, (TLRPC.TL_error) obj2, ((foa) obj3).y1, (TLRPC.TL_messages_editMessage) obj, new Object[0]);
                return;
            case 1:
                ((foa) obj3).N0((z77) obj2, (View) obj, i2, false);
                return;
            case 2:
                ((foa) obj3).B0(i2, (TL_stories.StoryItem) obj2, (String) obj);
                return;
            case 3:
                bna bnaVar = (bna) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                String str = (String) obj;
                foa foaVar = bnaVar.w;
                if (bnaVar.h != 0) {
                    if (i2 == bnaVar.n) {
                        int b2 = bnaVar.b();
                        bnaVar.f = arrayList;
                        bnaVar.s--;
                        int b3 = bnaVar.b();
                        if (bnaVar.s == 0 || b3 != 0) {
                            foaVar.z1(false);
                        }
                        int i3 = 0;
                        while (true) {
                            zma[] zmaVarArr = foaVar.n0;
                            if (i3 < zmaVarArr.length) {
                                zma zmaVar = zmaVarArr[i3];
                                if (zmaVar.F == bnaVar.r) {
                                    if (bnaVar.s == 0 && b3 == 0) {
                                        zmaVar.w.d.setText(ue6.a0("NoResultFoundFor", null, 2131747887, str));
                                        zmaVarArr[i3].w.f.setVisibility(8);
                                        zmaVarArr[i3].w.e(false, true);
                                    } else if (b2 == 0) {
                                        foaVar.i(zmaVar.h, 0, null);
                                    }
                                }
                                i3++;
                            } else {
                                bnaVar.f();
                            }
                        }
                    }
                    bnaVar.h = 0;
                    return;
                }
                return;
            case 4:
                int i4 = this.c;
                xza xzaVar = new xza((Context) obj3, i4, dgc.h(i4).e(), (atb) obj2, null);
                xzaVar.i2((TL_stars.SavedStarGift) obj, null);
                xzaVar.show();
                return;
            case 5:
                m8b m8bVar = (m8b) obj3;
                m8bVar.m((Bitmap) obj2, this.c, m8bVar.U, m8bVar.V, (pe8) obj);
                return;
            case 6:
                xab xabVar = (xab) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) obj;
                AbstractSet abstractSet = xabVar.k;
                int i5 = xabVar.f;
                AbstractSet abstractSet2 = xabVar.l;
                xabVar.A = -1;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b4 = xabVar.e;
                sb.append((int) b4);
                sb.append("{");
                long j = xabVar.d;
                sb.append(j);
                sb.append("} loaded {");
                sb.append(ebb.k0(arrayList2));
                nm9.r("}", sb);
                ArrayList arrayList3 = xabVar.g;
                arrayList3.clear();
                arrayList3.addAll(tL_stories_stories.pinned_to_top);
                int i6 = xabVar.c;
                fg7.s1(i6).j4(tL_stories_stories.users, false);
                fg7.s1(i6).c4(tL_stories_stories.chats, false);
                vi7.a0(i6).n1(tL_stories_stories.users, tL_stories_stories.chats, true, true);
                xabVar.u = false;
                xabVar.s = tL_stories_stories.count;
                for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                    xabVar.t((z77) arrayList2.get(i7), false);
                }
                if (abstractSet2.size() >= xabVar.s) {
                    z = true;
                } else {
                    z = false;
                }
                xabVar.r = z;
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
                        int n = xabVar.n();
                        Iterator it = abstractSet.iterator();
                        while (it.hasNext()) {
                            Integer num2 = (Integer) it.next();
                            int intValue2 = num2.intValue();
                            if (!abstractSet2.contains(num2) && intValue2 >= i2 && intValue2 <= n) {
                                it.remove();
                                xabVar.u(intValue2, false);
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
                            xabVar.u(intValue3, false);
                        }
                    }
                }
                xabVar.d(true);
                if (xabVar.r) {
                    HashMap hashMap = xab.B;
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        xab.B = hashMap;
                    }
                    hashMap.put(Integer.valueOf(Objects.hash(Integer.valueOf(i6), Integer.valueOf(b4), Long.valueOf(j), Integer.valueOf(i5))), Long.valueOf(System.currentTimeMillis()));
                } else {
                    xabVar.w();
                }
                xabVar.x();
                return;
            case 7:
                dkb dkbVar = (dkb) obj3;
                String[] strArr = (String[]) obj2;
                String str2 = (String) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int i9 = dkbVar.a;
                nv6 d0 = nv6.d0(i9);
                dg dgVar = new dg(dkbVar, str2, this.c, hashSet, arrayList5);
                if (wja.E && dgc.h(i9).p()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                d0.W(strArr, str2, true, dgVar, z2);
                return;
            case 8:
                dkb dkbVar2 = (dkb) obj3;
                String str3 = (String) obj2;
                ArrayList arrayList6 = (ArrayList) obj;
                if (i2 == dkbVar2.L) {
                    dkbVar2.K = str3;
                    dkbVar2.J = (byte) 2;
                    arrayList6.remove(arrayList6.size() - 1);
                    if (!arrayList6.isEmpty()) {
                        dkbVar2.y = false;
                        dkbVar2.w = false;
                        dkbVar2.b();
                        idb idbVar = dkbVar2.d;
                        if (idbVar != null) {
                            idbVar.setVisibility(0);
                            dkbVar2.d.invalidate();
                        }
                        dkbVar2.x = arrayList6;
                        c30 c30Var = dkbVar2.f;
                        if (c30Var != null) {
                            c30Var.f();
                            return;
                        }
                        return;
                    }
                    dkbVar2.y = true;
                    dkbVar2.f();
                    return;
                }
                return;
            case 9:
                c1 c1Var = (c1) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj2;
                we7 we7Var = (we7) obj;
                if (i2 != etb.wm) {
                    c1Var.run();
                    return;
                }
                etb.km = sparseIntArray;
                we7Var.run();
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
                ewb ewbVar = (ewb) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable drawable = ((qf2) obj2).b;
                if (drawable instanceof tk7) {
                    tk7 tk7Var = (tk7) drawable;
                    tk7Var.r(i2, ewb.f(bitmap));
                    tk7Var.s(ewbVar.M);
                    ewbVar.invalidate();
                    return;
                }
                return;
            case 12:
                qyb qybVar = (qyb) obj3;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) obj2;
                ov1 ov1Var = (ov1) obj;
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
                qybVar.H.k.media = tL_messageMediaToDo;
                ov1Var.getSendMessagesHelper().s(qybVar.H, null, null, null, null, null, null, null, false, false, null);
                ov1Var.Fd(false);
                qybVar.b(false);
                return;
            case 13:
                g2c g2cVar = (g2c) obj3;
                ArrayList arrayList9 = (ArrayList) obj2;
                ArrayList arrayList10 = (ArrayList) obj;
                ArrayList arrayList11 = g2cVar.d;
                ArrayList arrayList12 = g2cVar.c;
                if (i2 == g2cVar.f) {
                    arrayList12.clear();
                    arrayList11.clear();
                    if (arrayList9 != null) {
                        arrayList12.addAll(arrayList9);
                        arrayList11.addAll(arrayList10);
                    }
                    g2cVar.f();
                    boolean isEmpty = arrayList12.isEmpty();
                    j44 j44Var = g2cVar.h.r;
                    if (isEmpty) {
                        j44Var.setVisibility(0);
                        return;
                    } else {
                        j44Var.setVisibility(8);
                        return;
                    }
                }
                return;
            default:
                la0 la0Var = (la0) obj3;
                db0 db0Var = (db0) obj2;
                Runnable runnable = (Runnable) obj;
                xw9 xw9Var = (xw9) la0Var.f;
                try {
                    try {
                        xw9 xw9Var2 = (xw9) la0Var.c;
                        Objects.requireNonNull(xw9Var2);
                        xw9Var.f(new tfc(xw9Var2, (byte) 1));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) la0Var.a).getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                            la0Var.a(db0Var, i2);
                        } else {
                            xw9Var.f(new af(la0Var, db0Var, i2, (byte) 20));
                        }
                    } catch (ulb unused) {
                        ((un3) la0Var.d).F(db0Var, i2 + 1, false);
                    }
                    return;
                } finally {
                    runnable.run();
                }
        }
    }

    public dka(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = i;
        this.d = obj2;
        this.e = obj3;
    }

    public dka(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = i;
        this.e = obj3;
    }

    public dka(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = i;
    }
}
