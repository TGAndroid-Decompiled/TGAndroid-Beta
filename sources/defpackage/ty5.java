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
public final class ty5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ty5(Object obj, Object obj2, Object obj3, byte b) {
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
                uy5 uy5Var = (uy5) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                uy5Var.h = null;
                uy5Var.c = arrayList;
                uy5Var.d = (ArrayList) this.d;
                g3a g3aVar = uy5Var.e;
                g3aVar.f(arrayList, null);
                yy5 yy5Var = uy5Var.n;
                yy5Var.E0(uy5Var.f - 1);
                uy5Var.f();
                if (!g3aVar.e() && uy5Var.b() <= 2) {
                    yy5Var.p1.e(false, true);
                    return;
                }
                return;
            case 1:
                uz5 uz5Var = (uz5) this.b;
                OverScroller overScroller = (OverScroller) this.c;
                Runnable[] runnableArr = (Runnable[]) this.d;
                if (uz5Var.E != null && overScroller.computeScrollOffset()) {
                    uz5Var.e0 = Math.max(0.0f, Math.min(uz5Var.d0, overScroller.getCurrY()));
                    uz5Var.E.invalidate();
                    uz5Var.E.postOnAnimation(runnableArr[0]);
                    return;
                }
                return;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                iwb iwbVar = (iwb) this.d;
                String str = LaunchActivity.D1;
                if (tLObject instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject;
                    launchActivity.S0 = iwbVar;
                    launchActivity.Q0 = gf4.s(null, tL_wallPaper.document);
                    launchActivity.R0 = tL_wallPaper;
                    gf4.H(iwbVar.F).Z(tL_wallPaper.document, tL_wallPaper, 1, 1);
                    return;
                }
                launchActivity.i0();
                return;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                b76 b76Var = (b76) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                String str2 = LaunchActivity.D1;
                try {
                    b76Var.run();
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        ck.u0(launchActivity2, jh6.M0(2131743394, null), true);
                    } else {
                        launchActivity2.F0(ck.K(launchActivity2, null, jh6.M0(2131751064, null) + "\n" + tL_error.text));
                    }
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            case 4:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                hw1 hw1Var = (hw1) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                String str3 = LaunchActivity.D1;
                if (tL_error2 != null) {
                    m41.b0(hw1Var).g0(tL_error2, false);
                    return;
                } else if (user != null && !rjc.D(user)) {
                    j10.v(jh6.a0(null, null, 2131747846, rjc.k(user, true)), m41.b0(hw1Var), 2131623990, 36);
                    return;
                } else {
                    return;
                }
            case 5:
                TLRPC.User user2 = (TLRPC.User) this.c;
                String str4 = LaunchActivity.D1;
                li7.s1(((LaunchActivity) this.b).P).j4(user2, true, false);
                ((x66) this.d).a(user2);
                return;
            case 6:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                int[] iArr = (int[]) this.c;
                long[] jArr = (long[]) this.d;
                String str5 = LaunchActivity.D1;
                int i9 = iArr[0] - 1;
                iArr[0] = i9;
                if (i9 == 0) {
                    ru7.f(launchActivity3.P).k(330, new Object[0]);
                    launchActivity3.p0(jArr, false);
                    return;
                }
                return;
            case 7:
                iwb iwbVar2 = (iwb) this.c;
                String str6 = LaunchActivity.D1;
                iwbVar2.b((File) this.d, iwbVar2.c);
                am.f3(new m56((LaunchActivity) this.b, (byte) 1));
                return;
            case 8:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                b76 b76Var2 = (b76) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str7 = LaunchActivity.D1;
                try {
                    b76Var2.run();
                } catch (Exception e2) {
                    lf4.g(e2, true);
                }
                if (tLObject2 instanceof TLRPC.TL_help_deepLinkInfo) {
                    TLRPC.TL_help_deepLinkInfo tL_help_deepLinkInfo = (TLRPC.TL_help_deepLinkInfo) tLObject2;
                    ck.u0(launchActivity4, tL_help_deepLinkInfo.message, tL_help_deepLinkInfo.update_app);
                    return;
                }
                return;
            case 9:
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                LaunchActivity launchActivity5 = (LaunchActivity) ((tk) this.b).b;
                String str10 = LaunchActivity.D1;
                if ("rebuild".equals(str8)) {
                    try {
                        launchActivity5.y0(true);
                        if (am.R1() && (actionBarLayout = launchActivity5.r0) != null) {
                            actionBarLayout.V(true, true);
                        }
                        Log.i("tmessages", "DEBUG_THEME rebuilt fragment views");
                        return;
                    } catch (Exception e3) {
                        lf4.g(e3, true);
                        return;
                    }
                } else if ("keys".equals(str8)) {
                    HashSet r = hxb.r();
                    StringBuilder sb = new StringBuilder();
                    Iterator it = r.iterator();
                    while (it.hasNext()) {
                        int intValue = ((Integer) it.next()).intValue();
                        if (sb.length() > 0) {
                            sb.append(',');
                        }
                        sb.append(j9f.c(intValue));
                    }
                    Log.i("tmessages", "DEBUG_THEME keys on screen (" + r.size() + "): " + ((Object) sb));
                    return;
                } else {
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str11 = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (jwb.P0(string) != null && !jwb.P0(string).o()) {
                        str11 = string;
                    }
                    String str12 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (jwb.P0(string2) != null && jwb.P0(string2).o()) {
                        str12 = string2;
                    }
                    String str13 = "night";
                    if (!"night".equals(str8) && ("day".equals(str8) || jwb.I.o())) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        str11 = str12;
                    }
                    iwb P0 = jwb.P0(str11);
                    StringBuilder sb2 = new StringBuilder("DEBUG_THEME ");
                    if (!z) {
                        str13 = "day";
                    }
                    sb2.append(str13);
                    sb2.append(" (");
                    sb2.append(P0.k());
                    sb2.append("), style ");
                    sb2.append(str9);
                    Log.i("tmessages", sb2.toString());
                    if ("instant".equals(str9)) {
                        ru7.e().k(276, P0, Boolean.FALSE, null, -1);
                        return;
                    } else if ("fade".equals(str9)) {
                        jwb.K1(P0, false, -1, null);
                        return;
                    } else {
                        ru7.e().k(276, P0, Boolean.FALSE, new int[]{launchActivity5.y0.getMeasuredWidth() / 2, launchActivity5.y0.getMeasuredHeight() / 2}, -1, Boolean.valueOf(z), null);
                        return;
                    }
                }
            case 10:
                ((ru7) this.b).n(((nu7[]) this.c)[0], 258);
                ((b76) this.d).run();
                return;
            case 11:
                wb6 wb6Var = (wb6) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                String str14 = (String) this.d;
                wb6Var.c();
                if (tLObject3 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    if (!TwoStepVerificationActivity.c0(password, false)) {
                        ck.u0(wb6Var.a, jh6.M0(2131743394, null), true);
                    }
                    pb6 pb6Var = new pb6(wb6Var, str14, (byte) 2);
                    if (password.has_password) {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.E = password;
                        twoStepVerificationActivity.F = false;
                        wb6Var.v(twoStepVerificationActivity, false);
                        pb6Var.run();
                        return;
                    }
                    if (TextUtils.isEmpty(password.email_unconfirmed_pattern)) {
                        i8 = 6;
                    }
                    tfc tfcVar = new tfc(i8, password);
                    tfcVar.g0 = pb6Var;
                    wb6Var.v(tfcVar, false);
                    return;
                }
                return;
            case 12:
                wb6 wb6Var2 = (wb6) this.b;
                Runnable runnable = (Runnable) this.d;
                if (wb6.m == ((Runnable[]) this.c)[0]) {
                    wb6.m = null;
                    wb6Var2.c();
                    runnable.run();
                    return;
                }
                return;
            case 13:
                wb6 wb6Var3 = (wb6) this.b;
                ty5 ty5Var = (ty5) this.d;
                if (wb6.m == ((Runnable[]) this.c)[0]) {
                    wb6.m = null;
                    am.r(ty5Var);
                    wb6Var3.c();
                    wb6Var3.n();
                    return;
                }
                return;
            case 14:
                tb6 tb6Var = (tb6) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TLRPC.User user3 = (TLRPC.User) this.d;
                if (tLObject4 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject4;
                    tb6Var.getMessagesController().k4(tL_users_userFull.users, false);
                    tb6Var.getMessagesController().d4(tL_users_userFull.chats, false);
                    userFull = tL_users_userFull.full_user;
                }
                if (userFull != null && userFull.video_calls_available) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                gtc.m(user3, false, z2, tb6Var.getParentActivity(), userFull, tb6Var.getAccountInstance());
                return;
            case 15:
                hc6 hc6Var = (hc6) this.b;
                ic6 ic6Var = (ic6) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                gc6 gc6Var = hc6Var.h;
                if (gc6Var != null && hc6Var.e == ic6Var) {
                    gc6Var.a(clickableSpan);
                    hc6Var.e = null;
                    hc6Var.b.e(true);
                    return;
                }
                return;
            case 16:
                rf6 rf6Var = (rf6) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                int i10 = rf6Var.e;
                if (!rf6Var.w) {
                    if (tLObject5 instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject5;
                        li7.s1(i10).k4(groupcall.users, false);
                        li7.s1(i10).d4(groupcall.chats, false);
                        rf6Var.s = groupcall.call;
                        ru7.f(i10).k(178, Long.valueOf(rf6Var.s.id));
                    } else if (tL_error3 != null && "GROUPCALL_INVALID".equalsIgnoreCase(tL_error3.text)) {
                        am.f3(new pf6(rf6Var, (byte) 4));
                    }
                    if (rf6Var.I) {
                        Runnable runnable2 = rf6Var.K;
                        if (runnable2 != null) {
                            am.r(runnable2);
                        }
                        pf6 pf6Var = new pf6(rf6Var, (byte) 5);
                        rf6Var.K = pf6Var;
                        if (rf6Var.o()) {
                            i = 5000;
                        } else {
                            i = 20000;
                        }
                        am.g3(pf6Var, i);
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
                pi6 pi6Var = (pi6) this.b;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.d;
                ImageView imageView = new ImageView(pi6Var.getParentActivity());
                imageView.setImageBitmap((Bitmap) this.c);
                ViewGroup viewGroup = (ViewGroup) gLSurfaceView.getParent();
                try {
                    viewGroup.addView(imageView, viewGroup.indexOfChild(gLSurfaceView));
                } catch (Exception e4) {
                    lf4.g(e4, true);
                }
                am.g3(new ty5(pi6Var, viewGroup, gLSurfaceView, (byte) 19), 100L);
                return;
            case 19:
                pi6 pi6Var2 = (pi6) this.b;
                try {
                    ((ViewGroup) this.c).removeView((GLSurfaceView) this.d);
                } catch (Exception e5) {
                    lf4.g(e5, true);
                }
                pi6Var2.J = true;
                pi6Var2.finishFragment();
                return;
            case 20:
                pi6 pi6Var3 = (pi6) this.b;
                ce[] ceVarArr = (ce[]) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                try {
                    ceVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                ceVarArr[0] = null;
                pi6Var3.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                pi6Var3.finishFragment();
                return;
            case 21:
                dj6 dj6Var = (dj6) this.b;
                cj6 cj6Var = (cj6) this.c;
                cj6 cj6Var2 = (cj6) this.d;
                ArrayList arrayList2 = dj6Var.J;
                if (cj6Var != null) {
                    arrayList2.remove(cj6Var);
                }
                arrayList2.add(cj6Var2);
                dj6Var.K.k(cj6Var2.a, cj6Var2);
                dj6.q();
                ru7.e().k(286, new Object[0]);
                return;
            case 22:
                ((nn6) this.b).H1((String) this.c, (TLRPC.auth_SentCode) this.d);
                return;
            case 23:
                ((nn6) this.b).r1((Bundle) this.c, (TLRPC.auth_SentCode) ((TLObject) this.d), true);
                return;
            case 24:
                EditText editText = (EditText) this.c;
                AtomicReference atomicReference = (AtomicReference) this.d;
                editText.removeTextChangedListener((a00) this.b);
                editText.removeCallbacks((Runnable) atomicReference.get());
                ((Runnable) atomicReference.get()).run();
                return;
            case 25:
                TLObject tLObject6 = (TLObject) this.c;
                Bundle bundle = (Bundle) this.d;
                nn6 nn6Var = ((zk6) this.b).a0;
                if ((tLObject6 instanceof TL_account.TL_emailVerified) && nn6Var.G == 3) {
                    nn6Var.finishFragment();
                    nn6Var.g0.run();
                    return;
                } else if (tLObject6 instanceof TL_account.TL_emailVerifiedLogin) {
                    nn6Var.r1(bundle, ((TL_account.TL_emailVerifiedLogin) tLObject6).sent_code, true);
                    return;
                } else if (tLObject6 instanceof TLRPC.TL_auth_authorization) {
                    nn6Var.D1((TLRPC.TL_auth_authorization) tLObject6, false);
                    return;
                } else {
                    return;
                }
            case 26:
                zl6 zl6Var = (zl6) this.b;
                TLRPC.FileLocation fileLocation = ((TLRPC.PhotoSize) this.c).location;
                zl6Var.O = fileLocation;
                zl6Var.P = ((TLRPC.PhotoSize) this.d).location;
                zl6Var.e.n(vs5.e(fileLocation), "50_50", zl6Var.f, null);
                return;
            case 27:
                qm6 qm6Var = (qm6) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TL_account.confirmPhone confirmphone = (TL_account.confirmPhone) this.d;
                byte b = qm6Var.i0;
                nn6 nn6Var2 = qm6Var.v0;
                qm6Var.x(false);
                qm6Var.g0 = false;
                if (tL_error4 == null) {
                    Activity parentActivity = nn6Var2.getParentActivity();
                    if (parentActivity != null) {
                        qm6Var.o(new b76(qm6Var, parentActivity, (byte) 24));
                        return;
                    }
                    return;
                }
                qm6Var.h0 = tL_error4.text;
                if ((b == 3 && ((i4 = qm6Var.j0) == 4 || i4 == 2 || i4 == 17 || i4 == 16)) || ((b == 2 && ((i3 = qm6Var.j0) == 4 || i3 == 3)) || (b == 4 && ((i2 = qm6Var.j0) == 2 || i2 == 17 || i2 == 16)))) {
                    qm6Var.r();
                }
                if (b == 15) {
                    ru7.e().a(qm6Var, 263);
                } else if (b == 2) {
                    am.B3(true);
                    ru7.e().a(qm6Var, 263);
                } else if (b == 3) {
                    am.A3(true);
                    ru7.e().a(qm6Var, 264);
                }
                qm6Var.f0 = true;
                if (b != 3) {
                    ck.c0(nn6.p0(nn6Var2), tL_error4, nn6Var2, confirmphone, new Object[0]);
                }
                if (!tL_error4.text.contains("PHONE_CODE_EMPTY") && !tL_error4.text.contains("PHONE_CODE_INVALID")) {
                    if (tL_error4.text.contains("PHONE_CODE_EXPIRED")) {
                        qm6Var.c(true);
                        nn6Var2.L1(0, true, null, true);
                        return;
                    }
                    return;
                }
                qm6Var.w();
                return;
            case 28:
                qm6 qm6Var2 = (qm6) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                byte b2 = qm6Var2.i0;
                nn6 nn6Var3 = qm6Var2.v0;
                qm6Var2.x(false);
                qm6Var2.g0 = false;
                if (tL_error5 == null) {
                    TLRPC.User user4 = (TLRPC.User) tLObject7;
                    qm6Var2.t();
                    qm6Var2.s();
                    djc.h(nn6.q0(nn6Var3)).v(user4);
                    djc.h(nn6.r0(nn6Var3)).u(true);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(user4);
                    zk7.a0(nn6.s0(nn6Var3)).o1(arrayList3, null, true, true);
                    li7.s1(nn6.t0(nn6Var3)).j4(user4, false, false);
                    ru7.f(nn6.u0(nn6Var3)).k(49, new Object[0]);
                    nn6Var3.getMessagesController().w4(0L, "VALIDATE_PHONE_NUMBER");
                    if (b2 == 3) {
                        am.U();
                    }
                    qm6Var2.o(new dm6(qm6Var2, (byte) 5));
                    return;
                }
                qm6Var2.h0 = tL_error5.text;
                qm6Var2.g0 = false;
                nn6Var3.M1(false, true);
                if ((b2 == 3 && ((i7 = qm6Var2.j0) == 4 || i7 == 2 || i7 == 17 || i7 == 16)) || ((b2 == 2 && ((i6 = qm6Var2.j0) == 4 || i6 == 3)) || (b2 == 4 && ((i5 = qm6Var2.j0) == 2 || i5 == 17 || i5 == 16)))) {
                    qm6Var2.r();
                }
                if (b2 == 15) {
                    ru7.e().a(qm6Var2, 263);
                } else if (b2 == 2) {
                    am.B3(true);
                    ru7.e().a(qm6Var2, 263);
                } else if (b2 == 3) {
                    am.A3(true);
                    ru7.e().a(qm6Var2, 264);
                }
                qm6Var2.f0 = true;
                if (b2 != 3) {
                    if (tL_error5.text.contains("PHONE_NUMBER_INVALID")) {
                        nn6Var3.A1(jh6.M0(2131745726, null), jh6.M0(2131748909, "InvalidPhoneNumber"));
                    } else if (!tL_error5.text.contains("PHONE_CODE_EMPTY") && !tL_error5.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error5.text.contains("PHONE_CODE_EXPIRED")) {
                            qm6Var2.c(true);
                            nn6Var3.L1(0, true, null, true);
                            nn6Var3.A1(jh6.M0(2131745726, null), jh6.M0(2131751980, "CodeExpired"));
                        } else if (tL_error5.text.startsWith("FLOOD_WAIT")) {
                            nn6Var3.A1(jh6.M0(2131745726, null), jh6.M0(2131750641, "FloodWait"));
                        } else {
                            nn6Var3.A1(jh6.M0(2131745726, null), jh6.M0(2131751064, "ErrorOccurred") + "\n" + tL_error5.text);
                        }
                    } else {
                        qm6Var2.w();
                        return;
                    }
                    int i12 = 0;
                    while (true) {
                        zl2 zl2Var = qm6Var2.f;
                        nm2[] nm2VarArr = zl2Var.f;
                        if (i12 < nm2VarArr.length) {
                            nm2VarArr[i12].setText("");
                            i12++;
                        } else {
                            zl2Var.e = false;
                            nm2VarArr[0].requestFocus();
                            return;
                        }
                    }
                } else {
                    return;
                }
                break;
            default:
                qm6 qm6Var3 = (qm6) this.b;
                Bundle bundle2 = (Bundle) this.c;
                qm6Var3.r0 = bundle2;
                TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) ((TLObject) this.d);
                qm6Var3.s0 = tL_auth_sentCode;
                TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                    qm6Var3.j0 = 17;
                } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                    qm6Var3.j0 = 16;
                }
                qm6Var3.v0.r1(bundle2, tL_auth_sentCode, true);
                return;
        }
    }
}
