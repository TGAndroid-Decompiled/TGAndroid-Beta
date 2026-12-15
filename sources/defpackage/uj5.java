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
public final class uj5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public uj5(Object obj, Object obj2, byte b) {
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
        oz5 oz5Var;
        yg1 yg1Var;
        byte b = this.a;
        Object obj4 = null;
        int i = 0;
        int i2 = 1;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                TLObject tLObject = (TLObject) obj5;
                zj5 zj5Var = ((vj5) obj6).a.h;
                if (tLObject != null) {
                    zj5Var.j0((TLRPC.TL_messages_stickerSet) tLObject);
                    return;
                } else {
                    zj5Var.j0(null);
                    return;
                }
            case 1:
                vj5 vj5Var = (vj5) obj6;
                String str = (String) obj5;
                wj5 wj5Var = vj5Var.a;
                wj5Var.e = str;
                TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                tL_inputStickerSetShortName.short_name = str;
                wj5Var.c = wj5Var.h.getConnectionsManager().sendRequest(tL_messages_getStickerSet, new oz3(vj5Var, str, (byte) 10), 66);
                return;
            case 2:
                yj5 yj5Var = (yj5) obj6;
                String str2 = (String) obj5;
                yj5Var.h = str2;
                zj5 zj5Var2 = yj5Var.r;
                if (zj5Var2.O) {
                    TLRPC.TL_messages_searchEmojiStickerSets tL_messages_searchEmojiStickerSets = new TLRPC.TL_messages_searchEmojiStickerSets();
                    tL_messages_searchEmojiStickerSets.q = str2;
                    tL_messages_searchStickerSets = tL_messages_searchEmojiStickerSets;
                } else {
                    TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets2 = new TLRPC.TL_messages_searchStickerSets();
                    tL_messages_searchStickerSets2.q = str2;
                    tL_messages_searchStickerSets = tL_messages_searchStickerSets2;
                }
                yj5Var.n = zj5Var2.getConnectionsManager().sendRequest(tL_messages_searchStickerSets, new zc5(yj5Var, str2, str2, (byte) 1), 66);
                return;
            case 3:
                an5 an5Var = (an5) ((ln0) obj6).c;
                ArrayList arrayList = an5Var.h;
                arrayList.clear();
                arrayList.addAll((ArrayList) obj5);
                an5Var.n = false;
                za zaVar = an5Var.a;
                if (zaVar != null) {
                    zaVar.h3.O(true);
                    return;
                }
                return;
            case 4:
                gn5 gn5Var = (gn5) obj6;
                o7f.p(gn5Var.k);
                gn5Var.i.remove((String) obj5);
                if (gn5Var.m != null) {
                    gn5Var.e(-9223372036854775807L);
                    return;
                }
                return;
            case 5:
                xl4 xl4Var = ((ho5) obj6).c;
                Uri uri = ((hn5) obj5).y;
                he3 he3Var = (he3) ((in5) xl4Var.b).b.d.get(uri);
                if (he3Var != null) {
                    he3Var.e(uri, true);
                    return;
                }
                return;
            case 6:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj5;
                try {
                    taskCompletionSource.setResult(((ss5) obj6).a());
                    return;
                } catch (Exception e) {
                    taskCompletionSource.setException(e);
                    return;
                }
            case 7:
                bm.f3(new uj5(((ut5) obj6).h(), (Runnable) obj5, (byte) 8));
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
                ut5 ut5Var = (ut5) obj6;
                ut5Var.B.add((lt5) obj5);
                bm.f3(new sf4(ut5Var, (Object) null, 0, (byte) 4));
                return;
            case 10:
                ht5 ht5Var = (ht5) obj6;
                it5 it5Var = ht5Var.a;
                ut5 ut5Var2 = ht5Var.e;
                pt5 pt5Var = new pt5(ut5Var2, it5Var, (String) obj5);
                it5Var.t = pt5Var;
                ut5Var2.n.add(pt5Var);
                ut5Var2.R(false);
                return;
            case 11:
                jt5 jt5Var = (jt5) obj6;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj5;
                ut5 ut5Var3 = jt5Var.e;
                at5 at5Var = ut5Var3.e;
                it5 it5Var2 = jt5Var.c;
                if (bitmapDrawable instanceof gb9) {
                    gb9 gb9Var = (gb9) bitmapDrawable;
                    Object obj7 = (Drawable) at5Var.i(it5Var2.d);
                    if (obj7 == null) {
                        at5Var.o(it5Var2.d, gb9Var);
                        obj3 = gb9Var;
                    } else {
                        gb9Var.y(false);
                        obj3 = obj7;
                    }
                    ut5Var3.D(it5Var2.d);
                    obj = it5Var2.d;
                    obj4 = obj3;
                } else if (bitmapDrawable instanceof fn) {
                    fn fnVar = (fn) bitmapDrawable;
                    if (fnVar.o0) {
                        String str3 = it5Var2.d;
                        ThreadLocal threadLocal = ut5.I;
                        Object u = ut5Var3.u(str3);
                        if (u == null) {
                            at5Var.o(it5Var2.d, fnVar);
                            obj2 = fnVar;
                        } else {
                            fnVar.u();
                            obj2 = u;
                        }
                        ut5Var3.D(it5Var2.d);
                        obj = it5Var2.d;
                        obj4 = obj2;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else if (ft8.B(bitmapDrawable)) {
                    BitmapDrawable v = ut5Var3.v(it5Var2.d);
                    if (v == null) {
                        if (it5Var2.d.endsWith("_f")) {
                            ut5Var3.d.o(it5Var2.d, bitmapDrawable);
                        } else {
                            if (!it5Var2.d.endsWith("_isc") && !it5Var2.d.endsWith("_nocache") && bitmapDrawable.getBitmap().getWidth() <= bm.p * 80.0f && bitmapDrawable.getBitmap().getHeight() <= bm.p * 80.0f) {
                                ut5Var3.b.o(it5Var2.d, bitmapDrawable);
                            } else if (!it5Var2.d.endsWith("_nocache")) {
                                ut5Var3.c.o(it5Var2.d, bitmapDrawable);
                            }
                            i = 1;
                        }
                        i2 = i;
                    } else {
                        bm.z2(bitmapDrawable.getBitmap());
                        bitmapDrawable = v;
                    }
                    if (i2 != 0) {
                        ut5Var3.D(it5Var2.d);
                        obj4 = it5Var2.d;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else {
                    obj = null;
                }
                ut5Var3.s.c(new pj4(jt5Var, obj4, obj, (byte) 24), it5Var2.a ? 1L : 0L);
                return;
            case 12:
                ((tt5) obj6).d.v.remove((String) obj5);
                return;
            case 13:
                lu5 lu5Var = (lu5) obj6;
                Uri uri2 = (Uri) obj5;
                lu5Var.getClass();
                try {
                    LaunchActivity launchActivity = (LaunchActivity) lu5Var.a.getParentActivity();
                    if (launchActivity != 0) {
                        Bundle bundle = new Bundle();
                        if (uri2 != null) {
                            bundle.putParcelable("photoUri", uri2);
                        }
                        ?? eVar = new e(bundle);
                        eVar.e = false;
                        eVar.f = false;
                        eVar.c = lu5Var;
                        launchActivity.t0(eVar);
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    lu5Var.r(false, ut5.H(null, uri2, 800.0f, 800.0f, true), null);
                    return;
                }
            case 14:
                oz5 oz5Var2 = (oz5) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                if (tLObject2 instanceof Vector) {
                    Vector vector = (Vector) tLObject2;
                    if (!vector.objects.isEmpty()) {
                        oz5Var2.i1.put(Long.valueOf(oz5Var2.h1.admin_id), (TLRPC.User) vector.objects.get(0));
                        oz5Var2.J1.f();
                        return;
                    }
                    return;
                }
                return;
            case 15:
                iz5 iz5Var = (iz5) obj6;
                if (((TLRPC.TL_error) obj5) == null && (yg1Var = (oz5Var = iz5Var.a.c).Z1) != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = oz5Var.h1;
                    ih1 ih1Var = yg1Var.a;
                    ArrayList arrayList2 = ih1Var.q0;
                    int size = arrayList2.size();
                    int i3 = ih1Var.F.h;
                    TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                    TLRPC.TL_channelAdminLogEventActionExportedInviteDelete tL_channelAdminLogEventActionExportedInviteDelete = new TLRPC.TL_channelAdminLogEventActionExportedInviteDelete();
                    tL_channelAdminLogEventActionExportedInviteDelete.invite = tL_chatInviteExported;
                    tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteDelete;
                    tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                    tL_channelAdminLogEvent.user_id = ilc.h(ih1Var.getAccountInstance().a).n;
                    if (new db7(ih1.B0(ih1Var), tL_channelAdminLogEvent, ih1Var.p0, ih1Var.o0, ih1Var.f, ih1Var.U, true).U != bc2.y) {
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
                ((zz5) obj6).r0(true);
                n7Var.requestFocus();
                bm.f3(new pz5(n7Var, (byte) 1));
                return;
            case 17:
                int i4 = JobInfoSchedulerService.a;
                ((JobInfoSchedulerService) obj6).jobFinished((JobParameters) obj5, false);
                return;
            case 18:
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", ((TLRPC.ChatFull) obj6).guard_bot_id);
                ((ub2) obj5).presentFragment(new ProfileActivity(bundle2, null));
                return;
            case 19:
                bm.g3(new i41((z36) obj6, (g71) obj5, (byte) 4), 150L);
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
                    bm.f3(new uj5(languageSelectActivity2, new ArrayList(), (byte) 20));
                    return;
                }
                System.currentTimeMillis();
                ArrayList arrayList3 = new ArrayList();
                int size3 = languageSelectActivity2.h.size();
                for (int i5 = 0; i5 < size3; i5++) {
                    hi6 hi6Var = (hi6) languageSelectActivity2.h.get(i5);
                    if (hi6Var.a.toLowerCase().startsWith(str4) || hi6Var.b.toLowerCase().startsWith(str4)) {
                        arrayList3.add(hi6Var);
                    }
                }
                int size4 = languageSelectActivity2.f.size();
                while (i < size4) {
                    hi6 hi6Var2 = (hi6) languageSelectActivity2.f.get(i);
                    if (hi6Var2.a.toLowerCase().startsWith(str4) || hi6Var2.b.toLowerCase().startsWith(str4)) {
                        arrayList3.add(hi6Var2);
                    }
                    i++;
                }
                bm.f3(new uj5(languageSelectActivity2, arrayList3, (byte) 20));
                return;
            case 22:
                LaunchActivity launchActivity2 = (LaunchActivity) obj6;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) obj5;
                String str5 = LaunchActivity.D1;
                oj7.s1(launchActivity2.P).k4(tL_chatInviteJoinResultWebView.users, false);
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
                    oj7.s1(launchActivity3.P).k4(resolvedbusinesschatlinks.users, false);
                    oj7.s1(launchActivity3.P).d4(resolvedbusinesschatlinks.chats, false);
                    cm7.a0(launchActivity3.P).q1(resolvedbusinesschatlinks.users, resolvedbusinesschatlinks.chats, true, true);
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
                launchActivity3.F0(dk.K(launchActivity3, ki6.M0(2131752691, null), ki6.M0(2131752687, null)));
                return;
            case 24:
                String str7 = LaunchActivity.D1;
                dk.r0((x8) obj6, ki6.M0(2131753880, null), ki6.M0(2131751064, null) + "\n" + ((TLRPC.TL_error) obj5).text, null);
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
                ((LaunchActivity) obj6).t0((a1c) obj5);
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
