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
public abstract class lka {
    public static boolean A;
    public static boolean A0;
    public static boolean B;
    public static boolean B0;
    public static int C;
    public static boolean C0;
    public static boolean D;
    public static boolean D0;
    public static int E;
    public static boolean E0;
    public static int F;
    public static boolean F0;
    public static int G;
    public static boolean G0;
    public static int H;
    public static boolean H0;
    public static int I;
    public static boolean I0;
    public static long J;
    public static boolean J0;
    public static int K;
    public static boolean K0;
    public static long L;
    public static boolean L0;
    public static int M;
    public static boolean M0;
    public static boolean N;
    public static int N0;
    public static boolean O;
    public static boolean O0;
    public static boolean P;
    public static boolean P0;
    public static int Q;
    public static boolean Q0;
    public static boolean R;
    public static int R0;
    public static boolean S;
    public static boolean S0;
    public static boolean T;
    public static int T0;
    public static boolean U;
    public static int U0;
    public static boolean V;
    public static boolean V0;
    public static boolean W;
    public static int W0;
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
    public static boolean b1;
    public static String c;
    public static boolean c0;
    public static boolean c1;
    public static final HashSet d;
    public static String d0;
    public static boolean d1;
    public static int e;
    public static String e0;
    public static TLRPC.TL_help_appUpdate e1;
    public static String f;
    public static HashMap f0;
    public static int f1;
    public static String g;
    public static int g0;
    public static long g1;
    public static long h;
    public static boolean h0;
    public static boolean h1;
    public static long i;
    public static final Object i0;
    public static int i1;
    public static boolean j;
    public static final Object j0;
    public static int j1;
    public static byte[] k;
    public static int k0;
    public static boolean k1;
    public static byte[] l;
    public static int l0;
    public static boolean l1;
    public static boolean m;
    public static final boolean m0;
    public static int m1;
    public static boolean n;
    public static boolean n0;
    public static int n1;
    public static String o;
    public static boolean o0;
    public static int o1;
    public static int p;
    public static boolean p0;
    public static int p1;
    public static String q;
    public static boolean q0;
    public static int q1;
    public static long r;
    public static boolean r0;
    public static boolean r1;
    public static long s;
    public static boolean s0;
    public static boolean s1;
    public static int t;
    public static boolean t0;
    public static final int[] t1;
    public static byte[] u;
    public static boolean u0;
    public static final ArrayList u1;
    public static boolean v;
    public static boolean v0;
    public static boolean v1;
    public static int w;
    public static boolean w0;
    public static kka w1;
    public static boolean x;
    public static boolean x0;
    public static Boolean x1;
    public static boolean y;
    public static boolean y0;
    public static boolean y1;
    public static int z;
    public static boolean z0;

    static {
        boolean z2;
        HashSet hashSet = new HashSet();
        d = hashSet;
        hashSet.add("c2.exynos.hevc.encoder");
        hashSet.add("OMX.Exynos.HEVC.Encoder".toLowerCase());
        e = 2;
        f = "";
        g = "";
        q = "";
        u = new byte[0];
        w = 3600;
        B = true;
        E = 1;
        V = true;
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
        F0 = true;
        L0 = true;
        M0 = false;
        R0 = 16;
        T0 = 17;
        U0 = 16;
        o1 = 3;
        p1 = 3;
        q1 = 3;
        t1 = new int[]{-1775228513, 802464304, 802464333, 802464302, 2067362118, 2067362060, 2067362084, 2067362241, 2067362117, 2067361998, -1853602818};
        s();
        u1 = new ArrayList();
        y1 = true;
    }

    public static void A(int i2) {
        if (o1 != i2) {
            o1 = i2;
            a.b.getSharedPreferences("mainconfig", 0).edit().putInt("mediaColumnsCount", o1).apply();
        }
    }

    public static void B(boolean z2) {
        r1 = z2;
        SharedPreferences.Editor edit = yg7.e1().edit();
        edit.putBoolean("multipleReactionsPromoShowed", r1);
        edit.apply();
    }

    public static void C(boolean z2) {
        if (v0 == z2) {
            return;
        }
        v0 = z2;
        SharedPreferences.Editor edit = yg7.e1().edit();
        edit.putBoolean("noSoundHintShowed", v0);
        edit.apply();
    }

    public static void D(int i2) {
        N0 = i2;
        if (i2 < 0 || i2 > 2) {
            N0 = 0;
        }
        SharedPreferences.Editor edit = yg7.e1().edit();
        edit.putInt("repeatMode", N0);
        edit.apply();
    }

