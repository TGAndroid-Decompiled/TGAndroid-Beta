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
public final class oz5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public oz5(Object obj, Object obj2, qzc qzcVar, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = qzcVar;
    }

    @Override
    public final void run() {
        ActionBarLayout actionBarLayout;
        boolean z;
        boolean z2;
        int i;
        int i2 = 6;
        rzc rzcVar = null;
        switch (this.a) {
            case 0:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ((qzc) this.c).id);
                ((e) this.d).presentFragment(new ProfileActivity(bundle, null));
                ((b06) this.b).e2 = true;
                return;
            case 1:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                wz5 wz5Var = ((vz5) this.b).a;
                if (tL_error == null) {
                    boolean z3 = tLObject instanceof sbd;
                    b06 b06Var = wz5Var.c;
                    if (z3) {
                        sbd sbdVar = (sbd) tLObject;
                        vub vubVar = b06Var.m1;
                        if (vubVar != null) {
                            vubVar.exported_invite = sbdVar.new_invite;
                        }
                        if (b06Var.c2 != null) {
                            xzb xzbVar = vubVar.exported_invite;
                            return;
                        }
                        return;
                    }
                    vub vubVar2 = b06Var.m1;
                    if (vubVar2 != null) {
                        int i3 = vubVar2.invitesCount - 1;
                        vubVar2.invitesCount = i3;
                        if (i3 < 0) {
                            vubVar2.invitesCount = 0;
                        }
                        xl7.b0(b06Var.a).B1(b06Var.m1.invitesCount, b06Var.Z1);
                    }
                    i75 i75Var = b06Var.c2;
                    if (i75Var != null) {
                        xzb xzbVar2 = b06Var.k1;
                        ?? tLObject2 = new TLObject();
                        jh1 jh1Var = (jh1) i75Var.b;
                        ArrayList arrayList = jh1Var.t0;
                        int size = arrayList.size();
                        xzbVar2.revoked = true;
                        ?? tLObject3 = new TLObject();
                        tLObject3.invite = xzbVar2;
                        tLObject2.action = tLObject3;
                        tLObject2.date = (int) (System.currentTimeMillis() / 1000);
                        tLObject2.user_id = b6f.h(jh1Var.getAccountInstance().a).n;
                        if (new xa7(jh1.H0(jh1Var), (dsb) tLObject2, jh1Var.s0, jh1Var.r0, jh1Var.f, jh1Var.X, true).U != ub2.y) {
                            jh1Var.W0();
                            int size2 = arrayList.size() - size;
                            if (size2 > 0) {
                                jh1Var.H0.N = true;
                                hh1 hh1Var = jh1Var.I;
                                hh1Var.p(hh1Var.h, size2);
                                jh1Var.g1();
                            }
                            jh1Var.D0.remove(xzbVar2.link);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 2:
                k06 k06Var = (k06) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                if (tL_error2 == null) {
                    k06Var.s2 = (xzb) tLObject4;
                    vub P0 = gj7.w1(k06Var.a).P0(k06Var.o2);
                    if (P0 != null) {
                        P0.exported_invite = k06Var.s2;
                    }
                    if (k06Var.s2.link != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", k06Var.s2.link));
                        u41.j(k06Var.j2).j();
                        k06Var.dismiss();
                    } else {
                        return;
                    }
                }
                k06Var.r2 = false;
                return;
            case 3:
                e42 e42Var = (e42) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                e42Var.n = null;
                e42Var.d = arrayList2;
                e42Var.e = (ArrayList) this.d;
                v3a v3aVar = (v3a) e42Var.h;
                v3aVar.f(arrayList2, null);
                k06 k06Var2 = (k06) e42Var.r;
                k06Var2.F0(e42Var.f - 1);
                e42Var.f();
                if (!v3aVar.e() && e42Var.b() <= 2) {
                    k06Var2.s1.e(false, true);
                    return;
                }
                return;
            case 4:
                g16 g16Var = (g16) this.b;
                OverScroller overScroller = (OverScroller) this.c;
                Runnable[] runnableArr = (Runnable[]) this.d;
                if (g16Var.E != null && overScroller.computeScrollOffset()) {
                    g16Var.e0 = Math.max(0.0f, Math.min(g16Var.d0, overScroller.getCurrY()));
                    g16Var.E.invalidate();
                    g16Var.E.postOnAnimation(runnableArr[0]);
                    return;
                }
                return;
            case 5:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                zie zieVar = (zie) this.d;
                String str = LaunchActivity.I1;
                if (tLObject5 instanceof w1d) {
                    w1d w1dVar = (w1d) tLObject5;
                    launchActivity.V0 = zieVar;
                    launchActivity.T0 = og4.t(null, w1dVar.document);
                    launchActivity.U0 = w1dVar;
                    og4.I(zieVar.I).a0(w1dVar.document, w1dVar, 1, 1);
                    return;
                }
                launchActivity.j0();
                return;
            case 6:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                j66 j66Var = (j66) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                String str2 = LaunchActivity.I1;
                try {
                    j66Var.run();
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                if (tLObject6 instanceof w8d) {
                    w8d w8dVar = (w8d) tLObject6;
                    qk.u0(launchActivity2, w8dVar.message, w8dVar.update_app);
                    return;
                }
                return;
            case 7:
                qzc qzcVar = (qzc) this.c;
                String str3 = LaunchActivity.I1;
                gj7.w1(((LaunchActivity) this.b).S).p4(qzcVar, true, false);
                ((h86) this.d).a(qzcVar);
                return;
            case 8:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                yv1 yv1Var = (yv1) this.d;
                qzc qzcVar2 = (qzc) this.c;
                String str4 = LaunchActivity.I1;
                if (tL_error3 != null) {
                    u41.b0(yv1Var).g0(tL_error3, false);
                    return;
                } else if (qzcVar2 != null && !n6f.D(qzcVar2)) {
                    h50.w(ki6.a0(null, null, 2131747753, n6f.k(qzcVar2, true)), u41.b0(yv1Var), 2131623990, 36);
                    return;
                } else {
                    return;
                }
            case 9:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                j66 j66Var2 = (j66) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.d;
                String str5 = LaunchActivity.I1;
                try {
                    j66Var2.run();
                    if ("APP_VERSION_OUTDATED".equals(tL_error4.text)) {
                        qk.u0(launchActivity3, ki6.M0(2131743269, null), true);
                    } else {
                        launchActivity3.G0(qk.K(launchActivity3, null, ki6.M0(2131751028, null) + "\n" + tL_error4.text));
                    }
                    return;
                } catch (Exception e2) {
                    tg4.g(e2, true);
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
                    yv7.f(launchActivity4.S).k(334, new Object[0]);
                    launchActivity4.q0(jArr, false);
                    return;
                }
                return;
            case 11:
                zie zieVar2 = (zie) this.c;
                String str7 = LaunchActivity.I1;
                zieVar2.b((File) this.d, zieVar2.c);
                nm.h3(new q66((LaunchActivity) this.b, (byte) 2));
                return;
            case 12:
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
                        tg4.g(e3, true);
                        return;
                    }
                } else if ("keys".equals(str8)) {
                    HashSet r = cke.r();
                    StringBuilder sb = new StringBuilder();
                    Iterator it = r.iterator();
                    while (it.hasNext()) {
                        int intValue = ((Integer) it.next()).intValue();
                        if (sb.length() > 0) {
                            sb.append(',');
                        }
                        sb.append(g0i.c(intValue));
                    }
                    Log.i("tmessages", "DEBUG_THEME keys on screen (" + r.size() + "): " + ((Object) sb));
                    return;
                } else {
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str11 = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (aje.Q0(string) != null && !aje.Q0(string).o()) {
                        str11 = string;
                    }
                    String str12 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (aje.Q0(string2) != null && aje.Q0(string2).o()) {
                        str12 = string2;
                    }
                    String str13 = "night";
                    if (!"night".equals(str8) && ("day".equals(str8) || aje.I.o())) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        str11 = str12;
                    }
                    zie Q0 = aje.Q0(str11);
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
                        yv7.e().k(280, Q0, Boolean.FALSE, null, -1);
                        return;
                    } else if ("fade".equals(str9)) {
                        aje.K1(Q0, false, -1, null);
                        return;
                    } else {
                        yv7.e().k(280, Q0, Boolean.FALSE, new int[]{launchActivity5.B0.getMeasuredWidth() / 2, launchActivity5.B0.getMeasuredHeight() / 2}, -1, Boolean.valueOf(z), null);
                        return;
                    }
                }
            case 13:
                ((yv7) this.b).n(((uv7[]) this.c)[0], 262);
                ((j66) this.d).run();
                return;
            case 14:
                zc6 zc6Var = (zc6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                String str14 = (String) this.d;
                zc6Var.c();
                if (tLObject7 != null) {
                    p3d p3dVar = (p3d) tLObject7;
                    if (!TwoStepVerificationActivity.j0(p3dVar, false)) {
                        qk.u0(zc6Var.a, ki6.M0(2131743269, null), true);
                    }
                    tc6 tc6Var = new tc6(zc6Var, str14, (byte) 1);
                    if (p3dVar.has_password) {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.H = p3dVar;
                        twoStepVerificationActivity.I = false;
                        zc6Var.v(twoStepVerificationActivity, false);
                        tc6Var.run();
                        return;
                    }
                    if (!TextUtils.isEmpty(p3dVar.email_unconfirmed_pattern)) {
                        i2 = 5;
                    }
                    q2f q2fVar = new q2f(i2, p3dVar);
                    q2fVar.j0 = tc6Var;
                    zc6Var.v(q2fVar, false);
                    return;
                }
                return;
            case 15:
                zc6 zc6Var2 = (zc6) this.b;
                Runnable runnable = (Runnable) this.d;
                if (zc6.m == ((Runnable[]) this.c)[0]) {
                    zc6.m = null;
                    zc6Var2.c();
                    runnable.run();
                    return;
                }
                return;
            case 16:
                zc6 zc6Var3 = (zc6) this.b;
                oz5 oz5Var = (oz5) this.d;
                if (zc6.m == ((Runnable[]) this.c)[0]) {
                    zc6.m = null;
                    nm.r(oz5Var);
                    zc6Var3.c();
                    zc6Var3.n();
                    return;
                }
                return;
            case 17:
                xc6 xc6Var = (xc6) this.b;
                TLObject tLObject8 = (TLObject) this.d;
                qzc qzcVar3 = (qzc) this.c;
                if (tLObject8 instanceof vid) {
                    vid vidVar = (vid) tLObject8;
                    xc6Var.getMessagesController().q4(vidVar.users, false);
                    xc6Var.getMessagesController().j4(vidVar.chats, false);
                    rzcVar = vidVar.full_user;
                }
                rzc rzcVar2 = rzcVar;
                if (rzcVar2 != null && rzcVar2.video_calls_available) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                yhf.m(qzcVar3, false, z2, xc6Var.getParentActivity(), rzcVar2, xc6Var.getAccountInstance());
                return;
            case 18:
                kd6 kd6Var = (kd6) this.b;
                ld6 ld6Var = (ld6) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                jd6 jd6Var = kd6Var.h;
                if (jd6Var != null && kd6Var.e == ld6Var) {
                    jd6Var.a(clickableSpan);
                    kd6Var.e = null;
                    kd6Var.b.e(true);
                    return;
                }
                return;
            case 19:
                sg6 sg6Var = (sg6) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.d;
                int i5 = sg6Var.e;
                if (!sg6Var.w) {
                    if (tLObject9 instanceof ogd) {
                        ogd ogdVar = (ogd) tLObject9;
                        gj7.w1(i5).q4(ogdVar.users, false);
                        gj7.w1(i5).j4(ogdVar.chats, false);
                        sg6Var.s = ogdVar.call;
                        yv7.f(i5).k(178, Long.valueOf(sg6Var.s.id));
                    } else if (tL_error5 != null && "GROUPCALL_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        nm.h3(new qg6(sg6Var, (byte) 4));
                    }
                    if (sg6Var.L) {
                        Runnable runnable2 = sg6Var.N;
                        if (runnable2 != null) {
                            nm.r(runnable2);
                        }
                        qg6 qg6Var = new qg6(sg6Var, (byte) 5);
                        sg6Var.N = qg6Var;
                        if (sg6Var.o()) {
                            i = 5000;
                        } else {
                            i = 20000;
                        }
                        nm.i3(qg6Var, i);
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
                qj6 qj6Var = (qj6) this.b;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.d;
                ImageView imageView = new ImageView(qj6Var.getParentActivity());
                imageView.setImageBitmap((Bitmap) this.c);
                ViewGroup viewGroup = (ViewGroup) gLSurfaceView.getParent();
                try {
                    viewGroup.addView(imageView, viewGroup.indexOfChild(gLSurfaceView));
                } catch (Exception e4) {
                    tg4.g(e4, true);
                }
                nm.i3(new oz5(qj6Var, viewGroup, gLSurfaceView, (byte) 22), 100L);
                return;
            case 22:
                qj6 qj6Var2 = (qj6) this.b;
                try {
                    ((ViewGroup) this.c).removeView((GLSurfaceView) this.d);
                } catch (Exception e5) {
                    tg4.g(e5, true);
                }
                qj6Var2.M = true;
                qj6Var2.finishFragment();
                return;
            case 23:
                qj6 qj6Var3 = (qj6) this.b;
                ze[] zeVarArr = (ze[]) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                try {
                    zeVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                zeVarArr[0] = null;
                qj6Var3.P0.c(tL_messageMediaVenue, 4, true, 0, 0L);
                qj6Var3.finishFragment();
                return;
            case 24:
                ek6 ek6Var = (ek6) this.b;
                dk6 dk6Var = (dk6) this.c;
                dk6 dk6Var2 = (dk6) this.d;
                ArrayList arrayList3 = ek6Var.M;
                if (dk6Var != null) {
                    arrayList3.remove(dk6Var);
                }
                arrayList3.add(dk6Var2);
                ek6Var.N.k(dk6Var2.a, dk6Var2);
                ek6.q();
                yv7.e().k(290, new Object[0]);
                return;
            case 25:
                ((po6) this.b).W1((String) this.c, (r5d) this.d);
                return;
            case 26:
                ((po6) this.b).F1((Bundle) this.c, (r5d) ((TLObject) this.d), true);
                return;
            case 27:
                EditText editText = (EditText) this.c;
                AtomicReference atomicReference = (AtomicReference) this.d;
                editText.removeTextChangedListener((q00) this.b);
                editText.removeCallbacks((Runnable) atomicReference.get());
                ((Runnable) atomicReference.get()).run();
                return;
            case 28:
                TLObject tLObject10 = (TLObject) this.c;
                Bundle bundle2 = (Bundle) this.d;
                po6 po6Var = ((bm6) this.b).d0;
                if ((tLObject10 instanceof h3d) && po6Var.J == 3) {
                    po6Var.finishFragment();
                    po6Var.j0.run();
                    return;
                } else if (tLObject10 instanceof i3d) {
                    po6Var.F1(bundle2, ((i3d) tLObject10).sent_code, true);
                    return;
                } else if (tLObject10 instanceof j5d) {
                    po6Var.S1((j5d) tLObject10, false);
                    return;
                } else {
                    return;
                }
            default:
                bn6 bn6Var = (bn6) this.b;
                TLRPC.FileLocation fileLocation = ((TLRPC.PhotoSize) this.c).location;
                bn6Var.S = fileLocation;
                bn6Var.T = ((TLRPC.PhotoSize) this.d).location;
                bn6Var.e.m(yt5.e(fileLocation), "50_50", bn6Var.f, null);
                return;
        }
    }

    public oz5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
