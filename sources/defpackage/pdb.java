package defpackage;

import android.content.ClipboardManager;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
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

    public pdb(q6c q6cVar, ArrayList arrayList, jc jcVar) {
        this.a = (byte) 24;
        this.b = q6cVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        float f;
        float f2;
        da8 da8Var;
        m30 m30Var;
        eb9 eb9Var;
        long j;
        byte b = this.a;
        int i = 2;
        boolean z = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                tdb tdbVar = (tdb) obj2;
                TextView textView = (TextView) obj;
                ClipboardManager clipboardManager = (ClipboardManager) tdbVar.getContext().getSystemService("clipboard");
                gv3 gv3Var = tdbVar.P1.d;
                if ((TextUtils.isEmpty(gv3Var.getText()) || TextUtils.equals(gv3Var.getText(), "https://") || TextUtils.isEmpty(gv3Var.getText().toString())) && clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    z = true;
                }
                ViewPropertyAnimator animate = textView.animate();
                float f3 = 1.0f;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f);
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.7f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f2);
                if (!z) {
                    f3 = 0.7f;
                }
                zo8.t(scaleX.scaleY(f3), q53.h, 300L);
                return;
            case 1:
                wdb wdbVar = (wdb) obj2;
                kj5 kj5Var = (kj5) obj;
                wdbVar.d.removeView(kj5Var);
                if (kj5Var == wdbVar.c) {
                    wdbVar.b = null;
                    wdbVar.invalidate();
                    wdbVar.b(false);
                    return;
                }
                return;
            case 2:
                zeb zebVar = (zeb) obj2;
                HashMap h0 = ((vi7) obj).h0();
                if (!h0.isEmpty()) {
                    gl.d3(new pdb(zebVar, h0, (byte) 3));
                    return;
                }
                return;
            case 3:
                zeb zebVar2 = (zeb) obj2;
                HashMap hashMap = (HashMap) obj;
                HashMap hashMap2 = zebVar2.F1;
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                    zebVar2.F1 = hashMap2;
                }
                hashMap2.putAll(hashMap);
                return;
            case 4:
                o51 o51Var = (o51) obj2;
                Runnable runnable = (Runnable) obj;
                if (o51Var != null) {
                    o51Var.setLoading(false);
                }
                runnable.run();
                return;
            case 5:
                vgb vgbVar = (vgb) obj2;
                vgbVar.d(false);
                gl.r(vgbVar.h2);
                vgbVar.h2 = null;
                vgbVar.T1 = false;
                ((Runnable) obj).run();
                return;
            case 6:
                ((pdb) obj).run();
                ((vgb) obj2).p0();
                return;
            case 7:
                nhb nhbVar = (nhb) obj;
                ohb ohbVar = ((fhb) obj2).d;
                ya8 currentPeerView = ohbVar.o0.getCurrentPeerView();
                if (currentPeerView != null && (da8Var = currentPeerView.S0) != null && (m30Var = ohbVar.G0) != null && ((nhb) m30Var.c) == nhbVar) {
                    da8Var.invalidate();
                    return;
                }
                return;
            case 8:
                fg7.s1(((zjb) obj2).a.a).v5((TLRPC.EmojiStatus) obj, null);
                return;
            case 9:
                ((dl3) obj2).a((TLRPC.Chat) obj);
                return;
            case 10:
                dtb dtbVar = (dtb) obj2;
                dtbVar.b((File) obj, dtbVar.i0);
                gl.d3(new dn4(dtbVar, (byte) 1));
                return;
            case 11:
                ThemeActivity themeActivity = (ThemeActivity) obj2;
                String str = (String) obj;
                etb.w = str;
                if (str == null) {
                    etb.w = String.format("(%.06f, %.06f)", Double.valueOf(etb.x), Double.valueOf(etb.y));
                }
                etb.u1();
                ub9 ub9Var = themeActivity.b;
                if (ub9Var != null && (eb9Var = (eb9) ub9Var.L(themeActivity.Z)) != null) {
                    View view = eb9Var.a;
                    if (view instanceof vrb) {
                        ((vrb) view).c(ue6.M0(2131753766, "AutoNightUpdateLocation"), etb.w, false, false);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ThemeActivity themeActivity2 = (ThemeActivity) obj2;
                View view2 = (View) obj;
                themeActivity2.getMessagesController().S4(true);
                if (view2 instanceof bqb) {
                    ((bqb) view2).setChecked(themeActivity2.getMessagesController().g5());
                    return;
                }
                return;
            case 13:
                uvb uvbVar = (uvb) obj2;
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                if (uvbVar.n == 3) {
                    sharedPreferences.edit().putBoolean("bganimationhint", true).commit();
                    uvbVar.C0.c(uvbVar.M0[0]);
                    return;
                }
                return;
            case 14:
                ((cwb) obj2).b0((TLRPC.TL_theme) obj);
                return;
            case 15:
                ((cwb) obj2).a0((String) obj);
                return;
            case 16:
                ((f) obj2).F1((dtb) obj);
                return;
            case 17:
                nxb nxbVar = (nxb) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (nxbVar.k && !nxbVar.i) {
                    nxbVar.d.add(new mxb(nxbVar, bitmap));
                    nxbVar.k = false;
                    nxbVar.n.invalidate();
                    return;
                }
                return;
            case 18:
                gl.g((String) obj);
                ((qyb) obj2).b(true);
                return;
            case 19:
                gl.g(z77.h0(((TLRPC.TodoItem) obj).title, false));
                ((qyb) obj2).b(true);
                return;
            case 20:
                x3c x3cVar = (x3c) obj2;
                ArrayList arrayList = (ArrayList) obj;
                HashSet hashSet = new HashSet();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ui7 ui7Var = (ui7) arrayList.get(i2);
                    long j2 = -ui7Var.a;
                    fl6 fl6Var = (fl6) x3cVar.b.f(j2);
                    if (fl6Var != null) {
                        fl6Var.l(ui7Var.b);
                    }
                    ArrayList arrayList2 = (ArrayList) x3cVar.a.f(j2);
                    if (arrayList2 != null) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= arrayList2.size()) {
                                break;
                            }
                            if (x3cVar.getMessagesController().B2(ui7Var.a)) {
                                j = bh3.n(((TLRPC.TL_forumTopic) arrayList2.get(i3)).from_id);
                            } else {
                                j = ((TLRPC.TL_forumTopic) arrayList2.get(i3)).id;
                            }
                            if (j == ui7Var.b) {
                                arrayList2.remove(i3);
                                x3cVar.getNotificationCenter().k(114, Long.valueOf(-j2), Long.valueOf(ui7Var.b));
                                hashSet.add(Long.valueOf(j2));
                            } else {
                                i3++;
                            }
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    x3cVar.y(((Long) it.next()).longValue(), true);
                }
                return;
            case 21:
                Bundle bundle = new Bundle();
                y4c y4cVar = ((f4c) obj2).b;
                bundle.putLong("dialog_id", -y4cVar.a);
                bundle.putLong("topic_id", ((TLRPC.TL_forumTopic) obj).id);
                y4cVar.presentFragment(new sz8(bundle, null));
                return;
            case 22:
                u4c u4cVar = (u4c) obj2;
                String str2 = (String) obj;
                ArrayList arrayList3 = u4cVar.f0;
                y4c y4cVar2 = u4cVar.w0;
                String lowerCase = str2.trim().toLowerCase();
                ArrayList arrayList4 = new ArrayList();
                int i4 = 0;
                while (true) {
                    ArrayList arrayList5 = y4cVar2.b;
                    if (i4 < arrayList5.size()) {
                        if (((q4c) arrayList5.get(i4)).c != null && ((q4c) arrayList5.get(i4)).c.title.toLowerCase().contains(lowerCase)) {
                            arrayList4.add(((q4c) arrayList5.get(i4)).c);
                            ((q4c) arrayList5.get(i4)).c.searchQuery = lowerCase;
                        }
                        i4++;
                    } else {
                        arrayList3.clear();
                        arrayList3.addAll(arrayList4);
                        u4cVar.N();
                        if (!arrayList3.isEmpty()) {
                            u4cVar.o0 = false;
                            u4cVar.r0.b(0);
                        }
                        u4cVar.L(str2);
                        return;
                    }
                }
                break;
            case 23:
                e5c e5cVar = ((a5c) obj2).b.a;
                e5cVar.e.remove(Integer.valueOf(((TLRPC.TL_forumTopic) obj).id));
                e5cVar.a0();
                return;
            case 24:
                q6c q6cVar = (q6c) obj2;
                fg7.s1(q6cVar.e).h4.d((ArrayList) obj, -q6cVar.f);
                return;
            case 25:
                fg7.s1(((q6c) obj2).e).e3(0, ((TLRPC.Updates) obj).chats.get(0).id, true);
                return;
            case 26:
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
            case 27:
                or7 or7Var = (or7) obj2;
                w7c w7cVar = (w7c) obj;
                or7Var.n(w7cVar, 143);
                or7Var.n(w7cVar, 144);
                return;
            case 28:
                w8c w8cVar = (w8c) obj2;
                TLObject tLObject = (TLObject) obj;
                to9 to9Var = w8cVar.o1;
                w8cVar.h1 = null;
                if (tLObject instanceof TLRPC.TL_messages_translatedRichMessage) {
                    TLRPC.TL_messages_translatedRichMessage tL_messages_translatedRichMessage = (TLRPC.TL_messages_translatedRichMessage) tLObject;
                    if (!tL_messages_translatedRichMessage.result.isEmpty() && tL_messages_translatedRichMessage.result.get(0) != null) {
                        w8cVar.K1 = false;
                        TL_iv.RichMessage richMessage = tL_messages_translatedRichMessage.result.get(0);
                        if (to9Var != null) {
                            to9Var.set(richMessage);
                            w8cVar.D1.D(to9Var);
                            return;
                        }
                        return;
                    }
                }
                if (w8cVar.K1) {
                    w8cVar.dismiss();
                    or7.e().k(296, 1, ue6.M0(2131743591, null));
                    return;
                }
                psb.y(null, 2131743591, new p31((FrameLayout) w8cVar.b, w8cVar.H0), null);
                r8c r8cVar = w8cVar.s1.e;
                String str3 = w8cVar.r1;
                w8cVar.q1 = str3;
                r8cVar.setText(w8c.E0(str3, null, null));
                return;
            default:
                ns1 ns1Var = (ns1) obj2;
                ((m8) obj).d(true);
                l9c.a(ns1Var.getContext(), ns1Var.d);
                return;
        }
    }

    public pdb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
