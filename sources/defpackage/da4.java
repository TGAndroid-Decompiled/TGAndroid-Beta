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
public final class da4 implements e25 {
    public static da4 H;
    public static HashMap I;
    public static final String[] f = {"/dev/socket/genyd", "/dev/socket/baseband_genyd"};
    public static final String[] h = {"goldfish"};
    public static final String[] n = {"/dev/socket/qemud", "/dev/qemu_pipe"};
    public static final String[] r = {"ueventd.android_x86.rc", "x86.prop", "ueventd.ttVM_x86.rc", "init.ttVM_x86.rc", "fstab.ttVM_x86", "fstab.vbox86", "init.vbox86.rc", "ueventd.vbox86.rc"};
    public static final String[] s = {"fstab.andy", "ueventd.andy.rc"};
    public static final String[] w = {"fstab.nox", "init.nox.rc", "ueventd.nox.rc", "/BigNoxGameHD", "/YSLauncher"};
    public static final String[] x = {"/Android/data/com.bluestacks.home", "/Android/data/com.bluestacks.settings"};
    public static final z53[] y = {new z53("init.svc.qemud", null, (byte) 2), new z53("init.svc.qemu-props", null, (byte) 2), new z53("qemu.hw.mainkeys", null, (byte) 2), new z53("qemu.sf.fake_camera", null, (byte) 2), new z53("qemu.sf.lcd_density", null, (byte) 2), new z53("ro.bootloader", "unknown", (byte) 2), new z53("ro.bootmode", "unknown", (byte) 2), new z53("ro.hardware", "goldfish", (byte) 2), new z53("ro.kernel.android.qemud", null, (byte) 2), new z53("ro.kernel.qemu.gles", null, (byte) 2), new z53("ro.kernel.qemu", "1", (byte) 2), new z53("ro.product.device", "generic", (byte) 2), new z53("ro.product.model", "sdk", (byte) 2), new z53("ro.product.name", "sdk", (byte) 2), new z53("ro.serialno", null, (byte) 2)};
    public final byte a;
    public boolean b;
    public boolean c;
    public Object d;
    public Object e;

    public da4(Context context) {
        this.a = (byte) 0;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.d = context;
        arrayList.add("com.google.android.launcher.layouts.genymotion");
        arrayList.add("com.bluestacks");
        arrayList.add("com.bignox.app");
        arrayList.add("com.vphone.launcher");
    }

