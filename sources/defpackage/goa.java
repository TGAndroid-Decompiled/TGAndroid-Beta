package defpackage;

import android.app.ActivityManager;
import android.content.SharedPreferences;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.WebView;
import j$.util.Objects;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
public abstract class goa {
    public static int A;
    public static boolean A0;
    public static boolean B;
    public static boolean B0;
    public static boolean C;
    public static boolean C0;
    public static int D;
    public static boolean D0;
    public static boolean E;
    public static boolean E0;
    public static int F;
    public static boolean F0;
    public static int G;
    public static boolean G0;
    public static int H;
    public static boolean H0;
    public static int I;
    public static boolean I0;
    public static int J;
    public static boolean J0;
    public static long K;
    public static boolean K0;
    public static int L;
    public static boolean L0;
    public static long M;
    public static boolean M0;
    public static int N;
    public static boolean N0;
    public static boolean O;
    public static int O0;
    public static boolean P;
    public static boolean P0;
    public static boolean Q;
    public static boolean Q0;
    public static int R;
    public static boolean R0;
    public static boolean S;
    public static int S0;
    public static boolean T;
    public static boolean T0;
    public static boolean U;
    public static int U0;
    public static boolean V;
    public static int V0;
    public static boolean W;
    public static boolean W0;
    public static boolean X;
    public static int X0;
    public static boolean Y;
    public static int Y0;
    public static boolean Z;
    public static int Z0;
    public static boolean a;
    public static int a0;
    public static int a1;
    public static Boolean b;
    public static int b0;
    public static int b1;
    public static String c;
    public static boolean c0;
    public static boolean c1;
    public static final HashSet d;
    public static String d0;
    public static boolean d1;
    public static int e;
    public static String e0;
    public static boolean e1;
    public static String f;
    public static HashMap f0;
    public static TLRPC.TL_help_appUpdate f1;
    public static String g;
    public static int g0;
    public static int g1;
    public static long h;
    public static boolean h0;
    public static long h1;
    public static long i;
    public static final Object i0;
    public static boolean i1;
    public static boolean j;
    public static final Object j0;
    public static int j1;
    public static byte[] k;
    public static int k0;
    public static int k1;
    public static byte[] l;
    public static int l0;
    public static boolean l1;
    public static boolean m;
    public static final boolean m0;
    public static boolean m1;
    public static boolean n;
    public static boolean n0;
    public static int n1;
    public static boolean o;
    public static boolean o0;
    public static int o1;
    public static String p;
    public static boolean p0;
    public static int p1;
    public static int q;
    public static boolean q0;
    public static int q1;
    public static String r;
    public static boolean r0;
    public static int r1;
    public static long s;
    public static boolean s0;
    public static boolean s1;
    public static long t;
    public static boolean t0;
    public static boolean t1;
    public static int u;
    public static boolean u0;
    public static final int[] u1;
    public static byte[] v;
    public static boolean v0;
    public static final ArrayList v1;
    public static boolean w;
    public static boolean w0;
    public static boolean w1;
    public static int x;
    public static boolean x0;
    public static foa x1;
    public static boolean y;
    public static boolean y0;
    public static Boolean y1;
    public static boolean z;
    public static boolean z0;
    public static boolean z1;

    static {
        boolean z2;
        HashSet hashSet = new HashSet();
        d = hashSet;
        hashSet.add("c2.exynos.hevc.encoder");
        hashSet.add("OMX.Exynos.HEVC.Encoder".toLowerCase());
        e = 2;
        f = "";
        g = "";
        n = false;
        r = "";
        v = new byte[0];
        x = 3600;
        C = true;
        F = 1;
        W = true;
        Y = true;
        a0 = 2;
        b0 = -210000;
        c0 = true;
        e0 = "";
        i0 = new Object();
        j0 = new Object();
        k0 = 2;
        l0 = 0;
        if (Build.VERSION.SDK_INT >= 30) {
            z2 = true;
        } else {
            z2 = false;
        }
        m0 = z2;
        n0 = false;
        o0 = true;
        p0 = true;
        q0 = false;
        r0 = true;
        s0 = false;
        t0 = true;
        u0 = true;
        v0 = false;
        w0 = true;
        x0 = false;
        y0 = false;
        z0 = true;
        A0 = false;
        B0 = false;
        C0 = false;
        D0 = false;
        G0 = true;
        M0 = true;
        N0 = false;
        S0 = 16;
        U0 = 17;
        V0 = 16;
        p1 = 3;
        q1 = 3;
        r1 = 3;
        u1 = new int[]{-1775228513, 802464304, 802464333, 802464302, 2067362118, 2067362060, 2067362084, 2067362241, 2067362117, 2067361998, -1853602818};
        s();
        v1 = new ArrayList();
        z1 = true;
    }

