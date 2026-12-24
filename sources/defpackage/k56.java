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
public final class k56 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public k56(Object obj, Object obj2, Object obj3, byte b) {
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
                ((a66) this.b).e2 = true;
                return;
            case 1:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                v56 v56Var = ((u56) this.b).a;
                if (tL_error == null) {
                    boolean z3 = tLObject instanceof TLRPC.TL_messages_exportedChatInviteReplaced;
                    a66 a66Var = v56Var.c;
                    if (z3) {
                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject;
                        TLRPC.ChatFull chatFull = a66Var.m1;
                        if (chatFull != null) {
                            chatFull.exported_invite = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                        }
                        if (a66Var.c2 != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull.exported_invite;
                            return;
                        }
                        return;
                    }
                    TLRPC.ChatFull chatFull2 = a66Var.m1;
                    if (chatFull2 != null) {
                        int i3 = chatFull2.invitesCount - 1;
                        chatFull2.invitesCount = i3;
                        if (i3 < 0) {
                            chatFull2.invitesCount = 0;
                        }
                        et7.a0(a66Var.a).A1(a66Var.m1.invitesCount, a66Var.Z1);
                    }
                    qi1 qi1Var = a66Var.c2;
                    if (qi1Var != null) {
                        TLRPC.TL_chatInviteExported tL_chatInviteExported2 = a66Var.k1;
                        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                        aj1 aj1Var = qi1Var.a;
                        ArrayList arrayList = aj1Var.t0;
                        int size = arrayList.size();
                        tL_chatInviteExported2.revoked = true;
                        TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke tL_channelAdminLogEventActionExportedInviteRevoke = new TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke();
                        tL_channelAdminLogEventActionExportedInviteRevoke.invite = tL_chatInviteExported2;
                        tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteRevoke;
                        tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                        tL_channelAdminLogEvent.user_id = hwc.h(aj1Var.getAccountInstance().a).n;
                        if (new fi7(aj1.H0(aj1Var), tL_channelAdminLogEvent, aj1Var.s0, aj1Var.r0, aj1Var.f, aj1Var.X, true).U != fe2.y) {
                            aj1Var.W0();
                            int size2 = arrayList.size() - size;
                            if (size2 > 0) {
                                aj1Var.H0.N = true;
                                xi1 xi1Var = aj1Var.I;
                                xi1Var.p(xi1Var.h, size2);
                                aj1Var.g1();
                            }
                            aj1Var.D0.remove(tL_chatInviteExported2.link);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 2:
                k66 k66Var = (k66) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error2 == null) {
                    k66Var.s2 = (TLRPC.TL_chatInviteExported) tLObject2;
                    TLRPC.ChatFull O0 = pq7.v1(k66Var.a).O0(k66Var.o2);
                    if (O0 != null) {
                        O0.exported_invite = k66Var.s2;
                    }
                    if (k66Var.s2.link != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", k66Var.s2.link));
                        d61.j(k66Var.j2).j();
                        k66Var.dismiss();
                    } else {
                        return;
                    }
                }
                k66Var.r2 = false;
                return;
            case 3:
                g66 g66Var = (g66) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                g66Var.h = null;
                g66Var.c = arrayList2;
                g66Var.d = (ArrayList) this.d;
                wda wdaVar = g66Var.e;
                wdaVar.f(arrayList2, null);
                k66 k66Var2 = g66Var.n;
                k66Var2.F0(g66Var.f - 1);
                g66Var.f();
                if (!wdaVar.e() && g66Var.b() <= 2) {
                    k66Var2.s1.e(false, true);
                    return;
                }
                return;
            case 4:
                g76 g76Var = (g76) this.b;
                OverScroller overScroller = (OverScroller) this.c;
                Runnable[] runnableArr = (Runnable[]) this.d;
                if (g76Var.E != null && overScroller.computeScrollOffset()) {
                    g76Var.e0 = Math.max(0.0f, Math.min(g76Var.d0, overScroller.getCurrY()));
                    g76Var.E.invalidate();
                    g76Var.E.postOnAnimation(runnableArr[0]);
                    return;
                }
                return;
            case 5:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                pc6 pc6Var = (pc6) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str = LaunchActivity.J1;
                try {
                    pc6Var.run();
                } catch (Exception e) {
                    tk4.g(e, true);
                }
                if (tLObject3 instanceof TLRPC.TL_help_deepLinkInfo) {
                    TLRPC.TL_help_deepLinkInfo tL_help_deepLinkInfo = (TLRPC.TL_help_deepLinkInfo) tLObject3;
                    el.u0(launchActivity, tL_help_deepLinkInfo.message, tL_help_deepLinkInfo.update_app);
                    return;
                }
                return;
            case 6:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                k8c k8cVar = (k8c) this.d;
                String str2 = LaunchActivity.J1;
                if (tLObject4 instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject4;
                    launchActivity2.V0 = k8cVar;
                    launchActivity2.T0 = ok4.t(null, tL_wallPaper.document);
                    launchActivity2.U0 = tL_wallPaper;
                    ok4.I(k8cVar.I).a0(tL_wallPaper.document, tL_wallPaper, 1, 1);
                    return;
                }
                launchActivity2.j0();
                return;
            case 7:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                pc6 pc6Var2 = (pc6) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                String str3 = LaunchActivity.J1;
                try {
                    pc6Var2.run();
                    if ("APP_VERSION_OUTDATED".equals(tL_error3.text)) {
                        el.u0(launchActivity3, xo6.M0(2131743266, null), true);
                    } else {
                        launchActivity3.G0(el.K(launchActivity3, null, xo6.M0(2131751028, null) + "\n" + tL_error3.text));
                    }
                    return;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
            case 8:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                yx1 yx1Var = (yx1) this.d;
                TLRPC.User user = (TLRPC.User) this.c;
                String str4 = LaunchActivity.J1;
                if (tL_error4 != null) {
                    d61.b0(yx1Var).g0(tL_error4, false);
                    return;
                } else if (user != null && !uwc.D(user)) {
                    y50.w(xo6.a0(null, null, 2131747750, uwc.k(user, true)), d61.b0(yx1Var), 2131623990, 36);
                    return;
                } else {
                    return;
                }
            case 9:
                TLRPC.User user2 = (TLRPC.User) this.c;
                String str5 = LaunchActivity.J1;
                pq7.v1(((LaunchActivity) this.b).S).n4(user2, true, false);
                ((le6) this.d).a(user2);
                return;
            case 10:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                int[] iArr = (int[]) this.c;
                long[] jArr = (long[]) this.d;
                String str6 = LaunchActivity.J1;
                int i4 = iArr[0] - 1;
                iArr[0] = i4;
                if (i4 == 0) {
                    j38.f(launchActivity4.S).k(334, new Object[0]);
                    launchActivity4.q0(jArr, false);
                    return;
                }
                return;
            case 11:
                k8c k8cVar2 = (k8c) this.c;
                String str7 = LaunchActivity.J1;
                k8cVar2.b((File) this.d, k8cVar2.c);
                cn.g3(new zc6((LaunchActivity) this.b, (byte) 3));
                return;
            case 12:
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                LaunchActivity launchActivity5 = (LaunchActivity) ((vl) this.b).b;
                String str10 = LaunchActivity.J1;
                if ("rebuild".equals(str8)) {
                    try {
                        launchActivity5.z0(true);
                        if (cn.S1() && (actionBarLayout = launchActivity5.u0) != null) {
                            actionBarLayout.W(true, true);
                        }
                        Log.i("tmessages", "DEBUG_THEME rebuilt fragment views");
                        return;
                    } catch (Exception e3) {
                        tk4.g(e3, true);
                        return;
                    }
                } else if ("keys".equals(str8)) {
                    HashSet r = n9c.r();
                    StringBuilder sb = new StringBuilder();
                    Iterator it = r.iterator();
                    while (it.hasNext()) {
                        int intValue = ((Integer) it.next()).intValue();
                        if (sb.length() > 0) {
                            sb.append(',');
                        }
                        sb.append(tpf.c(intValue));
                    }
                    Log.i("tmessages", "DEBUG_THEME keys on screen (" + r.size() + "): " + ((Object) sb));
                    return;
                } else {
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str11 = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (l8c.Q0(string) != null && !l8c.Q0(string).o()) {
                        str11 = string;
                    }
                    String str12 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (l8c.Q0(string2) != null && l8c.Q0(string2).o()) {
                        str12 = string2;
                    }
                    String str13 = "night";
                    if (!"night".equals(str8) && ("day".equals(str8) || l8c.I.o())) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        str11 = str12;
                    }
                    k8c Q0 = l8c.Q0(str11);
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
                        j38.e().k(280, Q0, Boolean.FALSE, null, -1);
                        return;
                    } else if ("fade".equals(str9)) {
                        l8c.K1(Q0, false, -1, null);
                        return;
                    } else {
                        j38.e().k(280, Q0, Boolean.FALSE, new int[]{launchActivity5.B0.getMeasuredWidth() / 2, launchActivity5.B0.getMeasuredHeight() / 2}, -1, Boolean.valueOf(z), null);
                        return;
                    }
                }
            case 13:
                ((j38) this.b).n(((f38[]) this.c)[0], 262);
                ((pc6) this.d).run();
                return;
            case 14:
                kj6 kj6Var = (kj6) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                String str14 = (String) this.d;
                kj6Var.c();
                if (tLObject5 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject5;
                    if (!TwoStepVerificationActivity.i0(password, false)) {
                        el.u0(kj6Var.a, xo6.M0(2131743266, null), true);
                    }
                    dj6 dj6Var = new dj6(kj6Var, str14, (byte) 2);
                    if (password.has_password) {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.H = password;
                        twoStepVerificationActivity.I = false;
                        kj6Var.v(twoStepVerificationActivity, false);
                        dj6Var.run();
                        return;
                    }
                    if (!TextUtils.isEmpty(password.email_unconfirmed_pattern)) {
                        i2 = 5;
                    }
                    usc uscVar = new usc(i2, password);
                    uscVar.j0 = dj6Var;
                    kj6Var.v(uscVar, false);
                    return;
                }
                return;
            case 15:
                kj6 kj6Var2 = (kj6) this.b;
                Runnable runnable = (Runnable) this.d;
                if (kj6.m == ((Runnable[]) this.c)[0]) {
                    kj6.m = null;
                    kj6Var2.c();
                    runnable.run();
                    return;
                }
                return;
            case 16:
                kj6 kj6Var3 = (kj6) this.b;
                k56 k56Var = (k56) this.d;
                if (kj6.m == ((Runnable[]) this.c)[0]) {
                    kj6.m = null;
                    cn.r(k56Var);
                    kj6Var3.c();
                    kj6Var3.n();
                    return;
                }
                return;
            case 17:
                hj6 hj6Var = (hj6) this.b;
                TLObject tLObject6 = (TLObject) this.d;
                TLRPC.User user3 = (TLRPC.User) this.c;
                if (tLObject6 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject6;
                    hj6Var.getMessagesController().o4(tL_users_userFull.users, false);
                    hj6Var.getMessagesController().h4(tL_users_userFull.chats, false);
                    userFull = tL_users_userFull.full_user;
                }
                TLRPC.UserFull userFull2 = userFull;
                if (userFull2 != null && userFull2.video_calls_available) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                d8d.m(user3, false, z2, hj6Var.getParentActivity(), userFull2, hj6Var.getAccountInstance());
                return;
            case 18:
                vj6 vj6Var = (vj6) this.b;
                wj6 wj6Var = (wj6) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                uj6 uj6Var = vj6Var.h;
                if (uj6Var != null && vj6Var.e == wj6Var) {
                    uj6Var.a(clickableSpan);
                    vj6Var.e = null;
                    vj6Var.b.e(true);
                    return;
                }
                return;
            case 19:
                fn6 fn6Var = (fn6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.d;
                int i5 = fn6Var.e;
                if (!fn6Var.w) {
                    if (tLObject7 instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject7;
                        pq7.v1(i5).o4(groupcall.users, false);
                        pq7.v1(i5).h4(groupcall.chats, false);
                        fn6Var.s = groupcall.call;
                        j38.f(i5).k(178, Long.valueOf(fn6Var.s.id));
                    } else if (tL_error5 != null && "GROUPCALL_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        cn.g3(new dn6(fn6Var, (byte) 4));
                    }
                    if (fn6Var.L) {
                        Runnable runnable2 = fn6Var.N;
                        if (runnable2 != null) {
                            cn.r(runnable2);
                        }
                        dn6 dn6Var = new dn6(fn6Var, (byte) 5);
                        fn6Var.N = dn6Var;
                        if (fn6Var.o()) {
                            i = 5000;
                        } else {
                            i = 20000;
                        }
                        cn.h3(dn6Var, i);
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
                eq6 eq6Var = (eq6) this.b;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.d;
                ImageView imageView = new ImageView(eq6Var.getParentActivity());
                imageView.setImageBitmap((Bitmap) this.c);
                ViewGroup viewGroup = (ViewGroup) gLSurfaceView.getParent();
                try {
                    viewGroup.addView(imageView, viewGroup.indexOfChild(gLSurfaceView));
                } catch (Exception e4) {
                    tk4.g(e4, true);
                }
                cn.h3(new k56(eq6Var, viewGroup, gLSurfaceView, (byte) 22), 100L);
                return;
            case 22:
                eq6 eq6Var2 = (eq6) this.b;
                try {
                    ((ViewGroup) this.c).removeView((GLSurfaceView) this.d);
                } catch (Exception e5) {
                    tk4.g(e5, true);
                }
                eq6Var2.M = true;
                eq6Var2.finishFragment();
                return;
            case 23:
                eq6 eq6Var3 = (eq6) this.b;
                ef[] efVarArr = (ef[]) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                try {
                    efVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                efVarArr[0] = null;
                eq6Var3.P0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                eq6Var3.finishFragment();
                return;
            case 24:
                sq6 sq6Var = (sq6) this.b;
                rq6 rq6Var = (rq6) this.c;
                rq6 rq6Var2 = (rq6) this.d;
                ArrayList arrayList3 = sq6Var.M;
                if (rq6Var != null) {
                    arrayList3.remove(rq6Var);
                }
                arrayList3.add(rq6Var2);
                sq6Var.N.k(rq6Var2.a, rq6Var2);
                sq6.q();
                j38.e().k(290, new Object[0]);
                return;
            case 25:
                ((ev6) this.b).W1((String) this.c, (TLRPC.auth_SentCode) this.d);
                return;
            case 26:
                ((ev6) this.b).F1((Bundle) this.c, (TLRPC.auth_SentCode) ((TLObject) this.d), true);
                return;
            case 27:
                EditText editText = (EditText) this.c;
                AtomicReference atomicReference = (AtomicReference) this.d;
                editText.removeTextChangedListener((h10) this.b);
                editText.removeCallbacks((Runnable) atomicReference.get());
                ((Runnable) atomicReference.get()).run();
                return;
            case 28:
                TLObject tLObject8 = (TLObject) this.c;
                Bundle bundle2 = (Bundle) this.d;
                ev6 ev6Var = ((ps6) this.b).d0;
                if ((tLObject8 instanceof TL_account.TL_emailVerified) && ev6Var.J == 3) {
                    ev6Var.finishFragment();
                    ev6Var.j0.run();
                    return;
                } else if (tLObject8 instanceof TL_account.TL_emailVerifiedLogin) {
                    ev6Var.F1(bundle2, ((TL_account.TL_emailVerifiedLogin) tLObject8).sent_code, true);
                    return;
                } else if (tLObject8 instanceof TLRPC.TL_auth_authorization) {
                    ev6Var.S1((TLRPC.TL_auth_authorization) tLObject8, false);
                    return;
                } else {
                    return;
                }
            default:
                qt6 qt6Var = (qt6) this.b;
                TLRPC.FileLocation fileLocation = ((TLRPC.PhotoSize) this.c).location;
                qt6Var.S = fileLocation;
                qt6Var.T = ((TLRPC.PhotoSize) this.d).location;
                qt6Var.e.m(xz5.e(fileLocation), "50_50", qt6Var.f, null);
                return;
        }
    }

    public k56(Object obj, Object obj2, TLRPC.User user, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = user;
    }
}
