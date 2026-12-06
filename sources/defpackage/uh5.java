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
public final class uh5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public uh5(Object obj, Object obj2, byte b) {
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
        lx5 lx5Var;
        sg1 sg1Var;
        byte b = this.a;
        Object obj4 = null;
        boolean z = true;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                vh5 vh5Var = (vh5) obj6;
                String str = (String) obj5;
                vh5Var.h = str;
                wh5 wh5Var = vh5Var.r;
                if (wh5Var.O) {
                    TLRPC.TL_messages_searchEmojiStickerSets tL_messages_searchEmojiStickerSets = new TLRPC.TL_messages_searchEmojiStickerSets();
                    tL_messages_searchEmojiStickerSets.q = str;
                    tL_messages_searchStickerSets = tL_messages_searchEmojiStickerSets;
                } else {
                    TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets2 = new TLRPC.TL_messages_searchStickerSets();
                    tL_messages_searchStickerSets2.q = str;
                    tL_messages_searchStickerSets = tL_messages_searchStickerSets2;
                }
                vh5Var.n = wh5Var.getConnectionsManager().sendRequest(tL_messages_searchStickerSets, new ua5(vh5Var, str, str, (byte) 1), 66);
                return;
            case 1:
                xk5 xk5Var = (xk5) ((fn0) obj6).c;
                ArrayList arrayList = xk5Var.h;
                arrayList.clear();
                arrayList.addAll((ArrayList) obj5);
                xk5Var.n = false;
                ya yaVar = xk5Var.a;
                if (yaVar != null) {
                    yaVar.h3.O(true);
                    return;
                }
                return;
            case 2:
                dl5 dl5Var = (dl5) obj6;
                u4f.p(dl5Var.k);
                dl5Var.i.remove((String) obj5);
                if (dl5Var.m != null) {
                    dl5Var.e(-9223372036854775807L);
                    return;
                }
                return;
            case 3:
                kt4 kt4Var = ((em5) obj6).c;
                Uri uri = ((el5) obj5).y;
                qd3 qd3Var = (qd3) ((fl5) kt4Var.b).b.d.get(uri);
                if (qd3Var != null) {
                    qd3Var.e(uri, true);
                    return;
                }
                return;
            case 4:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj5;
                try {
                    taskCompletionSource.setResult(((pq5) obj6).a());
                    return;
                } catch (Exception e) {
                    taskCompletionSource.setException(e);
                    return;
                }
            case 5:
                ul.e3(new uh5(((rr5) obj6).h(), (Runnable) obj5, (byte) 6));
                return;
            case 6:
                Runnable runnable = (Runnable) obj5;
                df4.L = (SparseArray) obj6;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 7:
                rr5 rr5Var = (rr5) obj6;
                rr5Var.B.add((ir5) obj5);
                ul.e3(new ye4(rr5Var, (Object) null, 0, (byte) 4));
                return;
            case 8:
                er5 er5Var = (er5) obj6;
                fr5 fr5Var = er5Var.a;
                rr5 rr5Var2 = er5Var.e;
                mr5 mr5Var = new mr5(rr5Var2, fr5Var, (String) obj5);
                fr5Var.t = mr5Var;
                rr5Var2.n.add(mr5Var);
                rr5Var2.R(false);
                return;
            case 9:
                gr5 gr5Var = (gr5) obj6;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj5;
                rr5 rr5Var3 = gr5Var.e;
                xq5 xq5Var = rr5Var3.e;
                fr5 fr5Var2 = gr5Var.c;
                if (bitmapDrawable instanceof d99) {
                    d99 d99Var = (d99) bitmapDrawable;
                    Object obj7 = (Drawable) xq5Var.i(fr5Var2.d);
                    if (obj7 == null) {
                        xq5Var.o(fr5Var2.d, d99Var);
                        obj3 = d99Var;
                    } else {
                        d99Var.y(false);
                        obj3 = obj7;
                    }
                    rr5Var3.D(fr5Var2.d);
                    obj = fr5Var2.d;
                    obj4 = obj3;
                } else if (bitmapDrawable instanceof ym) {
                    ym ymVar = (ym) bitmapDrawable;
                    if (ymVar.o0) {
                        String str2 = fr5Var2.d;
                        ThreadLocal threadLocal = rr5.I;
                        Object u = rr5Var3.u(str2);
                        if (u == null) {
                            xq5Var.o(fr5Var2.d, ymVar);
                            obj2 = ymVar;
                        } else {
                            ymVar.u();
                            obj2 = u;
                        }
                        rr5Var3.D(fr5Var2.d);
                        obj = fr5Var2.d;
                        obj4 = obj2;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else if (er8.A(bitmapDrawable)) {
                    BitmapDrawable v = rr5Var3.v(fr5Var2.d);
                    if (v == null) {
                        if (fr5Var2.d.endsWith("_f")) {
                            rr5Var3.d.o(fr5Var2.d, bitmapDrawable);
                            z = false;
                        } else if (!fr5Var2.d.endsWith("_isc") && !fr5Var2.d.endsWith("_nocache") && bitmapDrawable.getBitmap().getWidth() <= ul.p * 80.0f && bitmapDrawable.getBitmap().getHeight() <= ul.p * 80.0f) {
                            rr5Var3.b.o(fr5Var2.d, bitmapDrawable);
                        } else if (!fr5Var2.d.endsWith("_nocache")) {
                            rr5Var3.c.o(fr5Var2.d, bitmapDrawable);
                        }
                    } else {
                        ul.y2(bitmapDrawable.getBitmap());
                        bitmapDrawable = v;
                    }
                    if (z) {
                        rr5Var3.D(fr5Var2.d);
                        obj4 = fr5Var2.d;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else {
                    obj = null;
                }
                rr5Var3.s.c(new ei4(gr5Var, obj4, obj, (byte) 26), fr5Var2.a ? 1L : 0L);
                return;
            case 10:
                ((qr5) obj6).d.v.remove((String) obj5);
                return;
            case 11:
                is5 is5Var = (is5) obj6;
                Uri uri2 = (Uri) obj5;
                is5Var.getClass();
                try {
                    LaunchActivity launchActivity = (LaunchActivity) is5Var.a.getParentActivity();
                    if (launchActivity != 0) {
                        Bundle bundle = new Bundle();
                        if (uri2 != null) {
                            bundle.putParcelable("photoUri", uri2);
                        }
                        ?? eVar = new e(bundle);
                        eVar.e = false;
                        eVar.f = false;
                        eVar.c = is5Var;
                        launchActivity.t0(eVar);
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    is5Var.r(false, rr5.H(null, uri2, 800.0f, 800.0f, true), null);
                    return;
                }
            case 12:
                lx5 lx5Var2 = (lx5) obj6;
                TLObject tLObject = (TLObject) obj5;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        lx5Var2.i1.put(Long.valueOf(lx5Var2.h1.admin_id), (TLRPC.User) vector.objects.get(0));
                        lx5Var2.J1.f();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                fx5 fx5Var = (fx5) obj6;
                if (((TLRPC.TL_error) obj5) == null && (sg1Var = (lx5Var = fx5Var.a.c).Z1) != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = lx5Var.h1;
                    dh1 dh1Var = sg1Var.a;
                    ArrayList arrayList2 = dh1Var.q0;
                    int size = arrayList2.size();
                    int i = dh1Var.F.h;
                    TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                    TLRPC.TL_channelAdminLogEventActionExportedInviteDelete tL_channelAdminLogEventActionExportedInviteDelete = new TLRPC.TL_channelAdminLogEventActionExportedInviteDelete();
                    tL_channelAdminLogEventActionExportedInviteDelete.invite = tL_chatInviteExported;
                    tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteDelete;
                    tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                    tL_channelAdminLogEvent.user_id = uic.h(dh1Var.getAccountInstance().a).n;
                    if (new k97(dh1.A0(dh1Var), tL_channelAdminLogEvent, dh1Var.p0, dh1Var.o0, dh1Var.f, dh1Var.U, true).U >= 0) {
                        dh1Var.O0();
                        int size2 = arrayList2.size() - size;
                        if (size2 > 0) {
                            dh1Var.E0.N = true;
                            ah1 ah1Var = dh1Var.F;
                            ah1Var.p(ah1Var.h, size2);
                            dh1Var.Y0();
                        }
                        dh1Var.A0.remove(tL_chatInviteExported.link);
                        return;
                    }
                    return;
                }
                return;
            case 14:
                n7 n7Var = (n7) obj5;
                ((vx5) obj6).r0(true);
                n7Var.requestFocus();
                ul.e3(new mx5(n7Var, (byte) 1));
                return;
            case 15:
                int i2 = JobInfoSchedulerService.a;
                ((JobInfoSchedulerService) obj6).jobFinished((JobParameters) obj5, false);
                return;
            case 16:
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", ((TLRPC.ChatFull) obj6).guard_bot_id);
                ((ob2) obj5).presentFragment(new ProfileActivity(bundle2, null));
                return;
            case 17:
                ul.f3(new d41((v16) obj6, (y61) obj5, (byte) 3), 150L);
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
                    ul.e3(new uh5(languageSelectActivity2, new ArrayList(), (byte) 18));
                    return;
                }
                System.currentTimeMillis();
                ArrayList arrayList3 = new ArrayList();
                int size3 = languageSelectActivity2.h.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    cg6 cg6Var = (cg6) languageSelectActivity2.h.get(i3);
                    if (cg6Var.a.toLowerCase().startsWith(str3) || cg6Var.b.toLowerCase().startsWith(str3)) {
                        arrayList3.add(cg6Var);
                    }
                }
                int size4 = languageSelectActivity2.f.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    cg6 cg6Var2 = (cg6) languageSelectActivity2.f.get(i4);
                    if (cg6Var2.a.toLowerCase().startsWith(str3) || cg6Var2.b.toLowerCase().startsWith(str3)) {
                        arrayList3.add(cg6Var2);
                    }
                }
                ul.e3(new uh5(languageSelectActivity2, arrayList3, (byte) 18));
                return;
            case 20:
                LaunchActivity launchActivity2 = (LaunchActivity) obj6;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) obj5;
                String str4 = LaunchActivity.C1;
                qh7.s1(launchActivity2.P).k4(tL_chatInviteJoinResultWebView.users, false);
                er0 b2 = er0.b(launchActivity2.P);
                long j = tL_chatInviteJoinResultWebView.bot_id;
                b2.c(j, j, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            case 21:
                String str5 = LaunchActivity.C1;
                xj.r0((w8) obj6, fg6.M0(2131753879, null), fg6.M0(2131751063, null) + "\n" + ((TLRPC.TL_error) obj5).text, null);
                return;
            case 22:
                z31 z31Var = (z31) obj5;
                String str6 = LaunchActivity.C1;
                if (!((LaunchActivity) obj6).R && LaunchActivity.G1) {
                    z31Var.j();
                    return;
                }
                return;
            case 23:
                String str7 = LaunchActivity.C1;
                ((LaunchActivity) obj6).k0((TL_account.Password) obj5);
                return;
            case 24:
                LaunchActivity launchActivity3 = (LaunchActivity) obj6;
                hf3 hf3Var = (hf3) obj5;
                String str8 = LaunchActivity.C1;
                launchActivity3.p0.getView().setVisibility(4);
                if (ul.Q1()) {
                    ActionBarLayout actionBarLayout = launchActivity3.q0;
                    if (actionBarLayout != null && actionBarLayout.getView() != null && launchActivity3.q0.getView().getVisibility() == 0) {
                        launchActivity3.q0.getView().setVisibility(4);
                    }
                    ActionBarLayout actionBarLayout2 = launchActivity3.r0;
                    if (actionBarLayout2 != null && actionBarLayout2.getView() != null) {
                        launchActivity3.r0.getView().setVisibility(4);
                    }
                }
                if (hf3Var != null) {
                    hf3Var.run();
                    return;
                }
                return;
            case 25:
                String str9 = LaunchActivity.C1;
                ((LaunchActivity) obj6).t0((jyb) obj5);
                return;
            case 26:
                LaunchActivity launchActivity4 = (LaunchActivity) obj6;
                p11 p11Var = (p11) obj5;
                String str10 = LaunchActivity.C1;
                launchActivity4.P0 = null;
                launchActivity4.Q0 = null;
                launchActivity4.R0 = null;
                launchActivity4.S0 = null;
                launchActivity4.V0 = null;
                launchActivity4.T0 = null;
                if (p11Var != null) {
                    p11Var.b();
                    return;
                }
                return;
            case 27:
                p11 p11Var2 = (p11) obj6;
                wd wdVar = (wd) obj5;
                String str11 = LaunchActivity.C1;
                if (p11Var2 != null) {
                    p11Var2.b();
                }
                wdVar.dismiss();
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
                    qh7.s1(launchActivity6.P).k4(resolvedbusinesschatlinks.users, false);
                    qh7.s1(launchActivity6.P).d4(resolvedbusinesschatlinks.chats, false);
                    gk7.a0(launchActivity6.P).o1(resolvedbusinesschatlinks.users, resolvedbusinesschatlinks.chats, true, true);
                    Bundle bundle3 = new Bundle();
                    TLRPC.Peer peer = resolvedbusinesschatlinks.peer;
                    if (peer instanceof TLRPC.TL_peerUser) {
                        bundle3.putLong("user_id", peer.user_id);
                    } else if ((peer instanceof TLRPC.TL_peerChat) || (peer instanceof TLRPC.TL_peerChannel)) {
                        bundle3.putLong("chat_id", peer.channel_id);
                    }
                    gw1 gw1Var = new gw1(bundle3);
                    gw1Var.Ha = resolvedbusinesschatlinks;
                    launchActivity6.u0(gw1Var, false, true);
                    return;
                }
                launchActivity6.F0(xj.K(launchActivity6, fg6.M0(2131752690, null), fg6.M0(2131752686, null)));
                return;
        }
    }
}
