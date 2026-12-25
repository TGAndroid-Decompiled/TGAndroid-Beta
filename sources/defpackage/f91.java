package defpackage;

import android.os.StatFs;
import android.text.TextUtils;
import android.util.LongSparseArray;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
public final class f91 implements Runnable {
    public final byte a;
    public final ba1 b;

    public f91(ba1 ba1Var, byte b) {
        this.a = b;
        this.b = ba1Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ba1 ba1Var = this.b;
                ba1Var.resumeDelayedFragmentAnimation();
                ba1Var.O = false;
                ba1Var.I0(true);
                ba1Var.G0();
                return;
            case 1:
                ba1 ba1Var2 = this.b;
                ba1Var2.getFileLoader().d.c();
                fa1 fa1Var = new fa1(false);
                LongSparseArray longSparseArray = new LongSparseArray();
                ba1Var2.r0(mk4.k(4), 6, longSparseArray, fa1Var);
                ba1Var2.r0(mk4.k(0), 0, longSparseArray, fa1Var);
                ba1Var2.r0(mk4.k(100), 0, longSparseArray, fa1Var);
                ba1Var2.r0(mk4.k(2), 1, longSparseArray, fa1Var);
                ba1Var2.r0(mk4.k(101), 1, longSparseArray, fa1Var);
                ba1Var2.r0(mk4.k(1), 4, longSparseArray, fa1Var);
                ba1Var2.r0(mk4.k(6), 6, longSparseArray, fa1Var);
                ba1Var2.r0(mk4.k(3), 2, longSparseArray, fa1Var);
                ba1Var2.r0(mk4.k(5), 2, longSparseArray, fa1Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (int i = 0; i < longSparseArray.size(); i++) {
                    u91 u91Var = (u91) longSparseArray.valueAt(i);
                    arrayList.add(u91Var);
                    if (ba1Var2.getMessagesController().f2(((u91) arrayList.get(i)).a) == null) {
                        long j = u91Var.a;
                        if (j > 0) {
                            arrayList2.add(Long.valueOf(j));
                        } else {
                            arrayList3.add(Long.valueOf(j));
                        }
                    }
                }
                Collections.sort(fa1Var.d, new wa((byte) 14));
                Collections.sort(fa1Var.e, new wa((byte) 14));
                Collections.sort(fa1Var.f, new wa((byte) 14));
                Collections.sort(fa1Var.g, new wa((byte) 14));
                Collections.sort(fa1Var.h, new wa((byte) 14));
                ba1Var2.getMessagesStorage().a.b(new h91(ba1Var2, arrayList2, arrayList3, arrayList, fa1Var, (byte) 0));
                return;
            default:
                ba1 ba1Var3 = this.b;
                ba1Var3.f = ba1.v0(mk4.k(4), 5);
                if (!ba1.l0) {
                    ba1Var3.n = ba1.v0(mk4.k(4), 4);
                    if (!ba1.l0) {
                        long v0 = ba1.v0(mk4.k(0), 0);
                        ba1Var3.y = v0;
                        ba1Var3.y = ba1.v0(mk4.k(100), 0) + v0;
                        if (!ba1.l0) {
                            long v02 = ba1.v0(mk4.k(2), 0);
                            ba1Var3.H = v02;
                            ba1Var3.H = ba1.v0(mk4.k(101), 0) + v02;
                            if (!ba1.l0) {
                                ba1Var3.I = ba1.v0(cn.R0(), 1);
                                boolean z = e41.a;
                                if (!ba1.l0) {
                                    long v03 = ba1.v0(mk4.k(3), 1);
                                    ba1Var3.r = v03;
                                    ba1Var3.r = ba1.v0(mk4.k(5), 1) + v03;
                                    if (!ba1.l0) {
                                        long v04 = ba1.v0(mk4.k(3), 2);
                                        ba1Var3.x = v04;
                                        ba1Var3.x = ba1.v0(mk4.k(5), 2) + v04;
                                        if (!ba1.l0) {
                                            ba1Var3.J = ba1.v0(new File(mk4.k(4), "acache"), 0);
                                            if (!ba1.l0) {
                                                ba1Var3.h = ba1.v0(mk4.k(4), 3);
                                                if (!ba1.l0) {
                                                    ba1Var3.J += ba1Var3.h;
                                                    ba1Var3.s = ba1.v0(mk4.k(1), 0);
                                                    ba1Var3.w = ba1.v0(mk4.k(6), 0);
                                                    if (!ba1.l0) {
                                                        long j2 = ba1Var3.f + ba1Var3.n + ba1Var3.H + ba1Var3.I + ba1Var3.s + ba1Var3.y + ba1Var3.r + ba1Var3.x + ba1Var3.w + ba1Var3.J;
                                                        ba1.n0 = Long.valueOf(j2);
                                                        ba1Var3.K = j2;
                                                        ba1.m0 = System.currentTimeMillis();
                                                        ArrayList g1 = cn.g1();
                                                        File file = (File) g1.get(0);
                                                        file.getAbsolutePath();
                                                        if (!TextUtils.isEmpty(xwa.c0)) {
                                                            int size = g1.size();
                                                            for (int i2 = 0; i2 < size; i2++) {
                                                                File file2 = (File) g1.get(i2);
                                                                if (file2.getAbsolutePath().startsWith(xwa.c0)) {
                                                                    file = file2;
                                                                }
                                                            }
                                                        }
                                                        try {
                                                            StatFs statFs = new StatFs(file.getPath());
                                                            long blockSizeLong = statFs.getBlockSizeLong();
                                                            long availableBlocksLong = statFs.getAvailableBlocksLong();
                                                            ba1Var3.L = statFs.getBlockCountLong() * blockSizeLong;
                                                            ba1Var3.M = availableBlocksLong * blockSizeLong;
                                                        } catch (Exception e) {
                                                            rk4.g(e, true);
                                                        }
                                                        cn.g3(new f91(ba1Var3, (byte) 0));
                                                        zk4 zk4Var = ba1Var3.getFileLoader().d;
                                                        zk4Var.d();
                                                        zk4Var.a.b(new f91(ba1Var3, (byte) 1));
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
