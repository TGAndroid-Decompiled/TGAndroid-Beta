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
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class uz5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public uz5(Object obj, Object obj2, Object obj3, byte b) {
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
        int i8 = 5;
        TLRPC.UserFull userFull = null;
        switch (this.a) {
            case 0:
                vz5 vz5Var = (vz5) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                vz5Var.h = null;
                vz5Var.c = arrayList;
                vz5Var.d = (ArrayList) this.d;
                s4a s4aVar = vz5Var.e;
                s4aVar.f(arrayList, null);
                zz5 zz5Var = vz5Var.n;
                zz5Var.E0(vz5Var.f - 1);
                vz5Var.f();
                if (!s4aVar.e() && vz5Var.b() <= 2) {
                    zz5Var.p1.e(false, true);
                    return;
                }
                return;
            case 1:
                v06 v06Var = (v06) this.b;
                OverScroller overScroller = (OverScroller) this.c;
                Runnable[] runnableArr = (Runnable[]) this.d;
                if (v06Var.E != null && overScroller.computeScrollOffset()) {
                    v06Var.e0 = Math.max(0.0f, Math.min(v06Var.d0, overScroller.getCurrY()));
                    v06Var.E.invalidate();
                    v06Var.E.postOnAnimation(runnableArr[0]);
                    return;
                }
                return;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                fyb fybVar = (fyb) this.d;
                String str = LaunchActivity.D1;
                if (tLObject instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject;
                    launchActivity.S0 = fybVar;
                    launchActivity.Q0 = xf4.s(null, tL_wallPaper.document);
                    launchActivity.R0 = tL_wallPaper;
                    xf4.H(fybVar.F).Z(tL_wallPaper.document, tL_wallPaper, 1, 1);
                    return;
                }
                launchActivity.i0();
                return;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                d86 d86Var = (d86) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                String str2 = LaunchActivity.D1;
                try {
                    d86Var.run();
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        dk.u0(launchActivity2, ki6.M0(2131743378, null), true);
                    } else {
                        launchActivity2.F0(dk.K(launchActivity2, null, ki6.M0(2131751064, null) + "\n" + tL_error.text));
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
                } else if (user != null && !wlc.D(user)) {
                    o40.w(ki6.a0(null, null, 2131747830, wlc.k(user, true)), m41.b0(gw1Var), 2131623990, 36);
                    return;
                } else {
                    return;
                }
            case 5:
                TLRPC.User user2 = (TLRPC.User) this.c;
                String str4 = LaunchActivity.D1;
                oj7.s1(((LaunchActivity) this.b).P).j4(user2, true, false);
                ((z76) this.d).a(user2);
                return;
            case 6:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                int[] iArr = (int[]) this.c;
                long[] jArr = (long[]) this.d;
                String str5 = LaunchActivity.D1;
                int i9 = iArr[0] - 1;
                iArr[0] = i9;
                if (i9 == 0) {
                    uv7.f(launchActivity3.P).k(330, new Object[0]);
                    launchActivity3.p0(jArr, false);
                    return;
                }
                return;
            case 7:
                fyb fybVar2 = (fyb) this.c;
                String str6 = LaunchActivity.D1;
                fybVar2.b((File) this.d, fybVar2.c);
                bm.f3(new n66((LaunchActivity) this.b, (byte) 1));
                return;
            case 8:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                d86 d86Var2 = (d86) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str7 = LaunchActivity.D1;
                try {
                    d86Var2.run();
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
                    HashSet r = izb.r();
                    StringBuilder sb = new StringBuilder();
                    Iterator it = r.iterator();
                    while (it.hasNext()) {
                        int intValue = ((Integer) it.next()).intValue();
                        if (sb.length() > 0) {
                            sb.append(',');
                        }
                        sb.append(tbf.c(intValue));
                    }
                    Log.i("tmessages", "DEBUG_THEME keys on screen (" + r.size() + "): " + ((Object) sb));
                    return;
                } else {
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str11 = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (gyb.O0(string) != null && !gyb.O0(string).o()) {
                        str11 = string;
                    }
                    String str12 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (gyb.O0(string2) != null && gyb.O0(string2).o()) {
                        str12 = string2;
                    }
                    String str13 = "night";
                    if (!"night".equals(str8) && ("day".equals(str8) || gyb.I.o())) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        str11 = str12;
                    }
                    fyb O0 = gyb.O0(str11);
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
                        uv7.e().k(276, O0, Boolean.FALSE, null, -1);
                        return;
                    } else if ("fade".equals(str9)) {
                        gyb.J1(O0, false, -1, null);
                        return;
                    } else {
                        uv7.e().k(276, O0, Boolean.FALSE, new int[]{launchActivity5.y0.getMeasuredWidth() / 2, launchActivity5.y0.getMeasuredHeight() / 2}, -1, Boolean.valueOf(z), null);
                        return;
                    }
                }
            case 10:
                ((uv7) this.b).n(((qv7[]) this.c)[0], 258);
                ((d86) this.d).run();
                return;
            case 11:
                xc6 xc6Var = (xc6) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                String str14 = (String) this.d;
                xc6Var.c();
                if (tLObject3 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    if (!TwoStepVerificationActivity.c0(password, false)) {
                        dk.u0(xc6Var.a, ki6.M0(2131743378, null), true);
                    }
                    qc6 qc6Var = new qc6(xc6Var, str14, (byte) 2);
                    if (password.has_password) {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.E = password;
                        twoStepVerificationActivity.F = false;
                        xc6Var.v(twoStepVerificationActivity, false);
                        qc6Var.run();
                        return;
                    }
                    if (TextUtils.isEmpty(password.email_unconfirmed_pattern)) {
                        i8 = 6;
                    }
                    xhc xhcVar = new xhc(i8, password);
                    xhcVar.g0 = qc6Var;
                    xc6Var.v(xhcVar, false);
                    return;
                }
                return;
            case 12:
                xc6 xc6Var2 = (xc6) this.b;
                Runnable runnable = (Runnable) this.d;
                if (xc6.m == ((Runnable[]) this.c)[0]) {
                    xc6.m = null;
                    xc6Var2.c();
                    runnable.run();
                    return;
                }
                return;
            case 13:
                xc6 xc6Var3 = (xc6) this.b;
                uz5 uz5Var = (uz5) this.d;
                if (xc6.m == ((Runnable[]) this.c)[0]) {
                    xc6.m = null;
                    bm.r(uz5Var);
                    xc6Var3.c();
                    xc6Var3.n();
                    return;
                }
                return;
            case 14:
                uc6 uc6Var = (uc6) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TLRPC.User user3 = (TLRPC.User) this.d;
                if (tLObject4 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject4;
                    uc6Var.getMessagesController().k4(tL_users_userFull.users, false);
                    uc6Var.getMessagesController().d4(tL_users_userFull.chats, false);
                    userFull = tL_users_userFull.full_user;
                }
                if (userFull != null && userFull.video_calls_available) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                lvc.m(user3, false, z2, uc6Var.getParentActivity(), userFull, uc6Var.getAccountInstance());
                return;
            case 15:
                id6 id6Var = (id6) this.b;
                jd6 jd6Var = (jd6) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                hd6 hd6Var = id6Var.h;
                if (hd6Var != null && id6Var.e == jd6Var) {
                    hd6Var.a(clickableSpan);
                    id6Var.e = null;
                    id6Var.b.e(true);
                    return;
                }
                return;
            case 16:
                sg6 sg6Var = (sg6) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                int i10 = sg6Var.e;
                if (!sg6Var.w) {
                    if (tLObject5 instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject5;
                        oj7.s1(i10).k4(groupcall.users, false);
                        oj7.s1(i10).d4(groupcall.chats, false);
                        sg6Var.s = groupcall.call;
                        uv7.f(i10).k(178, Long.valueOf(sg6Var.s.id));
                    } else if (tL_error3 != null && "GROUPCALL_INVALID".equalsIgnoreCase(tL_error3.text)) {
                        bm.f3(new qg6(sg6Var, (byte) 4));
                    }
                    if (sg6Var.I) {
                        Runnable runnable2 = sg6Var.K;
                        if (runnable2 != null) {
                            bm.r(runnable2);
                        }
                        qg6 qg6Var = new qg6(sg6Var, (byte) 5);
                        sg6Var.K = qg6Var;
                        if (sg6Var.o()) {
                            i = 5000;
                        } else {
                            i = 20000;
                        }
                        bm.g3(qg6Var, i);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                int[] iArr2 = (int[]) this.b;
                Runnable runnable3 = (Runnable) this.d;
                int i11 = iArr2[0] + 1;
                iArr2[0] = i11;
                if (i11 >= ((int[]) this.c)[0] && runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 18:
                qj6 qj6Var = (qj6) this.b;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.d;
                ImageView imageView = new ImageView(qj6Var.getParentActivity());
                imageView.setImageBitmap((Bitmap) this.c);
                ViewGroup viewGroup = (ViewGroup) gLSurfaceView.getParent();
                try {
                    viewGroup.addView(imageView, viewGroup.indexOfChild(gLSurfaceView));
                } catch (Exception e4) {
                    cg4.g(e4, true);
                }
                bm.g3(new uz5(qj6Var, viewGroup, gLSurfaceView, (byte) 19), 100L);
                return;
            case 19:
                qj6 qj6Var2 = (qj6) this.b;
                try {
                    ((ViewGroup) this.c).removeView((GLSurfaceView) this.d);
                } catch (Exception e5) {
                    cg4.g(e5, true);
                }
                qj6Var2.J = true;
                qj6Var2.finishFragment();
                return;
            case 20:
                qj6 qj6Var3 = (qj6) this.b;
                de[] deVarArr = (de[]) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                try {
                    deVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                deVarArr[0] = null;
                qj6Var3.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                qj6Var3.finishFragment();
                return;
            case 21:
                ek6 ek6Var = (ek6) this.b;
                dk6 dk6Var = (dk6) this.c;
                dk6 dk6Var2 = (dk6) this.d;
                ArrayList arrayList2 = ek6Var.J;
                if (dk6Var != null) {
                    arrayList2.remove(dk6Var);
                }
                arrayList2.add(dk6Var2);
                ek6Var.K.k(dk6Var2.a, dk6Var2);
                ek6.q();
                uv7.e().k(286, new Object[0]);
                return;
            case 22:
                ((no6) this.b).H1((String) this.c, (TLRPC.auth_SentCode) this.d);
                return;
            case 23:
                ((no6) this.b).r1((Bundle) this.c, (TLRPC.auth_SentCode) ((TLObject) this.d), true);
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
                no6 no6Var = ((am6) this.b).a0;
                if ((tLObject6 instanceof TL_account.TL_emailVerified) && no6Var.G == 3) {
                    no6Var.finishFragment();
                    no6Var.g0.run();
                    return;
                } else if (tLObject6 instanceof TL_account.TL_emailVerifiedLogin) {
                    no6Var.r1(bundle, ((TL_account.TL_emailVerifiedLogin) tLObject6).sent_code, true);
                    return;
                } else if (tLObject6 instanceof TLRPC.TL_auth_authorization) {
                    no6Var.D1((TLRPC.TL_auth_authorization) tLObject6, false);
                    return;
                } else {
                    return;
                }
            case 26:
                an6 an6Var = (an6) this.b;
                TLRPC.FileLocation fileLocation = ((TLRPC.PhotoSize) this.c).location;
                an6Var.O = fileLocation;
                an6Var.P = ((TLRPC.PhotoSize) this.d).location;
                an6Var.e.n(vt5.e(fileLocation), "50_50", an6Var.f, null);
                return;
            case 27:
                rn6 rn6Var = (rn6) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TL_account.confirmPhone confirmphone = (TL_account.confirmPhone) this.d;
                byte b = rn6Var.i0;
                no6 no6Var2 = rn6Var.v0;
                rn6Var.x(false);
                rn6Var.g0 = false;
                if (tL_error4 == null) {
                    Activity parentActivity = no6Var2.getParentActivity();
                    if (parentActivity != null) {
                        rn6Var.o(new d86(rn6Var, parentActivity, (byte) 23));
                        return;
                    }
                    return;
                }
                rn6Var.h0 = tL_error4.text;
                if ((b == 3 && ((i4 = rn6Var.j0) == 4 || i4 == 2 || i4 == 17 || i4 == 16)) || ((b == 2 && ((i3 = rn6Var.j0) == 4 || i3 == 3)) || (b == 4 && ((i2 = rn6Var.j0) == 2 || i2 == 17 || i2 == 16)))) {
                    rn6Var.r();
                }
                if (b == 15) {
                    uv7.e().a(rn6Var, 263);
                } else if (b == 2) {
                    bm.B3(true);
                    uv7.e().a(rn6Var, 263);
                } else if (b == 3) {
                    bm.A3(true);
                    uv7.e().a(rn6Var, 264);
                }
                rn6Var.f0 = true;
                if (b != 3) {
                    dk.c0(no6.p0(no6Var2), tL_error4, no6Var2, confirmphone, new Object[0]);
                }
                if (!tL_error4.text.contains("PHONE_CODE_EMPTY") && !tL_error4.text.contains("PHONE_CODE_INVALID")) {
                    if (tL_error4.text.contains("PHONE_CODE_EXPIRED")) {
                        rn6Var.c(true);
                        no6Var2.L1(0, true, null, true);
                        return;
                    }
                    return;
                }
                rn6Var.w();
                return;
            case 28:
                rn6 rn6Var2 = (rn6) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                byte b2 = rn6Var2.i0;
                no6 no6Var3 = rn6Var2.v0;
                rn6Var2.x(false);
                rn6Var2.g0 = false;
                if (tL_error5 == null) {
                    TLRPC.User user4 = (TLRPC.User) tLObject7;
                    rn6Var2.t();
                    rn6Var2.s();
                    ilc.h(no6.q0(no6Var3)).v(user4);
                    ilc.h(no6.r0(no6Var3)).u(true);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(user4);
                    cm7.a0(no6.s0(no6Var3)).q1(arrayList3, null, true, true);
                    oj7.s1(no6.t0(no6Var3)).j4(user4, false, false);
                    uv7.f(no6.u0(no6Var3)).k(49, new Object[0]);
                    no6Var3.getMessagesController().w4(0L, "VALIDATE_PHONE_NUMBER");
                    if (b2 == 3) {
                        bm.U();
                    }
                    rn6Var2.o(new en6(rn6Var2, (byte) 5));
                    return;
                }
                rn6Var2.h0 = tL_error5.text;
                rn6Var2.g0 = false;
                no6Var3.M1(false, true);
                if ((b2 == 3 && ((i7 = rn6Var2.j0) == 4 || i7 == 2 || i7 == 17 || i7 == 16)) || ((b2 == 2 && ((i6 = rn6Var2.j0) == 4 || i6 == 3)) || (b2 == 4 && ((i5 = rn6Var2.j0) == 2 || i5 == 17 || i5 == 16)))) {
                    rn6Var2.r();
                }
                if (b2 == 15) {
                    uv7.e().a(rn6Var2, 263);
                } else if (b2 == 2) {
                    bm.B3(true);
                    uv7.e().a(rn6Var2, 263);
                } else if (b2 == 3) {
                    bm.A3(true);
                    uv7.e().a(rn6Var2, 264);
                }
                rn6Var2.f0 = true;
                if (b2 != 3) {
                    if (tL_error5.text.contains("PHONE_NUMBER_INVALID")) {
                        no6Var3.A1(ki6.M0(2131745710, null), ki6.M0(2131748900, "InvalidPhoneNumber"));
                    } else if (!tL_error5.text.contains("PHONE_CODE_EMPTY") && !tL_error5.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error5.text.contains("PHONE_CODE_EXPIRED")) {
                            rn6Var2.c(true);
                            no6Var3.L1(0, true, null, true);
                            no6Var3.A1(ki6.M0(2131745710, null), ki6.M0(2131751980, "CodeExpired"));
                        } else if (tL_error5.text.startsWith("FLOOD_WAIT")) {
                            no6Var3.A1(ki6.M0(2131745710, null), ki6.M0(2131750641, "FloodWait"));
                        } else {
                            no6Var3.A1(ki6.M0(2131745710, null), ki6.M0(2131751064, "ErrorOccurred") + "\n" + tL_error5.text);
                        }
                    } else {
                        rn6Var2.w();
                        return;
                    }
                    int i12 = 0;
                    while (true) {
                        lm2 lm2Var = rn6Var2.f;
                        zm2[] zm2VarArr = lm2Var.f;
                        if (i12 < zm2VarArr.length) {
                            zm2VarArr[i12].setText("");
                            i12++;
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
                rn6 rn6Var3 = (rn6) this.b;
                Bundle bundle2 = (Bundle) this.c;
                rn6Var3.r0 = bundle2;
                TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) ((TLObject) this.d);
                rn6Var3.s0 = tL_auth_sentCode;
                TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                    rn6Var3.j0 = 17;
                } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                    rn6Var3.j0 = 16;
                }
                rn6Var3.v0.r1(bundle2, tL_auth_sentCode, true);
                return;
        }
    }
}
