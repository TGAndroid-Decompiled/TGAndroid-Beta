package defpackage;

import android.app.job.JobParameters;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.SparseArray;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class b85 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public b85(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        String str;
        TLMethod<?> tLMethod;
        Object obj;
        Object obj2;
        Object obj3;
        qw5 qw5Var;
        jt2 jt2Var;
        int i;
        byte b = this.a;
        Object obj4 = null;
        int i2 = 0;
        int i3 = 1;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                ((h85) obj6).l((avd) obj5);
                return;
            case 1:
                gg7.w1(((aa5) obj6).a).d4((g8d) obj5, false);
                return;
            case 2:
                na5 na5Var = (na5) obj6;
                no7 no7Var = (no7) obj5;
                if (!na5Var.e) {
                    no7Var.f0 = true;
                    Runnable runnable = na5Var.g;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ArrayList arrayList = (ArrayList) obj5;
                ArrayList arrayList2 = ((rd5) obj6).Q3;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    if (((qe5) arrayList2.get(i4)).x != null) {
                        arrayList.remove(((qe5) arrayList2.get(i4)).x);
                    }
                }
                while (i2 < arrayList.size()) {
                    fd2 fd2Var = (fd2) arrayList.get(i2);
                    if (fd2Var.a.self) {
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, fd2Var.b);
                        }
                    } else if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().removeRemoteSink(fd2Var.a, fd2Var.b);
                    }
                    i2++;
                }
                return;
            case 4:
                rd5 rd5Var = (rd5) obj6;
                ws7.f(rd5Var.m1.a).k(78, 6, ((jxb) obj5).text);
                rd5Var.dismiss();
                return;
            case 5:
                ((GroupCallMessagesController) obj6).lambda$sendCallMessage$5((String) obj5);
                return;
            case 6:
                qe5 qe5Var = (qe5) obj6;
                Bitmap bitmap = (Bitmap) obj5;
                HashMap hashMap = qe5Var.J.h;
                fd2 fd2Var2 = qe5Var.x;
                boolean z = fd2Var2.b;
                xyb xybVar = fd2Var2.a;
                if (z) {
                    str = xybVar.presentationEndpoint;
                } else {
                    str = xybVar.videoEndpoint;
                }
                hashMap.put(str, bitmap);
                return;
            case 7:
                qe5 qe5Var2 = (qe5) obj5;
                ((jf5) obj6).getClass();
                qe5Var2.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setListener(new oe5(qe5Var2, (byte) 4)).setDuration(150L).start();
                return;
            case 8:
                ((ch5) obj6).n0((jxb) obj5);
                return;
            case 9:
                TLObject tLObject = (TLObject) obj5;
                ch5 ch5Var = ((ah5) ((ez4) obj6).b).h;
                if (tLObject != null) {
                    ch5Var.p0((dpd) tLObject);
                    return;
                } else {
                    ch5Var.p0(null);
                    return;
                }
            case 10:
                ez4 ez4Var = (ez4) obj6;
                String str2 = (String) obj5;
                ah5 ah5Var = (ah5) ez4Var.b;
                ah5Var.e = str2;
                ?? tLMethod2 = new TLMethod();
                ?? tLObject2 = new TLObject();
                tLMethod2.stickerset = tLObject2;
                tLObject2.short_name = str2;
                ah5Var.c = ah5Var.h.getConnectionsManager().sendRequest(tLMethod2, new sy3(ez4Var, str2, (byte) 11), 66);
                return;
            case 11:
                bh5 bh5Var = (bh5) obj6;
                String str3 = (String) obj5;
                bh5Var.h = str3;
                ch5 ch5Var2 = bh5Var.r;
                if (ch5Var2.R) {
                    ?? tLMethod3 = new TLMethod();
                    tLMethod3.q = str3;
                    tLMethod = tLMethod3;
                } else {
                    ?? tLMethod4 = new TLMethod();
                    tLMethod4.q = str3;
                    tLMethod = tLMethod4;
                }
                bh5Var.n = ch5Var2.getConnectionsManager().sendRequest(tLMethod, new ub5(bh5Var, str3, str3, (byte) 1), 66);
                return;
            case 12:
                zj5 zj5Var = (zj5) ((wn0) obj6).c;
                ArrayList arrayList3 = zj5Var.h;
                arrayList3.clear();
                arrayList3.addAll((ArrayList) obj5);
                zj5Var.n = false;
                za zaVar = zj5Var.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                    return;
                }
                return;
            case 13:
                fk5 fk5Var = (fk5) obj6;
                a7i.q(fk5Var.k);
                fk5Var.i.remove((String) obj5);
                if (fk5Var.m != null) {
                    fk5Var.e(-9223372036854775807L);
                    return;
                }
                return;
            case 14:
                ej4 ej4Var = ((gl5) obj6).c;
                Uri uri = ((gk5) obj5).y;
                nc3 nc3Var = (nc3) ((hk5) ej4Var.b).b.d.get(uri);
                if (nc3Var != null) {
                    nc3Var.e(uri, true);
                    return;
                }
                return;
            case 15:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj5;
                try {
                    taskCompletionSource.setResult(((rp5) obj6).a());
                    return;
                } catch (Exception e) {
                    taskCompletionSource.setException(e);
                    return;
                }
            case 16:
                pm.h3(new b85(((sq5) obj6).h(), (Runnable) obj5, (byte) 17));
                return;
            case 17:
                Runnable runnable2 = (Runnable) obj5;
                le4.O = (SparseArray) obj6;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 18:
                sq5 sq5Var = (sq5) obj6;
                sq5Var.B.add((jq5) obj5);
                pm.h3(new he4(sq5Var, (Object) null, 0, (byte) 4));
                return;
            case 19:
                fq5 fq5Var = (fq5) obj6;
                gq5 gq5Var = fq5Var.a;
                sq5 sq5Var2 = fq5Var.e;
                nq5 nq5Var = new nq5(sq5Var2, gq5Var, (String) obj5);
                gq5Var.t = nq5Var;
                sq5Var2.n.add(nq5Var);
                sq5Var2.R(false);
                return;
            case 20:
                hq5 hq5Var = (hq5) obj6;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj5;
                sq5 sq5Var3 = hq5Var.e;
                zp5 zp5Var = sq5Var3.e;
                gq5 gq5Var2 = hq5Var.c;
                if (bitmapDrawable instanceof a79) {
                    a79 a79Var = (a79) bitmapDrawable;
                    Object obj7 = (Drawable) zp5Var.j(gq5Var2.d);
                    if (obj7 == null) {
                        zp5Var.p(gq5Var2.d, a79Var);
                        obj3 = a79Var;
                    } else {
                        a79Var.y(false);
                        obj3 = obj7;
                    }
                    sq5Var3.D(gq5Var2.d);
                    obj = gq5Var2.d;
                    obj4 = obj3;
                } else if (bitmapDrawable instanceof tn) {
                    tn tnVar = (tn) bitmapDrawable;
                    if (tnVar.r0) {
                        String str4 = gq5Var2.d;
                        ThreadLocal threadLocal = sq5.I;
                        Object u = sq5Var3.u(str4);
                        if (u == null) {
                            zp5Var.p(gq5Var2.d, tnVar);
                            obj2 = tnVar;
                        } else {
                            tnVar.u();
                            obj2 = u;
                        }
                        sq5Var3.D(gq5Var2.d);
                        obj = gq5Var2.d;
                        obj4 = obj2;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else if (qp8.B(bitmapDrawable)) {
                    BitmapDrawable v = sq5Var3.v(gq5Var2.d);
                    if (v == null) {
                        if (gq5Var2.d.endsWith("_f")) {
                            sq5Var3.d.p(gq5Var2.d, bitmapDrawable);
                        } else {
                            if (!gq5Var2.d.endsWith("_isc") && !gq5Var2.d.endsWith("_nocache") && bitmapDrawable.getBitmap().getWidth() <= pm.p * 80.0f && bitmapDrawable.getBitmap().getHeight() <= pm.p * 80.0f) {
                                sq5Var3.b.p(gq5Var2.d, bitmapDrawable);
                            } else if (!gq5Var2.d.endsWith("_nocache")) {
                                sq5Var3.c.p(gq5Var2.d, bitmapDrawable);
                            }
                            i2 = 1;
                        }
                        i3 = i2;
                    } else {
                        pm.A2(bitmapDrawable.getBitmap());
                        bitmapDrawable = v;
                    }
                    if (i3 != 0) {
                        sq5Var3.D(gq5Var2.d);
                        obj4 = gq5Var2.d;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else {
                    obj = null;
                }
                sq5Var3.s.c(new ih4(hq5Var, obj4, obj, (byte) 28), gq5Var2.a ? 1L : 0L);
                return;
            case 21:
                ((rq5) obj6).d.v.remove((String) obj5);
                return;
            case 22:
                hr5 hr5Var = (hr5) obj6;
                Uri uri2 = (Uri) obj5;
                hr5Var.getClass();
                try {
                    LaunchActivity launchActivity = (LaunchActivity) hr5Var.a.getParentActivity();
                    if (launchActivity != 0) {
                        Bundle bundle = new Bundle();
                        if (uri2 != null) {
                            bundle.putParcelable("photoUri", uri2);
                        }
                        ?? eVar = new e(bundle);
                        eVar.e = false;
                        eVar.f = false;
                        eVar.c = hr5Var;
                        launchActivity.u0(eVar);
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    hr5Var.r(false, sq5.H(null, uri2, 800.0f, 800.0f, true), null);
                    return;
                }
            case 23:
                qw5 qw5Var2 = (qw5) obj6;
                TLObject tLObject3 = (TLObject) obj5;
                if (tLObject3 instanceof Vector) {
                    Vector vector = (Vector) tLObject3;
                    if (!vector.objects.isEmpty()) {
                        qw5Var2.l1.put(Long.valueOf(qw5Var2.k1.admin_id), (s8d) vector.objects.get(0));
                        qw5Var2.M1.f();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                bn3 bn3Var = (bn3) obj6;
                if (((jxb) obj5) == null && (jt2Var = (qw5Var = ((lw5) bn3Var.b).c).c2) != null) {
                    kxb kxbVar = qw5Var.k1;
                    vg1 vg1Var = (vg1) jt2Var.b;
                    ArrayList arrayList4 = vg1Var.t0;
                    int size = arrayList4.size();
                    int i5 = vg1Var.I.h;
                    ?? tLObject4 = new TLObject();
                    ?? tLObject5 = new TLObject();
                    tLObject5.invite = kxbVar;
                    tLObject4.action = tLObject5;
                    tLObject4.date = (int) (System.currentTimeMillis() / 1000);
                    tLObject4.user_id = zhf.h(vg1Var.getAccountInstance().a).n;
                    i = ((e) vg1Var).currentAccount;
                    if (new z77(i, (snb) tLObject4, vg1Var.s0, vg1Var.r0, vg1Var.f, vg1Var.X, true).U != na2.y) {
                        vg1Var.W0();
                        int size2 = arrayList4.size() - size;
                        if (size2 > 0) {
                            vg1Var.H0.N = true;
                            tg1 tg1Var = vg1Var.I;
                            tg1Var.p(tg1Var.h, size2);
                            vg1Var.g1();
                        }
                        vg1Var.D0.remove(kxbVar.link);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                n7 n7Var = (n7) obj5;
                ((zw5) obj6).r0(true);
                n7Var.requestFocus();
                pm.h3(new rw5(n7Var, (byte) 1));
                return;
            case 26:
                int i6 = JobInfoSchedulerService.a;
                ((JobInfoSchedulerService) obj6).jobFinished((JobParameters) obj5, false);
                return;
            case 27:
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", ((lqb) obj6).guard_bot_id);
                ((ga2) obj5).presentFragment(new ProfileActivity(bundle2, null));
                return;
            case 28:
                pm.i3(new p11((w06) obj6, (c71) obj5, (byte) 6), 150L);
                return;
            default:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj6;
                languageSelectActivity.e = (ArrayList) obj5;
                languageSelectActivity.c.f();
                return;
        }
    }
}
