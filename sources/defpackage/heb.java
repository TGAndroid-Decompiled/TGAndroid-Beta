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
public final class heb implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public heb(i7c i7cVar, ArrayList arrayList, rc rcVar) {
        this.a = (byte) 24;
        this.b = i7cVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        float f;
        float f2;
        sa8 sa8Var;
        z30 z30Var;
        vb9 vb9Var;
        long j;
        byte b = this.a;
        int i = 2;
        boolean z = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                leb lebVar = (leb) obj2;
                TextView textView = (TextView) obj;
                ClipboardManager clipboardManager = (ClipboardManager) lebVar.getContext().getSystemService("clipboard");
                aw3 aw3Var = lebVar.P1.d;
                if ((TextUtils.isEmpty(aw3Var.getText()) || TextUtils.equals(aw3Var.getText(), "https://") || TextUtils.isEmpty(aw3Var.getText().toString())) && clipboardManager != null && clipboardManager.hasPrimaryClip()) {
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
                np8.t(scaleX.scaleY(f3), j63.h, 300L);
                return;
            case 1:
                oeb oebVar = (oeb) obj2;
                ek5 ek5Var = (ek5) obj;
                oebVar.d.removeView(ek5Var);
                if (ek5Var == oebVar.c) {
                    oebVar.b = null;
                    oebVar.invalidate();
                    oebVar.b(false);
                    return;
                }
                return;
            case 2:
                rfb rfbVar = (rfb) obj2;
                HashMap h0 = ((oj7) obj).h0();
                if (!h0.isEmpty()) {
                    ol.d3(new heb(rfbVar, h0, (byte) 3));
                    return;
                }
                return;
            case 3:
                rfb rfbVar2 = (rfb) obj2;
                HashMap hashMap = (HashMap) obj;
                HashMap hashMap2 = rfbVar2.F1;
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                    rfbVar2.F1 = hashMap2;
                }
                hashMap2.putAll(hashMap);
                return;
            case 4:
                a61 a61Var = (a61) obj2;
                Runnable runnable = (Runnable) obj;
                if (a61Var != null) {
                    a61Var.setLoading(false);
                }
                runnable.run();
                return;
            case 5:
                nhb nhbVar = (nhb) obj2;
                nhbVar.d(false);
                ol.r(nhbVar.h2);
                nhbVar.h2 = null;
                nhbVar.T1 = false;
                ((Runnable) obj).run();
                return;
            case 6:
                ((heb) obj).run();
                ((nhb) obj2).p0();
                return;
            case 7:
                fib fibVar = (fib) obj;
                gib gibVar = ((xhb) obj2).d;
                nb8 currentPeerView = gibVar.o0.getCurrentPeerView();
                if (currentPeerView != null && (sa8Var = currentPeerView.W0) != null && (z30Var = gibVar.G0) != null && ((fib) z30Var.c) == fibVar) {
                    sa8Var.invalidate();
                    return;
                }
                return;
            case 8:
                yg7.s1(((rkb) obj2).a.a).u5((TLRPC.EmojiStatus) obj, null);
                return;
            case 9:
                ((wl3) obj2).a((TLRPC.Chat) obj);
                return;
            case 10:
                vtb vtbVar = (vtb) obj2;
                vtbVar.b((File) obj, vtbVar.i0);
                ol.d3(new wn4(vtbVar, (byte) 1));
                return;
            case 11:
                ThemeActivity themeActivity = (ThemeActivity) obj2;
                String str = (String) obj;
                wtb.w = str;
                if (str == null) {
                    wtb.w = String.format("(%.06f, %.06f)", Double.valueOf(wtb.x), Double.valueOf(wtb.y));
                }
                wtb.u1();
                lc9 lc9Var = themeActivity.b;
                if (lc9Var != null && (vb9Var = (vb9) lc9Var.L(themeActivity.Z)) != null) {
                    View view = vb9Var.a;
                    if (view instanceof nsb) {
                        ((nsb) view).c(of6.M0(2131753766, "AutoNightUpdateLocation"), wtb.w, false, false);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ThemeActivity themeActivity2 = (ThemeActivity) obj2;
                View view2 = (View) obj;
                themeActivity2.getMessagesController().R4(true);
                if (view2 instanceof tqb) {
                    ((tqb) view2).setChecked(themeActivity2.getMessagesController().f5());
                    return;
                }
                return;
            case 13:
                mwb mwbVar = (mwb) obj2;
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                if (mwbVar.n == 3) {
                    sharedPreferences.edit().putBoolean("bganimationhint", true).commit();
                    mwbVar.C0.c(mwbVar.M0[0]);
                    return;
                }
                return;
            case 14:
                ((uwb) obj2).b0((TLRPC.TL_theme) obj);
                return;
            case 15:
                ((uwb) obj2).a0((String) obj);
                return;
            case 16:
                ((f) obj2).G1((vtb) obj);
                return;
            case 17:
                fyb fybVar = (fyb) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (fybVar.k && !fybVar.i) {
                    fybVar.d.add(new eyb(fybVar, bitmap));
                    fybVar.k = false;
                    fybVar.n.invalidate();
                    return;
                }
                return;
            case 18:
                ol.g((String) obj);
                ((izb) obj2).b(true);
                return;
            case 19:
                ol.g(s87.h0(((TLRPC.TodoItem) obj).title, false));
                ((izb) obj2).b(true);
                return;
            case 20:
                p4c p4cVar = (p4c) obj2;
                ArrayList arrayList = (ArrayList) obj;
                HashSet hashSet = new HashSet();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    nj7 nj7Var = (nj7) arrayList.get(i2);
                    long j2 = -nj7Var.a;
                    zl6 zl6Var = (zl6) p4cVar.b.f(j2);
                    if (zl6Var != null) {
                        zl6Var.l(nj7Var.b);
                    }
                    ArrayList arrayList2 = (ArrayList) p4cVar.a.f(j2);
                    if (arrayList2 != null) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= arrayList2.size()) {
                                break;
                            }
                            if (p4cVar.getMessagesController().A2(nj7Var.a)) {
                                j = uh3.n(((TLRPC.TL_forumTopic) arrayList2.get(i3)).from_id);
                            } else {
                                j = ((TLRPC.TL_forumTopic) arrayList2.get(i3)).id;
                            }
                            if (j == nj7Var.b) {
                                arrayList2.remove(i3);
                                p4cVar.getNotificationCenter().k(114, Long.valueOf(-j2), Long.valueOf(nj7Var.b));
                                hashSet.add(Long.valueOf(j2));
                            } else {
                                i3++;
                            }
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    p4cVar.y(((Long) it.next()).longValue(), true);
                }
                return;
            case 21:
                Bundle bundle = new Bundle();
                q5c q5cVar = ((x4c) obj2).b;
                bundle.putLong("dialog_id", -q5cVar.a);
                bundle.putLong("topic_id", ((TLRPC.TL_forumTopic) obj).id);
                q5cVar.presentFragment(new i09(bundle, null));
                return;
            case 22:
                m5c m5cVar = (m5c) obj2;
                String str2 = (String) obj;
                ArrayList arrayList3 = m5cVar.f0;
                q5c q5cVar2 = m5cVar.w0;
                String lowerCase = str2.trim().toLowerCase();
                ArrayList arrayList4 = new ArrayList();
                int i4 = 0;
                while (true) {
                    ArrayList arrayList5 = q5cVar2.b;
                    if (i4 < arrayList5.size()) {
                        if (((i5c) arrayList5.get(i4)).c != null && ((i5c) arrayList5.get(i4)).c.title.toLowerCase().contains(lowerCase)) {
                            arrayList4.add(((i5c) arrayList5.get(i4)).c);
                            ((i5c) arrayList5.get(i4)).c.searchQuery = lowerCase;
                        }
                        i4++;
                    } else {
                        arrayList3.clear();
                        arrayList3.addAll(arrayList4);
                        m5cVar.M();
                        if (!arrayList3.isEmpty()) {
                            m5cVar.o0 = false;
                            m5cVar.r0.b(0);
                        }
                        m5cVar.K(str2);
                        return;
                    }
                }
                break;
            case 23:
                w5c w5cVar = ((s5c) obj2).b.a;
                w5cVar.e.remove(Integer.valueOf(((TLRPC.TL_forumTopic) obj).id));
                w5cVar.a0();
                return;
            case 24:
                i7c i7cVar = (i7c) obj2;
                yg7.s1(i7cVar.e).h4.d((ArrayList) obj, -i7cVar.f);
                return;
            case 25:
                yg7.s1(((i7c) obj2).e).d3(0, ((TLRPC.Updates) obj).chats.get(0).id, true);
                return;
            case 26:
                fd2 fd2Var = (fd2) obj2;
                TLRPC.TL_messages_transcribedAudio tL_messages_transcribedAudio = (TLRPC.TL_messages_transcribedAudio) obj;
                if (fd2Var != null) {
                    if (tL_messages_transcribedAudio.trial_remains_num > 0) {
                        i = 1;
                    }
                    fd2Var.Y(i);
                    return;
                }
                return;
            case 27:
                ds7 ds7Var = (ds7) obj2;
                o8c o8cVar = (o8c) obj;
                ds7Var.n(o8cVar, 143);
                ds7Var.n(o8cVar, 144);
                return;
            case 28:
                o9c o9cVar = (o9c) obj2;
                TLObject tLObject = (TLObject) obj;
                ip9 ip9Var = o9cVar.o1;
                o9cVar.h1 = null;
                if (tLObject instanceof TLRPC.TL_messages_translatedRichMessage) {
                    TLRPC.TL_messages_translatedRichMessage tL_messages_translatedRichMessage = (TLRPC.TL_messages_translatedRichMessage) tLObject;
                    if (!tL_messages_translatedRichMessage.result.isEmpty() && tL_messages_translatedRichMessage.result.get(0) != null) {
                        o9cVar.K1 = false;
                        TL_iv.RichMessage richMessage = tL_messages_translatedRichMessage.result.get(0);
                        if (ip9Var != null) {
                            ip9Var.set(richMessage);
                            o9cVar.D1.D(ip9Var);
                            return;
                        }
                        return;
                    }
                }
                if (o9cVar.K1) {
                    o9cVar.dismiss();
                    ds7.e().k(296, 1, of6.M0(2131743587, null));
                    return;
                }
                ttb.x(null, 2131743587, new b41((FrameLayout) o9cVar.b, o9cVar.H0), null);
                j9c j9cVar = o9cVar.s1.e;
                String str3 = o9cVar.r1;
                o9cVar.q1 = str3;
                j9cVar.setText(o9c.E0(str3, null, null));
                return;
            default:
                at1 at1Var = (at1) obj2;
                ((m8) obj).d(true);
                dac.a(at1Var.getContext(), at1Var.d);
                return;
        }
    }

    public heb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
