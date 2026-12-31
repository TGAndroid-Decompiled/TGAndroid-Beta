package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Cells.f;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;
public final class mwe implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public mwe(z7f z7fVar, ArrayList arrayList, ud udVar) {
        this.a = (byte) 11;
        this.b = z7fVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        long j;
        String str;
        String[] x;
        boolean z;
        byte b = this.a;
        int i = 2;
        int i2 = 0;
        boolean z2 = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                kxe kxeVar = (kxe) obj2;
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                if (kxeVar.n == 3) {
                    sharedPreferences.edit().putBoolean("bganimationhint", true).commit();
                    kxeVar.F0.c(kxeVar.P0[0]);
                    return;
                }
                return;
            case 1:
                ((uxe) obj2).i0((c1d) obj);
                return;
            case 2:
                ((uxe) obj2).f0((String) obj);
                return;
            case 3:
                ((f) obj2).I1((zue) obj);
                return;
            case 4:
                mze mzeVar = (mze) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (mzeVar.n && !mzeVar.l) {
                    mzeVar.d.add(new lze(mzeVar, bitmap));
                    mzeVar.n = false;
                    mzeVar.q.invalidate();
                    return;
                }
                return;
            case 5:
                pm.g((String) obj);
                ((l0f) obj2).b(true);
                return;
            case 6:
                pm.g(z77.i0(((p1d) obj).title, false));
                ((l0f) obj2).b(true);
                return;
            case 7:
                r5f r5fVar = (r5f) obj2;
                ArrayList arrayList = (ArrayList) obj;
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    vi7 vi7Var = (vi7) arrayList.get(i3);
                    long j2 = -vi7Var.a;
                    bm6 bm6Var = (bm6) r5fVar.b.f(j2);
                    if (bm6Var != null) {
                        bm6Var.l(vi7Var.b);
                    }
                    ArrayList arrayList2 = (ArrayList) r5fVar.a.f(j2);
                    if (arrayList2 != null) {
                        int i4 = 0;
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            }
                            if (r5fVar.getMessagesController().F2(vi7Var.a)) {
                                j = nth.n(((fyb) arrayList2.get(i4)).from_id);
                            } else {
                                j = ((fyb) arrayList2.get(i4)).id;
                            }
                            if (j == vi7Var.b) {
                                arrayList2.remove(i4);
                                r5fVar.getNotificationCenter().k(116, Long.valueOf(-j2), Long.valueOf(vi7Var.b));
                                hashSet.add(Long.valueOf(j2));
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    r5fVar.z(((Long) it.next()).longValue(), true);
                }
                return;
            case 8:
                Bundle bundle = new Bundle();
                l6f l6fVar = (l6f) ((xc9) obj2).c;
                bundle.putLong("dialog_id", -l6fVar.a);
                bundle.putLong("topic_id", ((fyb) obj).id);
                l6fVar.presentFragment(new d09(bundle, null));
                return;
            case 9:
                i6f i6fVar = (i6f) obj2;
                String str2 = (String) obj;
                ArrayList arrayList3 = i6fVar.i0;
                l6f l6fVar2 = i6fVar.z0;
                String lowerCase = str2.trim().toLowerCase();
                ArrayList arrayList4 = new ArrayList();
                int i5 = 0;
                while (true) {
                    ArrayList arrayList5 = l6fVar2.b;
                    if (i5 < arrayList5.size()) {
                        if (((g6f) arrayList5.get(i5)).c != null && ((g6f) arrayList5.get(i5)).c.title.toLowerCase().contains(lowerCase)) {
                            arrayList4.add(((g6f) arrayList5.get(i5)).c);
                            ((g6f) arrayList5.get(i5)).c.searchQuery = lowerCase;
                        }
                        i5++;
                    } else {
                        arrayList3.clear();
                        arrayList3.addAll(arrayList4);
                        i6fVar.M();
                        if (!arrayList3.isEmpty()) {
                            i6fVar.r0 = false;
                            i6fVar.u0.b(0);
                        }
                        i6fVar.K(str2);
                        return;
                    }
                }
                break;
            case 10:
                o6f o6fVar = (o6f) ((qf1) ((k49) obj2).c).b;
                o6fVar.e.remove(Integer.valueOf(((fyb) obj).id));
                o6fVar.f0();
                return;
            case 11:
                z7f z7fVar = (z7f) obj2;
                gg7.w1(z7fVar.e).m4.e((ArrayList) obj, -z7fVar.f);
                return;
            case 12:
                gg7.w1(((z7f) obj2).e).h3(0, ((g8d) obj).chats.get(0).id, true);
                return;
            case 13:
                ac2 ac2Var = (ac2) obj2;
                npd npdVar = (npd) obj;
                if (ac2Var != null) {
                    if (npdVar.trial_remains_num > 0) {
                        i = 1;
                    }
                    ac2Var.W(i);
                    return;
                }
                return;
            case 14:
                ws7 ws7Var = (ws7) obj2;
                h9f h9fVar = (h9f) obj;
                ws7Var.n(h9fVar, 145);
                ws7Var.n(h9fVar, 146);
                return;
            case 15:
                v9f v9fVar = (v9f) obj2;
                dig digVar = v9fVar.e;
                wd9 g = ((tr5) obj).g();
                f17 f17Var = v9fVar.d;
                dc3 dc3Var = (dc3) digVar.a;
                c94 c94Var = dc3Var.o;
                kwh.a(c94Var, g, (String) f17Var.c, (String) f17Var.d);
                w6b w6bVar = dc3Var.h;
                e94 a = c94Var.a();
                r9f r9fVar = (r9f) w6bVar.b;
                r9fVar.c();
                r9fVar.f.e(-1, new i9b(w6bVar, a));
                if (r9fVar.a()) {
                    xw3 xw3Var = r9fVar.s;
                    xw3Var.getClass();
                    xw3Var.g(a);
                }
                r9fVar.o = null;
                return;
            case 16:
                paf pafVar = (paf) obj2;
                TLObject tLObject = (TLObject) obj;
                xn9 xn9Var = pafVar.r1;
                pafVar.k1 = null;
                if (tLObject instanceof opd) {
                    opd opdVar = (opd) tLObject;
                    if (!opdVar.result.isEmpty() && opdVar.result.get(0) != null) {
                        pafVar.N1 = false;
                        trc trcVar = opdVar.result.get(0);
                        if (xn9Var != null) {
                            xn9Var.set(trcVar);
                            pafVar.G1.D(xn9Var);
                            return;
                        }
                        return;
                    }
                }
                if (pafVar.N1) {
                    pafVar.dismiss();
                    ws7.e().k(302, 1, rf6.M0(2131743359, null));
                    return;
                }
                loa.v(null, 2131743359, new j41((FrameLayout) pafVar.b, pafVar.K0), null);
                iaf iafVar = pafVar.v1.f;
                String str3 = pafVar.u1;
                pafVar.t1 = str3;
                iafVar.setText(paf.H0(str3, null, null));
                return;
            case 17:
                ((ecf) obj).T(((hs1) obj2).b, false, false);
                return;
            case 18:
                hs1 hs1Var = (hs1) obj2;
                ((o8) obj).d(true);
                ebf.a(hs1Var.getContext(), hs1Var.d);
                return;
            case 19:
                hcf hcfVar = (hcf) obj2;
                fcf fcfVar = (fcf) obj;
                View view = fcfVar.g0;
                if ((hcfVar.fragmentView instanceof ViewGroup) && view != null && hcfVar.a != null && (x = cf6.x((str = fcfVar.a))) != null) {
                    ViewGroup viewGroup = (ViewGroup) hcfVar.fragmentView;
                    d05 d05Var = new d05(hcfVar.getParentActivity(), view, hcfVar.getResourceProvider(), new i9b(hcfVar, (byte) 18));
                    d05Var.i(220);
                    d05Var.n = pm.M(292.0f);
                    d05Var.O = 0;
                    d05Var.e0 = true;
                    int u0 = ave.u0(ave.A6, hcfVar.getResourceProvider());
                    int v = cf6.v(str);
                    for (int i6 = 0; i6 < x.length; i6++) {
                        Activity parentActivity = hcfVar.getParentActivity();
                        String w = cf6.w(i6, str);
                        if (i6 == v) {
                            z = true;
                        } else {
                            z = false;
                        }
                        t43 t43Var = xo3.M0;
                        d05Var.a(new m7(parentActivity, w, null, u0, z), 44, new mga(hcfVar, i6, str, fcfVar, (byte) 19));
                    }
                    d05Var.setFocusableInTouchMode(true);
                    d05Var.setOnKeyListener(new cy1(d05Var, (byte) 5));
                    viewGroup.addView(d05Var, new FrameLayout.LayoutParams(-1, -1));
                    d05Var.requestFocus();
                    d05Var.g();
                    return;
                }
                return;
            case 20:
                ((TwoStepVerificationActivity) obj2).x0((jxb) obj);
                return;
            case 21:
                ((TwoStepVerificationActivity) obj2).q0((fzd) obj);
                return;
            case 22:
                ((TwoStepVerificationActivity) obj2).y0((byte[]) obj);
                return;
            case 23:
                ((nef) obj2).u0((String) obj);
                return;
            case 24:
                Runnable runnable = (Runnable) obj;
                for (vk2 vk2Var : ((nef) obj2).s.f) {
                    vk2Var.E(0.0f);
                }
                runnable.run();
                return;
            case 25:
                UndoView undoView = (UndoView) obj2;
                TLObject tLObject2 = (TLObject) obj;
                int i7 = UndoView.m0;
                if (tLObject2 instanceof lqd) {
                    undoView.s.presentFragment(new m((lqd) tLObject2));
                    return;
                }
                return;
            case 26:
                ((aff) obj2).E.onClick((ure) obj);
                return;
            case 27:
                h01 h01Var = (h01) obj2;
                TLObject tLObject3 = (TLObject) obj;
                ugf ugfVar = (ugf) h01Var.g;
                h01Var.d = -1;
                h01Var.b = false;
                if (tLObject3 instanceof zrd) {
                    zrd zrdVar = (zrd) tLObject3;
                    gg7.w1(ugfVar.a).o4(zrdVar.users, false);
                    gg7.w1(ugfVar.a).h4(zrdVar.chats, false);
                    ArrayList<fwc> arrayList6 = zrdVar.gifts;
                    int size = arrayList6.size();
                    int i8 = 0;
                    while (i8 < size) {
                        fwc fwcVar = arrayList6.get(i8);
                        i8++;
                        fwc fwcVar2 = fwcVar;
                        if (fwcVar2 instanceof nxc) {
                            etc etcVar = new etc();
                            etcVar.gift = fwcVar2;
                            etcVar.name_hidden = true;
                            ((ArrayList) h01Var.e).add(etcVar);
                        }
                    }
                    String str4 = zrdVar.next_offset;
                    h01Var.f = str4;
                    h01Var.c = (TextUtils.isEmpty(str4) || zrdVar.gifts.isEmpty()) ? true : true;
                } else {
                    h01Var.c = true;
                }
                ugfVar.V1.O(true);
                pm.i3(new u8f(ugfVar, (byte) 13), 150L);
                return;
            case 28:
                zhf zhfVar = (zhf) obj2;
                TLObject tLObject4 = (TLObject) obj;
                zhfVar.getClass();
                if (tLObject4 != null) {
                    zhfVar.t0 = ((pub) tLObject4).period / 60;
                    zhfVar.getNotificationCenter().k(331, new Object[0]);
                    zhfVar.u0 = false;
                    zhfVar.v0 = System.currentTimeMillis();
                    return;
                }
                return;
            default:
                p39 p39Var = (p39) obj2;
                TLObject tLObject5 = (TLObject) obj;
                ArrayList arrayList7 = (ArrayList) p39Var.d;
                ArrayList arrayList8 = (ArrayList) p39Var.e;
                if (tLObject5 instanceof vld) {
                    arrayList8.clear();
                    arrayList8.addAll(((vld) tLObject5).chats);
                }
                gg7.w1(p39Var.c).h4(arrayList8, false);
                p39Var.b = false;
                p39Var.a = true;
                int size2 = arrayList7.size();
                while (i2 < size2) {
                    Object obj3 = arrayList7.get(i2);
                    i2++;
                    ((Runnable) obj3).run();
                }
                arrayList7.clear();
                return;
        }
    }

    public mwe(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
