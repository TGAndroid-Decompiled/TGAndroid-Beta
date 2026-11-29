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
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class vf4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public vf4(Object obj, Object obj2, byte b) {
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
                rg4 rg4Var = (rg4) obj2;
                ie ieVar = (ie) obj;
                ee7 ee7Var = rg4Var.r;
                if (ieVar != null) {
                    try {
                        ieVar.dismiss();
                    } catch (Exception e) {
                        fd4.g(e, true);
                    }
                }
                rg4Var.getMessagesController().t4(ee7Var);
                nh7 messagesStorage = rg4Var.getMessagesStorage();
                messagesStorage.a.c(new sa7(messagesStorage, ee7Var, (byte) 21));
                rg4Var.finishFragment();
                return;
            case 1:
                rg4 rg4Var2 = (rg4) obj2;
                rg4Var2.getClass();
                rg4Var2.s0(((TL_chatlists.TL_chatlists_exportedChatlistInvite) obj).invite);
                return;
            case 2:
                vg4 vg4Var = (vg4) obj2;
                yab yabVar = (yab) obj;
                vg4Var.a();
                vg4Var.e(yabVar);
                yg4 yg4Var = vg4Var.K;
                yg4Var.h1 = yabVar;
                yg4Var.j();
                return;
            case 3:
                ((vg4) obj2).K.f1 = (xg4) obj;
                return;
            case 4:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                if (((TLRPC.TL_messages_toggleDialogFilterTags) obj).enabled && !filtersSetupActivity.y) {
                    filtersSetupActivity.y = true;
                    filtersSetupActivity.f0(new hi4(filtersSetupActivity, (byte) 3));
                    return;
                }
                return;
            case 5:
                FiltersSetupActivity filtersSetupActivity2 = ((ni4) obj2).e;
                filtersSetupActivity2.getMessagesController().M0.remove((TLRPC.TL_dialogFilterSuggested) obj);
                filtersSetupActivity2.getNotificationCenter().k(184, new Object[0]);
                return;
            case 6:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj;
                try {
                    taskCompletionSource.setResult(((FirebaseMessaging) obj2).a());
                    return;
                } catch (Exception e2) {
                    taskCompletionSource.setException(e2);
                    return;
                }
            case 7:
                ((vl4) obj2).e(0.0f, 240L, (Runnable) obj);
                return;
            case 8:
                an4 an4Var = (an4) obj2;
                yg8 yg8Var = (yg8) obj;
                ug8 ug8Var = an4Var.b;
                if (an4Var.l == yg8Var) {
                    ImageView imageView = an4Var.n;
                    if (imageView != null && imageView.getVisibility() == 0) {
                        yg8Var.setFirstFrameCallback(new rm4(an4Var, (byte) 4));
                    }
                    if (ug8Var.X()) {
                        ug8Var.j();
                        return;
                    } else if (!ug8Var.i()) {
                        ug8Var.g(ug8Var.k());
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 9:
                an4 an4Var2 = (an4) obj2;
                rfc rfcVar = (rfc) obj;
                an4Var2.m();
                yg8 yg8Var2 = an4Var2.l;
                an4Var2.l = null;
                if (yg8Var2 != null) {
                    hm.B2(yg8Var2);
                    SurfaceTexture surfaceTexture2 = yg8Var2.a;
                    yg8Var2.a = null;
                    surfaceTexture = surfaceTexture2;
                }
                rfcVar.a(surfaceTexture);
                return;
            case 10:
                ((so4) obj2).u2 = -1;
                ((Runnable) ((Pair) obj).first).run();
                return;
            case 11:
                ((ox1) obj2).a((e) obj);
                return;
            case 12:
                ((fz4) obj2).j().g0((TLRPC.TL_error) obj, false);
                return;
            case 13:
                lz4 lz4Var = (lz4) obj2;
                lz4Var.getClass();
                if (!((TL_stars.SavedStarGift) obj).unsaved) {
                    lz4Var.G.setVisibility(8);
                    return;
                }
                return;
            case 14:
                q35 q35Var = (q35) obj2;
                TLObject tLObject = (TLObject) obj;
                int i = q35Var.a;
                if (r35.b[i] == q35Var) {
                    if (tLObject instanceof TL_stars.StarsStatus) {
                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject;
                        ye7.t1(i).k4(starsStatus.users, false);
                        ye7.t1(i).d4(starsStatus.chats, false);
                        ArrayList<TL_stars.StarsTransaction> arrayList = starsStatus.history;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TL_stars.StarsTransaction starsTransaction2 = arrayList.get(i2);
                                i2++;
                                starsTransaction = starsTransaction2;
                                String str2 = q35Var.g;
                                if (str2 != null) {
                                    if (str2.equals(starsTransaction.id)) {
                                    }
                                } else if (starsTransaction != null && starsTransaction.id != null && (starsTransaction.peer instanceof TL_stars.TL_starsTransactionPeerFragment) && (starsAmount = starsTransaction.amount) != null && starsAmount.amount < 0 && starsTransaction.date >= q35Var.d - 120 && !r35.e(i).contains(starsTransaction.id)) {
                                }
                            } else {
                                starsTransaction = null;
                            }
                        }
                        if (starsTransaction != null) {
                            if (q35Var.g == null) {
                                String str3 = starsTransaction.id;
                                q35Var.g = str3;
                                HashSet e3 = r35.e(i);
                                if (e3.add(str3)) {
                                    if (e3.size() > 100) {
                                        Iterator it = e3.iterator();
                                        while (e3.size() > 100 && it.hasNext()) {
                                            if (!((String) it.next()).equals(str3)) {
                                                it.remove();
                                            }
                                        }
                                    }
                                    ye7.t1(i).Y3.edit().putStringSet("gram_earnings_wallet_withdraws", new HashSet(e3)).apply();
                                }
                            }
                            e0b v = e0b.v(i, true);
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
                            op7.f(i).k(224, new Object[0]);
                            if (!starsTransaction.pending) {
                                q35Var.h = true;
                                e0b.v(i, true).L();
                                ku0.g(i).j(aec.h(i).e(), true);
                                c.C(i).J();
                                e eVar = (e) q35Var.f.get();
                                if (eVar != null && eVar.getParentActivity() != null && LaunchActivity.Q() == eVar) {
                                    long j = q35Var.c;
                                    d41 b0 = d41.b0(eVar);
                                    String a0 = nd6.a0(null, null, 2131749239, c.w(j, false));
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nd6.M0(2131749238, null));
                                    r35.f(spannableStringBuilder, "⚙", 2131232366, -1);
                                    r35.f(spannableStringBuilder, "💎", 2131231960, brb.v6);
                                    v31 L = b0.L(2131623990, a0, spannableStringBuilder, nd6.M0(2131747512, null), new bx1(eVar, (byte) 2));
                                    L.j = 5000;
                                    L.j();
                                    return;
                                }
                                return;
                            }
                        }
                    }
                    hm.d3(new m35(q35Var, (byte) 1), 4000L);
                    return;
                }
                return;
            case 15:
                c cVar = (c) obj2;
                c.P("enable backup: ready! getting secret phrase...");
                cVar.E(false, true, false, new wf2(cVar, (hwc) obj, (byte) 19));
                return;
            case 16:
                ye7.t1(((c) obj2).a).Z3((TLRPC.Updates) obj, false);
                return;
            case 17:
                c cVar2 = (c) obj2;
                p pVar = (p) obj;
                c.P("emulate disable backup: ready");
                if (cVar2.z() <= 0) {
                    pVar.a(500000L, null);
                    return;
                }
                WalletEngine2 walletEngine2 = cVar2.b;
                if (walletEngine2 == null) {
                    c.m("emulate disable backup: no engine!");
                    pVar.a(null, "NULL_ENGINE");
                    return;
                }
                walletEngine2.emulateRotateKey(new iv4(cVar2, pVar));
                return;
            case 18:
                boolean[] zArr = (boolean[]) obj2;
                v35 v35Var = (v35) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    v35Var.run();
                    return;
                }
                return;
            case 19:
                ye7.t1(((s65) obj2).a).Z3((TLRPC.Updates) obj, false);
                return;
            case 20:
                f75 f75Var = (f75) obj2;
                ym7 ym7Var = (ym7) obj;
                if (!f75Var.e) {
                    ym7Var.d0 = true;
                    Runnable runnable = f75Var.g;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 21:
                ArrayList arrayList3 = (ArrayList) obj;
                ArrayList arrayList4 = ((db5) obj2).R3;
                for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                    if (((ec5) arrayList4.get(i5)).x != null) {
                        arrayList3.remove(((ec5) arrayList4.get(i5)).x);
                    }
                }
                for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                    ce2 ce2Var = (ce2) arrayList3.get(i6);
                    if (ce2Var.a.self) {
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, ce2Var.b);
                        }
                    } else if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().removeRemoteSink(ce2Var.a, ce2Var.b);
                    }
                }
                return;
            case 22:
                db5 db5Var = (db5) obj2;
                op7.f(db5Var.n1.a).k(76, 6, ((TLRPC.TL_error) obj).text);
                db5Var.dismiss();
                return;
            case 23:
                ((GroupCallMessagesController) obj2).lambda$sendCallMessage$5((String) obj);
                return;
            case 24:
                ec5 ec5Var = (ec5) obj2;
                Bitmap bitmap = (Bitmap) obj;
                HashMap hashMap = ec5Var.G.h;
                ce2 ce2Var2 = ec5Var.x;
                boolean z = ce2Var2.b;
                TLRPC.GroupCallParticipant groupCallParticipant = ce2Var2.a;
                if (z) {
                    str = groupCallParticipant.presentationEndpoint;
                } else {
                    str = groupCallParticipant.videoEndpoint;
                }
                hashMap.put(str, bitmap);
                return;
            case 25:
                ec5 ec5Var2 = (ec5) obj;
                ((gd5) obj2).getClass();
                ec5Var2.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setListener(new cc5(ec5Var2, (byte) 4)).setDuration(150L).start();
                return;
            case 26:
                ((gf5) obj2).g0((TLRPC.TL_error) obj);
                return;
            case 27:
                TLObject tLObject2 = (TLObject) obj;
                gf5 gf5Var = ((cf5) obj2).a.h;
                if (tLObject2 != null) {
                    gf5Var.i0((TLRPC.TL_messages_stickerSet) tLObject2);
                    return;
                } else {
                    gf5Var.i0(null);
                    return;
                }
            case 28:
                cf5 cf5Var = (cf5) obj2;
                String str4 = (String) obj;
                df5 df5Var = cf5Var.a;
                df5Var.e = str4;
                TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                tL_inputStickerSetShortName.short_name = str4;
                df5Var.c = df5Var.h.getConnectionsManager().sendRequest(tL_messages_getStickerSet, new sx3(cf5Var, str4, (byte) 10), 66);
                return;
            default:
                ff5 ff5Var = (ff5) obj2;
                String str5 = (String) obj;
                ff5Var.h = str5;
                gf5 gf5Var2 = ff5Var.r;
                if (gf5Var2.O) {
                    TLRPC.TL_messages_searchEmojiStickerSets tL_messages_searchEmojiStickerSets = new TLRPC.TL_messages_searchEmojiStickerSets();
                    tL_messages_searchEmojiStickerSets.q = str5;
                    tL_messages_searchStickerSets = tL_messages_searchEmojiStickerSets;
                } else {
                    TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets2 = new TLRPC.TL_messages_searchStickerSets();
                    tL_messages_searchStickerSets2.q = str5;
                    tL_messages_searchStickerSets = tL_messages_searchStickerSets2;
                }
                ff5Var.n = gf5Var2.getConnectionsManager().sendRequest(tL_messages_searchStickerSets, new e85(ff5Var, str5, str5, (byte) 1), 66);
                return;
        }
    }
}