    public static void A(int i2) {
        if (p1 != i2) {
            p1 = i2;
            a.b.getSharedPreferences("mainconfig", 0).edit().putInt("mediaColumnsCount", p1).apply();
        }
    }

    public static void B(boolean z2) {
        s1 = z2;
        SharedPreferences.Editor edit = lj7.e1().edit();
        edit.putBoolean("multipleReactionsPromoShowed", s1);
        edit.apply();
    }

    public static void C(boolean z2) {
        if (v0 == z2) {
            return;
        }
        v0 = z2;
        SharedPreferences.Editor edit = lj7.e1().edit();
        edit.putBoolean("noSoundHintShowed", v0);
        edit.apply();
    }

    public static void D(int i2) {
        O0 = i2;
        if (i2 < 0 || i2 > 2) {
            O0 = 0;
        }
        SharedPreferences.Editor edit = lj7.e1().edit();
        edit.putInt("repeatMode", O0);
        edit.apply();
    }

    public static void E(int i2) {
        if (q1 != i2) {
            q1 = i2;
            a.b.getSharedPreferences("mainconfig", 0).edit().putInt("storiesColumnsCount", q1).apply();
        }
    }

    public static void F(boolean z2) {
        T = z2;
        SharedPreferences.Editor edit = lj7.e1().edit();
        edit.putBoolean("storiesIntroShown", T);
        edit.apply();
    }

    public static void G(boolean z2) {
        S = z2;
        SharedPreferences.Editor edit = lj7.e1().edit();
        edit.putBoolean("storyReactionsLongPressHint", S);
        edit.apply();
    }

    public static void H(int i2) {
        D = i2;
        SharedPreferences.Editor edit = lj7.e1().edit();
        edit.putInt("suggestStickers", D);
        edit.apply();
    }

    public static void I() {
        r0 = !r0;
        SharedPreferences.Editor edit = lj7.e1().edit();
        edit.putBoolean("adaptableBrowser", r0);
        edit.apply();
    }

    public static void J() {
        boolean z2 = !F0;
        F0 = z2;
        WebView.setWebContentsDebuggingEnabled(z2);
        SharedPreferences.Editor edit = lj7.e1().edit();
        edit.putBoolean("debugWebView", F0);
        edit.apply();
    }

    public static void K() {
        Z = !Z;
        a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("payByInvoice", Z).apply();
    }

    public static void L() {
        Y = !Y;
        a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoViewerBlur", Y).apply();
    }

    public static void M() {
        X = !X;
        a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("useSurfaceInStories", X).apply();
    }

    public static void N() {
        SharedPreferences.Editor edit = lj7.e1().edit();
        boolean z2 = !W;
        W = z2;
        edit.putBoolean("updateStickersOrderOnSend", z2);
        edit.apply();
    }

    public static void O(int i2) {
        Y0 = i2;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("messageSeenCount", Y0).apply();
    }

    public static void P(int i2) {
        a0 = i2;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("stealthModeSendMessageConfirm", a0).apply();
    }

    public static boolean Q(String str, String str2) {
        String[] split = str.split("\\.");
        String[] split2 = str2.split("\\.");
        for (int i2 = 0; i2 < Math.min(split.length, split2.length); i2++) {
            int parseInt = Integer.parseInt(split[i2]);
            int parseInt2 = Integer.parseInt(split2[i2]);
            if (parseInt < parseInt2) {
                return false;
            }
            if (parseInt > parseInt2) {
                return true;
            }
        }
        return true;
    }

