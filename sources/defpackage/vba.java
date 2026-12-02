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
public final class vba implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public vba(jja jjaVar, TLObject tLObject, Context context) {
        this.a = (byte) 7;
        this.b = jjaVar;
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
        z77 messageObject;
        TLRPC.TL_messageReactions tL_messageReactions;
        boolean z;
        TLRPC.TL_messageReactions tL_messageReactions2;
        long j = 0;
        ArrayList<TLRPC.MessageReactor> arrayList = null;
        switch (this.a) {
            case 0:
                oca ocaVar = (oca) this.b;
                z77 z77Var = (z77) this.c;
                if (z77Var != null && (message = z77Var.k) != null) {
                    message.reqId = 0;
                    if (message.send_state == 3) {
                        message.send_state = 0;
                        ocaVar.getNotificationCenter().k(50, Long.valueOf(z77.B0(z77Var.k)), nf4.u(z77Var));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                fca fcaVar = ((dca) this.b).b;
                HashSet hashSet = fcaVar.c;
                hashSet.remove((String) this.c);
                oca ocaVar2 = fcaVar.q;
                ocaVar2.getNotificationCenter().k(111, Long.valueOf(fcaVar.j));
                if (hashSet.isEmpty()) {
                    TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = new TLRPC.TL_messages_startHistoryImport();
                    tL_messages_startHistoryImport.peer = fcaVar.g;
                    tL_messages_startHistoryImport.import_id = fcaVar.k;
                    ocaVar2.getConnectionsManager().sendRequest(tL_messages_startHistoryImport, new eca(fcaVar, tL_messages_startHistoryImport));
                    return;
                }
                return;
            case 2:
                jca jcaVar = (jca) this.b;
                HashMap hashMap = jcaVar.a;
                hashMap.remove((String) this.c);
                jcaVar.o.getNotificationCenter().k(112, jcaVar.e);
                if (hashMap.isEmpty()) {
                    jcaVar.b();
                    return;
                }
                return;
            case 3:
                yca ycaVar = (yca) this.b;
                ov1 ov1Var = (ov1) this.c;
                if (ov1Var != null) {
                    ov1Var.presentFragment(new PremiumPreviewFragment(0, "select_sender"));
                    ycaVar.dismiss();
                    return;
                }
                return;
            case 4:
                ((WindowManager) this.c).removeView(((yca) this.b).B);
                return;
            case 5:
                gl.g((String) this.c);
                p31.b0((rga) this.b).k(false).j();
                return;
            case 6:
                ((rga) this.b).g0((TLRPC.TL_attachMenuBot) this.c);
                return;
            case 7:
                jja jjaVar = (jja) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    jjaVar.b2 = (TLRPC.TL_exportedMessageLink) tLObject;
                    jjaVar.Q0();
                    if (jjaVar.d2) {
                        jjaVar.A0();
                    }
                }
                jjaVar.c2 = false;
                return;
            case 8:
                zma zmaVar = (zma) this.b;
                bw8 bw8Var = (bw8) this.c;
                zmaVar.G = null;
                zmaVar.H = null;
                bw8Var.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(220L).setListener(new za9(bw8Var, (byte) 14)).start();
                return;
            case 9:
                a2b a2bVar = (a2b) this.b;
                a2bVar.e = !a2bVar.e;
                ((Runnable[]) this.c)[0].run();
                a2bVar.k(true);
                return;
            case 10:
                yab yabVar = (yab) this.c;
                fla flaVar = ((foa) this.b).c0;
                if (flaVar != null) {
                    int i = yabVar.a;
                    flaVar.b.e(i, flaVar.d.i(i));
                    return;
                }
                return;
            case 11:
                p31.b0(((qma) this.b).f.y1).Q(2131623990, 36, ue6.a0(null, null, 2131742381, ((TLRPC.Chat) this.c).title)).k(true);
                return;
            case 12:
                bna bnaVar = (bna) this.b;
                String str2 = (String) this.c;
                if (!bnaVar.w.w1[bnaVar.r].a.isEmpty() && ((b = bnaVar.r) == 1 || b == 4)) {
                    z77 z77Var2 = (z77) m00.g(1, bnaVar.w.w1[b].a);
                    int e1 = z77Var2.e1();
                    long B0 = z77.B0(z77Var2.k);
                    foa foaVar = bnaVar.w;
                    if (foaVar.m1 == foaVar.y1.getUserConfig().e()) {
                        j = z77Var2.P1();
                    }
                    bnaVar.F(e1, B0, j, str2);
                } else if (bnaVar.r == 3) {
                    foa foaVar2 = bnaVar.w;
                    bnaVar.F(0, foaVar2.m1, foaVar2.G, str2);
                }
                byte b2 = bnaVar.r;
                if (b2 == 1 || b2 == 4) {
                    ArrayList arrayList2 = new ArrayList(bnaVar.w.w1[bnaVar.r].a);
                    bnaVar.s++;
                    Utilities.g.c(new sr9(bnaVar, str2, arrayList2, (byte) 24));
                    return;
                }
                return;
            case 13:
                bna bnaVar2 = (bna) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                foa foaVar3 = bnaVar2.w;
                boolean z2 = foaVar3.Y0;
                zma[] zmaVarArr = foaVar3.n0;
                if (z2) {
                    bnaVar2.s--;
                    int b3 = bnaVar2.b();
                    bnaVar2.d = arrayList3;
                    int b4 = bnaVar2.b();
                    if (bnaVar2.s == 0 || b4 != 0) {
                        foaVar3.z1(false);
                    }
                    for (int i2 = 0; i2 < zmaVarArr.length; i2++) {
                        zma zmaVar2 = zmaVarArr[i2];
                        if (zmaVar2.F == bnaVar2.r) {
                            if (bnaVar2.s == 0 && b4 == 0) {
                                zmaVar2.w.d.setText(ue6.M0(2131747885, "NoResult"));
                                zmaVarArr[i2].w.f.setVisibility(8);
                                zmaVarArr[i2].w.e(false, true);
                            } else if (b3 == 0) {
                                foaVar3.i(zmaVar2.h, 0, null);
                            }
                        }
                    }
                    bnaVar2.f();
                    return;
                }
                return;
            case 14:
                vta vtaVar = (vta) this.b;
                uta utaVar = (uta) this.c;
                View view = utaVar.h0;
                View view2 = vtaVar.fragmentView;
                if ((view2 instanceof ViewGroup) && view != null) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    ny4 ny4Var = new ny4(vtaVar.getParentActivity(), view, vtaVar.getResourceProvider(), new ioa(vtaVar, (byte) 3));
                    ny4Var.M = gl.M(220.0f);
                    ny4Var.n = gl.M(292.0f);
                    ny4Var.L = 0;
                    ny4Var.b0 = true;
                    int v0 = etb.v0(etb.G6, vtaVar.getResourceProvider());
                    String j0 = DictationAsr.j0(utaVar.h, utaVar.a);
                    for (String str3 : utaVar.g0) {
                        ny4Var.a(new k7(vtaVar.getParentActivity(), ho3.R(str3), null, v0, str3.equals(j0)), 44, new vba(utaVar, str3, (byte) 15));
                    }
                    ny4Var.setFocusableInTouchMode(true);
                    ny4Var.setOnKeyListener(new qy1(ny4Var, (byte) 4));
                    viewGroup.addView(ny4Var, new FrameLayout.LayoutParams(-1, -1));
                    ny4Var.requestFocus();
                    ny4Var.g();
                    return;
                }
                return;
            case 15:
                uta utaVar2 = (uta) this.b;
                DictationAsr.e0(utaVar2.a, (String) this.c);
                utaVar2.e();
                return;
            case 16:
                e eVar = (e) this.b;
                new rva(eVar.getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider(), (y0) this.c).show();
                return;
            case 17:
                lv5 lv5Var = (lv5) this.c;
                Runnable runnable = ((Runnable[]) this.b)[0];
                if (runnable != null) {
                    runnable.run();
                }
                lv5Var.a(0L);
                return;
            case 18:
                xza xzaVar = (xza) this.b;
                Long l = (Long) this.c;
                if (l.longValue() < 0 && (M0 = fg7.s1(xzaVar.a).M0(Long.valueOf(-l.longValue()))) != null) {
                    str = M0.title;
                } else {
                    str = "";
                }
                p31 j2 = xzaVar.j();
                if (TextUtils.isEmpty(str)) {
                    a0 = ue6.M0(2131749397, null);
                } else {
                    a0 = ue6.a0(null, null, 2131749398, str);
                }
                h31 Q = j2.Q(2131623990, 36, gl.T2(a0));
                Q.u = true;
                Q.j();
                return;
            case 19:
                xza xzaVar2 = (xza) this.b;
                if (!((j2b) this.c).e) {
                    h31 Q2 = xzaVar2.j().Q(2131624012, 36, ue6.a0(null, null, 2131743520, "NO_BALANCE"));
                    Q2.u = true;
                    Q2.j();
                    return;
                }
                xzaVar2.b2.setLoading(false);
                xzaVar2.g1();
                return;
            case 20:
                ((xza) this.b).j().g0((TLRPC.TL_error) this.c, false);
                return;
            case 21:
                fg7.s1(((xza) this.b).a).Y3((TLRPC.Updates) ((TLObject) this.c), false);
                return;
            case 22:
                xza xzaVar3 = (xza) this.b;
                p31.b0((ov1) this.c).L(2131624034, ue6.M0(2131744740, null), gl.T2(ue6.a0(null, null, 2131744738, bh3.s(xzaVar3.O1))), ue6.M0(2131744739, null), new iwa(xzaVar3, (byte) 10)).k(true);
                return;
            case 23:
                xza xzaVar4 = (xza) this.b;
                ((boolean[]) this.c)[0] = true;
                xzaVar4.b2.setLoading(false);
                xzaVar4.g1();
                return;
            case 24:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.c;
                m00.v(ue6.a0(null, null, 2131749399, tL_starGiftUnique.title + " #" + tL_starGiftUnique.num), ((xza) this.b).j(), 2131624052, 36);
                return;
            case 25:
                ((xza) this.b).o2((CharSequence) this.c);
                return;
            case 26:
                ((xza) this.b).E1((TL_stars.TL_payments_uniqueStarGift) this.c);
                return;
            case 27:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                ((hd) this.b).dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tL_error != null && "STARGIFT_ALREADY_BURNED".equalsIgnoreCase(tL_error.text)) {
                        et2.u(null, 2131743522, p31.b0(S), 2131624021, 36);
                        return;
                    } else {
                        et2.u(null, 2131743523, p31.b0(S), 2131624012, 36);
                        return;
                    }
                }
                return;
            case 28:
                l0b l0bVar = (l0b) this.b;
                ov1 ov1Var2 = (ov1) this.c;
                tf0 tf0Var = l0bVar.b;
                if (tf0Var != null) {
                    try {
                        tf0Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    l0bVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                    tf0 tf0Var2 = l0bVar.b;
                    if (tf0Var2 instanceof yc2) {
                        messageObject = ((yc2) tf0Var2).getPrimaryMessageObject();
                        if (messageObject != null) {
                            TLRPC.Message message2 = messageObject.k;
                            if (message2 != null && (tL_messageReactions2 = message2.reactions) != null) {
                                arrayList = tL_messageReactions2.top_reactors;
                            }
                        } else {
                            return;
                        }
                    } else if ((tf0Var2 instanceof rl1) && (messageObject = ((rl1) tf0Var2).getMessageObject()) != null) {
                        TLRPC.Message message3 = messageObject.k;
                        if (message3 != null && (tL_messageReactions = message3.reactions) != null) {
                            arrayList = tL_messageReactions.top_reactors;
                        }
                    } else {
                        return;
                    }
                    ArrayList<TLRPC.MessageReactor> arrayList4 = arrayList;
                    h2b h2bVar = j2b.v(messageObject.K1, false).B;
                    if (h2bVar != null) {
                        h2bVar.b();
                    }
                    TLRPC.ChatFull chatFull = ov1Var2.s8;
                    Context context = l0bVar.getContext();
                    int currentAccount = ov1Var2.getCurrentAccount();
                    long a = ov1Var2.a();
                    if (chatFull != null && !chatFull.paid_reactions_available) {
                        z = false;
                    } else {
                        z = true;
                    }
                    z77 z77Var3 = messageObject;
                    d5b d5bVar = new d5b(context, currentAccount, a, ov1Var2, z77Var3, arrayList4, z, false, 0L, ov1Var2.getResourceProvider());
                    z77Var3.e1();
                    tf0 tf0Var3 = l0bVar.b;
                    d5bVar.L1 = ov1Var2;
                    d5bVar.M1 = tf0Var3;
                    d5bVar.show();
                    return;
                }
                return;
            default:
                TLObject tLObject2 = (TLObject) this.b;
                lm9 lm9Var = (lm9) this.c;
                if (tLObject2 instanceof TL_stars.StarGifts) {
                    lm9Var.a((TL_stars.StarGifts) tLObject2);
                    return;
                } else {
                    lm9Var.a(null);
                    return;
                }
        }
    }

    public vba(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
