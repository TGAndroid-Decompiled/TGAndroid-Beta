package defpackage;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.text.SpannableStringBuilder;
import android.util.Pair;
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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class oh4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public oh4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        TL_stars.StarsTransaction starsTransaction;
        TL_stars.StarsAmount starsAmount;
        String str;
        TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets;
        byte b = this.a;
        SurfaceTexture surfaceTexture = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                rh4 rh4Var = (rh4) obj2;
                bdb bdbVar = (bdb) obj;
                rh4Var.a();
                rh4Var.e(bdbVar);
                vh4 vh4Var = rh4Var.K;
                vh4Var.h1 = bdbVar;
                vh4Var.j();
                return;
            case 1:
                ((rh4) obj2).K.f1 = (th4) obj;
                return;
            case 2:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                if (((TLRPC.TL_messages_toggleDialogFilterTags) obj).enabled && !filtersSetupActivity.y) {
                    filtersSetupActivity.y = true;
                    filtersSetupActivity.e0(new dj4(filtersSetupActivity, (byte) 3));
                    return;
                }
                return;
            case 3:
                FiltersSetupActivity filtersSetupActivity2 = ((jj4) obj2).e;
                filtersSetupActivity2.getMessagesController().M0.remove((TLRPC.TL_dialogFilterSuggested) obj);
                filtersSetupActivity2.getNotificationCenter().k(184, new Object[0]);
                return;
            case 4:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj;
                try {
                    taskCompletionSource.setResult(((FirebaseMessaging) obj2).a());
                    return;
                } catch (Exception e) {
                    taskCompletionSource.setException(e);
                    return;
                }
            case 5:
                ((qm4) obj2).e(0.0f, 240L, (Runnable) obj);
                return;
            case 6:
                xn4 xn4Var = (xn4) obj2;
                bj8 bj8Var = (bj8) obj;
                xi8 xi8Var = xn4Var.b;
                if (xn4Var.l == bj8Var) {
                    ImageView imageView = xn4Var.n;
                    if (imageView != null && imageView.getVisibility() == 0) {
                        bj8Var.setFirstFrameCallback(new mn4(xn4Var, (byte) 4));
                    }
                    if (xi8Var.U()) {
                        xi8Var.j();
                        return;
                    } else if (!xi8Var.g()) {
                        xi8Var.d(xi8Var.k());
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 7:
                xn4 xn4Var2 = (xn4) obj2;
                shc shcVar = (shc) obj;
                xn4Var2.m();
                bj8 bj8Var2 = xn4Var2.l;
                xn4Var2.l = null;
                if (bj8Var2 != null) {
                    gl.C2(bj8Var2);
                    SurfaceTexture surfaceTexture2 = bj8Var2.a;
                    bj8Var2.a = null;
                    surfaceTexture = surfaceTexture2;
                }
                shcVar.a(surfaceTexture);
                return;
            case 8:
                ((pp4) obj2).q2 = -1;
                ((Runnable) ((Pair) obj).first).run();
                return;
            case 9:
                ((gy1) obj2).a((e) obj);
                return;
            case 10:
                ((b05) obj2).j().g0((TLRPC.TL_error) obj, false);
                return;
            case 11:
                h05 h05Var = (h05) obj2;
                h05Var.getClass();
                if (!((TL_stars.SavedStarGift) obj).unsaved) {
                    h05Var.G.setVisibility(8);
                    return;
                }
                return;
            case 12:
                o45 o45Var = (o45) obj2;
                TLObject tLObject = (TLObject) obj;
                int i = o45Var.a;
                if (p45.b[i] == o45Var) {
                    if (tLObject instanceof TL_stars.StarsStatus) {
                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject;
                        fg7.s1(i).j4(starsStatus.users, false);
                        fg7.s1(i).c4(starsStatus.chats, false);
                        ArrayList<TL_stars.StarsTransaction> arrayList = starsStatus.history;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TL_stars.StarsTransaction starsTransaction2 = arrayList.get(i2);
                                i2++;
                                starsTransaction = starsTransaction2;
                                String str2 = o45Var.g;
                                if (str2 != null) {
                                    if (str2.equals(starsTransaction.id)) {
                                    }
                                } else if (starsTransaction != null && starsTransaction.id != null && (starsTransaction.peer instanceof TL_stars.TL_starsTransactionPeerFragment) && (starsAmount = starsTransaction.amount) != null && starsAmount.amount < 0 && starsTransaction.date >= o45Var.d - 120 && !p45.e(i).contains(starsTransaction.id)) {
                                }
                            } else {
                                starsTransaction = null;
                            }
                        }
                        if (starsTransaction != null) {
                            if (o45Var.g == null) {
                                String str3 = starsTransaction.id;
                                o45Var.g = str3;
                                HashSet e2 = p45.e(i);
                                if (e2.add(str3)) {
                                    if (e2.size() > 100) {
                                        Iterator it = e2.iterator();
                                        while (e2.size() > 100 && it.hasNext()) {
                                            if (!((String) it.next()).equals(str3)) {
                                                it.remove();
                                            }
                                        }
                                    }
                                    fg7.s1(i).Y3.edit().putStringSet("gram_earnings_wallet_withdraws", new HashSet(e2)).apply();
                                }
                            }
                            i2b v = i2b.v(i, true);
                            int[] iArr = {0, 2};
                            for (int i3 = 0; i3 < 2; i3++) {
                                ArrayList arrayList2 = v.q[iArr[i3]];
                                int i4 = 0;
                                while (true) {
                                    if (i4 < arrayList2.size()) {
                                        if (starsTransaction.id.equals(((TL_stars.StarsTransaction) arrayList2.get(i4)).id)) {
                                            arrayList2.set(i4, starsTransaction);
                                        } else {
                                            i4++;
                                        }
                                    } else {
                                        arrayList2.add(0, starsTransaction);
                                    }
                                }
                            }
                            nr7.f(i).k(224, new Object[0]);
                            if (!starsTransaction.pending) {
                                o45Var.h = true;
                                i2b.v(i, true).L();
                                wt0.g(i).j(bgc.h(i).e(), true);
                                c.D(i).M();
                                e eVar = (e) o45Var.f.get();
                                if (eVar != null && eVar.getParentActivity() != null && LaunchActivity.Q() == eVar) {
                                    long j = o45Var.c;
                                    p31 b0 = p31.b0(eVar);
                                    String a0 = ve6.a0(null, null, 2131749263, c.w(j, false));
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ve6.M0(2131749262, null));
                                    p45.f(spannableStringBuilder, "⚙", 2131232368, -1);
                                    p45.f(spannableStringBuilder, "💎", 2131231962, ctb.v6);
                                    h31 L = b0.L(2131623990, a0, spannableStringBuilder, ve6.M0(2131747536, null), new nw1(eVar, (byte) 2));
                                    L.j = 5000;
                                    L.j();
                                    return;
                                }
                                return;
                            }
                        }
                    }
                    gl.e3(new k45(o45Var, (byte) 1), 4000L);
                    return;
                }
                return;
            case 13:
                c cVar = (c) obj2;
                c.S("enable backup: ready! getting secret phrase...");
                cVar.F(false, true, false, new tf2(cVar, (myc) obj, (byte) 17));
                return;
            case 14:
                fg7.s1(((c) obj2).a).Y3((TLRPC.Updates) obj, false);
                return;
            case 15:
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
                walletEngine2.emulateRotateKey(new fw4(cVar2, pVar));
                return;
            case 16:
                boolean[] zArr = (boolean[]) obj2;
                t45 t45Var = (t45) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    t45Var.run();
                    return;
                }
                return;
            case 17:
                ((f65) obj2).h((TL_wallet.walletStakingInfo) obj);
                return;
            case 18:
                fg7.s1(((y75) obj2).a).Y3((TLRPC.Updates) obj, false);
                return;
            case 19:
                l85 l85Var = (l85) obj2;
                fo7 fo7Var = (fo7) obj;
                if (!l85Var.e) {
                    fo7Var.c0 = true;
                    Runnable runnable = l85Var.g;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 20:
                ArrayList arrayList3 = (ArrayList) obj;
                ArrayList arrayList4 = ((jc5) obj2).N3;
                for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                    if (((ld5) arrayList4.get(i5)).x != null) {
                        arrayList3.remove(((ld5) arrayList4.get(i5)).x);
                    }
                }
                for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                    zd2 zd2Var = (zd2) arrayList3.get(i6);
                    if (zd2Var.a.self) {
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, zd2Var.b);
                        }
                    } else if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().removeRemoteSink(zd2Var.a, zd2Var.b);
                    }
                }
                return;
            case 21:
                jc5 jc5Var = (jc5) obj2;
                nr7.f(jc5Var.j1.a).k(76, 6, ((TLRPC.TL_error) obj).text);
                jc5Var.dismiss();
                return;
            case 22:
                ((GroupCallMessagesController) obj2).lambda$sendCallMessage$5((String) obj);
                return;
            case 23:
                ld5 ld5Var = (ld5) obj2;
                Bitmap bitmap = (Bitmap) obj;
                HashMap hashMap = ld5Var.G.h;
                zd2 zd2Var2 = ld5Var.x;
                boolean z = zd2Var2.b;
                TLRPC.GroupCallParticipant groupCallParticipant = zd2Var2.a;
                if (z) {
                    str = groupCallParticipant.presentationEndpoint;
                } else {
                    str = groupCallParticipant.videoEndpoint;
                }
                hashMap.put(str, bitmap);
                return;
            case 24:
                ld5 ld5Var2 = (ld5) obj;
                ((ne5) obj2).getClass();
                ld5Var2.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setListener(new jd5(ld5Var2, (byte) 4)).setDuration(150L).start();
                return;
            case 25:
                ((ng5) obj2).f0((TLRPC.TL_error) obj);
                return;
            case 26:
                TLObject tLObject2 = (TLObject) obj;
                ng5 ng5Var = ((jg5) obj2).a.h;
                if (tLObject2 != null) {
                    ng5Var.h0((TLRPC.TL_messages_stickerSet) tLObject2);
                    return;
                } else {
                    ng5Var.h0(null);
                    return;
                }
            case 27:
                jg5 jg5Var = (jg5) obj2;
                String str4 = (String) obj;
                kg5 kg5Var = jg5Var.a;
                kg5Var.e = str4;
                TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                tL_inputStickerSetShortName.short_name = str4;
                kg5Var.c = kg5Var.h.getConnectionsManager().sendRequest(tL_messages_getStickerSet, new wx3(jg5Var, str4, (byte) 10), 66);
                return;
            case 28:
                mg5 mg5Var = (mg5) obj2;
                String str5 = (String) obj;
                mg5Var.h = str5;
                ng5 ng5Var2 = mg5Var.r;
                if (ng5Var2.O) {
                    TLRPC.TL_messages_searchEmojiStickerSets tL_messages_searchEmojiStickerSets = new TLRPC.TL_messages_searchEmojiStickerSets();
                    tL_messages_searchEmojiStickerSets.q = str5;
                    tL_messages_searchStickerSets = tL_messages_searchEmojiStickerSets;
                } else {
                    TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets2 = new TLRPC.TL_messages_searchStickerSets();
                    tL_messages_searchStickerSets2.q = str5;
                    tL_messages_searchStickerSets = tL_messages_searchStickerSets2;
                }
                mg5Var.n = ng5Var2.getConnectionsManager().sendRequest(tL_messages_searchStickerSets, new l95(mg5Var, str5, str5, (byte) 1), 66);
                return;
            default:
                oj5 oj5Var = (oj5) ((nm0) obj2).c;
                ArrayList arrayList5 = oj5Var.h;
                arrayList5.clear();
                arrayList5.addAll((ArrayList) obj);
                oj5Var.n = false;
                va vaVar = oj5Var.a;
                if (vaVar != null) {
                    vaVar.g3.O(true);
                    return;
                }
                return;
        }
    }
}
