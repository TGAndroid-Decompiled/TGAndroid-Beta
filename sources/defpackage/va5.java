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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class va5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public va5(Object obj, Object obj2, byte b) {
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
        c06 c06Var;
        j75 j75Var;
        int i;
        byte b = this.a;
        Object obj4 = null;
        int i2 = 0;
        int i3 = 1;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                ((bb5) obj6).l((TL_wallet.walletStakingInfo) obj5);
                return;
            case 1:
                mk7.w1(((uc5) obj6).a).d4((y1d) obj5, false);
                return;
            case 2:
                hd5 hd5Var = (hd5) obj6;
                ts7 ts7Var = (ts7) obj5;
                if (!hd5Var.e) {
                    ts7Var.f0 = true;
                    Runnable runnable = hd5Var.g;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ArrayList arrayList = (ArrayList) obj5;
                ArrayList arrayList2 = ((og5) obj6).Q3;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    if (((nh5) arrayList2.get(i4)).x != null) {
                        arrayList.remove(((nh5) arrayList2.get(i4)).x);
                    }
                }
                while (i2 < arrayList.size()) {
                    pe2 pe2Var = (pe2) arrayList.get(i2);
                    if (pe2Var.a.self) {
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, pe2Var.b);
                        }
                    } else if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().removeRemoteSink(pe2Var.a, pe2Var.b);
                    }
                    i2++;
                }
                return;
            case 4:
                og5 og5Var = (og5) obj6;
                ex7.f(og5Var.m1.a).k(78, 6, ((TLRPC.TL_error) obj5).text);
                og5Var.dismiss();
                return;
            case 5:
                ((GroupCallMessagesController) obj6).lambda$sendCallMessage$5((String) obj5);
                return;
            case 6:
                nh5 nh5Var = (nh5) obj6;
                Bitmap bitmap = (Bitmap) obj5;
                HashMap hashMap = nh5Var.J.h;
                pe2 pe2Var2 = nh5Var.x;
                boolean z = pe2Var2.b;
                u3c u3cVar = pe2Var2.a;
                if (z) {
                    str = u3cVar.presentationEndpoint;
                } else {
                    str = u3cVar.videoEndpoint;
                }
                hashMap.put(str, bitmap);
                return;
            case 7:
                nh5 nh5Var2 = (nh5) obj5;
                ((hi5) obj6).getClass();
                nh5Var2.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setListener(new lh5(nh5Var2, (byte) 4)).setDuration(150L).start();
                return;
            case 8:
                ((ek5) obj6).o0((TLRPC.TL_error) obj5);
                return;
            case 9:
                TLObject tLObject = (TLObject) obj5;
                ek5 ek5Var = ((ak5) obj6).a.h;
                if (tLObject != null) {
                    ek5Var.q0((TLRPC.TL_messages_stickerSet) tLObject);
                    return;
                } else {
                    ek5Var.q0(null);
                    return;
                }
            case 10:
                ak5 ak5Var = (ak5) obj6;
                String str2 = (String) obj5;
                bk5 bk5Var = ak5Var.a;
                bk5Var.e = str2;
                ?? tLMethod2 = new TLMethod();
                ?? tLObject2 = new TLObject();
                tLMethod2.stickerset = tLObject2;
                tLObject2.short_name = str2;
                bk5Var.c = bk5Var.h.getConnectionsManager().sendRequest(tLMethod2, new j04(ak5Var, str2, (byte) 11), 66);
                return;
            case 11:
                dk5 dk5Var = (dk5) obj6;
                String str3 = (String) obj5;
                dk5Var.h = str3;
                ek5 ek5Var2 = dk5Var.r;
                if (ek5Var2.R) {
                    ?? tLMethod3 = new TLMethod();
                    tLMethod3.q = str3;
                    tLMethod = tLMethod3;
                } else {
                    ?? tLMethod4 = new TLMethod();
                    tLMethod4.q = str3;
                    tLMethod = tLMethod4;
                }
                dk5Var.n = ek5Var2.getConnectionsManager().sendRequest(tLMethod, new oe5(dk5Var, str3, str3, (byte) 1), 66);
                return;
            case 12:
                dn5 dn5Var = (dn5) ((co0) obj6).c;
                ArrayList arrayList3 = dn5Var.h;
                arrayList3.clear();
                arrayList3.addAll((ArrayList) obj5);
                dn5Var.n = false;
                xa xaVar = dn5Var.a;
                if (xaVar != null) {
                    xaVar.j3.O(true);
                    return;
                }
                return;
            case 13:
                jn5 jn5Var = (jn5) obj6;
                wyh.q(jn5Var.k);
                jn5Var.i.remove((String) obj5);
                if (jn5Var.m != null) {
                    jn5Var.e(-9223372036854775807L);
                    return;
                }
                return;
            case 14:
                be3 be3Var = ((ko5) obj6).c;
                Uri uri = ((kn5) obj5).y;
                ee3 ee3Var = (ee3) ((ln5) be3Var.b).b.d.get(uri);
                if (ee3Var != null) {
                    ee3Var.e(uri, true);
                    return;
                }
                return;
            case 15:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj5;
                try {
                    taskCompletionSource.setResult(((ys5) obj6).a());
                    return;
                } catch (Exception e) {
                    taskCompletionSource.setException(e);
                    return;
                }
            case 16:
                nm.h3(new va5(((zt5) obj6).h(), (Runnable) obj5, (byte) 17));
                return;
            case 17:
                Runnable runnable2 = (Runnable) obj5;
                pg4.O = (SparseArray) obj6;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 18:
                zt5 zt5Var = (zt5) obj6;
                zt5Var.B.add((qt5) obj5);
                nm.h3(new lg4(zt5Var, (Object) null, 0, (byte) 4));
                return;
            case 19:
                mt5 mt5Var = (mt5) obj6;
                nt5 nt5Var = mt5Var.a;
                zt5 zt5Var2 = mt5Var.e;
                ut5 ut5Var = new ut5(zt5Var2, nt5Var, (String) obj5);
                nt5Var.t = ut5Var;
                zt5Var2.n.add(ut5Var);
                zt5Var2.R(false);
                return;
            case 20:
                ot5 ot5Var = (ot5) obj6;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj5;
                zt5 zt5Var3 = ot5Var.e;
                gt5 gt5Var = zt5Var3.e;
                nt5 nt5Var2 = ot5Var.c;
                if (bitmapDrawable instanceof ic9) {
                    ic9 ic9Var = (ic9) bitmapDrawable;
                    Object obj7 = (Drawable) gt5Var.j(nt5Var2.d);
                    if (obj7 == null) {
                        gt5Var.p(nt5Var2.d, ic9Var);
                        obj3 = ic9Var;
                    } else {
                        ic9Var.y(false);
                        obj3 = obj7;
                    }
                    zt5Var3.D(nt5Var2.d);
                    obj = nt5Var2.d;
                    obj4 = obj3;
                } else if (bitmapDrawable instanceof rn) {
                    rn rnVar = (rn) bitmapDrawable;
                    if (rnVar.r0) {
                        String str4 = nt5Var2.d;
                        ThreadLocal threadLocal = zt5.I;
                        Object u = zt5Var3.u(str4);
                        if (u == null) {
                            gt5Var.p(nt5Var2.d, rnVar);
                            obj2 = rnVar;
                        } else {
                            rnVar.u();
                            obj2 = u;
                        }
                        zt5Var3.D(nt5Var2.d);
                        obj = nt5Var2.d;
                        obj4 = obj2;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else if (nu8.B(bitmapDrawable)) {
                    BitmapDrawable v = zt5Var3.v(nt5Var2.d);
                    if (v == null) {
                        if (nt5Var2.d.endsWith("_f")) {
                            zt5Var3.d.p(nt5Var2.d, bitmapDrawable);
                        } else {
                            if (!nt5Var2.d.endsWith("_isc") && !nt5Var2.d.endsWith("_nocache") && bitmapDrawable.getBitmap().getWidth() <= nm.p * 80.0f && bitmapDrawable.getBitmap().getHeight() <= nm.p * 80.0f) {
                                zt5Var3.b.p(nt5Var2.d, bitmapDrawable);
                            } else if (!nt5Var2.d.endsWith("_nocache")) {
                                zt5Var3.c.p(nt5Var2.d, bitmapDrawable);
                            }
                            i2 = 1;
                        }
                        i3 = i2;
                    } else {
                        nm.A2(bitmapDrawable.getBitmap());
                        bitmapDrawable = v;
                    }
                    if (i3 != 0) {
                        zt5Var3.D(nt5Var2.d);
                        obj4 = nt5Var2.d;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else {
                    obj = null;
                }
                zt5Var3.s.c(new oj4(ot5Var, obj4, obj, (byte) 28), nt5Var2.a ? 1L : 0L);
                return;
            case 21:
                ((yt5) obj6).d.v.remove((String) obj5);
                return;
            case 22:
                qu5 qu5Var = (qu5) obj6;
                Uri uri2 = (Uri) obj5;
                qu5Var.getClass();
                try {
                    LaunchActivity launchActivity = (LaunchActivity) qu5Var.a.getParentActivity();
                    if (launchActivity != 0) {
                        Bundle bundle = new Bundle();
                        if (uri2 != null) {
                            bundle.putParcelable("photoUri", uri2);
                        }
                        ?? eVar = new e(bundle);
                        eVar.e = false;
                        eVar.f = false;
                        eVar.c = qu5Var;
                        launchActivity.u0(eVar);
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    qu5Var.r(false, zt5.H(null, uri2, 800.0f, 800.0f, true), null);
                    return;
                }
            case 23:
                c06 c06Var2 = (c06) obj6;
                TLObject tLObject3 = (TLObject) obj5;
                if (tLObject3 instanceof Vector) {
                    Vector vector = (Vector) tLObject3;
                    if (!vector.objects.isEmpty()) {
                        c06Var2.l1.put(Long.valueOf(c06Var2.k1.admin_id), (k2d) vector.objects.get(0));
                        c06Var2.M1.f();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                wz5 wz5Var = (wz5) obj6;
                if (((TLRPC.TL_error) obj5) == null && (j75Var = (c06Var = wz5Var.a.c).c2) != null) {
                    o2c o2cVar = c06Var.k1;
                    kh1 kh1Var = (kh1) j75Var.b;
                    ArrayList arrayList4 = kh1Var.t0;
                    int size = arrayList4.size();
                    int i5 = kh1Var.I.h;
                    ?? tLObject4 = new TLObject();
                    ?? tLObject5 = new TLObject();
                    tLObject5.invite = o2cVar;
                    tLObject4.action = tLObject5;
                    tLObject4.date = (int) (System.currentTimeMillis() / 1000);
                    tLObject4.user_id = t9f.h(kh1Var.getAccountInstance().a).n;
                    i = ((e) kh1Var).currentAccount;
                    if (new dc7(i, (lub) tLObject4, kh1Var.s0, kh1Var.r0, kh1Var.f, kh1Var.X, true).U != vb2.y) {
                        kh1Var.W0();
                        int size2 = arrayList4.size() - size;
                        if (size2 > 0) {
                            kh1Var.H0.N = true;
                            ih1 ih1Var = kh1Var.I;
                            ih1Var.p(ih1Var.h, size2);
                            kh1Var.g1();
                        }
                        kh1Var.D0.remove(o2cVar.link);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                l7 l7Var = (l7) obj5;
                ((l06) obj6).s0(true);
                l7Var.requestFocus();
                nm.h3(new d06(l7Var, (byte) 1));
                return;
            case 26:
                int i6 = JobInfoSchedulerService.a;
                ((JobInfoSchedulerService) obj6).jobFinished((JobParameters) obj5, false);
                return;
            case 27:
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", ((dxb) obj6).guard_bot_id);
                ((ob2) obj5).presentFragment(new ProfileActivity(bundle2, null));
                return;
            case 28:
                nm.i3(new a21((h46) obj6, (o71) obj5, (byte) 6), 150L);
                return;
            default:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj6;
                languageSelectActivity.e = (ArrayList) obj5;
                languageSelectActivity.c.f();
                return;
        }
    }
}
