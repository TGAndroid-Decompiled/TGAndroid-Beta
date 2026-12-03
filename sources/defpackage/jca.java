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
public final class jca implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public jca(yja yjaVar, TLObject tLObject, Context context) {
        this.a = (byte) 7;
        this.b = yjaVar;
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
        s87 messageObject;
        TLRPC.TL_messageReactions tL_messageReactions;
        boolean z;
        TLRPC.TL_messageReactions tL_messageReactions2;
        long j = 0;
        ArrayList<TLRPC.MessageReactor> arrayList = null;
        switch (this.a) {
            case 0:
                cda cdaVar = (cda) this.b;
                s87 s87Var = (s87) this.c;
                if (s87Var != null && (message = s87Var.k) != null) {
                    message.reqId = 0;
                    if (message.send_state == 3) {
                        message.send_state = 0;
                        cdaVar.getNotificationCenter().k(50, Long.valueOf(s87.B0(s87Var.k)), ig4.t(s87Var));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                tca tcaVar = ((rca) this.b).b;
                HashSet hashSet = tcaVar.c;
                hashSet.remove((String) this.c);
                cda cdaVar2 = tcaVar.q;
                cdaVar2.getNotificationCenter().k(111, Long.valueOf(tcaVar.j));
                if (hashSet.isEmpty()) {
                    TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = new TLRPC.TL_messages_startHistoryImport();
                    tL_messages_startHistoryImport.peer = tcaVar.g;
                    tL_messages_startHistoryImport.import_id = tcaVar.k;
                    cdaVar2.getConnectionsManager().sendRequest(tL_messages_startHistoryImport, new sca(tcaVar, tL_messages_startHistoryImport));
                    return;
                }
                return;
            case 2:
                xca xcaVar = (xca) this.b;
                HashMap hashMap = xcaVar.a;
                hashMap.remove((String) this.c);
                xcaVar.o.getNotificationCenter().k(112, xcaVar.e);
                if (hashMap.isEmpty()) {
                    xcaVar.b();
                    return;
                }
                return;
            case 3:
                mda mdaVar = (mda) this.b;
                bw1 bw1Var = (bw1) this.c;
                if (bw1Var != null) {
                    bw1Var.presentFragment(new PremiumPreviewFragment(0, "select_sender"));
                    mdaVar.dismiss();
                    return;
                }
                return;
            case 4:
                ((WindowManager) this.c).removeView(((mda) this.b).B);
                return;
            case 5:
                ol.g((String) this.c);
                b41.b0((fha) this.b).k(false).j();
                return;
            case 6:
                ((fha) this.b).g0((TLRPC.TL_attachMenuBot) this.c);
                return;
            case 7:
                yja yjaVar = (yja) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    yjaVar.b2 = (TLRPC.TL_exportedMessageLink) tLObject;
                    yjaVar.Q0();
                    if (yjaVar.d2) {
                        yjaVar.A0();
                    }
                }
                yjaVar.c2 = false;
                return;
            case 8:
                nna nnaVar = (nna) this.b;
                rw8 rw8Var = (rw8) this.c;
                nnaVar.G = null;
                nnaVar.H = null;
                rw8Var.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(220L).setListener(new qb9(rw8Var, (byte) 14)).start();
                return;
            case 9:
                s2b s2bVar = (s2b) this.b;
                s2bVar.e = !s2bVar.e;
                ((Runnable[]) this.c)[0].run();
                s2bVar.k(true);
                return;
            case 10:
                qbb qbbVar = (qbb) this.c;
                tla tlaVar = ((toa) this.b).c0;
                if (tlaVar != null) {
                    int i = qbbVar.a;
                    tlaVar.b.e(i, tlaVar.d.i(i));
                    return;
                }
                return;
            case 11:
                b41.b0(((ena) this.b).f.y1).Q(2131623990, 36, of6.a0(null, null, 2131742380, ((TLRPC.Chat) this.c).title)).k(true);
                return;
            case 12:
                pna pnaVar = (pna) this.b;
                String str2 = (String) this.c;
                if (!pnaVar.w.w1[pnaVar.r].a.isEmpty() && ((b = pnaVar.r) == 1 || b == 4)) {
                    s87 s87Var2 = (s87) z00.g(1, pnaVar.w.w1[b].a);
                    int e1 = s87Var2.e1();
                    long B0 = s87.B0(s87Var2.k);
                    toa toaVar = pnaVar.w;
                    if (toaVar.m1 == toaVar.y1.getUserConfig().e()) {
                        j = s87Var2.P1();
                    }
                    pnaVar.F(e1, B0, j, str2);
                } else if (pnaVar.r == 3) {
                    toa toaVar2 = pnaVar.w;
                    pnaVar.F(0, toaVar2.m1, toaVar2.G, str2);
                }
                byte b2 = pnaVar.r;
                if (b2 == 1 || b2 == 4) {
                    ArrayList arrayList2 = new ArrayList(pnaVar.w.w1[pnaVar.r].a);
                    pnaVar.s++;
                    Utilities.g.c(new hs9(pnaVar, str2, arrayList2, (byte) 24));
                    return;
                }
                return;
            case 13:
                pna pnaVar2 = (pna) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                toa toaVar3 = pnaVar2.w;
                boolean z2 = toaVar3.Y0;
                nna[] nnaVarArr = toaVar3.n0;
                if (z2) {
                    pnaVar2.s--;
                    int b3 = pnaVar2.b();
                    pnaVar2.d = arrayList3;
                    int b4 = pnaVar2.b();
                    if (pnaVar2.s == 0 || b4 != 0) {
                        toaVar3.z1(false);
                    }
                    for (int i2 = 0; i2 < nnaVarArr.length; i2++) {
                        nna nnaVar2 = nnaVarArr[i2];
                        if (nnaVar2.F == pnaVar2.r) {
                            if (pnaVar2.s == 0 && b4 == 0) {
                                nnaVar2.w.d.setText(of6.M0(2131747885, "NoResult"));
                                nnaVarArr[i2].w.f.setVisibility(8);
                                nnaVarArr[i2].w.e(false, true);
                            } else if (b3 == 0) {
                                toaVar3.i(nnaVar2.h, 0, null);
                            }
                        }
                    }
                    pnaVar2.f();
                    return;
                }
                return;
            case 14:
                mua muaVar = (mua) this.b;
                DictationAsr.k0(muaVar.a, (String) this.c);
                muaVar.e();
                return;
            case 15:
                nua nuaVar = (nua) this.b;
                mua muaVar2 = (mua) this.c;
                View view = muaVar2.k0;
                View view2 = nuaVar.fragmentView;
                if ((view2 instanceof ViewGroup) && view != null) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    hz4 hz4Var = new hz4(nuaVar.getParentActivity(), view, nuaVar.getResourceProvider(), new woa(nuaVar, (byte) 3));
                    hz4Var.M = ol.M(220.0f);
                    hz4Var.n = ol.M(292.0f);
                    hz4Var.L = 0;
                    hz4Var.b0 = true;
                    int v0 = wtb.v0(wtb.G6, nuaVar.getResourceProvider());
                    String q0 = DictationAsr.q0(muaVar2.h, muaVar2.a);
                    for (String str3 : muaVar2.j0) {
                        hz4Var.a(new k7(nuaVar.getParentActivity(), cp3.R(str3), null, v0, str3.equals(q0)), 44, new jca(muaVar2, str3, (byte) 14));
                    }
                    hz4Var.setFocusableInTouchMode(true);
                    hz4Var.setOnKeyListener(new dz1(hz4Var, (byte) 4));
                    viewGroup.addView(hz4Var, new FrameLayout.LayoutParams(-1, -1));
                    hz4Var.requestFocus();
                    hz4Var.g();
                    return;
                }
                return;
            case 16:
                e eVar = (e) this.b;
                new jwa(eVar.getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider(), (y0) this.c).show();
                return;
            case 17:
                fw5 fw5Var = (fw5) this.c;
                Runnable runnable = ((Runnable[]) this.b)[0];
                if (runnable != null) {
                    runnable.run();
                }
                fw5Var.a(0L);
                return;
            case 18:
                p0b p0bVar = (p0b) this.b;
                Long l = (Long) this.c;
                if (l.longValue() < 0 && (M0 = yg7.s1(p0bVar.a).M0(Long.valueOf(-l.longValue()))) != null) {
                    str = M0.title;
                } else {
                    str = "";
                }
                b41 j2 = p0bVar.j();
                if (TextUtils.isEmpty(str)) {
                    a0 = of6.M0(2131749397, null);
                } else {
                    a0 = of6.a0(null, null, 2131749398, str);
                }
                t31 Q = j2.Q(2131623990, 36, ol.T2(a0));
                Q.u = true;
                Q.j();
                return;
            case 19:
                p0b p0bVar2 = (p0b) this.b;
                if (!((b3b) this.c).e) {
                    t31 Q2 = p0bVar2.j().Q(2131624012, 36, of6.a0(null, null, 2131743519, "NO_BALANCE"));
                    Q2.u = true;
                    Q2.j();
                    return;
                }
                p0bVar2.b2.setLoading(false);
                p0bVar2.g1();
                return;
            case 20:
                ((p0b) this.b).j().g0((TLRPC.TL_error) this.c, false);
                return;
            case 21:
                yg7.s1(((p0b) this.b).a).X3((TLRPC.Updates) ((TLObject) this.c), false);
                return;
            case 22:
                p0b p0bVar3 = (p0b) this.b;
                b41.b0((bw1) this.c).L(2131624034, of6.M0(2131744739, null), ol.T2(of6.a0(null, null, 2131744737, uh3.s(p0bVar3.O1))), of6.M0(2131744738, null), new axa(p0bVar3, (byte) 10)).k(true);
                return;
            case 23:
                p0b p0bVar4 = (p0b) this.b;
                ((boolean[]) this.c)[0] = true;
                p0bVar4.b2.setLoading(false);
                p0bVar4.g1();
                return;
            case 24:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.c;
                z00.v(of6.a0(null, null, 2131749399, tL_starGiftUnique.title + " #" + tL_starGiftUnique.num), ((p0b) this.b).j(), 2131624052, 36);
                return;
            case 25:
                ((p0b) this.b).o2((CharSequence) this.c);
                return;
            case 26:
                ((p0b) this.b).E1((TL_stars.TL_payments_uniqueStarGift) this.c);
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
                d1b d1bVar = (d1b) this.b;
                bw1 bw1Var2 = (bw1) this.c;
                gg0 gg0Var = d1bVar.b;
                if (gg0Var != null) {
                    try {
                        gg0Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    d1bVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                    gg0 gg0Var2 = d1bVar.b;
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
                    z2b z2bVar = b3b.v(messageObject.K1, false).B;
                    if (z2bVar != null) {
                        z2bVar.b();
                    }
                    TLRPC.ChatFull chatFull = bw1Var2.s8;
                    Context context = d1bVar.getContext();
                    int currentAccount = bw1Var2.getCurrentAccount();
                    long a = bw1Var2.a();
                    if (chatFull != null && !chatFull.paid_reactions_available) {
                        z = false;
                    } else {
                        z = true;
                    }
                    s87 s87Var3 = messageObject;
                    v5b v5bVar = new v5b(context, currentAccount, a, bw1Var2, s87Var3, arrayList4, z, false, 0L, bw1Var2.getResourceProvider());
                    s87Var3.e1();
                    gg0 gg0Var3 = d1bVar.b;
                    v5bVar.L1 = bw1Var2;
                    v5bVar.M1 = gg0Var3;
                    v5bVar.show();
                    return;
                }
                return;
            default:
                TLObject tLObject2 = (TLObject) this.b;
                an9 an9Var = (an9) this.c;
                if (tLObject2 instanceof TL_stars.StarGifts) {
                    an9Var.a((TL_stars.StarGifts) tLObject2);
                    return;
                } else {
                    an9Var.a(null);
                    return;
                }
        }
    }

    public jca(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
