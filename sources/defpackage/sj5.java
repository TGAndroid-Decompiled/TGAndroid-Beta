package defpackage;

import android.app.job.JobParameters;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.SparseArray;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class sj5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public sj5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets;
        Object obj;
        Object obj2;
        Object obj3;
        mz5 mz5Var;
        yg1 yg1Var;
        int i;
        byte b = this.a;
        Object obj4 = null;
        int i2 = 0;
        int i3 = 1;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                TLObject tLObject = (TLObject) obj5;
                xj5 xj5Var = ((tj5) obj6).a.h;
                if (tLObject != null) {
                    xj5Var.j0((TLRPC.TL_messages_stickerSet) tLObject);
                    return;
                } else {
                    xj5Var.j0(null);
                    return;
                }
            case 1:
                tj5 tj5Var = (tj5) obj6;
                String str = (String) obj5;
                uj5 uj5Var = tj5Var.a;
                uj5Var.e = str;
                TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                tL_inputStickerSetShortName.short_name = str;
                uj5Var.c = uj5Var.h.getConnectionsManager().sendRequest(tL_messages_getStickerSet, new oz3(tj5Var, str, (byte) 10), 66);
                return;
            case 2:
                wj5 wj5Var = (wj5) obj6;
                String str2 = (String) obj5;
                wj5Var.h = str2;
                xj5 xj5Var2 = wj5Var.r;
                if (xj5Var2.O) {
                    TLRPC.TL_messages_searchEmojiStickerSets tL_messages_searchEmojiStickerSets = new TLRPC.TL_messages_searchEmojiStickerSets();
                    tL_messages_searchEmojiStickerSets.q = str2;
                    tL_messages_searchStickerSets = tL_messages_searchEmojiStickerSets;
                } else {
                    TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets2 = new TLRPC.TL_messages_searchStickerSets();
                    tL_messages_searchStickerSets2.q = str2;
                    tL_messages_searchStickerSets = tL_messages_searchStickerSets2;
                }
                wj5Var.n = xj5Var2.getConnectionsManager().sendRequest(tL_messages_searchStickerSets, new xc5(wj5Var, str2, str2, (byte) 1), 66);
                return;
            case 3:
                ym5 ym5Var = (ym5) ((ln0) obj6).c;
                ArrayList arrayList = ym5Var.h;
                arrayList.clear();
                arrayList.addAll((ArrayList) obj5);
                ym5Var.n = false;
                za zaVar = ym5Var.a;
                if (zaVar != null) {
                    zaVar.h3.O(true);
                    return;
                }
                return;
            case 4:
                en5 en5Var = (en5) obj6;
                m7f.p(en5Var.k);
                en5Var.i.remove((String) obj5);
                if (en5Var.m != null) {
                    en5Var.e(-9223372036854775807L);
                    return;
                }
                return;
            case 5:
                xl4 xl4Var = ((fo5) obj6).c;
                Uri uri = ((fn5) obj5).y;
                he3 he3Var = (he3) ((gn5) xl4Var.b).b.d.get(uri);
                if (he3Var != null) {
                    he3Var.e(uri, true);
                    return;
                }
                return;
            case 6:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj5;
                try {
                    taskCompletionSource.setResult(((qs5) obj6).a());
                    return;
                } catch (Exception e) {
                    taskCompletionSource.setException(e);
                    return;
                }
            case 7:
                bm.f3(new sj5(((st5) obj6).h(), (Runnable) obj5, (byte) 8));
                return;
            case 8:
                Runnable runnable = (Runnable) obj5;
                xf4.L = (SparseArray) obj6;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 9:
                st5 st5Var = (st5) obj6;
                st5Var.B.add((jt5) obj5);
                bm.f3(new sf4(st5Var, (Object) null, 0, (byte) 4));
                return;
            case 10:
                ft5 ft5Var = (ft5) obj6;
                gt5 gt5Var = ft5Var.a;
                st5 st5Var2 = ft5Var.e;
                nt5 nt5Var = new nt5(st5Var2, gt5Var, (String) obj5);
                gt5Var.t = nt5Var;
                st5Var2.n.add(nt5Var);
                st5Var2.R(false);
                return;
            case 11:
                ht5 ht5Var = (ht5) obj6;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj5;
                st5 st5Var3 = ht5Var.e;
                ys5 ys5Var = st5Var3.e;
                gt5 gt5Var2 = ht5Var.c;
                if (bitmapDrawable instanceof eb9) {
                    eb9 eb9Var = (eb9) bitmapDrawable;
                    Object obj7 = (Drawable) ys5Var.i(gt5Var2.d);
                    if (obj7 == null) {
                        ys5Var.o(gt5Var2.d, eb9Var);
                        obj3 = eb9Var;
                    } else {
                        eb9Var.y(false);
                        obj3 = obj7;
                    }
                    st5Var3.D(gt5Var2.d);
                    obj = gt5Var2.d;
                    obj4 = obj3;
                } else if (bitmapDrawable instanceof fn) {
                    fn fnVar = (fn) bitmapDrawable;
                    if (fnVar.o0) {
                        String str3 = gt5Var2.d;
                        ThreadLocal threadLocal = st5.I;
                        Object u = st5Var3.u(str3);
                        if (u == null) {
                            ys5Var.o(gt5Var2.d, fnVar);
                            obj2 = fnVar;
                        } else {
                            fnVar.u();
                            obj2 = u;
                        }
                        st5Var3.D(gt5Var2.d);
                        obj = gt5Var2.d;
                        obj4 = obj2;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else if (dt8.B(bitmapDrawable)) {
                    BitmapDrawable v = st5Var3.v(gt5Var2.d);
                    if (v == null) {
                        if (gt5Var2.d.endsWith("_f")) {
                            st5Var3.d.o(gt5Var2.d, bitmapDrawable);
                        } else {
                            if (!gt5Var2.d.endsWith("_isc") && !gt5Var2.d.endsWith("_nocache") && bitmapDrawable.getBitmap().getWidth() <= bm.p * 80.0f && bitmapDrawable.getBitmap().getHeight() <= bm.p * 80.0f) {
                                st5Var3.b.o(gt5Var2.d, bitmapDrawable);
                            } else if (!gt5Var2.d.endsWith("_nocache")) {
                                st5Var3.c.o(gt5Var2.d, bitmapDrawable);
                            }
                            i2 = 1;
                        }
                        i3 = i2;
                    } else {
                        bm.z2(bitmapDrawable.getBitmap());
                        bitmapDrawable = v;
                    }
                    if (i3 != 0) {
                        st5Var3.D(gt5Var2.d);
                        obj4 = gt5Var2.d;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else {
                    obj = null;
                }
                st5Var3.s.c(new pj4(ht5Var, obj4, obj, (byte) 24), gt5Var2.a ? 1L : 0L);
                return;
            case 12:
                ((rt5) obj6).d.v.remove((String) obj5);
                return;
            case 13:
                ju5 ju5Var = (ju5) obj6;
                Uri uri2 = (Uri) obj5;
                ju5Var.getClass();
                try {
                    LaunchActivity launchActivity = (LaunchActivity) ju5Var.a.getParentActivity();
                    if (launchActivity != 0) {
                        Bundle bundle = new Bundle();
                        if (uri2 != null) {
                            bundle.putParcelable("photoUri", uri2);
                        }
                        ?? eVar = new e(bundle);
                        eVar.e = false;
                        eVar.f = false;
                        eVar.c = ju5Var;
                        launchActivity.t0(eVar);
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    ju5Var.r(false, st5.H(null, uri2, 800.0f, 800.0f, true), null);
                    return;
                }
            case 14:
                mz5 mz5Var2 = (mz5) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                if (tLObject2 instanceof Vector) {
                    Vector vector = (Vector) tLObject2;
                    if (!vector.objects.isEmpty()) {
                        mz5Var2.i1.put(Long.valueOf(mz5Var2.h1.admin_id), (TLRPC.User) vector.objects.get(0));
                        mz5Var2.J1.f();
                        return;
                    }
                    return;
                }
                return;
            case 15:
                gz5 gz5Var = (gz5) obj6;
                if (((TLRPC.TL_error) obj5) == null && (yg1Var = (mz5Var = gz5Var.a.c).Z1) != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = mz5Var.h1;
                    ih1 ih1Var = yg1Var.a;
                    ArrayList arrayList2 = ih1Var.q0;
                    int size = arrayList2.size();
                    int i4 = ih1Var.F.h;
                    TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                    TLRPC.TL_channelAdminLogEventActionExportedInviteDelete tL_channelAdminLogEventActionExportedInviteDelete = new TLRPC.TL_channelAdminLogEventActionExportedInviteDelete();
                    tL_channelAdminLogEventActionExportedInviteDelete.invite = tL_chatInviteExported;
                    tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteDelete;
                    tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                    tL_channelAdminLogEvent.user_id = glc.h(ih1Var.getAccountInstance().a).n;
                    i = ((e) ih1Var).currentAccount;
                    if (new bb7(i, tL_channelAdminLogEvent, ih1Var.p0, ih1Var.o0, ih1Var.f, ih1Var.U, true).U != bc2.y) {
                        ih1Var.P0();
                        int size2 = arrayList2.size() - size;
                        if (size2 > 0) {
                            ih1Var.E0.N = true;
                            fh1 fh1Var = ih1Var.F;
                            fh1Var.p(fh1Var.h, size2);
                            ih1Var.Z0();
                        }
                        ih1Var.A0.remove(tL_chatInviteExported.link);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                n7 n7Var = (n7) obj5;
                ((xz5) obj6).r0(true);
                n7Var.requestFocus();
                bm.f3(new nz5(n7Var, (byte) 1));
                return;
            case 17:
                int i5 = JobInfoSchedulerService.a;
                ((JobInfoSchedulerService) obj6).jobFinished((JobParameters) obj5, false);
                return;
            case 18:
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", ((TLRPC.ChatFull) obj6).guard_bot_id);
                ((ub2) obj5).presentFragment(new ProfileActivity(bundle2, null));
                return;
            case 19:
                bm.g3(new i41((x36) obj6, (g71) obj5, (byte) 4), 150L);
                return;
            case 20:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj6;
                languageSelectActivity.e = (ArrayList) obj5;
                languageSelectActivity.c.f();
                return;
            case 21:
                LanguageSelectActivity languageSelectActivity2 = (LanguageSelectActivity) obj6;
                String str4 = (String) obj5;
                if (str4.trim().toLowerCase().length() == 0) {
                    bm.f3(new sj5(languageSelectActivity2, new ArrayList(), (byte) 20));
                    return;
                }
                System.currentTimeMillis();
                ArrayList arrayList3 = new ArrayList();
                int size3 = languageSelectActivity2.h.size();
                for (int i6 = 0; i6 < size3; i6++) {
                    fi6 fi6Var = (fi6) languageSelectActivity2.h.get(i6);
                    if (fi6Var.a.toLowerCase().startsWith(str4) || fi6Var.b.toLowerCase().startsWith(str4)) {
                        arrayList3.add(fi6Var);
                    }
                }
                int size4 = languageSelectActivity2.f.size();
                while (i2 < size4) {
                    fi6 fi6Var2 = (fi6) languageSelectActivity2.f.get(i2);
                    if (fi6Var2.a.toLowerCase().startsWith(str4) || fi6Var2.b.toLowerCase().startsWith(str4)) {
                        arrayList3.add(fi6Var2);
                    }
                    i2++;
                }
                bm.f3(new sj5(languageSelectActivity2, arrayList3, (byte) 20));
                return;
            case 22:
                LaunchActivity launchActivity2 = (LaunchActivity) obj6;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) obj5;
                String str5 = LaunchActivity.D1;
                mj7.s1(launchActivity2.P).k4(tL_chatInviteJoinResultWebView.users, false);
                kr0 b2 = kr0.b(launchActivity2.P);
                long j = tL_chatInviteJoinResultWebView.bot_id;
                b2.c(j, j, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            case 23:
                LaunchActivity launchActivity3 = (LaunchActivity) obj6;
                TLObject tLObject3 = (TLObject) obj5;
                String str6 = LaunchActivity.D1;
                if (tLObject3 instanceof TL_account.resolvedBusinessChatLinks) {
                    TL_account.resolvedBusinessChatLinks resolvedbusinesschatlinks = (TL_account.resolvedBusinessChatLinks) tLObject3;
                    mj7.s1(launchActivity3.P).k4(resolvedbusinesschatlinks.users, false);
                    mj7.s1(launchActivity3.P).d4(resolvedbusinesschatlinks.chats, false);
                    am7.a0(launchActivity3.P).q1(resolvedbusinesschatlinks.users, resolvedbusinesschatlinks.chats, true, true);
                    Bundle bundle3 = new Bundle();
                    TLRPC.Peer peer = resolvedbusinesschatlinks.peer;
                    if (peer instanceof TLRPC.TL_peerUser) {
                        bundle3.putLong("user_id", peer.user_id);
                    } else if ((peer instanceof TLRPC.TL_peerChat) || (peer instanceof TLRPC.TL_peerChannel)) {
                        bundle3.putLong("chat_id", peer.channel_id);
                    }
                    gw1 gw1Var = new gw1(bundle3);
                    gw1Var.Ka = resolvedbusinesschatlinks;
                    launchActivity3.u0(gw1Var, false, true);
                    return;
                }
                launchActivity3.F0(dk.K(launchActivity3, ii6.M0(2131752691, null), ii6.M0(2131752687, null)));
                return;
            case 24:
                String str7 = LaunchActivity.D1;
                dk.r0((x8) obj6, ii6.M0(2131753880, null), ii6.M0(2131751064, null) + "\n" + ((TLRPC.TL_error) obj5).text, null);
                return;
            case 25:
                String str8 = LaunchActivity.D1;
                ((LaunchActivity) obj6).k0((TL_account.Password) obj5);
                return;
            case 26:
                e41 e41Var = (e41) obj5;
                String str9 = LaunchActivity.D1;
                if (!((LaunchActivity) obj6).R && LaunchActivity.H1) {
                    e41Var.j();
                    return;
                }
                return;
            case 27:
                LaunchActivity launchActivity4 = (LaunchActivity) obj6;
                xf3 xf3Var = (xf3) obj5;
                String str10 = LaunchActivity.D1;
                launchActivity4.p0.getView().setVisibility(4);
                if (bm.R1()) {
                    ActionBarLayout actionBarLayout = launchActivity4.q0;
                    if (actionBarLayout != null && actionBarLayout.getView() != null && launchActivity4.q0.getView().getVisibility() == 0) {
                        launchActivity4.q0.getView().setVisibility(4);
                    }
                    ActionBarLayout actionBarLayout2 = launchActivity4.r0;
                    if (actionBarLayout2 != null && actionBarLayout2.getView() != null) {
                        launchActivity4.r0.getView().setVisibility(4);
                    }
                }
                if (xf3Var != null) {
                    xf3Var.run();
                    return;
                }
                return;
            case 28:
                String str11 = LaunchActivity.D1;
                ((LaunchActivity) obj6).t0((y0c) obj5);
                return;
            default:
                LaunchActivity launchActivity5 = (LaunchActivity) obj6;
                u11 u11Var = (u11) obj5;
                String str12 = LaunchActivity.D1;
                launchActivity5.P0 = null;
                launchActivity5.Q0 = null;
                launchActivity5.R0 = null;
                launchActivity5.S0 = null;
                launchActivity5.V0 = null;
                launchActivity5.T0 = null;
                if (u11Var != null) {
                    u11Var.b();
                    return;
                }
                return;
        }
    }
}
