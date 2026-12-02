package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Environment;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.Window;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
public final class f54 implements ov4 {
    public static HashMap E;
    public static final String[] e = {"/dev/socket/genyd", "/dev/socket/baseband_genyd"};
    public static final String[] f = {"goldfish"};
    public static final String[] h = {"/dev/socket/qemud", "/dev/qemu_pipe"};
    public static final String[] n = {"ueventd.android_x86.rc", "x86.prop", "ueventd.ttVM_x86.rc", "init.ttVM_x86.rc", "fstab.ttVM_x86", "fstab.vbox86", "init.vbox86.rc", "ueventd.vbox86.rc"};
    public static final String[] r = {"fstab.andy", "ueventd.andy.rc"};
    public static final String[] s = {"fstab.nox", "init.nox.rc", "ueventd.nox.rc", "/BigNoxGameHD", "/YSLauncher"};
    public static final String[] w = {"/Android/data/com.bluestacks.home", "/Android/data/com.bluestacks.settings"};
    public static final j5[] x = {new j5("init.svc.qemud", null), new j5("init.svc.qemu-props", null), new j5("qemu.hw.mainkeys", null), new j5("qemu.sf.fake_camera", null), new j5("qemu.sf.lcd_density", null), new j5("ro.bootloader", "unknown"), new j5("ro.bootmode", "unknown"), new j5("ro.hardware", "goldfish"), new j5("ro.kernel.android.qemud", null), new j5("ro.kernel.qemu.gles", null), new j5("ro.kernel.qemu", "1"), new j5("ro.product.device", "generic"), new j5("ro.product.model", "sdk"), new j5("ro.product.name", "sdk"), new j5("ro.serialno", null)};
    public static f54 y;
    public boolean a;
    public boolean b;
    public Object c;
    public Object d;

    public f54(Window window, cn4 cn4Var) {
        this.a = false;
        this.b = false;
        this.c = window;
        this.d = cn4Var;
    }

