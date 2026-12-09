package defpackage;

import android.os.StatFs;
import android.text.TextUtils;
import android.util.LongSparseArray;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
public final class n71 implements Runnable {
    public final byte a;
    public final i81 b;

    public n71(i81 i81Var, byte b) {
        this.a = b;
        this.b = i81Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                i81 i81Var = this.b;
                i81Var.resumeDelayedFragmentAnimation();
                i81Var.L = false;
                i81Var.A0(true);
                i81Var.y0();
                return;
            case 1:
                i81 i81Var2 = this.b;
                i81Var2.getFileLoader().d.c();
                m81 m81Var = new m81(false);
                LongSparseArray longSparseArray = new LongSparseArray();
                i81Var2.k0(hf4.k(4), 6, longSparseArray, m81Var);
                i81Var2.k0(hf4.k(0), 0, longSparseArray, m81Var);
                i81Var2.k0(hf4.k(100), 0, longSparseArray, m81Var);
                i81Var2.k0(hf4.k(2), 1, longSparseArray, m81Var);
                i81Var2.k0(hf4.k(101), 1, longSparseArray, m81Var);
                i81Var2.k0(hf4.k(1), 4, longSparseArray, m81Var);
                i81Var2.k0(hf4.k(6), 6, longSparseArray, m81Var);
                i81Var2.k0(hf4.k(3), 2, longSparseArray, m81Var);
                i81Var2.k0(hf4.k(5), 2, longSparseArray, m81Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (int i = 0; i < longSparseArray.size(); i++) {
                    c81 c81Var = (c81) longSparseArray.valueAt(i);
                    arrayList.add(c81Var);
                    if (i81Var2.getMessagesController().b2(((c81) arrayList.get(i)).a) == null) {
                        long j = c81Var.a;
                        if (j > 0) {
                            arrayList2.add(Long.valueOf(j));
                        } else {
                            arrayList3.add(Long.valueOf(j));
                        }
                    }
                }
                Collections.sort(m81Var.d, new wa((byte) 14));
                Collections.sort(m81Var.e, new wa((byte) 14));
                Collections.sort(m81Var.f, new wa((byte) 14));
                Collections.sort(m81Var.g, new wa((byte) 14));
                Collections.sort(m81Var.h, new wa((byte) 14));
                i81Var2.getMessagesStorage().a.b(new p71(i81Var2, arrayList2, arrayList3, arrayList, m81Var, (byte) 0));
                return;
            default:
                i81 i81Var3 = this.b;
                i81Var3.f = i81.n0(hf4.k(4), 5);
                if (!i81.i0) {
                    i81Var3.n = i81.n0(hf4.k(4), 4);
                    if (!i81.i0) {
                        long n0 = i81.n0(hf4.k(0), 0);
                        i81Var3.y = n0;
                        i81Var3.y = i81.n0(hf4.k(100), 0) + n0;
                        if (!i81.i0) {
                            long n02 = i81.n0(hf4.k(2), 0);
                            i81Var3.E = n02;
                            i81Var3.E = i81.n0(hf4.k(101), 0) + n02;
                            if (!i81.i0) {
                                i81Var3.F = i81.n0(bm.Q0(), 1);
                                boolean z = o21.a;
                                if (!i81.i0) {
                                    long n03 = i81.n0(hf4.k(3), 1);
                                    i81Var3.r = n03;
                                    i81Var3.r = i81.n0(hf4.k(5), 1) + n03;
                                    if (!i81.i0) {
                                        long n04 = i81.n0(hf4.k(3), 2);
                                        i81Var3.x = n04;
                                        i81Var3.x = i81.n0(hf4.k(5), 2) + n04;
                                        if (!i81.i0) {
                                            i81Var3.G = i81.n0(new File(hf4.k(4), "acache"), 0);
                                            if (!i81.i0) {
                                                i81Var3.h = i81.n0(hf4.k(4), 3);
                                                if (!i81.i0) {
                                                    i81Var3.G += i81Var3.h;
                                                    i81Var3.s = i81.n0(hf4.k(1), 0);
                                                    i81Var3.w = i81.n0(hf4.k(6), 0);
                                                    if (!i81.i0) {
                                                        long j2 = i81Var3.f + i81Var3.n + i81Var3.E + i81Var3.F + i81Var3.s + i81Var3.y + i81Var3.r + i81Var3.x + i81Var3.w + i81Var3.G;
                                                        i81.k0 = Long.valueOf(j2);
                                                        i81Var3.H = j2;
                                                        i81.j0 = System.currentTimeMillis();
                                                        ArrayList f1 = bm.f1();
                                                        File file = (File) f1.get(0);
                                                        file.getAbsolutePath();
                                                        if (!TextUtils.isEmpty(bna.d0)) {
                                                            int size = f1.size();
                                                            for (int i2 = 0; i2 < size; i2++) {
                                                                File file2 = (File) f1.get(i2);
                                                                if (file2.getAbsolutePath().startsWith(bna.d0)) {
                                                                    file = file2;
                                                                }
                                                            }
                                                        }
                                                        try {
                                                            StatFs statFs = new StatFs(file.getPath());
                                                            long blockSizeLong = statFs.getBlockSizeLong();
                                                            long availableBlocksLong = statFs.getAvailableBlocksLong();
                                                            i81Var3.I = statFs.getBlockCountLong() * blockSizeLong;
                                                            i81Var3.J = availableBlocksLong * blockSizeLong;
                                                        } catch (Exception e) {
                                                            mf4.g(e, true);
                                                        }
                                                        bm.f3(new n71(i81Var3, (byte) 0));
                                                        tf4 tf4Var = i81Var3.getFileLoader().d;
                                                        tf4Var.d();
                                                        tf4Var.a.b(new n71(i81Var3, (byte) 1));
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
