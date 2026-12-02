package defpackage;

import android.os.StatFs;
import android.text.TextUtils;
import android.util.LongSparseArray;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
public final class c71 implements Runnable {
    public final byte a;
    public final x71 b;

    public c71(x71 x71Var, byte b) {
        this.a = b;
        this.b = x71Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                x71 x71Var = this.b;
                x71Var.resumeDelayedFragmentAnimation();
                x71Var.L = false;
                x71Var.A0(true);
                x71Var.y0();
                return;
            case 1:
                x71 x71Var2 = this.b;
                x71Var2.getFileLoader().d.c();
                b81 b81Var = new b81(false);
                LongSparseArray longSparseArray = new LongSparseArray();
                x71Var2.k0(qe4.k(4), 6, longSparseArray, b81Var);
                x71Var2.k0(qe4.k(0), 0, longSparseArray, b81Var);
                x71Var2.k0(qe4.k(100), 0, longSparseArray, b81Var);
                x71Var2.k0(qe4.k(2), 1, longSparseArray, b81Var);
                x71Var2.k0(qe4.k(101), 1, longSparseArray, b81Var);
                x71Var2.k0(qe4.k(1), 4, longSparseArray, b81Var);
                x71Var2.k0(qe4.k(6), 6, longSparseArray, b81Var);
                x71Var2.k0(qe4.k(3), 2, longSparseArray, b81Var);
                x71Var2.k0(qe4.k(5), 2, longSparseArray, b81Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (int i = 0; i < longSparseArray.size(); i++) {
                    r71 r71Var = (r71) longSparseArray.valueAt(i);
                    arrayList.add(r71Var);
                    if (x71Var2.getMessagesController().b2(((r71) arrayList.get(i)).a) == null) {
                        long j = r71Var.a;
                        if (j > 0) {
                            arrayList2.add(Long.valueOf(j));
                        } else {
                            arrayList3.add(Long.valueOf(j));
                        }
                    }
                }
                Collections.sort(b81Var.d, new ta((byte) 14));
                Collections.sort(b81Var.e, new ta((byte) 14));
                Collections.sort(b81Var.f, new ta((byte) 14));
                Collections.sort(b81Var.g, new ta((byte) 14));
                Collections.sort(b81Var.h, new ta((byte) 14));
                x71Var2.getMessagesStorage().a.c(new e71(x71Var2, arrayList2, arrayList3, arrayList, b81Var, (byte) 0));
                return;
            default:
                x71 x71Var3 = this.b;
                x71Var3.f = x71.n0(qe4.k(4), 5);
                if (!x71.i0) {
                    x71Var3.n = x71.n0(qe4.k(4), 4);
                    if (!x71.i0) {
                        long n0 = x71.n0(qe4.k(0), 0);
                        x71Var3.y = n0;
                        x71Var3.y = x71.n0(qe4.k(100), 0) + n0;
                        if (!x71.i0) {
                            long n02 = x71.n0(qe4.k(2), 0);
                            x71Var3.E = n02;
                            x71Var3.E = x71.n0(qe4.k(101), 0) + n02;
                            if (!x71.i0) {
                                x71Var3.F = x71.n0(ol.P0(), 1);
                                boolean z = d21.a;
                                if (!x71.i0) {
                                    long n03 = x71.n0(qe4.k(3), 1);
                                    x71Var3.r = n03;
                                    x71Var3.r = x71.n0(qe4.k(5), 1) + n03;
                                    if (!x71.i0) {
                                        long n04 = x71.n0(qe4.k(3), 2);
                                        x71Var3.x = n04;
                                        x71Var3.x = x71.n0(qe4.k(5), 2) + n04;
                                        if (!x71.i0) {
                                            x71Var3.G = x71.n0(new File(qe4.k(4), "acache"), 0);
                                            if (!x71.i0) {
                                                x71Var3.h = x71.n0(qe4.k(4), 3);
                                                if (!x71.i0) {
                                                    x71Var3.G += x71Var3.h;
                                                    x71Var3.s = x71.n0(qe4.k(1), 0);
                                                    x71Var3.w = x71.n0(qe4.k(6), 0);
                                                    if (!x71.i0) {
                                                        long j2 = x71Var3.f + x71Var3.n + x71Var3.E + x71Var3.F + x71Var3.s + x71Var3.y + x71Var3.r + x71Var3.x + x71Var3.w + x71Var3.G;
                                                        x71.k0 = Long.valueOf(j2);
                                                        x71Var3.H = j2;
                                                        x71.j0 = System.currentTimeMillis();
                                                        ArrayList d1 = ol.d1();
                                                        File file = (File) d1.get(0);
                                                        file.getAbsolutePath();
                                                        if (!TextUtils.isEmpty(mka.d0)) {
                                                            int size = d1.size();
                                                            for (int i2 = 0; i2 < size; i2++) {
                                                                File file2 = (File) d1.get(i2);
                                                                if (file2.getAbsolutePath().startsWith(mka.d0)) {
                                                                    file = file2;
                                                                }
                                                            }
                                                        }
                                                        try {
                                                            StatFs statFs = new StatFs(file.getPath());
                                                            long blockSizeLong = statFs.getBlockSizeLong();
                                                            long availableBlocksLong = statFs.getAvailableBlocksLong();
                                                            x71Var3.I = statFs.getBlockCountLong() * blockSizeLong;
                                                            x71Var3.J = availableBlocksLong * blockSizeLong;
                                                        } catch (Exception e) {
                                                            ve4.g(e, true);
                                                        }
                                                        ol.d3(new c71(x71Var3, (byte) 0));
                                                        bf4 bf4Var = x71Var3.getFileLoader().d;
                                                        bf4Var.d();
                                                        bf4Var.a.c(new c71(x71Var3, (byte) 1));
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
