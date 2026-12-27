package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Debug;
import android.util.Log;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Scanner;
public abstract class tr2 {
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final int[] b = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};
    public static final int[] c = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    public static synchronized long a(Context context) {
        long j;
        synchronized (tr2.class) {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
            j = memoryInfo.totalMem;
        }
        return j;
    }

    public static void b(Closeable closeable, String str) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                Log.e("FirebaseCrashlytics", str, e);
            }
        }
    }

    public static boolean c(Context context, String str, boolean z) {
        Resources resources;
        if (context != null && (resources = context.getResources()) != null) {
            int e = e(context, str, "bool");
            if (e > 0) {
                return resources.getBoolean(e);
            }
            int e2 = e(context, str, "string");
            if (e2 > 0) {
                return Boolean.parseBoolean(context.getString(e2));
            }
        }
        return z;
    }

    public static int d() {
        boolean h = h();
        ?? r0 = h;
        if (i()) {
            r0 = (h ? 1 : 0) | true;
        }
        if (!Debug.isDebuggerConnected() && !Debug.waitingForDebugger()) {
            return r0;
        }
        return r0 | 4;
    }

    public static int e(Context context, String str, String str2) {
        String packageName;
        Resources resources = context.getResources();
        int i = context.getApplicationContext().getApplicationInfo().icon;
        if (i > 0) {
            try {
                packageName = context.getResources().getResourcePackageName(i);
                if ("android".equals(packageName)) {
                    packageName = context.getPackageName();
                }
            } catch (Resources.NotFoundException unused) {
                packageName = context.getPackageName();
            }
        } else {
            packageName = context.getPackageName();
        }
        return resources.getIdentifier(str, str2, packageName);
    }

    public static int f(xg1 xg1Var) {
        int f = xg1Var.f(4);
        if (f == 15) {
            if (xg1Var.b() >= 24) {
                return xg1Var.f(24);
            }
            throw we8.a("AAC header insufficient data", null);
        } else if (f < 13) {
            return b[f];
        } else {
            throw we8.a("AAC header wrong Sampling Frequency Index", null);
        }
    }

    public static String g(byte[] bArr) {
        char[] cArr = new char[bArr.length << 1];
        for (int i = 0; i < bArr.length; i++) {
            byte b2 = bArr[i];
            int i2 = i << 1;
            char[] cArr2 = a;
            cArr[i2] = cArr2[(b2 & 255) >>> 4];
            cArr[i2 + 1] = cArr2[b2 & 15];
        }
        return new String(cArr);
    }

    public static boolean h() {
        if (!Build.PRODUCT.contains("sdk")) {
            String str = Build.HARDWARE;
            if (!str.contains("goldfish") && !str.contains("ranchu")) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean i() {
        boolean h = h();
        String str = Build.TAGS;
        if ((!h && str != null && str.contains("test-keys")) || xr1.t("/system/app/Superuser.apk")) {
            return true;
        }
        File file = new File("/system/xbin/su");
        if (!h && file.exists()) {
            return true;
        }
        return false;
    }

    public static g1 j(xg1 xg1Var, boolean z) {
        int f = xg1Var.f(5);
        if (f == 31) {
            f = xg1Var.f(6) + 32;
        }
        int f2 = f(xg1Var);
        int f3 = xg1Var.f(4);
        String i = ayb.i(f, "mp4a.40.");
        if (f == 5 || f == 29) {
            f2 = f(xg1Var);
            int f4 = xg1Var.f(5);
            if (f4 == 31) {
                f4 = xg1Var.f(6) + 32;
            }
            f = f4;
            if (f == 22) {
                f3 = xg1Var.f(4);
            }
        }
        if (z) {
            if (f != 1 && f != 2 && f != 3 && f != 4 && f != 6 && f != 7 && f != 17) {
                switch (f) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw we8.d("Unsupported audio object type: " + f);
                }
            }
            if (xg1Var.e()) {
                rmf.g("AacUtil", "Unexpected frameLengthFlag = 1");
            }
            if (xg1Var.e()) {
                xg1Var.n(14);
            }
            boolean e = xg1Var.e();
            if (f3 != 0) {
                if (f == 6 || f == 20) {
                    xg1Var.n(3);
                }
                if (e) {
                    if (f == 22) {
                        xg1Var.n(16);
                    }
                    if (f == 17 || f == 19 || f == 20 || f == 23) {
                        xg1Var.n(3);
                    }
                    xg1Var.n(1);
                }
                switch (f) {
                    case 17:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        int f5 = xg1Var.f(2);
                        if (f5 == 2 || f5 == 3) {
                            throw we8.d("Unsupported epConfig: " + f5);
                        }
                }
            } else {
                yaf.a();
                return null;
            }
        }
        int i2 = c[f3];
        if (i2 != -1) {
            ?? obj = new Object();
            obj.a = f2;
            obj.b = i2;
            obj.c = i;
            return obj;
        }
        throw we8.a(null, null);
    }

    public static String k(String str) {
        byte[] bytes = str.getBytes();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(bytes);
            return g(messageDigest.digest());
        } catch (NoSuchAlgorithmException e) {
            Log.e("FirebaseCrashlytics", "Could not create hashing algorithm: SHA-1, returning empty string.", e);
            return "";
        }
    }

    public static String l(FileInputStream fileInputStream) {
        String str;
        Scanner useDelimiter = new Scanner(fileInputStream).useDelimiter("\\A");
        try {
            if (useDelimiter.hasNext()) {
                str = useDelimiter.next();
            } else {
                str = "";
            }
            useDelimiter.close();
            return str;
        } catch (Throwable th) {
            if (useDelimiter != null) {
                try {
                    useDelimiter.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