    public static boolean d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f54.d():boolean");
    }

    public static f54 l(Context context) {
        if (context != null) {
            f54 f54Var = y;
            if (f54Var == null) {
                Context applicationContext = context.getApplicationContext();
                ?? obj = new Object();
                ArrayList arrayList = new ArrayList();
                obj.d = arrayList;
                obj.c = applicationContext;
                arrayList.add("com.google.android.launcher.layouts.genymotion");
                arrayList.add("com.bluestacks");
                arrayList.add("com.bignox.app");
                arrayList.add("com.vphone.launcher");
                y = obj;
                return obj;
            }
            return f54Var;
        }
        of6.i("Context must not be null.");
        return null;
    }

    public final void a() {
        if (this.a) {
            return;
        }
        this.a = true;
        i();
    }

    public final boolean b(int i) {
        SparseArray sparseArray = (SparseArray) this.c;
        boolean z = this.b;
        bw1 bw1Var = (bw1) this.d;
        ArrayList arrayList = bw1Var.M6;
        int i2 = i - bw1Var.D0.K;
        if (i2 >= 0 && i2 < arrayList.size()) {
            t87 t87Var = (t87) arrayList.get(i2);
            if (t87Var.U == 0) {
                if (!z) {
                    if (sparseArray.get(t87Var.e1(), null) == null) {
                        return true;
                    }
                    return false;
                } else if (sparseArray.get(t87Var.e1(), null) != null) {
                    return true;
                } else {
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public final boolean c() {
        String str;
        String[] split;
        Context context = (Context) this.c;
        ds.b(context, "android.permission.READ_PHONE_STATE");
        if (e(1, e) || e(2, r) || e(3, s) || e(4, w)) {
            return true;
        }
        File[] fileArr = {new File("/proc/tty/drivers"), new File("/proc/cpuinfo")};
        for (int i = 0; i < 2; i++) {
            File file = fileArr[i];
            if (file.exists() && file.canRead()) {
                byte[] bArr = new byte[1024];
                try {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    fileInputStream.read(bArr);
                    fileInputStream.close();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                if (new String(bArr).contains(f[0])) {
                    return true;
                }
            }
        }
        if (e(5, h)) {
            return true;
        }
        if (ds.b(context, "android.permission.INTERNET") == 0) {
            String[] strArr = {"/system/bin/netcfg"};
            StringBuilder sb = new StringBuilder();
            try {
                ProcessBuilder processBuilder = new ProcessBuilder(strArr);
                processBuilder.directory(new File("/system/bin/"));
                processBuilder.redirectErrorStream(true);
                InputStream inputStream = processBuilder.start().getInputStream();
                byte[] bArr2 = new byte[1024];
                while (inputStream.read(bArr2) != -1) {
                    sb.append(new String(bArr2));
                }
                inputStream.close();
            } catch (Exception unused) {
            }
            String sb2 = sb.toString();
            if (!TextUtils.isEmpty(sb2)) {
                for (String str2 : sb2.split("\n")) {
                    if ((str2.contains("wlan0") || str2.contains("tunl0") || str2.contains("eth0")) && str2.contains("10.0.2.15")) {
                        return true;
                    }
                }
            }
        }
        int i2 = 0;
        for (int i3 = 0; i3 < 15; i3++) {
            j5 j5Var = x[i3];
            String str3 = j5Var.a;
            try {
                Class<?> loadClass = context.getClassLoader().loadClass("android.os.SystemProperties");
                str = (String) loadClass.getMethod("get", String.class).invoke(loadClass, str3);
            } catch (Exception unused2) {
                str = null;
            }
            String str4 = j5Var.b;
            if (str4 == null && str != null) {
                i2++;
            }
            if (str4 != null && str.contains(str4)) {
                i2++;
            }
        }
        if (i2 >= 5 && e(6, n)) {
            return true;
        }
        return false;
    }

    public final boolean e(int i, String[] strArr) {
        File file;
        for (String str : strArr) {
            if (ds.b((Context) this.c, "android.permission.READ_EXTERNAL_STORAGE") == 0) {
                if ((str.contains("/") && i == 3) || i == 4) {
                    file = new File(Environment.getExternalStorageDirectory() + str);
                } else {
                    file = new File(str);
                }
            } else {
                file = new File(str);
            }
            if (file.exists()) {
                return true;
            }
        }
        return false;
    }

    public final void f() {
        if (!this.a) {
            this.a = true;
            vl4 vl4Var = (vl4) this.c;
            if (vl4Var != null) {
                vl4Var.run();
            }
            q55 q55Var = (q55) this.d;
            if (q55Var != null && !this.b) {
                q55Var.run();
            }
        }
    }

    public final void g() {
        if (!this.a) {
            return;
        }
        this.a = false;
        i();
    }

    public final boolean h() {
        if (this.a) {
            return this.b;
        }
        boolean z = true;
        try {
            this.a = true;
            boolean z2 = this.b;
            if (!z2) {
                z2 = d();
                this.b = z2;
            }
            if (!z2) {
                z2 = c();
                this.b = z2;
            }
            if (!z2) {
                ArrayList arrayList = (ArrayList) this.d;
                if (!arrayList.isEmpty()) {
                    PackageManager packageManager = ((Context) this.c).getPackageManager();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage((String) obj);
                        if (launchIntentForPackage != null && !packageManager.queryIntentActivities(launchIntentForPackage, 65536).isEmpty()) {
                            break;
                        }
                    }
                }
                z = false;
                this.b = z;
                z2 = z;
            }
            if (!z2) {
                boolean a = ekd.a();
                this.b = a;
                return a;
            }
            return z2;
        } catch (Exception unused) {
            return false;
        }
    }

    public final void i() {
        boolean z;
        int intValue;
        int i = 1;
        if (this.a && ((cn4) this.d).run()) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.b) {
            this.b = z;
            if (!z) {
                i = -1;
            }
            Window window = (Window) this.c;
            HashMap hashMap = E;
            if (hashMap == null) {
                hashMap = new HashMap();
                E = hashMap;
            }
            Integer num = (Integer) hashMap.get(window);
            if (num == null) {
                intValue = 0;
            } else {
                intValue = num.intValue();
            }
            int max = Math.max(0, intValue + i);
            HashMap hashMap2 = E;
            if (max <= 0) {
                hashMap2.remove(window);
            } else {
                hashMap2.put(window, Integer.valueOf(max));
            }
            if (window != null) {
                HashMap hashMap3 = E;
                if (hashMap3 != null && hashMap3.get(window) != null) {
                    window.addFlags(8192);
                    ol.g2();
                    return;
                }
                window.clearFlags(8192);
                ol.g2();
            }
        }
    }

    public final void j(float r8, float r9, int r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f54.j(float, float, int, boolean):void");
    }

    @Override
    public final void onSuccess(Object obj) {
        v07 v07Var = (v07) obj;
        v17 v17Var = ((n27) this.d).j;
        j27 j27Var = new j27(this, v07Var, this.a, this.b, (u07) this.c, (byte) 0);
        v17Var.getClass();
        j27Var.run();
    }

    public f54(vl4 vl4Var, q55 q55Var) {
        this.c = vl4Var;
        this.d = q55Var;
    }

    @Override
    public final void k(Throwable th) {
    }
}