    public static foa a(foa foaVar) {
        t();
        ArrayList arrayList = v1;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            foa foaVar2 = (foa) arrayList.get(i2);
            if (Objects.equals(foaVar.a, foaVar2.a)) {
                return foaVar2;
            }
        }
        arrayList.add(0, foaVar);
        y();
        return foaVar;
    }

    public static boolean b() {
        Boolean bool = b;
        if (bool == null) {
            int codecCount = MediaCodecList.getCodecCount();
            boolean z2 = false;
            int i2 = 0;
            for (int i3 = 0; i3 < codecCount; i3++) {
                MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i3);
                if (!codecInfoAt.isEncoder()) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= codecInfoAt.getSupportedTypes().length) {
                            break;
                        } else if (codecInfoAt.getSupportedTypes()[i4].contains("video/hevc")) {
                            int maxSupportedInstances = codecInfoAt.getCapabilitiesForType("video/hevc").getMaxSupportedInstances();
                            if (maxSupportedInstances > i2) {
                                i2 = maxSupportedInstances;
                            }
                        } else {
                            i4++;
                        }
                    }
                }
            }
            if (i2 >= 8) {
                z2 = true;
            }
            bool = Boolean.valueOf(z2);
            b = bool;
        }
        return bool.booleanValue();
    }

    public static boolean c() {
        Boolean bool = y1;
        if (bool == null) {
            bool = Boolean.valueOf(lj7.e1().getBoolean("view_animations", true));
            y1 = bool;
        }
        return bool.booleanValue();
    }

    public static int d() {
        try {
            return a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode;
        } catch (Exception e2) {
            bg4.g(e2, true);
            return 0;
        }
    }

    public static boolean e() {
        if (Build.VERSION.SDK_INT >= 31) {
            if (o() >= 1) {
                return true;
            }
            boolean z2 = o21.a;
            return false;
        }
        return false;
    }

    public static boolean f() {
        if (e() && ye6.e(256)) {
            return true;
        }
        return false;
    }

    public static boolean g(String str) {
        if (v.length == 0) {
            boolean equals = Utilities.a(str).equals(r);
            if (equals) {
                try {
                    v = new byte[16];
                    Utilities.b.nextBytes(v);
                    byte[] bytes = str.getBytes("UTF-8");
                    int length = bytes.length + 32;
                    byte[] bArr = new byte[length];
                    System.arraycopy(v, 0, bArr, 0, 16);
                    System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                    System.arraycopy(v, 0, bArr, bytes.length + 16, 16);
                    r = Utilities.f(Utilities.o(length, bArr));
                    x();
                    return equals;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                }
            }
            return equals;
        }
        try {
            byte[] bytes2 = str.getBytes("UTF-8");
            int length2 = bytes2.length + 32;
            byte[] bArr2 = new byte[length2];
            System.arraycopy(v, 0, bArr2, 0, 16);
            System.arraycopy(bytes2, 0, bArr2, 16, bytes2.length);
            System.arraycopy(v, 0, bArr2, bytes2.length + 16, 16);
            return r.equals(Utilities.f(Utilities.o(length2, bArr2)));
        } catch (Exception e3) {
            bg4.g(e3, true);
            return false;
        }
    }

    public static void h(File file) {
        if (file != null && d0 != null && !a && file.getPath().startsWith(d0)) {
            bm.f3(new kn6((byte) 27));
        }
    }

    public static void i(foa foaVar) {
        if (x1 == foaVar) {
            x1 = null;
            SharedPreferences e12 = lj7.e1();
            boolean z2 = e12.getBoolean("proxy_enabled", false);
            SharedPreferences.Editor edit = e12.edit();
            edit.putString("proxy_ip", "");
            edit.putString("proxy_pass", "");
            edit.putString("proxy_user", "");
            edit.putString("proxy_secret", "");
            edit.putInt("proxy_type", 0);
            edit.putInt("proxy_port", 1080);
            edit.putBoolean("proxy_enabled", false);
            edit.apply();
            if (z2) {
                ConnectionsManager.setProxySettings(false, null);
            }
        }
        v1.remove(foaVar);
        y();
    }

    public static boolean j() {
        if (o() >= 2) {
            return true;
        }
        return false;
    }

    public static boolean k(boolean z2) {
        if (o0) {
            if (!z2 || n0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static String l() {
        String str = c;
        if (str == null) {
            int codecCount = MediaCodecList.getCodecCount();
            for (int i2 = 0; i2 < codecCount; i2++) {
                MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i2);
                if (codecInfoAt.isEncoder()) {
                    for (int i3 = 0; i3 < codecInfoAt.getSupportedTypes().length; i3++) {
                        if (codecInfoAt.getSupportedTypes()[i3].contains("video/hevc") && codecInfoAt.isHardwareAccelerated()) {
                            boolean z2 = o21.a;
                            if (d.contains(codecInfoAt.getName().toLowerCase())) {
                                String name = codecInfoAt.getName();
                                c = name;
                                return name;
                            }
                        }
                    }
                    continue;
                }
            }
            str = "";
            c = "";
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return c;
    }

    public static int m(int i2) {
        int i3 = n1;
        if (i3 >= 0) {
            if (i3 == 5 && lj7.s1(i2).I0.isEmpty()) {
                return 2;
            }
            return n1;
        } else if (lj7.s1(i2).I0.isEmpty()) {
            return 2;
        } else {
            return 5;
        }
    }

    public static HashMap n() {
        if (f0 == null) {
            f0 = new HashMap();
            try {
                JSONObject jSONObject = new JSONObject(e0);
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    f0.put(next.toUpperCase(), jSONObject.getString(next).toUpperCase());
                }
            } catch (Throwable th) {
                bg4.g(th, true);
            }
        }
        return f0;
    }

    public static int o() {
        int i2 = k1;
        if (i2 != -1) {
            return i2;
        }
        int i3 = j1;
        if (i3 == -1) {
            int u2 = u();
            j1 = u2;
            return u2;
        }
        return i3;
    }

    public static int p() {
        int i2;
        synchronized (j0) {
            i2 = b0;
            b0 = i2 - 1;
        }
        return i2;
    }

    public static SharedPreferences q() {
        return a.b.getSharedPreferences("userconfing", 0);
    }

    public static void r() {
        int i2 = u + 1;
        u = i2;
        if (i2 >= 3) {
            if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        if (i2 != 6) {
                            if (i2 != 7) {
                                s = 30000L;
                            } else {
                                s = 25000L;
                            }
                        } else {
                            s = 20000L;
                        }
                    } else {
                        s = 15000L;
                    }
                } else {
                    s = 10000L;
                }
            } else {
                s = 5000L;
            }
            t = SystemClock.elapsedRealtime();
        }
        x();
    }

    public static void s() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.goa.s():void");
    }

    public static void t() {
        if (!w1) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
            o69 c2 = o69.c(sharedPreferences);
            w1 = true;
            v1.clear();
            x1 = null;
            String string = sharedPreferences.getString("proxy_list", null);
            if (!TextUtils.isEmpty(string)) {
                SerializedData serializedData = new SerializedData(Base64.decode(string, 0));
                int readInt32 = serializedData.readInt32(false);
                if (readInt32 == -1) {
                    byte readByte = serializedData.readByte(false);
                    if (readByte != 2 && readByte != 3) {
                        bg4.d("Unknown proxy schema version: " + ((int) readByte));
                    } else {
                        int readInt322 = serializedData.readInt32(false);
                        for (int i2 = 0; i2 < readInt322; i2++) {
                            foa a2 = foa.a(readByte, serializedData);
                            v1.add(0, a2);
                            if (x1 == null && c2.g() && c2.equals(a2.a)) {
                                x1 = a2;
                            }
                        }
                    }
                } else {
                    for (int i3 = 0; i3 < readInt32; i3++) {
                        foa a3 = foa.a(0, serializedData);
                        v1.add(0, a3);
                        if (x1 == null && c2.g() && c2.equals(a3.a)) {
                            x1 = a3;
                        }
                    }
                }
                serializedData.cleanup();
            }
            if (x1 == null && c2.g()) {
                foa foaVar = new foa(c2);
                x1 = foaVar;
                v1.add(0, foaVar);
            }
        }
    }

    public static int u() {
        int ceil;
        long j2;
        String i2;
        int i3 = Build.VERSION.SDK_INT;
        int i4 = ConnectionsManager.CPU_COUNT;
        int memoryClass = ((ActivityManager) a.b.getSystemService("activity")).getMemoryClass();
        int i5 = 0;
        if (i3 >= 31 && (i2 = jja.i()) != null) {
            int hashCode = i2.toUpperCase().hashCode();
            int i6 = 0;
            while (true) {
                int[] iArr = u1;
                if (i6 >= iArr.length) {
                    break;
                } else if (iArr[i6] == hashCode) {
                    return 0;
                } else {
                    i6++;
                }
            }
        }
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < i4; i9++) {
            try {
                Locale locale = Locale.ENGLISH;
                RandomAccessFile randomAccessFile = new RandomAccessFile("/sys/devices/system/cpu/cpu" + i9 + "/cpufreq/cpuinfo_max_freq", "r");
                String readLine = randomAccessFile.readLine();
                if (readLine != null) {
                    i8 += Utilities.z(readLine).intValue() / 1000;
                    i7++;
                }
                randomAccessFile.close();
            } catch (Throwable unused) {
            }
        }
        if (i7 == 0) {
            ceil = -1;
        } else {
            ceil = (int) Math.ceil(i8 / i7);
        }
        try {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) a.b.getSystemService("activity")).getMemoryInfo(memoryInfo);
            j2 = memoryInfo.totalMem;
        } catch (Exception unused2) {
            j2 = -1;
        }
        if (i4 > 2 && memoryClass > 100 && ((i4 > 4 || ceil == -1 || ceil > 1250) && ((i4 > 4 || ceil > 1300 || memoryClass > 128 || i3 > 24) && (j2 == -1 || j2 >= 2147483648L)))) {
            if (i4 >= 8 && memoryClass > 160) {
                if (ceil == -1) {
                    i5 = 2;
                }
            }
            i5 = 1;
        }
        if (o21.a) {
            StringBuilder n2 = zu2.n("device performance info selected_class = ", i5, " (cpu_count = ", i4, ", freq = ");
            zu2.v(n2, ceil, ", memoryClass = ", memoryClass, ", android version ");
            n2.append(i3);
            n2.append(", manufacture ");
            n2.append(Build.MANUFACTURER);
            n2.append(", screenRefreshRate=");
            n2.append(bm.r);
            n2.append(", screenMaxRefreshRate=");
            n2.append(bm.s);
            n2.append(")");
            bg4.b(n2.toString());
        }
        return i5;
    }

    public static void v(int i2) {
        SharedPreferences.Editor edit = lj7.e1().edit();
        k1 = i2;
        edit.putInt("overrideDevicePerformanceClass", i2).remove("lite_mode").apply();
    }

    public static String w(int i2) {
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    return "UNKNOWN";
                }
                return "HIGH";
            }
            return "AVERAGE";
        }
        return "LOW";
    }

    public static void x() {
        String str;
        String str2;
        String str3;
        synchronized (i0) {
            try {
                SharedPreferences.Editor edit = a.b.getSharedPreferences("userconfing", 0).edit();
                edit.putBoolean("saveIncomingPhotos", y);
                edit.putString("passcodeHash1", r);
                byte[] bArr = v;
                if (bArr.length > 0) {
                    str = Base64.encodeToString(bArr, 0);
                } else {
                    str = "";
                }
                edit.putString("passcodeSalt", str);
                edit.putBoolean("appLocked", w);
                edit.putInt("passcodeType", q);
                edit.putLong("passcodeRetryInMs", s);
                edit.putLong("lastUptimeMillis", t);
                edit.putInt("badPasscodeTries", u);
                edit.putInt("autoLockIn", x);
                edit.putInt("lastPauseTime", A);
                edit.putBoolean("useFingerprint", C);
                edit.putBoolean("walletUseFingerprintLock", c0);
                edit.putBoolean("allowScreenCapture", z);
                edit.putString("pushString2", f);
                edit.putInt("pushType", e);
                edit.putBoolean("pushStatSent", j);
                byte[] bArr2 = k;
                if (bArr2 != null) {
                    str2 = Base64.encodeToString(bArr2, 0);
                } else {
                    str2 = "";
                }
                edit.putString("pushAuthKey", str2);
                edit.putInt("lastLocalId", b0);
                edit.putString("passportConfigJson", e0);
                edit.putInt("passportConfigHash", g0);
                edit.putBoolean("sortContactsByName", H0);
                edit.putBoolean("sortFilesByName", I0);
                edit.putInt("textSelectionHintShows", I);
                edit.putInt("scheduledOrNoSoundHintShows", J);
                edit.putLong("scheduledOrNoSoundHintSeenAt", K);
                edit.putInt("scheduledHintShows", L);
                edit.putLong("scheduledHintSeenAt", M);
                edit.putBoolean("forwardingOptionsHintShown", O);
                edit.putBoolean("replyingOptionsHintShown", P);
                edit.putInt("lockRecordAudioVideoHint", N);
                if (!TextUtils.isEmpty(d0)) {
                    str3 = d0;
                } else {
                    str3 = "";
                }
                edit.putString("storageCacheDir", str3);
                edit.putBoolean("proxyRotationEnabled", W0);
                edit.putInt("proxyRotationTimeout", X0);
                TLRPC.TL_help_appUpdate tL_help_appUpdate = f1;
                if (tL_help_appUpdate != null) {
                    try {
                        SerializedData serializedData = new SerializedData(tL_help_appUpdate.getObjectSize());
                        f1.serializeToStream(serializedData);
                        edit.putString("appUpdate", Base64.encodeToString(serializedData.toByteArray(), 0));
                        edit.putInt("appUpdateBuild", g1);
                        serializedData.cleanup();
                    } catch (Exception unused) {
                    }
                } else {
                    edit.remove("appUpdate");
                }
                edit.putLong("appUpdateCheckTime", h1);
                edit.apply();
                SharedPreferences.Editor edit2 = a.b.getSharedPreferences("mainconfig", 0).edit();
                edit2.putBoolean("hasEmailLogin", i1);
                edit2.putBoolean("floatingDebugActive", t1);
                edit2.putBoolean("record_via_sco", q0);
                edit2.apply();
            } catch (Exception e2) {
                bg4.g(e2, true);
            }
        }
    }

    public static void y() {
        ArrayList arrayList = new ArrayList(v1);
        Collections.sort(arrayList, new nna((byte) 1));
        SerializedData serializedData = new SerializedData();
        serializedData.writeInt32(-1);
        serializedData.writeByte(3);
        int size = arrayList.size();
        serializedData.writeInt32(size);
        int i2 = size - 1;
        while (true) {
            int i3 = 0;
            if (i2 >= 0) {
                foa foaVar = (foa) arrayList.get(i2);
                serializedData.writeString(foaVar.a.b);
                serializedData.writeInt32(foaVar.a.c);
                serializedData.writeString(foaVar.a.d);
                serializedData.writeString(foaVar.a.e);
                serializedData.writeString(foaVar.a.f);
                serializedData.writeInt64(foaVar.b);
                serializedData.writeInt64(foaVar.e);
                int F2 = ct8.F(foaVar.a.a);
                if (F2 != 1) {
                    if (F2 == 2) {
                        i3 = 2;
                    }
                } else {
                    i3 = 1;
                }
                serializedData.writeInt32(i3);
                i2--;
            } else {
                a.b.getSharedPreferences("mainconfig", 0).edit().putString("proxy_list", Base64.encodeToString(serializedData.toByteArray(), 2)).apply();
                serializedData.cleanup();
                return;
            }
        }
    }

    public static void z(int i2) {
        F = i2;
        SharedPreferences.Editor edit = lj7.e1().edit();
        edit.putInt("keep_media", F);
        edit.apply();
    }
}
