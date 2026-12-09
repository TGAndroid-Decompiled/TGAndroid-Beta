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
public final class rqb implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public rqb(x9c x9cVar, ArrayList arrayList, vc vcVar) {
        this.a = (byte) 15;
        this.b = x9cVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        re9 re9Var;
        long j;
        byte b = this.a;
        int i = 2;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((gm3) obj2).a((TLRPC.Chat) obj);
                return;
            case 1:
                mwb mwbVar = (mwb) obj2;
                mwbVar.b((File) obj, mwbVar.i0);
                bm.f3(new no4(mwbVar, (byte) 1));
                return;
            case 2:
                ThemeActivity themeActivity = (ThemeActivity) obj2;
                String str = (String) obj;
                nwb.w = str;
                if (str == null) {
                    nwb.w = String.format("(%.06f, %.06f)", Double.valueOf(nwb.x), Double.valueOf(nwb.y));
                }
                nwb.w1();
                hf9 hf9Var = themeActivity.b;
                if (hf9Var != null && (re9Var = (re9) hf9Var.L(themeActivity.Z)) != null) {
                    View view = re9Var.a;
                    if (view instanceof evb) {
                        ((evb) view).c(kh6.M0(2131753766, "AutoNightUpdateLocation"), nwb.w, false, false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ThemeActivity themeActivity2 = (ThemeActivity) obj2;
                View view2 = (View) obj;
                themeActivity2.getMessagesController().T4(true);
                if (view2 instanceof ktb) {
                    ((ktb) view2).setChecked(themeActivity2.getMessagesController().h5());
                    return;
                }
                return;
            case 4:
                dzb dzbVar = (dzb) obj2;
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                if (dzbVar.n == 3) {
                    sharedPreferences.edit().putBoolean("bganimationhint", true).commit();
                    dzbVar.C0.c(dzbVar.M0[0]);
                    return;
                }
                return;
            case 5:
                ((mzb) obj2).b0((TLRPC.TL_theme) obj);
                return;
            case 6:
                ((mzb) obj2).a0((String) obj);
                return;
            case 7:
                ((f) obj2).G1((mwb) obj);
                return;
            case 8:
                w0c w0cVar = (w0c) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (w0cVar.k && !w0cVar.i) {
                    w0cVar.d.add(new v0c(w0cVar, bitmap));
                    w0cVar.k = false;
                    w0cVar.n.invalidate();
                    return;
                }
                return;
            case 9:
                bm.g((String) obj);
                ((z1c) obj2).b(true);
                return;
            case 10:
                bm.g(pa7.h0(((TLRPC.TodoItem) obj).title, false));
                ((z1c) obj2).b(true);
                return;
            case 11:
                f7c f7cVar = (f7c) obj2;
                ArrayList arrayList = (ArrayList) obj;
                HashSet hashSet = new HashSet();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ll7 ll7Var = (ll7) arrayList.get(i2);
                    long j2 = -ll7Var.a;
                    wn6 wn6Var = (wn6) f7cVar.b.f(j2);
                    if (wn6Var != null) {
                        wn6Var.l(ll7Var.b);
                    }
                    ArrayList arrayList2 = (ArrayList) f7cVar.a.f(j2);
                    if (arrayList2 != null) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= arrayList2.size()) {
                                break;
                            }
                            if (f7cVar.getMessagesController().B2(ll7Var.a)) {
                                j = gi3.n(((TLRPC.TL_forumTopic) arrayList2.get(i3)).from_id);
                            } else {
                                j = ((TLRPC.TL_forumTopic) arrayList2.get(i3)).id;
                            }
                            if (j == ll7Var.b) {
                                arrayList2.remove(i3);
                                f7cVar.getNotificationCenter().k(116, Long.valueOf(-j2), Long.valueOf(ll7Var.b));
                                hashSet.add(Long.valueOf(j2));
                            } else {
                                i3++;
                            }
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    f7cVar.y(((Long) it.next()).longValue(), true);
                }
                return;
            case 12:
                Bundle bundle = new Bundle();
                f8c f8cVar = ((n7c) obj2).b;
                bundle.putLong("dialog_id", -f8cVar.a);
                bundle.putLong("topic_id", ((TLRPC.TL_forumTopic) obj).id);
                f8cVar.presentFragment(new k39(bundle, null));
                return;
            case 13:
                b8c b8cVar = (b8c) obj2;
                String str2 = (String) obj;
                ArrayList arrayList3 = b8cVar.f0;
                f8c f8cVar2 = b8cVar.w0;
                String lowerCase = str2.trim().toLowerCase();
                ArrayList arrayList4 = new ArrayList();
                int i4 = 0;
                while (true) {
                    ArrayList arrayList5 = f8cVar2.b;
                    if (i4 < arrayList5.size()) {
                        if (((y7c) arrayList5.get(i4)).c != null && ((y7c) arrayList5.get(i4)).c.title.toLowerCase().contains(lowerCase)) {
                            arrayList4.add(((y7c) arrayList5.get(i4)).c);
                            ((y7c) arrayList5.get(i4)).c.searchQuery = lowerCase;
                        }
                        i4++;
                    } else {
                        arrayList3.clear();
                        arrayList3.addAll(arrayList4);
                        b8cVar.N();
                        if (!arrayList3.isEmpty()) {
                            b8cVar.o0 = false;
                            b8cVar.r0.b(0);
                        }
                        b8cVar.L(str2);
                        return;
                    }
                }
                break;
            case 14:
                l8c l8cVar = ((h8c) obj2).b.a;
                l8cVar.e.remove(Integer.valueOf(((TLRPC.TL_forumTopic) obj).id));
                l8cVar.a0();
                return;
            case 15:
                x9c x9cVar = (x9c) obj2;
                xi7.s1(x9cVar.e).j4.d((ArrayList) obj, -x9cVar.f);
                return;
            case 16:
                xi7.s1(((x9c) obj2).e).e3(0, ((TLRPC.Updates) obj).chats.get(0).id, true);
                return;
            case 17:
                pd2 pd2Var = (pd2) obj2;
                TLRPC.TL_messages_transcribedAudio tL_messages_transcribedAudio = (TLRPC.TL_messages_transcribedAudio) obj;
                if (pd2Var != null) {
                    if (tL_messages_transcribedAudio.trial_remains_num > 0) {
                        i = 1;
                    }
                    pd2Var.X(i);
                    return;
                }
                return;
            case 18:
                dv7 dv7Var = (dv7) obj2;
                dbc dbcVar = (dbc) obj;
                dv7Var.n(dbcVar, 145);
                dv7Var.n(dbcVar, 146);
                return;
            case 19:
                dcc dccVar = (dcc) obj2;
                TLObject tLObject = (TLObject) obj;
                tr9 tr9Var = dccVar.o1;
                dccVar.h1 = null;
                if (tLObject instanceof TLRPC.TL_messages_translatedRichMessage) {
                    TLRPC.TL_messages_translatedRichMessage tL_messages_translatedRichMessage = (TLRPC.TL_messages_translatedRichMessage) tLObject;
                    if (!tL_messages_translatedRichMessage.result.isEmpty() && tL_messages_translatedRichMessage.result.get(0) != null) {
                        dccVar.K1 = false;
                        TL_iv.RichMessage richMessage = tL_messages_translatedRichMessage.result.get(0);
                        if (tr9Var != null) {
                            tr9Var.set(richMessage);
                            dccVar.D1.D(tr9Var);
                            return;
                        }
                        return;
                    }
                }
                if (dccVar.K1) {
                    dccVar.dismiss();
                    dv7.e().k(298, 1, kh6.M0(2131743534, null));
                    return;
                }
                kwb.x(null, 2131743534, new m41((FrameLayout) dccVar.b, dccVar.H0), null);
                ybc ybcVar = dccVar.s1.e;
                String str3 = dccVar.r1;
                dccVar.q1 = str3;
                ybcVar.setText(dcc.F0(str3, null, null, false));
                return;
            case 20:
                lt1 lt1Var = (lt1) obj2;
                ((o8) obj).d(true);
                rcc.a(lt1Var.getContext(), lt1Var.d);
                return;
            case 21:
                ((ndc) obj).K(((lt1) obj2).b, false, false);
                return;
            case 22:
                ((TwoStepVerificationActivity) obj2).r0((byte[]) obj);
                return;
            case 23:
                ((TwoStepVerificationActivity) obj2).q0((TLRPC.TL_error) obj);
                return;
            case 24:
                ((TwoStepVerificationActivity) obj2).j0((TL_account.updatePasswordSettings) obj);
                return;
            case 25:
                ((fgc) obj2).t0((String) obj);
                return;
            case 26:
                Runnable runnable = (Runnable) obj;
                for (nm2 nm2Var : ((fgc) obj2).x.f) {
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
                ((sgc) obj2).E.onClick((jtb) obj);
                return;
            default:
                njc njcVar = (njc) obj2;
                TLObject tLObject3 = (TLObject) obj;
                njcVar.getClass();
                if (tLObject3 != null) {
                    njcVar.q0 = ((TLRPC.TL_defaultHistoryTTL) tLObject3).period / 60;
                    njcVar.getNotificationCenter().k(327, new Object[0]);
                    njcVar.r0 = false;
                    njcVar.s0 = System.currentTimeMillis();
                    return;
                }
                return;
        }
    }

    public rqb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
