package defpackage;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.View;
import android.view.Window;
import androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeoutException;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class n4a implements cl, jg7, ly0, cha, b78, p3b, vs7, tf7, fda, hw1, qo8, ql1, fi5, xt2, i73, c93, o60 {
    public static n4a c;
    public static final o4a d = new o4a(0, 0, 0, false, false);
    public static final Object e = new Object();
    public static volatile n4a f;
    public final byte a;
    public Object b;

    public n4a(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.b = new CopyOnWriteArrayList();
                return;
            case 12:
                this.b = new LongSparseArray();
                return;
            default:
                this.b = new ab7[kl.values().length];
                return;
        }
    }

    public static synchronized n4a V() {
        n4a n4aVar;
        synchronized (n4a.class) {
            n4aVar = c;
            if (n4aVar == null) {
                n4aVar = new n4a((byte) 0, false);
                c = n4aVar;
            }
        }
        return n4aVar;
    }

    public static n4a W(Context context) {
        n4a n4aVar;
        synchronized (e) {
            if (f == null) {
                Context applicationContext = context.getApplicationContext();
                n4a n4aVar2 = new n4a((byte) 1, false);
                ct4 ct4Var = new ct4((byte) 11);
                ct4Var.b = applicationContext;
                ct4Var.c = applicationContext.getContentResolver();
                n4aVar2.b = ct4Var;
                f = n4aVar2;
            }
            n4aVar = f;
        }
        return n4aVar;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        switch (this.a) {
            case 2:
                a1 a1Var = (a1) this.b;
                a1Var.i1(i, i2, z);
                a1Var.dismiss();
                return;
            default:
                cn.h3(new cf(this, i, (byte) 7), 50L);
                return;
        }
    }

    @Override
    public final void D(boolean z) {
        ((hbd) this.b).setEditPillHidden(z);
    }

    @Override
    public final void E() {
        int i;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        x82 x82Var = chatAttachAlertPhotoLayout.T;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        a52 a52Var = chatAttachAlertPhotoLayout.d;
        if (!a52Var.m() && !a52Var.o()) {
            i = 3;
        } else {
            i = 4;
        }
        chatAttachAlertPhotoLayout.c1 = i;
        bo9 fastScroll = x82Var.getFastScroll();
        if (fastScroll.getAlpha() > 0.0f) {
            chatAttachAlertPhotoLayout.f0(0.0f);
            chatAttachAlertPhotoLayout.J1.addListener(new v5(this, fastScroll, (byte) 16));
        } else {
            fastScroll.setIsVisible(false);
        }
        chatAttachAlertPhotoLayout.g0();
        int childCount = x82Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = x82Var.getChildAt(i2);
            if (childAt instanceof yo8) {
                childAt.setClipToOutline(false);
            }
        }
        x82Var.invalidate();
        chatAttachAlertPhotoLayout.o();
    }

    @Override
    public final void F() {
        ((ChatAttachAlertPhotoLayout) this.b).T.P0(true);
    }

    @Override
    public final void G(qf7 qf7Var, uf7 uf7Var) {
        kg1 kg1Var = (kg1) this.b;
        Handler handler = kg1Var.f;
        jg1 jg1Var = null;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = kg1Var.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                if (qf7Var == ((jg1) arrayList.get(i)).b) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        if (i2 < arrayList.size()) {
            jg1Var = (jg1) arrayList.get(i2);
        }
        handler.postAtTime(new ig1(this, jg1Var, uf7Var, qf7Var), qf7Var, SystemClock.uptimeMillis() + 200);
    }

    @Override
    public final void H(RectF rectF) {
        ((hbd) this.b).l(rectF);
    }

    @Override
    public final int I(Object obj) {
        if (obj instanceof u25) {
            r25 r25Var = ((ChatAttachAlertPhotoLayout) this.b).o1;
            if (r25Var != null) {
                u25 u25Var = (u25) obj;
                u25[] u25VarArr = r25Var.e;
                for (int i = 0; i < u25VarArr.length; i++) {
                    u25 u25Var2 = u25VarArr[i];
                    if (u25Var2 == u25Var || u25Var2.d(u25Var)) {
                        return ChatAttachAlertPhotoLayout.U1.size() + i;
                    }
                }
                return Integer.MIN_VALUE;
            }
            return Integer.MIN_VALUE;
        }
        int indexOf = ChatAttachAlertPhotoLayout.U1.indexOf(obj);
        if (indexOf >= 0) {
            return indexOf;
        }
        return Integer.MIN_VALUE;
    }

    public final void J(dm0 dm0Var, cm0 cm0Var) {
        iz4 iz4Var = (iz4) this.b;
        if (iz4Var == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
        } else if (iz4Var.P()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
        } else {
            iz4 iz4Var2 = (iz4) this.b;
            wl0 wl0Var = (wl0) iz4Var2.D("androidx.biometric.BiometricFragment");
            if (wl0Var == null) {
                wl0Var = new wl0();
                eg0 eg0Var = new eg0(iz4Var2);
                eg0Var.f(0, wl0Var, "androidx.biometric.BiometricFragment");
                eg0Var.e(true, true);
                iz4Var2.A(true);
                iz4Var2.E();
            }
            hy4 k = wl0Var.k();
            if (k == null) {
                Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
                return;
            }
            wl0Var.p0.d = dm0Var;
            int a = sge.a(dm0Var, cm0Var);
            if (Build.VERSION.SDK_INT < 30 && a == 15 && cm0Var == null) {
                wl0Var.p0.e = o5f.a();
            } else {
                wl0Var.p0.e = cm0Var;
            }
            boolean R = wl0Var.R();
            hm0 hm0Var = wl0Var.p0;
            if (R) {
                hm0Var.i = wl0Var.q(2131689577);
            } else {
                hm0Var.i = null;
            }
            if (wl0Var.R() && new am0(new zl0(k)).a(255) != 0) {
                wl0Var.p0.l = true;
                wl0Var.T();
            } else if (wl0Var.p0.n) {
                wl0Var.o0.postDelayed(new vl0(wl0Var), 600L);
            } else {
                wl0Var.Y();
            }
        }
    }

    @Override
    public final void K(ii5 ii5Var) {
        int i;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        w42 w42Var = chatAttachAlertPhotoLayout.f1;
        n92 n92Var = chatAttachAlertPhotoLayout.V;
        n92Var.b();
        boolean z = n92Var.e;
        boolean z2 = false;
        if (z && chatAttachAlertPhotoLayout.j1) {
            i = cn.M(56.0f);
        } else {
            i = 0;
        }
        boolean z3 = chatAttachAlertPhotoLayout.E1;
        int max = Math.max(0, n92Var.s - n92Var.r);
        if (z && !chatAttachAlertPhotoLayout.j1) {
            z2 = true;
        }
        int paddingBottom = chatAttachAlertPhotoLayout.T.getPaddingBottom();
        ii5Var.j = z2;
        ii5Var.k = z3;
        ii5Var.l = max;
        ii5Var.m = i;
        ii5Var.n = paddingBottom;
        int i2 = ii5Var.a;
        while (i2 <= ii5Var.b) {
            w42Var.b(chatAttachAlertPhotoLayout.g1, cn.M(2.0f), i2, chatAttachAlertPhotoLayout.s0(i2));
            int i3 = w42Var.c;
            int i4 = w42Var.b;
            int i5 = w42Var.d;
            int i6 = w42Var.a;
            int i7 = i2;
            ii5Var.p(i7, i3, i3, i4, i5, ds1.i(i6, 1, i4, i3 * i6), chatAttachAlertPhotoLayout.y0(i2, i3, chatAttachAlertPhotoLayout.h1));
            i2 = i7 + 1;
        }
    }

    @Override
    public final void L() {
        try {
            Intent intent = new Intent();
            intent.setType("video/*");
            intent.setAction("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.sizeLimit", 2097152000L);
            Intent intent2 = new Intent("android.intent.action.PICK");
            intent2.setType("image/*");
            Intent createChooser = Intent.createChooser(intent2, null);
            createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent});
            ((yx1) this.b).startActivityForResult(createChooser, 1);
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
    }

    @Override
    public final float M() {
        int topScrollOffset;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        topScrollOffset = chatAttachAlertPhotoLayout.getTopScrollOffset();
        return topScrollOffset + chatAttachAlertPhotoLayout.d1.c.m;
    }

    @Override
    public final float N() {
        return y50.d(9.66f, zi0.h(((da1) this.b).T), 0);
    }

    @Override
    public final View O() {
        return (hbd) this.b;
    }

    @Override
    public final boolean P(qf7 qf7Var) {
        switch (this.a) {
            case 3:
                e9 e9Var = (e9) this.b;
                if (qf7Var != e9Var.c) {
                    uf7 uf7Var = ((hyb) qf7Var).A;
                    jg7 jg7Var = e9Var.e;
                    if (jg7Var != null) {
                        return jg7Var.P(qf7Var);
                    }
                }
                return false;
            default:
                Window.Callback callback = ((cr) this.b).f.getCallback();
                if (callback != null) {
                    callback.onMenuOpened(108, qf7Var);
                    return true;
                }
                return true;
        }
    }

    @Override
    public final void Q(sye syeVar) {
        ab7 ab7Var = ((FfmpegAudioRenderer) this.b).N;
        Handler handler = (Handler) ab7Var.b;
        if (handler != null) {
            handler.post(new f60(ab7Var, syeVar, (byte) 1));
        }
    }

    @Override
    public final int R() {
        return ((da1) this.b).U;
    }

    @Override
    public final int S() {
        return ((ChatAttachAlertPhotoLayout) this.b).a1;
    }

    @Override
    public final void T(int i, boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        a52 a52Var = chatAttachAlertPhotoLayout.d;
        n92 n92Var = chatAttachAlertPhotoLayout.V;
        x82 x82Var = chatAttachAlertPhotoLayout.T;
        if (z) {
            int i2 = i - chatAttachAlertPhotoLayout.c1;
            SharedPreferences.Editor edit = pq7.f1().edit();
            if (i2 == 0) {
                edit.remove("attachGridColumnsChange");
            } else {
                edit.putInt("attachGridColumnsChange", i2);
            }
            edit.apply();
        }
        int childCount = x82Var.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = x82Var.getChildAt(i3);
            if ((childAt instanceof yo8) && (childAt.getTag() instanceof Integer)) {
                n92Var.L((yo8) childAt, ((Integer) childAt.getTag()).intValue());
            }
        }
        if (n92Var.b() > 30 && a52Var.V0) {
            chatAttachAlertPhotoLayout.f0(1.0f);
        }
        chatAttachAlertPhotoLayout.W0();
        chatAttachAlertPhotoLayout.l0();
        a52Var.q1(chatAttachAlertPhotoLayout, 0);
        chatAttachAlertPhotoLayout.h0();
        x82Var.invalidate();
        chatAttachAlertPhotoLayout.o();
        chatAttachAlertPhotoLayout.T0();
    }

    public final LongSparseArray U(long j, long j2) {
        LongSparseArray longSparseArray = (LongSparseArray) ((LongSparseArray) this.b).get(j);
        if (longSparseArray == null) {
            return null;
        }
        return (LongSparseArray) longSparseArray.get(j2);
    }

    public final boolean X(bc7 bc7Var) {
        ct4 ct4Var = (ct4) this.b;
        ec7 ec7Var = bc7Var.a;
        ct4Var.getClass();
        int i = ec7Var.c;
        String str = ec7Var.a;
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 != 23 || !str.equals("android.media.session.MediaController")) {
                ApplicationInfo applicationInfo = ((Context) ct4Var.b).getPackageManager().getApplicationInfo(str, 0);
                if (applicationInfo != null) {
                    if (i2 < 28) {
                        i = applicationInfo.uid;
                    }
                    if (i != 1000 && i != Process.myUid() && !ct4Var.f0(ec7Var, "android.permission.STATUS_BAR_SERVICE") && !ct4Var.f0(ec7Var, "android.permission.MEDIA_CONTENT_CONTROL")) {
                        String string = Settings.Secure.getString((ContentResolver) ct4Var.c, "enabled_notification_listeners");
                        if (string != null) {
                            for (String str2 : string.split(":")) {
                                ComponentName unflattenFromString = ComponentName.unflattenFromString(str2);
                                if (unflattenFromString != null && unflattenFromString.getPackageName().equals(str)) {
                                    return true;
                                }
                            }
                        }
                    } else {
                        return true;
                    }
                }
                return false;
            }
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            j3e.b("MediaSessionManager", "Package " + str + " doesn't exist");
            return false;
        }
    }

    @Override
    public final void Y() {
        ((FfmpegAudioRenderer) this.b).u();
    }

    @Override
    public final boolean Y0(int i, View view) {
        return false;
    }

    public final void Z(long j) {
        boolean z;
        wg3 wg3Var = (wg3) this.b;
        ye4 ye4Var = wg3Var.o;
        if (j < 0 && j != -9223372036854775807L) {
            z = false;
        } else {
            z = true;
        }
        alf.f(z);
        ye4Var.b = j;
        coc cocVar = wg3Var.q;
        cocVar.getClass();
        cocVar.e();
        cocVar.i.d(null, 4, 0, 0).b();
    }

    public final void a0(lf1 lf1Var, Thread thread, Throwable th) {
        v33 v33Var = (v33) this.b;
        synchronized (v33Var) {
            String str = "Handling uncaught exception \"" + th + "\" from thread " + thread.getName();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
            z3f.a();
            try {
                try {
                    pyc.a(((g53) v33Var.e.b).b(new t33(v33Var, System.currentTimeMillis(), th, thread, lf1Var)));
                } catch (TimeoutException unused) {
                    Log.e("FirebaseCrashlytics", "Cannot send reports. Timed out while fetching settings.", null);
                }
            } catch (Exception e2) {
                Log.e("FirebaseCrashlytics", "Error handling uncaught exception", e2);
            }
        }
    }

    @Override
    public final void b(Object obj) {
        v53 v53Var = (v53) obj;
        v53Var.getClass();
        zd1 zd1Var = (zd1) this.b;
        if (zd1Var.r() instanceof q28) {
            zd1Var.resumeWith(new tv9(v53Var));
        }
    }

    @Override
    public final void b0(Exception exc) {
        j3e.e("DecoderAudioRenderer", "Audio sink error", exc);
        ab7 ab7Var = ((FfmpegAudioRenderer) this.b).N;
        Handler handler = (Handler) ab7Var.b;
        if (handler != null) {
            handler.post(new c60(ab7Var, exc, (byte) 1));
        }
    }

    @Override
    public final int c(View view) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        return ((ChatAttachAlertPhotoLayout) this.b).b1(view);
    }

    public final void c0(long j, long j2, long j3, Object obj) {
        LongSparseArray longSparseArray = (LongSparseArray) this.b;
        LongSparseArray longSparseArray2 = (LongSparseArray) longSparseArray.get(j);
        if (longSparseArray2 == null) {
            longSparseArray2 = new LongSparseArray();
            longSparseArray.put(j, longSparseArray2);
        }
        LongSparseArray longSparseArray3 = (LongSparseArray) longSparseArray2.get(j2);
        if (longSparseArray3 == null) {
            longSparseArray3 = new LongSparseArray();
            longSparseArray2.put(j2, longSparseArray3);
        }
        longSparseArray3.get(j3);
        longSparseArray3.put(j3, obj);
    }

    @Override
    public final void close() {
        ((ct2) this.b).finishFragment();
    }

    @Override
    public final void d(int i, boolean z) {
        xj1 xj1Var = ((vj1) this.b).f;
        xj1Var.H = i;
        xj1Var.d(true);
    }

    @Override
    public final void d0() {
        ((FfmpegAudioRenderer) this.b).e0 = true;
    }

    public final Object e0(long j, long j2, long j3) {
        LongSparseArray longSparseArray;
        LongSparseArray longSparseArray2 = (LongSparseArray) ((LongSparseArray) this.b).get(j);
        if (longSparseArray2 == null || (longSparseArray = (LongSparseArray) longSparseArray2.get(j2)) == null) {
            return null;
        }
        Object obj = longSparseArray.get(j3);
        longSparseArray.remove(j3);
        return obj;
    }

    @Override
    public final void f(qf7 qf7Var, boolean z) {
        switch (this.a) {
            case 3:
                if (qf7Var instanceof hyb) {
                    ((hyb) qf7Var).z.k().c(false);
                }
                jg7 jg7Var = ((e9) this.b).e;
                if (jg7Var != null) {
                    jg7Var.f(qf7Var, z);
                    return;
                }
                return;
            default:
                ((cr) this.b).g(qf7Var);
                return;
        }
    }

    @Override
    public final int f0() {
        return 0;
    }

    @Override
    public final boolean g() {
        int topScrollOffset;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        vp9 N = chatAttachAlertPhotoLayout.T.N(0);
        if (N != null) {
            int top = N.a.getTop();
            topScrollOffset = chatAttachAlertPhotoLayout.getTopScrollOffset();
            if (top > topScrollOffset) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final CharSequence getContentDescription() {
        a50 a50Var = (a50) this.b;
        return xo6.a0("AccDescrPlayerDuration", null, 2131754801, xo6.G(a50Var.v2 / 60, "Minutes", new Object[0]) + ' ' + xo6.G(a50Var.v2 % 60, "Seconds", new Object[0]), xo6.G(a50Var.w2 / 60, "Minutes", new Object[0]) + ' ' + xo6.G(a50Var.w2 % 60, "Seconds", new Object[0]));
    }

    @Override
    public final void h(int i) {
        ab7 ab7Var = ((FfmpegAudioRenderer) this.b).N;
        Handler handler = (Handler) ab7Var.b;
        if (handler != null) {
            handler.post(new cf(ab7Var, i, (byte) 5));
        }
    }

    @Override
    public final void h0(sye syeVar) {
        ab7 ab7Var = ((FfmpegAudioRenderer) this.b).N;
        Handler handler = (Handler) ab7Var.b;
        if (handler != null) {
            handler.post(new f60(ab7Var, syeVar, (byte) 0));
        }
    }

    @Override
    public final void i(qf7 qf7Var, uf7 uf7Var) {
        ((kg1) this.b).f.removeCallbacksAndMessages(qf7Var);
    }

    @Override
    public final void j(boolean z) {
        ab7 ab7Var = ((FfmpegAudioRenderer) this.b).N;
        Handler handler = (Handler) ab7Var.b;
        if (handler != null) {
            handler.post(new gwc((byte) 3, ab7Var, z));
        }
    }

    @Override
    public final void k1(Object obj) {
        wl0 wl0Var = (wl0) this.b;
        if (((Boolean) obj).booleanValue()) {
            if (wl0Var.S()) {
                wl0Var.X(wl0Var.q(2131689614));
            }
            hm0 hm0Var = wl0Var.p0;
            if (!hm0Var.l) {
                Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
            } else {
                Executor executor = hm0Var.b;
                if (executor == null) {
                    executor = new ul0((byte) 1);
                }
                executor.execute(new nl0(wl0Var, (byte) 0));
            }
            hm0 hm0Var2 = wl0Var.p0;
            px7 px7Var = hm0Var2.s;
            if (px7Var == null) {
                px7Var = new px7();
                hm0Var2.s = px7Var;
            }
            hm0.f(px7Var, Boolean.FALSE);
        }
    }

    @Override
    public final void l(long j) {
        FfmpegAudioRenderer ffmpegAudioRenderer = (FfmpegAudioRenderer) this.b;
        ffmpegAudioRenderer.l0 = true;
        ab7 ab7Var = ffmpegAudioRenderer.N;
        Handler handler = (Handler) ab7Var.b;
        if (handler != null) {
            handler.post(new jv(ab7Var, j, (byte) 2));
        }
    }

    @Override
    public final void n(boolean z, float f2) {
        if (z) {
            MediaController.x().f0(MediaController.x().y0, f2);
        }
        fi7 fi7Var = MediaController.x().y0;
        if (fi7Var != null && fi7Var.U3()) {
            ((a50) this.b).S0(fi7Var, false);
        }
    }

    @Override
    public final Object o(int i) {
        if (i >= 0) {
            ArrayList arrayList = ChatAttachAlertPhotoLayout.U1;
            int size = arrayList.size();
            if (i < size) {
                return arrayList.get(i);
            }
            int i2 = i - size;
            r25 r25Var = ((ChatAttachAlertPhotoLayout) this.b).o1;
            if (r25Var != null) {
                u25[] u25VarArr = r25Var.e;
                if (i2 < u25VarArr.length) {
                    return u25VarArr[i2];
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void onResult(Object obj) {
        d63 d63Var = (d63) obj;
        d63Var.getClass();
        zd1 zd1Var = (zd1) this.b;
        if (zd1Var.r() instanceof q28) {
            zd1Var.resumeWith(d63Var);
        }
    }

    @Override
    public final void p(boolean z) {
        ob1 ob1Var = (ob1) this.b;
        ob1Var.finishFragment();
        if (ob1.o0(ob1Var) != null && ob1.p0(ob1Var).getFragmentStack().size() >= 2) {
            e eVar = (e) ob1.r0(ob1Var).getFragmentStack().get(ob1.q0(ob1Var).getFragmentStack().size() - 2);
            if (eVar instanceof yx1) {
                ((yx1) eVar).q6(ob1Var.T, ob1Var.U + 86400, z);
                return;
            }
            return;
        }
        yx1 yx1Var = ob1Var.R;
        if (yx1Var != null) {
            yx1Var.q6(ob1Var.T, ob1Var.U + 86400, z);
        }
    }

    @Override
    public final void q(long j) {
        ((ct2) this.b).presentFragment(yx1.na(j));
    }

    @Override
    public final void q0() {
        ((s83) this.b).e.invalidate();
    }

    @Override
    public final void r() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ((ChatAttachAlertPhotoLayout) this.b).T0();
    }

    @Override
    public final void s(boolean z) {
        fp0 fp0Var = ((da1) this.b).X;
        if (fp0Var != null && fp0Var.f != z) {
            fp0Var.a(z, true);
        }
    }

    @Override
    public final void t() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        chatAttachAlertPhotoLayout.W0();
        chatAttachAlertPhotoLayout.o();
    }

    @Override
    public final void u(String str) {
        ((yx1) ((aq0) this.b).c).za(str, false);
    }

    @Override
    public final void v(float f2, float f3, int i, int i2) {
        int i3;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        n92 n92Var = chatAttachAlertPhotoLayout.V;
        n92Var.b();
        int i4 = chatAttachAlertPhotoLayout.a1;
        boolean z = n92Var.f;
        chatAttachAlertPhotoLayout.a1 = i;
        n92Var.b();
        boolean z2 = n92Var.f;
        w42 w42Var = chatAttachAlertPhotoLayout.b1;
        w42Var.b(chatAttachAlertPhotoLayout.g1, cn.M(2.0f), i, chatAttachAlertPhotoLayout.s0(i));
        chatAttachAlertPhotoLayout.Z0 = w42Var.c;
        w52 w52Var = chatAttachAlertPhotoLayout.U;
        w52Var.x1(i);
        int i5 = w42Var.d;
        int i6 = w42Var.e;
        x82 x82Var = chatAttachAlertPhotoLayout.T;
        if (x82Var.getPaddingLeft() != i5 || x82Var.getPaddingRight() != i6) {
            x82Var.setPadding(i5, x82Var.getPaddingTop(), i6, x82Var.getPaddingBottom());
        }
        if (i4 != i) {
            if (z) {
                if (z2) {
                    n92Var.j(i4, i);
                } else {
                    n92Var.s(i4);
                }
            } else if (z2) {
                n92Var.i(i);
            }
        }
        int y0 = chatAttachAlertPhotoLayout.y0(i, chatAttachAlertPhotoLayout.Z0, chatAttachAlertPhotoLayout.h1);
        if (y0 != chatAttachAlertPhotoLayout.b0) {
            chatAttachAlertPhotoLayout.b0 = y0;
            n92Var.g(n92Var.b() - 1);
        }
        boolean z3 = n92Var.e;
        if (i2 >= 0) {
            i3 = (z3 ? 1 : 0) + (chatAttachAlertPhotoLayout.E1 ? 1 : 0) + i2;
        } else if (i2 <= -3) {
            i3 = (z3 ? 1 : 0) + ((-3) - i2);
        } else {
            f3 = f2 - chatAttachAlertPhotoLayout.d1.c.m;
            i3 = 0;
        }
        if (i3 > 0 && z2 && i3 >= i) {
            i3++;
        }
        w52Var.g1(i3, Math.round(f3) - x82Var.getPaddingTop());
    }

    @Override
    public final void w0(long j, int i, long j2) {
        ab7 ab7Var = ((FfmpegAudioRenderer) this.b).N;
        Handler handler = (Handler) ab7Var.b;
        if (handler != null) {
            handler.post(new e60(ab7Var, i, j, j2, (byte) 0));
        }
    }

    @Override
    public final boolean x(float f2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        x82 x82Var = chatAttachAlertPhotoLayout.T;
        if (chatAttachAlertPhotoLayout.K0 && !chatAttachAlertPhotoLayout.k1 && chatAttachAlertPhotoLayout.o1 != null && chatAttachAlertPhotoLayout.g1 > 0 && !chatAttachAlertPhotoLayout.q0 && !chatAttachAlertPhotoLayout.s0 && !chatAttachAlertPhotoLayout.f0) {
            a52 a52Var = chatAttachAlertPhotoLayout.d;
            if (!a52Var.Q && a52Var.K1 == chatAttachAlertPhotoLayout && a52Var.L1 == null && x82Var.getTranslationY() == 0.0f && !x82Var.getFastScroll().n && !x82Var.getFastScroll().p0 && !PhotoViewer.r0().W0()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void y() {
        boolean z;
        ct2 ct2Var = (ct2) this.b;
        fp0 fp0Var = ct2Var.a;
        yt2 yt2Var = ct2Var.w;
        if (yt2Var.n && yt2Var.l == 0) {
            z = true;
        } else {
            z = false;
        }
        fp0Var.a(z, true);
        ct2Var.d.j3.O(true);
    }

    @Override
    public final void z() {
        ((FfmpegAudioRenderer) this.b).k0 = true;
    }

    @Override
    public final void C() {
    }

    @Override
    public final void a1() {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void s0() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void A(int i) {
    }

    @Override
    public final void F0(boolean z) {
    }

    @Override
    public final void U0(boolean z) {
    }

    @Override
    public final void a(float f2) {
    }

    @Override
    public final void k(ArrayList arrayList) {
    }

    @Override
    public final void m(boolean z, boolean z2) {
    }

    public n4a(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public n4a(byte b, boolean z) {
        this.a = b;
    }

    public n4a(LaunchActivity launchActivity, Executor executor, mhe mheVar) {
        this.a = (byte) 11;
        if (launchActivity == null) {
            wo6.j("FragmentActivity must not be null.");
            throw null;
        } else if (executor != null) {
            iz4 s = launchActivity.s();
            hm0 hm0Var = (hm0) new r39((hy4) launchActivity).x(hm0.class);
            this.b = s;
            hm0Var.b = executor;
            hm0Var.c = mheVar;
        } else {
            wo6.j("Executor must not be null.");
            throw null;
        }
    }
}
