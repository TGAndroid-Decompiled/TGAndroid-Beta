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
public final class h56 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public h56(Object obj, Object obj2, Object obj3, byte b) {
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
                ((x56) this.b).e2 = true;
                return;
            case 1:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                s56 s56Var = ((r56) this.b).a;
                if (tL_error == null) {
                    boolean z3 = tLObject instanceof TLRPC.TL_messages_exportedChatInviteReplaced;
                    x56 x56Var = s56Var.c;
                    if (z3) {
                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject;
                        TLRPC.ChatFull chatFull = x56Var.m1;
                        if (chatFull != null) {
                            chatFull.exported_invite = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                        }
                        if (x56Var.c2 != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull.exported_invite;
                            return;
                        }
                        return;
                    }
                    TLRPC.ChatFull chatFull2 = x56Var.m1;
                    if (chatFull2 != null) {
                        int i3 = chatFull2.invitesCount - 1;
                        chatFull2.invitesCount = i3;
                        if (i3 < 0) {
                            chatFull2.invitesCount = 0;
                        }
                        qs7.a0(x56Var.a).A1(x56Var.m1.invitesCount, x56Var.Z1);
                    }
                    oi1 oi1Var = x56Var.c2;
                    if (oi1Var != null) {
                        TLRPC.TL_chatInviteExported tL_chatInviteExported2 = x56Var.k1;
                        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                        yi1 yi1Var = oi1Var.a;
                        ArrayList arrayList = yi1Var.t0;
                        int size = arrayList.size();
                        tL_chatInviteExported2.revoked = true;
                        TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke tL_channelAdminLogEventActionExportedInviteRevoke = new TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke();
                        tL_channelAdminLogEventActionExportedInviteRevoke.invite = tL_chatInviteExported2;
                        tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteRevoke;
                        tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                        tL_channelAdminLogEvent.user_id = yuc.h(yi1Var.getAccountInstance().a).n;
                        if (new qh7(yi1.H0(yi1Var), tL_channelAdminLogEvent, yi1Var.s0, yi1Var.r0, yi1Var.f, yi1Var.X, true).U != ee2.y) {
                            yi1Var.W0();
                            int size2 = arrayList.size() - size;
                            if (size2 > 0) {
                                yi1Var.H0.N = true;
                                vi1 vi1Var = yi1Var.I;
                                vi1Var.p(vi1Var.h, size2);
                                yi1Var.g1();
                            }
                            yi1Var.D0.remove(tL_chatInviteExported2.link);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 2:
                h66 h66Var = (h66) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error2 == null) {
                    h66Var.s2 = (TLRPC.TL_chatInviteExported) tLObject2;
                    TLRPC.ChatFull P0 = cq7.w1(h66Var.a).P0(h66Var.o2);
                    if (P0 != null) {
                        P0.exported_invite = h66Var.s2;
                    }
                    if (h66Var.s2.link != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", h66Var.s2.link));
                        b61.j(h66Var.j2).j();
                        h66Var.dismiss();
                    } else {
                        return;
                    }
                }
                h66Var.r2 = false;
                return;
            case 3:
                d66 d66Var = (d66) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                d66Var.h = null;
                d66Var.c = arrayList2;
                d66Var.d = (ArrayList) this.d;
                wca wcaVar = d66Var.e;
                wcaVar.f(arrayList2, null);
                h66 h66Var2 = d66Var.n;
                h66Var2.F0(d66Var.f - 1);
                d66Var.f();
                if (!wcaVar.e() && d66Var.b() <= 2) {
                    h66Var2.s1.e(false, true);
                    return;
                }
                return;
            case 4:
                d76 d76Var = (d76) this.b;
                OverScroller overScroller = (OverScroller) this.c;
                Runnable[] runnableArr = (Runnable[]) this.d;
                if (d76Var.E != null && overScroller.computeScrollOffset()) {
                    d76Var.e0 = Math.max(0.0f, Math.min(d76Var.d0, overScroller.getCurrY()));
                    d76Var.E.invalidate();
                    d76Var.E.postOnAnimation(runnableArr[0]);
                    return;
                }
                return;
            case 5:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                c7c c7cVar = (c7c) this.d;
                String str = LaunchActivity.I1;
                if (tLObject3 instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject3;
                    launchActivity.V0 = c7cVar;
                    launchActivity.T0 = mk4.t(null, tL_wallPaper.document);
                    launchActivity.U0 = tL_wallPaper;
                    mk4.I(c7cVar.I).a0(tL_wallPaper.document, tL_wallPaper, 1, 1);
                    return;
                }
                launchActivity.j0();
                return;
            case 6:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                mc6 mc6Var = (mc6) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                String str2 = LaunchActivity.I1;
                try {
                    mc6Var.run();
                } catch (Exception e) {
                    rk4.g(e, true);
                }
                if (tLObject4 instanceof TLRPC.TL_help_deepLinkInfo) {
                    TLRPC.TL_help_deepLinkInfo tL_help_deepLinkInfo = (TLRPC.TL_help_deepLinkInfo) tLObject4;
                    el.u0(launchActivity2, tL_help_deepLinkInfo.message, tL_help_deepLinkInfo.update_app);
                    return;
                }
                return;
            case 7:
                TLRPC.User user = (TLRPC.User) this.c;
                String str3 = LaunchActivity.I1;
                cq7.w1(((LaunchActivity) this.b).S).o4(user, true, false);
                ((le6) this.d).a(user);
                return;
            case 8:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                wx1 wx1Var = (wx1) this.d;
                TLRPC.User user2 = (TLRPC.User) this.c;
                String str4 = LaunchActivity.I1;
                if (tL_error3 != null) {
                    b61.b0(wx1Var).g0(tL_error3, false);
                    return;
                } else if (user2 != null && !lvc.D(user2)) {
                    y50.w(uo6.a0(null, null, 2131747753, lvc.k(user2, true)), b61.b0(wx1Var), 2131623990, 36);
                    return;
                } else {
                    return;
                }
            case 9:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                mc6 mc6Var2 = (mc6) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.d;
                String str5 = LaunchActivity.I1;
                try {
                    mc6Var2.run();
                    if ("APP_VERSION_OUTDATED".equals(tL_error4.text)) {
                        el.u0(launchActivity3, uo6.M0(2131743269, null), true);
                    } else {
                        launchActivity3.G0(el.K(launchActivity3, null, uo6.M0(2131751028, null) + "\n" + tL_error4.text));
                    }
                    return;
                } catch (Exception e2) {
                    rk4.g(e2, true);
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
                    v28.f(launchActivity4.S).k(334, new Object[0]);
                    launchActivity4.q0(jArr, false);
                    return;
                }
                return;
            case 11:
                c7c c7cVar2 = (c7c) this.c;
                String str7 = LaunchActivity.I1;
                c7cVar2.b((File) this.d, c7cVar2.c);
                cn.g3(new ad6((LaunchActivity) this.b, (byte) 2));
                return;
            case 12:
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                LaunchActivity launchActivity5 = (LaunchActivity) ((vl) this.b).b;
                String str10 = LaunchActivity.I1;
                if ("rebuild".equals(str8)) {
                    try {
                        launchActivity5.z0(true);
                        if (cn.S1() && (actionBarLayout = launchActivity5.u0) != null) {
                            actionBarLayout.W(true, true);
                        }
                        Log.i("tmessages", "DEBUG_THEME rebuilt fragment views");
                        return;
                    } catch (Exception e3) {
                        rk4.g(e3, true);
                        return;
                    }
                } else if ("keys".equals(str8)) {
                    HashSet r = f8c.r();
                    StringBuilder sb = new StringBuilder();
                    Iterator it = r.iterator();
                    while (it.hasNext()) {
                        int intValue = ((Integer) it.next()).intValue();
                        if (sb.length() > 0) {
                            sb.append(',');
                        }
                        sb.append(nof.c(intValue));
                    }
                    Log.i("tmessages", "DEBUG_THEME keys on screen (" + r.size() + "): " + ((Object) sb));
                    return;
                } else {
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str11 = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (d7c.Q0(string) != null && !d7c.Q0(string).o()) {
                        str11 = string;
                    }
                    String str12 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (d7c.Q0(string2) != null && d7c.Q0(string2).o()) {
                        str12 = string2;
                    }
                    String str13 = "night";
                    if (!"night".equals(str8) && ("day".equals(str8) || d7c.I.o())) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        str11 = str12;
                    }
                    c7c Q0 = d7c.Q0(str11);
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
                        v28.e().k(280, Q0, Boolean.FALSE, null, -1);
                        return;
                    } else if ("fade".equals(str9)) {
                        d7c.K1(Q0, false, -1, null);
                        return;
                    } else {
                        v28.e().k(280, Q0, Boolean.FALSE, new int[]{launchActivity5.B0.getMeasuredWidth() / 2, launchActivity5.B0.getMeasuredHeight() / 2}, -1, Boolean.valueOf(z), null);
                        return;
                    }
                }
            case 13:
                ((v28) this.b).n(((r28[]) this.c)[0], 262);
                ((mc6) this.d).run();
                return;
            case 14:
                ij6 ij6Var = (ij6) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                String str14 = (String) this.d;
                ij6Var.c();
                if (tLObject5 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject5;
                    if (!TwoStepVerificationActivity.i0(password, false)) {
                        el.u0(ij6Var.a, uo6.M0(2131743269, null), true);
                    }
                    bj6 bj6Var = new bj6(ij6Var, str14, (byte) 2);
                    if (password.has_password) {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.H = password;
                        twoStepVerificationActivity.I = false;
                        ij6Var.v(twoStepVerificationActivity, false);
                        bj6Var.run();
                        return;
                    }
                    if (!TextUtils.isEmpty(password.email_unconfirmed_pattern)) {
                        i2 = 5;
                    }
                    lrc lrcVar = new lrc(i2, password);
                    lrcVar.j0 = bj6Var;
                    ij6Var.v(lrcVar, false);
                    return;
                }
                return;
            case 15:
                ij6 ij6Var2 = (ij6) this.b;
                Runnable runnable = (Runnable) this.d;
                if (ij6.m == ((Runnable[]) this.c)[0]) {
                    ij6.m = null;
                    ij6Var2.c();
                    runnable.run();
                    return;
                }
                return;
            case 16:
                ij6 ij6Var3 = (ij6) this.b;
                h56 h56Var = (h56) this.d;
                if (ij6.m == ((Runnable[]) this.c)[0]) {
                    ij6.m = null;
                    cn.r(h56Var);
                    ij6Var3.c();
                    ij6Var3.n();
                    return;
                }
                return;
            case 17:
                fj6 fj6Var = (fj6) this.b;
                TLObject tLObject6 = (TLObject) this.d;
                TLRPC.User user3 = (TLRPC.User) this.c;
                if (tLObject6 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject6;
                    fj6Var.getMessagesController().p4(tL_users_userFull.users, false);
                    fj6Var.getMessagesController().i4(tL_users_userFull.chats, false);
                    userFull = tL_users_userFull.full_user;
                }
                TLRPC.UserFull userFull2 = userFull;
                if (userFull2 != null && userFull2.video_calls_available) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                t6d.m(user3, false, z2, fj6Var.getParentActivity(), userFull2, fj6Var.getAccountInstance());
                return;
            case 18:
                tj6 tj6Var = (tj6) this.b;
                uj6 uj6Var = (uj6) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                sj6 sj6Var = tj6Var.h;
                if (sj6Var != null && tj6Var.e == uj6Var) {
                    sj6Var.a(clickableSpan);
                    tj6Var.e = null;
                    tj6Var.b.e(true);
                    return;
                }
                return;
            case 19:
                cn6 cn6Var = (cn6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.d;
                int i5 = cn6Var.e;
                if (!cn6Var.w) {
                    if (tLObject7 instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject7;
                        cq7.w1(i5).p4(groupcall.users, false);
                        cq7.w1(i5).i4(groupcall.chats, false);
                        cn6Var.s = groupcall.call;
                        v28.f(i5).k(178, Long.valueOf(cn6Var.s.id));
                    } else if (tL_error5 != null && "GROUPCALL_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        cn.g3(new an6(cn6Var, (byte) 4));
                    }
                    if (cn6Var.L) {
                        Runnable runnable2 = cn6Var.N;
                        if (runnable2 != null) {
                            cn.r(runnable2);
                        }
                        an6 an6Var = new an6(cn6Var, (byte) 5);
                        cn6Var.N = an6Var;
                        if (cn6Var.o()) {
                            i = 5000;
                        } else {
                            i = 20000;
                        }
                        cn.h3(an6Var, i);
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
                bq6 bq6Var = (bq6) this.b;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.d;
                ImageView imageView = new ImageView(bq6Var.getParentActivity());
                imageView.setImageBitmap((Bitmap) this.c);
                ViewGroup viewGroup = (ViewGroup) gLSurfaceView.getParent();
                try {
                    viewGroup.addView(imageView, viewGroup.indexOfChild(gLSurfaceView));
                } catch (Exception e4) {
                    rk4.g(e4, true);
                }
                cn.h3(new h56(bq6Var, viewGroup, gLSurfaceView, (byte) 22), 100L);
                return;
            case 22:
                bq6 bq6Var2 = (bq6) this.b;
                try {
                    ((ViewGroup) this.c).removeView((GLSurfaceView) this.d);
                } catch (Exception e5) {
                    rk4.g(e5, true);
                }
                bq6Var2.M = true;
                bq6Var2.finishFragment();
                return;
            case 23:
                bq6 bq6Var3 = (bq6) this.b;
                ef[] efVarArr = (ef[]) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                try {
                    efVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                efVarArr[0] = null;
                bq6Var3.P0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                bq6Var3.finishFragment();
                return;
            case 24:
                pq6 pq6Var = (pq6) this.b;
                oq6 oq6Var = (oq6) this.c;
                oq6 oq6Var2 = (oq6) this.d;
                ArrayList arrayList3 = pq6Var.M;
                if (oq6Var != null) {
                    arrayList3.remove(oq6Var);
                }
                arrayList3.add(oq6Var2);
                pq6Var.N.k(oq6Var2.a, oq6Var2);
                pq6.q();
                v28.e().k(290, new Object[0]);
                return;
            case 25:
                ((bv6) this.b).W1((String) this.c, (TLRPC.auth_SentCode) this.d);
                return;
            case 26:
                ((bv6) this.b).F1((Bundle) this.c, (TLRPC.auth_SentCode) ((TLObject) this.d), true);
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
                bv6 bv6Var = ((ns6) this.b).d0;
                if ((tLObject8 instanceof TL_account.TL_emailVerified) && bv6Var.J == 3) {
                    bv6Var.finishFragment();
                    bv6Var.j0.run();
                    return;
                } else if (tLObject8 instanceof TL_account.TL_emailVerifiedLogin) {
                    bv6Var.F1(bundle2, ((TL_account.TL_emailVerifiedLogin) tLObject8).sent_code, true);
                    return;
                } else if (tLObject8 instanceof TLRPC.TL_auth_authorization) {
                    bv6Var.S1((TLRPC.TL_auth_authorization) tLObject8, false);
                    return;
                } else {
                    return;
                }
            default:
                nt6 nt6Var = (nt6) this.b;
                TLRPC.FileLocation fileLocation = ((TLRPC.PhotoSize) this.c).location;
                nt6Var.S = fileLocation;
                nt6Var.T = ((TLRPC.PhotoSize) this.d).location;
                nt6Var.e.m(tz5.e(fileLocation), "50_50", nt6Var.f, null);
                return;
        }
    }

    public h56(Object obj, Object obj2, TLRPC.User user, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = user;
    }
}
