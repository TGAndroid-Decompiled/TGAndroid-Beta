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
        b06 b06Var;
        i75 i75Var;
        int i;
        byte b = this.a;
        Object obj4 = null;
        int i2 = 0;
        int i3 = 1;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                ((za5) obj6).l((TL_wallet.walletStakingInfo) obj5);
                return;
            case 1:
                gj7.w1(((sc5) obj6).a).f4((ezc) obj5, false);
                return;
            case 2:
                fd5 fd5Var = (fd5) obj6;
                or7 or7Var = (or7) obj5;
                if (!fd5Var.e) {
                    or7Var.f0 = true;
                    Runnable runnable = fd5Var.g;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ArrayList arrayList = (ArrayList) obj5;
                ArrayList arrayList2 = ((mg5) obj6).Q3;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    if (((lh5) arrayList2.get(i4)).x != null) {
                        arrayList.remove(((lh5) arrayList2.get(i4)).x);
                    }
                }
                while (i2 < arrayList.size()) {
                    oe2 oe2Var = (oe2) arrayList.get(i2);
                    if (oe2Var.a.self) {
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, oe2Var.b);
                        }
                    } else if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().removeRemoteSink(oe2Var.a, oe2Var.b);
                    }
                    i2++;
                }
                return;
            case 4:
                mg5 mg5Var = (mg5) obj6;
                yv7.f(mg5Var.m1.a).k(78, 6, ((TLRPC.TL_error) obj5).text);
                mg5Var.dismiss();
                return;
            case 5:
                ((GroupCallMessagesController) obj6).lambda$sendCallMessage$5((String) obj5);
                return;
            case 6:
                lh5 lh5Var = (lh5) obj6;
                Bitmap bitmap = (Bitmap) obj5;
                HashMap hashMap = lh5Var.J.h;
                oe2 oe2Var2 = lh5Var.x;
                boolean z = oe2Var2.b;
                d1c d1cVar = oe2Var2.a;
                if (z) {
                    str = d1cVar.presentationEndpoint;
                } else {
                    str = d1cVar.videoEndpoint;
                }
                hashMap.put(str, bitmap);
                return;
            case 7:
                lh5 lh5Var2 = (lh5) obj5;
                ((fi5) obj6).getClass();
                lh5Var2.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setListener(new jh5(lh5Var2, (byte) 4)).setDuration(150L).start();
                return;
            case 8:
                ((ck5) obj6).o0((TLRPC.TL_error) obj5);
                return;
            case 9:
                TLObject tLObject = (TLObject) obj5;
                ck5 ck5Var = ((yj5) obj6).a.h;
                if (tLObject != null) {
                    ck5Var.q0((TLRPC.TL_messages_stickerSet) tLObject);
                    return;
                } else {
                    ck5Var.q0(null);
                    return;
                }
            case 10:
                yj5 yj5Var = (yj5) obj6;
                String str2 = (String) obj5;
                zj5 zj5Var = yj5Var.a;
                zj5Var.e = str2;
                ?? tLMethod2 = new TLMethod();
                ?? tLObject2 = new TLObject();
                tLMethod2.stickerset = tLObject2;
                tLObject2.short_name = str2;
                zj5Var.c = zj5Var.h.getConnectionsManager().sendRequest(tLMethod2, new i04(yj5Var, str2, (byte) 11), 66);
                return;
            case 11:
                bk5 bk5Var = (bk5) obj6;
                String str3 = (String) obj5;
                bk5Var.h = str3;
                ck5 ck5Var2 = bk5Var.r;
                if (ck5Var2.R) {
                    ?? tLMethod3 = new TLMethod();
                    tLMethod3.q = str3;
                    tLMethod = tLMethod3;
                } else {
                    ?? tLMethod4 = new TLMethod();
                    tLMethod4.q = str3;
                    tLMethod = tLMethod4;
                }
                bk5Var.n = ck5Var2.getConnectionsManager().sendRequest(tLMethod, new me5(bk5Var, str3, str3, (byte) 1), 66);
                return;
            case 12:
                bn5 bn5Var = (bn5) ((co0) obj6).c;
                ArrayList arrayList3 = bn5Var.h;
                arrayList3.clear();
                arrayList3.addAll((ArrayList) obj5);
                bn5Var.n = false;
                xa xaVar = bn5Var.a;
                if (xaVar != null) {
                    xaVar.j3.O(true);
                    return;
                }
                return;
            case 13:
                hn5 hn5Var = (hn5) obj6;
                evh.q(hn5Var.k);
                hn5Var.i.remove((String) obj5);
                if (hn5Var.m != null) {
                    hn5Var.e(-9223372036854775807L);
                    return;
                }
                return;
            case 14:
                ae3 ae3Var = ((io5) obj6).c;
                Uri uri = ((in5) obj5).y;
                de3 de3Var = (de3) ((jn5) ae3Var.b).b.d.get(uri);
                if (de3Var != null) {
                    de3Var.e(uri, true);
                    return;
                }
                return;
            case 15:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj5;
                try {
                    taskCompletionSource.setResult(((ws5) obj6).a());
                    return;
                } catch (Exception e) {
                    taskCompletionSource.setException(e);
                    return;
                }
            case 16:
                nm.h3(new va5(((xt5) obj6).h(), (Runnable) obj5, (byte) 17));
                return;
            case 17:
                Runnable runnable2 = (Runnable) obj5;
                og4.O = (SparseArray) obj6;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 18:
                xt5 xt5Var = (xt5) obj6;
                xt5Var.B.add((ot5) obj5);
                nm.h3(new kg4(xt5Var, (Object) null, 0, (byte) 4));
                return;
            case 19:
                kt5 kt5Var = (kt5) obj6;
                lt5 lt5Var = kt5Var.a;
                xt5 xt5Var2 = kt5Var.e;
                st5 st5Var = new st5(xt5Var2, lt5Var, (String) obj5);
                lt5Var.t = st5Var;
                xt5Var2.n.add(st5Var);
                xt5Var2.R(false);
                return;
            case 20:
                mt5 mt5Var = (mt5) obj6;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj5;
                xt5 xt5Var3 = mt5Var.e;
                et5 et5Var = xt5Var3.e;
                lt5 lt5Var2 = mt5Var.c;
                if (bitmapDrawable instanceof pa9) {
                    pa9 pa9Var = (pa9) bitmapDrawable;
                    Object obj7 = (Drawable) et5Var.j(lt5Var2.d);
                    if (obj7 == null) {
                        et5Var.p(lt5Var2.d, pa9Var);
                        obj3 = pa9Var;
                    } else {
                        pa9Var.y(false);
                        obj3 = obj7;
                    }
                    xt5Var3.D(lt5Var2.d);
                    obj = lt5Var2.d;
                    obj4 = obj3;
                } else if (bitmapDrawable instanceof rn) {
                    rn rnVar = (rn) bitmapDrawable;
                    if (rnVar.r0) {
                        String str4 = lt5Var2.d;
                        ThreadLocal threadLocal = xt5.I;
                        Object u = xt5Var3.u(str4);
                        if (u == null) {
                            et5Var.p(lt5Var2.d, rnVar);
                            obj2 = rnVar;
                        } else {
                            rnVar.u();
                            obj2 = u;
                        }
                        xt5Var3.D(lt5Var2.d);
                        obj = lt5Var2.d;
                        obj4 = obj2;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else if (vs8.B(bitmapDrawable)) {
                    BitmapDrawable v = xt5Var3.v(lt5Var2.d);
                    if (v == null) {
                        if (lt5Var2.d.endsWith("_f")) {
                            xt5Var3.d.p(lt5Var2.d, bitmapDrawable);
                        } else {
                            if (!lt5Var2.d.endsWith("_isc") && !lt5Var2.d.endsWith("_nocache") && bitmapDrawable.getBitmap().getWidth() <= nm.p * 80.0f && bitmapDrawable.getBitmap().getHeight() <= nm.p * 80.0f) {
                                xt5Var3.b.p(lt5Var2.d, bitmapDrawable);
                            } else if (!lt5Var2.d.endsWith("_nocache")) {
                                xt5Var3.c.p(lt5Var2.d, bitmapDrawable);
                            }
                            i2 = 1;
                        }
                        i3 = i2;
                    } else {
                        nm.A2(bitmapDrawable.getBitmap());
                        bitmapDrawable = v;
                    }
                    if (i3 != 0) {
                        xt5Var3.D(lt5Var2.d);
                        obj4 = lt5Var2.d;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else {
                    obj = null;
                }
                xt5Var3.s.c(new rj4(mt5Var, obj4, obj, (byte) 27), lt5Var2.a ? 1L : 0L);
                return;
            case 21:
                ((wt5) obj6).d.v.remove((String) obj5);
                return;
            case 22:
                ou5 ou5Var = (ou5) obj6;
                Uri uri2 = (Uri) obj5;
                ou5Var.getClass();
                try {
                    LaunchActivity launchActivity = (LaunchActivity) ou5Var.a.getParentActivity();
                    if (launchActivity != 0) {
                        Bundle bundle = new Bundle();
                        if (uri2 != null) {
                            bundle.putParcelable("photoUri", uri2);
                        }
                        ?? eVar = new e(bundle);
                        eVar.e = false;
                        eVar.f = false;
                        eVar.c = ou5Var;
                        launchActivity.u0(eVar);
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    ou5Var.r(false, xt5.H(null, uri2, 800.0f, 800.0f, true), null);
                    return;
                }
            case 23:
                b06 b06Var2 = (b06) obj6;
                TLObject tLObject3 = (TLObject) obj5;
                if (tLObject3 instanceof Vector) {
                    Vector vector = (Vector) tLObject3;
                    if (!vector.objects.isEmpty()) {
                        b06Var2.l1.put(Long.valueOf(b06Var2.k1.admin_id), (qzc) vector.objects.get(0));
                        b06Var2.M1.f();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                vz5 vz5Var = (vz5) obj6;
                if (((TLRPC.TL_error) obj5) == null && (i75Var = (b06Var = vz5Var.a.c).c2) != null) {
                    xzb xzbVar = b06Var.k1;
                    jh1 jh1Var = (jh1) i75Var.b;
                    ArrayList arrayList4 = jh1Var.t0;
                    int size = arrayList4.size();
                    int i5 = jh1Var.I.h;
                    ?? tLObject4 = new TLObject();
                    ?? tLObject5 = new TLObject();
                    tLObject5.invite = xzbVar;
                    tLObject4.action = tLObject5;
                    tLObject4.date = (int) (System.currentTimeMillis() / 1000);
                    tLObject4.user_id = b6f.h(jh1Var.getAccountInstance().a).n;
                    i = ((e) jh1Var).currentAccount;
                    if (new xa7(i, (dsb) tLObject4, jh1Var.s0, jh1Var.r0, jh1Var.f, jh1Var.X, true).U != ub2.y) {
                        jh1Var.W0();
                        int size2 = arrayList4.size() - size;
                        if (size2 > 0) {
                            jh1Var.H0.N = true;
                            hh1 hh1Var = jh1Var.I;
                            hh1Var.p(hh1Var.h, size2);
                            jh1Var.g1();
                        }
                        jh1Var.D0.remove(xzbVar.link);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                l7 l7Var = (l7) obj5;
                ((k06) obj6).s0(true);
                l7Var.requestFocus();
                nm.h3(new c06(l7Var, (byte) 1));
                return;
            case 26:
                int i6 = JobInfoSchedulerService.a;
                ((JobInfoSchedulerService) obj6).jobFinished((JobParameters) obj5, false);
                return;
            case 27:
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", ((vub) obj6).guard_bot_id);
                ((nb2) obj5).presentFragment(new ProfileActivity(bundle2, null));
                return;
            case 28:
                nm.i3(new z11((g46) obj6, (n71) obj5, (byte) 6), 150L);
                return;
            default:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj6;
                languageSelectActivity.e = (ArrayList) obj5;
                languageSelectActivity.c.f();
                return;
        }
    }
}
