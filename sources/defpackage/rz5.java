package defpackage;

import android.app.Activity;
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
import org.telegram.ui.TwoStepVerificationActivity;
public final class rz5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public rz5(Object obj, Object obj2, Object obj3, byte b) {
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
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14 = 5;
        TLRPC.UserFull userFull = null;
        switch (this.a) {
            case 0:
                sz5 sz5Var = (sz5) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                sz5Var.h = null;
                sz5Var.c = arrayList;
                sz5Var.d = (ArrayList) this.d;
                p4a p4aVar = sz5Var.e;
                p4aVar.f(arrayList, null);
                wz5 wz5Var = sz5Var.n;
                wz5Var.E0(sz5Var.f - 1);
                sz5Var.f();
                if (!p4aVar.e() && sz5Var.b() <= 2) {
                    wz5Var.p1.e(false, true);
                    return;
                }
                return;
            case 1:
                s06 s06Var = (s06) this.b;
                OverScroller overScroller = (OverScroller) this.c;
                Runnable[] runnableArr = (Runnable[]) this.d;
                if (s06Var.E != null && overScroller.computeScrollOffset()) {
                    s06Var.e0 = Math.max(0.0f, Math.min(s06Var.d0, overScroller.getCurrY()));
                    s06Var.E.invalidate();
                    s06Var.E.postOnAnimation(runnableArr[0]);
                    return;
                }
                return;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                byb bybVar = (byb) this.d;
                String str = LaunchActivity.D1;
                if (tLObject instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject;
                    launchActivity.S0 = bybVar;
                    launchActivity.Q0 = wf4.s(null, tL_wallPaper.document);
                    launchActivity.R0 = tL_wallPaper;
                    wf4.H(bybVar.F).Z(tL_wallPaper.document, tL_wallPaper, 1, 1);
                    return;
                }
                launchActivity.i0();
                return;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                z76 z76Var = (z76) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                String str2 = LaunchActivity.D1;
                try {
                    z76Var.run();
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        dk.u0(launchActivity2, hi6.M0(2131743378, null), true);
                    } else {
                        launchActivity2.F0(dk.K(launchActivity2, null, hi6.M0(2131751064, null) + "\n" + tL_error.text));
                    }
                    return;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            case 4:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                gw1 gw1Var = (gw1) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                String str3 = LaunchActivity.D1;
                if (tL_error2 != null) {
                    m41.b0(gw1Var).g0(tL_error2, false);
                    return;
                } else if (user != null && !rlc.D(user)) {
                    o40.w(hi6.a0(null, null, 2131747830, rlc.k(user, true)), m41.b0(gw1Var), 2131623990, 36);
                    return;
                } else {
                    return;
                }
            case 5:
                TLRPC.User user2 = (TLRPC.User) this.c;
                String str4 = LaunchActivity.D1;
                lj7.s1(((LaunchActivity) this.b).P).j4(user2, true, false);
                ((v76) this.d).a(user2);
                return;
            case 6:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                int[] iArr = (int[]) this.c;
                long[] jArr = (long[]) this.d;
                String str5 = LaunchActivity.D1;
                int i15 = iArr[0] - 1;
                iArr[0] = i15;
                if (i15 == 0) {
                    rv7.f(launchActivity3.P).k(330, new Object[0]);
                    launchActivity3.p0(jArr, false);
                    return;
                }
                return;
            case 7:
                byb bybVar2 = (byb) this.c;
                String str6 = LaunchActivity.D1;
                bybVar2.b((File) this.d, bybVar2.c);
                bm.f3(new k66((LaunchActivity) this.b, (byte) 1));
                return;
            case 8:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                z76 z76Var2 = (z76) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str7 = LaunchActivity.D1;
                try {
                    z76Var2.run();
                } catch (Exception e2) {
                    bg4.g(e2, true);
                }
                if (tLObject2 instanceof TLRPC.TL_help_deepLinkInfo) {
                    TLRPC.TL_help_deepLinkInfo tL_help_deepLinkInfo = (TLRPC.TL_help_deepLinkInfo) tLObject2;
                    dk.u0(launchActivity4, tL_help_deepLinkInfo.message, tL_help_deepLinkInfo.update_app);
                    return;
                }
                return;
            case 9:
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                LaunchActivity launchActivity5 = (LaunchActivity) ((uk) this.b).b;
                String str10 = LaunchActivity.D1;
                if ("rebuild".equals(str8)) {
                    try {
                        launchActivity5.y0(true);
                        if (bm.R1() && (actionBarLayout = launchActivity5.r0) != null) {
                            actionBarLayout.V(true, true);
                        }
                        Log.i("tmessages", "DEBUG_THEME rebuilt fragment views");
                        return;
                    } catch (Exception e3) {
                        bg4.g(e3, true);
                        return;
                    }
                } else if ("keys".equals(str8)) {
                    HashSet r = ezb.r();
                    StringBuilder sb = new StringBuilder();
                    Iterator it = r.iterator();
                    while (it.hasNext()) {
                        int intValue = ((Integer) it.next()).intValue();
                        if (sb.length() > 0) {
                            sb.append(',');
                        }
                        sb.append(pbf.c(intValue));
                    }
                    Log.i("tmessages", "DEBUG_THEME keys on screen (" + r.size() + "): " + ((Object) sb));
                    return;
                } else {
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str11 = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (cyb.O0(string) != null && !cyb.O0(string).o()) {
                        str11 = string;
                    }
                    String str12 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (cyb.O0(string2) != null && cyb.O0(string2).o()) {
                        str12 = string2;
                    }
                    String str13 = "night";
                    if (!"night".equals(str8) && ("day".equals(str8) || cyb.I.o())) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        str11 = str12;
                    }
                    byb O0 = cyb.O0(str11);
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
                        rv7.e().k(276, O0, Boolean.FALSE, null, -1);
                        return;
                    } else if ("fade".equals(str9)) {
                        cyb.J1(O0, false, -1, null);
                        return;
                    } else {
                        rv7.e().k(276, O0, Boolean.FALSE, new int[]{launchActivity5.y0.getMeasuredWidth() / 2, launchActivity5.y0.getMeasuredHeight() / 2}, -1, Boolean.valueOf(z), null);
                        return;
                    }
                }
            case 10:
                ((rv7) this.b).n(((nv7[]) this.c)[0], 258);
                ((z76) this.d).run();
                return;
            case 11:
                uc6 uc6Var = (uc6) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                String str14 = (String) this.d;
                uc6Var.c();
                if (tLObject3 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    if (!TwoStepVerificationActivity.c0(password, false)) {
                        dk.u0(uc6Var.a, hi6.M0(2131743378, null), true);
                    }
                    nc6 nc6Var = new nc6(uc6Var, str14, (byte) 2);
                    if (password.has_password) {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.E = password;
                        twoStepVerificationActivity.F = false;
                        uc6Var.v(twoStepVerificationActivity, false);
                        nc6Var.run();
                        return;
                    }
                    if (TextUtils.isEmpty(password.email_unconfirmed_pattern)) {
                        i14 = 6;
                    }
                    thc thcVar = new thc(i14, password);
                    thcVar.g0 = nc6Var;
                    uc6Var.v(thcVar, false);
                    return;
                }
                return;
            case 12:
                uc6 uc6Var2 = (uc6) this.b;
                Runnable runnable = (Runnable) this.d;
                if (uc6.m == ((Runnable[]) this.c)[0]) {
                    uc6.m = null;
                    uc6Var2.c();
                    runnable.run();
                    return;
                }
                return;
            case 13:
                uc6 uc6Var3 = (uc6) this.b;
                rz5 rz5Var = (rz5) this.d;
                if (uc6.m == ((Runnable[]) this.c)[0]) {
                    uc6.m = null;
                    bm.r(rz5Var);
                    uc6Var3.c();
                    uc6Var3.n();
                    return;
                }
                return;
            case 14:
                rc6 rc6Var = (rc6) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TLRPC.User user3 = (TLRPC.User) this.d;
                if (tLObject4 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject4;
                    rc6Var.getMessagesController().k4(tL_users_userFull.users, false);
                    rc6Var.getMessagesController().d4(tL_users_userFull.chats, false);
                    userFull = tL_users_userFull.full_user;
                }
                if (userFull != null && userFull.video_calls_available) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                hvc.m(user3, false, z2, rc6Var.getParentActivity(), userFull, rc6Var.getAccountInstance());
                return;
            case 15:
                fd6 fd6Var = (fd6) this.b;
                gd6 gd6Var = (gd6) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                ed6 ed6Var = fd6Var.h;
                if (ed6Var != null && fd6Var.e == gd6Var) {
                    ed6Var.a(clickableSpan);
                    fd6Var.e = null;
                    fd6Var.b.e(true);
                    return;
                }
                return;
            case 16:
                pg6 pg6Var = (pg6) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                int i16 = pg6Var.e;
                if (!pg6Var.w) {
                    if (tLObject5 instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject5;
                        lj7.s1(i16).k4(groupcall.users, false);
                        lj7.s1(i16).d4(groupcall.chats, false);
                        pg6Var.s = groupcall.call;
                        rv7.f(i16).k(178, Long.valueOf(pg6Var.s.id));
                    } else if (tL_error3 != null && "GROUPCALL_INVALID".equalsIgnoreCase(tL_error3.text)) {
                        bm.f3(new ng6(pg6Var, (byte) 4));
                    }
                    if (pg6Var.I) {
                        Runnable runnable2 = pg6Var.K;
                        if (runnable2 != null) {
                            bm.r(runnable2);
                        }
                        ng6 ng6Var = new ng6(pg6Var, (byte) 5);
                        pg6Var.K = ng6Var;
                        if (pg6Var.o()) {
                            i = 5000;
                        } else {
                            i = 20000;
                        }
                        bm.g3(ng6Var, i);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                int[] iArr2 = (int[]) this.b;
                Runnable runnable3 = (Runnable) this.d;
                int i17 = iArr2[0] + 1;
                iArr2[0] = i17;
                if (i17 >= ((int[]) this.c)[0] && runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 18:
                nj6 nj6Var = (nj6) this.b;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.d;
                ImageView imageView = new ImageView(nj6Var.getParentActivity());
                imageView.setImageBitmap((Bitmap) this.c);
                ViewGroup viewGroup = (ViewGroup) gLSurfaceView.getParent();
                try {
                    viewGroup.addView(imageView, viewGroup.indexOfChild(gLSurfaceView));
                } catch (Exception e4) {
                    bg4.g(e4, true);
                }
                bm.g3(new rz5(nj6Var, viewGroup, gLSurfaceView, (byte) 19), 100L);
                return;
            case 19:
                nj6 nj6Var2 = (nj6) this.b;
                try {
                    ((ViewGroup) this.c).removeView((GLSurfaceView) this.d);
                } catch (Exception e5) {
                    bg4.g(e5, true);
                }
                nj6Var2.J = true;
                nj6Var2.finishFragment();
                return;
            case 20:
                nj6 nj6Var3 = (nj6) this.b;
                de[] deVarArr = (de[]) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                try {
                    deVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                deVarArr[0] = null;
                nj6Var3.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                nj6Var3.finishFragment();
                return;
            case 21:
                bk6 bk6Var = (bk6) this.b;
                ak6 ak6Var = (ak6) this.c;
                ak6 ak6Var2 = (ak6) this.d;
                ArrayList arrayList2 = bk6Var.J;
                if (ak6Var != null) {
                    arrayList2.remove(ak6Var);
                }
                arrayList2.add(ak6Var2);
                bk6Var.K.k(ak6Var2.a, ak6Var2);
                bk6.q();
                rv7.e().k(286, new Object[0]);
                return;
            case 22:
                ((ko6) this.b).H1((String) this.c, (TLRPC.auth_SentCode) this.d);
                return;
            case 23:
                ((ko6) this.b).r1((Bundle) this.c, (TLRPC.auth_SentCode) ((TLObject) this.d), true);
                return;
            case 24:
                EditText editText = (EditText) this.c;
                AtomicReference atomicReference = (AtomicReference) this.d;
                editText.removeTextChangedListener((b00) this.b);
                editText.removeCallbacks((Runnable) atomicReference.get());
                ((Runnable) atomicReference.get()).run();
                return;
            case 25:
                TLObject tLObject6 = (TLObject) this.c;
                Bundle bundle = (Bundle) this.d;
                ko6 ko6Var = ((xl6) this.b).a0;
                if ((tLObject6 instanceof TL_account.TL_emailVerified) && ko6Var.G == 3) {
                    ko6Var.finishFragment();
                    ko6Var.g0.run();
                    return;
                } else if (tLObject6 instanceof TL_account.TL_emailVerifiedLogin) {
                    ko6Var.r1(bundle, ((TL_account.TL_emailVerifiedLogin) tLObject6).sent_code, true);
                    return;
                } else if (tLObject6 instanceof TLRPC.TL_auth_authorization) {
                    ko6Var.D1((TLRPC.TL_auth_authorization) tLObject6, false);
                    return;
                } else {
                    return;
                }
            case 26:
                xm6 xm6Var = (xm6) this.b;
                TLRPC.FileLocation fileLocation = ((TLRPC.PhotoSize) this.c).location;
                xm6Var.O = fileLocation;
                xm6Var.P = ((TLRPC.PhotoSize) this.d).location;
                xm6Var.e.n(st5.e(fileLocation), "50_50", xm6Var.f, null);
                return;
            case 27:
                on6 on6Var = (on6) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TL_account.confirmPhone confirmphone = (TL_account.confirmPhone) this.d;
                byte b = on6Var.i0;
                ko6 ko6Var2 = on6Var.v0;
                on6Var.x(false);
                on6Var.g0 = false;
                if (tL_error4 == null) {
                    Activity parentActivity = ko6Var2.getParentActivity();
                    if (parentActivity != null) {
                        on6Var.o(new z76(on6Var, parentActivity, (byte) 23));
                        return;
                    }
                    return;
                }
                on6Var.h0 = tL_error4.text;
                if ((b == 3 && ((i5 = on6Var.j0) == 4 || i5 == 2 || i5 == 17 || i5 == 16)) || ((b == 2 && ((i3 = on6Var.j0) == 4 || i3 == 3)) || (b == 4 && ((i2 = on6Var.j0) == 2 || i2 == 17 || i2 == 16)))) {
                    on6Var.r();
                }
                if (b == 15) {
                    rv7.e().a(on6Var, 263);
                } else if (b == 2) {
                    bm.B3(true);
                    rv7.e().a(on6Var, 263);
                } else if (b == 3) {
                    bm.A3(true);
                    rv7.e().a(on6Var, 264);
                }
                on6Var.f0 = true;
                if (b != 3) {
                    i4 = ((e) ko6Var2).currentAccount;
                    dk.c0(i4, tL_error4, ko6Var2, confirmphone, new Object[0]);
                }
                if (!tL_error4.text.contains("PHONE_CODE_EMPTY") && !tL_error4.text.contains("PHONE_CODE_INVALID")) {
                    if (tL_error4.text.contains("PHONE_CODE_EXPIRED")) {
                        on6Var.c(true);
                        ko6Var2.L1(0, true, null, true);
                        return;
                    }
                    return;
                }
                on6Var.w();
                return;
            case 28:
                on6 on6Var2 = (on6) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                byte b2 = on6Var2.i0;
                ko6 ko6Var3 = on6Var2.v0;
                on6Var2.x(false);
                on6Var2.g0 = false;
                if (tL_error5 == null) {
                    TLRPC.User user4 = (TLRPC.User) tLObject7;
                    on6Var2.t();
                    on6Var2.s();
                    i9 = ((e) ko6Var3).currentAccount;
                    dlc.h(i9).v(user4);
                    i10 = ((e) ko6Var3).currentAccount;
                    dlc.h(i10).u(true);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(user4);
                    i11 = ((e) ko6Var3).currentAccount;
                    zl7.a0(i11).q1(arrayList3, null, true, true);
                    i12 = ((e) ko6Var3).currentAccount;
                    lj7.s1(i12).j4(user4, false, false);
                    i13 = ((e) ko6Var3).currentAccount;
                    rv7.f(i13).k(49, new Object[0]);
                    ko6Var3.getMessagesController().w4(0L, "VALIDATE_PHONE_NUMBER");
                    if (b2 == 3) {
                        bm.U();
                    }
                    on6Var2.o(new bn6(on6Var2, (byte) 5));
                    return;
                }
                on6Var2.h0 = tL_error5.text;
                on6Var2.g0 = false;
                ko6Var3.M1(false, true);
                if ((b2 == 3 && ((i8 = on6Var2.j0) == 4 || i8 == 2 || i8 == 17 || i8 == 16)) || ((b2 == 2 && ((i7 = on6Var2.j0) == 4 || i7 == 3)) || (b2 == 4 && ((i6 = on6Var2.j0) == 2 || i6 == 17 || i6 == 16)))) {
                    on6Var2.r();
                }
                if (b2 == 15) {
                    rv7.e().a(on6Var2, 263);
                } else if (b2 == 2) {
                    bm.B3(true);
                    rv7.e().a(on6Var2, 263);
                } else if (b2 == 3) {
                    bm.A3(true);
                    rv7.e().a(on6Var2, 264);
                }
                on6Var2.f0 = true;
                if (b2 != 3) {
                    if (tL_error5.text.contains("PHONE_NUMBER_INVALID")) {
                        ko6Var3.A1(hi6.M0(2131745710, null), hi6.M0(2131748900, "InvalidPhoneNumber"));
                    } else if (!tL_error5.text.contains("PHONE_CODE_EMPTY") && !tL_error5.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error5.text.contains("PHONE_CODE_EXPIRED")) {
                            on6Var2.c(true);
                            ko6Var3.L1(0, true, null, true);
                            ko6Var3.A1(hi6.M0(2131745710, null), hi6.M0(2131751980, "CodeExpired"));
                        } else if (tL_error5.text.startsWith("FLOOD_WAIT")) {
                            ko6Var3.A1(hi6.M0(2131745710, null), hi6.M0(2131750641, "FloodWait"));
                        } else {
                            ko6Var3.A1(hi6.M0(2131745710, null), hi6.M0(2131751064, "ErrorOccurred") + "\n" + tL_error5.text);
                        }
                    } else {
                        on6Var2.w();
                        return;
                    }
                    int i18 = 0;
                    while (true) {
                        lm2 lm2Var = on6Var2.f;
                        zm2[] zm2VarArr = lm2Var.f;
                        if (i18 < zm2VarArr.length) {
                            zm2VarArr[i18].setText("");
                            i18++;
                        } else {
                            lm2Var.e = false;
                            zm2VarArr[0].requestFocus();
                            return;
                        }
                    }
                } else {
                    return;
                }
                break;
            default:
                on6 on6Var3 = (on6) this.b;
                Bundle bundle2 = (Bundle) this.c;
                on6Var3.r0 = bundle2;
                TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) ((TLObject) this.d);
                on6Var3.s0 = tL_auth_sentCode;
                TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                    on6Var3.j0 = 17;
                } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                    on6Var3.j0 = 16;
                }
                on6Var3.v0.r1(bundle2, tL_auth_sentCode, true);
                return;
        }
    }
}