    public static boolean d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.da4.d():boolean");
    }

    public static da4 l(Context context) {
        if (context != null) {
            da4 da4Var = H;
            if (da4Var == null) {
                da4 da4Var2 = new da4(context.getApplicationContext());
                H = da4Var2;
                return da4Var2;
            }
            return da4Var;
        }
        wo6.j("Context must not be null.");
        return null;
    }

    public final void a() {
        if (this.b) {
            return;
        }
        this.b = true;
        j();
    }

    public final boolean b(int i) {
        SparseArray sparseArray = (SparseArray) this.d;
        boolean z = this.c;
        yx1 yx1Var = (yx1) this.e;
        ArrayList arrayList = yx1Var.Q6;
        int i2 = i - yx1Var.H0.N;
        if (i2 >= 0 && i2 < arrayList.size()) {
            fi7 fi7Var = (fi7) arrayList.get(i2);
            if (fi7Var.U == fe2.a) {
                if (!z) {
                    if (sparseArray.get(fi7Var.i1(), null) == null) {
                        return true;
                    }
                    return false;
                } else if (sparseArray.get(fi7Var.i1(), null) != null) {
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
        Context context = (Context) this.d;
        ue.b(context, "android.permission.READ_PHONE_STATE");
        if (e(1, f) || e(2, s) || e(3, w) || e(4, x)) {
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
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (new String(bArr).contains(h[0])) {
                    return true;
                }
            }
        }
        if (e(5, n)) {
            return true;
        }
        if (ue.b(context, "android.permission.INTERNET") == 0) {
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
            z53 z53Var = y[i3];
            String str3 = z53Var.b;
            try {
                Class<?> loadClass = context.getClassLoader().loadClass("android.os.SystemProperties");
                str = (String) loadClass.getMethod("get", String.class).invoke(loadClass, str3);
            } catch (Exception unused2) {
                str = null;
            }
            String str4 = z53Var.c;
            if (str4 == null && str != null) {
                i2++;
            }
            if (str4 != null && str.contains(str4)) {
                i2++;
            }
        }
        if (i2 >= 5 && e(6, r)) {
            return true;
        }
        return false;
    }

    public final boolean e(int i, String[] strArr) {
        File file;
        for (String str : strArr) {
            if (ue.b((Context) this.d, "android.permission.READ_EXTERNAL_STORAGE") == 0) {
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
        if (!this.b) {
            this.b = true;
            rb5 rb5Var = (rb5) this.d;
            if (rb5Var != null) {
                rb5Var.run();
            }
            be5 be5Var = (be5) this.e;
            if (be5Var != null && !this.c) {
                be5Var.run();
            }
        }
    }

    public final void h() {
        if (!this.b) {
            return;
        }
        this.b = false;
        j();
    }

    public final boolean i() {
        if (this.b) {
            return this.c;
        }
        boolean z = true;
        try {
            this.b = true;
            boolean z2 = this.c;
            if (!z2) {
                z2 = d();
                this.c = z2;
            }
            if (!z2) {
                z2 = c();
                this.c = z2;
            }
            if (!z2) {
                ArrayList arrayList = (ArrayList) this.e;
                if (!arrayList.isEmpty()) {
                    PackageManager packageManager = ((Context) this.d).getPackageManager();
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
                this.c = z;
                z2 = z;
            }
            if (!z2) {
                boolean a = vrd.a();
                this.c = a;
                return a;
            }
            return z2;
        } catch (Exception unused) {
            return false;
        }
    }

    public final void j() {
        boolean z;
        int intValue;
        int i = 1;
        if (this.b && ((gt4) this.e).mo9run()) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.c) {
            this.c = z;
            if (!z) {
                i = -1;
            }
            Window window = (Window) this.d;
            HashMap hashMap = I;
            if (hashMap == null) {
                hashMap = new HashMap();
                I = hashMap;
            }
            Integer num = (Integer) hashMap.get(window);
            if (num == null) {
                intValue = 0;
            } else {
                intValue = num.intValue();
            }
            int max = Math.max(0, intValue + i);
            HashMap hashMap2 = I;
            if (max <= 0) {
                hashMap2.remove(window);
            } else {
                hashMap2.put(window, Integer.valueOf(max));
            }
            if (window != null) {
                HashMap hashMap3 = I;
                if (hashMap3 != null && hashMap3.get(window) != null) {
                    window.addFlags(8192);
                    cn.j2();
                    return;
                }
                window.clearFlags(8192);
                cn.j2();
            }
        }
    }

    public final void k(float r8, float r9, int r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.da4.k(float, float, int, boolean):void");
    }

    @Override
    public final void onSuccess(Object obj) {
        ia7 ia7Var = (ia7) obj;
        ib7 ib7Var = ((ac7) this.e).j;
        wb7 wb7Var = new wb7(this, ia7Var, this.b, this.c, (ha7) this.d, (byte) 0);
        ib7Var.getClass();
        wb7Var.run();
    }

    public final String toString() {
        String str;
        String str2;
        switch (this.a) {
            case 3:
                if (this.b) {
                    str = "Video";
                } else {
                    str = "Audio";
                }
                if (this.c) {
                    str2 = "Decoder";
                } else {
                    str2 = "Encoder";
                }
                StringBuilder p = j19.p("CodecInfo{type=", str.concat(str2), ", configurationFormat=");
                p.append((String) this.d);
                p.append(", name=");
                p.append((String) this.e);
                p.append('}');
                return p.toString();
            default:
                return super.toString();
        }
    }

    @Override
    public final void g(Throwable th) {
    }

    public da4(Window window, gt4 gt4Var) {
        this.a = (byte) 4;
        this.b = false;
        this.c = false;
        this.d = window;
        this.e = gt4Var;
    }

    public da4(String str, String str2, boolean z, boolean z2) {
        this.a = (byte) 3;
        this.d = str;
        this.b = z;
        this.c = z2;
        this.e = str2;
    }

    public da4(nj0 nj0Var) {
        this.a = (byte) 2;
        nj0Var.getClass();
        this.d = nj0Var;
        this.e = new g67();
    }

    public da4(rb5 rb5Var, be5 be5Var) {
        this.a = (byte) 6;
        this.d = rb5Var;
        this.e = be5Var;
    }

    public da4() {
        this.a = (byte) 7;
    }

    public da4(ac7 ac7Var, ha7 ha7Var, boolean z, boolean z2) {
        this.a = (byte) 5;
        this.e = ac7Var;
        this.d = ha7Var;
        this.b = z;
        this.c = z2;
    }

    public da4(yx1 yx1Var, boolean z, SparseArray sparseArray) {
        this.a = (byte) 1;
        this.e = yx1Var;
        this.c = z;
        this.d = sparseArray;
    }
}
