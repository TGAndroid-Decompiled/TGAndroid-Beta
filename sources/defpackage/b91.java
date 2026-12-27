package defpackage;

import android.os.StatFs;
import android.text.TextUtils;
import android.util.LongSparseArray;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
public final class b91 implements Runnable {
    public final byte a;
    public final x91 b;

    public b91(x91 x91Var, byte b) {
        this.a = b;
        this.b = x91Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                x91 x91Var = this.b;
                x91Var.resumeDelayedFragmentAnimation();
                x91Var.O = false;
                x91Var.I0(true);
                x91Var.G0();
                return;
            case 1:
                x91 x91Var2 = this.b;
                x91Var2.getFileLoader().d.c();
                ba1 ba1Var = new ba1(false);
                LongSparseArray longSparseArray = new LongSparseArray();
                x91Var2.s0(hk4.k(4), 6, longSparseArray, ba1Var);
                x91Var2.s0(hk4.k(0), 0, longSparseArray, ba1Var);
                x91Var2.s0(hk4.k(100), 0, longSparseArray, ba1Var);
                x91Var2.s0(hk4.k(2), 1, longSparseArray, ba1Var);
                x91Var2.s0(hk4.k(101), 1, longSparseArray, ba1Var);
                x91Var2.s0(hk4.k(1), 4, longSparseArray, ba1Var);
                x91Var2.s0(hk4.k(6), 6, longSparseArray, ba1Var);
                x91Var2.s0(hk4.k(3), 2, longSparseArray, ba1Var);
                x91Var2.s0(hk4.k(5), 2, longSparseArray, ba1Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (int i = 0; i < longSparseArray.size(); i++) {
                    q91 q91Var = (q91) longSparseArray.valueAt(i);
                    arrayList.add(q91Var);
                    if (x91Var2.getMessagesController().f2(((q91) arrayList.get(i)).a) == null) {
                        long j = q91Var.a;
                        if (j > 0) {
                            arrayList2.add(Long.valueOf(j));
                        } else {
                            arrayList3.add(Long.valueOf(j));
                        }
                    }
                }
                Collections.sort(ba1Var.d, new wa((byte) 14));
                Collections.sort(ba1Var.e, new wa((byte) 14));
                Collections.sort(ba1Var.f, new wa((byte) 14));
                Collections.sort(ba1Var.g, new wa((byte) 14));
                Collections.sort(ba1Var.h, new wa((byte) 14));
                x91Var2.getMessagesStorage().a.b(new d91(x91Var2, arrayList2, arrayList3, arrayList, ba1Var, (byte) 0));
                return;
            default:
                x91 x91Var3 = this.b;
                x91Var3.f = x91.v0(hk4.k(4), 5);
                if (!x91.l0) {
                    x91Var3.n = x91.v0(hk4.k(4), 4);
                    if (!x91.l0) {
                        long v0 = x91.v0(hk4.k(0), 0);
                        x91Var3.y = v0;
                        x91Var3.y = x91.v0(hk4.k(100), 0) + v0;
                        if (!x91.l0) {
                            long v02 = x91.v0(hk4.k(2), 0);
                            x91Var3.H = v02;
                            x91Var3.H = x91.v0(hk4.k(101), 0) + v02;
                            if (!x91.l0) {
                                x91Var3.I = x91.v0(an.R0(), 1);
                                boolean z = a41.a;
                                if (!x91.l0) {
                                    long v03 = x91.v0(hk4.k(3), 1);
                                    x91Var3.r = v03;
                                    x91Var3.r = x91.v0(hk4.k(5), 1) + v03;
                                    if (!x91.l0) {
                                        long v04 = x91.v0(hk4.k(3), 2);
                                        x91Var3.x = v04;
                                        x91Var3.x = x91.v0(hk4.k(5), 2) + v04;
                                        if (!x91.l0) {
                                            x91Var3.J = x91.v0(new File(hk4.k(4), "acache"), 0);
                                            if (!x91.l0) {
                                                x91Var3.h = x91.v0(hk4.k(4), 3);
                                                if (!x91.l0) {
                                                    x91Var3.J += x91Var3.h;
                                                    x91Var3.s = x91.v0(hk4.k(1), 0);
                                                    x91Var3.w = x91.v0(hk4.k(6), 0);
                                                    if (!x91.l0) {
                                                        long j2 = x91Var3.f + x91Var3.n + x91Var3.H + x91Var3.I + x91Var3.s + x91Var3.y + x91Var3.r + x91Var3.x + x91Var3.w + x91Var3.J;
                                                        x91.n0 = Long.valueOf(j2);
                                                        x91Var3.K = j2;
                                                        x91.m0 = System.currentTimeMillis();
                                                        ArrayList g1 = an.g1();
                                                        File file = (File) g1.get(0);
                                                        file.getAbsolutePath();
                                                        if (!TextUtils.isEmpty(pxa.c0)) {
                                                            int size = g1.size();
                                                            for (int i2 = 0; i2 < size; i2++) {
                                                                File file2 = (File) g1.get(i2);
                                                                if (file2.getAbsolutePath().startsWith(pxa.c0)) {
                                                                    file = file2;
                                                                }
                                                            }
                                                        }
                                                        try {
                                                            StatFs statFs = new StatFs(file.getPath());
                                                            long blockSizeLong = statFs.getBlockSizeLong();
                                                            long availableBlocksLong = statFs.getAvailableBlocksLong();
                                                            x91Var3.L = statFs.getBlockCountLong() * blockSizeLong;
                                                            x91Var3.M = availableBlocksLong * blockSizeLong;
                                                        } catch (Exception e) {
                                                            mk4.g(e, true);
                                                        }
                                                        an.h3(new b91(x91Var3, (byte) 0));
                                                        uk4 uk4Var = x91Var3.getFileLoader().d;
                                                        uk4Var.d();
                                                        uk4Var.a.b(new b91(x91Var3, (byte) 1));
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
