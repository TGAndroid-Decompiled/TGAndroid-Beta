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
public final class sz5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public sz5(Object obj, Object obj2, Object obj3, byte b) {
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
                tz5 tz5Var = (tz5) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                tz5Var.h = null;
                tz5Var.c = arrayList;
                tz5Var.d = (ArrayList) this.d;
                q4a q4aVar = tz5Var.e;
                q4aVar.f(arrayList, null);
                xz5 xz5Var = tz5Var.n;
                xz5Var.E0(tz5Var.f - 1);
                tz5Var.f();
                if (!q4aVar.e() && tz5Var.b() <= 2) {
                    xz5Var.p1.e(false, true);
                    return;
                }
                return;
            case 1:
                t06 t06Var = (t06) this.b;
                OverScroller overScroller = (OverScroller) this.c;
                Runnable[] runnableArr = (Runnable[]) this.d;
                if (t06Var.E != null && overScroller.computeScrollOffset()) {
                    t06Var.e0 = Math.max(0.0f, Math.min(t06Var.d0, overScroller.getCurrY()));
                    t06Var.E.invalidate();
                    t06Var.E.postOnAnimation(runnableArr[0]);
                    return;
                }
                return;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                dyb dybVar = (dyb) this.d;
                String str = LaunchActivity.D1;
                if (tLObject instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject;
                    launchActivity.S0 = dybVar;
                    launchActivity.Q0 = xf4.s(null, tL_wallPaper.document);
                    launchActivity.R0 = tL_wallPaper;
                    xf4.H(dybVar.F).Z(tL_wallPaper.document, tL_wallPaper, 1, 1);
                    return;
                }
                launchActivity.i0();
                return;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                a86 a86Var = (a86) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                String str2 = LaunchActivity.D1;
                try {
                    a86Var.run();
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        dk.u0(launchActivity2, ii6.M0(2131743378, null), true);
                    } else {
                        launchActivity2.F0(dk.K(launchActivity2, null, ii6.M0(2131751064, null) + "\n" + tL_error.text));
                    }
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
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
                } else if (user != null && !tlc.D(user)) {
                    o40.w(ii6.a0(null, null, 2131747830, tlc.k(user, true)), m41.b0(gw1Var), 2131623990, 36);
                    return;
                } else {
                    return;
                }
            case 5:
                TLRPC.User user2 = (TLRPC.User) this.c;
                String str4 = LaunchActivity.D1;
                mj7.s1(((LaunchActivity) this.b).P).j4(user2, true, false);
                ((w76) this.d).a(user2);
                return;
            case 6:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                int[] iArr = (int[]) this.c;
                long[] jArr = (long[]) this.d;
                String str5 = LaunchActivity.D1;
                int i15 = iArr[0] - 1;
                iArr[0] = i15;
                if (i15 == 0) {
                    sv7.f(launchActivity3.P).k(330, new Object[0]);
                    launchActivity3.p0(jArr, false);
                    return;
                }
                return;
            case 7:
                dyb dybVar2 = (dyb) this.c;
                String str6 = LaunchActivity.D1;
                dybVar2.b((File) this.d, dybVar2.c);
                bm.f3(new l66((LaunchActivity) this.b, (byte) 1));
                return;
            case 8:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                a86 a86Var2 = (a86) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str7 = LaunchActivity.D1;
                try {
                    a86Var2.run();
                } catch (Exception e2) {
                    cg4.g(e2, true);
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
                        cg4.g(e3, true);
                        return;
                    }
                } else if ("keys".equals(str8)) {
                    HashSet r = gzb.r();
                    StringBuilder sb = new StringBuilder();
                    Iterator it = r.iterator();
                    while (it.hasNext()) {
                        int intValue = ((Integer) it.next()).intValue();
                        if (sb.length() > 0) {
                            sb.append(',');
                        }
                        sb.append(rbf.c(intValue));
                    }
                    Log.i("tmessages", "DEBUG_THEME keys on screen (" + r.size() + "): " + ((Object) sb));
                    return;
                } else {
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str11 = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (eyb.O0(string) != null && !eyb.O0(string).o()) {
                        str11 = string;
                    }
                    String str12 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (eyb.O0(string2) != null && eyb.O0(string2).o()) {
                        str12 = string2;
                    }
                    String str13 = "night";
                    if (!"night".equals(str8) && ("day".equals(str8) || eyb.I.o())) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        str11 = str12;
                    }
                    dyb O0 = eyb.O0(str11);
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
                        sv7.e().k(276, O0, Boolean.FALSE, null, -1);
                        return;
                    } else if ("fade".equals(str9)) {
                        eyb.J1(O0, false, -1, null);
                        return;
                    } else {
                        sv7.e().k(276, O0, Boolean.FALSE, new int[]{launchActivity5.y0.getMeasuredWidth() / 2, launchActivity5.y0.getMeasuredHeight() / 2}, -1, Boolean.valueOf(z), null);
                        return;
                    }
                }
            case 10:
                ((sv7) this.b).n(((ov7[]) this.c)[0], 258);
                ((a86) this.d).run();
                return;
            case 11:
                vc6 vc6Var = (vc6) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                String str14 = (String) this.d;
                vc6Var.c();
                if (tLObject3 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    if (!TwoStepVerificationActivity.c0(password, false)) {
                        dk.u0(vc6Var.a, ii6.M0(2131743378, null), true);
                    }
                    oc6 oc6Var = new oc6(vc6Var, str14, (byte) 2);
                    if (password.has_password) {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.E = password;
                        twoStepVerificationActivity.F = false;
                        vc6Var.v(twoStepVerificationActivity, false);
                        oc6Var.run();
                        return;
                    }
                    if (TextUtils.isEmpty(password.email_unconfirmed_pattern)) {
                        i14 = 6;
                    }
                    vhc vhcVar = new vhc(i14, password);
                    vhcVar.g0 = oc6Var;
                    vc6Var.v(vhcVar, false);
                    return;
                }
                return;
            case 12:
                vc6 vc6Var2 = (vc6) this.b;
                Runnable runnable = (Runnable) this.d;
                if (vc6.m == ((Runnable[]) this.c)[0]) {
                    vc6.m = null;
                    vc6Var2.c();
                    runnable.run();
                    return;
                }
                return;
            case 13:
                vc6 vc6Var3 = (vc6) this.b;
                sz5 sz5Var = (sz5) this.d;
                if (vc6.m == ((Runnable[]) this.c)[0]) {
                    vc6.m = null;
                    bm.r(sz5Var);
                    vc6Var3.c();
                    vc6Var3.n();
                    return;
                }
                return;
            case 14:
                sc6 sc6Var = (sc6) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TLRPC.User user3 = (TLRPC.User) this.d;
                if (tLObject4 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject4;
                    sc6Var.getMessagesController().k4(tL_users_userFull.users, false);
                    sc6Var.getMessagesController().d4(tL_users_userFull.chats, false);
                    userFull = tL_users_userFull.full_user;
                }
                if (userFull != null && userFull.video_calls_available) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                jvc.m(user3, false, z2, sc6Var.getParentActivity(), userFull, sc6Var.getAccountInstance());
                return;
            case 15:
                gd6 gd6Var = (gd6) this.b;
                hd6 hd6Var = (hd6) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                fd6 fd6Var = gd6Var.h;
                if (fd6Var != null && gd6Var.e == hd6Var) {
                    fd6Var.a(clickableSpan);
                    gd6Var.e = null;
                    gd6Var.b.e(true);
                    return;
                }
                return;
            case 16:
                qg6 qg6Var = (qg6) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                int i16 = qg6Var.e;
                if (!qg6Var.w) {
                    if (tLObject5 instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject5;
                        mj7.s1(i16).k4(groupcall.users, false);
                        mj7.s1(i16).d4(groupcall.chats, false);
                        qg6Var.s = groupcall.call;
                        sv7.f(i16).k(178, Long.valueOf(qg6Var.s.id));
                    } else if (tL_error3 != null && "GROUPCALL_INVALID".equalsIgnoreCase(tL_error3.text)) {
                        bm.f3(new og6(qg6Var, (byte) 4));
                    }
                    if (qg6Var.I) {
                        Runnable runnable2 = qg6Var.K;
                        if (runnable2 != null) {
                            bm.r(runnable2);
                        }
                        og6 og6Var = new og6(qg6Var, (byte) 5);
                        qg6Var.K = og6Var;
                        if (qg6Var.o()) {
                            i = 5000;
                        } else {
                            i = 20000;
                        }
                        bm.g3(og6Var, i);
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
                oj6 oj6Var = (oj6) this.b;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.d;
                ImageView imageView = new ImageView(oj6Var.getParentActivity());
                imageView.setImageBitmap((Bitmap) this.c);
                ViewGroup viewGroup = (ViewGroup) gLSurfaceView.getParent();
                try {
                    viewGroup.addView(imageView, viewGroup.indexOfChild(gLSurfaceView));
                } catch (Exception e4) {
                    cg4.g(e4, true);
                }
                bm.g3(new sz5(oj6Var, viewGroup, gLSurfaceView, (byte) 19), 100L);
                return;
            case 19:
                oj6 oj6Var2 = (oj6) this.b;
                try {
                    ((ViewGroup) this.c).removeView((GLSurfaceView) this.d);
                } catch (Exception e5) {
                    cg4.g(e5, true);
                }
                oj6Var2.J = true;
                oj6Var2.finishFragment();
                return;
            case 20:
                oj6 oj6Var3 = (oj6) this.b;
                de[] deVarArr = (de[]) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                try {
                    deVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                deVarArr[0] = null;
                oj6Var3.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                oj6Var3.finishFragment();
                return;
            case 21:
                ck6 ck6Var = (ck6) this.b;
                bk6 bk6Var = (bk6) this.c;
                bk6 bk6Var2 = (bk6) this.d;
                ArrayList arrayList2 = ck6Var.J;
                if (bk6Var != null) {
                    arrayList2.remove(bk6Var);
                }
                arrayList2.add(bk6Var2);
                ck6Var.K.k(bk6Var2.a, bk6Var2);
                ck6.q();
                sv7.e().k(286, new Object[0]);
                return;
            case 22:
                ((lo6) this.b).H1((String) this.c, (TLRPC.auth_SentCode) this.d);
                return;
            case 23:
                ((lo6) this.b).r1((Bundle) this.c, (TLRPC.auth_SentCode) ((TLObject) this.d), true);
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
                lo6 lo6Var = ((yl6) this.b).a0;
                if ((tLObject6 instanceof TL_account.TL_emailVerified) && lo6Var.G == 3) {
                    lo6Var.finishFragment();
                    lo6Var.g0.run();
                    return;
                } else if (tLObject6 instanceof TL_account.TL_emailVerifiedLogin) {
                    lo6Var.r1(bundle, ((TL_account.TL_emailVerifiedLogin) tLObject6).sent_code, true);
                    return;
                } else if (tLObject6 instanceof TLRPC.TL_auth_authorization) {
                    lo6Var.D1((TLRPC.TL_auth_authorization) tLObject6, false);
                    return;
                } else {
                    return;
                }
            case 26:
                ym6 ym6Var = (ym6) this.b;
                TLRPC.FileLocation fileLocation = ((TLRPC.PhotoSize) this.c).location;
                ym6Var.O = fileLocation;
                ym6Var.P = ((TLRPC.PhotoSize) this.d).location;
                ym6Var.e.n(tt5.e(fileLocation), "50_50", ym6Var.f, null);
                return;
            case 27:
                pn6 pn6Var = (pn6) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TL_account.confirmPhone confirmphone = (TL_account.confirmPhone) this.d;
                byte b = pn6Var.i0;
                lo6 lo6Var2 = pn6Var.v0;
                pn6Var.x(false);
                pn6Var.g0 = false;
                if (tL_error4 == null) {
                    Activity parentActivity = lo6Var2.getParentActivity();
                    if (parentActivity != null) {
                        pn6Var.o(new a86(pn6Var, parentActivity, (byte) 23));
                        return;
                    }
                    return;
                }
                pn6Var.h0 = tL_error4.text;
                if ((b == 3 && ((i5 = pn6Var.j0) == 4 || i5 == 2 || i5 == 17 || i5 == 16)) || ((b == 2 && ((i3 = pn6Var.j0) == 4 || i3 == 3)) || (b == 4 && ((i2 = pn6Var.j0) == 2 || i2 == 17 || i2 == 16)))) {
                    pn6Var.r();
                }
                if (b == 15) {
                    sv7.e().a(pn6Var, 263);
                } else if (b == 2) {
                    bm.B3(true);
                    sv7.e().a(pn6Var, 263);
                } else if (b == 3) {
                    bm.A3(true);
                    sv7.e().a(pn6Var, 264);
                }
                pn6Var.f0 = true;
                if (b != 3) {
                    i4 = ((e) lo6Var2).currentAccount;
                    dk.c0(i4, tL_error4, lo6Var2, confirmphone, new Object[0]);
                }
                if (!tL_error4.text.contains("PHONE_CODE_EMPTY") && !tL_error4.text.contains("PHONE_CODE_INVALID")) {
                    if (tL_error4.text.contains("PHONE_CODE_EXPIRED")) {
                        pn6Var.c(true);
                        lo6Var2.L1(0, true, null, true);
                        return;
                    }
                    return;
                }
                pn6Var.w();
                return;
            case 28:
                pn6 pn6Var2 = (pn6) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                byte b2 = pn6Var2.i0;
                lo6 lo6Var3 = pn6Var2.v0;
                pn6Var2.x(false);
                pn6Var2.g0 = false;
                if (tL_error5 == null) {
                    TLRPC.User user4 = (TLRPC.User) tLObject7;
                    pn6Var2.t();
                    pn6Var2.s();
                    i9 = ((e) lo6Var3).currentAccount;
                    glc.h(i9).v(user4);
                    i10 = ((e) lo6Var3).currentAccount;
                    glc.h(i10).u(true);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(user4);
                    i11 = ((e) lo6Var3).currentAccount;
                    am7.a0(i11).q1(arrayList3, null, true, true);
                    i12 = ((e) lo6Var3).currentAccount;
                    mj7.s1(i12).j4(user4, false, false);
                    i13 = ((e) lo6Var3).currentAccount;
                    sv7.f(i13).k(49, new Object[0]);
                    lo6Var3.getMessagesController().w4(0L, "VALIDATE_PHONE_NUMBER");
                    if (b2 == 3) {
                        bm.U();
                    }
                    pn6Var2.o(new cn6(pn6Var2, (byte) 5));
                    return;
                }
                pn6Var2.h0 = tL_error5.text;
                pn6Var2.g0 = false;
                lo6Var3.M1(false, true);
                if ((b2 == 3 && ((i8 = pn6Var2.j0) == 4 || i8 == 2 || i8 == 17 || i8 == 16)) || ((b2 == 2 && ((i7 = pn6Var2.j0) == 4 || i7 == 3)) || (b2 == 4 && ((i6 = pn6Var2.j0) == 2 || i6 == 17 || i6 == 16)))) {
                    pn6Var2.r();
                }
                if (b2 == 15) {
                    sv7.e().a(pn6Var2, 263);
                } else if (b2 == 2) {
                    bm.B3(true);
                    sv7.e().a(pn6Var2, 263);
                } else if (b2 == 3) {
                    bm.A3(true);
                    sv7.e().a(pn6Var2, 264);
                }
                pn6Var2.f0 = true;
                if (b2 != 3) {
                    if (tL_error5.text.contains("PHONE_NUMBER_INVALID")) {
                        lo6Var3.A1(ii6.M0(2131745710, null), ii6.M0(2131748900, "InvalidPhoneNumber"));
                    } else if (!tL_error5.text.contains("PHONE_CODE_EMPTY") && !tL_error5.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error5.text.contains("PHONE_CODE_EXPIRED")) {
                            pn6Var2.c(true);
                            lo6Var3.L1(0, true, null, true);
                            lo6Var3.A1(ii6.M0(2131745710, null), ii6.M0(2131751980, "CodeExpired"));
                        } else if (tL_error5.text.startsWith("FLOOD_WAIT")) {
                            lo6Var3.A1(ii6.M0(2131745710, null), ii6.M0(2131750641, "FloodWait"));
                        } else {
                            lo6Var3.A1(ii6.M0(2131745710, null), ii6.M0(2131751064, "ErrorOccurred") + "\n" + tL_error5.text);
                        }
                    } else {
                        pn6Var2.w();
                        return;
                    }
                    int i18 = 0;
                    while (true) {
                        lm2 lm2Var = pn6Var2.f;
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
                pn6 pn6Var3 = (pn6) this.b;
                Bundle bundle2 = (Bundle) this.c;
                pn6Var3.r0 = bundle2;
                TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) ((TLObject) this.d);
                pn6Var3.s0 = tL_auth_sentCode;
                TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                    pn6Var3.j0 = 17;
                } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                    pn6Var3.j0 = 16;
                }
                pn6Var3.v0.r1(bundle2, tL_auth_sentCode, true);
                return;
        }
    }
}
