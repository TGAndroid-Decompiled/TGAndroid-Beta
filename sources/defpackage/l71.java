package defpackage;

import android.os.StatFs;
import android.text.TextUtils;
import android.util.LongSparseArray;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
public final class l71 implements Runnable {
    public final byte a;
    public final h81 b;

    public l71(h81 h81Var, byte b) {
        this.a = b;
        this.b = h81Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                h81 h81Var = this.b;
                h81Var.resumeDelayedFragmentAnimation();
                h81Var.O = false;
                h81Var.I0(true);
                h81Var.F0();
                return;
            case 1:
                h81 h81Var2 = this.b;
                h81Var2.getFileLoader().d.c();
                l81 l81Var = new l81(false);
                LongSparseArray longSparseArray = new LongSparseArray();
                h81Var2.r0(le4.k(4), 6, longSparseArray, l81Var);
                h81Var2.r0(le4.k(0), 0, longSparseArray, l81Var);
                h81Var2.r0(le4.k(100), 0, longSparseArray, l81Var);
                h81Var2.r0(le4.k(2), 1, longSparseArray, l81Var);
                h81Var2.r0(le4.k(101), 1, longSparseArray, l81Var);
                h81Var2.r0(le4.k(1), 4, longSparseArray, l81Var);
                h81Var2.r0(le4.k(6), 6, longSparseArray, l81Var);
                h81Var2.r0(le4.k(3), 2, longSparseArray, l81Var);
                h81Var2.r0(le4.k(5), 2, longSparseArray, l81Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (int i = 0; i < longSparseArray.size(); i++) {
                    a81 a81Var = (a81) longSparseArray.valueAt(i);
                    arrayList.add(a81Var);
                    if (h81Var2.getMessagesController().f2(((a81) arrayList.get(i)).a) == null) {
                        long j = a81Var.a;
                        if (j > 0) {
                            arrayList2.add(Long.valueOf(j));
                        } else {
                            arrayList3.add(Long.valueOf(j));
                        }
                    }
                }
                Collections.sort(l81Var.d, new wa((byte) 14));
                Collections.sort(l81Var.e, new wa((byte) 14));
                Collections.sort(l81Var.f, new wa((byte) 14));
                Collections.sort(l81Var.g, new wa((byte) 14));
                Collections.sort(l81Var.h, new wa((byte) 14));
                h81Var2.getMessagesStorage().a.b(new n71(h81Var2, arrayList2, arrayList3, arrayList, l81Var, (byte) 0));
                return;
            default:
                h81 h81Var3 = this.b;
                h81Var3.f = h81.u0(le4.k(4), 5);
                if (!h81.l0) {
                    h81Var3.n = h81.u0(le4.k(4), 4);
                    if (!h81.l0) {
                        long u0 = h81.u0(le4.k(0), 0);
                        h81Var3.y = u0;
                        h81Var3.y = h81.u0(le4.k(100), 0) + u0;
                        if (!h81.l0) {
                            long u02 = h81.u0(le4.k(2), 0);
                            h81Var3.H = u02;
                            h81Var3.H = h81.u0(le4.k(101), 0) + u02;
                            if (!h81.l0) {
                                h81Var3.I = h81.u0(pm.R0(), 1);
                                boolean z = n21.a;
                                if (!h81.l0) {
                                    long u03 = h81.u0(le4.k(3), 1);
                                    h81Var3.r = u03;
                                    h81Var3.r = h81.u0(le4.k(5), 1) + u03;
                                    if (!h81.l0) {
                                        long u04 = h81.u0(le4.k(3), 2);
                                        h81Var3.x = u04;
                                        h81Var3.x = h81.u0(le4.k(5), 2) + u04;
                                        if (!h81.l0) {
                                            h81Var3.J = h81.u0(new File(le4.k(4), "acache"), 0);
                                            if (!h81.l0) {
                                                h81Var3.h = h81.u0(le4.k(4), 3);
                                                if (!h81.l0) {
                                                    h81Var3.J += h81Var3.h;
                                                    h81Var3.s = h81.u0(le4.k(1), 0);
                                                    h81Var3.w = h81.u0(le4.k(6), 0);
                                                    if (!h81.l0) {
                                                        long j2 = h81Var3.f + h81Var3.n + h81Var3.H + h81Var3.I + h81Var3.s + h81Var3.y + h81Var3.r + h81Var3.x + h81Var3.w + h81Var3.J;
                                                        h81.n0 = Long.valueOf(j2);
                                                        h81Var3.K = j2;
                                                        h81.m0 = System.currentTimeMillis();
                                                        ArrayList g1 = pm.g1();
                                                        File file = (File) g1.get(0);
                                                        file.getAbsolutePath();
                                                        if (!TextUtils.isEmpty(oia.c0)) {
                                                            int size = g1.size();
                                                            for (int i2 = 0; i2 < size; i2++) {
                                                                File file2 = (File) g1.get(i2);
                                                                if (file2.getAbsolutePath().startsWith(oia.c0)) {
                                                                    file = file2;
                                                                }
                                                            }
                                                        }
                                                        try {
                                                            StatFs statFs = new StatFs(file.getPath());
                                                            long blockSizeLong = statFs.getBlockSizeLong();
                                                            long availableBlocksLong = statFs.getAvailableBlocksLong();
                                                            h81Var3.L = statFs.getBlockCountLong() * blockSizeLong;
                                                            h81Var3.M = availableBlocksLong * blockSizeLong;
                                                        } catch (Exception e) {
                                                            qe4.g(e, true);
                                                        }
                                                        pm.h3(new l71(h81Var3, (byte) 0));
                                                        ye4 ye4Var = h81Var3.getFileLoader().d;
                                                        ye4Var.d();
                                                        ye4Var.a.b(new l71(h81Var3, (byte) 1));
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
