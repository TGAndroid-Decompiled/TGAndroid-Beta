package defpackage;

import android.os.StatFs;
import android.text.TextUtils;
import android.util.LongSparseArray;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
public final class i71 implements Runnable {
    public final byte a;
    public final d81 b;

    public i71(d81 d81Var, byte b) {
        this.a = b;
        this.b = d81Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                d81 d81Var = this.b;
                d81Var.resumeDelayedFragmentAnimation();
                d81Var.L = false;
                d81Var.A0(true);
                d81Var.y0();
                return;
            case 1:
                d81 d81Var2 = this.b;
                d81Var2.getFileLoader().d.c();
                h81 h81Var = new h81(false);
                LongSparseArray longSparseArray = new LongSparseArray();
                d81Var2.k0(df4.k(4), 6, longSparseArray, h81Var);
                d81Var2.k0(df4.k(0), 0, longSparseArray, h81Var);
                d81Var2.k0(df4.k(100), 0, longSparseArray, h81Var);
                d81Var2.k0(df4.k(2), 1, longSparseArray, h81Var);
                d81Var2.k0(df4.k(101), 1, longSparseArray, h81Var);
                d81Var2.k0(df4.k(1), 4, longSparseArray, h81Var);
                d81Var2.k0(df4.k(6), 6, longSparseArray, h81Var);
                d81Var2.k0(df4.k(3), 2, longSparseArray, h81Var);
                d81Var2.k0(df4.k(5), 2, longSparseArray, h81Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (int i = 0; i < longSparseArray.size(); i++) {
                    x71 x71Var = (x71) longSparseArray.valueAt(i);
                    arrayList.add(x71Var);
                    if (d81Var2.getMessagesController().b2(((x71) arrayList.get(i)).a) == null) {
                        long j = x71Var.a;
                        if (j > 0) {
                            arrayList2.add(Long.valueOf(j));
                        } else {
                            arrayList3.add(Long.valueOf(j));
                        }
                    }
                }
                Collections.sort(h81Var.d, new va((byte) 14));
                Collections.sort(h81Var.e, new va((byte) 14));
                Collections.sort(h81Var.f, new va((byte) 14));
                Collections.sort(h81Var.g, new va((byte) 14));
                Collections.sort(h81Var.h, new va((byte) 14));
                d81Var2.getMessagesStorage().a.b(new k71(d81Var2, arrayList2, arrayList3, arrayList, h81Var, (byte) 0));
                return;
            default:
                d81 d81Var3 = this.b;
                d81Var3.f = d81.n0(df4.k(4), 5);
                if (!d81.i0) {
                    d81Var3.n = d81.n0(df4.k(4), 4);
                    if (!d81.i0) {
                        long n0 = d81.n0(df4.k(0), 0);
                        d81Var3.y = n0;
                        d81Var3.y = d81.n0(df4.k(100), 0) + n0;
                        if (!d81.i0) {
                            long n02 = d81.n0(df4.k(2), 0);
                            d81Var3.E = n02;
                            d81Var3.E = d81.n0(df4.k(101), 0) + n02;
                            if (!d81.i0) {
                                d81Var3.F = d81.n0(ul.P0(), 1);
                                boolean z = j21.a;
                                if (!d81.i0) {
                                    long n03 = d81.n0(df4.k(3), 1);
                                    d81Var3.r = n03;
                                    d81Var3.r = d81.n0(df4.k(5), 1) + n03;
                                    if (!d81.i0) {
                                        long n04 = d81.n0(df4.k(3), 2);
                                        d81Var3.x = n04;
                                        d81Var3.x = d81.n0(df4.k(5), 2) + n04;
                                        if (!d81.i0) {
                                            d81Var3.G = d81.n0(new File(df4.k(4), "acache"), 0);
                                            if (!d81.i0) {
                                                d81Var3.h = d81.n0(df4.k(4), 3);
                                                if (!d81.i0) {
                                                    d81Var3.G += d81Var3.h;
                                                    d81Var3.s = d81.n0(df4.k(1), 0);
                                                    d81Var3.w = d81.n0(df4.k(6), 0);
                                                    if (!d81.i0) {
                                                        long j2 = d81Var3.f + d81Var3.n + d81Var3.E + d81Var3.F + d81Var3.s + d81Var3.y + d81Var3.r + d81Var3.x + d81Var3.w + d81Var3.G;
                                                        d81.k0 = Long.valueOf(j2);
                                                        d81Var3.H = j2;
                                                        d81.j0 = System.currentTimeMillis();
                                                        ArrayList e1 = ul.e1();
                                                        File file = (File) e1.get(0);
                                                        file.getAbsolutePath();
                                                        if (!TextUtils.isEmpty(fma.d0)) {
                                                            int size = e1.size();
                                                            for (int i2 = 0; i2 < size; i2++) {
                                                                File file2 = (File) e1.get(i2);
                                                                if (file2.getAbsolutePath().startsWith(fma.d0)) {
                                                                    file = file2;
                                                                }
                                                            }
                                                        }
                                                        try {
                                                            StatFs statFs = new StatFs(file.getPath());
                                                            long blockSizeLong = statFs.getBlockSizeLong();
                                                            long availableBlocksLong = statFs.getAvailableBlocksLong();
                                                            d81Var3.I = statFs.getBlockCountLong() * blockSizeLong;
                                                            d81Var3.J = availableBlocksLong * blockSizeLong;
                                                        } catch (Exception e) {
                                                            if4.g(e, true);
                                                        }
                                                        ul.e3(new i71(d81Var3, (byte) 0));
                                                        pf4 pf4Var = d81Var3.getFileLoader().d;
                                                        pf4Var.d();
                                                        pf4Var.a.b(new i71(d81Var3, (byte) 1));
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
