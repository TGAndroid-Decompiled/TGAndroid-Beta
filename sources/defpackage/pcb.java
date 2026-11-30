package defpackage;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Cells.f;
import org.telegram.ui.ThemeActivity;
public final class pcb implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public pcb(j5c j5cVar, ArrayList arrayList, kc kcVar) {
        this.a = (byte) 23;
        this.b = j5cVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        z88 z88Var;
        c30 c30Var;
        ba9 ba9Var;
        long j;
        byte b = this.a;
        int i = 2;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                scb scbVar = (scb) obj2;
                ni5 ni5Var = (ni5) obj;
                scbVar.d.removeView(ni5Var);
                if (ni5Var == scbVar.c) {
                    scbVar.b = null;
                    scbVar.invalidate();
                    scbVar.b(false);
                    return;
                }
                return;
            case 1:
                udb udbVar = (udb) obj2;
                HashMap h0 = ((uh7) obj).h0();
                if (!h0.isEmpty()) {
                    hl.d3(new pcb(udbVar, h0, (byte) 2));
                    return;
                }
                return;
            case 2:
                udb udbVar2 = (udb) obj2;
                HashMap hashMap = (HashMap) obj;
                HashMap hashMap2 = udbVar2.J1;
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                    udbVar2.J1 = hashMap2;
                }
                hashMap2.putAll(hashMap);
                return;
            case 3:
                d51 d51Var = (d51) obj2;
                Runnable runnable = (Runnable) obj;
                if (d51Var != null) {
                    d51Var.setLoading(false);
                }
                runnable.run();
                return;
            case 4:
                qfb qfbVar = (qfb) obj2;
                qfbVar.d(false);
                hl.r(qfbVar.h2);
                qfbVar.h2 = null;
                qfbVar.T1 = false;
                ((Runnable) obj).run();
                return;
            case 5:
                ((pcb) obj).run();
                ((qfb) obj2).p0();
                return;
            case 6:
                igb igbVar = (igb) obj;
                jgb jgbVar = ((agb) obj2).d;
                t98 currentPeerView = jgbVar.o0.getCurrentPeerView();
                if (currentPeerView != null && (z88Var = currentPeerView.S0) != null && (c30Var = jgbVar.G0) != null && ((igb) c30Var.c) == igbVar) {
                    z88Var.invalidate();
                    return;
                }
                return;
            case 7:
                ef7.s1(((tib) obj2).a.a).v5((TLRPC.EmojiStatus) obj, null);
                return;
            case 8:
                ((lk3) obj2).a((TLRPC.Chat) obj);
                return;
            case 9:
                wrb wrbVar = (wrb) obj2;
                wrbVar.b((File) obj, wrbVar.i0);
                hl.d3(new gm4(wrbVar, (byte) 1));
                return;
            case 10:
                ThemeActivity themeActivity = (ThemeActivity) obj2;
                String str = (String) obj;
                xrb.w = str;
                if (str == null) {
                    xrb.w = String.format("(%.06f, %.06f)", Double.valueOf(xrb.x), Double.valueOf(xrb.y));
                }
                xrb.u1();
                ra9 ra9Var = themeActivity.b;
                if (ra9Var != null && (ba9Var = (ba9) ra9Var.L(themeActivity.Z)) != null) {
                    View view = ba9Var.a;
                    if (view instanceof oqb) {
                        ((oqb) view).c(xd6.M0(2131753766, "AutoNightUpdateLocation"), xrb.w, false, false);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                ThemeActivity themeActivity2 = (ThemeActivity) obj2;
                View view2 = (View) obj;
                themeActivity2.getMessagesController().S4(true);
                if (view2 instanceof tob) {
                    ((tob) view2).setChecked(themeActivity2.getMessagesController().g5());
                    return;
                }
                return;
            case 12:
                nub nubVar = (nub) obj2;
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                if (nubVar.n == 3) {
                    sharedPreferences.edit().putBoolean("bganimationhint", true).commit();
                    nubVar.C0.c(nubVar.M0[0]);
                    return;
                }
                return;
            case 13:
                ((vub) obj2).a0((TLRPC.TL_theme) obj);
                return;
            case 14:
                ((vub) obj2).Z((String) obj);
                return;
            case 15:
                ((f) obj2).C1((wrb) obj);
                return;
            case 16:
                fwb fwbVar = (fwb) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (fwbVar.k && !fwbVar.i) {
                    fwbVar.d.add(new ewb(fwbVar, bitmap));
                    fwbVar.k = false;
                    fwbVar.n.invalidate();
                    return;
                }
                return;
            case 17:
                hl.g((String) obj);
                ((ixb) obj2).b(true);
                return;
            case 18:
                hl.g(a77.h0(((TLRPC.TodoItem) obj).title, false));
                ((ixb) obj2).b(true);
                return;
            case 19:
                p2c p2cVar = (p2c) obj2;
                ArrayList arrayList = (ArrayList) obj;
                HashSet hashSet = new HashSet();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    th7 th7Var = (th7) arrayList.get(i2);
                    long j2 = -th7Var.a;
                    ik6 ik6Var = (ik6) p2cVar.b.f(j2);
                    if (ik6Var != null) {
                        ik6Var.l(th7Var.b);
                    }
                    ArrayList arrayList2 = (ArrayList) p2cVar.a.f(j2);
                    if (arrayList2 != null) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= arrayList2.size()) {
                                break;
                            }
                            if (p2cVar.getMessagesController().B2(th7Var.a)) {
                                j = ig3.n(((TLRPC.TL_forumTopic) arrayList2.get(i3)).from_id);
                            } else {
                                j = ((TLRPC.TL_forumTopic) arrayList2.get(i3)).id;
                            }
                            if (j == th7Var.b) {
                                arrayList2.remove(i3);
                                p2cVar.getNotificationCenter().k(114, Long.valueOf(-j2), Long.valueOf(th7Var.b));
                                hashSet.add(Long.valueOf(j2));
                            } else {
                                i3++;
                            }
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    p2cVar.y(((Long) it.next()).longValue(), true);
                }
                return;
            case 20:
                Bundle bundle = new Bundle();
                r3c r3cVar = ((x2c) obj2).b;
                bundle.putLong("dialog_id", -r3cVar.a);
                bundle.putLong("topic_id", ((TLRPC.TL_forumTopic) obj).id);
                r3cVar.presentFragment(new oy8(bundle, null));
                return;
            case 21:
                m3c m3cVar = (m3c) obj2;
                String str2 = (String) obj;
                ArrayList arrayList3 = m3cVar.f0;
                r3c r3cVar2 = m3cVar.w0;
                String lowerCase = str2.trim().toLowerCase();
                ArrayList arrayList4 = new ArrayList();
                int i4 = 0;
                while (true) {
                    ArrayList arrayList5 = r3cVar2.b;
                    if (i4 < arrayList5.size()) {
                        if (((i3c) arrayList5.get(i4)).c != null && ((i3c) arrayList5.get(i4)).c.title.toLowerCase().contains(lowerCase)) {
                            arrayList4.add(((i3c) arrayList5.get(i4)).c);
                            ((i3c) arrayList5.get(i4)).c.searchQuery = lowerCase;
                        }
                        i4++;
                    } else {
                        arrayList3.clear();
                        arrayList3.addAll(arrayList4);
                        m3cVar.O();
                        if (!arrayList3.isEmpty()) {
                            m3cVar.o0 = false;
                            m3cVar.r0.b(0);
                        }
                        m3cVar.M(str2);
                        return;
                    }
                }
                break;
            case 22:
                x3c x3cVar = ((t3c) obj2).b.a;
                x3cVar.e.remove(Integer.valueOf(((TLRPC.TL_forumTopic) obj).id));
                x3cVar.Z();
                return;
            case 23:
                j5c j5cVar = (j5c) obj2;
                ef7.s1(j5cVar.e).h4.d((ArrayList) obj, -j5cVar.f);
                return;
            case 24:
                ef7.s1(((j5c) obj2).e).e3(0, ((TLRPC.Updates) obj).chats.get(0).id, true);
                return;
            case 25:
                zb2 zb2Var = (zb2) obj2;
                TLRPC.TL_messages_transcribedAudio tL_messages_transcribedAudio = (TLRPC.TL_messages_transcribedAudio) obj;
                if (zb2Var != null) {
                    if (tL_messages_transcribedAudio.trial_remains_num > 0) {
                        i = 1;
                    }
                    zb2Var.Y(i);
                    return;
                }
                return;
            case 26:
                lq7 lq7Var = (lq7) obj2;
                p6c p6cVar = (p6c) obj;
                lq7Var.n(p6cVar, 143);
                lq7Var.n(p6cVar, 144);
                return;
            case 27:
                p7c p7cVar = (p7c) obj2;
                TLObject tLObject = (TLObject) obj;
                on9 on9Var = p7cVar.s1;
                p7cVar.l1 = null;
                if (tLObject instanceof TLRPC.TL_messages_translatedRichMessage) {
                    TLRPC.TL_messages_translatedRichMessage tL_messages_translatedRichMessage = (TLRPC.TL_messages_translatedRichMessage) tLObject;
                    if (!tL_messages_translatedRichMessage.result.isEmpty() && tL_messages_translatedRichMessage.result.get(0) != null) {
                        p7cVar.O1 = false;
                        TL_iv.RichMessage richMessage = tL_messages_translatedRichMessage.result.get(0);
                        if (on9Var != null) {
                            on9Var.set(richMessage);
                            p7cVar.H1.D(on9Var);
                            return;
                        }
                        return;
                    }
                }
                if (p7cVar.O1) {
                    p7cVar.dismiss();
                    lq7.e().k(296, 1, xd6.M0(2131743593, null));
                    return;
                }
                irb.y(null, 2131743593, new e31((FrameLayout) p7cVar.b, p7cVar.J0), null);
                k7c k7cVar = p7cVar.w1.e;
                String str3 = p7cVar.v1;
                p7cVar.u1 = str3;
                k7cVar.setText(p7c.K0(str3, null, null));
                return;
            case 28:
                cs1 cs1Var = (cs1) obj2;
                ((m8) obj).d(true);
                d8c.a(cs1Var.getContext(), cs1Var.d);
                return;
            default:
                ((y8c) obj).J(((cs1) obj2).b, false, false);
                return;
        }
    }

    public pcb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
