package defpackage;

import android.app.Application;
import android.app.Notification;
import android.app.Person;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.graphics.drawable.Icon;
import android.icu.text.DecimalFormatSymbols;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.StrictMode;
import android.provider.Settings;
import android.text.PrecomputedText;
import android.view.DisplayCutout;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public abstract class up {
    public static boolean a;
    public static AtomicInteger b;
    public static boolean c;
    public static int d;
    public static re1 e;
    public static String f;
    public static int g;
    public static Boolean h;

    public static void A(TextView textView, int i) {
        textView.setFirstBaselineToTopHeight(i);
    }

    public static void B(boolean z) {
        BasePendingResult basePendingResult;
        BasePendingResult basePendingResult2;
        ie9 f2 = f();
        if (f2 != null && z != f2.m()) {
            AtomicInteger atomicInteger = b;
            if (atomicInteger == null) {
                atomicInteger = new AtomicInteger(0);
                b = atomicInteger;
            }
            atomicInteger.incrementAndGet();
            if (z) {
                z6i.e("Must be called from the main thread.");
                if (!f2.w()) {
                    basePendingResult2 = ie9.t();
                } else {
                    sjg sjgVar = new sjg(f2, (byte) 6);
                    ie9.x(sjgVar);
                    basePendingResult2 = sjgVar;
                }
                basePendingResult2.b(new pe1((byte) 0));
                return;
            }
            z6i.e("Must be called from the main thread.");
            if (!f2.w()) {
                basePendingResult = ie9.t();
            } else {
                sjg sjgVar2 = new sjg(f2, (byte) 5);
                ie9.x(sjgVar2);
                basePendingResult = sjgVar2;
            }
            basePendingResult.b(new pe1((byte) 1));
        }
    }

    public static void C(Notification.Action.Builder builder, int i) {
        builder.setSemanticAction(i);
    }

    public static void D(float f2) {
        BasePendingResult basePendingResult;
        ie9 f3 = f();
        if (f3 == null) {
            return;
        }
        AtomicInteger atomicInteger = b;
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
            b = atomicInteger;
        }
        atomicInteger.incrementAndGet();
        double d2 = f2;
        z6i.e("Must be called from the main thread.");
        if (!f3.w()) {
            basePendingResult = ie9.t();
        } else {
            lpg lpgVar = new lpg(f3, d2, (byte) 1);
            ie9.x(lpgVar);
            basePendingResult = lpgVar;
        }
        basePendingResult.b(new pe1((byte) 4));
    }

    public static void E(float f2) {
        BasePendingResult basePendingResult;
        ie9 f3 = f();
        if (f3 == null) {
            return;
        }
        AtomicInteger atomicInteger = b;
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
            b = atomicInteger;
        }
        atomicInteger.incrementAndGet();
        double d2 = f2;
        z6i.e("Must be called from the main thread.");
        if (!f3.w()) {
            basePendingResult = ie9.t();
        } else {
            lpg lpgVar = new lpg(f3, d2, (byte) 0);
            ie9.x(lpgVar);
            basePendingResult = lpgVar;
        }
        basePendingResult.b(new pe1((byte) 2));
    }

    public static boolean F(ViewConfiguration viewConfiguration) {
        return viewConfiguration.shouldShowMenuShortcutsWhenKeyboardPresent();
    }

    public static void G() {
        AtomicInteger atomicInteger;
        long a2;
        boolean m;
        y37 e2;
        boolean z = a;
        if (!z) {
            PhotoViewer.q0().t2();
        } else if (z) {
            MediaController x = MediaController.x();
            if (x.y0 != null) {
                x.K1 = true;
                if (x() && ((atomicInteger = b) == null || atomicInteger.get() <= 0)) {
                    ie9 f2 = f();
                    if (f2 == null) {
                        a2 = -1;
                    } else {
                        a2 = f2.a();
                    }
                    long z2 = x.z(x.y0);
                    if (z2 >= 0 && a2 >= 0 && Math.abs(z2 - a2) > 1000) {
                        x.g0(x.y0, a2);
                    }
                    ie9 f3 = f();
                    if (f3 == null) {
                        m = false;
                    } else if (!a) {
                        m = !f3.l();
                    } else {
                        m = f3.m();
                    }
                    z77 z77Var = x.y0;
                    if (m) {
                        x.Q(z77Var);
                    } else {
                        x.P(z77Var, true);
                    }
                    ie9 f4 = f();
                    float f5 = 1.0f;
                    if (f4 != null && (e2 = f4.e()) != null) {
                        f5 = (float) e2.d;
                    }
                    x.k0(true, f5);
                }
                x.l0();
                x.K1 = false;
            }
        }
    }

    public static void H(long j) {
        long a2;
        if (j >= 0) {
            ie9 f2 = f();
            if (f2 == null) {
                a2 = -1;
            } else {
                a2 = f2.a();
            }
            if (a2 != -1 && Math.abs(a2 - j) <= 1500) {
                return;
            }
            z(j);
        }
    }

    public static Person I(kc8 kc8Var) {
        Person.Builder name = new Person.Builder().setName(kc8Var.a);
        IconCompat iconCompat = kc8Var.b;
        Icon icon = null;
        if (iconCompat != null) {
            icon = m0i.a(iconCompat, null);
        }
        return name.setIcon(icon).setUri(kc8Var.c).setKey(kc8Var.d).setBot(kc8Var.e).setImportant(kc8Var.f).build();
    }

    public static boolean J() {
        Boolean bool = h;
        if (bool == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                bool = Boolean.valueOf(Process.isIsolated());
            } else {
                try {
                    Object invoke = Process.class.getDeclaredMethod("isIsolated", null).invoke(null, null);
                    Object[] objArr = new Object[0];
                    if (invoke != null) {
                        bool = (Boolean) invoke;
                    } else {
                        throw new RuntimeException(ani.a("expected a non-null reference", objArr));
                    }
                } catch (ReflectiveOperationException unused) {
                    bool = Boolean.FALSE;
                }
            }
            h = bool;
        }
        return bool.booleanValue();
    }

    public static void a(Notification.Builder builder, Person person) {
        builder.addPerson(person);
    }

    public static void b(int i) {
        ke1 c2;
        a = i;
        if (!c) {
            try {
                if (g() == null || (c2 = ke1.c(g())) == null) {
                    return;
                }
                c2.b().a(new rs5(i));
                c = true;
            } catch (Exception e2) {
                qe4.g(e2, true);
            }
        }
    }

    public static void c(Context context, int i, rjf rjfVar) {
        if (!n21.i) {
            return;
        }
        context.getClass();
        wk0 wk0Var = new wk0(context, (byte) 1);
        bf bfVar = new bf(3, null, context);
        bfVar.r(500L);
        ConnectionsManager.getInstance(i).sendRequestTyped(new ewd((byte) 12), new mc((byte) 0), new g95(bfVar, rjfVar, wk0Var, context, i));
    }

    public static Handler d(Looper looper) {
        return Handler.createAsync(looper);
    }

    public static void e(boolean z) {
        boolean z2;
        Context g2;
        AudioManager audioManager;
        re1 re1Var = e;
        if (re1Var != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 != z) {
            if (z) {
                Context g3 = g();
                if (g3 != null && (audioManager = (AudioManager) g3.getSystemService("audio")) != null) {
                    d = audioManager.getStreamVolume(3);
                    ContentResolver contentResolver = g3.getContentResolver();
                    Uri uri = Settings.System.CONTENT_URI;
                    re1 re1Var2 = new re1(new Handler(), (byte) 0);
                    e = re1Var2;
                    contentResolver.registerContentObserver(uri, true, re1Var2);
                    E(h());
                    audioManager.adjustStreamVolume(3, 0, 1);
                }
            } else if (re1Var != null && (g2 = g()) != null) {
                g2.getContentResolver().unregisterContentObserver(e);
                e = null;
                AudioManager audioManager2 = (AudioManager) g2.getSystemService("audio");
                if (audioManager2 != null) {
                    audioManager2.setStreamVolume(3, d, 0);
                    G();
                }
            }
        }
    }

    public static ie9 f() {
        oe1 c2;
        if (g() != null) {
            try {
                ke1 c3 = ke1.c(g());
                if (c3 != null && (c2 = c3.b().c()) != null && c2.b()) {
                    z6i.e("Must be called from the main thread.");
                    return c2.j;
                }
            } catch (Exception e2) {
                qe4.g(e2, true);
                return null;
            }
        }
        return null;
    }

    public static Context g() {
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity == null) {
            return a.b;
        }
        return launchActivity;
    }

    public static float h() {
        AudioManager audioManager;
        int i;
        Context g2 = g();
        if (g2 == null || (audioManager = (AudioManager) g2.getSystemService("audio")) == null) {
            return 0.0f;
        }
        int streamVolume = audioManager.getStreamVolume(3);
        int streamMaxVolume = audioManager.getStreamMaxVolume(3);
        if (Build.VERSION.SDK_INT >= 28) {
            i = audioManager.getStreamMinVolume(3);
        } else {
            i = 0;
        }
        return Utilities.l((streamVolume - i) / (streamMaxVolume - i));
    }

    public static String[] i(DecimalFormatSymbols decimalFormatSymbols) {
        return decimalFormatSymbols.getDigitStrings();
    }

    public static Executor j(Context context) {
        return context.getMainExecutor();
    }

    public static String k() {
        BufferedReader bufferedReader;
        String str = f;
        if (str == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                String processName = Application.getProcessName();
                f = processName;
                return processName;
            }
            int i = g;
            if (i == 0) {
                i = Process.myPid();
                g = i;
            }
            String str2 = null;
            str2 = null;
            str2 = null;
            BufferedReader bufferedReader2 = null;
            if (i > 0) {
                try {
                    StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 14);
                    sb.append("/proc/");
                    sb.append(i);
                    sb.append("/cmdline");
                    String sb2 = sb.toString();
                    StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        bufferedReader = new BufferedReader(new FileReader(sb2));
                        try {
                            String readLine = bufferedReader.readLine();
                            z6i.h(readLine);
                            str2 = readLine.trim();
                        } catch (IOException unused) {
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader2 = bufferedReader;
                            wzh.a(bufferedReader2);
                            throw th;
                        }
                    } finally {
                        StrictMode.setThreadPolicy(allowThreadDiskReads);
                    }
                } catch (IOException unused2) {
                    bufferedReader = null;
                } catch (Throwable th2) {
                    th = th2;
                }
                wzh.a(bufferedReader);
            }
            f = str2;
            return str2;
        }
        return str;
    }

    public static int l(Object obj) {
        return ((Icon) obj).getResId();
    }

    public static String m(Object obj) {
        return ((Icon) obj).getResPackage();
    }

    public static int n(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetBottom();
    }

    public static int o(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetLeft();
    }

    public static int p(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetRight();
    }

    public static int q(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetTop();
    }

    public static int r(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledHoverSlop();
    }

    public static PrecomputedText.Params s(gs gsVar) {
        return gsVar.getTextMetricsParams();
    }

    public static int t(Object obj) {
        return ((Icon) obj).getType();
    }

    public static Uri u(Object obj) {
        return ((Icon) obj).getUri();
    }

    public static final long v(PackageInfo packageInfo) {
        return packageInfo.getLongVersionCode();
    }

    public static ClassLoader w() {
        return WebView.getWebViewClassLoader();
    }

    public static boolean x() {
        oe1 c2;
        if (g() != null) {
            try {
                ke1 c3 = ke1.c(g());
                if (c3 != null && (c2 = c3.b().c()) != null) {
                    if (!c2.c()) {
                        if (c2.b()) {
                        }
                    }
                    return true;
                }
            } catch (Exception e2) {
                qe4.g(e2, true);
                return false;
            }
        }
        return false;
    }

    public static void y(boolean[] zArr, ml6 ml6Var, boolean z, wk0 wk0Var, Context context, int i, Runnable[] runnableArr, lgd lgdVar, jxb jxbVar) {
        if (zArr[0]) {
            return;
        }
        if (jxbVar != null) {
            ml6Var.a(0L, null, jxbVar.text);
            return;
        }
        try {
            iy4 iy4Var = new iy4(new JSONObject(lgdVar.options.data).getJSONObject("publicKey").toString());
            ArrayList arrayList = new ArrayList();
            arrayList.add(iy4Var);
            dy4 dy4Var = new dy4(zl2.k(arrayList), !z);
            try {
                CancellationSignal cancellationSignal = new CancellationSignal();
                wk0Var.d(context, dy4Var, cancellationSignal, context.getMainExecutor(), new yq(ml6Var, context, i, (byte) 12));
                runnableArr[0] = new lj4(cancellationSignal, (byte) 3);
            } catch (Exception e2) {
                ml6Var.a(0L, null, e2.getMessage());
            }
        } catch (Exception e3) {
            qe4.g(e3, true);
            ml6Var.a(0L, null, e3.getMessage());
        }
    }

    public static void z(long j) {
        ie9 f2 = f();
        if (f2 == null) {
            return;
        }
        AtomicInteger atomicInteger = b;
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
            b = atomicInteger;
        }
        atomicInteger.incrementAndGet();
        f2.q(new g07(j)).b(new pe1((byte) 3));
    }
}
