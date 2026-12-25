package defpackage;

import android.graphics.SurfaceTexture;
import android.text.SpannableStringBuilder;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_messages_toggleDialogFilterTags;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class jn4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public jn4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        n65 n65Var;
        TL_stars.StarsTransaction starsTransaction;
        TL_stars.StarsAmount starsAmount;
        byte b = this.a;
        SurfaceTexture surfaceTexture = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                eo4 eo4Var = (eo4) obj2;
                bn4 bn4Var = new bn4(eo4Var.r, ((wn4) obj).m);
                bn4Var.y = new fn4(eo4Var, (byte) 1);
                bn4Var.x = new fn4(eo4Var, (byte) 2);
                eo4Var.presentFragment(bn4Var);
                return;
            case 1:
                eo4 eo4Var2 = (eo4) obj2;
                eo4Var2.h = false;
                eo4Var2.s = false;
                eo4Var2.r.g = eo4Var2.H;
                eo4Var2.s0(true);
                eo4Var2.getNotificationCenter().k(186, new Object[0]);
                ((Runnable) obj).run();
                return;
            case 2:
                eo4 eo4Var3 = (eo4) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList = eo4Var3.P;
                eo4Var3.R = false;
                if (tLObject instanceof TL_chatlists.TL_chatlists_exportedInvites) {
                    TL_chatlists.TL_chatlists_exportedInvites tL_chatlists_exportedInvites = (TL_chatlists.TL_chatlists_exportedInvites) tLObject;
                    eo4Var3.getMessagesController().i4(tL_chatlists_exportedInvites.chats, false);
                    eo4Var3.getMessagesController().p4(tL_chatlists_exportedInvites.users, false);
                    arrayList.clear();
                    arrayList.addAll(tL_chatlists_exportedInvites.invites);
                    eo4Var3.K0();
                }
                eo4Var3.Q = 0;
                return;
            case 3:
                eo4 eo4Var4 = (eo4) obj2;
                ef efVar = (ef) obj;
                ip7 ip7Var = eo4Var4.r;
                if (efVar != null) {
                    try {
                        efVar.dismiss();
                    } catch (Exception e) {
                        rk4.g(e, true);
                    }
                }
                eo4Var4.getMessagesController().y4(ip7Var);
                qs7 messagesStorage = eo4Var4.getMessagesStorage();
                messagesStorage.a.b(new wq7(messagesStorage, ip7Var, (byte) 7));
                eo4Var4.finishFragment();
                return;
            case 4:
                eo4 eo4Var5 = (eo4) obj2;
                eo4Var5.getClass();
                eo4Var5.A0(((TL_chatlists.TL_chatlists_exportedChatlistInvite) obj).invite);
                return;
            case 5:
                io4 io4Var = (io4) obj2;
                brb brbVar = (brb) obj;
                io4Var.a();
                io4Var.e(brbVar);
                no4 no4Var = io4Var.N;
                no4Var.h1 = brbVar;
                no4Var.j();
                return;
            case 6:
                ((io4) obj2).N.f1 = (lo4) obj;
                return;
            case 7:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                if (((TLMethod_messages_toggleDialogFilterTags) obj).enabled && !filtersSetupActivity.y) {
                    filtersSetupActivity.y = true;
                    filtersSetupActivity.m0(new yp4(filtersSetupActivity, (byte) 3));
                    return;
                }
                return;
            case 8:
                FiltersSetupActivity filtersSetupActivity2 = ((eq4) obj2).e;
                filtersSetupActivity2.getMessagesController().R0.remove((TLRPC.TL_dialogFilterSuggested) obj);
                filtersSetupActivity2.getNotificationCenter().k(186, new Object[0]);
                return;
            case 9:
                ((qq4) obj2).j.c(jzc.a((InterruptedException) obj, -9223372036854775807L));
                return;
            case 10:
                ((qq4) obj2).j.c(jzc.a((u95) obj, -9223372036854775807L));
                return;
            case 11:
                ((qq4) obj2).j.c((jzc) obj);
                return;
            case 12:
                e5b e5bVar = (e5b) obj;
                ((qq4) obj2).j.g(e5bVar.a, e5bVar.b);
                return;
            case 13:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj;
                try {
                    taskCompletionSource.setResult(((FirebaseMessaging) obj2).a());
                    return;
                } catch (Exception e2) {
                    taskCompletionSource.setException(e2);
                    return;
                }
            case 14:
                ((lt4) obj2).e(0.0f, 240L, (Runnable) obj);
                return;
            case 15:
                qu4 qu4Var = (qu4) obj2;
                mu8 mu8Var = (mu8) obj;
                iu8 iu8Var = qu4Var.b;
                if (qu4Var.m == mu8Var) {
                    ImageView imageView = qu4Var.o;
                    if (imageView != null && imageView.getVisibility() == 0) {
                        mu8Var.setFirstFrameCallback(new hu4(qu4Var, (byte) 4));
                    }
                    if (iu8Var.b0()) {
                        iu8Var.i();
                        return;
                    } else if (!iu8Var.g()) {
                        iu8Var.c(iu8Var.k());
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 16:
                qu4 qu4Var2 = (qu4) obj2;
                cxc cxcVar = (cxc) obj;
                qu4Var2.m();
                mu8 mu8Var2 = qu4Var2.m;
                qu4Var2.m = null;
                if (mu8Var2 != null) {
                    cn.F2(mu8Var2);
                    SurfaceTexture surfaceTexture2 = mu8Var2.a;
                    mu8Var2.a = null;
                    surfaceTexture = surfaceTexture2;
                }
                cxcVar.a(surfaceTexture);
                return;
            case 17:
                ((lw4) obj2).t2 = -1;
                ((Runnable) ((Pair) obj).first).run();
                return;
            case 18:
                ((uw1) obj2).a((e) obj);
                return;
            case 19:
                a05 a05Var = (a05) obj2;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    a05Var.dismiss();
                    tgd tgdVar = new tgd();
                    tgdVar.v0(nftitem);
                    T.presentFragment(tgdVar);
                    return;
                }
                return;
            case 20:
                ((e05) obj2).removeView((LinearLayout) obj);
                return;
            case 21:
                fld fldVar = (fld) obj2;
                jg9 jg9Var = (jg9) obj;
                if (fldVar != null && (n65Var = (n65) fldVar.e) != null) {
                    n65Var.b(false);
                }
                jg9Var.run();
                return;
            case 22:
                ((z65) obj2).getOverlay().remove((View) obj);
                return;
            case 23:
                ((o85) obj2).j().g0((TLRPC.TL_error) obj, false);
                return;
            case 24:
                u85 u85Var = (u85) obj2;
                u85Var.getClass();
                if (!((TL_stars.SavedStarGift) obj).unsaved) {
                    u85Var.J.setVisibility(8);
                    return;
                }
                return;
            case 25:
                pd5 pd5Var = (pd5) obj2;
                TLObject tLObject2 = (TLObject) obj;
                int i = pd5Var.a;
                if (qd5.b[i] == pd5Var) {
                    if (tLObject2 instanceof TL_stars.StarsStatus) {
                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                        cq7.w1(i).p4(starsStatus.users, false);
                        cq7.w1(i).i4(starsStatus.chats, false);
                        ArrayList<TL_stars.StarsTransaction> arrayList2 = starsStatus.history;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TL_stars.StarsTransaction starsTransaction2 = arrayList2.get(i2);
                                i2++;
                                starsTransaction = starsTransaction2;
                                String str = pd5Var.g;
                                if (str != null) {
                                    if (str.equals(starsTransaction.id)) {
                                    }
                                } else if (starsTransaction != null && starsTransaction.id != null && (starsTransaction.peer instanceof TL_stars.TL_starsTransactionPeerFragment) && (starsAmount = starsTransaction.amount) != null && starsAmount.amount < 0 && starsTransaction.date >= pd5Var.d - 120 && !qd5.e(i).contains(starsTransaction.id)) {
                                }
                            } else {
                                starsTransaction = null;
                            }
                        }
                        if (starsTransaction != null) {
                            if (pd5Var.g == null) {
                                String str2 = starsTransaction.id;
                                pd5Var.g = str2;
                                HashSet e3 = qd5.e(i);
                                if (e3.add(str2)) {
                                    if (e3.size() > 100) {
                                        Iterator it = e3.iterator();
                                        while (e3.size() > 100 && it.hasNext()) {
                                            if (!((String) it.next()).equals(str2)) {
                                                it.remove();
                                            }
                                        }
                                    }
                                    cq7.w1(i).d4.edit().putStringSet("gram_earnings_wallet_withdraws", new HashSet(e3)).apply();
                                }
                            }
                            zfb v = zfb.v(i, true);
                            int[] iArr = {0, 2};
                            for (int i3 = 0; i3 < 2; i3++) {
                                ArrayList arrayList3 = v.q[iArr[i3]];
                                int i4 = 0;
                                while (true) {
                                    if (i4 < arrayList3.size()) {
                                        if (starsTransaction.id.equals(((TL_stars.StarsTransaction) arrayList3.get(i4)).id)) {
                                            arrayList3.set(i4, starsTransaction);
                                        } else {
                                            i4++;
                                        }
                                    } else {
                                        arrayList3.add(0, starsTransaction);
                                    }
                                }
                            }
                            v28.f(i).k(229, new Object[0]);
                            if (!starsTransaction.pending) {
                                pd5Var.h = true;
                                zfb.v(i, true).L();
                                fw0.g(i).j(yuc.h(i).e(), true);
                                c.F(i).O();
                                e eVar = (e) pd5Var.f.get();
                                if (eVar != null && eVar.getParentActivity() != null && LaunchActivity.R() == eVar) {
                                    long j = pd5Var.c;
                                    b61 b0 = b61.b0(eVar);
                                    String a0 = uo6.a0(null, null, 2131749159, c.y(j, false));
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(uo6.M0(2131749158, null));
                                    qd5.f(spannableStringBuilder, "⚙", 2131232375, -1);
                                    qd5.f(spannableStringBuilder, "💎", 2131231969, d7c.p6);
                                    u51 L = b0.L(2131623990, a0, spannableStringBuilder, uo6.M0(2131747382, null), new ti0(eVar, (byte) 3));
                                    L.j = 5000;
                                    L.j();
                                    return;
                                }
                                return;
                            }
                        }
                    }
                    cn.h3(new nd5(pd5Var, (byte) 1), 4000L);
                    return;
                }
                return;
            case 26:
                c cVar = (c) obj2;
                c.V("enable backup: ready! getting secret phrase...");
                cVar.H(false, true, false, new cj2(cVar, (ifd) obj, (byte) 18));
                return;
            case 27:
                cq7.w1(((c) obj2).a).e4((TLRPC.Updates) obj, false);
                return;
            case 28:
                c cVar2 = (c) obj2;
                lfd lfdVar = (lfd) obj;
                c.V("emulate disable backup: ready");
                if (cVar2.C() <= 0) {
                    lfdVar.a(500000L, null);
                    return;
                }
                WalletEngine2 walletEngine2 = cVar2.b;
                if (walletEngine2 == null) {
                    c.o("emulate disable backup: no engine!");
                    lfdVar.a(null, "NULL_ENGINE");
                    return;
                }
                walletEngine2.emulateRotateKey(new m35(cVar2, lfdVar));
                return;
            default:
                boolean[] zArr = (boolean[]) obj2;
                ud5 ud5Var = (ud5) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    ud5Var.run();
                    return;
                }
                return;
        }
    }
}
