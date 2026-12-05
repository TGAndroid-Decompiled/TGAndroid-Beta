package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;
public final class q0c implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public q0c(x8c x8cVar, ArrayList arrayList, sc scVar) {
        this.a = (byte) 5;
        this.b = x8cVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        long j;
        TLObject b2;
        TLObject b22;
        int i = 2;
        int i2 = 0;
        switch (this.a) {
            case 0:
                pl.g(e97.h0(((TLRPC.TodoItem) this.c).title, false));
                ((y0c) this.b).b(true);
                return;
            case 1:
                e6c e6cVar = (e6c) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    zj7 zj7Var = (zj7) arrayList.get(i3);
                    long j2 = -zj7Var.a;
                    lm6 lm6Var = (lm6) e6cVar.b.f(j2);
                    if (lm6Var != null) {
                        lm6Var.l(zj7Var.b);
                    }
                    ArrayList arrayList2 = (ArrayList) e6cVar.a.f(j2);
                    if (arrayList2 != null) {
                        int i4 = 0;
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            }
                            if (e6cVar.getMessagesController().B2(zj7Var.a)) {
                                j = uh3.n(((TLRPC.TL_forumTopic) arrayList2.get(i4)).from_id);
                            } else {
                                j = ((TLRPC.TL_forumTopic) arrayList2.get(i4)).id;
                            }
                            if (j == zj7Var.b) {
                                arrayList2.remove(i4);
                                e6cVar.getNotificationCenter().k(116, Long.valueOf(-j2), Long.valueOf(zj7Var.b));
                                hashSet.add(Long.valueOf(j2));
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    e6cVar.y(((Long) it.next()).longValue(), true);
                }
                return;
            case 2:
                Bundle bundle = new Bundle();
                f7c f7cVar = ((m6c) this.b).b;
                bundle.putLong("dialog_id", -f7cVar.a);
                bundle.putLong("topic_id", ((TLRPC.TL_forumTopic) this.c).id);
                f7cVar.presentFragment(new r19(bundle, null));
                return;
            case 3:
                b7c b7cVar = (b7c) this.b;
                String str = (String) this.c;
                ArrayList arrayList3 = b7cVar.f0;
                f7c f7cVar2 = b7cVar.w0;
                String lowerCase = str.trim().toLowerCase();
                ArrayList arrayList4 = new ArrayList();
                int i5 = 0;
                while (true) {
                    ArrayList arrayList5 = f7cVar2.b;
                    if (i5 < arrayList5.size()) {
                        if (((x6c) arrayList5.get(i5)).c != null && ((x6c) arrayList5.get(i5)).c.title.toLowerCase().contains(lowerCase)) {
                            arrayList4.add(((x6c) arrayList5.get(i5)).c);
                            ((x6c) arrayList5.get(i5)).c.searchQuery = lowerCase;
                        }
                        i5++;
                    } else {
                        arrayList3.clear();
                        arrayList3.addAll(arrayList4);
                        b7cVar.M();
                        if (!arrayList3.isEmpty()) {
                            b7cVar.o0 = false;
                            b7cVar.r0.b(0);
                        }
                        b7cVar.K(str);
                        return;
                    }
                }
                break;
            case 4:
                l7c l7cVar = ((h7c) this.b).b.a;
                l7cVar.e.remove(Integer.valueOf(((TLRPC.TL_forumTopic) this.c).id));
                l7cVar.a0();
                return;
            case 5:
                x8c x8cVar = (x8c) this.b;
                kh7.s1(x8cVar.e).j4.d((ArrayList) this.c, -x8cVar.f);
                return;
            case 6:
                kh7.s1(((x8c) this.b).e).e3(0, ((TLRPC.Updates) this.c).chats.get(0).id, true);
                return;
            case 7:
                fd2 fd2Var = (fd2) this.b;
                TLRPC.TL_messages_transcribedAudio tL_messages_transcribedAudio = (TLRPC.TL_messages_transcribedAudio) this.c;
                if (fd2Var != null) {
                    if (tL_messages_transcribedAudio.trial_remains_num > 0) {
                        i = 1;
                    }
                    fd2Var.Y(i);
                    return;
                }
                return;
            case 8:
                rt7 rt7Var = (rt7) this.b;
                dac dacVar = (dac) this.c;
                rt7Var.n(dacVar, 145);
                rt7Var.n(dacVar, 146);
                return;
            case 9:
                dbc dbcVar = (dbc) this.b;
                TLObject tLObject = (TLObject) this.c;
                nq9 nq9Var = dbcVar.o1;
                dbcVar.h1 = null;
                if (tLObject instanceof TLRPC.TL_messages_translatedRichMessage) {
                    TLRPC.TL_messages_translatedRichMessage tL_messages_translatedRichMessage = (TLRPC.TL_messages_translatedRichMessage) tLObject;
                    if (!tL_messages_translatedRichMessage.result.isEmpty() && tL_messages_translatedRichMessage.result.get(0) != null) {
                        dbcVar.K1 = false;
                        TL_iv.RichMessage richMessage = tL_messages_translatedRichMessage.result.get(0);
                        if (nq9Var != null) {
                            nq9Var.set(richMessage);
                            dbcVar.D1.D(nq9Var);
                            return;
                        }
                        return;
                    }
                }
                if (dbcVar.K1) {
                    dbcVar.dismiss();
                    rt7.e().k(298, 1, ag6.M0(2131743542, null));
                    return;
                }
                wub.y(null, 2131743542, new c41((FrameLayout) dbcVar.b, dbcVar.H0), null);
                yac yacVar = dbcVar.s1.e;
                String str2 = dbcVar.r1;
                dbcVar.q1 = str2;
                yacVar.setText(dbc.F0(str2, null, null));
                return;
            case 10:
                at1 at1Var = (at1) this.b;
                ((n8) this.c).d(true);
                rbc.a(at1Var.getContext(), at1Var.d);
                return;
            case 11:
                ((ncc) this.c).K(((at1) this.b).b, false, false);
                return;
            case 12:
                ((TwoStepVerificationActivity) this.b).r0((byte[]) this.c);
                return;
            case 13:
                ((TwoStepVerificationActivity) this.b).q0((TLRPC.TL_error) this.c);
                return;
            case 14:
                ((TwoStepVerificationActivity) this.b).j0((TL_account.updatePasswordSettings) this.c);
                return;
            case 15:
                ((efc) this.b).t0((String) this.c);
                return;
            case 16:
                Runnable runnable = (Runnable) this.c;
                em2[] em2VarArr = ((efc) this.b).x.f;
                int length = em2VarArr.length;
                while (i2 < length) {
                    em2VarArr[i2].E(0.0f);
                    i2++;
                }
                runnable.run();
                return;
            case 17:
                UndoView undoView = (UndoView) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i6 = UndoView.j0;
                if (tLObject2 instanceof TLRPC.PaymentReceipt) {
                    undoView.s.presentFragment(new p((TLRPC.PaymentReceipt) tLObject2));
                    return;
                }
                return;
            case 18:
                ((rfc) this.b).E.onClick((gsb) this.c);
                return;
            case 19:
                nic nicVar = (nic) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                nicVar.getClass();
                if (tLObject3 != null) {
                    nicVar.q0 = ((TLRPC.TL_defaultHistoryTTL) tLObject3).period / 60;
                    nicVar.getNotificationCenter().k(327, new Object[0]);
                    nicVar.r0 = false;
                    nicVar.s0 = System.currentTimeMillis();
                    return;
                }
                return;
            case 20:
                ric ricVar = (ric) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                ArrayList arrayList6 = ricVar.e;
                ArrayList arrayList7 = ricVar.d;
                if (tLObject4 instanceof TLRPC.messages_Chats) {
                    arrayList7.clear();
                    arrayList7.addAll(((TLRPC.messages_Chats) tLObject4).chats);
                }
                kh7.s1(ricVar.a).d4(arrayList7, false);
                ricVar.c = false;
                ricVar.b = true;
                int size = arrayList6.size();
                while (i2 < size) {
                    Object obj = arrayList6.get(i2);
                    i2++;
                    ((Runnable) obj).run();
                }
                arrayList6.clear();
                return;
            case 21:
                ijc ijcVar = (ijc) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                ArrayList arrayList8 = ijcVar.a2;
                arrayList8.clear();
                ijcVar.m2 = -1;
                if (tLObject5 instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject5;
                    kh7 s1 = kh7.s1(ijcVar.a);
                    s1.k4(tL_contacts_found.users, false);
                    s1.d4(tL_contacts_found.chats, false);
                    HashSet hashSet2 = new HashSet();
                    ArrayList<TLRPC.Peer> arrayList9 = tL_contacts_found.my_results;
                    int size2 = arrayList9.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        TLRPC.Peer peer = arrayList9.get(i7);
                        i7++;
                        long n = uh3.n(peer);
                        if (!hashSet2.contains(Long.valueOf(n)) && (b22 = s1.b2(n)) != null) {
                            arrayList8.add(b22);
                            hashSet2.add(Long.valueOf(n));
                        }
                    }
                    ArrayList<TLRPC.Peer> arrayList10 = tL_contacts_found.results;
                    int size3 = arrayList10.size();
                    while (i2 < size3) {
                        TLRPC.Peer peer2 = arrayList10.get(i2);
                        i2++;
                        long n2 = uh3.n(peer2);
                        if (!hashSet2.contains(Long.valueOf(n2)) && (b2 = s1.b2(n2)) != null) {
                            arrayList8.add(b2);
                            hashSet2.add(Long.valueOf(n2));
                        }
                    }
                }
                ijcVar.b1(true, true);
                return;
            case 22:
                gc6 gc6Var = (gc6) this.c;
                if (((aia) this.b).a instanceof i2) {
                    gc6Var.cancel(false);
                    return;
                }
                return;
            case 23:
                ((VideoAds) this.b).lambda$showPremium$19((mr8) this.c);
                return;
            case 24:
                ((VideoAds) this.b).lambda$load$0((TLObject) this.c);
                return;
            case 25:
                ((VideoAds) this.b).lambda$show$16((fkc) this.c);
                return;
            case 26:
                ai5.U0((Context) this.b, null, (v73) this.c, null);
                return;
            case 27:
                VideoCapturerDevice.lambda$checkScreenCapturerSize$1((VideoCapturerDevice) this.b, (Point) this.c);
                return;
            case 28:
                VideoFileRenderer.a((VideoFileRenderer) this.b, (VideoFrame) this.c);
                return;
            default:
                VideoFileRenderer.c((VideoFileRenderer) this.b, (CountDownLatch) this.c);
                return;
        }
    }

    public q0c(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
