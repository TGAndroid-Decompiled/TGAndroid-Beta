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
public final class ba4 implements c25 {
    public static ba4 H;
    public static HashMap I;
    public static final String[] f = {"/dev/socket/genyd", "/dev/socket/baseband_genyd"};
    public static final String[] h = {"goldfish"};
    public static final String[] n = {"/dev/socket/qemud", "/dev/qemu_pipe"};
    public static final String[] r = {"ueventd.android_x86.rc", "x86.prop", "ueventd.ttVM_x86.rc", "init.ttVM_x86.rc", "fstab.ttVM_x86", "fstab.vbox86", "init.vbox86.rc", "ueventd.vbox86.rc"};
    public static final String[] s = {"fstab.andy", "ueventd.andy.rc"};
    public static final String[] w = {"fstab.nox", "init.nox.rc", "ueventd.nox.rc", "/BigNoxGameHD", "/YSLauncher"};
    public static final String[] x = {"/Android/data/com.bluestacks.home", "/Android/data/com.bluestacks.settings"};
    public static final x53[] y = {new x53("init.svc.qemud", null, (byte) 2), new x53("init.svc.qemu-props", null, (byte) 2), new x53("qemu.hw.mainkeys", null, (byte) 2), new x53("qemu.sf.fake_camera", null, (byte) 2), new x53("qemu.sf.lcd_density", null, (byte) 2), new x53("ro.bootloader", "unknown", (byte) 2), new x53("ro.bootmode", "unknown", (byte) 2), new x53("ro.hardware", "goldfish", (byte) 2), new x53("ro.kernel.android.qemud", null, (byte) 2), new x53("ro.kernel.qemu.gles", null, (byte) 2), new x53("ro.kernel.qemu", "1", (byte) 2), new x53("ro.product.device", "generic", (byte) 2), new x53("ro.product.model", "sdk", (byte) 2), new x53("ro.product.name", "sdk", (byte) 2), new x53("ro.serialno", null, (byte) 2)};
    public final byte a;
    public boolean b;
    public boolean c;
    public Object d;
    public Object e;

    public ba4(Context context) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ba4.d():boolean");
    }

    public static ba4 l(Context context) {
        if (context != null) {
            ba4 ba4Var = H;
            if (ba4Var == null) {
                ba4 ba4Var2 = new ba4(context.getApplicationContext());
                H = ba4Var2;
                return ba4Var2;
            }
            return ba4Var;
        }
        to6.k("Context must not be null.");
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
        wx1 wx1Var = (wx1) this.e;
        ArrayList arrayList = wx1Var.Q6;
        int i2 = i - wx1Var.H0.N;
        if (i2 >= 0 && i2 < arrayList.size()) {
            qh7 qh7Var = (qh7) arrayList.get(i2);
            if (qh7Var.U == ee2.a) {
                if (!z) {
                    if (sparseArray.get(qh7Var.i1(), null) == null) {
                        return true;
                    }
                    return false;
                } else if (sparseArray.get(qh7Var.i1(), null) != null) {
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
            x53 x53Var = y[i3];
            String str3 = x53Var.b;
            try {
                Class<?> loadClass = context.getClassLoader().loadClass("android.os.SystemProperties");
                str = (String) loadClass.getMethod("get", String.class).invoke(loadClass, str3);
            } catch (Exception unused2) {
                str = null;
            }
            String str4 = x53Var.c;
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
            w85 w85Var = (w85) this.d;
            if (w85Var != null) {
                w85Var.run();
            }
            xd5 xd5Var = (xd5) this.e;
            if (xd5Var != null && !this.c) {
                xd5Var.run();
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
                boolean a = e0e.a();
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
        if (this.b && ((et4) this.e).mo5run()) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ba4.k(float, float, int, boolean):void");
    }

    @Override
    public final void onSuccess(Object obj) {
        t97 t97Var = (t97) obj;
        ta7 ta7Var = ((lb7) this.e).j;
        hb7 hb7Var = new hb7(this, t97Var, this.b, this.c, (s97) this.d, (byte) 0);
        ta7Var.getClass();
        hb7Var.run();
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
                StringBuilder p = k09.p("CodecInfo{type=", str.concat(str2), ", configurationFormat=");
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

    public ba4(Window window, et4 et4Var) {
        this.a = (byte) 4;
        this.b = false;
        this.c = false;
        this.d = window;
        this.e = et4Var;
    }

    public ba4(String str, String str2, boolean z, boolean z2) {
        this.a = (byte) 3;
        this.d = str;
        this.b = z;
        this.c = z2;
        this.e = str2;
    }

    public ba4(nj0 nj0Var) {
        this.a = (byte) 2;
        nj0Var.getClass();
        this.d = nj0Var;
        this.e = new r57();
    }

    public ba4(w85 w85Var, xd5 xd5Var) {
        this.a = (byte) 6;
        this.d = w85Var;
        this.e = xd5Var;
    }

    public ba4() {
        this.a = (byte) 7;
    }

    public ba4(lb7 lb7Var, s97 s97Var, boolean z, boolean z2) {
        this.a = (byte) 5;
        this.e = lb7Var;
        this.d = s97Var;
        this.b = z;
        this.c = z2;
    }

    public ba4(wx1 wx1Var, boolean z, SparseArray sparseArray) {
        this.a = (byte) 1;
        this.e = wx1Var;
        this.c = z;
        this.d = sparseArray;
    }
}