    public static void E(int i2) {
        if (p1 != i2) {
            p1 = i2;
            a.b.getSharedPreferences("mainconfig", 0).edit().putInt("storiesColumnsCount", p1).apply();
        }
    }

    public static void F(boolean z2) {
        S = z2;
        SharedPreferences.Editor edit = yg7.e1().edit();
        edit.putBoolean("storiesIntroShown", S);
        edit.apply();
    }

    public static void G(boolean z2) {
        R = z2;
        SharedPreferences.Editor edit = yg7.e1().edit();
        edit.putBoolean("storyReactionsLongPressHint", R);
        edit.apply();
    }

    public static void H(int i2) {
        C = i2;
        SharedPreferences.Editor edit = yg7.e1().edit();
        edit.putInt("suggestStickers", C);
        edit.apply();
    }

    public static void I() {
        r0 = !r0;
        SharedPreferences.Editor edit = yg7.e1().edit();
        edit.putBoolean("adaptableBrowser", r0);
        edit.apply();
    }

    public static void J() {
        boolean z2 = !E0;
        E0 = z2;
        WebView.setWebContentsDebuggingEnabled(z2);
        SharedPreferences.Editor edit = yg7.e1().edit();
        edit.putBoolean("debugWebView", E0);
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
        SharedPreferences.Editor edit = yg7.e1().edit();
        boolean z2 = !V;
        V = z2;
        edit.putBoolean("updateStickersOrderOnSend", z2);
        edit.apply();
    }

    public static void O() {
        W = !W;
        a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("useNewBlur", W).apply();
    }

    public static void P(int i2) {
        X0 = i2;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("messageSeenCount", X0).apply();
    }

    public static void Q(int i2) {
        a0 = i2;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("stealthModeSendMessageConfirm", a0).apply();
    }

    public static boolean R(String str, String str2) {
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

    public static kka a(kka kkaVar) {
        t();
        ArrayList arrayList = u1;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            kka kkaVar2 = (kka) arrayList.get(i2);
            if (Objects.equals(kkaVar.a, kkaVar2.a)) {
                return kkaVar2;
            }
        }
        arrayList.add(0, kkaVar);
        y();
        return kkaVar;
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
        Boolean bool = x1;
        if (bool == null) {
            bool = Boolean.valueOf(yg7.e1().getBoolean("view_animations", true));
            x1 = bool;
        }
        return bool.booleanValue();
    }

    public static int d() {
        try {
            return a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode;
        } catch (Exception e2) {
            ue4.g(e2, true);
            return 0;
        }
    }

    public static boolean e() {
        int i2;
        int o2 = o();
        if (Build.VERSION.SDK_INT >= 31) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        if (o2 >= i2) {
            return true;
        }
        boolean z2 = d21.a;
        return false;
    }

    public static boolean f() {
        if (e() && fc6.e(256)) {
            return true;
        }
        return false;
    }

    public static boolean g(String str) {
        if (u.length == 0) {
            boolean equals = Utilities.a(str).equals(q);
            if (equals) {
                try {
                    u = new byte[16];
                    Utilities.b.nextBytes(u);
                    byte[] bytes = str.getBytes("UTF-8");
                    int length = bytes.length + 32;
                    byte[] bArr = new byte[length];
                    System.arraycopy(u, 0, bArr, 0, 16);
                    System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                    System.arraycopy(u, 0, bArr, bytes.length + 16, 16);
                    q = Utilities.f(Utilities.o(length, bArr));
                    x();
                    return equals;
                } catch (Exception e2) {
                    ue4.g(e2, true);
                }
            }
            return equals;
        }
        try {
            byte[] bytes2 = str.getBytes("UTF-8");
            int length2 = bytes2.length + 32;
            byte[] bArr2 = new byte[length2];
            System.arraycopy(u, 0, bArr2, 0, 16);
            System.arraycopy(bytes2, 0, bArr2, 16, bytes2.length);
            System.arraycopy(u, 0, bArr2, bytes2.length + 16, 16);
            return q.equals(Utilities.f(Utilities.o(length2, bArr2)));
        } catch (Exception e3) {
            ue4.g(e3, true);
            return false;
        }
    }

    public static void h(File file) {
        if (file != null && d0 != null && !a && file.getPath().startsWith(d0)) {
            ol.d3(new qk6((byte) 27));
        }
    }

