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
        Object obj;
        Object obj2;
        Object obj3;
        dw5 dw5Var;
        zf1 zf1Var;
        int i;
        byte b = this.a;
        Object obj4 = null;
        boolean z = true;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                vj5 vj5Var = (vj5) obj6;
                x1f.p(vj5Var.k);
                vj5Var.i.remove((String) obj5);
                if (vj5Var.m != null) {
                    vj5Var.e(-9223372036854775807L);
                    return;
                }
                return;
            case 1:
                uh4 uh4Var = ((wk5) obj6).c;
                Uri uri = ((wj5) obj5).y;
                rc3 rc3Var = (rc3) ((xj5) uh4Var.b).b.d.get(uri);
                if (rc3Var != null) {
                    rc3Var.e(uri, true);
                    return;
                }
                return;
            case 2:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj5;
                try {
                    taskCompletionSource.setResult(((gp5) obj6).a());
                    return;
                } catch (Exception e) {
                    taskCompletionSource.setException(e);
                    return;
                }
            case 3:
                gl.d3(new uj5(((iq5) obj6).h(), (Runnable) obj5, (byte) 4));
                return;
            case 4:
                Runnable runnable = (Runnable) obj5;
                vd4.L = (SparseArray) obj6;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 5:
                iq5 iq5Var = (iq5) obj6;
                iq5Var.B.add((zp5) obj5);
                gl.d3(new qd4(iq5Var, (Object) null, 0, (byte) 4));
                return;
            case 6:
                vp5 vp5Var = (vp5) obj6;
                wp5 wp5Var = vp5Var.a;
                iq5 iq5Var2 = vp5Var.e;
                dq5 dq5Var = new dq5(iq5Var2, wp5Var, (String) obj5);
                wp5Var.t = dq5Var;
                iq5Var2.n.add(dq5Var);
                iq5Var2.Q(false);
                return;
            case 7:
                xp5 xp5Var = (xp5) obj6;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj5;
                iq5 iq5Var3 = xp5Var.e;
                op5 op5Var = iq5Var3.e;
                wp5 wp5Var2 = xp5Var.c;
                if (bitmapDrawable instanceof r69) {
                    r69 r69Var = (r69) bitmapDrawable;
                    Object obj7 = (Drawable) op5Var.i(wp5Var2.d);
                    if (obj7 == null) {
                        op5Var.o(wp5Var2.d, r69Var);
                        obj3 = r69Var;
                    } else {
                        r69Var.x(false);
                        obj3 = obj7;
                    }
                    iq5Var3.D(wp5Var2.d);
                    obj = wp5Var2.d;
                    obj4 = obj3;
                } else if (bitmapDrawable instanceof km) {
                    km kmVar = (km) bitmapDrawable;
                    if (kmVar.o0) {
                        String str = wp5Var2.d;
                        ThreadLocal threadLocal = iq5.I;
                        Object u = iq5Var3.u(str);
                        if (u == null) {
                            op5Var.o(wp5Var2.d, kmVar);
                            obj2 = kmVar;
                        } else {
                            kmVar.u();
                            obj2 = u;
                        }
                        iq5Var3.D(wp5Var2.d);
                        obj = wp5Var2.d;
                        obj4 = obj2;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else if (yo8.A(bitmapDrawable)) {
                    BitmapDrawable v = iq5Var3.v(wp5Var2.d);
                    if (v == null) {
                        if (wp5Var2.d.endsWith("_f")) {
                            iq5Var3.d.o(wp5Var2.d, bitmapDrawable);
                            z = false;
                        } else if (!wp5Var2.d.endsWith("_isc") && !wp5Var2.d.endsWith("_nocache") && bitmapDrawable.getBitmap().getWidth() <= gl.p * 80.0f && bitmapDrawable.getBitmap().getHeight() <= gl.p * 80.0f) {
                            iq5Var3.b.o(wp5Var2.d, bitmapDrawable);
                        } else if (!wp5Var2.d.endsWith("_nocache")) {
                            iq5Var3.c.o(wp5Var2.d, bitmapDrawable);
                        }
                    } else {
                        gl.x2(bitmapDrawable.getBitmap());
                        bitmapDrawable = v;
                    }
                    if (z) {
                        iq5Var3.D(wp5Var2.d);
                        obj4 = wp5Var2.d;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else {
                    obj = null;
                }
                iq5Var3.s.d(new ug4(xp5Var, obj4, obj, (byte) 26), wp5Var2.a ? 1L : 0L);
                return;
            case 8:
                ((hq5) obj6).d.v.remove((String) obj5);
                return;
            case 9:
                zq5 zq5Var = (zq5) obj6;
                Uri uri2 = (Uri) obj5;
                zq5Var.getClass();
                try {
                    LaunchActivity launchActivity = (LaunchActivity) zq5Var.a.getParentActivity();
                    if (launchActivity != 0) {
                        Bundle bundle = new Bundle();
                        if (uri2 != null) {
                            bundle.putParcelable("photoUri", uri2);
                        }
                        ?? eVar = new e(bundle);
                        eVar.e = false;
                        eVar.f = false;
                        eVar.c = zq5Var;
                        launchActivity.t0(eVar);
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    ae4.g(e2, true);
                    zq5Var.r(false, iq5.G(null, uri2, 800.0f, 800.0f, true), null);
                    return;
                }
            case 10:
                dw5 dw5Var2 = (dw5) obj6;
                TLObject tLObject = (TLObject) obj5;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        dw5Var2.i1.put(Long.valueOf(dw5Var2.h1.admin_id), (TLRPC.User) vector.objects.get(0));
                        dw5Var2.J1.f();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                xv5 xv5Var = (xv5) obj6;
                if (((TLRPC.TL_error) obj5) == null && (zf1Var = (dw5Var = xv5Var.a.c).Z1) != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = dw5Var.h1;
                    kg1 kg1Var = zf1Var.a;
                    ArrayList arrayList = kg1Var.q0;
                    int size = arrayList.size();
                    int i2 = kg1Var.F.h;
                    TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                    TLRPC.TL_channelAdminLogEventActionExportedInviteDelete tL_channelAdminLogEventActionExportedInviteDelete = new TLRPC.TL_channelAdminLogEventActionExportedInviteDelete();
                    tL_channelAdminLogEventActionExportedInviteDelete.invite = tL_chatInviteExported;
                    tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteDelete;
                    tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                    tL_channelAdminLogEvent.user_id = bgc.h(kg1Var.getAccountInstance().a).n;
                    if (new a87(kg1.z0(kg1Var), tL_channelAdminLogEvent, kg1Var.p0, kg1Var.o0, kg1Var.f, kg1Var.U, true).U >= 0) {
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
                ((nw5) obj6).r0(true);
                l7Var.requestFocus();
                gl.d3(new ew5(l7Var, (byte) 1));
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
                gl.e3(new l31((m06) obj6, (g61) obj5, (byte) 3), 150L);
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
                    gl.d3(new uj5(languageSelectActivity2, new ArrayList(), (byte) 16));
                    return;
                }
                System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                int size3 = languageSelectActivity2.h.size();
                for (int i4 = 0; i4 < size3; i4++) {
                    se6 se6Var = (se6) languageSelectActivity2.h.get(i4);
                    if (se6Var.a.toLowerCase().startsWith(str2) || se6Var.b.toLowerCase().startsWith(str2)) {
                        arrayList2.add(se6Var);
                    }
                }
                int size4 = languageSelectActivity2.f.size();
                for (int i5 = 0; i5 < size4; i5++) {
                    se6 se6Var2 = (se6) languageSelectActivity2.f.get(i5);
                    if (se6Var2.a.toLowerCase().startsWith(str2) || se6Var2.b.toLowerCase().startsWith(str2)) {
                        arrayList2.add(se6Var2);
                    }
                }
                gl.d3(new uj5(languageSelectActivity2, arrayList2, (byte) 16));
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
                ij.r0((u8) obj6, ve6.M0(2131753879, null), ve6.M0(2131751062, null) + "\n" + ((TLRPC.TL_error) obj5).text, null);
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
                ((LaunchActivity) obj6).t0((svb) obj5);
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
                    vi7.a0(launchActivity6.P).n1(resolvedbusinesschatlinks.users, resolvedbusinesschatlinks.chats, true, true);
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
                launchActivity6.F0(ij.K(launchActivity6, ve6.M0(2131752689, null), ve6.M0(2131752685, null)));
                return;
            case 28:
                p76 p76Var = (p76) obj6;
                TLObject tLObject3 = (TLObject) obj5;
                ArrayList arrayList3 = p76Var.Z1;
                tb9 tb9Var = p76Var.j1;
                if (tLObject3 != null) {
                    arrayList3.clear();
                    arrayList3.addAll(((TLRPC.TL_messages_chats) tLObject3).chats);
                    p76Var.z2 = false;
                    p76Var.A2.b(p76Var.e2 + 4);
                    int i6 = 0;
                    while (true) {
                        if (i6 < tb9Var.getChildCount()) {
                            if (tb9Var.getChildAt(i6) instanceof n76) {
                                i = tb9Var.getChildAt(i6).getTop();
                            } else {
                                i6++;
                            }
                        } else {
                            i = 0;
                        }
                    }
                    p76Var.s1();
                    if (p76Var.c2 >= 0 && i != 0) {
                        ((b86) tb9Var.getLayoutManager()).g1(p76Var.c2 + 1, i);
                    }
                }
                int max = Math.max(arrayList3.size(), p76Var.D2.e);
                p76Var.o2.j(max, false);
                p76Var.o2.setBagePosition(max / p76Var.D2.f);
                m76 m76Var = p76Var.o2;
                m76Var.I = true;
                m76Var.requestLayout();
                return;
            default:
                ((p76) obj6).T0((qd6) obj5, true);
                return;
        }
    }
}
