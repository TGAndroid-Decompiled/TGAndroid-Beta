package defpackage;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Cells.f;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
public final class nqb implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public nqb(r9c r9cVar, ArrayList arrayList, uc ucVar) {
        this.a = (byte) 15;
        this.b = r9cVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        ie9 ie9Var;
        long j;
        byte b = this.a;
        int i = 2;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((fm3) obj2).a((TLRPC.Chat) obj);
                return;
            case 1:
                iwb iwbVar = (iwb) obj2;
                iwbVar.b((File) obj, iwbVar.i0);
                am.f3(new mo4(iwbVar, (byte) 1));
                return;
            case 2:
                ThemeActivity themeActivity = (ThemeActivity) obj2;
                String str = (String) obj;
                jwb.w = str;
                if (str == null) {
                    jwb.w = String.format("(%.06f, %.06f)", Double.valueOf(jwb.x), Double.valueOf(jwb.y));
                }
                jwb.w1();
                ye9 ye9Var = themeActivity.b;
                if (ye9Var != null && (ie9Var = (ie9) ye9Var.L(themeActivity.Z)) != null) {
                    View view = ie9Var.a;
                    if (view instanceof avb) {
                        ((avb) view).c(jh6.M0(2131753767, "AutoNightUpdateLocation"), jwb.w, false, false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ThemeActivity themeActivity2 = (ThemeActivity) obj2;
                View view2 = (View) obj;
                themeActivity2.getMessagesController().T4(true);
                if (view2 instanceof ftb) {
                    ((ftb) view2).setChecked(themeActivity2.getMessagesController().h5());
                    return;
                }
                return;
            case 4:
                zyb zybVar = (zyb) obj2;
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                if (zybVar.n == 3) {
                    sharedPreferences.edit().putBoolean("bganimationhint", true).commit();
                    zybVar.C0.c(zybVar.M0[0]);
                    return;
                }
                return;
            case 5:
                ((hzb) obj2).c0((TLRPC.TL_theme) obj);
                return;
            case 6:
                ((hzb) obj2).b0((String) obj);
                return;
            case 7:
                ((f) obj2).G1((iwb) obj);
                return;
            case 8:
                r0c r0cVar = (r0c) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (r0cVar.k && !r0cVar.i) {
                    r0cVar.d.add(new q0c(r0cVar, bitmap));
                    r0cVar.k = false;
                    r0cVar.n.invalidate();
                    return;
                }
                return;
            case 9:
                am.g((String) obj);
                ((t1c) obj2).b(true);
                return;
            case 10:
                am.g(ca7.h0(((TLRPC.TodoItem) obj).title, false));
                ((t1c) obj2).b(true);
                return;
            case 11:
                z6c z6cVar = (z6c) obj2;
                ArrayList arrayList = (ArrayList) obj;
                HashSet hashSet = new HashSet();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    yk7 yk7Var = (yk7) arrayList.get(i2);
                    long j2 = -yk7Var.a;
                    vn6 vn6Var = (vn6) z6cVar.b.f(j2);
                    if (vn6Var != null) {
                        vn6Var.l(yk7Var.b);
                    }
                    ArrayList arrayList2 = (ArrayList) z6cVar.a.f(j2);
                    if (arrayList2 != null) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= arrayList2.size()) {
                                break;
                            }
                            if (z6cVar.getMessagesController().B2(yk7Var.a)) {
                                j = fi3.n(((TLRPC.TL_forumTopic) arrayList2.get(i3)).from_id);
                            } else {
                                j = ((TLRPC.TL_forumTopic) arrayList2.get(i3)).id;
                            }
                            if (j == yk7Var.b) {
                                arrayList2.remove(i3);
                                z6cVar.getNotificationCenter().k(116, Long.valueOf(-j2), Long.valueOf(yk7Var.b));
                                hashSet.add(Long.valueOf(j2));
                            } else {
                                i3++;
                            }
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    z6cVar.y(((Long) it.next()).longValue(), true);
                }
                return;
            case 12:
                Bundle bundle = new Bundle();
                z7c z7cVar = ((h7c) obj2).b;
                bundle.putLong("dialog_id", -z7cVar.a);
                bundle.putLong("topic_id", ((TLRPC.TL_forumTopic) obj).id);
                z7cVar.presentFragment(new z29(bundle, null));
                return;
            case 13:
                v7c v7cVar = (v7c) obj2;
                String str2 = (String) obj;
                ArrayList arrayList3 = v7cVar.f0;
                z7c z7cVar2 = v7cVar.w0;
                String lowerCase = str2.trim().toLowerCase();
                ArrayList arrayList4 = new ArrayList();
                int i4 = 0;
                while (true) {
                    ArrayList arrayList5 = z7cVar2.b;
                    if (i4 < arrayList5.size()) {
                        if (((s7c) arrayList5.get(i4)).c != null && ((s7c) arrayList5.get(i4)).c.title.toLowerCase().contains(lowerCase)) {
                            arrayList4.add(((s7c) arrayList5.get(i4)).c);
                            ((s7c) arrayList5.get(i4)).c.searchQuery = lowerCase;
                        }
                        i4++;
                    } else {
                        arrayList3.clear();
                        arrayList3.addAll(arrayList4);
                        v7cVar.M();
                        if (!arrayList3.isEmpty()) {
                            v7cVar.o0 = false;
                            v7cVar.r0.b(0);
                        }
                        v7cVar.K(str2);
                        return;
                    }
                }
                break;
            case 14:
                f8c f8cVar = ((b8c) obj2).b.a;
                f8cVar.e.remove(Integer.valueOf(((TLRPC.TL_forumTopic) obj).id));
                f8cVar.b0();
                return;
            case 15:
                r9c r9cVar = (r9c) obj2;
                li7.s1(r9cVar.e).j4.d((ArrayList) obj, -r9cVar.f);
                return;
            case 16:
                li7.s1(((r9c) obj2).e).e3(0, ((TLRPC.Updates) obj).chats.get(0).id, true);
                return;
            case 17:
                nd2 nd2Var = (nd2) obj2;
                TLRPC.TL_messages_transcribedAudio tL_messages_transcribedAudio = (TLRPC.TL_messages_transcribedAudio) obj;
                if (nd2Var != null) {
                    if (tL_messages_transcribedAudio.trial_remains_num > 0) {
                        i = 1;
                    }
                    nd2Var.X(i);
                    return;
                }
                return;
            case 18:
                ru7 ru7Var = (ru7) obj2;
                xac xacVar = (xac) obj;
                ru7Var.n(xacVar, 145);
                ru7Var.n(xacVar, 146);
                return;
            case 19:
                xbc xbcVar = (xbc) obj2;
                TLObject tLObject = (TLObject) obj;
                mr9 mr9Var = xbcVar.o1;
                xbcVar.h1 = null;
                if (tLObject instanceof TLRPC.TL_messages_translatedRichMessage) {
                    TLRPC.TL_messages_translatedRichMessage tL_messages_translatedRichMessage = (TLRPC.TL_messages_translatedRichMessage) tLObject;
                    if (!tL_messages_translatedRichMessage.result.isEmpty() && tL_messages_translatedRichMessage.result.get(0) != null) {
                        xbcVar.K1 = false;
                        TL_iv.RichMessage richMessage = tL_messages_translatedRichMessage.result.get(0);
                        if (mr9Var != null) {
                            mr9Var.set(richMessage);
                            xbcVar.D1.D(mr9Var);
                            return;
                        }
                        return;
                    }
                }
                if (xbcVar.K1) {
                    xbcVar.dismiss();
                    ru7.e().k(298, 1, jh6.M0(2131743520, null));
                    return;
                }
                gwb.x(null, 2131743520, new m41((FrameLayout) xbcVar.b, xbcVar.H0), null);
                sbc sbcVar = xbcVar.s1.e;
                String str3 = xbcVar.r1;
                xbcVar.q1 = str3;
                sbcVar.setText(xbc.F0(str3, null, null, false));
                return;
            case 20:
                it1 it1Var = (it1) obj2;
                ((o8) obj).d(true);
                lcc.a(it1Var.getContext(), it1Var.d);
                return;
            case 21:
                ((hdc) obj).K(((it1) obj2).b, false, false);
                return;
            case 22:
                ((TwoStepVerificationActivity) obj2).k0((TL_account.updatePasswordSettings) obj);
                return;
            case 23:
                ((TwoStepVerificationActivity) obj2).r0((TLRPC.TL_error) obj);
                return;
            case 24:
                ((TwoStepVerificationActivity) obj2).s0((byte[]) obj);
                return;
            case 25:
                ((tfc) obj2).o0((String) obj);
                return;
            case 26:
                Runnable runnable = (Runnable) obj;
                for (nm2 nm2Var : ((tfc) obj2).s.f) {
                    nm2Var.E(0.0f);
                }
                runnable.run();
                return;
            case 27:
                UndoView undoView = (UndoView) obj2;
                TLObject tLObject2 = (TLObject) obj;
                int i5 = UndoView.j0;
                if (tLObject2 instanceof TLRPC.PaymentReceipt) {
                    undoView.s.presentFragment(new p((TLRPC.PaymentReceipt) tLObject2));
                    return;
                }
                return;
            case 28:
                ((ggc) obj2).E.onClick((etb) obj);
                return;
            default:
                djc djcVar = (djc) obj2;
                TLObject tLObject3 = (TLObject) obj;
                djcVar.getClass();
                if (tLObject3 != null) {
                    djcVar.q0 = ((TLRPC.TL_defaultHistoryTTL) tLObject3).period / 60;
                    djcVar.getNotificationCenter().k(327, new Object[0]);
                    djcVar.r0 = false;
                    djcVar.s0 = System.currentTimeMillis();
                    return;
                }
                return;
        }
    }

    public nqb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
