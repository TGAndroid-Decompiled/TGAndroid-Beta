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
public final class ok5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ok5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        Object obj;
        Object obj2;
        Object obj3;
        xw5 xw5Var;
        mg1 mg1Var;
        int i;
        byte b = this.a;
        Object obj4 = null;
        boolean z = true;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                pk5 pk5Var = (pk5) obj6;
                w2f.p(pk5Var.k);
                pk5Var.i.remove((String) obj5);
                if (pk5Var.m != null) {
                    pk5Var.e(-9223372036854775807L);
                    return;
                }
                return;
            case 1:
                co4 co4Var = ((ql5) obj6).c;
                Uri uri = ((qk5) obj5).y;
                kd3 kd3Var = (kd3) ((rk5) co4Var.b).b.d.get(uri);
                if (kd3Var != null) {
                    kd3Var.e(uri, true);
                    return;
                }
                return;
            case 2:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj5;
                try {
                    taskCompletionSource.setResult(((aq5) obj6).a());
                    return;
                } catch (Exception e) {
                    taskCompletionSource.setException(e);
                    return;
                }
            case 3:
                ol.d3(new ok5(((cr5) obj6).h(), (Runnable) obj5, (byte) 4));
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
                cr5 cr5Var = (cr5) obj6;
                cr5Var.B.add((tq5) obj5);
                ol.d3(new le4(cr5Var, (Object) null, 0, (byte) 4));
                return;
            case 6:
                pq5 pq5Var = (pq5) obj6;
                qq5 qq5Var = pq5Var.a;
                cr5 cr5Var2 = pq5Var.e;
                xq5 xq5Var = new xq5(cr5Var2, qq5Var, (String) obj5);
                qq5Var.t = xq5Var;
                cr5Var2.n.add(xq5Var);
                cr5Var2.R(false);
                return;
            case 7:
                rq5 rq5Var = (rq5) obj6;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj5;
                cr5 cr5Var3 = rq5Var.e;
                iq5 iq5Var = cr5Var3.e;
                qq5 qq5Var2 = rq5Var.c;
                if (bitmapDrawable instanceof l79) {
                    l79 l79Var = (l79) bitmapDrawable;
                    Object obj7 = (Drawable) iq5Var.i(qq5Var2.d);
                    if (obj7 == null) {
                        iq5Var.o(qq5Var2.d, l79Var);
                        obj3 = l79Var;
                    } else {
                        l79Var.x(false);
                        obj3 = obj7;
                    }
                    cr5Var3.D(qq5Var2.d);
                    obj = qq5Var2.d;
                    obj4 = obj3;
                } else if (bitmapDrawable instanceof sm) {
                    sm smVar = (sm) bitmapDrawable;
                    if (smVar.o0) {
                        String str = qq5Var2.d;
                        ThreadLocal threadLocal = cr5.I;
                        Object u = cr5Var3.u(str);
                        if (u == null) {
                            iq5Var.o(qq5Var2.d, smVar);
                            obj2 = smVar;
                        } else {
                            smVar.u();
                            obj2 = u;
                        }
                        cr5Var3.D(qq5Var2.d);
                        obj = qq5Var2.d;
                        obj4 = obj2;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else if (op8.A(bitmapDrawable)) {
                    BitmapDrawable v = cr5Var3.v(qq5Var2.d);
                    if (v == null) {
                        if (qq5Var2.d.endsWith("_f")) {
                            cr5Var3.d.o(qq5Var2.d, bitmapDrawable);
                            z = false;
                        } else if (!qq5Var2.d.endsWith("_isc") && !qq5Var2.d.endsWith("_nocache") && bitmapDrawable.getBitmap().getWidth() <= ol.p * 80.0f && bitmapDrawable.getBitmap().getHeight() <= ol.p * 80.0f) {
                            cr5Var3.b.o(qq5Var2.d, bitmapDrawable);
                        } else if (!qq5Var2.d.endsWith("_nocache")) {
                            cr5Var3.c.o(qq5Var2.d, bitmapDrawable);
                        }
                    } else {
                        ol.x2(bitmapDrawable.getBitmap());
                        bitmapDrawable = v;
                    }
                    if (z) {
                        cr5Var3.D(qq5Var2.d);
                        obj4 = qq5Var2.d;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else {
                    obj = null;
                }
                cr5Var3.s.d(new ph4(rq5Var, obj4, obj, (byte) 26), qq5Var2.a ? 1L : 0L);
                return;
            case 8:
                ((br5) obj6).d.v.remove((String) obj5);
                return;
            case 9:
                tr5 tr5Var = (tr5) obj6;
                Uri uri2 = (Uri) obj5;
                tr5Var.getClass();
                try {
                    LaunchActivity launchActivity = (LaunchActivity) tr5Var.a.getParentActivity();
                    if (launchActivity != 0) {
                        Bundle bundle = new Bundle();
                        if (uri2 != null) {
                            bundle.putParcelable("photoUri", uri2);
                        }
                        ?? eVar = new e(bundle);
                        eVar.e = false;
                        eVar.f = false;
                        eVar.c = tr5Var;
                        launchActivity.t0(eVar);
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    tr5Var.r(false, cr5.H(null, uri2, 800.0f, 800.0f, true), null);
                    return;
                }
            case 10:
                xw5 xw5Var2 = (xw5) obj6;
                TLObject tLObject = (TLObject) obj5;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        xw5Var2.i1.put(Long.valueOf(xw5Var2.h1.admin_id), (TLRPC.User) vector.objects.get(0));
                        xw5Var2.J1.f();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                rw5 rw5Var = (rw5) obj6;
                if (((TLRPC.TL_error) obj5) == null && (mg1Var = (xw5Var = rw5Var.a.c).Z1) != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = xw5Var.h1;
                    xg1 xg1Var = mg1Var.a;
                    ArrayList arrayList = xg1Var.q0;
                    int size = arrayList.size();
                    int i2 = xg1Var.F.h;
                    TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                    TLRPC.TL_channelAdminLogEventActionExportedInviteDelete tL_channelAdminLogEventActionExportedInviteDelete = new TLRPC.TL_channelAdminLogEventActionExportedInviteDelete();
                    tL_channelAdminLogEventActionExportedInviteDelete.invite = tL_chatInviteExported;
                    tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteDelete;
                    tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                    tL_channelAdminLogEvent.user_id = ygc.h(xg1Var.getAccountInstance().a).n;
                    if (new t87(xg1.A0(xg1Var), tL_channelAdminLogEvent, xg1Var.p0, xg1Var.o0, xg1Var.f, xg1Var.U, true).U >= 0) {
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
                ((hx5) obj6).r0(true);
                l7Var.requestFocus();
                ol.d3(new yw5(l7Var, (byte) 1));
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
                ol.e3(new x31((g16) obj6, (s61) obj5, (byte) 3), 150L);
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
                    ol.d3(new ok5(languageSelectActivity2, new ArrayList(), (byte) 16));
                    return;
                }
                System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                int size3 = languageSelectActivity2.h.size();
                for (int i4 = 0; i4 < size3; i4++) {
                    mf6 mf6Var = (mf6) languageSelectActivity2.h.get(i4);
                    if (mf6Var.a.toLowerCase().startsWith(str2) || mf6Var.b.toLowerCase().startsWith(str2)) {
                        arrayList2.add(mf6Var);
                    }
                }
                int size4 = languageSelectActivity2.f.size();
                for (int i5 = 0; i5 < size4; i5++) {
                    mf6 mf6Var2 = (mf6) languageSelectActivity2.f.get(i5);
                    if (mf6Var2.a.toLowerCase().startsWith(str2) || mf6Var2.b.toLowerCase().startsWith(str2)) {
                        arrayList2.add(mf6Var2);
                    }
                }
                ol.d3(new ok5(languageSelectActivity2, arrayList2, (byte) 16));
                return;
            case 18:
                LaunchActivity launchActivity2 = (LaunchActivity) obj6;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) obj5;
                String str3 = LaunchActivity.C1;
                zg7.s1(launchActivity2.P).i4(tL_chatInviteJoinResultWebView.users, false);
                yq0 b2 = yq0.b(launchActivity2.P);
                long j = tL_chatInviteJoinResultWebView.bot_id;
                b2.c(j, j, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            case 19:
                String str4 = LaunchActivity.C1;
                qj.r0((u8) obj6, pf6.M0(2131753879, null), pf6.M0(2131751062, null) + "\n" + ((TLRPC.TL_error) obj5).text, null);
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
                ((LaunchActivity) obj6).t0((nwb) obj5);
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
                    zg7.s1(launchActivity6.P).i4(resolvedbusinesschatlinks.users, false);
                    zg7.s1(launchActivity6.P).b4(resolvedbusinesschatlinks.chats, false);
                    pj7.a0(launchActivity6.P).n1(resolvedbusinesschatlinks.users, resolvedbusinesschatlinks.chats, true, true);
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
                launchActivity6.F0(qj.K(launchActivity6, pf6.M0(2131752689, null), pf6.M0(2131752685, null)));
                return;
            case 28:
                j86 j86Var = (j86) obj6;
                TLObject tLObject3 = (TLObject) obj5;
                ArrayList arrayList3 = j86Var.Z1;
                mc9 mc9Var = j86Var.j1;
                if (tLObject3 != null) {
                    arrayList3.clear();
                    arrayList3.addAll(((TLRPC.TL_messages_chats) tLObject3).chats);
                    j86Var.z2 = false;
                    j86Var.A2.b(j86Var.e2 + 4);
                    int i6 = 0;
                    while (true) {
                        if (i6 < mc9Var.getChildCount()) {
                            if (mc9Var.getChildAt(i6) instanceof h86) {
                                i = mc9Var.getChildAt(i6).getTop();
                            } else {
                                i6++;
                            }
                        } else {
                            i = 0;
                        }
                    }
                    j86Var.s1();
                    if (j86Var.c2 >= 0 && i != 0) {
                        ((v86) mc9Var.getLayoutManager()).g1(j86Var.c2 + 1, i);
                    }
                }
                int max = Math.max(arrayList3.size(), j86Var.D2.e);
                j86Var.o2.j(max, false);
                j86Var.o2.setBagePosition(max / j86Var.D2.f);
                g86 g86Var = j86Var.o2;
                g86Var.I = true;
                g86Var.requestLayout();
                return;
            default:
                ((j86) obj6).T0((ke6) obj5, true);
                return;
        }
    }
}
