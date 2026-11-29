package defpackage;

import android.os.StatFs;
import android.text.TextUtils;
import android.util.LongSparseArray;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
public final class e71 implements Runnable {
    public final byte a;
    public final z71 b;

    public e71(z71 z71Var, byte b) {
        this.a = b;
        this.b = z71Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                z71 z71Var = this.b;
                z71Var.resumeDelayedFragmentAnimation();
                z71Var.L = false;
                z71Var.A0(true);
                z71Var.y0();
                return;
            case 1:
                z71 z71Var2 = this.b;
                z71Var2.getFileLoader().d.c();
                d81 d81Var = new d81(false);
                LongSparseArray longSparseArray = new LongSparseArray();
                z71Var2.k0(ad4.j(4), 6, longSparseArray, d81Var);
                z71Var2.k0(ad4.j(0), 0, longSparseArray, d81Var);
                z71Var2.k0(ad4.j(100), 0, longSparseArray, d81Var);
                z71Var2.k0(ad4.j(2), 1, longSparseArray, d81Var);
                z71Var2.k0(ad4.j(101), 1, longSparseArray, d81Var);
                z71Var2.k0(ad4.j(1), 4, longSparseArray, d81Var);
                z71Var2.k0(ad4.j(6), 6, longSparseArray, d81Var);
                z71Var2.k0(ad4.j(3), 2, longSparseArray, d81Var);
                z71Var2.k0(ad4.j(5), 2, longSparseArray, d81Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (int i = 0; i < longSparseArray.size(); i++) {
                    t71 t71Var = (t71) longSparseArray.valueAt(i);
                    arrayList.add(t71Var);
                    if (z71Var2.getMessagesController().c2(((t71) arrayList.get(i)).a) == null) {
                        long j = t71Var.a;
                        if (j > 0) {
                            arrayList2.add(Long.valueOf(j));
                        } else {
                            arrayList3.add(Long.valueOf(j));
                        }
                    }
                }
                Collections.sort(d81Var.d, new ta((byte) 14));
                Collections.sort(d81Var.e, new ta((byte) 14));
                Collections.sort(d81Var.f, new ta((byte) 14));
                Collections.sort(d81Var.g, new ta((byte) 14));
                Collections.sort(d81Var.h, new ta((byte) 14));
                z71Var2.getMessagesStorage().a.c(new g71(z71Var2, arrayList2, arrayList3, arrayList, d81Var, (byte) 0));
                return;
            default:
                z71 z71Var3 = this.b;
                z71Var3.f = z71.n0(ad4.j(4), 5);
                if (!z71.i0) {
                    z71Var3.n = z71.n0(ad4.j(4), 4);
                    if (!z71.i0) {
                        long n0 = z71.n0(ad4.j(0), 0);
                        z71Var3.y = n0;
                        z71Var3.y = z71.n0(ad4.j(100), 0) + n0;
                        if (!z71.i0) {
                            long n02 = z71.n0(ad4.j(2), 0);
                            z71Var3.E = n02;
                            z71Var3.E = z71.n0(ad4.j(101), 0) + n02;
                            if (!z71.i0) {
                                z71Var3.F = z71.n0(hm.O0(), 1);
                                boolean z = f21.a;
                                if (!z71.i0) {
                                    long n03 = z71.n0(ad4.j(3), 1);
                                    z71Var3.r = n03;
                                    z71Var3.r = z71.n0(ad4.j(5), 1) + n03;
                                    if (!z71.i0) {
                                        long n04 = z71.n0(ad4.j(3), 2);
                                        z71Var3.x = n04;
                                        z71Var3.x = z71.n0(ad4.j(5), 2) + n04;
                                        if (!z71.i0) {
                                            z71Var3.G = z71.n0(new File(ad4.j(4), "acache"), 0);
                                            if (!z71.i0) {
                                                z71Var3.h = z71.n0(ad4.j(4), 3);
                                                if (!z71.i0) {
                                                    z71Var3.G += z71Var3.h;
                                                    z71Var3.s = z71.n0(ad4.j(1), 0);
                                                    z71Var3.w = z71.n0(ad4.j(6), 0);
                                                    if (!z71.i0) {
                                                        long j2 = z71Var3.f + z71Var3.n + z71Var3.E + z71Var3.F + z71Var3.s + z71Var3.y + z71Var3.r + z71Var3.x + z71Var3.w + z71Var3.G;
                                                        z71.k0 = Long.valueOf(j2);
                                                        z71Var3.H = j2;
                                                        z71.j0 = System.currentTimeMillis();
                                                        ArrayList c1 = hm.c1();
                                                        File file = (File) c1.get(0);
                                                        file.getAbsolutePath();
                                                        if (!TextUtils.isEmpty(rha.e0)) {
                                                            int size = c1.size();
                                                            for (int i2 = 0; i2 < size; i2++) {
                                                                File file2 = (File) c1.get(i2);
                                                                if (file2.getAbsolutePath().startsWith(rha.e0)) {
                                                                    file = file2;
                                                                }
                                                            }
                                                        }
                                                        try {
                                                            StatFs statFs = new StatFs(file.getPath());
                                                            long blockSizeLong = statFs.getBlockSizeLong();
                                                            long availableBlocksLong = statFs.getAvailableBlocksLong();
                                                            z71Var3.I = statFs.getBlockCountLong() * blockSizeLong;
                                                            z71Var3.J = availableBlocksLong * blockSizeLong;
                                                        } catch (Exception e) {
                                                            fd4.g(e, true);
                                                        }
                                                        hm.c3(new e71(z71Var3, (byte) 0));
                                                        ld4 ld4Var = z71Var3.getFileLoader().d;
                                                        ld4Var.d();
                                                        ld4Var.a.c(new e71(z71Var3, (byte) 1));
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
