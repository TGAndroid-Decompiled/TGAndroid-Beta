package defpackage;

import android.os.StatFs;
import android.text.TextUtils;
import android.util.LongSparseArray;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
public final class h91 implements Runnable {
    public final byte a;
    public final da1 b;

    public h91(da1 da1Var, byte b) {
        this.a = b;
        this.b = da1Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                da1 da1Var = this.b;
                da1Var.resumeDelayedFragmentAnimation();
                da1Var.O = false;
                da1Var.I0(true);
                da1Var.G0();
                return;
            case 1:
                da1 da1Var2 = this.b;
                da1Var2.getFileLoader().d.c();
                ha1 ha1Var = new ha1(false);
                LongSparseArray longSparseArray = new LongSparseArray();
                da1Var2.r0(ok4.k(4), 6, longSparseArray, ha1Var);
                da1Var2.r0(ok4.k(0), 0, longSparseArray, ha1Var);
                da1Var2.r0(ok4.k(100), 0, longSparseArray, ha1Var);
                da1Var2.r0(ok4.k(2), 1, longSparseArray, ha1Var);
                da1Var2.r0(ok4.k(101), 1, longSparseArray, ha1Var);
                da1Var2.r0(ok4.k(1), 4, longSparseArray, ha1Var);
                da1Var2.r0(ok4.k(6), 6, longSparseArray, ha1Var);
                da1Var2.r0(ok4.k(3), 2, longSparseArray, ha1Var);
                da1Var2.r0(ok4.k(5), 2, longSparseArray, ha1Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (int i = 0; i < longSparseArray.size(); i++) {
                    w91 w91Var = (w91) longSparseArray.valueAt(i);
                    arrayList.add(w91Var);
                    if (da1Var2.getMessagesController().e2(((w91) arrayList.get(i)).a) == null) {
                        long j = w91Var.a;
                        if (j > 0) {
                            arrayList2.add(Long.valueOf(j));
                        } else {
                            arrayList3.add(Long.valueOf(j));
                        }
                    }
                }
                Collections.sort(ha1Var.d, new wa((byte) 14));
                Collections.sort(ha1Var.e, new wa((byte) 14));
                Collections.sort(ha1Var.f, new wa((byte) 14));
                Collections.sort(ha1Var.g, new wa((byte) 14));
                Collections.sort(ha1Var.h, new wa((byte) 14));
                da1Var2.getMessagesStorage().a.b(new j91(da1Var2, arrayList2, arrayList3, arrayList, ha1Var, (byte) 0));
                return;
            default:
                da1 da1Var3 = this.b;
                da1Var3.f = da1.u0(ok4.k(4), 5);
                if (!da1.l0) {
                    da1Var3.n = da1.u0(ok4.k(4), 4);
                    if (!da1.l0) {
                        long u0 = da1.u0(ok4.k(0), 0);
                        da1Var3.y = u0;
                        da1Var3.y = da1.u0(ok4.k(100), 0) + u0;
                        if (!da1.l0) {
                            long u02 = da1.u0(ok4.k(2), 0);
                            da1Var3.H = u02;
                            da1Var3.H = da1.u0(ok4.k(101), 0) + u02;
                            if (!da1.l0) {
                                da1Var3.I = da1.u0(cn.R0(), 1);
                                boolean z = g41.a;
                                if (!da1.l0) {
                                    long u03 = da1.u0(ok4.k(3), 1);
                                    da1Var3.r = u03;
                                    da1Var3.r = da1.u0(ok4.k(5), 1) + u03;
                                    if (!da1.l0) {
                                        long u04 = da1.u0(ok4.k(3), 2);
                                        da1Var3.x = u04;
                                        da1Var3.x = da1.u0(ok4.k(5), 2) + u04;
                                        if (!da1.l0) {
                                            da1Var3.J = da1.u0(new File(ok4.k(4), "acache"), 0);
                                            if (!da1.l0) {
                                                da1Var3.h = da1.u0(ok4.k(4), 3);
                                                if (!da1.l0) {
                                                    da1Var3.J += da1Var3.h;
                                                    da1Var3.s = da1.u0(ok4.k(1), 0);
                                                    da1Var3.w = da1.u0(ok4.k(6), 0);
                                                    if (!da1.l0) {
                                                        long j2 = da1Var3.f + da1Var3.n + da1Var3.H + da1Var3.I + da1Var3.s + da1Var3.y + da1Var3.r + da1Var3.x + da1Var3.w + da1Var3.J;
                                                        da1.n0 = Long.valueOf(j2);
                                                        da1Var3.K = j2;
                                                        da1.m0 = System.currentTimeMillis();
                                                        ArrayList g1 = cn.g1();
                                                        File file = (File) g1.get(0);
                                                        file.getAbsolutePath();
                                                        if (!TextUtils.isEmpty(yxa.c0)) {
                                                            int size = g1.size();
                                                            for (int i2 = 0; i2 < size; i2++) {
                                                                File file2 = (File) g1.get(i2);
                                                                if (file2.getAbsolutePath().startsWith(yxa.c0)) {
                                                                    file = file2;
                                                                }
                                                            }
                                                        }
                                                        try {
                                                            StatFs statFs = new StatFs(file.getPath());
                                                            long blockSizeLong = statFs.getBlockSizeLong();
                                                            long availableBlocksLong = statFs.getAvailableBlocksLong();
                                                            da1Var3.L = statFs.getBlockCountLong() * blockSizeLong;
                                                            da1Var3.M = availableBlocksLong * blockSizeLong;
                                                        } catch (Exception e) {
                                                            tk4.g(e, true);
                                                        }
                                                        cn.g3(new h91(da1Var3, (byte) 0));
                                                        bl4 bl4Var = da1Var3.getFileLoader().d;
                                                        bl4Var.d();
                                                        bl4Var.a.b(new h91(da1Var3, (byte) 1));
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
