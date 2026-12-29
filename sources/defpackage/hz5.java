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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class hz5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public hz5(Object obj, Object obj2, Object obj3, byte b) {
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
        l2d l2dVar = null;
        switch (this.a) {
            case 0:
                jz5 jz5Var = (jz5) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                if (jz5Var.h) {
                    jz5Var.d = arrayList;
                    jz5Var.e = arrayList2;
                    jz5Var.f();
                    jz5Var.n.r.e(false, true);
                    return;
                }
                return;
            case 1:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ((k2d) this.c).id);
                ((e) this.d).presentFragment(new ProfileActivity(bundle, null));
                ((c06) this.b).e2 = true;
                return;
            case 2:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                xz5 xz5Var = ((wz5) this.b).a;
                if (tL_error == null) {
                    boolean z3 = tLObject instanceof med;
                    c06 c06Var = xz5Var.c;
                    if (z3) {
                        med medVar = (med) tLObject;
                        dxb dxbVar = c06Var.m1;
                        if (dxbVar != null) {
                            dxbVar.exported_invite = medVar.new_invite;
                        }
                        if (c06Var.c2 != null) {
                            o2c o2cVar = dxbVar.exported_invite;
                            return;
                        }
                        return;
                    }
                    dxb dxbVar2 = c06Var.m1;
                    if (dxbVar2 != null) {
                        int i3 = dxbVar2.invitesCount - 1;
                        dxbVar2.invitesCount = i3;
                        if (i3 < 0) {
                            dxbVar2.invitesCount = 0;
                        }
                        cn7.c0(c06Var.a).C1(c06Var.m1.invitesCount, c06Var.Z1);
                    }
                    j75 j75Var = c06Var.c2;
                    if (j75Var != null) {
                        o2c o2cVar2 = c06Var.k1;
                        ?? tLObject2 = new TLObject();
                        kh1 kh1Var = (kh1) j75Var.b;
                        ArrayList arrayList3 = kh1Var.t0;
                        int size = arrayList3.size();
                        o2cVar2.revoked = true;
                        ?? tLObject3 = new TLObject();
                        tLObject3.invite = o2cVar2;
                        tLObject2.action = tLObject3;
                        tLObject2.date = (int) (System.currentTimeMillis() / 1000);
                        tLObject2.user_id = t9f.h(kh1Var.getAccountInstance().a).n;
                        if (new dc7(kh1.H0(kh1Var), (lub) tLObject2, kh1Var.s0, kh1Var.r0, kh1Var.f, kh1Var.X, true).U != vb2.y) {
                            kh1Var.W0();
                            int size2 = arrayList3.size() - size;
                            if (size2 > 0) {
                                kh1Var.H0.N = true;
                                ih1 ih1Var = kh1Var.I;
                                ih1Var.p(ih1Var.h, size2);
                                kh1Var.g1();
                            }
                            kh1Var.D0.remove(o2cVar2.link);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                l06 l06Var = (l06) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                if (tL_error2 == null) {
                    l06Var.s2 = (o2c) tLObject4;
                    dxb P0 = mk7.w1(l06Var.a).P0(l06Var.o2);
                    if (P0 != null) {
                        P0.exported_invite = l06Var.s2;
                    }
                    if (l06Var.s2.link != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", l06Var.s2.link));
                        v41.j(l06Var.j2).j();
                        l06Var.dismiss();
                    } else {
                        return;
                    }
                }
                l06Var.r2 = false;
                return;
            case 4:
                f42 f42Var = (f42) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                f42Var.n = null;
                f42Var.d = arrayList4;
                f42Var.e = (ArrayList) this.d;
                q5a q5aVar = (q5a) f42Var.h;
                q5aVar.f(arrayList4, null);
                l06 l06Var2 = (l06) f42Var.r;
                l06Var2.F0(f42Var.f - 1);
                f42Var.f();
                if (!q5aVar.e() && f42Var.b() <= 2) {
                    l06Var2.s1.e(false, true);
                    return;
                }
                return;
            case 5:
                h16 h16Var = (h16) this.b;
                OverScroller overScroller = (OverScroller) this.c;
                Runnable[] runnableArr = (Runnable[]) this.d;
                if (h16Var.E != null && overScroller.computeScrollOffset()) {
                    h16Var.e0 = Math.max(0.0f, Math.min(h16Var.d0, overScroller.getCurrY()));
                    h16Var.E.invalidate();
                    h16Var.E.postOnAnimation(runnableArr[0]);
                    return;
                }
                return;
            case 6:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                xle xleVar = (xle) this.d;
                String str = LaunchActivity.I1;
                if (tLObject5 instanceof q4d) {
                    q4d q4dVar = (q4d) tLObject5;
                    launchActivity.V0 = xleVar;
                    launchActivity.T0 = pg4.t(null, q4dVar.document);
                    launchActivity.U0 = q4dVar;
                    pg4.I(xleVar.I).a0(q4dVar.document, q4dVar, 1, 1);
                    return;
                }
                launchActivity.j0();
                return;
            case 7:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                m66 m66Var = (m66) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                String str2 = LaunchActivity.I1;
                try {
                    m66Var.run();
                } catch (Exception e) {
                    ug4.g(e, true);
                }
                if (tLObject6 instanceof qbd) {
                    qbd qbdVar = (qbd) tLObject6;
                    qk.u0(launchActivity2, qbdVar.message, qbdVar.update_app);
                    return;
                }
                return;
            case 8:
                k2d k2dVar = (k2d) this.c;
                String str3 = LaunchActivity.I1;
                mk7.w1(((LaunchActivity) this.b).S).n4(k2dVar, true, false);
                ((k86) this.d).a(k2dVar);
                return;
            case 9:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                yv1 yv1Var = (yv1) this.c;
                k2d k2dVar2 = (k2d) this.d;
                String str4 = LaunchActivity.I1;
                if (tL_error3 != null) {
                    v41.b0(yv1Var).g0(tL_error3, false);
                    return;
                } else if (k2dVar2 != null && !faf.D(k2dVar2)) {
                    h50.w(fj6.a0(null, null, 2131747720, faf.k(k2dVar2, true)), v41.b0(yv1Var), 2131623990, 36);
                    return;
                } else {
                    return;
                }
            case 10:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                m66 m66Var2 = (m66) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.d;
                String str5 = LaunchActivity.I1;
                try {
                    m66Var2.run();
                    if ("APP_VERSION_OUTDATED".equals(tL_error4.text)) {
                        qk.u0(launchActivity3, fj6.M0(2131743235, null), true);
                    } else {
                        launchActivity3.G0(qk.K(launchActivity3, null, fj6.M0(2131751028, null) + "\n" + tL_error4.text));
                    }
                    return;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
            case 11:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                int[] iArr = (int[]) this.c;
                long[] jArr = (long[]) this.d;
                String str6 = LaunchActivity.I1;
                int i4 = iArr[0] - 1;
                iArr[0] = i4;
                if (i4 == 0) {
                    ex7.f(launchActivity4.S).k(334, new Object[0]);
                    launchActivity4.q0(jArr, false);
                    return;
                }
                return;
            case 12:
                xle xleVar2 = (xle) this.c;
                String str7 = LaunchActivity.I1;
                xleVar2.b((File) this.d, xleVar2.c);
                nm.h3(new t66((LaunchActivity) this.b, (byte) 2));
                return;
            case 13:
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                LaunchActivity launchActivity5 = (LaunchActivity) ((gl) this.b).b;
                String str10 = LaunchActivity.I1;
                if ("rebuild".equals(str8)) {
                    try {
                        launchActivity5.z0(true);
                        if (nm.S1() && (actionBarLayout = launchActivity5.u0) != null) {
                            actionBarLayout.W(true, true);
                        }
                        Log.i("tmessages", "DEBUG_THEME rebuilt fragment views");
                        return;
                    } catch (Exception e3) {
                        ug4.g(e3, true);
                        return;
                    }
                } else if ("keys".equals(str8)) {
                    HashSet r = ane.r();
                    StringBuilder sb = new StringBuilder();
                    Iterator it = r.iterator();
                    while (it.hasNext()) {
                        int intValue = ((Integer) it.next()).intValue();
                        if (sb.length() > 0) {
                            sb.append(',');
                        }
                        sb.append(y3i.c(intValue));
                    }
                    Log.i("tmessages", "DEBUG_THEME keys on screen (" + r.size() + "): " + ((Object) sb));
                    return;
                } else {
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str11 = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (yle.Q0(string) != null && !yle.Q0(string).o()) {
                        str11 = string;
                    }
                    String str12 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (yle.Q0(string2) != null && yle.Q0(string2).o()) {
                        str12 = string2;
                    }
                    String str13 = "night";
                    if (!"night".equals(str8) && ("day".equals(str8) || yle.I.o())) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        str11 = str12;
                    }
                    xle Q0 = yle.Q0(str11);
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
                        ex7.e().k(280, Q0, Boolean.FALSE, null, -1);
                        return;
                    } else if ("fade".equals(str9)) {
                        yle.K1(Q0, false, -1, null);
                        return;
                    } else {
                        ex7.e().k(280, Q0, Boolean.FALSE, new int[]{launchActivity5.B0.getMeasuredWidth() / 2, launchActivity5.B0.getMeasuredHeight() / 2}, -1, Boolean.valueOf(z), null);
                        return;
                    }
                }
            case 14:
                ((ex7) this.b).n(((ax7[]) this.c)[0], 262);
                ((m66) this.d).run();
                return;
            case 15:
                dd6 dd6Var = (dd6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                String str14 = (String) this.d;
                dd6Var.c();
                if (tLObject7 != null) {
                    j6d j6dVar = (j6d) tLObject7;
                    if (!TwoStepVerificationActivity.j0(j6dVar, false)) {
                        qk.u0(dd6Var.a, fj6.M0(2131743235, null), true);
                    }
                    xc6 xc6Var = new xc6(dd6Var, str14, (byte) 1);
                    if (j6dVar.has_password) {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.H = j6dVar;
                        twoStepVerificationActivity.I = false;
                        dd6Var.v(twoStepVerificationActivity, false);
                        xc6Var.run();
                        return;
                    }
                    if (!TextUtils.isEmpty(j6dVar.email_unconfirmed_pattern)) {
                        i2 = 5;
                    }
                    i6f i6fVar = new i6f(i2, j6dVar);
                    i6fVar.j0 = xc6Var;
                    dd6Var.v(i6fVar, false);
                    return;
                }
                return;
            case 16:
                dd6 dd6Var2 = (dd6) this.b;
                Runnable runnable = (Runnable) this.d;
                if (dd6.m == ((Runnable[]) this.c)[0]) {
                    dd6.m = null;
                    dd6Var2.c();
                    runnable.run();
                    return;
                }
                return;
            case 17:
                dd6 dd6Var3 = (dd6) this.b;
                hz5 hz5Var = (hz5) this.d;
                if (dd6.m == ((Runnable[]) this.c)[0]) {
                    dd6.m = null;
                    nm.r(hz5Var);
                    dd6Var3.c();
                    dd6Var3.n();
                    return;
                }
                return;
            case 18:
                bd6 bd6Var = (bd6) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                k2d k2dVar3 = (k2d) this.d;
                if (tLObject8 instanceof pld) {
                    pld pldVar = (pld) tLObject8;
                    bd6Var.getMessagesController().o4(pldVar.users, false);
                    bd6Var.getMessagesController().h4(pldVar.chats, false);
                    l2dVar = pldVar.full_user;
                }
                l2d l2dVar2 = l2dVar;
                if (l2dVar2 != null && l2dVar2.video_calls_available) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ulf.m(k2dVar3, false, z2, bd6Var.getParentActivity(), l2dVar2, bd6Var.getAccountInstance());
                return;
            case 19:
                od6 od6Var = (od6) this.b;
                pd6 pd6Var = (pd6) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                nd6 nd6Var = od6Var.h;
                if (nd6Var != null && od6Var.e == pd6Var) {
                    nd6Var.a(clickableSpan);
                    od6Var.e = null;
                    od6Var.b.e(true);
                    return;
                }
                return;
            case 20:
                wg6 wg6Var = (wg6) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.d;
                int i5 = wg6Var.e;
                if (!wg6Var.w) {
                    if (tLObject9 instanceof ijd) {
                        ijd ijdVar = (ijd) tLObject9;
                        mk7.w1(i5).o4(ijdVar.users, false);
                        mk7.w1(i5).h4(ijdVar.chats, false);
                        wg6Var.s = ijdVar.call;
                        ex7.f(i5).k(178, Long.valueOf(wg6Var.s.id));
                    } else if (tL_error5 != null && "GROUPCALL_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        nm.h3(new ug6(wg6Var, (byte) 4));
                    }
                    if (wg6Var.L) {
                        Runnable runnable2 = wg6Var.N;
                        if (runnable2 != null) {
                            nm.r(runnable2);
                        }
                        ug6 ug6Var = new ug6(wg6Var, (byte) 5);
                        wg6Var.N = ug6Var;
                        if (wg6Var.o()) {
                            i = 5000;
                        } else {
                            i = 20000;
                        }
                        nm.i3(ug6Var, i);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                int[] iArr2 = (int[]) this.b;
                Runnable runnable3 = (Runnable) this.d;
                int i6 = iArr2[0] + 1;
                iArr2[0] = i6;
                if (i6 >= ((int[]) this.c)[0] && runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 22:
                lk6 lk6Var = (lk6) this.b;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.d;
                ImageView imageView = new ImageView(lk6Var.getParentActivity());
                imageView.setImageBitmap((Bitmap) this.c);
                ViewGroup viewGroup = (ViewGroup) gLSurfaceView.getParent();
                try {
                    viewGroup.addView(imageView, viewGroup.indexOfChild(gLSurfaceView));
                } catch (Exception e4) {
                    ug4.g(e4, true);
                }
                nm.i3(new hz5(lk6Var, viewGroup, gLSurfaceView, (byte) 23), 100L);
                return;
            case 23:
                lk6 lk6Var2 = (lk6) this.b;
                try {
                    ((ViewGroup) this.c).removeView((GLSurfaceView) this.d);
                } catch (Exception e5) {
                    ug4.g(e5, true);
                }
                lk6Var2.M = true;
                lk6Var2.finishFragment();
                return;
            case 24:
                lk6 lk6Var3 = (lk6) this.b;
                ze[] zeVarArr = (ze[]) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                try {
                    zeVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                zeVarArr[0] = null;
                lk6Var3.P0.c(tL_messageMediaVenue, 4, true, 0, 0L);
                lk6Var3.finishFragment();
                return;
            case 25:
                zk6 zk6Var = (zk6) this.b;
                yk6 yk6Var = (yk6) this.c;
                yk6 yk6Var2 = (yk6) this.d;
                ArrayList arrayList5 = zk6Var.M;
                if (yk6Var != null) {
                    arrayList5.remove(yk6Var);
                }
                arrayList5.add(yk6Var2);
                zk6Var.N.k(yk6Var2.a, yk6Var2);
                zk6.q();
                ex7.e().k(290, new Object[0]);
                return;
            case 26:
                ((kp6) this.b).W1((String) this.c, (l8d) this.d);
                return;
            case 27:
                ((kp6) this.b).F1((Bundle) this.c, (l8d) ((TLObject) this.d), true);
                return;
            case 28:
                EditText editText = (EditText) this.c;
                AtomicReference atomicReference = (AtomicReference) this.d;
                editText.removeTextChangedListener((q00) this.b);
                editText.removeCallbacks((Runnable) atomicReference.get());
                ((Runnable) atomicReference.get()).run();
                return;
            default:
                TLObject tLObject10 = (TLObject) this.c;
                Bundle bundle2 = (Bundle) this.d;
                kp6 kp6Var = ((vm6) this.b).d0;
                if ((tLObject10 instanceof b6d) && kp6Var.J == 3) {
                    kp6Var.finishFragment();
                    kp6Var.j0.run();
                    return;
                } else if (tLObject10 instanceof c6d) {
                    kp6Var.F1(bundle2, ((c6d) tLObject10).sent_code, true);
                    return;
                } else if (tLObject10 instanceof d8d) {
                    kp6Var.S1((d8d) tLObject10, false);
                    return;
                } else {
                    return;
                }
        }
    }
}
