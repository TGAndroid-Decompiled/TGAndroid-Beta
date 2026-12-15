package defpackage;

import android.os.StatFs;
import android.text.TextUtils;
import android.util.LongSparseArray;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
public final class q71 implements Runnable {
    public final byte a;
    public final l81 b;

    public q71(l81 l81Var, byte b) {
        this.a = b;
        this.b = l81Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                l81 l81Var = this.b;
                l81Var.resumeDelayedFragmentAnimation();
                l81Var.L = false;
                l81Var.B0(true);
                l81Var.z0();
                return;
            case 1:
                l81 l81Var2 = this.b;
                l81Var2.getFileLoader().d.c();
                p81 p81Var = new p81(false);
                LongSparseArray longSparseArray = new LongSparseArray();
                l81Var2.l0(xf4.k(4), 6, longSparseArray, p81Var);
                l81Var2.l0(xf4.k(0), 0, longSparseArray, p81Var);
                l81Var2.l0(xf4.k(100), 0, longSparseArray, p81Var);
                l81Var2.l0(xf4.k(2), 1, longSparseArray, p81Var);
                l81Var2.l0(xf4.k(101), 1, longSparseArray, p81Var);
                l81Var2.l0(xf4.k(1), 4, longSparseArray, p81Var);
                l81Var2.l0(xf4.k(6), 6, longSparseArray, p81Var);
                l81Var2.l0(xf4.k(3), 2, longSparseArray, p81Var);
                l81Var2.l0(xf4.k(5), 2, longSparseArray, p81Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (int i = 0; i < longSparseArray.size(); i++) {
                    f81 f81Var = (f81) longSparseArray.valueAt(i);
                    arrayList.add(f81Var);
                    if (l81Var2.getMessagesController().b2(((f81) arrayList.get(i)).a) == null) {
                        long j = f81Var.a;
                        if (j > 0) {
                            arrayList2.add(Long.valueOf(j));
                        } else {
                            arrayList3.add(Long.valueOf(j));
                        }
                    }
                }
                Collections.sort(p81Var.d, new wa((byte) 14));
                Collections.sort(p81Var.e, new wa((byte) 14));
                Collections.sort(p81Var.f, new wa((byte) 14));
                Collections.sort(p81Var.g, new wa((byte) 14));
                Collections.sort(p81Var.h, new wa((byte) 14));
                l81Var2.getMessagesStorage().a.b(new s71(l81Var2, arrayList2, arrayList3, arrayList, p81Var, (byte) 0));
                return;
            default:
                l81 l81Var3 = this.b;
                l81Var3.f = l81.o0(xf4.k(4), 5);
                if (!l81.i0) {
                    l81Var3.n = l81.o0(xf4.k(4), 4);
                    if (!l81.i0) {
                        long o0 = l81.o0(xf4.k(0), 0);
                        l81Var3.y = o0;
                        l81Var3.y = l81.o0(xf4.k(100), 0) + o0;
                        if (!l81.i0) {
                            long o02 = l81.o0(xf4.k(2), 0);
                            l81Var3.E = o02;
                            l81Var3.E = l81.o0(xf4.k(101), 0) + o02;
                            if (!l81.i0) {
                                l81Var3.F = l81.o0(bm.Q0(), 1);
                                boolean z = o21.a;
                                if (!l81.i0) {
                                    long o03 = l81.o0(xf4.k(3), 1);
                                    l81Var3.r = o03;
                                    l81Var3.r = l81.o0(xf4.k(5), 1) + o03;
                                    if (!l81.i0) {
                                        long o04 = l81.o0(xf4.k(3), 2);
                                        l81Var3.x = o04;
                                        l81Var3.x = l81.o0(xf4.k(5), 2) + o04;
                                        if (!l81.i0) {
                                            l81Var3.G = l81.o0(new File(xf4.k(4), "acache"), 0);
                                            if (!l81.i0) {
                                                l81Var3.h = l81.o0(xf4.k(4), 3);
                                                if (!l81.i0) {
                                                    l81Var3.G += l81Var3.h;
                                                    l81Var3.s = l81.o0(xf4.k(1), 0);
                                                    l81Var3.w = l81.o0(xf4.k(6), 0);
                                                    if (!l81.i0) {
                                                        long j2 = l81Var3.f + l81Var3.n + l81Var3.E + l81Var3.F + l81Var3.s + l81Var3.y + l81Var3.r + l81Var3.x + l81Var3.w + l81Var3.G;
                                                        l81.k0 = Long.valueOf(j2);
                                                        l81Var3.H = j2;
                                                        l81.j0 = System.currentTimeMillis();
                                                        ArrayList f1 = bm.f1();
                                                        File file = (File) f1.get(0);
                                                        file.getAbsolutePath();
                                                        if (!TextUtils.isEmpty(joa.d0)) {
                                                            int size = f1.size();
                                                            for (int i2 = 0; i2 < size; i2++) {
                                                                File file2 = (File) f1.get(i2);
                                                                if (file2.getAbsolutePath().startsWith(joa.d0)) {
                                                                    file = file2;
                                                                }
                                                            }
                                                        }
                                                        try {
                                                            StatFs statFs = new StatFs(file.getPath());
                                                            long blockSizeLong = statFs.getBlockSizeLong();
                                                            long availableBlocksLong = statFs.getAvailableBlocksLong();
                                                            l81Var3.I = statFs.getBlockCountLong() * blockSizeLong;
                                                            l81Var3.J = availableBlocksLong * blockSizeLong;
                                                        } catch (Exception e) {
                                                            cg4.g(e, true);
                                                        }
                                                        bm.f3(new q71(l81Var3, (byte) 0));
                                                        jg4 jg4Var = l81Var3.getFileLoader().d;
                                                        jg4Var.d();
                                                        jg4Var.a.b(new q71(l81Var3, (byte) 1));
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