    public static void i(kka kkaVar) {
        if (w1 == kkaVar) {
            w1 = null;
            SharedPreferences e12 = yg7.e1();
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
        u1.remove(kkaVar);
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
                            boolean z2 = d21.a;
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
        int i3 = m1;
        if (i3 >= 0) {
            if (i3 == 5 && yg7.s1(i2).G0.isEmpty()) {
                return 2;
            }
            return m1;
        } else if (yg7.s1(i2).G0.isEmpty()) {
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
                ue4.g(th, true);
            }
        }
        return f0;
    }

    public static int o() {
        int i2 = j1;
        if (i2 != -1) {
            return i2;
        }
        int i3 = i1;
        if (i3 == -1) {
            int u2 = u();
            i1 = u2;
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
        int i2 = t + 1;
        t = i2;
        if (i2 >= 3) {
            if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        if (i2 != 6) {
                            if (i2 != 7) {
                                r = 30000L;
                            } else {
                                r = 25000L;
                            }
                        } else {
                            r = 20000L;
                        }
                    } else {
                        r = 15000L;
                    }
                } else {
                    r = 10000L;
                }
            } else {
                r = 5000L;
            }
            s = SystemClock.elapsedRealtime();
        }
        x();
    }

    public static void s() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lka.s():void");
    }

    public static void t() {
        if (!v1) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
            s29 c2 = s29.c(sharedPreferences);
            v1 = true;
            u1.clear();
            w1 = null;
            String string = sharedPreferences.getString("proxy_list", null);
            if (!TextUtils.isEmpty(string)) {
                SerializedData serializedData = new SerializedData(Base64.decode(string, 0));
                int readInt32 = serializedData.readInt32(false);
                if (readInt32 == -1) {
                    byte readByte = serializedData.readByte(false);
                    if (readByte != 2 && readByte != 3) {
                        ue4.d("Unknown proxy schema version: " + ((int) readByte));
                    } else {
                        int readInt322 = serializedData.readInt32(false);
                        for (int i2 = 0; i2 < readInt322; i2++) {
                            kka a2 = kka.a(readByte, serializedData);
                            u1.add(0, a2);
                            if (w1 == null && c2.g() && c2.equals(a2.a)) {
                                w1 = a2;
                            }
                        }
                    }
                } else {
                    for (int i3 = 0; i3 < readInt32; i3++) {
                        kka a3 = kka.a(0, serializedData);
                        u1.add(0, a3);
                        if (w1 == null && c2.g() && c2.equals(a3.a)) {
                            w1 = a3;
                        }
                    }
                }
                serializedData.cleanup();
            }
            if (w1 == null && c2.g()) {
                kka kkaVar = new kka(c2);
                w1 = kkaVar;
                u1.add(0, kkaVar);
            }
        }
    }

    public static int u() {
        int ceil;
        long j2;
        String c2;
        int i2 = Build.VERSION.SDK_INT;
        int i3 = ConnectionsManager.CPU_COUNT;
        int memoryClass = ((ActivityManager) a.b.getSystemService("activity")).getMemoryClass();
        int i4 = 0;
        if (i2 >= 31 && (c2 = cx9.c()) != null) {
            int hashCode = c2.toUpperCase().hashCode();
            int i5 = 0;
            while (true) {
                int[] iArr = t1;
                if (i5 >= iArr.length) {
                    break;
                } else if (iArr[i5] == hashCode) {
                    return 0;
                } else {
                    i5++;
                }
            }
        }
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < i3; i8++) {
            try {
                Locale locale = Locale.ENGLISH;
                RandomAccessFile randomAccessFile = new RandomAccessFile("/sys/devices/system/cpu/cpu" + i8 + "/cpufreq/cpuinfo_max_freq", "r");
                String readLine = randomAccessFile.readLine();
                if (readLine != null) {
                    i7 += Utilities.z(readLine).intValue() / 1000;
                    i6++;
                }
                randomAccessFile.close();
            } catch (Throwable unused) {
            }
        }
        if (i6 == 0) {
            ceil = -1;
        } else {
            ceil = (int) Math.ceil(i7 / i6);
        }
        try {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) a.b.getSystemService("activity")).getMemoryInfo(memoryInfo);
            j2 = memoryInfo.totalMem;
        } catch (Exception unused2) {
            j2 = -1;
        }
        if (i3 > 2 && memoryClass > 100 && ((i3 > 4 || ceil == -1 || ceil > 1250) && ((i3 > 4 || ceil > 1300 || memoryClass > 128 || i2 > 24) && (j2 == -1 || j2 >= 2147483648L)))) {
            if (i3 >= 8 && memoryClass > 160) {
                if (ceil == -1) {
                    i4 = 2;
                }
            }
            i4 = 1;
        }
        if (d21.a) {
            StringBuilder p2 = wt2.p("device performance info selected_class = ", i4, " (cpu_count = ", i3, ", freq = ");
            wt2.w(p2, ceil, ", memoryClass = ", memoryClass, ", android version ");
            p2.append(i2);
            p2.append(", manufacture ");
            p2.append(Build.MANUFACTURER);
            p2.append(", screenRefreshRate=");
            p2.append(ol.r);
            p2.append(", screenMaxRefreshRate=");
            p2.append(ol.s);
            p2.append(")");
            ue4.b(p2.toString());
        }
        return i4;
    }

    public static void v(int i2) {
        SharedPreferences.Editor edit = yg7.e1().edit();
        j1 = i2;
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
                edit.putBoolean("saveIncomingPhotos", x);
                edit.putString("passcodeHash1", q);
                byte[] bArr = u;
                if (bArr.length > 0) {
                    str = Base64.encodeToString(bArr, 0);
                } else {
                    str = "";
                }
                edit.putString("passcodeSalt", str);
                edit.putBoolean("appLocked", v);
                edit.putInt("passcodeType", p);
                edit.putLong("passcodeRetryInMs", r);
                edit.putLong("lastUptimeMillis", s);
                edit.putInt("badPasscodeTries", t);
                edit.putInt("autoLockIn", w);
                edit.putInt("lastPauseTime", z);
                edit.putBoolean("useFingerprint", B);
                edit.putBoolean("walletUseFingerprintLock", c0);
                edit.putBoolean("allowScreenCapture", y);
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
                edit.putBoolean("sortContactsByName", G0);
                edit.putBoolean("sortFilesByName", H0);
                edit.putInt("textSelectionHintShows", H);
                edit.putInt("scheduledOrNoSoundHintShows", I);
                edit.putLong("scheduledOrNoSoundHintSeenAt", J);
                edit.putInt("scheduledHintShows", K);
                edit.putLong("scheduledHintSeenAt", L);
                edit.putBoolean("forwardingOptionsHintShown", N);
                edit.putBoolean("replyingOptionsHintShown", O);
                edit.putInt("lockRecordAudioVideoHint", M);
                if (!TextUtils.isEmpty(d0)) {
                    str3 = d0;
                } else {
                    str3 = "";
                }
                edit.putString("storageCacheDir", str3);
                edit.putBoolean("proxyRotationEnabled", V0);
                edit.putInt("proxyRotationTimeout", W0);
                TLRPC.TL_help_appUpdate tL_help_appUpdate = e1;
                if (tL_help_appUpdate != null) {
                    try {
                        SerializedData serializedData = new SerializedData(tL_help_appUpdate.getObjectSize());
                        e1.serializeToStream(serializedData);
                        edit.putString("appUpdate", Base64.encodeToString(serializedData.toByteArray(), 0));
                        edit.putInt("appUpdateBuild", f1);
                        serializedData.cleanup();
                    } catch (Exception unused) {
                    }
                } else {
                    edit.remove("appUpdate");
                }
                edit.putLong("appUpdateCheckTime", g1);
                edit.apply();
                SharedPreferences.Editor edit2 = a.b.getSharedPreferences("mainconfig", 0).edit();
                edit2.putBoolean("hasEmailLogin", h1);
                edit2.putBoolean("floatingDebugActive", s1);
                edit2.putBoolean("record_via_sco", q0);
                edit2.apply();
            } catch (Exception e2) {
                ue4.g(e2, true);
            }
        }
    }

    public static void y() {
        ArrayList arrayList = new ArrayList(u1);
        Collections.sort(arrayList, new oq7((byte) 28));
        SerializedData serializedData = new SerializedData();
        serializedData.writeInt32(-1);
        serializedData.writeByte(3);
        int size = arrayList.size();
        serializedData.writeInt32(size);
        int i2 = size - 1;
        while (true) {
            int i3 = 0;
            if (i2 >= 0) {
                kka kkaVar = (kka) arrayList.get(i2);
                serializedData.writeString(kkaVar.a.b);
                serializedData.writeInt32(kkaVar.a.c);
                serializedData.writeString(kkaVar.a.d);
                serializedData.writeString(kkaVar.a.e);
                serializedData.writeString(kkaVar.a.f);
                serializedData.writeInt64(kkaVar.b);
                serializedData.writeInt64(kkaVar.e);
                int F2 = np8.F(kkaVar.a.a);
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
        E = i2;
        SharedPreferences.Editor edit = yg7.e1().edit();
        edit.putInt("keep_media", E);
        edit.apply();
    }
}
