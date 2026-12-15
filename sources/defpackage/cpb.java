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
public final class cpb implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public cpb(vbc vbcVar, ArrayList arrayList, vc vcVar) {
        this.a = (byte) 16;
        this.b = vbcVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        qf9 qf9Var;
        long j;
        byte b = this.a;
        int i = 2;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                oj7.s1(((dpb) obj2).a.a).w5((TLRPC.EmojiStatus) obj, null);
                return;
            case 1:
                ((bi3) obj2).a((TLRPC.Chat) obj);
                return;
            case 2:
                fyb fybVar = (fyb) obj2;
                fybVar.b((File) obj, fybVar.i0);
                bm.f3(new dp4(fybVar, (byte) 1));
                return;
            case 3:
                ThemeActivity themeActivity = (ThemeActivity) obj2;
                String str = (String) obj;
                gyb.w = str;
                if (str == null) {
                    gyb.w = String.format("(%.06f, %.06f)", Double.valueOf(gyb.x), Double.valueOf(gyb.y));
                }
                gyb.u1();
                gg9 gg9Var = themeActivity.b;
                if (gg9Var != null && (qf9Var = (qf9) gg9Var.M(themeActivity.Z)) != null) {
                    View view = qf9Var.a;
                    if (view instanceof ywb) {
                        ((ywb) view).c(ki6.M0(2131753767, "AutoNightUpdateLocation"), gyb.w, false, false);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                ThemeActivity themeActivity2 = (ThemeActivity) obj2;
                View view2 = (View) obj;
                themeActivity2.getMessagesController().T4(true);
                if (view2 instanceof evb) {
                    ((evb) view2).setChecked(themeActivity2.getMessagesController().h5());
                    return;
                }
                return;
            case 5:
                a1c a1cVar = (a1c) obj2;
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                if (a1cVar.n == 3) {
                    sharedPreferences.edit().putBoolean("bganimationhint", true).commit();
                    a1cVar.C0.c(a1cVar.M0[0]);
                    return;
                }
                return;
            case 6:
                ((j1c) obj2).c0((TLRPC.TL_theme) obj);
                return;
            case 7:
                ((j1c) obj2).b0((String) obj);
                return;
            case 8:
                ((f) obj2).G1((fyb) obj);
                return;
            case 9:
                u2c u2cVar = (u2c) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (u2cVar.k && !u2cVar.i) {
                    u2cVar.d.add(new t2c(u2cVar, bitmap));
                    u2cVar.k = false;
                    u2cVar.n.invalidate();
                    return;
                }
                return;
            case 10:
                bm.g((String) obj);
                ((w3c) obj2).b(true);
                return;
            case 11:
                bm.g(db7.h0(((TLRPC.TodoItem) obj).title, false));
                ((w3c) obj2).b(true);
                return;
            case 12:
                d9c d9cVar = (d9c) obj2;
                ArrayList arrayList = (ArrayList) obj;
                HashSet hashSet = new HashSet();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    bm7 bm7Var = (bm7) arrayList.get(i2);
                    long j2 = -bm7Var.a;
                    wo6 wo6Var = (wo6) d9cVar.b.f(j2);
                    if (wo6Var != null) {
                        wo6Var.l(bm7Var.b);
                    }
                    ArrayList arrayList2 = (ArrayList) d9cVar.a.f(j2);
                    if (arrayList2 != null) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= arrayList2.size()) {
                                break;
                            }
                            if (d9cVar.getMessagesController().B2(bm7Var.a)) {
                                j = si3.n(((TLRPC.TL_forumTopic) arrayList2.get(i3)).from_id);
                            } else {
                                j = ((TLRPC.TL_forumTopic) arrayList2.get(i3)).id;
                            }
                            if (j == bm7Var.b) {
                                arrayList2.remove(i3);
                                d9cVar.getNotificationCenter().k(116, Long.valueOf(-j2), Long.valueOf(bm7Var.b));
                                hashSet.add(Long.valueOf(j2));
                            } else {
                                i3++;
                            }
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    d9cVar.y(((Long) it.next()).longValue(), true);
                }
                return;
            case 13:
                Bundle bundle = new Bundle();
                dac dacVar = ((l9c) obj2).b;
                bundle.putLong("dialog_id", -dacVar.a);
                bundle.putLong("topic_id", ((TLRPC.TL_forumTopic) obj).id);
                dacVar.presentFragment(new h49(bundle, null));
                return;
            case 14:
                z9c z9cVar = (z9c) obj2;
                String str2 = (String) obj;
                ArrayList arrayList3 = z9cVar.f0;
                dac dacVar2 = z9cVar.w0;
                String lowerCase = str2.trim().toLowerCase();
                ArrayList arrayList4 = new ArrayList();
                int i4 = 0;
                while (true) {
                    ArrayList arrayList5 = dacVar2.b;
                    if (i4 < arrayList5.size()) {
                        if (((w9c) arrayList5.get(i4)).c != null && ((w9c) arrayList5.get(i4)).c.title.toLowerCase().contains(lowerCase)) {
                            arrayList4.add(((w9c) arrayList5.get(i4)).c);
                            ((w9c) arrayList5.get(i4)).c.searchQuery = lowerCase;
                        }
                        i4++;
                    } else {
                        arrayList3.clear();
                        arrayList3.addAll(arrayList4);
                        z9cVar.N();
                        if (!arrayList3.isEmpty()) {
                            z9cVar.o0 = false;
                            z9cVar.r0.b(0);
                        }
                        z9cVar.L(str2);
                        return;
                    }
                }
                break;
            case 15:
                jac jacVar = ((fac) obj2).b.a;
                jacVar.e.remove(Integer.valueOf(((TLRPC.TL_forumTopic) obj).id));
                jacVar.b0();
                return;
            case 16:
                vbc vbcVar = (vbc) obj2;
                oj7.s1(vbcVar.e).j4.d((ArrayList) obj, -vbcVar.f);
                return;
            case 17:
                oj7.s1(((vbc) obj2).e).e3(0, ((TLRPC.Updates) obj).chats.get(0).id, true);
                return;
            case 18:
                sd2 sd2Var = (sd2) obj2;
                TLRPC.TL_messages_transcribedAudio tL_messages_transcribedAudio = (TLRPC.TL_messages_transcribedAudio) obj;
                if (sd2Var != null) {
                    if (tL_messages_transcribedAudio.trial_remains_num > 0) {
                        i = 1;
                    }
                    sd2Var.e0(i);
                    return;
                }
                return;
            case 19:
                uv7 uv7Var = (uv7) obj2;
                bdc bdcVar = (bdc) obj;
                uv7Var.n(bdcVar, 145);
                uv7Var.n(bdcVar, 146);
                return;
            case 20:
                bec becVar = (bec) obj2;
                TLObject tLObject = (TLObject) obj;
                xs9 xs9Var = becVar.o1;
                becVar.h1 = null;
                if (tLObject instanceof TLRPC.TL_messages_translatedRichMessage) {
                    TLRPC.TL_messages_translatedRichMessage tL_messages_translatedRichMessage = (TLRPC.TL_messages_translatedRichMessage) tLObject;
                    if (!tL_messages_translatedRichMessage.result.isEmpty() && tL_messages_translatedRichMessage.result.get(0) != null) {
                        becVar.K1 = false;
                        TL_iv.RichMessage richMessage = tL_messages_translatedRichMessage.result.get(0);
                        if (xs9Var != null) {
                            xs9Var.set(richMessage);
                            becVar.D1.D(xs9Var);
                            return;
                        }
                        return;
                    }
                }
                if (becVar.K1) {
                    becVar.dismiss();
                    uv7.e().k(298, 1, ki6.M0(2131743504, null));
                    return;
                }
                n4c.x(null, 2131743504, new m41((FrameLayout) becVar.b, becVar.H0), null);
                wdc wdcVar = becVar.s1.e;
                String str3 = becVar.r1;
                becVar.q1 = str3;
                wdcVar.setText(bec.F0(str3, null, null, false));
                return;
            case 21:
                it1 it1Var = (it1) obj2;
                ((o8) obj).d(true);
                pec.a(it1Var.getContext(), it1Var.d);
                return;
            case 22:
                ((lfc) obj).K(((it1) obj2).b, false, false);
                return;
            case 23:
                ((TwoStepVerificationActivity) obj2).k0((TL_account.updatePasswordSettings) obj);
                return;
            case 24:
                ((TwoStepVerificationActivity) obj2).r0((TLRPC.TL_error) obj);
                return;
            case 25:
                ((TwoStepVerificationActivity) obj2).s0((byte[]) obj);
                return;
            case 26:
                ((xhc) obj2).o0((String) obj);
                return;
            case 27:
                Runnable runnable = (Runnable) obj;
                for (zm2 zm2Var : ((xhc) obj2).s.f) {
                    zm2Var.E(0.0f);
                }
                runnable.run();
                return;
            case 28:
                UndoView undoView = (UndoView) obj2;
                TLObject tLObject2 = (TLObject) obj;
                int i5 = UndoView.j0;
                if (tLObject2 instanceof TLRPC.PaymentReceipt) {
                    undoView.s.presentFragment(new p((TLRPC.PaymentReceipt) tLObject2));
                    return;
                }
                return;
            default:
                ((kic) obj2).E.onClick((dvb) obj);
                return;
        }
    }

    public cpb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
