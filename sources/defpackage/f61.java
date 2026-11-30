package defpackage;

import android.os.StatFs;
import android.text.TextUtils;
import android.util.LongSparseArray;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
public final class f61 implements Runnable {
    public final byte a;
    public final a71 b;

    public f61(a71 a71Var, byte b) {
        this.a = b;
        this.b = a71Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                a71 a71Var = this.b;
                a71Var.resumeDelayedFragmentAnimation();
                a71Var.L = false;
                a71Var.z0(true);
                a71Var.x0();
                return;
            case 1:
                a71 a71Var2 = this.b;
                a71Var2.getFileLoader().d.c();
                e71 e71Var = new e71(false);
                LongSparseArray longSparseArray = new LongSparseArray();
                a71Var2.i0(tc4.k(4), 6, longSparseArray, e71Var);
                a71Var2.i0(tc4.k(0), 0, longSparseArray, e71Var);
                a71Var2.i0(tc4.k(100), 0, longSparseArray, e71Var);
                a71Var2.i0(tc4.k(2), 1, longSparseArray, e71Var);
                a71Var2.i0(tc4.k(101), 1, longSparseArray, e71Var);
                a71Var2.i0(tc4.k(1), 4, longSparseArray, e71Var);
                a71Var2.i0(tc4.k(6), 6, longSparseArray, e71Var);
                a71Var2.i0(tc4.k(3), 2, longSparseArray, e71Var);
                a71Var2.i0(tc4.k(5), 2, longSparseArray, e71Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (int i = 0; i < longSparseArray.size(); i++) {
                    u61 u61Var = (u61) longSparseArray.valueAt(i);
                    arrayList.add(u61Var);
                    if (a71Var2.getMessagesController().b2(((u61) arrayList.get(i)).a) == null) {
                        long j = u61Var.a;
                        if (j > 0) {
                            arrayList2.add(Long.valueOf(j));
                        } else {
                            arrayList3.add(Long.valueOf(j));
                        }
                    }
                }
                Collections.sort(e71Var.d, new sa((byte) 14));
                Collections.sort(e71Var.e, new sa((byte) 14));
                Collections.sort(e71Var.f, new sa((byte) 14));
                Collections.sort(e71Var.g, new sa((byte) 14));
                Collections.sort(e71Var.h, new sa((byte) 14));
                a71Var2.getMessagesStorage().a.c(new h61(a71Var2, arrayList2, arrayList3, arrayList, e71Var, (byte) 0));
                return;
            default:
                a71 a71Var3 = this.b;
                a71Var3.f = a71.l0(tc4.k(4), 5);
                if (!a71.i0) {
                    a71Var3.n = a71.l0(tc4.k(4), 4);
                    if (!a71.i0) {
                        long l0 = a71.l0(tc4.k(0), 0);
                        a71Var3.y = l0;
                        a71Var3.y = a71.l0(tc4.k(100), 0) + l0;
                        if (!a71.i0) {
                            long l02 = a71.l0(tc4.k(2), 0);
                            a71Var3.E = l02;
                            a71Var3.E = a71.l0(tc4.k(101), 0) + l02;
                            if (!a71.i0) {
                                a71Var3.F = a71.l0(gl.P0(), 1);
                                boolean z = g11.a;
                                if (!a71.i0) {
                                    long l03 = a71.l0(tc4.k(3), 1);
                                    a71Var3.r = l03;
                                    a71Var3.r = a71.l0(tc4.k(5), 1) + l03;
                                    if (!a71.i0) {
                                        long l04 = a71.l0(tc4.k(3), 2);
                                        a71Var3.x = l04;
                                        a71Var3.x = a71.l0(tc4.k(5), 2) + l04;
                                        if (!a71.i0) {
                                            a71Var3.G = a71.l0(new File(tc4.k(4), "acache"), 0);
                                            if (!a71.i0) {
                                                a71Var3.h = a71.l0(tc4.k(4), 3);
                                                if (!a71.i0) {
                                                    a71Var3.G += a71Var3.h;
                                                    a71Var3.s = a71.l0(tc4.k(1), 0);
                                                    a71Var3.w = a71.l0(tc4.k(6), 0);
                                                    if (!a71.i0) {
                                                        long j2 = a71Var3.f + a71Var3.n + a71Var3.E + a71Var3.F + a71Var3.s + a71Var3.y + a71Var3.r + a71Var3.x + a71Var3.w + a71Var3.G;
                                                        a71.k0 = Long.valueOf(j2);
                                                        a71Var3.H = j2;
                                                        a71.j0 = System.currentTimeMillis();
                                                        ArrayList d1 = gl.d1();
                                                        File file = (File) d1.get(0);
                                                        file.getAbsolutePath();
                                                        if (!TextUtils.isEmpty(kha.e0)) {
                                                            int size = d1.size();
                                                            for (int i2 = 0; i2 < size; i2++) {
                                                                File file2 = (File) d1.get(i2);
                                                                if (file2.getAbsolutePath().startsWith(kha.e0)) {
                                                                    file = file2;
                                                                }
                                                            }
                                                        }
                                                        try {
                                                            StatFs statFs = new StatFs(file.getPath());
                                                            long blockSizeLong = statFs.getBlockSizeLong();
                                                            long availableBlocksLong = statFs.getAvailableBlocksLong();
                                                            a71Var3.I = statFs.getBlockCountLong() * blockSizeLong;
                                                            a71Var3.J = availableBlocksLong * blockSizeLong;
                                                        } catch (Exception e) {
                                                            yc4.g(e, true);
                                                        }
                                                        gl.d3(new f61(a71Var3, (byte) 0));
                                                        ed4 ed4Var = a71Var3.getFileLoader().d;
                                                        ed4Var.d();
                                                        ed4Var.a.c(new f61(a71Var3, (byte) 1));
                                                        return;
                                                    }
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
