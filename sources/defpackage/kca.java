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
        u87 messageObject;
        TLRPC.TL_messageReactions tL_messageReactions;
        boolean z;
        TLRPC.TL_messageReactions tL_messageReactions2;
        long j = 0;
        ArrayList<TLRPC.MessageReactor> arrayList = null;
        switch (this.a) {
            case 0:
                dda ddaVar = (dda) this.b;
                u87 u87Var = (u87) this.c;
                if (u87Var != null && (message = u87Var.k) != null) {
                    message.reqId = 0;
                    if (message.send_state == 3) {
                        message.send_state = 0;
                        ddaVar.getNotificationCenter().k(50, Long.valueOf(u87.B0(u87Var.k)), en4.t(u87Var));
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
                cw1 cw1Var = (cw1) this.c;
                if (cw1Var != null) {
                    cw1Var.presentFragment(new PremiumPreviewFragment(0, "select_sender"));
                    ndaVar.dismiss();
                    return;
                }
                return;
            case 4:
                ((WindowManager) this.c).removeView(((nda) this.b).B);
                return;
            case 5:
                pl.g((String) this.c);
                c41.b0((gha) this.b).k(false).j();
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
                pna pnaVar = (pna) this.b;
                sw8 sw8Var = (sw8) this.c;
                pnaVar.G = null;
                pnaVar.H = null;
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
                vla vlaVar = ((uoa) this.b).c0;
                if (vlaVar != null) {
                    int i = rbbVar.a;
                    vlaVar.b.e(i, vlaVar.d.i(i));
                    return;
                }
                return;
            case 11:
                c41.b0(((gna) this.b).f.y1).Q(2131623990, 36, qf6.a0(null, null, 2131742378, ((TLRPC.Chat) this.c).title)).k(true);
                return;
            case 12:
                qna qnaVar = (qna) this.b;
                String str2 = (String) this.c;
                if (!qnaVar.w.w1[qnaVar.r].a.isEmpty() && ((b = qnaVar.r) == 1 || b == 4)) {
                    u87 u87Var2 = (u87) a10.g(1, qnaVar.w.w1[b].a);
                    int f1 = u87Var2.f1();
                    long B0 = u87.B0(u87Var2.k);
                    uoa uoaVar = qnaVar.w;
                    if (uoaVar.m1 == uoaVar.y1.getUserConfig().e()) {
                        j = u87Var2.Q1();
                    }
                    qnaVar.F(f1, B0, j, str2);
                } else if (qnaVar.r == 3) {
                    uoa uoaVar2 = qnaVar.w;
                    qnaVar.F(0, uoaVar2.m1, uoaVar2.G, str2);
                }
                byte b2 = qnaVar.r;
                if (b2 == 1 || b2 == 4) {
                    ArrayList arrayList2 = new ArrayList(qnaVar.w.w1[qnaVar.r].a);
                    qnaVar.s++;
                    Utilities.g.b(new is9(qnaVar, str2, arrayList2, (byte) 24));
                    return;
                }
                return;
            case 13:
                qna qnaVar2 = (qna) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                uoa uoaVar3 = qnaVar2.w;
                boolean z2 = uoaVar3.Y0;
                pna[] pnaVarArr = uoaVar3.n0;
                if (z2) {
                    qnaVar2.s--;
                    int b3 = qnaVar2.b();
                    qnaVar2.d = arrayList3;
                    int b4 = qnaVar2.b();
                    if (qnaVar2.s == 0 || b4 != 0) {
                        uoaVar3.E1(false);
                    }
                    for (int i2 = 0; i2 < pnaVarArr.length; i2++) {
                        pna pnaVar2 = pnaVarArr[i2];
                        if (pnaVar2.F == qnaVar2.r) {
                            if (qnaVar2.s == 0 && b4 == 0) {
                                pnaVar2.w.d.setText(qf6.M0(2131747885, "NoResult"));
                                pnaVarArr[i2].w.f.setVisibility(8);
                                pnaVarArr[i2].w.e(false, true);
                            } else if (b3 == 0) {
                                uoaVar3.j(pnaVar2.h, 0, null);
                            }
                        }
                    }
                    qnaVar2.f();
                    return;
                }
                return;
            case 14:
                nua nuaVar = (nua) this.b;
                DictationAsr.l0(nuaVar.a, (String) this.c);
                nuaVar.e();
                return;
            case 15:
                oua ouaVar = (oua) this.b;
                nua nuaVar2 = (nua) this.c;
                View view = nuaVar2.k0;
                View view2 = ouaVar.fragmentView;
                if ((view2 instanceof ViewGroup) && view != null) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    jz4 jz4Var = new jz4(ouaVar.getParentActivity(), view, ouaVar.getResourceProvider(), new xoa(ouaVar, (byte) 3));
                    jz4Var.M = pl.M(220.0f);
                    jz4Var.n = pl.M(292.0f);
                    jz4Var.L = 0;
                    jz4Var.b0 = true;
                    int v0 = wtb.v0(wtb.G6, ouaVar.getResourceProvider());
                    String r0 = DictationAsr.r0(nuaVar2.h, nuaVar2.a);
                    for (String str3 : nuaVar2.j0) {
                        jz4Var.a(new k7(ouaVar.getParentActivity(), dp3.R(str3), null, v0, str3.equals(r0)), 44, new kca(nuaVar2, str3, (byte) 14));
                    }
                    jz4Var.setFocusableInTouchMode(true);
                    jz4Var.setOnKeyListener(new ez1(jz4Var, (byte) 4));
                    viewGroup.addView(jz4Var, new FrameLayout.LayoutParams(-1, -1));
                    jz4Var.requestFocus();
                    jz4Var.g();
                    return;
                }
                return;
            case 16:
                e eVar = (e) this.b;
                new kwa(eVar.getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider(), (y0) this.c).show();
                return;
            case 17:
                hw5 hw5Var = (hw5) this.c;
                Runnable runnable = ((Runnable[]) this.b)[0];
                if (runnable != null) {
                    runnable.run();
                }
                hw5Var.a(0L);
                return;
            case 18:
                q0b q0bVar = (q0b) this.b;
                Long l = (Long) this.c;
                if (l.longValue() < 0 && (M0 = ah7.s1(q0bVar.a).M0(Long.valueOf(-l.longValue()))) != null) {
                    str = M0.title;
                } else {
                    str = "";
                }
                c41 j2 = q0bVar.j();
                if (TextUtils.isEmpty(str)) {
                    a0 = qf6.M0(2131749397, null);
                } else {
                    a0 = qf6.a0(null, null, 2131749398, str);
                }
                u31 Q = j2.Q(2131623990, 36, pl.U2(a0));
                Q.u = true;
                Q.j();
                return;
            case 19:
                q0b q0bVar2 = (q0b) this.b;
                if (!((c3b) this.c).e) {
                    u31 Q2 = q0bVar2.j().Q(2131624012, 36, qf6.a0(null, null, 2131743517, "NO_BALANCE"));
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
                ah7.s1(((q0b) this.b).a).Z3((TLRPC.Updates) ((TLObject) this.c), false);
                return;
            case 22:
                q0b q0bVar3 = (q0b) this.b;
                c41.b0((cw1) this.c).L(2131624034, qf6.M0(2131744737, null), pl.U2(qf6.a0(null, null, 2131744735, vh3.s(q0bVar3.O1))), qf6.M0(2131744736, null), new bxa(q0bVar3, (byte) 10)).k(true);
                return;
            case 23:
                q0b q0bVar4 = (q0b) this.b;
                ((boolean[]) this.c)[0] = true;
                q0bVar4.b2.setLoading(false);
                q0bVar4.g1();
                return;
            case 24:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.c;
                a10.v(qf6.a0(null, null, 2131749399, tL_starGiftUnique.title + " #" + tL_starGiftUnique.num), ((q0b) this.b).j(), 2131624052, 36);
                return;
            case 25:
                ((q0b) this.b).o2((CharSequence) this.c);
                return;
            case 26:
                ((q0b) this.b).E1((TL_stars.TL_payments_uniqueStarGift) this.c);
                return;
            case 27:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                ((qd) this.b).dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tL_error != null && "STARGIFT_ALREADY_BURNED".equalsIgnoreCase(tL_error.text)) {
                        zt2.v(null, 2131743519, c41.b0(S), 2131624021, 36);
                        return;
                    } else {
                        zt2.v(null, 2131743520, c41.b0(S), 2131624012, 36);
                        return;
                    }
                }
                return;
            case 28:
                e1b e1bVar = (e1b) this.b;
                cw1 cw1Var2 = (cw1) this.c;
                hg0 hg0Var = e1bVar.b;
                if (hg0Var != null) {
                    try {
                        hg0Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    e1bVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                    hg0 hg0Var2 = e1bVar.b;
                    if (hg0Var2 instanceof md2) {
                        messageObject = ((md2) hg0Var2).getPrimaryMessageObject();
                        if (messageObject != null) {
                            TLRPC.Message message2 = messageObject.k;
                            if (message2 != null && (tL_messageReactions2 = message2.reactions) != null) {
                                arrayList = tL_messageReactions2.top_reactors;
                            }
                        } else {
                            return;
                        }
                    } else if ((hg0Var2 instanceof fm1) && (messageObject = ((fm1) hg0Var2).getMessageObject()) != null) {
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
                    TLRPC.ChatFull chatFull = cw1Var2.s8;
                    Context context = e1bVar.getContext();
                    int currentAccount = cw1Var2.getCurrentAccount();
                    long a = cw1Var2.a();
                    if (chatFull != null && !chatFull.paid_reactions_available) {
                        z = false;
                    } else {
                        z = true;
                    }
                    u87 u87Var3 = messageObject;
                    w5b w5bVar = new w5b(context, currentAccount, a, cw1Var2, u87Var3, arrayList4, z, false, 0L, cw1Var2.getResourceProvider());
                    u87Var3.f1();
                    hg0 hg0Var3 = e1bVar.b;
                    w5bVar.L1 = cw1Var2;
                    w5bVar.M1 = hg0Var3;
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
