package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.OverScroller;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class c56 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public c56(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void run() {
        ActionBarLayout actionBarLayout;
        boolean z;
        boolean z2;
        int i;
        int i2 = 6;
        TLRPC.UserFull userFull = null;
        switch (this.a) {
            case 0:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ((TLRPC.User) this.c).id);
                ((e) this.d).presentFragment(new ProfileActivity(bundle, null));
                ((s56) this.b).e2 = true;
                return;
            case 1:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                n56 n56Var = ((m56) this.b).a;
                if (tL_error == null) {
                    boolean z3 = tLObject instanceof tlc;
                    s56 s56Var = n56Var.c;
                    if (z3) {
                        tlc tlcVar = (tlc) tLObject;
                        TLRPC.ChatFull chatFull = s56Var.m1;
                        if (chatFull != null) {
                            chatFull.exported_invite = tlcVar.new_invite;
                        }
                        if (s56Var.c2 != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull.exported_invite;
                            return;
                        }
                        return;
                    }
                    TLRPC.ChatFull chatFull2 = s56Var.m1;
                    if (chatFull2 != null) {
                        int i3 = chatFull2.invitesCount - 1;
                        chatFull2.invitesCount = i3;
                        if (i3 < 0) {
                            chatFull2.invitesCount = 0;
                        }
                        at7.b0(s56Var.a).B1(s56Var.m1.invitesCount, s56Var.Z1);
                    }
                    ki1 ki1Var = s56Var.c2;
                    if (ki1Var != null) {
                        TLRPC.TL_chatInviteExported tL_chatInviteExported2 = s56Var.k1;
                        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                        ui1 ui1Var = ki1Var.a;
                        ArrayList arrayList = ui1Var.t0;
                        int size = arrayList.size();
                        tL_chatInviteExported2.revoked = true;
                        TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke tL_channelAdminLogEventActionExportedInviteRevoke = new TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke();
                        tL_channelAdminLogEventActionExportedInviteRevoke.invite = tL_chatInviteExported2;
                        tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteRevoke;
                        tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                        tL_channelAdminLogEvent.user_id = mfe.h(ui1Var.getAccountInstance().a).n;
                        if (new vh7(ui1.H0(ui1Var), tL_channelAdminLogEvent, ui1Var.s0, ui1Var.r0, ui1Var.f, ui1Var.X, true).U != xd2.y) {
                            ui1Var.W0();
                            int size2 = arrayList.size() - size;
                            if (size2 > 0) {
                                ui1Var.H0.N = true;
                                ri1 ri1Var = ui1Var.I;
                                ri1Var.p(ri1Var.h, size2);
                                ui1Var.g1();
                            }
                            ui1Var.D0.remove(tL_chatInviteExported2.link);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 2:
                c66 c66Var = (c66) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error2 == null) {
                    c66Var.s2 = (TLRPC.TL_chatInviteExported) tLObject2;
                    TLRPC.ChatFull P0 = kq7.w1(c66Var.a).P0(c66Var.o2);
                    if (P0 != null) {
                        P0.exported_invite = c66Var.s2;
                    }
                    if (c66Var.s2.link != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", c66Var.s2.link));
                        x51.j(c66Var.j2).j();
                        c66Var.dismiss();
                    } else {
                        return;
                    }
                }
                c66Var.r2 = false;
                return;
            case 3:
                y56 y56Var = (y56) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                y56Var.h = null;
                y56Var.c = arrayList2;
                y56Var.d = (ArrayList) this.d;
                oda odaVar = y56Var.e;
                odaVar.f(arrayList2, null);
                c66 c66Var2 = y56Var.n;
                c66Var2.F0(y56Var.f - 1);
                y56Var.f();
                if (!odaVar.e() && y56Var.b() <= 2) {
                    c66Var2.s1.e(false, true);
                    return;
                }
                return;
            case 4:
                y66 y66Var = (y66) this.b;
                OverScroller overScroller = (OverScroller) this.c;
                Runnable[] runnableArr = (Runnable[]) this.d;
                if (y66Var.E != null && overScroller.computeScrollOffset()) {
                    y66Var.e0 = Math.max(0.0f, Math.min(y66Var.d0, overScroller.getCurrY()));
                    y66Var.E.invalidate();
                    y66Var.E.postOnAnimation(runnableArr[0]);
                    return;
                }
                return;
            case 5:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                nrd nrdVar = (nrd) this.d;
                String str = LaunchActivity.I1;
                if (tLObject3 instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject3;
                    launchActivity.V0 = nrdVar;
                    launchActivity.T0 = hk4.t(null, tL_wallPaper.document);
                    launchActivity.U0 = tL_wallPaper;
                    hk4.I(nrdVar.I).a0(tL_wallPaper.document, tL_wallPaper, 1, 1);
                    return;
                }
                launchActivity.j0();
                return;
            case 6:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                hc6 hc6Var = (hc6) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                String str2 = LaunchActivity.I1;
                try {
                    hc6Var.run();
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                if (tLObject4 instanceof TLRPC.TL_help_deepLinkInfo) {
                    TLRPC.TL_help_deepLinkInfo tL_help_deepLinkInfo = (TLRPC.TL_help_deepLinkInfo) tLObject4;
                    dl.u0(launchActivity2, tL_help_deepLinkInfo.message, tL_help_deepLinkInfo.update_app);
                    return;
                }
                return;
            case 7:
                TLRPC.User user = (TLRPC.User) this.c;
                String str3 = LaunchActivity.I1;
                kq7.w1(((LaunchActivity) this.b).S).p4(user, true, false);
                ((ge6) this.d).a(user);
                return;
            case 8:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                rx1 rx1Var = (rx1) this.d;
                TLRPC.User user2 = (TLRPC.User) this.c;
                String str4 = LaunchActivity.I1;
                if (tL_error3 != null) {
                    x51.b0(rx1Var).g0(tL_error3, false);
                    return;
                } else if (user2 != null && !zfe.D(user2)) {
                    w50.w(qo6.a0(null, null, 2131747753, zfe.k(user2, true)), x51.b0(rx1Var), 2131623990, 36);
                    return;
                } else {
                    return;
                }
            case 9:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                hc6 hc6Var2 = (hc6) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.d;
                String str5 = LaunchActivity.I1;
                try {
                    hc6Var2.run();
                    if ("APP_VERSION_OUTDATED".equals(tL_error4.text)) {
                        dl.u0(launchActivity3, qo6.M0(2131743269, null), true);
                    } else {
                        launchActivity3.G0(dl.K(launchActivity3, null, qo6.M0(2131751028, null) + "\n" + tL_error4.text));
                    }
                    return;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
            case 10:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                int[] iArr = (int[]) this.c;
                long[] jArr = (long[]) this.d;
                String str6 = LaunchActivity.I1;
                int i4 = iArr[0] - 1;
                iArr[0] = i4;
                if (i4 == 0) {
                    e38.f(launchActivity4.S).k(334, new Object[0]);
                    launchActivity4.q0(jArr, false);
                    return;
                }
                return;
            case 11:
                nrd nrdVar2 = (nrd) this.c;
                String str7 = LaunchActivity.I1;
                nrdVar2.b((File) this.d, nrdVar2.c);
                an.h3(new vc6((LaunchActivity) this.b, (byte) 2));
                return;
            case 12:
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                LaunchActivity launchActivity5 = (LaunchActivity) ((tl) this.b).b;
                String str10 = LaunchActivity.I1;
                if ("rebuild".equals(str8)) {
                    try {
                        launchActivity5.z0(true);
                        if (an.S1() && (actionBarLayout = launchActivity5.u0) != null) {
                            actionBarLayout.W(true, true);
                        }
                        Log.i("tmessages", "DEBUG_THEME rebuilt fragment views");
                        return;
                    } catch (Exception e3) {
                        mk4.g(e3, true);
                        return;
                    }
                } else if ("keys".equals(str8)) {
                    HashSet r = qsd.r();
                    StringBuilder sb = new StringBuilder();
                    Iterator it = r.iterator();
                    while (it.hasNext()) {
                        int intValue = ((Integer) it.next()).intValue();
                        if (sb.length() > 0) {
                            sb.append(',');
                        }
                        sb.append(j9h.c(intValue));
                    }
                    Log.i("tmessages", "DEBUG_THEME keys on screen (" + r.size() + "): " + ((Object) sb));
                    return;
                } else {
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str11 = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (ord.Q0(string) != null && !ord.Q0(string).o()) {
                        str11 = string;
                    }
                    String str12 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (ord.Q0(string2) != null && ord.Q0(string2).o()) {
                        str12 = string2;
                    }
                    String str13 = "night";
                    if (!"night".equals(str8) && ("day".equals(str8) || ord.I.o())) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        str11 = str12;
                    }
                    nrd Q0 = ord.Q0(str11);
                    StringBuilder sb2 = new StringBuilder("DEBUG_THEME ");
                    if (!z) {
                        str13 = "day";
                    }
                    sb2.append(str13);
                    sb2.append(" (");
                    sb2.append(Q0.k());
                    sb2.append("), style ");
                    sb2.append(str9);
                    Log.i("tmessages", sb2.toString());
                    if ("instant".equals(str9)) {
                        e38.e().k(280, Q0, Boolean.FALSE, null, -1);
                        return;
                    } else if ("fade".equals(str9)) {
                        ord.K1(Q0, false, -1, null);
                        return;
                    } else {
                        e38.e().k(280, Q0, Boolean.FALSE, new int[]{launchActivity5.B0.getMeasuredWidth() / 2, launchActivity5.B0.getMeasuredHeight() / 2}, -1, Boolean.valueOf(z), null);
                        return;
                    }
                }
            case 13:
                ((e38) this.b).n(((a38[]) this.c)[0], 262);
                ((hc6) this.d).run();
                return;
            case 14:
                ej6 ej6Var = (ej6) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                String str14 = (String) this.d;
                ej6Var.c();
                if (tLObject5 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject5;
                    if (!TwoStepVerificationActivity.j0(password, false)) {
                        dl.u0(ej6Var.a, qo6.M0(2131743269, null), true);
                    }
                    xi6 xi6Var = new xi6(ej6Var, str14, (byte) 1);
                    if (password.has_password) {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.H = password;
                        twoStepVerificationActivity.I = false;
                        ej6Var.v(twoStepVerificationActivity, false);
                        xi6Var.run();
                        return;
                    }
                    if (!TextUtils.isEmpty(password.email_unconfirmed_pattern)) {
                        i2 = 5;
                    }
                    ybe ybeVar = new ybe(i2, password);
                    ybeVar.j0 = xi6Var;
                    ej6Var.v(ybeVar, false);
                    return;
                }
                return;
            case 15:
                ej6 ej6Var2 = (ej6) this.b;
                Runnable runnable = (Runnable) this.d;
                if (ej6.m == ((Runnable[]) this.c)[0]) {
                    ej6.m = null;
                    ej6Var2.c();
                    runnable.run();
                    return;
                }
                return;
            case 16:
                ej6 ej6Var3 = (ej6) this.b;
                c56 c56Var = (c56) this.d;
                if (ej6.m == ((Runnable[]) this.c)[0]) {
                    ej6.m = null;
                    an.r(c56Var);
                    ej6Var3.c();
                    ej6Var3.n();
                    return;
                }
                return;
            case 17:
                bj6 bj6Var = (bj6) this.b;
                TLObject tLObject6 = (TLObject) this.d;
                TLRPC.User user3 = (TLRPC.User) this.c;
                if (tLObject6 instanceof mqc) {
                    mqc mqcVar = (mqc) tLObject6;
                    bj6Var.getMessagesController().q4(mqcVar.users, false);
                    bj6Var.getMessagesController().j4(mqcVar.chats, false);
                    userFull = mqcVar.full_user;
                }
                TLRPC.UserFull userFull2 = userFull;
                if (userFull2 != null && userFull2.video_calls_available) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                lre.m(user3, false, z2, bj6Var.getParentActivity(), userFull2, bj6Var.getAccountInstance());
                return;
            case 18:
                pj6 pj6Var = (pj6) this.b;
                qj6 qj6Var = (qj6) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                oj6 oj6Var = pj6Var.h;
                if (oj6Var != null && pj6Var.e == qj6Var) {
                    oj6Var.a(clickableSpan);
                    pj6Var.e = null;
                    pj6Var.b.e(true);
                    return;
                }
                return;
            case 19:
                ym6 ym6Var = (ym6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.d;
                int i5 = ym6Var.e;
                if (!ym6Var.w) {
                    if (tLObject7 instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject7;
                        kq7.w1(i5).q4(groupcall.users, false);
                        kq7.w1(i5).j4(groupcall.chats, false);
                        ym6Var.s = groupcall.call;
                        e38.f(i5).k(178, Long.valueOf(ym6Var.s.id));
                    } else if (tL_error5 != null && "GROUPCALL_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        an.h3(new wm6(ym6Var, (byte) 4));
                    }
                    if (ym6Var.L) {
                        Runnable runnable2 = ym6Var.N;
                        if (runnable2 != null) {
                            an.r(runnable2);
                        }
                        wm6 wm6Var = new wm6(ym6Var, (byte) 5);
                        ym6Var.N = wm6Var;
                        if (ym6Var.o()) {
                            i = 5000;
                        } else {
                            i = 20000;
                        }
                        an.i3(wm6Var, i);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                int[] iArr2 = (int[]) this.b;
                Runnable runnable3 = (Runnable) this.d;
                int i6 = iArr2[0] + 1;
                iArr2[0] = i6;
                if (i6 >= ((int[]) this.c)[0] && runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 21:
                xp6 xp6Var = (xp6) this.b;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.d;
                ImageView imageView = new ImageView(xp6Var.getParentActivity());
                imageView.setImageBitmap((Bitmap) this.c);
                ViewGroup viewGroup = (ViewGroup) gLSurfaceView.getParent();
                try {
                    viewGroup.addView(imageView, viewGroup.indexOfChild(gLSurfaceView));
                } catch (Exception e4) {
                    mk4.g(e4, true);
                }
                an.i3(new c56(xp6Var, viewGroup, gLSurfaceView, (byte) 22), 100L);
                return;
            case 22:
                xp6 xp6Var2 = (xp6) this.b;
                try {
                    ((ViewGroup) this.c).removeView((GLSurfaceView) this.d);
                } catch (Exception e5) {
                    mk4.g(e5, true);
                }
                xp6Var2.M = true;
                xp6Var2.finishFragment();
                return;
            case 23:
                xp6 xp6Var3 = (xp6) this.b;
                df[] dfVarArr = (df[]) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                try {
                    dfVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                dfVarArr[0] = null;
                xp6Var3.P0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                xp6Var3.finishFragment();
                return;
            case 24:
                lq6 lq6Var = (lq6) this.b;
                kq6 kq6Var = (kq6) this.c;
                kq6 kq6Var2 = (kq6) this.d;
                ArrayList arrayList3 = lq6Var.M;
                if (kq6Var != null) {
                    arrayList3.remove(kq6Var);
                }
                arrayList3.add(kq6Var2);
                lq6Var.N.k(kq6Var2.a, kq6Var2);
                lq6.q();
                e38.e().k(290, new Object[0]);
                return;
            case 25:
                ((xu6) this.b).W1((String) this.c, (TLRPC.auth_SentCode) this.d);
                return;
            case 26:
                ((xu6) this.b).F1((Bundle) this.c, (TLRPC.auth_SentCode) ((TLObject) this.d), true);
                return;
            case 27:
                EditText editText = (EditText) this.c;
                AtomicReference atomicReference = (AtomicReference) this.d;
                editText.removeTextChangedListener((f10) this.b);
                editText.removeCallbacks((Runnable) atomicReference.get());
                ((Runnable) atomicReference.get()).run();
                return;
            case 28:
                TLObject tLObject8 = (TLObject) this.c;
                Bundle bundle2 = (Bundle) this.d;
                xu6 xu6Var = ((js6) this.b).d0;
                if ((tLObject8 instanceof chc) && xu6Var.J == 3) {
                    xu6Var.finishFragment();
                    xu6Var.j0.run();
                    return;
                } else if (tLObject8 instanceof dhc) {
                    xu6Var.F1(bundle2, ((dhc) tLObject8).sent_code, true);
                    return;
                } else if (tLObject8 instanceof TLRPC.TL_auth_authorization) {
                    xu6Var.S1((TLRPC.TL_auth_authorization) tLObject8, false);
                    return;
                } else {
                    return;
                }
            default:
                jt6 jt6Var = (jt6) this.b;
                TLRPC.FileLocation fileLocation = ((TLRPC.PhotoSize) this.c).location;
                jt6Var.S = fileLocation;
                jt6Var.T = ((TLRPC.PhotoSize) this.d).location;
                jt6Var.e.m(oz5.e(fileLocation), "50_50", jt6Var.f, null);
                return;
        }
    }

    public c56(Object obj, Object obj2, TLRPC.User user, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = user;
    }
}
