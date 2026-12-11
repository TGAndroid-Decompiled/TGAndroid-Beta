package defpackage;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.text.SpannableStringBuilder;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class ci4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ci4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        n05 n05Var;
        TL_stars.StarsTransaction starsTransaction;
        TL_stars.StarsAmount starsAmount;
        String str;
        byte b = this.a;
        SurfaceTexture surfaceTexture = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                yi4 yi4Var = (yi4) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList = yi4Var.M;
                yi4Var.O = false;
                if (tLObject instanceof TL_chatlists.TL_chatlists_exportedInvites) {
                    TL_chatlists.TL_chatlists_exportedInvites tL_chatlists_exportedInvites = (TL_chatlists.TL_chatlists_exportedInvites) tLObject;
                    yi4Var.getMessagesController().d4(tL_chatlists_exportedInvites.chats, false);
                    yi4Var.getMessagesController().k4(tL_chatlists_exportedInvites.users, false);
                    arrayList.clear();
                    arrayList.addAll(tL_chatlists_exportedInvites.invites);
                    yi4Var.D0();
                }
                yi4Var.N = 0;
                return;
            case 1:
                yi4 yi4Var2 = (yi4) obj2;
                ce ceVar = (ce) obj;
                qh7 qh7Var = yi4Var2.r;
                if (ceVar != null) {
                    try {
                        ceVar.dismiss();
                    } catch (Exception e) {
                        lf4.g(e, true);
                    }
                }
                yi4Var2.getMessagesController().t4(qh7Var);
                zk7 messagesStorage = yi4Var2.getMessagesStorage();
                messagesStorage.a.b(new zd7(messagesStorage, qh7Var, (byte) 27));
                yi4Var2.finishFragment();
                return;
            case 2:
                yi4 yi4Var3 = (yi4) obj2;
                yi4Var3.getClass();
                yi4Var3.t0(((TL_chatlists.TL_chatlists_exportedChatlistInvite) obj).invite);
                return;
            case 3:
                cj4 cj4Var = (cj4) obj2;
                jgb jgbVar = (jgb) obj;
                cj4Var.a();
                cj4Var.e(jgbVar);
                gj4 gj4Var = cj4Var.K;
                gj4Var.h1 = jgbVar;
                gj4Var.j();
                return;
            case 4:
                ((cj4) obj2).K.f1 = (ej4) obj;
                return;
            case 5:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                if (((TLRPC.TL_messages_toggleDialogFilterTags) obj).enabled && !filtersSetupActivity.y) {
                    filtersSetupActivity.y = true;
                    filtersSetupActivity.g0(new nk4(filtersSetupActivity, (byte) 3));
                    return;
                }
                return;
            case 6:
                FiltersSetupActivity filtersSetupActivity2 = ((tk4) obj2).e;
                filtersSetupActivity2.getMessagesController().O0.remove((TLRPC.TL_dialogFilterSuggested) obj);
                filtersSetupActivity2.getNotificationCenter().k(186, new Object[0]);
                return;
            case 7:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj;
                try {
                    taskCompletionSource.setResult(((FirebaseMessaging) obj2).a());
                    return;
                } catch (Exception e2) {
                    taskCompletionSource.setException(e2);
                    return;
                }
            case 8:
                ((yn4) obj2).e(0.0f, 240L, (Runnable) obj);
                return;
            case 9:
                ep4 ep4Var = (ep4) obj2;
                em8 em8Var = (em8) obj;
                am8 am8Var = ep4Var.b;
                if (ep4Var.l == em8Var) {
                    ImageView imageView = ep4Var.n;
                    if (imageView != null && imageView.getVisibility() == 0) {
                        em8Var.setFirstFrameCallback(new uo4(ep4Var, (byte) 4));
                    }
                    if (am8Var.b0()) {
                        am8Var.i();
                        return;
                    } else if (!am8Var.f()) {
                        am8Var.e(am8Var.k());
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 10:
                ep4 ep4Var2 = (ep4) obj2;
                xkc xkcVar = (xkc) obj;
                ep4Var2.m();
                em8 em8Var2 = ep4Var2.l;
                ep4Var2.l = null;
                if (em8Var2 != null) {
                    am.E2(em8Var2);
                    SurfaceTexture surfaceTexture2 = em8Var2.a;
                    em8Var2.a = null;
                    surfaceTexture = surfaceTexture2;
                }
                xkcVar.a(surfaceTexture);
                return;
            case 11:
                ((xq4) obj2).q2 = -1;
                ((Runnable) ((Pair) obj).first).run();
                return;
            case 12:
                ((tx1) obj2).a((e) obj);
                return;
            case 13:
                k7d k7dVar = (k7d) obj2;
                yi9 yi9Var = (yi9) obj;
                if (k7dVar != null && (n05Var = (n05) k7dVar.d) != null) {
                    n05Var.b(false);
                }
                yi9Var.run();
                return;
            case 14:
                ((z05) obj2).getOverlay().remove((View) obj);
                return;
            case 15:
                ((o25) obj2).j().g0((TLRPC.TL_error) obj, false);
                return;
            case 16:
                u25 u25Var = (u25) obj2;
                u25Var.getClass();
                if (!((TL_stars.SavedStarGift) obj).unsaved) {
                    u25Var.G.setVisibility(8);
                    return;
                }
                return;
            case 17:
                b75 b75Var = (b75) obj2;
                TLObject tLObject2 = (TLObject) obj;
                int i = b75Var.a;
                if (c75.b[i] == b75Var) {
                    if (tLObject2 instanceof TL_stars.StarsStatus) {
                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                        li7.s1(i).k4(starsStatus.users, false);
                        li7.s1(i).d4(starsStatus.chats, false);
                        ArrayList<TL_stars.StarsTransaction> arrayList2 = starsStatus.history;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TL_stars.StarsTransaction starsTransaction2 = arrayList2.get(i2);
                                i2++;
                                starsTransaction = starsTransaction2;
                                String str2 = b75Var.g;
                                if (str2 != null) {
                                    if (str2.equals(starsTransaction.id)) {
                                    }
                                } else if (starsTransaction != null && starsTransaction.id != null && (starsTransaction.peer instanceof TL_stars.TL_starsTransactionPeerFragment) && (starsAmount = starsTransaction.amount) != null && starsAmount.amount < 0 && starsTransaction.date >= b75Var.d - 120 && !c75.e(i).contains(starsTransaction.id)) {
                                }
                            } else {
                                starsTransaction = null;
                            }
                        }
                        if (starsTransaction != null) {
                            if (b75Var.g == null) {
                                String str3 = starsTransaction.id;
                                b75Var.g = str3;
                                HashSet e3 = c75.e(i);
                                if (e3.add(str3)) {
                                    if (e3.size() > 100) {
                                        Iterator it = e3.iterator();
                                        while (e3.size() > 100 && it.hasNext()) {
                                            if (!((String) it.next()).equals(str3)) {
                                                it.remove();
                                            }
                                        }
                                    }
                                    li7.s1(i).a4.edit().putStringSet("gram_earnings_wallet_withdraws", new HashSet(e3)).apply();
                                }
                            }
                            o5b v = o5b.v(i, true);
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
                            ru7.f(i).k(226, new Object[0]);
                            if (!starsTransaction.pending) {
                                b75Var.h = true;
                                o5b.v(i, true).L();
                                tu0.g(i).j(djc.h(i).e(), true);
                                c.D(i).M();
                                e eVar = (e) b75Var.f.get();
                                if (eVar != null && eVar.getParentActivity() != null && LaunchActivity.Q() == eVar) {
                                    long j = b75Var.c;
                                    m41 b0 = m41.b0(eVar);
                                    String a0 = jh6.a0(null, null, 2131749247, c.w(j, false));
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jh6.M0(2131749246, null));
                                    c75.f(spannableStringBuilder, "⚙", 2131232370, -1);
                                    c75.f(spannableStringBuilder, "💎", 2131231964, jwb.v6);
                                    e41 L = b0.L(2131623990, a0, spannableStringBuilder, jh6.M0(2131747475, null), new hh0(eVar, (byte) 3));
                                    L.j = 5000;
                                    L.j();
                                    return;
                                }
                                return;
                            }
                        }
                    }
                    am.g3(new x65(b75Var, (byte) 1), 4000L);
                    return;
                }
                return;
            case 18:
                c cVar = (c) obj2;
                c.S("enable backup: ready! getting secret phrase...");
                cVar.F(false, true, false, new og2(cVar, (o1d) obj, (byte) 17));
                return;
            case 19:
                li7.s1(((c) obj2).a).Z3((TLRPC.Updates) obj, false);
                return;
            case 20:
                c cVar2 = (c) obj2;
                p pVar = (p) obj;
                c.S("emulate disable backup: ready");
                if (cVar2.A() <= 0) {
                    pVar.a(500000L, null);
                    return;
                }
                WalletEngine2 walletEngine2 = cVar2.b;
                if (walletEngine2 == null) {
                    c.m("emulate disable backup: no engine!");
                    pVar.a(null, "NULL_ENGINE");
                    return;
                }
                walletEngine2.emulateRotateKey(new qx4(cVar2, pVar));
                return;
            case 21:
                boolean[] zArr = (boolean[]) obj2;
                g75 g75Var = (g75) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    g75Var.run();
                    return;
                }
                return;
            case 22:
                ((s85) obj2).h((TL_wallet.walletStakingInfo) obj);
                return;
            case 23:
                li7.s1(((la5) obj2).a).Z3((TLRPC.Updates) obj, false);
                return;
            case 24:
                ya5 ya5Var = (ya5) obj2;
                hq7 hq7Var = (hq7) obj;
                if (!ya5Var.e) {
                    hq7Var.c0 = true;
                    Runnable runnable = ya5Var.g;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 25:
                ArrayList arrayList4 = (ArrayList) obj;
                ArrayList arrayList5 = ((xe5) obj2).N3;
                for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                    if (((yf5) arrayList5.get(i5)).x != null) {
                        arrayList4.remove(((yf5) arrayList5.get(i5)).x);
                    }
                }
                for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                    ue2 ue2Var = (ue2) arrayList4.get(i6);
                    if (ue2Var.a.self) {
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, ue2Var.b);
                        }
                    } else if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().removeRemoteSink(ue2Var.a, ue2Var.b);
                    }
                }
                return;
            case 26:
                xe5 xe5Var = (xe5) obj2;
                ru7.f(xe5Var.j1.a).k(78, 6, ((TLRPC.TL_error) obj).text);
                xe5Var.dismiss();
                return;
            case 27:
                ((GroupCallMessagesController) obj2).lambda$sendCallMessage$5((String) obj);
                return;
            case 28:
                yf5 yf5Var = (yf5) obj2;
                Bitmap bitmap = (Bitmap) obj;
                HashMap hashMap = yf5Var.G.h;
                ue2 ue2Var2 = yf5Var.x;
                boolean z = ue2Var2.b;
                TLRPC.GroupCallParticipant groupCallParticipant = ue2Var2.a;
                if (z) {
                    str = groupCallParticipant.presentationEndpoint;
                } else {
                    str = groupCallParticipant.videoEndpoint;
                }
                hashMap.put(str, bitmap);
                return;
            default:
                yf5 yf5Var2 = (yf5) obj;
                ((zg5) obj2).getClass();
                yf5Var2.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setListener(new wf5(yf5Var2, (byte) 4)).setDuration(150L).start();
                return;
        }
    }
}
