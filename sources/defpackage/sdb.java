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
public final class sdb implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public sdb(o6c o6cVar, ArrayList arrayList, jc jcVar) {
        this.a = (byte) 23;
        this.b = o6cVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        ca8 ca8Var;
        m30 m30Var;
        db9 db9Var;
        long j;
        byte b = this.a;
        int i = 2;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                vdb vdbVar = (vdb) obj2;
                lj5 lj5Var = (lj5) obj;
                vdbVar.d.removeView(lj5Var);
                if (lj5Var == vdbVar.c) {
                    vdbVar.b = null;
                    vdbVar.invalidate();
                    vdbVar.b(false);
                    return;
                }
                return;
            case 1:
                yeb yebVar = (yeb) obj2;
                HashMap h0 = ((vi7) obj).h0();
                if (!h0.isEmpty()) {
                    gl.d3(new sdb(yebVar, h0, (byte) 2));
                    return;
                }
                return;
            case 2:
                yeb yebVar2 = (yeb) obj2;
                HashMap hashMap = (HashMap) obj;
                HashMap hashMap2 = yebVar2.F1;
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                    yebVar2.F1 = hashMap2;
                }
                hashMap2.putAll(hashMap);
                return;
            case 3:
                o51 o51Var = (o51) obj2;
                Runnable runnable = (Runnable) obj;
                if (o51Var != null) {
                    o51Var.setLoading(false);
                }
                runnable.run();
                return;
            case 4:
                ugb ugbVar = (ugb) obj2;
                ugbVar.d(false);
                gl.r(ugbVar.h2);
                ugbVar.h2 = null;
                ugbVar.T1 = false;
                ((Runnable) obj).run();
                return;
            case 5:
                ((sdb) obj).run();
                ((ugb) obj2).p0();
                return;
            case 6:
                mhb mhbVar = (mhb) obj;
                nhb nhbVar = ((ehb) obj2).d;
                xa8 currentPeerView = nhbVar.o0.getCurrentPeerView();
                if (currentPeerView != null && (ca8Var = currentPeerView.S0) != null && (m30Var = nhbVar.G0) != null && ((mhb) m30Var.c) == mhbVar) {
                    ca8Var.invalidate();
                    return;
                }
                return;
            case 7:
                fg7.s1(((yjb) obj2).a.a).v5((TLRPC.EmojiStatus) obj, null);
                return;
            case 8:
                ((dl3) obj2).a((TLRPC.Chat) obj);
                return;
            case 9:
                btb btbVar = (btb) obj2;
                btbVar.b((File) obj, btbVar.i0);
                gl.d3(new en4(btbVar, (byte) 1));
                return;
            case 10:
                ThemeActivity themeActivity = (ThemeActivity) obj2;
                String str = (String) obj;
                ctb.w = str;
                if (str == null) {
                    ctb.w = String.format("(%.06f, %.06f)", Double.valueOf(ctb.x), Double.valueOf(ctb.y));
                }
                ctb.u1();
                tb9 tb9Var = themeActivity.b;
                if (tb9Var != null && (db9Var = (db9) tb9Var.L(themeActivity.Z)) != null) {
                    View view = db9Var.a;
                    if (view instanceof trb) {
                        ((trb) view).c(ve6.M0(2131753766, "AutoNightUpdateLocation"), ctb.w, false, false);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                ThemeActivity themeActivity2 = (ThemeActivity) obj2;
                View view2 = (View) obj;
                themeActivity2.getMessagesController().S4(true);
                if (view2 instanceof zpb) {
                    ((zpb) view2).setChecked(themeActivity2.getMessagesController().g5());
                    return;
                }
                return;
            case 12:
                svb svbVar = (svb) obj2;
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                if (svbVar.n == 3) {
                    sharedPreferences.edit().putBoolean("bganimationhint", true).commit();
                    svbVar.C0.c(svbVar.M0[0]);
                    return;
                }
                return;
            case 13:
                ((awb) obj2).a0((TLRPC.TL_theme) obj);
                return;
            case 14:
                ((awb) obj2).Z((String) obj);
                return;
            case 15:
                ((f) obj2).F1((btb) obj);
                return;
            case 16:
                lxb lxbVar = (lxb) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (lxbVar.k && !lxbVar.i) {
                    lxbVar.d.add(new kxb(lxbVar, bitmap));
                    lxbVar.k = false;
                    lxbVar.n.invalidate();
                    return;
                }
                return;
            case 17:
                gl.g((String) obj);
                ((oyb) obj2).b(true);
                return;
            case 18:
                gl.g(a87.h0(((TLRPC.TodoItem) obj).title, false));
                ((oyb) obj2).b(true);
                return;
            case 19:
                v3c v3cVar = (v3c) obj2;
                ArrayList arrayList = (ArrayList) obj;
                HashSet hashSet = new HashSet();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ui7 ui7Var = (ui7) arrayList.get(i2);
                    long j2 = -ui7Var.a;
                    gl6 gl6Var = (gl6) v3cVar.b.f(j2);
                    if (gl6Var != null) {
                        gl6Var.l(ui7Var.b);
                    }
                    ArrayList arrayList2 = (ArrayList) v3cVar.a.f(j2);
                    if (arrayList2 != null) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= arrayList2.size()) {
                                break;
                            }
                            if (v3cVar.getMessagesController().B2(ui7Var.a)) {
                                j = bh3.n(((TLRPC.TL_forumTopic) arrayList2.get(i3)).from_id);
                            } else {
                                j = ((TLRPC.TL_forumTopic) arrayList2.get(i3)).id;
                            }
                            if (j == ui7Var.b) {
                                arrayList2.remove(i3);
                                v3cVar.getNotificationCenter().k(114, Long.valueOf(-j2), Long.valueOf(ui7Var.b));
                                hashSet.add(Long.valueOf(j2));
                            } else {
                                i3++;
                            }
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    v3cVar.y(((Long) it.next()).longValue(), true);
                }
                return;
            case 20:
                Bundle bundle = new Bundle();
                w4c w4cVar = ((d4c) obj2).b;
                bundle.putLong("dialog_id", -w4cVar.a);
                bundle.putLong("topic_id", ((TLRPC.TL_forumTopic) obj).id);
                w4cVar.presentFragment(new rz8(bundle, null));
                return;
            case 21:
                s4c s4cVar = (s4c) obj2;
                String str2 = (String) obj;
                ArrayList arrayList3 = s4cVar.f0;
                w4c w4cVar2 = s4cVar.w0;
                String lowerCase = str2.trim().toLowerCase();
                ArrayList arrayList4 = new ArrayList();
                int i4 = 0;
                while (true) {
                    ArrayList arrayList5 = w4cVar2.b;
                    if (i4 < arrayList5.size()) {
                        if (((o4c) arrayList5.get(i4)).c != null && ((o4c) arrayList5.get(i4)).c.title.toLowerCase().contains(lowerCase)) {
                            arrayList4.add(((o4c) arrayList5.get(i4)).c);
                            ((o4c) arrayList5.get(i4)).c.searchQuery = lowerCase;
                        }
                        i4++;
                    } else {
                        arrayList3.clear();
                        arrayList3.addAll(arrayList4);
                        s4cVar.N();
                        if (!arrayList3.isEmpty()) {
                            s4cVar.o0 = false;
                            s4cVar.r0.b(0);
                        }
                        s4cVar.L(str2);
                        return;
                    }
                }
                break;
            case 22:
                c5c c5cVar = ((y4c) obj2).b.a;
                c5cVar.e.remove(Integer.valueOf(((TLRPC.TL_forumTopic) obj).id));
                c5cVar.Z();
                return;
            case 23:
                o6c o6cVar = (o6c) obj2;
                fg7.s1(o6cVar.e).h4.d((ArrayList) obj, -o6cVar.f);
                return;
            case 24:
                fg7.s1(((o6c) obj2).e).e3(0, ((TLRPC.Updates) obj).chats.get(0).id, true);
                return;
            case 25:
                sc2 sc2Var = (sc2) obj2;
                TLRPC.TL_messages_transcribedAudio tL_messages_transcribedAudio = (TLRPC.TL_messages_transcribedAudio) obj;
                if (sc2Var != null) {
                    if (tL_messages_transcribedAudio.trial_remains_num > 0) {
                        i = 1;
                    }
                    sc2Var.Y(i);
                    return;
                }
                return;
            case 26:
                nr7 nr7Var = (nr7) obj2;
                u7c u7cVar = (u7c) obj;
                nr7Var.n(u7cVar, 143);
                nr7Var.n(u7cVar, 144);
                return;
            case 27:
                u8c u8cVar = (u8c) obj2;
                TLObject tLObject = (TLObject) obj;
                ro9 ro9Var = u8cVar.o1;
                u8cVar.h1 = null;
                if (tLObject instanceof TLRPC.TL_messages_translatedRichMessage) {
                    TLRPC.TL_messages_translatedRichMessage tL_messages_translatedRichMessage = (TLRPC.TL_messages_translatedRichMessage) tLObject;
                    if (!tL_messages_translatedRichMessage.result.isEmpty() && tL_messages_translatedRichMessage.result.get(0) != null) {
                        u8cVar.K1 = false;
                        TL_iv.RichMessage richMessage = tL_messages_translatedRichMessage.result.get(0);
                        if (ro9Var != null) {
                            ro9Var.set(richMessage);
                            u8cVar.D1.D(ro9Var);
                            return;
                        }
                        return;
                    }
                }
                if (u8cVar.K1) {
                    u8cVar.dismiss();
                    nr7.e().k(296, 1, ve6.M0(2131743593, null));
                    return;
                }
                nsb.y(null, 2131743593, new p31((FrameLayout) u8cVar.b, u8cVar.H0), null);
                p8c p8cVar = u8cVar.s1.e;
                String str3 = u8cVar.r1;
                u8cVar.q1 = str3;
                p8cVar.setText(u8c.E0(str3, null, null));
                return;
            case 28:
                ns1 ns1Var = (ns1) obj2;
                ((m8) obj).d(true);
                i9c.a(ns1Var.getContext(), ns1Var.d);
                return;
            default:
                ((dac) obj).J(((ns1) obj2).b, false, false);
                return;
        }
    }

    public sdb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
