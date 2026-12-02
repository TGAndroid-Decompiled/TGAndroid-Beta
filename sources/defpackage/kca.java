package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class kca implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public kca(zja zjaVar, TLObject tLObject, Context context) {
        this.a = (byte) 7;
        this.b = zjaVar;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        byte b;
        String[] strArr;
        String str;
        String a0;
        TLRPC.Chat M0;
        t87 messageObject;
        TLRPC.TL_messageReactions tL_messageReactions;
        boolean z;
        TLRPC.TL_messageReactions tL_messageReactions2;
        long j = 0;
        ArrayList<TLRPC.MessageReactor> arrayList = null;
        switch (this.a) {
            case 0:
                dda ddaVar = (dda) this.b;
                t87 t87Var = (t87) this.c;
                if (t87Var != null && (message = t87Var.k) != null) {
                    message.reqId = 0;
                    if (message.send_state == 3) {
                        message.send_state = 0;
                        ddaVar.getNotificationCenter().k(50, Long.valueOf(t87.B0(t87Var.k)), jg4.t(t87Var));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                uca ucaVar = ((sca) this.b).b;
                HashSet hashSet = ucaVar.c;
                hashSet.remove((String) this.c);
                dda ddaVar2 = ucaVar.q;
                ddaVar2.getNotificationCenter().k(111, Long.valueOf(ucaVar.j));
                if (hashSet.isEmpty()) {
                    TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = new TLRPC.TL_messages_startHistoryImport();
                    tL_messages_startHistoryImport.peer = ucaVar.g;
                    tL_messages_startHistoryImport.import_id = ucaVar.k;
                    ddaVar2.getConnectionsManager().sendRequest(tL_messages_startHistoryImport, new tca(ucaVar, tL_messages_startHistoryImport));
                    return;
                }
                return;
            case 2:
                yca ycaVar = (yca) this.b;
                HashMap hashMap = ycaVar.a;
                hashMap.remove((String) this.c);
                ycaVar.o.getNotificationCenter().k(112, ycaVar.e);
                if (hashMap.isEmpty()) {
                    ycaVar.b();
                    return;
                }
                return;
            case 3:
                nda ndaVar = (nda) this.b;
                bw1 bw1Var = (bw1) this.c;
                if (bw1Var != null) {
                    bw1Var.presentFragment(new PremiumPreviewFragment(0, "select_sender"));
                    ndaVar.dismiss();
                    return;
                }
                return;
            case 4:
                ((WindowManager) this.c).removeView(((nda) this.b).B);
                return;
            case 5:
                ol.g((String) this.c);
                b41.b0((gha) this.b).k(false).j();
                return;
            case 6:
                ((gha) this.b).g0((TLRPC.TL_attachMenuBot) this.c);
                return;
            case 7:
                zja zjaVar = (zja) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    zjaVar.b2 = (TLRPC.TL_exportedMessageLink) tLObject;
                    zjaVar.Q0();
                    if (zjaVar.d2) {
                        zjaVar.A0();
                    }
                }
                zjaVar.c2 = false;
                return;
            case 8:
                ona onaVar = (ona) this.b;
                sw8 sw8Var = (sw8) this.c;
                onaVar.G = null;
                onaVar.H = null;
                sw8Var.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(220L).setListener(new rb9(sw8Var, (byte) 14)).start();
                return;
            case 9:
                t2b t2bVar = (t2b) this.b;
                t2bVar.e = !t2bVar.e;
                ((Runnable[]) this.c)[0].run();
                t2bVar.k(true);
                return;
            case 10:
                rbb rbbVar = (rbb) this.c;
                ula ulaVar = ((uoa) this.b).c0;
                if (ulaVar != null) {
                    int i = rbbVar.a;
                    ulaVar.b.e(i, ulaVar.d.i(i));
                    return;
                }
                return;
            case 11:
                b41.b0(((fna) this.b).f.y1).Q(2131623990, 36, pf6.a0(null, null, 2131742380, ((TLRPC.Chat) this.c).title)).k(true);
                return;
            case 12:
                qna qnaVar = (qna) this.b;
                String str2 = (String) this.c;
                if (!qnaVar.w.w1[qnaVar.r].a.isEmpty() && ((b = qnaVar.r) == 1 || b == 4)) {
                    t87 t87Var2 = (t87) z00.g(1, qnaVar.w.w1[b].a);
                    int e1 = t87Var2.e1();
                    long B0 = t87.B0(t87Var2.k);
                    uoa uoaVar = qnaVar.w;
                    if (uoaVar.m1 == uoaVar.y1.getUserConfig().e()) {
                        j = t87Var2.P1();
                    }
                    qnaVar.F(e1, B0, j, str2);
                } else if (qnaVar.r == 3) {
                    uoa uoaVar2 = qnaVar.w;
                    qnaVar.F(0, uoaVar2.m1, uoaVar2.G, str2);
                }
                byte b2 = qnaVar.r;
                if (b2 == 1 || b2 == 4) {
                    ArrayList arrayList2 = new ArrayList(qnaVar.w.w1[qnaVar.r].a);
                    qnaVar.s++;
                    Utilities.g.c(new is9(qnaVar, str2, arrayList2, (byte) 24));
                    return;
                }
                return;
            case 13:
                qna qnaVar2 = (qna) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                uoa uoaVar3 = qnaVar2.w;
                boolean z2 = uoaVar3.Y0;
                ona[] onaVarArr = uoaVar3.n0;
                if (z2) {
                    qnaVar2.s--;
                    int b3 = qnaVar2.b();
                    qnaVar2.d = arrayList3;
                    int b4 = qnaVar2.b();
                    if (qnaVar2.s == 0 || b4 != 0) {
                        uoaVar3.z1(false);
                    }
                    for (int i2 = 0; i2 < onaVarArr.length; i2++) {
                        ona onaVar2 = onaVarArr[i2];
                        if (onaVar2.F == qnaVar2.r) {
                            if (qnaVar2.s == 0 && b4 == 0) {
                                onaVar2.w.d.setText(pf6.M0(2131747885, "NoResult"));
                                onaVarArr[i2].w.f.setVisibility(8);
                                onaVarArr[i2].w.e(false, true);
                            } else if (b3 == 0) {
                                uoaVar3.i(onaVar2.h, 0, null);
                            }
                        }
                    }
                    qnaVar2.f();
                    return;
                }
                return;
            case 14:
                nua nuaVar = (nua) this.b;
                DictationAsr.k0(nuaVar.a, (String) this.c);
                nuaVar.e();
                return;
            case 15:
                oua ouaVar = (oua) this.b;
                nua nuaVar2 = (nua) this.c;
                View view = nuaVar2.k0;
                View view2 = ouaVar.fragmentView;
                if ((view2 instanceof ViewGroup) && view != null) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    iz4 iz4Var = new iz4(ouaVar.getParentActivity(), view, ouaVar.getResourceProvider(), new xoa(ouaVar, (byte) 3));
                    iz4Var.M = ol.M(220.0f);
                    iz4Var.n = ol.M(292.0f);
                    iz4Var.L = 0;
                    iz4Var.b0 = true;
                    int v0 = xtb.v0(xtb.G6, ouaVar.getResourceProvider());
                    String q0 = DictationAsr.q0(nuaVar2.h, nuaVar2.a);
                    for (String str3 : nuaVar2.j0) {
                        iz4Var.a(new k7(ouaVar.getParentActivity(), cp3.R(str3), null, v0, str3.equals(q0)), 44, new kca(nuaVar2, str3, (byte) 14));
                    }
                    iz4Var.setFocusableInTouchMode(true);
                    iz4Var.setOnKeyListener(new dz1(iz4Var, (byte) 4));
                    viewGroup.addView(iz4Var, new FrameLayout.LayoutParams(-1, -1));
                    iz4Var.requestFocus();
                    iz4Var.g();
                    return;
                }
                return;
            case 16:
                e eVar = (e) this.b;
                new kwa(eVar.getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider(), (y0) this.c).show();
                return;
            case 17:
                gw5 gw5Var = (gw5) this.c;
                Runnable runnable = ((Runnable[]) this.b)[0];
                if (runnable != null) {
                    runnable.run();
                }
                gw5Var.a(0L);
                return;
            case 18:
                q0b q0bVar = (q0b) this.b;
                Long l = (Long) this.c;
                if (l.longValue() < 0 && (M0 = zg7.s1(q0bVar.a).M0(Long.valueOf(-l.longValue()))) != null) {
                    str = M0.title;
                } else {
                    str = "";
                }
                b41 j2 = q0bVar.j();
                if (TextUtils.isEmpty(str)) {
                    a0 = pf6.M0(2131749397, null);
                } else {
                    a0 = pf6.a0(null, null, 2131749398, str);
                }
                t31 Q = j2.Q(2131623990, 36, ol.T2(a0));
                Q.u = true;
                Q.j();
                return;
            case 19:
                q0b q0bVar2 = (q0b) this.b;
                if (!((c3b) this.c).e) {
                    t31 Q2 = q0bVar2.j().Q(2131624012, 36, pf6.a0(null, null, 2131743519, "NO_BALANCE"));
                    Q2.u = true;
                    Q2.j();
                    return;
                }
                q0bVar2.b2.setLoading(false);
                q0bVar2.g1();
                return;
            case 20:
                ((q0b) this.b).j().g0((TLRPC.TL_error) this.c, false);
                return;
            case 21:
                zg7.s1(((q0b) this.b).a).X3((TLRPC.Updates) ((TLObject) this.c), false);
                return;
            case 22:
                q0b q0bVar3 = (q0b) this.b;
                b41.b0((bw1) this.c).L(2131624034, pf6.M0(2131744739, null), ol.T2(pf6.a0(null, null, 2131744737, uh3.s(q0bVar3.O1))), pf6.M0(2131744738, null), new bxa(q0bVar3, (byte) 10)).k(true);
                return;
            case 23:
                q0b q0bVar4 = (q0b) this.b;
                ((boolean[]) this.c)[0] = true;
                q0bVar4.b2.setLoading(false);
                q0bVar4.g1();
                return;
            case 24:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.c;
                z00.v(pf6.a0(null, null, 2131749399, tL_starGiftUnique.title + " #" + tL_starGiftUnique.num), ((q0b) this.b).j(), 2131624052, 36);
                return;
            case 25:
                ((q0b) this.b).o2((CharSequence) this.c);
                return;
            case 26:
                ((q0b) this.b).E1((TL_stars.TL_payments_uniqueStarGift) this.c);
                return;
            case 27:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                ((pd) this.b).dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tL_error != null && "STARGIFT_ALREADY_BURNED".equalsIgnoreCase(tL_error.text)) {
                        wt2.v(null, 2131743521, b41.b0(S), 2131624021, 36);
                        return;
                    } else {
                        wt2.v(null, 2131743522, b41.b0(S), 2131624012, 36);
                        return;
                    }
                }
                return;
            case 28:
                e1b e1bVar = (e1b) this.b;
                bw1 bw1Var2 = (bw1) this.c;
                gg0 gg0Var = e1bVar.b;
                if (gg0Var != null) {
                    try {
                        gg0Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    e1bVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                    gg0 gg0Var2 = e1bVar.b;
                    if (gg0Var2 instanceof ld2) {
                        messageObject = ((ld2) gg0Var2).getPrimaryMessageObject();
                        if (messageObject != null) {
                            TLRPC.Message message2 = messageObject.k;
                            if (message2 != null && (tL_messageReactions2 = message2.reactions) != null) {
                                arrayList = tL_messageReactions2.top_reactors;
                            }
                        } else {
                            return;
                        }
                    } else if ((gg0Var2 instanceof em1) && (messageObject = ((em1) gg0Var2).getMessageObject()) != null) {
                        TLRPC.Message message3 = messageObject.k;
                        if (message3 != null && (tL_messageReactions = message3.reactions) != null) {
                            arrayList = tL_messageReactions.top_reactors;
                        }
                    } else {
                        return;
                    }
                    ArrayList<TLRPC.MessageReactor> arrayList4 = arrayList;
                    a3b a3bVar = c3b.v(messageObject.K1, false).B;
                    if (a3bVar != null) {
                        a3bVar.b();
                    }
                    TLRPC.ChatFull chatFull = bw1Var2.s8;
                    Context context = e1bVar.getContext();
                    int currentAccount = bw1Var2.getCurrentAccount();
                    long a = bw1Var2.a();
                    if (chatFull != null && !chatFull.paid_reactions_available) {
                        z = false;
                    } else {
                        z = true;
                    }
                    t87 t87Var3 = messageObject;
                    w5b w5bVar = new w5b(context, currentAccount, a, bw1Var2, t87Var3, arrayList4, z, false, 0L, bw1Var2.getResourceProvider());
                    t87Var3.e1();
                    gg0 gg0Var3 = e1bVar.b;
                    w5bVar.L1 = bw1Var2;
                    w5bVar.M1 = gg0Var3;
                    w5bVar.show();
                    return;
                }
                return;
            default:
                TLObject tLObject2 = (TLObject) this.b;
                bn9 bn9Var = (bn9) this.c;
                if (tLObject2 instanceof TL_stars.StarGifts) {
                    bn9Var.a((TL_stars.StarGifts) tLObject2);
                    return;
                } else {
                    bn9Var.a(null);
                    return;
                }
        }
    }

    public kca(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
