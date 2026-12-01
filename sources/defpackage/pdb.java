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
public final class pdb implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public pdb(l6c l6cVar, ArrayList arrayList, jc jcVar) {
        this.a = (byte) 23;
        this.b = l6cVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        z98 z98Var;
        m30 m30Var;
        ab9 ab9Var;
        long j;
        byte b = this.a;
        int i = 2;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                sdb sdbVar = (sdb) obj2;
                kj5 kj5Var = (kj5) obj;
                sdbVar.d.removeView(kj5Var);
                if (kj5Var == sdbVar.c) {
                    sdbVar.b = null;
                    sdbVar.invalidate();
                    sdbVar.b(false);
                    return;
                }
                return;
            case 1:
                veb vebVar = (veb) obj2;
                HashMap h0 = ((ui7) obj).h0();
                if (!h0.isEmpty()) {
                    gl.d3(new pdb(vebVar, h0, (byte) 2));
                    return;
                }
                return;
            case 2:
                veb vebVar2 = (veb) obj2;
                HashMap hashMap = (HashMap) obj;
                HashMap hashMap2 = vebVar2.F1;
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                    vebVar2.F1 = hashMap2;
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
                rgb rgbVar = (rgb) obj2;
                rgbVar.d(false);
                gl.r(rgbVar.h2);
                rgbVar.h2 = null;
                rgbVar.T1 = false;
                ((Runnable) obj).run();
                return;
            case 5:
                ((pdb) obj).run();
                ((rgb) obj2).p0();
                return;
            case 6:
                jhb jhbVar = (jhb) obj;
                khb khbVar = ((bhb) obj2).d;
                ua8 currentPeerView = khbVar.o0.getCurrentPeerView();
                if (currentPeerView != null && (z98Var = currentPeerView.S0) != null && (m30Var = khbVar.G0) != null && ((jhb) m30Var.c) == jhbVar) {
                    z98Var.invalidate();
                    return;
                }
                return;
            case 7:
                fg7.s1(((vjb) obj2).a.a).v5((TLRPC.EmojiStatus) obj, null);
                return;
            case 8:
                ((dl3) obj2).a((TLRPC.Chat) obj);
                return;
            case 9:
                ysb ysbVar = (ysb) obj2;
                ysbVar.b((File) obj, ysbVar.i0);
                gl.d3(new dn4(ysbVar, (byte) 1));
                return;
            case 10:
                ThemeActivity themeActivity = (ThemeActivity) obj2;
                String str = (String) obj;
                zsb.w = str;
                if (str == null) {
                    zsb.w = String.format("(%.06f, %.06f)", Double.valueOf(zsb.x), Double.valueOf(zsb.y));
                }
                zsb.u1();
                qb9 qb9Var = themeActivity.b;
                if (qb9Var != null && (ab9Var = (ab9) qb9Var.L(themeActivity.Z)) != null) {
                    View view = ab9Var.a;
                    if (view instanceof qrb) {
                        ((qrb) view).c(ue6.M0(2131753766, "AutoNightUpdateLocation"), zsb.w, false, false);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                ThemeActivity themeActivity2 = (ThemeActivity) obj2;
                View view2 = (View) obj;
                themeActivity2.getMessagesController().S4(true);
                if (view2 instanceof wpb) {
                    ((wpb) view2).setChecked(themeActivity2.getMessagesController().g5());
                    return;
                }
                return;
            case 12:
                pvb pvbVar = (pvb) obj2;
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                if (pvbVar.n == 3) {
                    sharedPreferences.edit().putBoolean("bganimationhint", true).commit();
                    pvbVar.C0.c(pvbVar.M0[0]);
                    return;
                }
                return;
            case 13:
                ((xvb) obj2).a0((TLRPC.TL_theme) obj);
                return;
            case 14:
                ((xvb) obj2).Z((String) obj);
                return;
            case 15:
                ((f) obj2).F1((ysb) obj);
                return;
            case 16:
                ixb ixbVar = (ixb) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (ixbVar.k && !ixbVar.i) {
                    ixbVar.d.add(new hxb(ixbVar, bitmap));
                    ixbVar.k = false;
                    ixbVar.n.invalidate();
                    return;
                }
                return;
            case 17:
                gl.g((String) obj);
                ((lyb) obj2).b(true);
                return;
            case 18:
                gl.g(z77.h0(((TLRPC.TodoItem) obj).title, false));
                ((lyb) obj2).b(true);
                return;
            case 19:
                s3c s3cVar = (s3c) obj2;
                ArrayList arrayList = (ArrayList) obj;
                HashSet hashSet = new HashSet();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ti7 ti7Var = (ti7) arrayList.get(i2);
                    long j2 = -ti7Var.a;
                    fl6 fl6Var = (fl6) s3cVar.b.f(j2);
                    if (fl6Var != null) {
                        fl6Var.l(ti7Var.b);
                    }
                    ArrayList arrayList2 = (ArrayList) s3cVar.a.f(j2);
                    if (arrayList2 != null) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= arrayList2.size()) {
                                break;
                            }
                            if (s3cVar.getMessagesController().B2(ti7Var.a)) {
                                j = bh3.n(((TLRPC.TL_forumTopic) arrayList2.get(i3)).from_id);
                            } else {
                                j = ((TLRPC.TL_forumTopic) arrayList2.get(i3)).id;
                            }
                            if (j == ti7Var.b) {
                                arrayList2.remove(i3);
                                s3cVar.getNotificationCenter().k(114, Long.valueOf(-j2), Long.valueOf(ti7Var.b));
                                hashSet.add(Long.valueOf(j2));
                            } else {
                                i3++;
                            }
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    s3cVar.y(((Long) it.next()).longValue(), true);
                }
                return;
            case 20:
                Bundle bundle = new Bundle();
                t4c t4cVar = ((a4c) obj2).b;
                bundle.putLong("dialog_id", -t4cVar.a);
                bundle.putLong("topic_id", ((TLRPC.TL_forumTopic) obj).id);
                t4cVar.presentFragment(new oz8(bundle, null));
                return;
            case 21:
                p4c p4cVar = (p4c) obj2;
                String str2 = (String) obj;
                ArrayList arrayList3 = p4cVar.f0;
                t4c t4cVar2 = p4cVar.w0;
                String lowerCase = str2.trim().toLowerCase();
                ArrayList arrayList4 = new ArrayList();
                int i4 = 0;
                while (true) {
                    ArrayList arrayList5 = t4cVar2.b;
                    if (i4 < arrayList5.size()) {
                        if (((l4c) arrayList5.get(i4)).c != null && ((l4c) arrayList5.get(i4)).c.title.toLowerCase().contains(lowerCase)) {
                            arrayList4.add(((l4c) arrayList5.get(i4)).c);
                            ((l4c) arrayList5.get(i4)).c.searchQuery = lowerCase;
                        }
                        i4++;
                    } else {
                        arrayList3.clear();
                        arrayList3.addAll(arrayList4);
                        p4cVar.N();
                        if (!arrayList3.isEmpty()) {
                            p4cVar.o0 = false;
                            p4cVar.r0.b(0);
                        }
                        p4cVar.L(str2);
                        return;
                    }
                }
                break;
            case 22:
                z4c z4cVar = ((v4c) obj2).b.a;
                z4cVar.e.remove(Integer.valueOf(((TLRPC.TL_forumTopic) obj).id));
                z4cVar.Z();
                return;
            case 23:
                l6c l6cVar = (l6c) obj2;
                fg7.s1(l6cVar.e).h4.d((ArrayList) obj, -l6cVar.f);
                return;
            case 24:
                fg7.s1(((l6c) obj2).e).e3(0, ((TLRPC.Updates) obj).chats.get(0).id, true);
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
                kr7 kr7Var = (kr7) obj2;
                r7c r7cVar = (r7c) obj;
                kr7Var.n(r7cVar, 143);
                kr7Var.n(r7cVar, 144);
                return;
            case 27:
                r8c r8cVar = (r8c) obj2;
                TLObject tLObject = (TLObject) obj;
                oo9 oo9Var = r8cVar.o1;
                r8cVar.h1 = null;
                if (tLObject instanceof TLRPC.TL_messages_translatedRichMessage) {
                    TLRPC.TL_messages_translatedRichMessage tL_messages_translatedRichMessage = (TLRPC.TL_messages_translatedRichMessage) tLObject;
                    if (!tL_messages_translatedRichMessage.result.isEmpty() && tL_messages_translatedRichMessage.result.get(0) != null) {
                        r8cVar.K1 = false;
                        TL_iv.RichMessage richMessage = tL_messages_translatedRichMessage.result.get(0);
                        if (oo9Var != null) {
                            oo9Var.set(richMessage);
                            r8cVar.D1.D(oo9Var);
                            return;
                        }
                        return;
                    }
                }
                if (r8cVar.K1) {
                    r8cVar.dismiss();
                    kr7.e().k(296, 1, ue6.M0(2131743593, null));
                    return;
                }
                ksb.y(null, 2131743593, new p31((FrameLayout) r8cVar.b, r8cVar.H0), null);
                m8c m8cVar = r8cVar.s1.e;
                String str3 = r8cVar.r1;
                r8cVar.q1 = str3;
                m8cVar.setText(r8c.E0(str3, null, null));
                return;
            case 28:
                ns1 ns1Var = (ns1) obj2;
                ((m8) obj).d(true);
                f9c.a(ns1Var.getContext(), ns1Var.d);
                return;
            default:
                ((aac) obj).J(((ns1) obj2).b, false, false);
                return;
        }
    }

    public pdb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
