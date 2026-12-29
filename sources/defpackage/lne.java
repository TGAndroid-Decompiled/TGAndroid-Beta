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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Cells.f;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;
public final class lne implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public lne(rze rzeVar, ArrayList arrayList, sd sdVar) {
        this.a = (byte) 11;
        this.b = rzeVar;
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
                ooe ooeVar = (ooe) obj2;
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                if (ooeVar.n == 3) {
                    sharedPreferences.edit().putBoolean("bganimationhint", true).commit();
                    ooeVar.F0.c(ooeVar.P0[0]);
                    return;
                }
                return;
            case 1:
                ((yoe) obj2).j0((TLRPC.TL_theme) obj);
                return;
            case 2:
                ((yoe) obj2).i0((String) obj);
                return;
            case 3:
                ((f) obj2).I1((xle) obj);
                return;
            case 4:
                pqe pqeVar = (pqe) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (pqeVar.n && !pqeVar.l) {
                    pqeVar.d.add(new oqe(pqeVar, bitmap));
                    pqeVar.n = false;
                    pqeVar.q.invalidate();
                    return;
                }
                return;
            case 5:
                nm.g((String) obj);
                ((pre) obj2).b(true);
                return;
            case 6:
                nm.g(dc7.i0(((gvc) obj).title, false));
                ((pre) obj2).b(true);
                return;
            case 7:
                wwe wweVar = (wwe) obj2;
                ArrayList arrayList = (ArrayList) obj;
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    bn7 bn7Var = (bn7) arrayList.get(i3);
                    long j2 = -bn7Var.a;
                    sp6 sp6Var = (sp6) wweVar.b.f(j2);
                    if (sp6Var != null) {
                        sp6Var.l(bn7Var.b);
                    }
                    ArrayList arrayList2 = (ArrayList) wweVar.a.f(j2);
                    if (arrayList2 != null) {
                        int i4 = 0;
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            }
                            if (wweVar.getMessagesController().F2(bn7Var.a)) {
                                j = gj3.n(((TLRPC.TL_forumTopic) arrayList2.get(i4)).from_id);
                            } else {
                                j = ((TLRPC.TL_forumTopic) arrayList2.get(i4)).id;
                            }
                            if (j == bn7Var.b) {
                                arrayList2.remove(i4);
                                wweVar.getNotificationCenter().k(116, Long.valueOf(-j2), Long.valueOf(bn7Var.b));
                                hashSet.add(Long.valueOf(j2));
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    wweVar.z(((Long) it.next()).longValue(), true);
                }
                return;
            case 8:
                Bundle bundle = new Bundle();
                xxe xxeVar = ((fxe) obj2).b;
                bundle.putLong("dialog_id", -xxeVar.a);
                bundle.putLong("topic_id", ((TLRPC.TL_forumTopic) obj).id);
                xxeVar.presentFragment(new j59(bundle, null));
                return;
            case 9:
                txe txeVar = (txe) obj2;
                String str2 = (String) obj;
                ArrayList arrayList3 = txeVar.i0;
                xxe xxeVar2 = txeVar.z0;
                String lowerCase = str2.trim().toLowerCase();
                ArrayList arrayList4 = new ArrayList();
                int i5 = 0;
                while (true) {
                    ArrayList arrayList5 = xxeVar2.b;
                    if (i5 < arrayList5.size()) {
                        if (((qxe) arrayList5.get(i5)).c != null && ((qxe) arrayList5.get(i5)).c.title.toLowerCase().contains(lowerCase)) {
                            arrayList4.add(((qxe) arrayList5.get(i5)).c);
                            ((qxe) arrayList5.get(i5)).c.searchQuery = lowerCase;
                        }
                        i5++;
                    } else {
                        arrayList3.clear();
                        arrayList3.addAll(arrayList4);
                        txeVar.N();
                        if (!arrayList3.isEmpty()) {
                            txeVar.r0 = false;
                            txeVar.u0.b(0);
                        }
                        txeVar.L(str2);
                        return;
                    }
                }
                break;
            case 10:
                dye dyeVar = ((zxe) obj2).b.a;
                dyeVar.e.remove(Integer.valueOf(((TLRPC.TL_forumTopic) obj).id));
                dyeVar.i0();
                return;
            case 11:
                rze rzeVar = (rze) obj2;
                mk7.w1(rzeVar.e).m4.e((ArrayList) obj, -rzeVar.f);
                return;
            case 12:
                mk7.w1(((rze) obj2).e).h3(0, ((y1d) obj).chats.get(0).id, true);
                return;
            case 13:
                id2 id2Var = (id2) obj2;
                ahd ahdVar = (ahd) obj;
                if (id2Var != null) {
                    if (ahdVar.trial_remains_num > 0) {
                        i = 1;
                    }
                    id2Var.W(i);
                    return;
                }
                return;
            case 14:
                ex7 ex7Var = (ex7) obj2;
                x0f x0fVar = (x0f) obj;
                ex7Var.n(x0fVar, 145);
                ex7Var.n(x0fVar, 146);
                return;
            case 15:
                l1f l1fVar = (l1f) obj2;
                sw9 sw9Var = l1fVar.e;
                gj9 g = ((dv5) obj).g();
                d57 d57Var = l1fVar.d;
                sd3 sd3Var = (sd3) sw9Var.b;
                db4 db4Var = sd3Var.o;
                doh.a(db4Var, g, (String) d57Var.c, (String) d57Var.d);
                hj8 hj8Var = sd3Var.h;
                fb4 a = db4Var.a();
                h1f h1fVar = (h1f) hj8Var.b;
                h1fVar.c();
                h1fVar.f.e(-1, new tlb(hj8Var, a));
                if (h1fVar.a()) {
                    oy3 oy3Var = h1fVar.s;
                    oy3Var.getClass();
                    oy3Var.g(a);
                }
                h1fVar.o = null;
                return;
            case 16:
                h2f h2fVar = (h2f) obj2;
                TLObject tLObject = (TLObject) obj;
                pt9 pt9Var = h2fVar.r1;
                h2fVar.k1 = null;
                if (tLObject instanceof bhd) {
                    bhd bhdVar = (bhd) tLObject;
                    if (!bhdVar.result.isEmpty() && bhdVar.result.get(0) != null) {
                        h2fVar.N1 = false;
                        qoc qocVar = bhdVar.result.get(0);
                        if (pt9Var != null) {
                            pt9Var.set(qocVar);
                            h2fVar.G1.D(pt9Var);
                            return;
                        }
                        return;
                    }
                }
                if (h2fVar.N1) {
                    h2fVar.dismiss();
                    ex7.e().k(302, 1, fj6.M0(2131743361, null));
                    return;
                }
                mob.w(null, 2131743361, new v41((FrameLayout) h2fVar.b, h2fVar.K0), null);
                a2f a2fVar = h2fVar.v1.f;
                String str3 = h2fVar.u1;
                h2fVar.t1 = str3;
                a2fVar.setText(h2f.H0(str3, null, null));
                return;
            case 17:
                ((x3f) obj).T(((et1) obj2).b, false, false);
                return;
            case 18:
                et1 et1Var = (et1) obj2;
                ((m8) obj).d(true);
                w2f.a(et1Var.getContext(), et1Var.d);
                return;
            case 19:
                a4f a4fVar = (a4f) obj2;
                y3f y3fVar = (y3f) obj;
                View view = y3fVar.g0;
                if ((a4fVar.fragmentView instanceof ViewGroup) && view != null && a4fVar.a != null && (x = qi6.x((str = y3fVar.a))) != null) {
                    ViewGroup viewGroup = (ViewGroup) a4fVar.fragmentView;
                    t25 t25Var = new t25(a4fVar.getParentActivity(), view, a4fVar.getResourceProvider(), new tlb(a4fVar, (byte) 17));
                    t25Var.i(220);
                    t25Var.n = nm.M(292.0f);
                    t25Var.O = 0;
                    t25Var.e0 = true;
                    int u0 = yle.u0(yle.A6, a4fVar.getResourceProvider());
                    int v = qi6.v(str);
                    for (int i6 = 0; i6 < x.length; i6++) {
                        Activity parentActivity = a4fVar.getParentActivity();
                        String w = qi6.w(i6, str);
                        if (i6 == v) {
                            z = true;
                        } else {
                            z = false;
                        }
                        i63 i63Var = nq3.M0;
                        t25Var.a(new k7(parentActivity, w, null, u0, z), 44, new xma(a4fVar, i6, str, y3fVar, (byte) 19));
                    }
                    t25Var.setFocusableInTouchMode(true);
                    t25Var.setOnKeyListener(new dz1(t25Var, (byte) 5));
                    viewGroup.addView(t25Var, new FrameLayout.LayoutParams(-1, -1));
                    t25Var.requestFocus();
                    t25Var.g();
                    return;
                }
                return;
            case 20:
                ((TwoStepVerificationActivity) obj2).r0((dqd) obj);
                return;
            case 21:
                ((TwoStepVerificationActivity) obj2).y0((TLRPC.TL_error) obj);
                return;
            case 22:
                ((TwoStepVerificationActivity) obj2).z0((byte[]) obj);
                return;
            case 23:
                ((i6f) obj2).v0((String) obj);
                return;
            case 24:
                Runnable runnable = (Runnable) obj;
                for (im2 im2Var : ((i6f) obj2).s.f) {
                    im2Var.E(0.0f);
                }
                runnable.run();
                return;
            case 25:
                UndoView undoView = (UndoView) obj2;
                TLObject tLObject2 = (TLObject) obj;
                int i7 = UndoView.m0;
                if (tLObject2 instanceof whd) {
                    undoView.s.presentFragment(new m((whd) tLObject2));
                    return;
                }
                return;
            case 26:
                ((v6f) obj2).E.onClick((sie) obj);
                return;
            case 27:
                q8f q8fVar = (q8f) obj2;
                TLObject tLObject3 = (TLObject) obj;
                r8f r8fVar = q8fVar.g;
                q8fVar.f = -1;
                q8fVar.d = false;
                if (tLObject3 instanceof fjd) {
                    fjd fjdVar = (fjd) tLObject3;
                    mk7.w1(r8fVar.a).o4(fjdVar.users, false);
                    mk7.w1(r8fVar.a).h4(fjdVar.chats, false);
                    ArrayList<TL_stars.StarGift> arrayList6 = fjdVar.gifts;
                    int size = arrayList6.size();
                    int i8 = 0;
                    while (i8 < size) {
                        TL_stars.StarGift starGift = arrayList6.get(i8);
                        i8++;
                        TL_stars.StarGift starGift2 = starGift;
                        if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                            voc vocVar = new voc();
                            vocVar.gift = starGift2;
                            vocVar.name_hidden = true;
                            q8fVar.b.add(vocVar);
                        }
                    }
                    String str4 = fjdVar.next_offset;
                    q8fVar.c = str4;
                    q8fVar.e = (TextUtils.isEmpty(str4) || fjdVar.gifts.isEmpty()) ? true : true;
                } else {
                    q8fVar.e = true;
                }
                r8fVar.V1.O(true);
                nm.i3(new axe(r8fVar, (byte) 16), 150L);
                return;
            case 28:
                t9f t9fVar = (t9f) obj2;
                TLObject tLObject4 = (TLObject) obj;
                t9fVar.getClass();
                if (tLObject4 != null) {
                    t9fVar.t0 = ((f0c) tLObject4).period / 60;
                    t9fVar.getNotificationCenter().k(331, new Object[0]);
                    t9fVar.u0 = false;
                    t9fVar.v0 = System.currentTimeMillis();
                    return;
                }
                return;
            default:
                x9f x9fVar = (x9f) obj2;
                TLObject tLObject5 = (TLObject) obj;
                ArrayList arrayList7 = x9fVar.e;
                ArrayList arrayList8 = x9fVar.d;
                if (tLObject5 instanceof odd) {
                    arrayList8.clear();
                    arrayList8.addAll(((odd) tLObject5).chats);
                }
                mk7.w1(x9fVar.a).h4(arrayList8, false);
                x9fVar.c = false;
                x9fVar.b = true;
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

    public lne(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
