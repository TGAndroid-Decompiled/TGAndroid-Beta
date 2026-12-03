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
public final class pk5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public pk5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        Object obj;
        Object obj2;
        Object obj3;
        yw5 yw5Var;
        ng1 ng1Var;
        int i;
        byte b = this.a;
        Object obj4 = null;
        boolean z = true;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                qk5 qk5Var = (qk5) obj6;
                v2f.p(qk5Var.k);
                qk5Var.i.remove((String) obj5);
                if (qk5Var.m != null) {
                    qk5Var.e(-9223372036854775807L);
                    return;
                }
                return;
            case 1:
                do4 do4Var = ((rl5) obj6).c;
                Uri uri = ((rk5) obj5).y;
                ld3 ld3Var = (ld3) ((sk5) do4Var.b).b.d.get(uri);
                if (ld3Var != null) {
                    ld3Var.e(uri, true);
                    return;
                }
                return;
            case 2:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj5;
                try {
                    taskCompletionSource.setResult(((bq5) obj6).a());
                    return;
                } catch (Exception e) {
                    taskCompletionSource.setException(e);
                    return;
                }
            case 3:
                pl.e3(new pk5(((dr5) obj6).h(), (Runnable) obj5, (byte) 4));
                return;
            case 4:
                Runnable runnable = (Runnable) obj5;
                qe4.L = (SparseArray) obj6;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 5:
                dr5 dr5Var = (dr5) obj6;
                dr5Var.B.add((uq5) obj5);
                pl.e3(new le4(dr5Var, (Object) null, 0, (byte) 4));
                return;
            case 6:
                qq5 qq5Var = (qq5) obj6;
                rq5 rq5Var = qq5Var.a;
                dr5 dr5Var2 = qq5Var.e;
                yq5 yq5Var = new yq5(dr5Var2, rq5Var, (String) obj5);
                rq5Var.t = yq5Var;
                dr5Var2.n.add(yq5Var);
                dr5Var2.R(false);
                return;
            case 7:
                sq5 sq5Var = (sq5) obj6;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj5;
                dr5 dr5Var3 = sq5Var.e;
                jq5 jq5Var = dr5Var3.e;
                rq5 rq5Var2 = sq5Var.c;
                if (bitmapDrawable instanceof l79) {
                    l79 l79Var = (l79) bitmapDrawable;
                    Object obj7 = (Drawable) jq5Var.i(rq5Var2.d);
                    if (obj7 == null) {
                        jq5Var.o(rq5Var2.d, l79Var);
                        obj3 = l79Var;
                    } else {
                        l79Var.y(false);
                        obj3 = obj7;
                    }
                    dr5Var3.D(rq5Var2.d);
                    obj = rq5Var2.d;
                    obj4 = obj3;
                } else if (bitmapDrawable instanceof tm) {
                    tm tmVar = (tm) bitmapDrawable;
                    if (tmVar.o0) {
                        String str = rq5Var2.d;
                        ThreadLocal threadLocal = dr5.I;
                        Object u = dr5Var3.u(str);
                        if (u == null) {
                            jq5Var.o(rq5Var2.d, tmVar);
                            obj2 = tmVar;
                        } else {
                            tmVar.u();
                            obj2 = u;
                        }
                        dr5Var3.D(rq5Var2.d);
                        obj = rq5Var2.d;
                        obj4 = obj2;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else if (op8.A(bitmapDrawable)) {
                    BitmapDrawable v = dr5Var3.v(rq5Var2.d);
                    if (v == null) {
                        if (rq5Var2.d.endsWith("_f")) {
                            dr5Var3.d.o(rq5Var2.d, bitmapDrawable);
                            z = false;
                        } else if (!rq5Var2.d.endsWith("_isc") && !rq5Var2.d.endsWith("_nocache") && bitmapDrawable.getBitmap().getWidth() <= pl.p * 80.0f && bitmapDrawable.getBitmap().getHeight() <= pl.p * 80.0f) {
                            dr5Var3.b.o(rq5Var2.d, bitmapDrawable);
                        } else if (!rq5Var2.d.endsWith("_nocache")) {
                            dr5Var3.c.o(rq5Var2.d, bitmapDrawable);
                        }
                    } else {
                        pl.y2(bitmapDrawable.getBitmap());
                        bitmapDrawable = v;
                    }
                    if (z) {
                        dr5Var3.D(rq5Var2.d);
                        obj4 = rq5Var2.d;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else {
                    obj = null;
                }
                dr5Var3.s.c(new ph4(sq5Var, obj4, obj, (byte) 26), rq5Var2.a ? 1L : 0L);
                return;
            case 8:
                ((cr5) obj6).d.v.remove((String) obj5);
                return;
            case 9:
                ur5 ur5Var = (ur5) obj6;
                Uri uri2 = (Uri) obj5;
                ur5Var.getClass();
                try {
                    LaunchActivity launchActivity = (LaunchActivity) ur5Var.a.getParentActivity();
                    if (launchActivity != 0) {
                        Bundle bundle = new Bundle();
                        if (uri2 != null) {
                            bundle.putParcelable("photoUri", uri2);
                        }
                        ?? eVar = new e(bundle);
                        eVar.e = false;
                        eVar.f = false;
                        eVar.c = ur5Var;
                        launchActivity.t0(eVar);
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    ur5Var.r(false, dr5.H(null, uri2, 800.0f, 800.0f, true), null);
                    return;
                }
            case 10:
                yw5 yw5Var2 = (yw5) obj6;
                TLObject tLObject = (TLObject) obj5;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        yw5Var2.i1.put(Long.valueOf(yw5Var2.h1.admin_id), (TLRPC.User) vector.objects.get(0));
                        yw5Var2.J1.f();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                sw5 sw5Var = (sw5) obj6;
                if (((TLRPC.TL_error) obj5) == null && (ng1Var = (yw5Var = sw5Var.a.c).Z1) != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = yw5Var.h1;
                    yg1 yg1Var = ng1Var.a;
                    ArrayList arrayList = yg1Var.q0;
                    int size = arrayList.size();
                    int i2 = yg1Var.F.h;
                    TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                    TLRPC.TL_channelAdminLogEventActionExportedInviteDelete tL_channelAdminLogEventActionExportedInviteDelete = new TLRPC.TL_channelAdminLogEventActionExportedInviteDelete();
                    tL_channelAdminLogEventActionExportedInviteDelete.invite = tL_chatInviteExported;
                    tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteDelete;
                    tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                    tL_channelAdminLogEvent.user_id = ygc.h(yg1Var.getAccountInstance().a).n;
                    if (new u87(yg1.A0(yg1Var), tL_channelAdminLogEvent, yg1Var.p0, yg1Var.o0, yg1Var.f, yg1Var.U, true).U >= 0) {
                        yg1Var.O0();
                        int size2 = arrayList.size() - size;
                        if (size2 > 0) {
                            yg1Var.E0.N = true;
                            vg1 vg1Var = yg1Var.F;
                            vg1Var.p(vg1Var.h, size2);
                            yg1Var.Y0();
                        }
                        yg1Var.A0.remove(tL_chatInviteExported.link);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                l7 l7Var = (l7) obj5;
                ((ix5) obj6).r0(true);
                l7Var.requestFocus();
                pl.e3(new zw5(l7Var, (byte) 1));
                return;
            case 13:
                int i3 = JobInfoSchedulerService.a;
                ((JobInfoSchedulerService) obj6).jobFinished((JobParameters) obj5, false);
                return;
            case 14:
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", ((TLRPC.ChatFull) obj6).guard_bot_id);
                ((kb2) obj5).presentFragment(new ProfileActivity(bundle2, null));
                return;
            case 15:
                pl.f3(new y31((h16) obj6, (t61) obj5, (byte) 3), 150L);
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
                    pl.e3(new pk5(languageSelectActivity2, new ArrayList(), (byte) 16));
                    return;
                }
                System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                int size3 = languageSelectActivity2.h.size();
                for (int i4 = 0; i4 < size3; i4++) {
                    nf6 nf6Var = (nf6) languageSelectActivity2.h.get(i4);
                    if (nf6Var.a.toLowerCase().startsWith(str2) || nf6Var.b.toLowerCase().startsWith(str2)) {
                        arrayList2.add(nf6Var);
                    }
                }
                int size4 = languageSelectActivity2.f.size();
                for (int i5 = 0; i5 < size4; i5++) {
                    nf6 nf6Var2 = (nf6) languageSelectActivity2.f.get(i5);
                    if (nf6Var2.a.toLowerCase().startsWith(str2) || nf6Var2.b.toLowerCase().startsWith(str2)) {
                        arrayList2.add(nf6Var2);
                    }
                }
                pl.e3(new pk5(languageSelectActivity2, arrayList2, (byte) 16));
                return;
            case 18:
                LaunchActivity launchActivity2 = (LaunchActivity) obj6;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) obj5;
                String str3 = LaunchActivity.C1;
                ah7.s1(launchActivity2.P).k4(tL_chatInviteJoinResultWebView.users, false);
                zq0 b2 = zq0.b(launchActivity2.P);
                long j = tL_chatInviteJoinResultWebView.bot_id;
                b2.c(j, j, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            case 19:
                String str4 = LaunchActivity.C1;
                rj.r0((u8) obj6, qf6.M0(2131753879, null), qf6.M0(2131751062, null) + "\n" + ((TLRPC.TL_error) obj5).text, null);
                return;
            case 20:
                u31 u31Var = (u31) obj5;
                String str5 = LaunchActivity.C1;
                if (!((LaunchActivity) obj6).R && LaunchActivity.G1) {
                    u31Var.j();
                    return;
                }
                return;
            case 21:
                String str6 = LaunchActivity.C1;
                ((LaunchActivity) obj6).k0((TL_account.Password) obj5);
                return;
            case 22:
                LaunchActivity launchActivity3 = (LaunchActivity) obj6;
                cf3 cf3Var = (cf3) obj5;
                String str7 = LaunchActivity.C1;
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
                if (cf3Var != null) {
                    cf3Var.run();
                    return;
                }
                return;
            case 23:
                String str8 = LaunchActivity.C1;
                ((LaunchActivity) obj6).t0((mwb) obj5);
                return;
            case 24:
                LaunchActivity launchActivity4 = (LaunchActivity) obj6;
                k11 k11Var = (k11) obj5;
                String str9 = LaunchActivity.C1;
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
            case 25:
                k11 k11Var2 = (k11) obj6;
                qd qdVar = (qd) obj5;
                String str10 = LaunchActivity.C1;
                if (k11Var2 != null) {
                    k11Var2.b();
                }
                qdVar.dismiss();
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
                    ah7.s1(launchActivity6.P).k4(resolvedbusinesschatlinks.users, false);
                    ah7.s1(launchActivity6.P).d4(resolvedbusinesschatlinks.chats, false);
                    pj7.a0(launchActivity6.P).o1(resolvedbusinesschatlinks.users, resolvedbusinesschatlinks.chats, true, true);
                    Bundle bundle3 = new Bundle();
                    TLRPC.Peer peer = resolvedbusinesschatlinks.peer;
                    if (peer instanceof TLRPC.TL_peerUser) {
                        bundle3.putLong("user_id", peer.user_id);
                    } else if ((peer instanceof TLRPC.TL_peerChat) || (peer instanceof TLRPC.TL_peerChannel)) {
                        bundle3.putLong("chat_id", peer.channel_id);
                    }
                    cw1 cw1Var = new cw1(bundle3);
                    cw1Var.Ha = resolvedbusinesschatlinks;
                    launchActivity6.u0(cw1Var, false, true);
                    return;
                }
                launchActivity6.F0(rj.K(launchActivity6, qf6.M0(2131752689, null), qf6.M0(2131752685, null)));
                return;
            case 28:
                k86 k86Var = (k86) obj6;
                TLObject tLObject3 = (TLObject) obj5;
                ArrayList arrayList3 = k86Var.Z1;
                mc9 mc9Var = k86Var.j1;
                if (tLObject3 != null) {
                    arrayList3.clear();
                    arrayList3.addAll(((TLRPC.TL_messages_chats) tLObject3).chats);
                    k86Var.z2 = false;
                    k86Var.A2.b(k86Var.e2 + 4);
                    int i6 = 0;
                    while (true) {
                        if (i6 < mc9Var.getChildCount()) {
                            if (mc9Var.getChildAt(i6) instanceof i86) {
                                i = mc9Var.getChildAt(i6).getTop();
                            } else {
                                i6++;
                            }
                        } else {
                            i = 0;
                        }
                    }
                    k86Var.s1();
                    if (k86Var.c2 >= 0 && i != 0) {
                        ((w86) mc9Var.getLayoutManager()).g1(k86Var.c2 + 1, i);
                    }
                }
                int max = Math.max(arrayList3.size(), k86Var.D2.e);
                k86Var.o2.j(max, false);
                k86Var.o2.setBagePosition(max / k86Var.D2.f);
                h86 h86Var = k86Var.o2;
                h86Var.I = true;
                h86Var.requestLayout();
                return;
            default:
                ((k86) obj6).T0((le6) obj5, true);
                return;
        }
    }
}
