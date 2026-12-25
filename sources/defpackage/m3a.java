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
public final class m3a implements cl, uf7, ky0, cga, n68, p2b, hs7, ef7, fca, fw1, qn8, ol1, bi5, vt2, g73, a93, o60 {
    public static m3a c;
    public static final n3a d = new n3a(0, 0, 0, false, false);
    public static final Object e = new Object();
    public static volatile m3a f;
    public final byte a;
    public Object b;

    public m3a(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.b = new CopyOnWriteArrayList();
                return;
            case 12:
                this.b = new LongSparseArray();
                return;
            default:
                this.b = new la7[kl.values().length];
                return;
        }
    }

    public static synchronized m3a V() {
        m3a m3aVar;
        synchronized (m3a.class) {
            m3aVar = c;
            if (m3aVar == null) {
                m3aVar = new m3a((byte) 0, false);
                c = m3aVar;
            }
        }
        return m3aVar;
    }

    public static m3a W(Context context) {
        m3a m3aVar;
        synchronized (e) {
            if (f == null) {
                Context applicationContext = context.getApplicationContext();
                m3a m3aVar2 = new m3a((byte) 1, false);
                at4 at4Var = new at4((byte) 11);
                at4Var.b = applicationContext;
                at4Var.c = applicationContext.getContentResolver();
                m3aVar2.b = at4Var;
                f = m3aVar2;
            }
            m3aVar = f;
        }
        return m3aVar;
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
        ((x9d) this.b).setEditPillHidden(z);
    }

    @Override
    public final void E() {
        int i;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        v82 v82Var = chatAttachAlertPhotoLayout.T;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        y42 y42Var = chatAttachAlertPhotoLayout.d;
        if (!y42Var.m() && !y42Var.o()) {
            i = 3;
        } else {
            i = 4;
        }
        chatAttachAlertPhotoLayout.c1 = i;
        bn9 fastScroll = v82Var.getFastScroll();
        if (fastScroll.getAlpha() > 0.0f) {
            chatAttachAlertPhotoLayout.f0(0.0f);
            chatAttachAlertPhotoLayout.J1.addListener(new v5(this, fastScroll, (byte) 16));
        } else {
            fastScroll.setIsVisible(false);
        }
        chatAttachAlertPhotoLayout.g0();
        int childCount = v82Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = v82Var.getChildAt(i2);
            if (childAt instanceof yn8) {
                childAt.setClipToOutline(false);
            }
        }
        v82Var.invalidate();
        chatAttachAlertPhotoLayout.o();
    }

    @Override
    public final void F() {
        ((ChatAttachAlertPhotoLayout) this.b).T.P0(true);
    }

    @Override
    public final void G(bf7 bf7Var, ff7 ff7Var) {
        ig1 ig1Var = (ig1) this.b;
        Handler handler = ig1Var.f;
        hg1 hg1Var = null;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = ig1Var.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                if (bf7Var == ((hg1) arrayList.get(i)).b) {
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
            hg1Var = (hg1) arrayList.get(i2);
        }
        handler.postAtTime(new gg1(this, hg1Var, ff7Var, bf7Var), bf7Var, SystemClock.uptimeMillis() + 200);
    }

    @Override
    public final void H(RectF rectF) {
        ((x9d) this.b).l(rectF);
    }

    @Override
    public final int I(Object obj) {
        if (obj instanceof s25) {
            p25 p25Var = ((ChatAttachAlertPhotoLayout) this.b).o1;
            if (p25Var != null) {
                s25 s25Var = (s25) obj;
                s25[] s25VarArr = p25Var.e;
                for (int i = 0; i < s25VarArr.length; i++) {
                    s25 s25Var2 = s25VarArr[i];
                    if (s25Var2 == s25Var || s25Var2.d(s25Var)) {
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
        gz4 gz4Var = (gz4) this.b;
        if (gz4Var == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
        } else if (gz4Var.P()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
        } else {
            gz4 gz4Var2 = (gz4) this.b;
            wl0 wl0Var = (wl0) gz4Var2.D("androidx.biometric.BiometricFragment");
            if (wl0Var == null) {
                wl0Var = new wl0();
                eg0 eg0Var = new eg0(gz4Var2);
                eg0Var.f(0, wl0Var, "androidx.biometric.BiometricFragment");
                eg0Var.e(true, true);
                gz4Var2.A(true);
                gz4Var2.E();
            }
            fy4 k = wl0Var.k();
            if (k == null) {
                Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
                return;
            }
            wl0Var.p0.d = dm0Var;
            int a = mfe.a(dm0Var, cm0Var);
            if (Build.VERSION.SDK_INT < 30 && a == 15 && cm0Var == null) {
                wl0Var.p0.e = n4f.a();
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
    public final void K(ei5 ei5Var) {
        int i;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        u42 u42Var = chatAttachAlertPhotoLayout.f1;
        l92 l92Var = chatAttachAlertPhotoLayout.V;
        l92Var.b();
        boolean z = l92Var.e;
        boolean z2 = false;
        if (z && chatAttachAlertPhotoLayout.j1) {
            i = cn.M(56.0f);
        } else {
            i = 0;
        }
        boolean z3 = chatAttachAlertPhotoLayout.E1;
        int max = Math.max(0, l92Var.s - l92Var.r);
        if (z && !chatAttachAlertPhotoLayout.j1) {
            z2 = true;
        }
        int paddingBottom = chatAttachAlertPhotoLayout.T.getPaddingBottom();
        ei5Var.j = z2;
        ei5Var.k = z3;
        ei5Var.l = max;
        ei5Var.m = i;
        ei5Var.n = paddingBottom;
        int i2 = ei5Var.a;
        while (i2 <= ei5Var.b) {
            u42Var.b(chatAttachAlertPhotoLayout.g1, cn.M(2.0f), i2, chatAttachAlertPhotoLayout.s0(i2));
            int i3 = u42Var.c;
            int i4 = u42Var.b;
            int i5 = u42Var.d;
            int i6 = u42Var.a;
            int i7 = i2;
            ei5Var.p(i7, i3, i3, i4, i5, bs1.i(i6, 1, i4, i3 * i6), chatAttachAlertPhotoLayout.y0(i2, i3, chatAttachAlertPhotoLayout.h1));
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
            ((wx1) this.b).startActivityForResult(createChooser, 1);
        } catch (Exception e2) {
            rk4.g(e2, true);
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
        return y50.d(9.66f, zi0.h(((ba1) this.b).T), 0);
    }

    @Override
    public final View O() {
        return (x9d) this.b;
    }

    @Override
    public final boolean P(bf7 bf7Var) {
        switch (this.a) {
            case 3:
                e9 e9Var = (e9) this.b;
                if (bf7Var != e9Var.c) {
                    ff7 ff7Var = ((cxb) bf7Var).A;
                    uf7 uf7Var = e9Var.e;
                    if (uf7Var != null) {
                        return uf7Var.P(bf7Var);
                    }
                }
                return false;
            default:
                Window.Callback callback = ((cr) this.b).f.getCallback();
                if (callback != null) {
                    callback.onMenuOpened(108, bf7Var);
                    return true;
                }
                return true;
        }
    }

    @Override
    public final void Q(jxe jxeVar) {
        la7 la7Var = ((FfmpegAudioRenderer) this.b).N;
        Handler handler = (Handler) la7Var.b;
        if (handler != null) {
            handler.post(new f60(la7Var, jxeVar, (byte) 1));
        }
    }

    @Override
    public final int R() {
        return ((ba1) this.b).U;
    }

    @Override
    public final int S() {
        return ((ChatAttachAlertPhotoLayout) this.b).a1;
    }

    @Override
    public final void T(int i, boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        y42 y42Var = chatAttachAlertPhotoLayout.d;
        l92 l92Var = chatAttachAlertPhotoLayout.V;
        v82 v82Var = chatAttachAlertPhotoLayout.T;
        if (z) {
            int i2 = i - chatAttachAlertPhotoLayout.c1;
            SharedPreferences.Editor edit = cq7.g1().edit();
            if (i2 == 0) {
                edit.remove("attachGridColumnsChange");
            } else {
                edit.putInt("attachGridColumnsChange", i2);
            }
            edit.apply();
        }
        int childCount = v82Var.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = v82Var.getChildAt(i3);
            if ((childAt instanceof yn8) && (childAt.getTag() instanceof Integer)) {
                l92Var.L((yn8) childAt, ((Integer) childAt.getTag()).intValue());
            }
        }
        if (l92Var.b() > 30 && y42Var.V0) {
            chatAttachAlertPhotoLayout.f0(1.0f);
        }
        chatAttachAlertPhotoLayout.W0();
        chatAttachAlertPhotoLayout.l0();
        y42Var.q1(chatAttachAlertPhotoLayout, 0);
        chatAttachAlertPhotoLayout.h0();
        v82Var.invalidate();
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

    public final boolean X(mb7 mb7Var) {
        at4 at4Var = (at4) this.b;
        pb7 pb7Var = mb7Var.a;
        at4Var.getClass();
        int i = pb7Var.c;
        String str = pb7Var.a;
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 != 23 || !str.equals("android.media.session.MediaController")) {
                ApplicationInfo applicationInfo = ((Context) at4Var.b).getPackageManager().getApplicationInfo(str, 0);
                if (applicationInfo != null) {
                    if (i2 < 28) {
                        i = applicationInfo.uid;
                    }
                    if (i != 1000 && i != Process.myUid() && !at4Var.e0(pb7Var, "android.permission.STATUS_BAR_SERVICE") && !at4Var.e0(pb7Var, "android.permission.MEDIA_CONTENT_CONTROL")) {
                        String string = Settings.Secure.getString((ContentResolver) at4Var.c, "enabled_notification_listeners");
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
            b2e.b("MediaSessionManager", "Package " + str + " doesn't exist");
            return false;
        }
    }

    @Override
    public final boolean X0(int i, View view) {
        return false;
    }

    @Override
    public final void Y() {
        ((FfmpegAudioRenderer) this.b).u();
    }

    public final void Z(long j) {
        boolean z;
        ug3 ug3Var = (ug3) this.b;
        we4 we4Var = ug3Var.o;
        if (j < 0 && j != -9223372036854775807L) {
            z = false;
        } else {
            z = true;
        }
        tjf.f(z);
        we4Var.b = j;
        umc umcVar = ug3Var.q;
        umcVar.getClass();
        umcVar.e();
        umcVar.i.d(null, 4, 0, 0).b();
    }

    public final void a0(jf1 jf1Var, Thread thread, Throwable th) {
        t33 t33Var = (t33) this.b;
        synchronized (t33Var) {
            String str = "Handling uncaught exception \"" + th + "\" from thread " + thread.getName();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
            a3f.a();
            try {
                try {
                    hxc.a(((e53) t33Var.e.b).b(new r33(t33Var, System.currentTimeMillis(), th, thread, jf1Var)));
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
        t53 t53Var = (t53) obj;
        t53Var.getClass();
        xd1 xd1Var = (xd1) this.b;
        if (xd1Var.r() instanceof d28) {
            xd1Var.resumeWith(new tu9(t53Var));
        }
    }

    @Override
    public final void b0(Exception exc) {
        b2e.e("DecoderAudioRenderer", "Audio sink error", exc);
        la7 la7Var = ((FfmpegAudioRenderer) this.b).N;
        Handler handler = (Handler) la7Var.b;
        if (handler != null) {
            handler.post(new c60(la7Var, exc, (byte) 1));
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
        ((at2) this.b).finishFragment();
    }

    @Override
    public final void d(int i, boolean z) {
        vj1 vj1Var = ((tj1) this.b).f;
        vj1Var.H = i;
        vj1Var.d(true);
    }

    @Override
    public final void d0() {
        ((FfmpegAudioRenderer) this.b).e0 = true;
    }

    @Override
    public final int e0() {
        return 0;
    }

    @Override
    public final void f(bf7 bf7Var, boolean z) {
        switch (this.a) {
            case 3:
                if (bf7Var instanceof cxb) {
                    ((cxb) bf7Var).z.k().c(false);
                }
                uf7 uf7Var = ((e9) this.b).e;
                if (uf7Var != null) {
                    uf7Var.f(bf7Var, z);
                    return;
                }
                return;
            default:
                ((cr) this.b).g(bf7Var);
                return;
        }
    }

    public final Object f0(long j, long j2, long j3) {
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
    public final boolean g() {
        int topScrollOffset;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        vo9 N = chatAttachAlertPhotoLayout.T.N(0);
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
    public final void g0(jxe jxeVar) {
        la7 la7Var = ((FfmpegAudioRenderer) this.b).N;
        Handler handler = (Handler) la7Var.b;
        if (handler != null) {
            handler.post(new f60(la7Var, jxeVar, (byte) 0));
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        a50 a50Var = (a50) this.b;
        return uo6.a0("AccDescrPlayerDuration", null, 2131754801, uo6.G(a50Var.v2 / 60, "Minutes", new Object[0]) + ' ' + uo6.G(a50Var.v2 % 60, "Seconds", new Object[0]), uo6.G(a50Var.w2 / 60, "Minutes", new Object[0]) + ' ' + uo6.G(a50Var.w2 % 60, "Seconds", new Object[0]));
    }

    @Override
    public final void h(int i) {
        la7 la7Var = ((FfmpegAudioRenderer) this.b).N;
        Handler handler = (Handler) la7Var.b;
        if (handler != null) {
            handler.post(new cf(la7Var, i, (byte) 5));
        }
    }

    @Override
    public final void i(bf7 bf7Var, ff7 ff7Var) {
        ((ig1) this.b).f.removeCallbacksAndMessages(bf7Var);
    }

    @Override
    public final void j(boolean z) {
        la7 la7Var = ((FfmpegAudioRenderer) this.b).N;
        Handler handler = (Handler) la7Var.b;
        if (handler != null) {
            handler.post(new xuc((byte) 3, la7Var, z));
        }
    }

    @Override
    public final void j1(Object obj) {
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
            bx7 bx7Var = hm0Var2.s;
            if (bx7Var == null) {
                bx7Var = new bx7();
                hm0Var2.s = bx7Var;
            }
            hm0.f(bx7Var, Boolean.FALSE);
        }
    }

    @Override
    public final void l(long j) {
        FfmpegAudioRenderer ffmpegAudioRenderer = (FfmpegAudioRenderer) this.b;
        ffmpegAudioRenderer.l0 = true;
        la7 la7Var = ffmpegAudioRenderer.N;
        Handler handler = (Handler) la7Var.b;
        if (handler != null) {
            handler.post(new jv(la7Var, j, (byte) 2));
        }
    }

    @Override
    public final void n(boolean z, float f2) {
        if (z) {
            MediaController.x().f0(MediaController.x().y0, f2);
        }
        qh7 qh7Var = MediaController.x().y0;
        if (qh7Var != null && qh7Var.U3()) {
            ((a50) this.b).S0(qh7Var, false);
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
            p25 p25Var = ((ChatAttachAlertPhotoLayout) this.b).o1;
            if (p25Var != null) {
                s25[] s25VarArr = p25Var.e;
                if (i2 < s25VarArr.length) {
                    return s25VarArr[i2];
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void onResult(Object obj) {
        b63 b63Var = (b63) obj;
        b63Var.getClass();
        xd1 xd1Var = (xd1) this.b;
        if (xd1Var.r() instanceof d28) {
            xd1Var.resumeWith(b63Var);
        }
    }

    @Override
    public final void p(boolean z) {
        mb1 mb1Var = (mb1) this.b;
        mb1Var.finishFragment();
        if (mb1.o0(mb1Var) != null && mb1.p0(mb1Var).getFragmentStack().size() >= 2) {
            e eVar = (e) mb1.r0(mb1Var).getFragmentStack().get(mb1.q0(mb1Var).getFragmentStack().size() - 2);
            if (eVar instanceof wx1) {
                ((wx1) eVar).q6(mb1Var.T, mb1Var.U + 86400, z);
                return;
            }
            return;
        }
        wx1 wx1Var = mb1Var.R;
        if (wx1Var != null) {
            wx1Var.q6(mb1Var.T, mb1Var.U + 86400, z);
        }
    }

    @Override
    public final void p0() {
        ((q83) this.b).e.invalidate();
    }

    @Override
    public final void q(long j) {
        ((at2) this.b).presentFragment(wx1.oa(j));
    }

    @Override
    public final void r() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ((ChatAttachAlertPhotoLayout) this.b).T0();
    }

    @Override
    public final void s(boolean z) {
        ep0 ep0Var = ((ba1) this.b).X;
        if (ep0Var != null && ep0Var.f != z) {
            ep0Var.a(z, true);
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
        ((wx1) ((zp0) this.b).c).Aa(str, false);
    }

    @Override
    public final void v(float f2, float f3, int i, int i2) {
        int i3;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        l92 l92Var = chatAttachAlertPhotoLayout.V;
        l92Var.b();
        int i4 = chatAttachAlertPhotoLayout.a1;
        boolean z = l92Var.f;
        chatAttachAlertPhotoLayout.a1 = i;
        l92Var.b();
        boolean z2 = l92Var.f;
        u42 u42Var = chatAttachAlertPhotoLayout.b1;
        u42Var.b(chatAttachAlertPhotoLayout.g1, cn.M(2.0f), i, chatAttachAlertPhotoLayout.s0(i));
        chatAttachAlertPhotoLayout.Z0 = u42Var.c;
        u52 u52Var = chatAttachAlertPhotoLayout.U;
        u52Var.x1(i);
        int i5 = u42Var.d;
        int i6 = u42Var.e;
        v82 v82Var = chatAttachAlertPhotoLayout.T;
        if (v82Var.getPaddingLeft() != i5 || v82Var.getPaddingRight() != i6) {
            v82Var.setPadding(i5, v82Var.getPaddingTop(), i6, v82Var.getPaddingBottom());
        }
        if (i4 != i) {
            if (z) {
                if (z2) {
                    l92Var.j(i4, i);
                } else {
                    l92Var.s(i4);
                }
            } else if (z2) {
                l92Var.i(i);
            }
        }
        int y0 = chatAttachAlertPhotoLayout.y0(i, chatAttachAlertPhotoLayout.Z0, chatAttachAlertPhotoLayout.h1);
        if (y0 != chatAttachAlertPhotoLayout.b0) {
            chatAttachAlertPhotoLayout.b0 = y0;
            l92Var.g(l92Var.b() - 1);
        }
        boolean z3 = l92Var.e;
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
        u52Var.g1(i3, Math.round(f3) - v82Var.getPaddingTop());
    }

    @Override
    public final void v0(long j, int i, long j2) {
        la7 la7Var = ((FfmpegAudioRenderer) this.b).N;
        Handler handler = (Handler) la7Var.b;
        if (handler != null) {
            handler.post(new e60(la7Var, i, j, j2, (byte) 0));
        }
    }

    @Override
    public final boolean x(float f2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        v82 v82Var = chatAttachAlertPhotoLayout.T;
        if (chatAttachAlertPhotoLayout.K0 && !chatAttachAlertPhotoLayout.k1 && chatAttachAlertPhotoLayout.o1 != null && chatAttachAlertPhotoLayout.g1 > 0 && !chatAttachAlertPhotoLayout.q0 && !chatAttachAlertPhotoLayout.s0 && !chatAttachAlertPhotoLayout.f0) {
            y42 y42Var = chatAttachAlertPhotoLayout.d;
            if (!y42Var.Q && y42Var.K1 == chatAttachAlertPhotoLayout && y42Var.L1 == null && v82Var.getTranslationY() == 0.0f && !v82Var.getFastScroll().n && !v82Var.getFastScroll().p0 && !PhotoViewer.r0().W0()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void y() {
        boolean z;
        at2 at2Var = (at2) this.b;
        ep0 ep0Var = at2Var.a;
        wt2 wt2Var = at2Var.w;
        if (wt2Var.n && wt2Var.l == 0) {
            z = true;
        } else {
            z = false;
        }
        ep0Var.a(z, true);
        at2Var.d.j3.O(true);
    }

    @Override
    public final void z() {
        ((FfmpegAudioRenderer) this.b).k0 = true;
    }

    @Override
    public final void C() {
    }

    @Override
    public final void Z0() {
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
    public final void E0(boolean z) {
    }

    @Override
    public final void T0(boolean z) {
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

    public m3a(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public m3a(byte b, boolean z) {
        this.a = b;
    }

    public m3a(LaunchActivity launchActivity, Executor executor, gge ggeVar) {
        this.a = (byte) 11;
        if (launchActivity == null) {
            to6.k("FragmentActivity must not be null.");
            throw null;
        } else if (executor != null) {
            gz4 s = launchActivity.s();
            hm0 hm0Var = (hm0) new r29((fy4) launchActivity).x(hm0.class);
            this.b = s;
            hm0Var.b = executor;
            hm0Var.c = ggeVar;
        } else {
            to6.k("Executor must not be null.");
            throw null;
        }
    }
}
