package defpackage;

import android.app.Activity;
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
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class t46 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public t46(TLRPC.TL_error tL_error, zw1 zw1Var, TLRPC.User user) {
        this.a = (byte) 5;
        this.c = tL_error;
        this.b = zw1Var;
        this.d = user;
    }

    @Override
    public final void run() {
        ActionBarLayout actionBarLayout;
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8 = 5;
        TLRPC.UserFull userFull = null;
        switch (this.a) {
            case 0:
                c56 c56Var = (c56) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                if (tL_error == null) {
                    c56Var.s2 = (TLRPC.TL_chatInviteExported) tLObject;
                    TLRPC.ChatFull N0 = ep7.s1(c56Var.a).N0(c56Var.o2);
                    if (N0 != null) {
                        N0.exported_invite = c56Var.s2;
                    }
                    if (c56Var.s2.link != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", c56Var.s2.link));
                        d51.j(c56Var.j2).j();
                        c56Var.dismiss();
                    } else {
                        return;
                    }
                }
                c56Var.r2 = false;
                return;
            case 1:
                y46 y46Var = (y46) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                y46Var.h = null;
                y46Var.c = arrayList;
                y46Var.d = (ArrayList) this.d;
                ica icaVar = y46Var.e;
                icaVar.f(arrayList, null);
                c56 c56Var2 = y46Var.n;
                c56Var2.E0(y46Var.f - 1);
                y46Var.f();
                if (!icaVar.e() && y46Var.b() <= 2) {
                    c56Var2.s1.e(false, true);
                    return;
                }
                return;
            case 2:
                y56 y56Var = (y56) this.b;
                OverScroller overScroller = (OverScroller) this.c;
                Runnable[] runnableArr = (Runnable[]) this.d;
                if (y56Var.E != null && overScroller.computeScrollOffset()) {
                    y56Var.e0 = Math.max(0.0f, Math.min(y56Var.d0, overScroller.getCurrY()));
                    y56Var.E.invalidate();
                    y56Var.E.postOnAnimation(runnableArr[0]);
                    return;
                }
                return;
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                i6c i6cVar = (i6c) this.c;
                String str = LaunchActivity.G1;
                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                    launchActivity.V0 = i6cVar;
                    launchActivity.T0 = kj4.s(null, tL_wallPaper.document);
                    launchActivity.U0 = tL_wallPaper;
                    kj4.H(i6cVar.I).Z(tL_wallPaper.document, tL_wallPaper, 1, 1);
                    return;
                }
                launchActivity.i0();
                return;
            case 4:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                xb6 xb6Var = (xb6) this.d;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                String str2 = LaunchActivity.G1;
                try {
                    xb6Var.run();
                    if ("APP_VERSION_OUTDATED".equals(tL_error2.text)) {
                        ek.u0(launchActivity2, on6.M0(2131743342, null), true);
                    } else {
                        launchActivity2.F0(ek.K(launchActivity2, null, on6.M0(2131751064, null) + "\n" + tL_error2.text));
                    }
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 5:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                zw1 zw1Var = (zw1) this.b;
                TLRPC.User user = (TLRPC.User) this.d;
                String str3 = LaunchActivity.G1;
                if (tL_error3 != null) {
                    d51.b0(zw1Var).g0(tL_error3, false);
                    return;
                } else if (user != null && !muc.D(user)) {
                    y40.w(on6.a0(null, null, 2131747794, muc.k(user, true)), d51.b0(zw1Var), 2131623990, 36);
                    return;
                } else {
                    return;
                }
            case 6:
                TLRPC.User user2 = (TLRPC.User) this.c;
                String str4 = LaunchActivity.G1;
                ep7.s1(((LaunchActivity) this.b).S).j4(user2, true, false);
                ((ed6) this.d).a(user2);
                return;
            case 7:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                int[] iArr = (int[]) this.c;
                long[] jArr = (long[]) this.d;
                String str5 = LaunchActivity.G1;
                int i9 = iArr[0] - 1;
                iArr[0] = i9;
                if (i9 == 0) {
                    v18.f(launchActivity3.S).k(330, new Object[0]);
                    launchActivity3.p0(jArr, false);
                    return;
                }
                return;
            case 8:
                i6c i6cVar2 = (i6c) this.c;
                String str6 = LaunchActivity.G1;
                i6cVar2.b((File) this.d, i6cVar2.c);
                cm.f3(new sb6((LaunchActivity) this.b, (byte) 1));
                return;
            case 9:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                xb6 xb6Var2 = (xb6) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str7 = LaunchActivity.G1;
                try {
                    xb6Var2.run();
                } catch (Exception e2) {
                    pj4.g(e2, true);
                }
                if (tLObject3 instanceof TLRPC.TL_help_deepLinkInfo) {
                    TLRPC.TL_help_deepLinkInfo tL_help_deepLinkInfo = (TLRPC.TL_help_deepLinkInfo) tLObject3;
                    ek.u0(launchActivity4, tL_help_deepLinkInfo.message, tL_help_deepLinkInfo.update_app);
                    return;
                }
                return;
            case 10:
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                LaunchActivity launchActivity5 = (LaunchActivity) ((vk) this.b).b;
                String str10 = LaunchActivity.G1;
                if ("rebuild".equals(str8)) {
                    try {
                        launchActivity5.y0(true);
                        if (cm.R1() && (actionBarLayout = launchActivity5.u0) != null) {
                            actionBarLayout.V(true, true);
                        }
                        Log.i("tmessages", "DEBUG_THEME rebuilt fragment views");
                        return;
                    } catch (Exception e3) {
                        pj4.g(e3, true);
                        return;
                    }
                } else if ("keys".equals(str8)) {
                    HashSet r = m7c.r();
                    StringBuilder sb = new StringBuilder();
                    Iterator it = r.iterator();
                    while (it.hasNext()) {
                        int intValue = ((Integer) it.next()).intValue();
                        if (sb.length() > 0) {
                            sb.append(',');
                        }
                        sb.append(gnf.c(intValue));
                    }
                    Log.i("tmessages", "DEBUG_THEME keys on screen (" + r.size() + "): " + ((Object) sb));
                    return;
                } else {
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str11 = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (j6c.O0(string) != null && !j6c.O0(string).o()) {
                        str11 = string;
                    }
                    String str12 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (j6c.O0(string2) != null && j6c.O0(string2).o()) {
                        str12 = string2;
                    }
                    String str13 = "night";
                    if (!"night".equals(str8) && ("day".equals(str8) || j6c.I.o())) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        str11 = str12;
                    }
                    i6c O0 = j6c.O0(str11);
                    StringBuilder sb2 = new StringBuilder("DEBUG_THEME ");
                    if (!z) {
                        str13 = "day";
                    }
                    sb2.append(str13);
                    sb2.append(" (");
                    sb2.append(O0.k());
                    sb2.append("), style ");
                    sb2.append(str9);
                    Log.i("tmessages", sb2.toString());
                    if ("instant".equals(str9)) {
                        v18.e().k(276, O0, Boolean.FALSE, null, -1);
                        return;
                    } else if ("fade".equals(str9)) {
                        j6c.J1(O0, false, -1, null);
                        return;
                    } else {
                        v18.e().k(276, O0, Boolean.FALSE, new int[]{launchActivity5.B0.getMeasuredWidth() / 2, launchActivity5.B0.getMeasuredHeight() / 2}, -1, Boolean.valueOf(z), null);
                        return;
                    }
                }
            case 11:
                ((v18) this.b).n(((r18[]) this.c)[0], 258);
                ((xb6) this.d).run();
                return;
            case 12:
                bi6 bi6Var = (bi6) this.b;
                TLObject tLObject4 = (TLObject) this.d;
                String str14 = (String) this.c;
                bi6Var.c();
                if (tLObject4 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject4;
                    if (!TwoStepVerificationActivity.i0(password, false)) {
                        ek.u0(bi6Var.a, on6.M0(2131743342, null), true);
                    }
                    uh6 uh6Var = new uh6(bi6Var, str14, (byte) 2);
                    if (password.has_password) {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.H = password;
                        twoStepVerificationActivity.I = false;
                        bi6Var.v(twoStepVerificationActivity, false);
                        uh6Var.run();
                        return;
                    }
                    if (TextUtils.isEmpty(password.email_unconfirmed_pattern)) {
                        i8 = 6;
                    }
                    mqc mqcVar = new mqc(i8, password);
                    mqcVar.j0 = uh6Var;
                    bi6Var.v(mqcVar, false);
                    return;
                }
                return;
            case 13:
                bi6 bi6Var2 = (bi6) this.b;
                Runnable runnable = (Runnable) this.d;
                if (bi6.m == ((Runnable[]) this.c)[0]) {
                    bi6.m = null;
                    bi6Var2.c();
                    runnable.run();
                    return;
                }
                return;
            case 14:
                bi6 bi6Var3 = (bi6) this.b;
                t46 t46Var = (t46) this.d;
                if (bi6.m == ((Runnable[]) this.c)[0]) {
                    bi6.m = null;
                    cm.r(t46Var);
                    bi6Var3.c();
                    bi6Var3.n();
                    return;
                }
                return;
            case 15:
                yh6 yh6Var = (yh6) this.b;
                TLObject tLObject5 = (TLObject) this.d;
                TLRPC.User user3 = (TLRPC.User) this.c;
                if (tLObject5 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject5;
                    yh6Var.getMessagesController().k4(tL_users_userFull.users, false);
                    yh6Var.getMessagesController().d4(tL_users_userFull.chats, false);
                    userFull = tL_users_userFull.full_user;
                }
                if (userFull != null && userFull.video_calls_available) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                u5d.m(user3, false, z2, yh6Var.getParentActivity(), userFull, yh6Var.getAccountInstance());
                return;
            case 16:
                mi6 mi6Var = (mi6) this.b;
                ni6 ni6Var = (ni6) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                li6 li6Var = mi6Var.h;
                if (li6Var != null && mi6Var.e == ni6Var) {
                    li6Var.a(clickableSpan);
                    mi6Var.e = null;
                    mi6Var.b.e(true);
                    return;
                }
                return;
            case 17:
                wl6 wl6Var = (wl6) this.b;
                TLObject tLObject6 = (TLObject) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                int i10 = wl6Var.e;
                if (!wl6Var.w) {
                    if (tLObject6 instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject6;
                        ep7.s1(i10).k4(groupcall.users, false);
                        ep7.s1(i10).d4(groupcall.chats, false);
                        wl6Var.s = groupcall.call;
                        v18.f(i10).k(178, Long.valueOf(wl6Var.s.id));
                    } else if (tL_error4 != null && "GROUPCALL_INVALID".equalsIgnoreCase(tL_error4.text)) {
                        cm.f3(new ul6(wl6Var, (byte) 4));
                    }
                    if (wl6Var.L) {
                        Runnable runnable2 = wl6Var.N;
                        if (runnable2 != null) {
                            cm.r(runnable2);
                        }
                        ul6 ul6Var = new ul6(wl6Var, (byte) 5);
                        wl6Var.N = ul6Var;
                        if (wl6Var.o()) {
                            i = 5000;
                        } else {
                            i = 20000;
                        }
                        cm.g3(ul6Var, i);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                int[] iArr2 = (int[]) this.b;
                Runnable runnable3 = (Runnable) this.d;
                int i11 = iArr2[0] + 1;
                iArr2[0] = i11;
                if (i11 >= ((int[]) this.c)[0] && runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 19:
                vo6 vo6Var = (vo6) this.b;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.d;
                ImageView imageView = new ImageView(vo6Var.getParentActivity());
                imageView.setImageBitmap((Bitmap) this.c);
                ViewGroup viewGroup = (ViewGroup) gLSurfaceView.getParent();
                try {
                    viewGroup.addView(imageView, viewGroup.indexOfChild(gLSurfaceView));
                } catch (Exception e4) {
                    pj4.g(e4, true);
                }
                cm.g3(new t46(vo6Var, viewGroup, gLSurfaceView, (byte) 20), 100L);
                return;
            case 20:
                vo6 vo6Var2 = (vo6) this.b;
                try {
                    ((ViewGroup) this.c).removeView((GLSurfaceView) this.d);
                } catch (Exception e5) {
                    pj4.g(e5, true);
                }
                vo6Var2.M = true;
                vo6Var2.finishFragment();
                return;
            case 21:
                vo6 vo6Var3 = (vo6) this.b;
                ee[] eeVarArr = (ee[]) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                try {
                    eeVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                eeVarArr[0] = null;
                vo6Var3.P0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                vo6Var3.finishFragment();
                return;
            case 22:
                jp6 jp6Var = (jp6) this.b;
                ip6 ip6Var = (ip6) this.c;
                ip6 ip6Var2 = (ip6) this.d;
                ArrayList arrayList2 = jp6Var.M;
                if (ip6Var != null) {
                    arrayList2.remove(ip6Var);
                }
                arrayList2.add(ip6Var2);
                jp6Var.N.k(ip6Var2.a, ip6Var2);
                jp6.q();
                v18.e().k(286, new Object[0]);
                return;
            case 23:
                ((ut6) this.b).O1((String) this.c, (TLRPC.auth_SentCode) this.d);
                return;
            case 24:
                ((ut6) this.b).y1((Bundle) this.c, (TLRPC.auth_SentCode) ((TLObject) this.d), true);
                return;
            case 25:
                EditText editText = (EditText) this.c;
                AtomicReference atomicReference = (AtomicReference) this.d;
                editText.removeTextChangedListener((h00) this.b);
                editText.removeCallbacks((Runnable) atomicReference.get());
                ((Runnable) atomicReference.get()).run();
                return;
            case 26:
                TLObject tLObject7 = (TLObject) this.d;
                Bundle bundle = (Bundle) this.c;
                ut6 ut6Var = ((fr6) this.b).d0;
                if ((tLObject7 instanceof TL_account.TL_emailVerified) && ut6Var.J == 3) {
                    ut6Var.finishFragment();
                    ut6Var.j0.run();
                    return;
                } else if (tLObject7 instanceof TL_account.TL_emailVerifiedLogin) {
                    ut6Var.y1(bundle, ((TL_account.TL_emailVerifiedLogin) tLObject7).sent_code, true);
                    return;
                } else if (tLObject7 instanceof TLRPC.TL_auth_authorization) {
                    ut6Var.K1((TLRPC.TL_auth_authorization) tLObject7, false);
                    return;
                } else {
                    return;
                }
            case 27:
                fs6 fs6Var = (fs6) this.b;
                TLRPC.FileLocation fileLocation = ((TLRPC.PhotoSize) this.c).location;
                fs6Var.R = fileLocation;
                fs6Var.S = ((TLRPC.PhotoSize) this.d).location;
                fs6Var.e.m(qy5.e(fileLocation), "50_50", fs6Var.f, null);
                return;
            case 28:
                ys6 ys6Var = (ys6) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                TL_account.confirmPhone confirmphone = (TL_account.confirmPhone) this.d;
                byte b = ys6Var.l0;
                ut6 ut6Var2 = ys6Var.y0;
                ys6Var.x(false);
                ys6Var.j0 = false;
                if (tL_error5 == null) {
                    Activity parentActivity = ut6Var2.getParentActivity();
                    if (parentActivity != null) {
                        ys6Var.o(new ps6(ys6Var, parentActivity, (byte) 0));
                        return;
                    }
                    return;
                }
                ys6Var.k0 = tL_error5.text;
                if ((b == 3 && ((i4 = ys6Var.m0) == 4 || i4 == 2 || i4 == 17 || i4 == 16)) || ((b == 2 && ((i3 = ys6Var.m0) == 4 || i3 == 3)) || (b == 4 && ((i2 = ys6Var.m0) == 2 || i2 == 17 || i2 == 16)))) {
                    ys6Var.r();
                }
                if (b == 15) {
                    v18.e().a(ys6Var, 263);
                } else if (b == 2) {
                    cm.B3(true);
                    v18.e().a(ys6Var, 263);
                } else if (b == 3) {
                    cm.A3(true);
                    v18.e().a(ys6Var, 264);
                }
                ys6Var.i0 = true;
                if (b != 3) {
                    ek.c0(ut6.v0(ut6Var2), tL_error5, ut6Var2, confirmphone, new Object[0]);
                }
                if (!tL_error5.text.contains("PHONE_CODE_EMPTY") && !tL_error5.text.contains("PHONE_CODE_INVALID")) {
                    if (tL_error5.text.contains("PHONE_CODE_EXPIRED")) {
                        ys6Var.c(true);
                        ut6Var2.S1(0, true, null, true);
                        return;
                    }
                    return;
                }
                ys6Var.w();
                return;
            default:
                ys6 ys6Var2 = (ys6) this.b;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                byte b2 = ys6Var2.l0;
                ut6 ut6Var3 = ys6Var2.y0;
                ys6Var2.x(false);
                ys6Var2.j0 = false;
                if (tL_error6 == null) {
                    TLRPC.User user4 = (TLRPC.User) tLObject8;
                    ys6Var2.t();
                    ys6Var2.s();
                    ztc.h(ut6.w0(ut6Var3)).v(user4);
                    ztc.h(ut6.x0(ut6Var3)).u(true);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(user4);
                    sr7.a0(ut6.y0(ut6Var3)).q1(arrayList3, null, true, true);
                    ep7.s1(ut6.A0(ut6Var3)).j4(user4, false, false);
                    v18.f(ut6.B0(ut6Var3)).k(49, new Object[0]);
                    ut6Var3.getMessagesController().w4(0L, "VALIDATE_PHONE_NUMBER");
                    if (b2 == 3) {
                        cm.U();
                    }
                    ys6Var2.o(new js6(ys6Var2, (byte) 5));
                    return;
                }
                ys6Var2.k0 = tL_error6.text;
                ys6Var2.j0 = false;
                ut6Var3.T1(false, true);
                if ((b2 == 3 && ((i7 = ys6Var2.m0) == 4 || i7 == 2 || i7 == 17 || i7 == 16)) || ((b2 == 2 && ((i6 = ys6Var2.m0) == 4 || i6 == 3)) || (b2 == 4 && ((i5 = ys6Var2.m0) == 2 || i5 == 17 || i5 == 16)))) {
                    ys6Var2.r();
                }
                if (b2 == 15) {
                    v18.e().a(ys6Var2, 263);
                } else if (b2 == 2) {
                    cm.B3(true);
                    v18.e().a(ys6Var2, 263);
                } else if (b2 == 3) {
                    cm.A3(true);
                    v18.e().a(ys6Var2, 264);
                }
                ys6Var2.i0 = true;
                if (b2 != 3) {
                    if (tL_error6.text.contains("PHONE_NUMBER_INVALID")) {
                        ut6Var3.H1(on6.M0(2131745674, null), on6.M0(2131748864, "InvalidPhoneNumber"));
                    } else if (!tL_error6.text.contains("PHONE_CODE_EMPTY") && !tL_error6.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error6.text.contains("PHONE_CODE_EXPIRED")) {
                            ys6Var2.c(true);
                            ut6Var3.S1(0, true, null, true);
                            ut6Var3.H1(on6.M0(2131745674, null), on6.M0(2131751980, "CodeExpired"));
                        } else if (tL_error6.text.startsWith("FLOOD_WAIT")) {
                            ut6Var3.H1(on6.M0(2131745674, null), on6.M0(2131750641, "FloodWait"));
                        } else {
                            ut6Var3.H1(on6.M0(2131745674, null), on6.M0(2131751064, "ErrorOccurred") + "\n" + tL_error6.text);
                        }
                    } else {
                        ys6Var2.w();
                        return;
                    }
                    int i12 = 0;
                    while (true) {
                        on2 on2Var = ys6Var2.f;
                        co2[] co2VarArr = on2Var.f;
                        if (i12 < co2VarArr.length) {
                            co2VarArr[i12].setText("");
                            i12++;
                        } else {
                            on2Var.e = false;
                            co2VarArr[0].requestFocus();
                            return;
                        }
                    }
                } else {
                    return;
                }
                break;
        }
    }

    public t46(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
    }

    public t46(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
