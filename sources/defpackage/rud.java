package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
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
import org.telegram.ui.p;
public final class rud implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public rud(m5e m5eVar, ArrayList arrayList, wd wdVar) {
        this.a = (byte) 9;
        this.b = m5eVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        long j;
        TLObject f2;
        TLObject f22;
        kge kgeVar;
        byte b = this.a;
        int i = 2;
        int i2 = 0;
        int i3 = 0;
        boolean z = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((tud) obj2).i0((String) obj);
                return;
            case 1:
                ((f) obj2).I1((nrd) obj);
                return;
            case 2:
                mwd mwdVar = (mwd) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (mwdVar.n && !mwdVar.l) {
                    mwdVar.d.add(new lwd(mwdVar, bitmap));
                    mwdVar.n = false;
                    mwdVar.q.invalidate();
                    return;
                }
                return;
            case 3:
                an.g((String) obj);
                ((nxd) obj2).b(true);
                return;
            case 4:
                an.g(vh7.i0(((q9c) obj).title, false));
                ((nxd) obj2).b(true);
                return;
            case 5:
                u2e u2eVar = (u2e) obj2;
                ArrayList arrayList = (ArrayList) obj;
                HashSet hashSet = new HashSet();
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    zs7 zs7Var = (zs7) arrayList.get(i4);
                    long j2 = -zs7Var.a;
                    fv6 fv6Var = (fv6) u2eVar.b.f(j2);
                    if (fv6Var != null) {
                        fv6Var.l(zs7Var.b);
                    }
                    ArrayList arrayList2 = (ArrayList) u2eVar.a.f(j2);
                    if (arrayList2 != null) {
                        int i5 = 0;
                        while (true) {
                            if (i5 >= arrayList2.size()) {
                                break;
                            }
                            if (u2eVar.getMessagesController().F2(zs7Var.a)) {
                                j = dm3.n(((TLRPC.TL_forumTopic) arrayList2.get(i5)).from_id);
                            } else {
                                j = ((TLRPC.TL_forumTopic) arrayList2.get(i5)).id;
                            }
                            if (j == zs7Var.b) {
                                arrayList2.remove(i5);
                                u2eVar.getNotificationCenter().k(116, Long.valueOf(-j2), Long.valueOf(zs7Var.b));
                                hashSet.add(Long.valueOf(j2));
                            } else {
                                i5++;
                            }
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    u2eVar.z(((Long) it.next()).longValue(), true);
                }
                return;
            case 6:
                Bundle bundle = new Bundle();
                u3e u3eVar = ((c3e) obj2).b;
                bundle.putLong("dialog_id", -u3eVar.a);
                bundle.putLong("topic_id", ((TLRPC.TL_forumTopic) obj).id);
                u3eVar.presentFragment(new nc9(bundle, null));
                return;
            case 7:
                q3e q3eVar = (q3e) obj2;
                String str = (String) obj;
                ArrayList arrayList3 = q3eVar.i0;
                u3e u3eVar2 = q3eVar.z0;
                String lowerCase = str.trim().toLowerCase();
                ArrayList arrayList4 = new ArrayList();
                int i6 = 0;
                while (true) {
                    ArrayList arrayList5 = u3eVar2.b;
                    if (i6 < arrayList5.size()) {
                        if (((n3e) arrayList5.get(i6)).c != null && ((n3e) arrayList5.get(i6)).c.title.toLowerCase().contains(lowerCase)) {
                            arrayList4.add(((n3e) arrayList5.get(i6)).c);
                            ((n3e) arrayList5.get(i6)).c.searchQuery = lowerCase;
                        }
                        i6++;
                    } else {
                        arrayList3.clear();
                        arrayList3.addAll(arrayList4);
                        q3eVar.N();
                        if (!arrayList3.isEmpty()) {
                            q3eVar.r0 = false;
                            q3eVar.u0.b(0);
                        }
                        q3eVar.L(str);
                        return;
                    }
                }
                break;
            case 8:
                a4e a4eVar = ((w3e) obj2).b.a;
                a4eVar.e.remove(Integer.valueOf(((TLRPC.TL_forumTopic) obj).id));
                a4eVar.i0();
                return;
            case 9:
                m5e m5eVar = (m5e) obj2;
                kq7.w1(m5eVar.e).m4.e((ArrayList) obj, -m5eVar.f);
                return;
            case 10:
                kq7.w1(((m5e) obj2).e).j3(0, ((TLRPC.Updates) obj).chats.get(0).id, true);
                return;
            case 11:
                pf2 pf2Var = (pf2) obj2;
                TLRPC.TL_messages_transcribedAudio tL_messages_transcribedAudio = (TLRPC.TL_messages_transcribedAudio) obj;
                if (pf2Var != null) {
                    if (tL_messages_transcribedAudio.trial_remains_num > 0) {
                        i = 1;
                    }
                    pf2Var.Z(i);
                    return;
                }
                return;
            case 12:
                e38 e38Var = (e38) obj2;
                s6e s6eVar = (s6e) obj;
                e38Var.n(s6eVar, 145);
                e38Var.n(s6eVar, 146);
                return;
            case 13:
                g7e g7eVar = (g7e) obj2;
                kb5 kb5Var = g7eVar.e;
                tq9 g = ((r06) obj).g();
                ta7 ta7Var = g7eVar.d;
                og3 og3Var = (og3) kb5Var.a;
                re4 re4Var = og3Var.o;
                atg.a(re4Var, g, (String) ta7Var.c, (String) ta7Var.d);
                qs8 qs8Var = og3Var.h;
                te4 a = re4Var.a();
                c7e c7eVar = (c7e) qs8Var.b;
                c7eVar.c();
                c7eVar.f.e(-1, new ryb(qs8Var, a));
                if (c7eVar.a()) {
                    p14 p14Var = c7eVar.s;
                    p14Var.getClass();
                    p14Var.g(a);
                }
                c7eVar.o = null;
                return;
            case 14:
                a8e a8eVar = (a8e) obj2;
                TLObject tLObject = (TLObject) obj;
                e1a e1aVar = a8eVar.r1;
                a8eVar.k1 = null;
                if (tLObject instanceof snc) {
                    snc sncVar = (snc) tLObject;
                    if (!sncVar.result.isEmpty() && sncVar.result.get(0) != null) {
                        a8eVar.N1 = false;
                        r7c r7cVar = sncVar.result.get(0);
                        if (e1aVar != null) {
                            e1aVar.set(r7cVar);
                            a8eVar.G1.D(e1aVar);
                            return;
                        }
                        return;
                    }
                }
                if (a8eVar.N1) {
                    a8eVar.dismiss();
                    e38.e().k(302, 1, qo6.M0(2131743395, null));
                    return;
                }
                ayb.v(null, 2131743395, new x51((FrameLayout) a8eVar.b, a8eVar.K0), null);
                v7e v7eVar = a8eVar.v1.e;
                String str2 = a8eVar.u1;
                a8eVar.t1 = str2;
                v7eVar.setText(a8e.G0(str2, null, null));
                return;
            case 15:
                qu1 qu1Var = (qu1) obj2;
                ((o8) obj).d(true);
                p8e.a(qu1Var.getContext(), qu1Var.d);
                return;
            case 16:
                ((l9e) obj).L(((qu1) obj2).b, false, false);
                return;
            case 17:
                ((TwoStepVerificationActivity) obj2).r0((dvc) obj);
                return;
            case 18:
                ((TwoStepVerificationActivity) obj2).y0((TLRPC.TL_error) obj);
                return;
            case 19:
                ((TwoStepVerificationActivity) obj2).z0((byte[]) obj);
                return;
            case 20:
                ((ybe) obj2).v0((String) obj);
                return;
            case 21:
                Runnable runnable = (Runnable) obj;
                for (wo2 wo2Var : ((ybe) obj2).s.f) {
                    wo2Var.E(0.0f);
                }
                runnable.run();
                return;
            case 22:
                UndoView undoView = (UndoView) obj2;
                TLObject tLObject2 = (TLObject) obj;
                int i7 = UndoView.m0;
                if (tLObject2 instanceof doc) {
                    undoView.s.presentFragment(new p((doc) tLObject2));
                    return;
                }
                return;
            case 23:
                ((lce) obj2).E.onClick((kod) obj);
                return;
            case 24:
                hee heeVar = (hee) obj2;
                TLObject tLObject3 = (TLObject) obj;
                iee ieeVar = heeVar.g;
                heeVar.f = -1;
                heeVar.d = false;
                if (tLObject3 instanceof epc) {
                    epc epcVar = (epc) tLObject3;
                    kq7.w1(ieeVar.a).q4(epcVar.users, false);
                    kq7.w1(ieeVar.a).j4(epcVar.chats, false);
                    ArrayList<TL_stars.StarGift> arrayList6 = epcVar.gifts;
                    int size = arrayList6.size();
                    int i8 = 0;
                    while (i8 < size) {
                        TL_stars.StarGift starGift = arrayList6.get(i8);
                        i8++;
                        TL_stars.StarGift starGift2 = starGift;
                        if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                            TL_stars.TL_savedStarGift tL_savedStarGift = new TL_stars.TL_savedStarGift();
                            tL_savedStarGift.gift = starGift2;
                            tL_savedStarGift.name_hidden = true;
                            heeVar.b.add(tL_savedStarGift);
                        }
                    }
                    String str3 = epcVar.next_offset;
                    heeVar.c = str3;
                    heeVar.e = (TextUtils.isEmpty(str3) || epcVar.gifts.isEmpty()) ? true : true;
                } else {
                    heeVar.e = true;
                }
                ieeVar.V1.O(true);
                an.i3(new g8e(ieeVar, (byte) 7), 150L);
                return;
            case 25:
                mfe mfeVar = (mfe) obj2;
                TLObject tLObject4 = (TLObject) obj;
                mfeVar.getClass();
                if (tLObject4 != null) {
                    mfeVar.t0 = ((m2c) tLObject4).period / 60;
                    mfeVar.getNotificationCenter().k(331, new Object[0]);
                    mfeVar.u0 = false;
                    mfeVar.v0 = System.currentTimeMillis();
                    return;
                }
                return;
            case 26:
                qfe qfeVar = (qfe) obj2;
                TLObject tLObject5 = (TLObject) obj;
                ArrayList arrayList7 = qfeVar.e;
                ArrayList arrayList8 = qfeVar.d;
                if (tLObject5 instanceof glc) {
                    arrayList8.clear();
                    arrayList8.addAll(((glc) tLObject5).chats);
                }
                kq7.w1(qfeVar.a).j4(arrayList8, false);
                qfeVar.c = false;
                qfeVar.b = true;
                int size2 = arrayList7.size();
                while (i3 < size2) {
                    Object obj3 = arrayList7.get(i3);
                    i3++;
                    ((Runnable) obj3).run();
                }
                arrayList7.clear();
                return;
            case 27:
                gge ggeVar = (gge) obj2;
                TLObject tLObject6 = (TLObject) obj;
                ArrayList arrayList9 = ggeVar.d2;
                arrayList9.clear();
                ggeVar.p2 = -1;
                if (tLObject6 instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject6;
                    kq7 w1 = kq7.w1(ggeVar.a);
                    w1.q4(tL_contacts_found.users, false);
                    w1.j4(tL_contacts_found.chats, false);
                    HashSet hashSet2 = new HashSet();
                    ArrayList<TLRPC.Peer> arrayList10 = tL_contacts_found.my_results;
                    int size3 = arrayList10.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        TLRPC.Peer peer = arrayList10.get(i9);
                        i9++;
                        long n = dm3.n(peer);
                        if (!hashSet2.contains(Long.valueOf(n)) && (f22 = w1.f2(n)) != null) {
                            arrayList9.add(f22);
                            hashSet2.add(Long.valueOf(n));
                        }
                    }
                    ArrayList<TLRPC.Peer> arrayList11 = tL_contacts_found.results;
                    int size4 = arrayList11.size();
                    while (i2 < size4) {
                        TLRPC.Peer peer2 = arrayList11.get(i2);
                        i2++;
                        long n2 = dm3.n(peer2);
                        if (!hashSet2.contains(Long.valueOf(n2)) && (f2 = w1.f2(n2)) != null) {
                            arrayList9.add(f2);
                            hashSet2.add(Long.valueOf(n2));
                        }
                    }
                }
                ggeVar.c1(true, true);
                return;
            case 28:
                rge rgeVar = (rge) obj2;
                rgeVar.a((oge) obj);
                if (rgeVar.l && (kgeVar = rgeVar.m) != null) {
                    kgeVar.run();
                    return;
                }
                return;
            default:
                ((rge) obj2).l = false;
                ((sge) obj).dismiss();
                return;
        }
    }

    public rud(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
