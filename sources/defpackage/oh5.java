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
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
public final class oh5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public oh5(Object obj, Object obj2, byte b) {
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
        gx5 gx5Var;
        mg1 mg1Var;
        byte b = this.a;
        Object obj4 = null;
        boolean z = true;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                ph5 ph5Var = (ph5) obj6;
                String str = (String) obj5;
                ph5Var.h = str;
                qh5 qh5Var = ph5Var.r;
                if (qh5Var.O) {
                    TLRPC.TL_messages_searchEmojiStickerSets tL_messages_searchEmojiStickerSets = new TLRPC.TL_messages_searchEmojiStickerSets();
                    tL_messages_searchEmojiStickerSets.q = str;
                    tL_messages_searchStickerSets = tL_messages_searchEmojiStickerSets;
                } else {
                    TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets2 = new TLRPC.TL_messages_searchStickerSets();
                    tL_messages_searchStickerSets2.q = str;
                    tL_messages_searchStickerSets = tL_messages_searchStickerSets2;
                }
                ph5Var.n = qh5Var.getConnectionsManager().sendRequest(tL_messages_searchStickerSets, new oa5(ph5Var, str, str, (byte) 1), 66);
                return;
            case 1:
                rk5 rk5Var = (rk5) ((an0) obj6).c;
                ArrayList arrayList = rk5Var.h;
                arrayList.clear();
                arrayList.addAll((ArrayList) obj5);
                rk5Var.n = false;
                wa waVar = rk5Var.a;
                if (waVar != null) {
                    waVar.g3.O(true);
                    return;
                }
                return;
            case 2:
                xk5 xk5Var = (xk5) obj6;
                q4f.p(xk5Var.k);
                xk5Var.i.remove((String) obj5);
                if (xk5Var.m != null) {
                    xk5Var.e(-9223372036854775807L);
                    return;
                }
                return;
            case 3:
                yi4 yi4Var = ((yl5) obj6).c;
                Uri uri = ((yk5) obj5).y;
                kd3 kd3Var = (kd3) ((zk5) yi4Var.b).b.d.get(uri);
                if (kd3Var != null) {
                    kd3Var.e(uri, true);
                    return;
                }
                return;
            case 4:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj5;
                try {
                    taskCompletionSource.setResult(((iq5) obj6).a());
                    return;
                } catch (Exception e) {
                    taskCompletionSource.setException(e);
                    return;
                }
            case 5:
                pl.e3(new oh5(((kr5) obj6).h(), (Runnable) obj5, (byte) 6));
                return;
            case 6:
                Runnable runnable = (Runnable) obj5;
                ze4.L = (SparseArray) obj6;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 7:
                kr5 kr5Var = (kr5) obj6;
                kr5Var.B.add((br5) obj5);
                pl.e3(new ue4(kr5Var, (Object) null, 0, (byte) 4));
                return;
            case 8:
                xq5 xq5Var = (xq5) obj6;
                yq5 yq5Var = xq5Var.a;
                kr5 kr5Var2 = xq5Var.e;
                fr5 fr5Var = new fr5(kr5Var2, yq5Var, (String) obj5);
                yq5Var.t = fr5Var;
                kr5Var2.n.add(fr5Var);
                kr5Var2.R(false);
                return;
            case 9:
                zq5 zq5Var = (zq5) obj6;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj5;
                kr5 kr5Var3 = zq5Var.e;
                qq5 qq5Var = kr5Var3.e;
                yq5 yq5Var2 = zq5Var.c;
                if (bitmapDrawable instanceof u89) {
                    u89 u89Var = (u89) bitmapDrawable;
                    Object obj7 = (Drawable) qq5Var.i(yq5Var2.d);
                    if (obj7 == null) {
                        qq5Var.o(yq5Var2.d, u89Var);
                        obj3 = u89Var;
                    } else {
                        u89Var.y(false);
                        obj3 = obj7;
                    }
                    kr5Var3.D(yq5Var2.d);
                    obj = yq5Var2.d;
                    obj4 = obj3;
                } else if (bitmapDrawable instanceof tm) {
                    tm tmVar = (tm) bitmapDrawable;
                    if (tmVar.o0) {
                        String str2 = yq5Var2.d;
                        ThreadLocal threadLocal = kr5.I;
                        Object u = kr5Var3.u(str2);
                        if (u == null) {
                            qq5Var.o(yq5Var2.d, tmVar);
                            obj2 = tmVar;
                        } else {
                            tmVar.u();
                            obj2 = u;
                        }
                        kr5Var3.D(yq5Var2.d);
                        obj = yq5Var2.d;
                        obj4 = obj2;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else if (xq8.A(bitmapDrawable)) {
                    BitmapDrawable v = kr5Var3.v(yq5Var2.d);
                    if (v == null) {
                        if (yq5Var2.d.endsWith("_f")) {
                            kr5Var3.d.o(yq5Var2.d, bitmapDrawable);
                            z = false;
                        } else if (!yq5Var2.d.endsWith("_isc") && !yq5Var2.d.endsWith("_nocache") && bitmapDrawable.getBitmap().getWidth() <= pl.p * 80.0f && bitmapDrawable.getBitmap().getHeight() <= pl.p * 80.0f) {
                            kr5Var3.b.o(yq5Var2.d, bitmapDrawable);
                        } else if (!yq5Var2.d.endsWith("_nocache")) {
                            kr5Var3.c.o(yq5Var2.d, bitmapDrawable);
                        }
                    } else {
                        pl.y2(bitmapDrawable.getBitmap());
                        bitmapDrawable = v;
                    }
                    if (z) {
                        kr5Var3.D(yq5Var2.d);
                        obj4 = yq5Var2.d;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else {
                    obj = null;
                }
                kr5Var3.s.c(new ai4(zq5Var, obj4, obj, (byte) 26), yq5Var2.a ? 1L : 0L);
                return;
            case 10:
                ((jr5) obj6).d.v.remove((String) obj5);
                return;
            case 11:
                bs5 bs5Var = (bs5) obj6;
                Uri uri2 = (Uri) obj5;
                bs5Var.getClass();
                try {
                    LaunchActivity launchActivity = (LaunchActivity) bs5Var.a.getParentActivity();
                    if (launchActivity != 0) {
                        Bundle bundle = new Bundle();
                        if (uri2 != null) {
                            bundle.putParcelable("photoUri", uri2);
                        }
                        ?? eVar = new e(bundle);
                        eVar.e = false;
                        eVar.f = false;
                        eVar.c = bs5Var;
                        launchActivity.t0(eVar);
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    bs5Var.r(false, kr5.H(null, uri2, 800.0f, 800.0f, true), null);
                    return;
                }
            case 12:
                gx5 gx5Var2 = (gx5) obj6;
                TLObject tLObject = (TLObject) obj5;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        gx5Var2.i1.put(Long.valueOf(gx5Var2.h1.admin_id), (TLRPC.User) vector.objects.get(0));
                        gx5Var2.J1.f();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                ax5 ax5Var = (ax5) obj6;
                if (((TLRPC.TL_error) obj5) == null && (mg1Var = (gx5Var = ax5Var.a.c).Z1) != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = gx5Var.h1;
                    xg1 xg1Var = mg1Var.a;
                    ArrayList arrayList2 = xg1Var.q0;
                    int size = arrayList2.size();
                    int i = xg1Var.F.h;
                    TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                    TLRPC.TL_channelAdminLogEventActionExportedInviteDelete tL_channelAdminLogEventActionExportedInviteDelete = new TLRPC.TL_channelAdminLogEventActionExportedInviteDelete();
                    tL_channelAdminLogEventActionExportedInviteDelete.invite = tL_chatInviteExported;
                    tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteDelete;
                    tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                    tL_channelAdminLogEvent.user_id = nic.h(xg1Var.getAccountInstance().a).n;
                    if (new e97(xg1.A0(xg1Var), tL_channelAdminLogEvent, xg1Var.p0, xg1Var.o0, xg1Var.f, xg1Var.U, true).U >= 0) {
                        xg1Var.O0();
                        int size2 = arrayList2.size() - size;
                        if (size2 > 0) {
                            xg1Var.E0.N = true;
                            ug1 ug1Var = xg1Var.F;
                            ug1Var.p(ug1Var.h, size2);
                            xg1Var.Y0();
                        }
                        xg1Var.A0.remove(tL_chatInviteExported.link);
                        return;
                    }
                    return;
                }
                return;
            case 14:
                m7 m7Var = (m7) obj5;
                ((qx5) obj6).r0(true);
                m7Var.requestFocus();
                pl.e3(new hx5(m7Var, (byte) 1));
                return;
            case 15:
                int i2 = JobInfoSchedulerService.a;
                ((JobInfoSchedulerService) obj6).jobFinished((JobParameters) obj5, false);
                return;
            case 16:
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", ((TLRPC.ChatFull) obj6).guard_bot_id);
                ((jb2) obj5).presentFragment(new ProfileActivity(bundle2, null));
                return;
            case 17:
                pl.f3(new y31((q16) obj6, (t61) obj5, (byte) 3), 150L);
                return;
            case 18:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj6;
                languageSelectActivity.e = (ArrayList) obj5;
                languageSelectActivity.c.f();
                return;
            case 19:
                LanguageSelectActivity languageSelectActivity2 = (LanguageSelectActivity) obj6;
                String str3 = (String) obj5;
                if (str3.trim().toLowerCase().length() == 0) {
                    pl.e3(new oh5(languageSelectActivity2, new ArrayList(), (byte) 18));
                    return;
                }
                System.currentTimeMillis();
                ArrayList arrayList3 = new ArrayList();
                int size3 = languageSelectActivity2.h.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    xf6 xf6Var = (xf6) languageSelectActivity2.h.get(i3);
                    if (xf6Var.a.toLowerCase().startsWith(str3) || xf6Var.b.toLowerCase().startsWith(str3)) {
                        arrayList3.add(xf6Var);
                    }
                }
                int size4 = languageSelectActivity2.f.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    xf6 xf6Var2 = (xf6) languageSelectActivity2.f.get(i4);
                    if (xf6Var2.a.toLowerCase().startsWith(str3) || xf6Var2.b.toLowerCase().startsWith(str3)) {
                        arrayList3.add(xf6Var2);
                    }
                }
                pl.e3(new oh5(languageSelectActivity2, arrayList3, (byte) 18));
                return;
            case 20:
                LaunchActivity launchActivity2 = (LaunchActivity) obj6;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) obj5;
                String str4 = LaunchActivity.C1;
                kh7.s1(launchActivity2.P).k4(tL_chatInviteJoinResultWebView.users, false);
                zq0 b2 = zq0.b(launchActivity2.P);
                long j = tL_chatInviteJoinResultWebView.bot_id;
                b2.c(j, j, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            case 21:
                String str5 = LaunchActivity.C1;
                rj.r0((v8) obj6, ag6.M0(2131753879, null), ag6.M0(2131751062, null) + "\n" + ((TLRPC.TL_error) obj5).text, null);
                return;
            case 22:
                u31 u31Var = (u31) obj5;
                String str6 = LaunchActivity.C1;
                if (!((LaunchActivity) obj6).R && LaunchActivity.G1) {
                    u31Var.j();
                    return;
                }
                return;
            case 23:
                String str7 = LaunchActivity.C1;
                ((LaunchActivity) obj6).k0((TL_account.Password) obj5);
                return;
            case 24:
                LaunchActivity launchActivity3 = (LaunchActivity) obj6;
                bf3 bf3Var = (bf3) obj5;
                String str8 = LaunchActivity.C1;
                launchActivity3.p0.getView().setVisibility(4);
                if (pl.Q1()) {
                    ActionBarLayout actionBarLayout = launchActivity3.q0;
                    if (actionBarLayout != null && actionBarLayout.getView() != null && launchActivity3.q0.getView().getVisibility() == 0) {
                        launchActivity3.q0.getView().setVisibility(4);
                    }
                    ActionBarLayout actionBarLayout2 = launchActivity3.r0;
                    if (actionBarLayout2 != null && actionBarLayout2.getView() != null) {
                        launchActivity3.r0.getView().setVisibility(4);
                    }
                }
                if (bf3Var != null) {
                    bf3Var.run();
                    return;
                }
                return;
            case 25:
                String str9 = LaunchActivity.C1;
                ((LaunchActivity) obj6).t0((cyb) obj5);
                return;
            case 26:
                LaunchActivity launchActivity4 = (LaunchActivity) obj6;
                k11 k11Var = (k11) obj5;
                String str10 = LaunchActivity.C1;
                launchActivity4.P0 = null;
                launchActivity4.Q0 = null;
                launchActivity4.R0 = null;
                launchActivity4.S0 = null;
                launchActivity4.V0 = null;
                launchActivity4.T0 = null;
                if (k11Var != null) {
                    k11Var.b();
                    return;
                }
                return;
            case 27:
                k11 k11Var2 = (k11) obj6;
                qd qdVar = (qd) obj5;
                String str11 = LaunchActivity.C1;
                if (k11Var2 != null) {
                    k11Var2.b();
                }
                qdVar.dismiss();
                return;
            case 28:
                LaunchActivity launchActivity5 = (LaunchActivity) obj6;
                String str12 = (String) obj5;
                String str13 = LaunchActivity.C1;
                if (!launchActivity5.p0.getFragmentStack().isEmpty()) {
                    launchActivity5.p0.getFragmentStack().get(0).presentFragment(new PremiumPreviewFragment(0, Uri.parse(str12).getQueryParameter("ref")));
                    return;
                }
                return;
            default:
                LaunchActivity launchActivity6 = (LaunchActivity) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                String str14 = LaunchActivity.C1;
                if (tLObject2 instanceof TL_account.resolvedBusinessChatLinks) {
                    TL_account.resolvedBusinessChatLinks resolvedbusinesschatlinks = (TL_account.resolvedBusinessChatLinks) tLObject2;
                    kh7.s1(launchActivity6.P).k4(resolvedbusinesschatlinks.users, false);
                    kh7.s1(launchActivity6.P).d4(resolvedbusinesschatlinks.chats, false);
                    ak7.a0(launchActivity6.P).o1(resolvedbusinesschatlinks.users, resolvedbusinesschatlinks.chats, true, true);
                    Bundle bundle3 = new Bundle();
                    TLRPC.Peer peer = resolvedbusinesschatlinks.peer;
                    if (peer instanceof TLRPC.TL_peerUser) {
                        bundle3.putLong("user_id", peer.user_id);
                    } else if ((peer instanceof TLRPC.TL_peerChat) || (peer instanceof TLRPC.TL_peerChannel)) {
                        bundle3.putLong("chat_id", peer.channel_id);
                    }
                    bw1 bw1Var = new bw1(bundle3);
                    bw1Var.Ha = resolvedbusinesschatlinks;
                    launchActivity6.u0(bw1Var, false, true);
                    return;
                }
                launchActivity6.F0(rj.K(launchActivity6, ag6.M0(2131752689, null), ag6.M0(2131752685, null)));
                return;
        }
    }
}
