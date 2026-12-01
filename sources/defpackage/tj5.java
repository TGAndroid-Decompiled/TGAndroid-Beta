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
public final class tj5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public tj5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        Object obj;
        Object obj2;
        Object obj3;
        cw5 cw5Var;
        zf1 zf1Var;
        int i;
        byte b = this.a;
        Object obj4 = null;
        boolean z = true;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                uj5 uj5Var = (uj5) obj6;
                u1f.p(uj5Var.k);
                uj5Var.i.remove((String) obj5);
                if (uj5Var.m != null) {
                    uj5Var.e(-9223372036854775807L);
                    return;
                }
                return;
            case 1:
                th4 th4Var = ((vk5) obj6).c;
                Uri uri = ((vj5) obj5).y;
                rc3 rc3Var = (rc3) ((wj5) th4Var.b).b.d.get(uri);
                if (rc3Var != null) {
                    rc3Var.e(uri, true);
                    return;
                }
                return;
            case 2:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj5;
                try {
                    taskCompletionSource.setResult(((fp5) obj6).a());
                    return;
                } catch (Exception e) {
                    taskCompletionSource.setException(e);
                    return;
                }
            case 3:
                gl.d3(new tj5(((hq5) obj6).h(), (Runnable) obj5, (byte) 4));
                return;
            case 4:
                Runnable runnable = (Runnable) obj5;
                ud4.L = (SparseArray) obj6;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 5:
                hq5 hq5Var = (hq5) obj6;
                hq5Var.B.add((yp5) obj5);
                gl.d3(new pd4(hq5Var, (Object) null, 0, (byte) 4));
                return;
            case 6:
                up5 up5Var = (up5) obj6;
                vp5 vp5Var = up5Var.a;
                hq5 hq5Var2 = up5Var.e;
                cq5 cq5Var = new cq5(hq5Var2, vp5Var, (String) obj5);
                vp5Var.t = cq5Var;
                hq5Var2.n.add(cq5Var);
                hq5Var2.Q(false);
                return;
            case 7:
                wp5 wp5Var = (wp5) obj6;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj5;
                hq5 hq5Var3 = wp5Var.e;
                np5 np5Var = hq5Var3.e;
                vp5 vp5Var2 = wp5Var.c;
                if (bitmapDrawable instanceof o69) {
                    o69 o69Var = (o69) bitmapDrawable;
                    Object obj7 = (Drawable) np5Var.i(vp5Var2.d);
                    if (obj7 == null) {
                        np5Var.o(vp5Var2.d, o69Var);
                        obj3 = o69Var;
                    } else {
                        o69Var.x(false);
                        obj3 = obj7;
                    }
                    hq5Var3.D(vp5Var2.d);
                    obj = vp5Var2.d;
                    obj4 = obj3;
                } else if (bitmapDrawable instanceof km) {
                    km kmVar = (km) bitmapDrawable;
                    if (kmVar.o0) {
                        String str = vp5Var2.d;
                        ThreadLocal threadLocal = hq5.I;
                        Object u = hq5Var3.u(str);
                        if (u == null) {
                            np5Var.o(vp5Var2.d, kmVar);
                            obj2 = kmVar;
                        } else {
                            kmVar.u();
                            obj2 = u;
                        }
                        hq5Var3.D(vp5Var2.d);
                        obj = vp5Var2.d;
                        obj4 = obj2;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else if (vo8.A(bitmapDrawable)) {
                    BitmapDrawable v = hq5Var3.v(vp5Var2.d);
                    if (v == null) {
                        if (vp5Var2.d.endsWith("_f")) {
                            hq5Var3.d.o(vp5Var2.d, bitmapDrawable);
                            z = false;
                        } else if (!vp5Var2.d.endsWith("_isc") && !vp5Var2.d.endsWith("_nocache") && bitmapDrawable.getBitmap().getWidth() <= gl.p * 80.0f && bitmapDrawable.getBitmap().getHeight() <= gl.p * 80.0f) {
                            hq5Var3.b.o(vp5Var2.d, bitmapDrawable);
                        } else if (!vp5Var2.d.endsWith("_nocache")) {
                            hq5Var3.c.o(vp5Var2.d, bitmapDrawable);
                        }
                    } else {
                        gl.x2(bitmapDrawable.getBitmap());
                        bitmapDrawable = v;
                    }
                    if (z) {
                        hq5Var3.D(vp5Var2.d);
                        obj4 = vp5Var2.d;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else {
                    obj = null;
                }
                hq5Var3.s.d(new tg4(wp5Var, obj4, obj, (byte) 26), vp5Var2.a ? 1L : 0L);
                return;
            case 8:
                ((gq5) obj6).d.v.remove((String) obj5);
                return;
            case 9:
                yq5 yq5Var = (yq5) obj6;
                Uri uri2 = (Uri) obj5;
                yq5Var.getClass();
                try {
                    LaunchActivity launchActivity = (LaunchActivity) yq5Var.a.getParentActivity();
                    if (launchActivity != 0) {
                        Bundle bundle = new Bundle();
                        if (uri2 != null) {
                            bundle.putParcelable("photoUri", uri2);
                        }
                        ?? eVar = new e(bundle);
                        eVar.e = false;
                        eVar.f = false;
                        eVar.c = yq5Var;
                        launchActivity.t0(eVar);
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    yq5Var.r(false, hq5.G(null, uri2, 800.0f, 800.0f, true), null);
                    return;
                }
            case 10:
                cw5 cw5Var2 = (cw5) obj6;
                TLObject tLObject = (TLObject) obj5;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        cw5Var2.i1.put(Long.valueOf(cw5Var2.h1.admin_id), (TLRPC.User) vector.objects.get(0));
                        cw5Var2.J1.f();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                wv5 wv5Var = (wv5) obj6;
                if (((TLRPC.TL_error) obj5) == null && (zf1Var = (cw5Var = wv5Var.a.c).Z1) != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = cw5Var.h1;
                    kg1 kg1Var = zf1Var.a;
                    ArrayList arrayList = kg1Var.q0;
                    int size = arrayList.size();
                    int i2 = kg1Var.F.h;
                    TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                    TLRPC.TL_channelAdminLogEventActionExportedInviteDelete tL_channelAdminLogEventActionExportedInviteDelete = new TLRPC.TL_channelAdminLogEventActionExportedInviteDelete();
                    tL_channelAdminLogEventActionExportedInviteDelete.invite = tL_chatInviteExported;
                    tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteDelete;
                    tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                    tL_channelAdminLogEvent.user_id = yfc.h(kg1Var.getAccountInstance().a).n;
                    if (new z77(kg1.z0(kg1Var), tL_channelAdminLogEvent, kg1Var.p0, kg1Var.o0, kg1Var.f, kg1Var.U, true).U >= 0) {
                        kg1Var.N0();
                        int size2 = arrayList.size() - size;
                        if (size2 > 0) {
                            kg1Var.E0.N = true;
                            hg1 hg1Var = kg1Var.F;
                            hg1Var.p(hg1Var.h, size2);
                            kg1Var.X0();
                        }
                        kg1Var.A0.remove(tL_chatInviteExported.link);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                l7 l7Var = (l7) obj5;
                ((mw5) obj6).r0(true);
                l7Var.requestFocus();
                gl.d3(new dw5(l7Var, (byte) 1));
                return;
            case 13:
                int i3 = JobInfoSchedulerService.a;
                ((JobInfoSchedulerService) obj6).jobFinished((JobParameters) obj5, false);
                return;
            case 14:
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", ((TLRPC.ChatFull) obj6).guard_bot_id);
                ((wa2) obj5).presentFragment(new ProfileActivity(bundle2, null));
                return;
            case 15:
                gl.e3(new l31((l06) obj6, (g61) obj5, (byte) 3), 150L);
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
                    gl.d3(new tj5(languageSelectActivity2, new ArrayList(), (byte) 16));
                    return;
                }
                System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                int size3 = languageSelectActivity2.h.size();
                for (int i4 = 0; i4 < size3; i4++) {
                    re6 re6Var = (re6) languageSelectActivity2.h.get(i4);
                    if (re6Var.a.toLowerCase().startsWith(str2) || re6Var.b.toLowerCase().startsWith(str2)) {
                        arrayList2.add(re6Var);
                    }
                }
                int size4 = languageSelectActivity2.f.size();
                for (int i5 = 0; i5 < size4; i5++) {
                    re6 re6Var2 = (re6) languageSelectActivity2.f.get(i5);
                    if (re6Var2.a.toLowerCase().startsWith(str2) || re6Var2.b.toLowerCase().startsWith(str2)) {
                        arrayList2.add(re6Var2);
                    }
                }
                gl.d3(new tj5(languageSelectActivity2, arrayList2, (byte) 16));
                return;
            case 18:
                LaunchActivity launchActivity2 = (LaunchActivity) obj6;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) obj5;
                String str3 = LaunchActivity.C1;
                fg7.s1(launchActivity2.P).j4(tL_chatInviteJoinResultWebView.users, false);
                mq0 b2 = mq0.b(launchActivity2.P);
                long j = tL_chatInviteJoinResultWebView.bot_id;
                b2.c(j, j, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            case 19:
                String str4 = LaunchActivity.C1;
                ij.r0((u8) obj6, ue6.M0(2131753879, null), ue6.M0(2131751062, null) + "\n" + ((TLRPC.TL_error) obj5).text, null);
                return;
            case 20:
                h31 h31Var = (h31) obj5;
                String str5 = LaunchActivity.C1;
                if (!((LaunchActivity) obj6).R && LaunchActivity.G1) {
                    h31Var.j();
                    return;
                }
                return;
            case 21:
                String str6 = LaunchActivity.C1;
                ((LaunchActivity) obj6).k0((TL_account.Password) obj5);
                return;
            case 22:
                LaunchActivity launchActivity3 = (LaunchActivity) obj6;
                ie3 ie3Var = (ie3) obj5;
                String str7 = LaunchActivity.C1;
                launchActivity3.p0.getView().setVisibility(4);
                if (gl.P1()) {
                    ActionBarLayout actionBarLayout = launchActivity3.q0;
                    if (actionBarLayout != null && actionBarLayout.getView() != null && launchActivity3.q0.getView().getVisibility() == 0) {
                        launchActivity3.q0.getView().setVisibility(4);
                    }
                    ActionBarLayout actionBarLayout2 = launchActivity3.r0;
                    if (actionBarLayout2 != null && actionBarLayout2.getView() != null) {
                        launchActivity3.r0.getView().setVisibility(4);
                    }
                }
                if (ie3Var != null) {
                    ie3Var.run();
                    return;
                }
                return;
            case 23:
                String str8 = LaunchActivity.C1;
                ((LaunchActivity) obj6).t0((pvb) obj5);
                return;
            case 24:
                LaunchActivity launchActivity4 = (LaunchActivity) obj6;
                x01 x01Var = (x01) obj5;
                String str9 = LaunchActivity.C1;
                launchActivity4.P0 = null;
                launchActivity4.Q0 = null;
                launchActivity4.R0 = null;
                launchActivity4.S0 = null;
                launchActivity4.V0 = null;
                launchActivity4.T0 = null;
                if (x01Var != null) {
                    x01Var.b();
                    return;
                }
                return;
            case 25:
                x01 x01Var2 = (x01) obj6;
                hd hdVar = (hd) obj5;
                String str10 = LaunchActivity.C1;
                if (x01Var2 != null) {
                    x01Var2.b();
                }
                hdVar.dismiss();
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
                    fg7.s1(launchActivity6.P).j4(resolvedbusinesschatlinks.users, false);
                    fg7.s1(launchActivity6.P).c4(resolvedbusinesschatlinks.chats, false);
                    ui7.a0(launchActivity6.P).n1(resolvedbusinesschatlinks.users, resolvedbusinesschatlinks.chats, true, true);
                    Bundle bundle3 = new Bundle();
                    TLRPC.Peer peer = resolvedbusinesschatlinks.peer;
                    if (peer instanceof TLRPC.TL_peerUser) {
                        bundle3.putLong("user_id", peer.user_id);
                    } else if ((peer instanceof TLRPC.TL_peerChat) || (peer instanceof TLRPC.TL_peerChannel)) {
                        bundle3.putLong("chat_id", peer.channel_id);
                    }
                    ov1 ov1Var = new ov1(bundle3);
                    ov1Var.Ha = resolvedbusinesschatlinks;
                    launchActivity6.u0(ov1Var, false, true);
                    return;
                }
                launchActivity6.F0(ij.K(launchActivity6, ue6.M0(2131752689, null), ue6.M0(2131752685, null)));
                return;
            case 28:
                o76 o76Var = (o76) obj6;
                TLObject tLObject3 = (TLObject) obj5;
                ArrayList arrayList3 = o76Var.Z1;
                qb9 qb9Var = o76Var.j1;
                if (tLObject3 != null) {
                    arrayList3.clear();
                    arrayList3.addAll(((TLRPC.TL_messages_chats) tLObject3).chats);
                    o76Var.z2 = false;
                    o76Var.A2.b(o76Var.e2 + 4);
                    int i6 = 0;
                    while (true) {
                        if (i6 < qb9Var.getChildCount()) {
                            if (qb9Var.getChildAt(i6) instanceof m76) {
                                i = qb9Var.getChildAt(i6).getTop();
                            } else {
                                i6++;
                            }
                        } else {
                            i = 0;
                        }
                    }
                    o76Var.s1();
                    if (o76Var.c2 >= 0 && i != 0) {
                        ((a86) qb9Var.getLayoutManager()).g1(o76Var.c2 + 1, i);
                    }
                }
                int max = Math.max(arrayList3.size(), o76Var.D2.e);
                o76Var.o2.j(max, false);
                o76Var.o2.setBagePosition(max / o76Var.D2.f);
                l76 l76Var = o76Var.o2;
                l76Var.I = true;
                l76Var.requestLayout();
                return;
            default:
                ((o76) obj6).T0((pd6) obj5, true);
                return;
        }
    }
}
