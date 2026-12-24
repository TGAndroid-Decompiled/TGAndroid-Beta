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
import org.telegram.tlgen.TLMethod_messages_getStickerSet;
import org.telegram.tlgen.TLMethod_messages_searchEmojiStickerSets;
import org.telegram.tlgen.TLMethod_messages_searchStickerSets;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class ek5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ek5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        TLMethod_messages_searchStickerSets tLMethod_messages_searchStickerSets;
        Object obj;
        Object obj2;
        Object obj3;
        a06 a06Var;
        vg1 vg1Var;
        byte b = this.a;
        Object obj4 = null;
        boolean z = true;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                ((kk5) obj6).g0((TLRPC.TL_error) obj5);
                return;
            case 1:
                TLObject tLObject = (TLObject) obj5;
                kk5 kk5Var = ((gk5) obj6).a.h;
                if (tLObject != null) {
                    kk5Var.i0((TLRPC.TL_messages_stickerSet) tLObject);
                    return;
                } else {
                    kk5Var.i0(null);
                    return;
                }
            case 2:
                gk5 gk5Var = (gk5) obj6;
                String str = (String) obj5;
                hk5 hk5Var = gk5Var.a;
                hk5Var.e = str;
                TLMethod_messages_getStickerSet tLMethod_messages_getStickerSet = new TLMethod_messages_getStickerSet();
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tLMethod_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                tL_inputStickerSetShortName.short_name = str;
                hk5Var.c = hk5Var.h.getConnectionsManager().sendRequest(tLMethod_messages_getStickerSet, new oz3(gk5Var, str, (byte) 11), 66);
                return;
            case 3:
                jk5 jk5Var = (jk5) obj6;
                String str2 = (String) obj5;
                jk5Var.h = str2;
                kk5 kk5Var2 = jk5Var.r;
                if (kk5Var2.O) {
                    TLMethod_messages_searchEmojiStickerSets tLMethod_messages_searchEmojiStickerSets = new TLMethod_messages_searchEmojiStickerSets();
                    tLMethod_messages_searchEmojiStickerSets.q = str2;
                    tLMethod_messages_searchStickerSets = tLMethod_messages_searchEmojiStickerSets;
                } else {
                    TLMethod_messages_searchStickerSets tLMethod_messages_searchStickerSets2 = new TLMethod_messages_searchStickerSets();
                    tLMethod_messages_searchStickerSets2.q = str2;
                    tLMethod_messages_searchStickerSets = tLMethod_messages_searchStickerSets2;
                }
                jk5Var.n = kk5Var2.getConnectionsManager().sendRequest(tLMethod_messages_searchStickerSets, new jd5(jk5Var, str2, str2, (byte) 1), 66);
                return;
            case 4:
                ln5 ln5Var = (ln5) ((jn0) obj6).c;
                ArrayList arrayList = ln5Var.h;
                arrayList.clear();
                arrayList.addAll((ArrayList) obj5);
                ln5Var.n = false;
                za zaVar = ln5Var.a;
                if (zaVar != null) {
                    zaVar.g3.O(true);
                    return;
                }
                return;
            case 5:
                rn5 rn5Var = (rn5) obj6;
                vaf.p(rn5Var.k);
                rn5Var.i.remove((String) obj5);
                if (rn5Var.m != null) {
                    rn5Var.e(-9223372036854775807L);
                    return;
                }
                return;
            case 6:
                pr4 pr4Var = ((so5) obj6).c;
                Uri uri = ((sn5) obj5).y;
                ce3 ce3Var = (ce3) ((tn5) pr4Var.b).b.d.get(uri);
                if (ce3Var != null) {
                    ce3Var.e(uri, true);
                    return;
                }
                return;
            case 7:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj5;
                try {
                    taskCompletionSource.setResult(((dt5) obj6).a());
                    return;
                } catch (Exception e) {
                    taskCompletionSource.setException(e);
                    return;
                }
            case 8:
                bm.g3(new ek5(((fu5) obj6).h(), (Runnable) obj5, (byte) 9));
                return;
            case 9:
                Runnable runnable = (Runnable) obj5;
                uf4.L = (SparseArray) obj6;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 10:
                fu5 fu5Var = (fu5) obj6;
                fu5Var.B.add((wt5) obj5);
                bm.g3(new pf4(fu5Var, (Object) null, 0, (byte) 4));
                return;
            case 11:
                st5 st5Var = (st5) obj6;
                tt5 tt5Var = st5Var.a;
                fu5 fu5Var2 = st5Var.e;
                au5 au5Var = new au5(fu5Var2, tt5Var, (String) obj5);
                tt5Var.t = au5Var;
                fu5Var2.n.add(au5Var);
                fu5Var2.R(false);
                return;
            case 12:
                ut5 ut5Var = (ut5) obj6;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj5;
                fu5 fu5Var3 = ut5Var.e;
                lt5 lt5Var = fu5Var3.e;
                tt5 tt5Var2 = ut5Var.c;
                if (bitmapDrawable instanceof cd9) {
                    cd9 cd9Var = (cd9) bitmapDrawable;
                    Object obj7 = (Drawable) lt5Var.i(tt5Var2.d);
                    if (obj7 == null) {
                        lt5Var.o(tt5Var2.d, cd9Var);
                        obj3 = cd9Var;
                    } else {
                        cd9Var.y(false);
                        obj3 = obj7;
                    }
                    fu5Var3.D(tt5Var2.d);
                    obj = tt5Var2.d;
                    obj4 = obj3;
                } else if (bitmapDrawable instanceof fn) {
                    fn fnVar = (fn) bitmapDrawable;
                    if (fnVar.o0) {
                        String str3 = tt5Var2.d;
                        ThreadLocal threadLocal = fu5.I;
                        Object u = fu5Var3.u(str3);
                        if (u == null) {
                            lt5Var.o(tt5Var2.d, fnVar);
                            obj2 = fnVar;
                        } else {
                            fnVar.u();
                            obj2 = u;
                        }
                        fu5Var3.D(tt5Var2.d);
                        obj = tt5Var2.d;
                        obj4 = obj2;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else if (vu8.B(bitmapDrawable)) {
                    BitmapDrawable v = fu5Var3.v(tt5Var2.d);
                    if (v == null) {
                        if (tt5Var2.d.endsWith("_f")) {
                            fu5Var3.d.o(tt5Var2.d, bitmapDrawable);
                            z = false;
                        } else if (!tt5Var2.d.endsWith("_isc") && !tt5Var2.d.endsWith("_nocache") && bitmapDrawable.getBitmap().getWidth() <= bm.p * 80.0f && bitmapDrawable.getBitmap().getHeight() <= bm.p * 80.0f) {
                            fu5Var3.b.o(tt5Var2.d, bitmapDrawable);
                        } else if (!tt5Var2.d.endsWith("_nocache")) {
                            fu5Var3.c.o(tt5Var2.d, bitmapDrawable);
                        }
                    } else {
                        bm.A2(bitmapDrawable.getBitmap());
                        bitmapDrawable = v;
                    }
                    if (z) {
                        fu5Var3.D(tt5Var2.d);
                        obj4 = tt5Var2.d;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else {
                    obj = null;
                }
                fu5Var3.s.c(new ui4(ut5Var, obj4, obj, (byte) 26), tt5Var2.a ? 1L : 0L);
                return;
            case 13:
                ((eu5) obj6).d.v.remove((String) obj5);
                return;
            case 14:
                vu5 vu5Var = (vu5) obj6;
                Uri uri2 = (Uri) obj5;
                vu5Var.getClass();
                try {
                    LaunchActivity launchActivity = (LaunchActivity) vu5Var.a.getParentActivity();
                    if (launchActivity != 0) {
                        Bundle bundle = new Bundle();
                        if (uri2 != null) {
                            bundle.putParcelable("photoUri", uri2);
                        }
                        ?? eVar = new e(bundle);
                        eVar.e = false;
                        eVar.f = false;
                        eVar.c = vu5Var;
                        launchActivity.u0(eVar);
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    vu5Var.r(false, fu5.H(null, uri2, 800.0f, 800.0f, true), null);
                    return;
                }
            case 15:
                a06 a06Var2 = (a06) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                if (tLObject2 instanceof Vector) {
                    Vector vector = (Vector) tLObject2;
                    if (!vector.objects.isEmpty()) {
                        a06Var2.i1.put(Long.valueOf(a06Var2.h1.admin_id), (TLRPC.User) vector.objects.get(0));
                        a06Var2.J1.f();
                        return;
                    }
                    return;
                }
                return;
            case 16:
                uz5 uz5Var = (uz5) obj6;
                if (((TLRPC.TL_error) obj5) == null && (vg1Var = (a06Var = uz5Var.a.c).Z1) != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = a06Var.h1;
                    fh1 fh1Var = vg1Var.a;
                    ArrayList arrayList2 = fh1Var.q0;
                    int size = arrayList2.size();
                    int i = fh1Var.F.h;
                    TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                    TLRPC.TL_channelAdminLogEventActionExportedInviteDelete tL_channelAdminLogEventActionExportedInviteDelete = new TLRPC.TL_channelAdminLogEventActionExportedInviteDelete();
                    tL_channelAdminLogEventActionExportedInviteDelete.invite = tL_chatInviteExported;
                    tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteDelete;
                    tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                    tL_channelAdminLogEvent.user_id = znc.h(fh1Var.getAccountInstance().a).n;
                    if (new fc7(fh1.B0(fh1Var), tL_channelAdminLogEvent, fh1Var.p0, fh1Var.o0, fh1Var.f, fh1Var.U, true).U != ac2.y) {
                        fh1Var.P0();
                        int size2 = arrayList2.size() - size;
                        if (size2 > 0) {
                            fh1Var.E0.N = true;
                            ch1 ch1Var = fh1Var.F;
                            ch1Var.p(ch1Var.h, size2);
                            fh1Var.Z0();
                        }
                        fh1Var.A0.remove(tL_chatInviteExported.link);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                n7 n7Var = (n7) obj5;
                ((k06) obj6).s0(true);
                n7Var.requestFocus();
                bm.g3(new b06(n7Var, (byte) 1));
                return;
            case 18:
                int i2 = JobInfoSchedulerService.a;
                ((JobInfoSchedulerService) obj6).jobFinished((JobParameters) obj5, false);
                return;
            case 19:
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", ((TLRPC.ChatFull) obj6).guard_bot_id);
                ((tb2) obj5).presentFragment(new ProfileActivity(bundle2, null));
                return;
            case 20:
                bm.h3(new f41((k46) obj6, (d71) obj5, (byte) 4), 150L);
                return;
            case 21:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj6;
                languageSelectActivity.e = (ArrayList) obj5;
                languageSelectActivity.c.f();
                return;
            case 22:
                LanguageSelectActivity languageSelectActivity2 = (LanguageSelectActivity) obj6;
                String str4 = (String) obj5;
                if (str4.trim().toLowerCase().length() == 0) {
                    bm.g3(new ek5(languageSelectActivity2, new ArrayList(), (byte) 21));
                    return;
                }
                System.currentTimeMillis();
                ArrayList arrayList3 = new ArrayList();
                int size3 = languageSelectActivity2.h.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    ti6 ti6Var = (ti6) languageSelectActivity2.h.get(i3);
                    if (ti6Var.a.toLowerCase().startsWith(str4) || ti6Var.b.toLowerCase().startsWith(str4)) {
                        arrayList3.add(ti6Var);
                    }
                }
                int size4 = languageSelectActivity2.f.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    ti6 ti6Var2 = (ti6) languageSelectActivity2.f.get(i4);
                    if (ti6Var2.a.toLowerCase().startsWith(str4) || ti6Var2.b.toLowerCase().startsWith(str4)) {
                        arrayList3.add(ti6Var2);
                    }
                }
                bm.g3(new ek5(languageSelectActivity2, arrayList3, (byte) 21));
                return;
            case 23:
                LaunchActivity launchActivity2 = (LaunchActivity) obj6;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) obj5;
                String str5 = LaunchActivity.G1;
                pk7.u1(launchActivity2.P).m4(tL_chatInviteJoinResultWebView.users, false);
                ir0 b2 = ir0.b(launchActivity2.P);
                long j = tL_chatInviteJoinResultWebView.bot_id;
                b2.c(j, j, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            case 24:
                String str6 = LaunchActivity.G1;
                dk.r0((x8) obj6, wi6.M0(2131753880, null), wi6.M0(2131751061, null) + "\n" + ((TLRPC.TL_error) obj5).text, null);
                return;
            case 25:
                b41 b41Var = (b41) obj5;
                String str7 = LaunchActivity.G1;
                if (!((LaunchActivity) obj6).R && LaunchActivity.K1) {
                    b41Var.j();
                    return;
                }
                return;
            case 26:
                LaunchActivity launchActivity3 = (LaunchActivity) obj6;
                uf3 uf3Var = (uf3) obj5;
                String str8 = LaunchActivity.G1;
                launchActivity3.p0.getView().setVisibility(4);
                if (bm.S1()) {
                    ActionBarLayout actionBarLayout = launchActivity3.q0;
                    if (actionBarLayout != null && actionBarLayout.getView() != null && launchActivity3.q0.getView().getVisibility() == 0) {
                        launchActivity3.q0.getView().setVisibility(4);
                    }
                    ActionBarLayout actionBarLayout2 = launchActivity3.r0;
                    if (actionBarLayout2 != null && actionBarLayout2.getView() != null) {
                        launchActivity3.r0.getView().setVisibility(4);
                    }
                }
                if (uf3Var != null) {
                    uf3Var.run();
                    return;
                }
                return;
            case 27:
                String str9 = LaunchActivity.G1;
                ((LaunchActivity) obj6).l0((TL_account.Password) obj5);
                return;
            case 28:
                String str10 = LaunchActivity.G1;
                ((LaunchActivity) obj6).u0((k3c) obj5);
                return;
            default:
                LaunchActivity launchActivity4 = (LaunchActivity) obj6;
                r11 r11Var = (r11) obj5;
                String str11 = LaunchActivity.G1;
                launchActivity4.P0 = null;
                launchActivity4.Q0 = null;
                launchActivity4.R0 = null;
                launchActivity4.S0 = null;
                launchActivity4.V0 = null;
                launchActivity4.T0 = null;
                if (r11Var != null) {
                    r11Var.b();
                    return;
                }
                return;
        }
    }
}
