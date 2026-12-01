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
public final class bca implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public bca(i2b i2bVar, boolean[] zArr, lhc lhcVar) {
        this.a = (byte) 29;
        this.c = zArr;
        this.b = lhcVar;
    }

    @Override
    public final void run() {
        byte b;
        String[] strArr;
        String str;
        String a0;
        TLRPC.Chat M0;
        a87 messageObject;
        TLRPC.TL_messageReactions tL_messageReactions;
        boolean z;
        TLRPC.TL_messageReactions tL_messageReactions2;
        long j = 0;
        ArrayList<TLRPC.MessageReactor> arrayList = null;
        switch (this.a) {
            case 0:
                eca ecaVar = ((cca) this.c).b;
                HashSet hashSet = ecaVar.c;
                hashSet.remove((String) this.b);
                nca ncaVar = ecaVar.q;
                ncaVar.getNotificationCenter().k(111, Long.valueOf(ecaVar.j));
                if (hashSet.isEmpty()) {
                    TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = new TLRPC.TL_messages_startHistoryImport();
                    tL_messages_startHistoryImport.peer = ecaVar.g;
                    tL_messages_startHistoryImport.import_id = ecaVar.k;
                    ncaVar.getConnectionsManager().sendRequest(tL_messages_startHistoryImport, new dca(ecaVar, tL_messages_startHistoryImport));
                    return;
                }
                return;
            case 1:
                ica icaVar = (ica) this.c;
                HashMap hashMap = icaVar.a;
                hashMap.remove((String) this.b);
                icaVar.o.getNotificationCenter().k(112, icaVar.e);
                if (hashMap.isEmpty()) {
                    icaVar.b();
                    return;
                }
                return;
            case 2:
                xca xcaVar = (xca) this.c;
                ov1 ov1Var = (ov1) this.b;
                if (ov1Var != null) {
                    ov1Var.presentFragment(new PremiumPreviewFragment(0, "select_sender"));
                    xcaVar.dismiss();
                    return;
                }
                return;
            case 3:
                ((WindowManager) this.b).removeView(((xca) this.c).B);
                return;
            case 4:
                gl.g((String) this.b);
                p31.b0((qga) this.c).k(false).j();
                return;
            case 5:
                ((qga) this.c).f0((TLRPC.TL_attachMenuBot) this.b);
                return;
            case 6:
                ija ijaVar = (ija) this.c;
                TLObject tLObject = (TLObject) this.b;
                if (tLObject != null) {
                    ijaVar.b2 = (TLRPC.TL_exportedMessageLink) tLObject;
                    ijaVar.Q0();
                    if (ijaVar.d2) {
                        ijaVar.A0();
                    }
                }
                ijaVar.c2 = false;
                return;
            case 7:
                zma zmaVar = (zma) this.c;
                aw8 aw8Var = (aw8) this.b;
                zmaVar.G = null;
                zmaVar.H = null;
                aw8Var.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(220L).setListener(new ya9(aw8Var, (byte) 14)).start();
                return;
            case 8:
                z1b z1bVar = (z1b) this.c;
                z1bVar.e = !z1bVar.e;
                ((Runnable[]) this.b)[0].run();
                z1bVar.k(true);
                return;
            case 9:
                xab xabVar = (xab) this.b;
                fla flaVar = ((eoa) this.c).c0;
                if (flaVar != null) {
                    int i = xabVar.a;
                    flaVar.b.e(i, flaVar.d.i(i));
                    return;
                }
                return;
            case 10:
                p31.b0(((qma) this.c).f.y1).Q(2131623990, 36, ve6.a0(null, null, 2131742386, ((TLRPC.Chat) this.b).title)).k(true);
                return;
            case 11:
                bna bnaVar = (bna) this.c;
                String str2 = (String) this.b;
                if (!bnaVar.w.w1[bnaVar.r].a.isEmpty() && ((b = bnaVar.r) == 1 || b == 4)) {
                    a87 a87Var = (a87) m00.g(1, bnaVar.w.w1[b].a);
                    int e1 = a87Var.e1();
                    long B0 = a87.B0(a87Var.k);
                    eoa eoaVar = bnaVar.w;
                    if (eoaVar.m1 == eoaVar.y1.getUserConfig().e()) {
                        j = a87Var.P1();
                    }
                    bnaVar.F(e1, B0, j, str2);
                } else if (bnaVar.r == 3) {
                    eoa eoaVar2 = bnaVar.w;
                    bnaVar.F(0, eoaVar2.m1, eoaVar2.G, str2);
                }
                byte b2 = bnaVar.r;
                if (b2 == 1 || b2 == 4) {
                    ArrayList arrayList2 = new ArrayList(bnaVar.w.w1[bnaVar.r].a);
                    bnaVar.s++;
                    Utilities.g.c(new os9(bnaVar, str2, arrayList2, (byte) 23));
                    return;
                }
                return;
            case 12:
                bna bnaVar2 = (bna) this.c;
                ArrayList arrayList3 = (ArrayList) this.b;
                eoa eoaVar3 = bnaVar2.w;
                boolean z2 = eoaVar3.Y0;
                zma[] zmaVarArr = eoaVar3.n0;
                if (z2) {
                    bnaVar2.s--;
                    int b3 = bnaVar2.b();
                    bnaVar2.d = arrayList3;
                    int b4 = bnaVar2.b();
                    if (bnaVar2.s == 0 || b4 != 0) {
                        eoaVar3.z1(false);
                    }
                    for (int i2 = 0; i2 < zmaVarArr.length; i2++) {
                        zma zmaVar2 = zmaVarArr[i2];
                        if (zmaVar2.F == bnaVar2.r) {
                            if (bnaVar2.s == 0 && b4 == 0) {
                                zmaVar2.w.d.setText(ve6.M0(2131747890, "NoResult"));
                                zmaVarArr[i2].w.f.setVisibility(8);
                                zmaVarArr[i2].w.e(false, true);
                            } else if (b3 == 0) {
                                eoaVar3.i(zmaVar2.h, 0, null);
                            }
                        }
                    }
                    bnaVar2.f();
                    return;
                }
                return;
            case 13:
                uta utaVar = (uta) this.c;
                tta ttaVar = (tta) this.b;
                View view = ttaVar.h0;
                View view2 = utaVar.fragmentView;
                if ((view2 instanceof ViewGroup) && view != null) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    oy4 oy4Var = new oy4(utaVar.getParentActivity(), view, utaVar.getResourceProvider(), new cla(utaVar, (byte) 4));
                    oy4Var.M = gl.M(220.0f);
                    oy4Var.n = gl.M(292.0f);
                    oy4Var.L = 0;
                    oy4Var.b0 = true;
                    int v0 = ctb.v0(ctb.G6, utaVar.getResourceProvider());
                    String j0 = DictationAsr.j0(ttaVar.h, ttaVar.a);
                    for (String str3 : ttaVar.g0) {
                        oy4Var.a(new k7(utaVar.getParentActivity(), io3.R(str3), null, v0, str3.equals(j0)), 44, new bca(ttaVar, str3, (byte) 14));
                    }
                    oy4Var.setFocusableInTouchMode(true);
                    oy4Var.setOnKeyListener(new qy1(oy4Var, (byte) 4));
                    viewGroup.addView(oy4Var, new FrameLayout.LayoutParams(-1, -1));
                    oy4Var.requestFocus();
                    oy4Var.g();
                    return;
                }
                return;
            case 14:
                tta ttaVar2 = (tta) this.c;
                DictationAsr.e0(ttaVar2.a, (String) this.b);
                ttaVar2.e();
                return;
            case 15:
                e eVar = (e) this.c;
                new qva(eVar.getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider(), (y0) this.b).show();
                return;
            case 16:
                mv5 mv5Var = (mv5) this.b;
                Runnable runnable = ((Runnable[]) this.c)[0];
                if (runnable != null) {
                    runnable.run();
                }
                mv5Var.a(0L);
                return;
            case 17:
                wza wzaVar = (wza) this.c;
                Long l = (Long) this.b;
                if (l.longValue() < 0 && (M0 = fg7.s1(wzaVar.a).M0(Long.valueOf(-l.longValue()))) != null) {
                    str = M0.title;
                } else {
                    str = "";
                }
                p31 j2 = wzaVar.j();
                if (TextUtils.isEmpty(str)) {
                    a0 = ve6.M0(2131749397, null);
                } else {
                    a0 = ve6.a0(null, null, 2131749398, str);
                }
                h31 Q = j2.Q(2131623990, 36, gl.T2(a0));
                Q.u = true;
                Q.j();
                return;
            case 18:
                wza wzaVar2 = (wza) this.c;
                if (!((i2b) this.b).e) {
                    h31 Q2 = wzaVar2.j().Q(2131624012, 36, ve6.a0(null, null, 2131743525, "NO_BALANCE"));
                    Q2.u = true;
                    Q2.j();
                    return;
                }
                wzaVar2.b2.setLoading(false);
                wzaVar2.g1();
                return;
            case 19:
                ((wza) this.c).j().g0((TLRPC.TL_error) this.b, false);
                return;
            case 20:
                fg7.s1(((wza) this.c).a).Y3((TLRPC.Updates) ((TLObject) this.b), false);
                return;
            case 21:
                wza wzaVar3 = (wza) this.c;
                p31.b0((ov1) this.b).L(2131624034, ve6.M0(2131744745, null), gl.T2(ve6.a0(null, null, 2131744743, bh3.s(wzaVar3.O1))), ve6.M0(2131744744, null), new hwa(wzaVar3, (byte) 10)).k(true);
                return;
            case 22:
                wza wzaVar4 = (wza) this.c;
                ((boolean[]) this.b)[0] = true;
                wzaVar4.b2.setLoading(false);
                wzaVar4.g1();
                return;
            case 23:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.b;
                m00.v(ve6.a0(null, null, 2131749399, tL_starGiftUnique.title + " #" + tL_starGiftUnique.num), ((wza) this.c).j(), 2131624052, 36);
                return;
            case 24:
                ((wza) this.c).o2((CharSequence) this.b);
                return;
            case 25:
                ((wza) this.c).E1((TL_stars.TL_payments_uniqueStarGift) this.b);
                return;
            case 26:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                ((hd) this.c).dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tL_error != null && "STARGIFT_ALREADY_BURNED".equalsIgnoreCase(tL_error.text)) {
                        et2.u(null, 2131743527, p31.b0(S), 2131624021, 36);
                        return;
                    } else {
                        et2.u(null, 2131743528, p31.b0(S), 2131624012, 36);
                        return;
                    }
                }
                return;
            case 27:
                k0b k0bVar = (k0b) this.c;
                ov1 ov1Var2 = (ov1) this.b;
                tf0 tf0Var = k0bVar.b;
                if (tf0Var != null) {
                    try {
                        tf0Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    k0bVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                    tf0 tf0Var2 = k0bVar.b;
                    if (tf0Var2 instanceof yc2) {
                        messageObject = ((yc2) tf0Var2).getPrimaryMessageObject();
                        if (messageObject != null) {
                            TLRPC.Message message = messageObject.k;
                            if (message != null && (tL_messageReactions2 = message.reactions) != null) {
                                arrayList = tL_messageReactions2.top_reactors;
                            }
                        } else {
                            return;
                        }
                    } else if ((tf0Var2 instanceof rl1) && (messageObject = ((rl1) tf0Var2).getMessageObject()) != null) {
                        TLRPC.Message message2 = messageObject.k;
                        if (message2 != null && (tL_messageReactions = message2.reactions) != null) {
                            arrayList = tL_messageReactions.top_reactors;
                        }
                    } else {
                        return;
                    }
                    ArrayList<TLRPC.MessageReactor> arrayList4 = arrayList;
                    g2b g2bVar = i2b.v(messageObject.K1, false).B;
                    if (g2bVar != null) {
                        g2bVar.b();
                    }
                    TLRPC.ChatFull chatFull = ov1Var2.s8;
                    Context context = k0bVar.getContext();
                    int currentAccount = ov1Var2.getCurrentAccount();
                    long a = ov1Var2.a();
                    if (chatFull != null && !chatFull.paid_reactions_available) {
                        z = false;
                    } else {
                        z = true;
                    }
                    a87 a87Var2 = messageObject;
                    c5b c5bVar = new c5b(context, currentAccount, a, ov1Var2, a87Var2, arrayList4, z, false, 0L, ov1Var2.getResourceProvider());
                    a87Var2.e1();
                    tf0 tf0Var3 = k0bVar.b;
                    c5bVar.L1 = ov1Var2;
                    c5bVar.M1 = tf0Var3;
                    c5bVar.show();
                    return;
                }
                return;
            case 28:
                TLObject tLObject2 = (TLObject) this.c;
                km9 km9Var = (km9) this.b;
                if (tLObject2 instanceof TL_stars.StarGifts) {
                    km9Var.a((TL_stars.StarGifts) tLObject2);
                    return;
                } else {
                    km9Var.a(null);
                    return;
                }
            default:
                boolean[] zArr = (boolean[]) this.c;
                lhc lhcVar = (lhc) this.b;
                if (!zArr[0]) {
                    lhcVar.a("cancelled", 0L);
                    zArr[0] = true;
                    return;
                }
                return;
        }
    }

    public bca(ija ijaVar, TLObject tLObject, Context context) {
        this.a = (byte) 6;
        this.c = ijaVar;
        this.b = tLObject;
    }

    public bca(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
