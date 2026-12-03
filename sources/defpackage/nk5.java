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
public final class nk5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public nk5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        Object obj;
        Object obj2;
        Object obj3;
        ww5 ww5Var;
        mg1 mg1Var;
        int i;
        byte b = this.a;
        Object obj4 = null;
        boolean z = true;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                ok5 ok5Var = (ok5) obj6;
                v2f.p(ok5Var.k);
                ok5Var.i.remove((String) obj5);
                if (ok5Var.m != null) {
                    ok5Var.e(-9223372036854775807L);
                    return;
                }
                return;
            case 1:
                bo4 bo4Var = ((pl5) obj6).c;
                Uri uri = ((pk5) obj5).y;
                kd3 kd3Var = (kd3) ((qk5) bo4Var.b).b.d.get(uri);
                if (kd3Var != null) {
                    kd3Var.e(uri, true);
                    return;
                }
                return;
            case 2:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj5;
                try {
                    taskCompletionSource.setResult(((zp5) obj6).a());
                    return;
                } catch (Exception e) {
                    taskCompletionSource.setException(e);
                    return;
                }
            case 3:
                ol.d3(new nk5(((br5) obj6).h(), (Runnable) obj5, (byte) 4));
                return;
            case 4:
                Runnable runnable = (Runnable) obj5;
                pe4.L = (SparseArray) obj6;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 5:
                br5 br5Var = (br5) obj6;
                br5Var.B.add((sq5) obj5);
                ol.d3(new ke4(br5Var, (Object) null, 0, (byte) 4));
                return;
            case 6:
                oq5 oq5Var = (oq5) obj6;
                pq5 pq5Var = oq5Var.a;
                br5 br5Var2 = oq5Var.e;
                wq5 wq5Var = new wq5(br5Var2, pq5Var, (String) obj5);
                pq5Var.t = wq5Var;
                br5Var2.n.add(wq5Var);
                br5Var2.R(false);
                return;
            case 7:
                qq5 qq5Var = (qq5) obj6;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj5;
                br5 br5Var3 = qq5Var.e;
                hq5 hq5Var = br5Var3.e;
                pq5 pq5Var2 = qq5Var.c;
                if (bitmapDrawable instanceof k79) {
                    k79 k79Var = (k79) bitmapDrawable;
                    Object obj7 = (Drawable) hq5Var.i(pq5Var2.d);
                    if (obj7 == null) {
                        hq5Var.o(pq5Var2.d, k79Var);
                        obj3 = k79Var;
                    } else {
                        k79Var.y(false);
                        obj3 = obj7;
                    }
                    br5Var3.D(pq5Var2.d);
                    obj = pq5Var2.d;
                    obj4 = obj3;
                } else if (bitmapDrawable instanceof sm) {
                    sm smVar = (sm) bitmapDrawable;
                    if (smVar.o0) {
                        String str = pq5Var2.d;
                        ThreadLocal threadLocal = br5.I;
                        Object u = br5Var3.u(str);
                        if (u == null) {
                            hq5Var.o(pq5Var2.d, smVar);
                            obj2 = smVar;
                        } else {
                            smVar.u();
                            obj2 = u;
                        }
                        br5Var3.D(pq5Var2.d);
                        obj = pq5Var2.d;
                        obj4 = obj2;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else if (np8.A(bitmapDrawable)) {
                    BitmapDrawable v = br5Var3.v(pq5Var2.d);
                    if (v == null) {
                        if (pq5Var2.d.endsWith("_f")) {
                            br5Var3.d.o(pq5Var2.d, bitmapDrawable);
                            z = false;
                        } else if (!pq5Var2.d.endsWith("_isc") && !pq5Var2.d.endsWith("_nocache") && bitmapDrawable.getBitmap().getWidth() <= ol.p * 80.0f && bitmapDrawable.getBitmap().getHeight() <= ol.p * 80.0f) {
                            br5Var3.b.o(pq5Var2.d, bitmapDrawable);
                        } else if (!pq5Var2.d.endsWith("_nocache")) {
                            br5Var3.c.o(pq5Var2.d, bitmapDrawable);
                        }
                    } else {
                        ol.x2(bitmapDrawable.getBitmap());
                        bitmapDrawable = v;
                    }
                    if (z) {
                        br5Var3.D(pq5Var2.d);
                        obj4 = pq5Var2.d;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else {
                    obj = null;
                }
                br5Var3.s.d(new oh4(qq5Var, obj4, obj, (byte) 26), pq5Var2.a ? 1L : 0L);
                return;
            case 8:
                ((ar5) obj6).d.v.remove((String) obj5);
                return;
            case 9:
                sr5 sr5Var = (sr5) obj6;
                Uri uri2 = (Uri) obj5;
                sr5Var.getClass();
                try {
                    LaunchActivity launchActivity = (LaunchActivity) sr5Var.a.getParentActivity();
                    if (launchActivity != 0) {
                        Bundle bundle = new Bundle();
                        if (uri2 != null) {
                            bundle.putParcelable("photoUri", uri2);
                        }
                        ?? eVar = new e(bundle);
                        eVar.e = false;
                        eVar.f = false;
                        eVar.c = sr5Var;
                        launchActivity.t0(eVar);
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    ue4.g(e2, true);
                    sr5Var.r(false, br5.H(null, uri2, 800.0f, 800.0f, true), null);
                    return;
                }
            case 10:
                ww5 ww5Var2 = (ww5) obj6;
                TLObject tLObject = (TLObject) obj5;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        ww5Var2.i1.put(Long.valueOf(ww5Var2.h1.admin_id), (TLRPC.User) vector.objects.get(0));
                        ww5Var2.J1.f();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                qw5 qw5Var = (qw5) obj6;
                if (((TLRPC.TL_error) obj5) == null && (mg1Var = (ww5Var = qw5Var.a.c).Z1) != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = ww5Var.h1;
                    xg1 xg1Var = mg1Var.a;
                    ArrayList arrayList = xg1Var.q0;
                    int size = arrayList.size();
                    int i2 = xg1Var.F.h;
                    TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                    TLRPC.TL_channelAdminLogEventActionExportedInviteDelete tL_channelAdminLogEventActionExportedInviteDelete = new TLRPC.TL_channelAdminLogEventActionExportedInviteDelete();
                    tL_channelAdminLogEventActionExportedInviteDelete.invite = tL_chatInviteExported;
                    tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteDelete;
                    tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                    tL_channelAdminLogEvent.user_id = xgc.h(xg1Var.getAccountInstance().a).n;
                    if (new s87(xg1.A0(xg1Var), tL_channelAdminLogEvent, xg1Var.p0, xg1Var.o0, xg1Var.f, xg1Var.U, true).U >= 0) {
                        xg1Var.O0();
                        int size2 = arrayList.size() - size;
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
            case 12:
                l7 l7Var = (l7) obj5;
                ((gx5) obj6).r0(true);
                l7Var.requestFocus();
                ol.d3(new xw5(l7Var, (byte) 1));
                return;
            case 13:
                int i3 = JobInfoSchedulerService.a;
                ((JobInfoSchedulerService) obj6).jobFinished((JobParameters) obj5, false);
                return;
            case 14:
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", ((TLRPC.ChatFull) obj6).guard_bot_id);
                ((jb2) obj5).presentFragment(new ProfileActivity(bundle2, null));
                return;
            case 15:
                ol.e3(new x31((f16) obj6, (s61) obj5, (byte) 3), 150L);
                return;
            case 16:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj6;
                languageSelectActivity.e = (ArrayList) obj5;
                languageSelectActivity.c.f();
                return;
            case 17:
                LanguageSelectActivity languageSelectActivity2 = (LanguageSelectActivity) obj6;
                String str2 = (String) obj5;
                if (str2.trim().toLowerCase().length() == 0) {
                    ol.d3(new nk5(languageSelectActivity2, new ArrayList(), (byte) 16));
                    return;
                }
                System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                int size3 = languageSelectActivity2.h.size();
                for (int i4 = 0; i4 < size3; i4++) {
                    lf6 lf6Var = (lf6) languageSelectActivity2.h.get(i4);
                    if (lf6Var.a.toLowerCase().startsWith(str2) || lf6Var.b.toLowerCase().startsWith(str2)) {
                        arrayList2.add(lf6Var);
                    }
                }
                int size4 = languageSelectActivity2.f.size();
                for (int i5 = 0; i5 < size4; i5++) {
                    lf6 lf6Var2 = (lf6) languageSelectActivity2.f.get(i5);
                    if (lf6Var2.a.toLowerCase().startsWith(str2) || lf6Var2.b.toLowerCase().startsWith(str2)) {
                        arrayList2.add(lf6Var2);
                    }
                }
                ol.d3(new nk5(languageSelectActivity2, arrayList2, (byte) 16));
                return;
            case 18:
                LaunchActivity launchActivity2 = (LaunchActivity) obj6;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) obj5;
                String str3 = LaunchActivity.C1;
                yg7.s1(launchActivity2.P).i4(tL_chatInviteJoinResultWebView.users, false);
                yq0 b2 = yq0.b(launchActivity2.P);
                long j = tL_chatInviteJoinResultWebView.bot_id;
                b2.c(j, j, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            case 19:
                String str4 = LaunchActivity.C1;
                qj.r0((u8) obj6, of6.M0(2131753879, null), of6.M0(2131751062, null) + "\n" + ((TLRPC.TL_error) obj5).text, null);
                return;
            case 20:
                t31 t31Var = (t31) obj5;
                String str5 = LaunchActivity.C1;
                if (!((LaunchActivity) obj6).R && LaunchActivity.G1) {
                    t31Var.j();
                    return;
                }
                return;
            case 21:
                String str6 = LaunchActivity.C1;
                ((LaunchActivity) obj6).k0((TL_account.Password) obj5);
                return;
            case 22:
                LaunchActivity launchActivity3 = (LaunchActivity) obj6;
                bf3 bf3Var = (bf3) obj5;
                String str7 = LaunchActivity.C1;
                launchActivity3.p0.getView().setVisibility(4);
                if (ol.P1()) {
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
            case 23:
                String str8 = LaunchActivity.C1;
                ((LaunchActivity) obj6).t0((mwb) obj5);
                return;
            case 24:
                LaunchActivity launchActivity4 = (LaunchActivity) obj6;
                j11 j11Var = (j11) obj5;
                String str9 = LaunchActivity.C1;
                launchActivity4.P0 = null;
                launchActivity4.Q0 = null;
                launchActivity4.R0 = null;
                launchActivity4.S0 = null;
                launchActivity4.V0 = null;
                launchActivity4.T0 = null;
                if (j11Var != null) {
                    j11Var.b();
                    return;
                }
                return;
            case 25:
                j11 j11Var2 = (j11) obj6;
                pd pdVar = (pd) obj5;
                String str10 = LaunchActivity.C1;
                if (j11Var2 != null) {
                    j11Var2.b();
                }
                pdVar.dismiss();
                return;
            case 26:
                LaunchActivity launchActivity5 = (LaunchActivity) obj6;
                String str11 = (String) obj5;
                String str12 = LaunchActivity.C1;
                if (!launchActivity5.p0.getFragmentStack().isEmpty()) {
                    launchActivity5.p0.getFragmentStack().get(0).presentFragment(new PremiumPreviewFragment(0, Uri.parse(str11).getQueryParameter("ref")));
                    return;
                }
                return;
            case 27:
                LaunchActivity launchActivity6 = (LaunchActivity) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                String str13 = LaunchActivity.C1;
                if (tLObject2 instanceof TL_account.resolvedBusinessChatLinks) {
                    TL_account.resolvedBusinessChatLinks resolvedbusinesschatlinks = (TL_account.resolvedBusinessChatLinks) tLObject2;
                    yg7.s1(launchActivity6.P).i4(resolvedbusinesschatlinks.users, false);
                    yg7.s1(launchActivity6.P).b4(resolvedbusinesschatlinks.chats, false);
                    oj7.a0(launchActivity6.P).n1(resolvedbusinesschatlinks.users, resolvedbusinesschatlinks.chats, true, true);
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
                launchActivity6.F0(qj.K(launchActivity6, of6.M0(2131752689, null), of6.M0(2131752685, null)));
                return;
            case 28:
                i86 i86Var = (i86) obj6;
                TLObject tLObject3 = (TLObject) obj5;
                ArrayList arrayList3 = i86Var.Z1;
                lc9 lc9Var = i86Var.j1;
                if (tLObject3 != null) {
                    arrayList3.clear();
                    arrayList3.addAll(((TLRPC.TL_messages_chats) tLObject3).chats);
                    i86Var.z2 = false;
                    i86Var.A2.b(i86Var.e2 + 4);
                    int i6 = 0;
                    while (true) {
                        if (i6 < lc9Var.getChildCount()) {
                            if (lc9Var.getChildAt(i6) instanceof g86) {
                                i = lc9Var.getChildAt(i6).getTop();
                            } else {
                                i6++;
                            }
                        } else {
                            i = 0;
                        }
                    }
                    i86Var.s1();
                    if (i86Var.c2 >= 0 && i != 0) {
                        ((u86) lc9Var.getLayoutManager()).g1(i86Var.c2 + 1, i);
                    }
                }
                int max = Math.max(arrayList3.size(), i86Var.D2.e);
                i86Var.o2.j(max, false);
                i86Var.o2.setBagePosition(max / i86Var.D2.f);
                f86 f86Var = i86Var.o2;
                f86Var.I = true;
                f86Var.requestLayout();
                return;
            default:
                ((i86) obj6).T0((je6) obj5, true);
                return;
        }
    }
}
