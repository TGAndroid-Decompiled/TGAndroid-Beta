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
public final class nka implements Runnable {
    public final byte a;
    public final Object b;
    public final int c;
    public final Object d;
    public final Object e;

    public nka(byte b, int i, Serializable serializable, Object obj, Object obj2) {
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
                ((coa) obj3).N0((z77) obj2, (View) obj, i2, false);
                return;
            case 1:
                ((coa) obj3).B0(i2, (TL_stories.StoryItem) obj2, (String) obj);
                return;
            case 2:
                yma ymaVar = (yma) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                String str = (String) obj;
                coa coaVar = ymaVar.w;
                if (ymaVar.h != 0) {
                    if (i2 == ymaVar.n) {
                        int b2 = ymaVar.b();
                        ymaVar.f = arrayList;
                        ymaVar.s--;
                        int b3 = ymaVar.b();
                        if (ymaVar.s == 0 || b3 != 0) {
                            coaVar.z1(false);
                        }
                        int i3 = 0;
                        while (true) {
                            wma[] wmaVarArr = coaVar.n0;
                            if (i3 < wmaVarArr.length) {
                                wma wmaVar = wmaVarArr[i3];
                                if (wmaVar.F == ymaVar.r) {
                                    if (ymaVar.s == 0 && b3 == 0) {
                                        wmaVar.w.d.setText(ue6.a0("NoResultFoundFor", null, 2131747889, str));
                                        wmaVarArr[i3].w.f.setVisibility(8);
                                        wmaVarArr[i3].w.e(false, true);
                                    } else if (b2 == 0) {
                                        coaVar.i(wmaVar.h, 0, null);
                                    }
                                }
                                i3++;
                            } else {
                                ymaVar.f();
                            }
                        }
                    }
                    ymaVar.h = 0;
                    return;
                }
                return;
            case 3:
                int i4 = this.c;
                tza tzaVar = new tza((Context) obj3, i4, yfc.h(i4).e(), (vsb) obj2, null);
                tzaVar.i2((TL_stars.SavedStarGift) obj, null);
                tzaVar.show();
                return;
            case 4:
                i8b i8bVar = (i8b) obj3;
                i8bVar.m((Bitmap) obj2, this.c, i8bVar.U, i8bVar.V, (le8) obj);
                return;
            case 5:
                tab tabVar = (tab) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) obj;
                AbstractSet abstractSet = tabVar.k;
                int i5 = tabVar.f;
                AbstractSet abstractSet2 = tabVar.l;
                tabVar.A = -1;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b4 = tabVar.e;
                sb.append((int) b4);
                sb.append("{");
                long j = tabVar.d;
                sb.append(j);
                sb.append("} loaded {");
                sb.append(abb.k0(arrayList2));
                jm9.r("}", sb);
                ArrayList arrayList3 = tabVar.g;
                arrayList3.clear();
                arrayList3.addAll(tL_stories_stories.pinned_to_top);
                int i6 = tabVar.c;
                fg7.s1(i6).j4(tL_stories_stories.users, false);
                fg7.s1(i6).c4(tL_stories_stories.chats, false);
                ui7.a0(i6).n1(tL_stories_stories.users, tL_stories_stories.chats, true, true);
                tabVar.u = false;
                tabVar.s = tL_stories_stories.count;
                for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                    tabVar.t((z77) arrayList2.get(i7), false);
                }
                if (abstractSet2.size() >= tabVar.s) {
                    z = true;
                } else {
                    z = false;
                }
                tabVar.r = z;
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
                        int n = tabVar.n();
                        Iterator it = abstractSet.iterator();
                        while (it.hasNext()) {
                            Integer num2 = (Integer) it.next();
                            int intValue2 = num2.intValue();
                            if (!abstractSet2.contains(num2) && intValue2 >= i2 && intValue2 <= n) {
                                it.remove();
                                tabVar.u(intValue2, false);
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
                            tabVar.u(intValue3, false);
                        }
                    }
                }
                tabVar.d(true);
                if (tabVar.r) {
                    HashMap hashMap = tab.B;
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        tab.B = hashMap;
                    }
                    hashMap.put(Integer.valueOf(Objects.hash(Integer.valueOf(i6), Integer.valueOf(b4), Long.valueOf(j), Integer.valueOf(i5))), Long.valueOf(System.currentTimeMillis()));
                } else {
                    tabVar.w();
                }
                tabVar.x();
                return;
            case 6:
                zjb zjbVar = (zjb) obj3;
                String[] strArr = (String[]) obj2;
                String str2 = (String) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int i9 = zjbVar.a;
                nv6 d0 = nv6.d0(i9);
                dg dgVar = new dg(zjbVar, str2, this.c, hashSet, arrayList5);
                if (sja.E && yfc.h(i9).p()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                d0.W(strArr, str2, true, dgVar, z2);
                return;
            case 7:
                zjb zjbVar2 = (zjb) obj3;
                String str3 = (String) obj2;
                ArrayList arrayList6 = (ArrayList) obj;
                if (i2 == zjbVar2.L) {
                    zjbVar2.K = str3;
                    zjbVar2.J = (byte) 2;
                    arrayList6.remove(arrayList6.size() - 1);
                    if (!arrayList6.isEmpty()) {
                        zjbVar2.y = false;
                        zjbVar2.w = false;
                        zjbVar2.b();
                        edb edbVar = zjbVar2.d;
                        if (edbVar != null) {
                            edbVar.setVisibility(0);
                            zjbVar2.d.invalidate();
                        }
                        zjbVar2.x = arrayList6;
                        c30 c30Var = zjbVar2.f;
                        if (c30Var != null) {
                            c30Var.f();
                            return;
                        }
                        return;
                    }
                    zjbVar2.y = true;
                    zjbVar2.f();
                    return;
                }
                return;
            case 8:
                c1 c1Var = (c1) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj2;
                we7 we7Var = (we7) obj;
                if (i2 != zsb.wm) {
                    c1Var.run();
                    return;
                }
                zsb.km = sparseIntArray;
                we7Var.run();
                return;
            case 9:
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
            case 10:
                zvb zvbVar = (zvb) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable drawable = ((qf2) obj2).b;
                if (drawable instanceof sk7) {
                    sk7 sk7Var = (sk7) drawable;
                    sk7Var.r(i2, zvb.f(bitmap));
                    sk7Var.s(zvbVar.M);
                    zvbVar.invalidate();
                    return;
                }
                return;
            case 11:
                lyb lybVar = (lyb) obj3;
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
                lybVar.H.k.media = tL_messageMediaToDo;
                ov1Var.getSendMessagesHelper().s(lybVar.H, null, null, null, null, null, null, null, false, false, null);
                ov1Var.Ed(false);
                lybVar.b(false);
                return;
            case 12:
                b2c b2cVar = (b2c) obj3;
                ArrayList arrayList9 = (ArrayList) obj2;
                ArrayList arrayList10 = (ArrayList) obj;
                ArrayList arrayList11 = b2cVar.d;
                ArrayList arrayList12 = b2cVar.c;
                if (i2 == b2cVar.f) {
                    arrayList12.clear();
                    arrayList11.clear();
                    if (arrayList9 != null) {
                        arrayList12.addAll(arrayList9);
                        arrayList11.addAll(arrayList10);
                    }
                    b2cVar.f();
                    boolean isEmpty = arrayList12.isEmpty();
                    j44 j44Var = b2cVar.h.r;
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
                tw9 tw9Var = (tw9) la0Var.f;
                try {
                    try {
                        tw9 tw9Var2 = (tw9) la0Var.c;
                        Objects.requireNonNull(tw9Var2);
                        tw9Var.f(new ofc(tw9Var2, (byte) 1));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) la0Var.a).getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                            la0Var.a(db0Var, i2);
                        } else {
                            tw9Var.f(new af(la0Var, db0Var, i2, (byte) 20));
                        }
                    } catch (qlb unused) {
                        ((un3) la0Var.d).F(db0Var, i2 + 1, false);
                    }
                    return;
                } finally {
                    runnable.run();
                }
        }
    }

    public nka(int i, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = i;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public nka(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = i;
        this.e = obj3;
    }

    public nka(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = i;
    }
}
