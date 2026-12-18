package defpackage;

import android.os.StatFs;
import android.text.TextUtils;
import android.util.LongSparseArray;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
public final class h81 implements Runnable {
    public final byte a;
    public final c91 b;

    public h81(c91 c91Var, byte b) {
        this.a = b;
        this.b = c91Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                c91 c91Var = this.b;
                c91Var.resumeDelayedFragmentAnimation();
                c91Var.O = false;
                c91Var.I0(true);
                c91Var.G0();
                return;
            case 1:
                c91 c91Var2 = this.b;
                c91Var2.getFileLoader().d.c();
                g91 g91Var = new g91(false);
                LongSparseArray longSparseArray = new LongSparseArray();
                c91Var2.r0(kj4.k(4), 6, longSparseArray, g91Var);
                c91Var2.r0(kj4.k(0), 0, longSparseArray, g91Var);
                c91Var2.r0(kj4.k(100), 0, longSparseArray, g91Var);
                c91Var2.r0(kj4.k(2), 1, longSparseArray, g91Var);
                c91Var2.r0(kj4.k(101), 1, longSparseArray, g91Var);
                c91Var2.r0(kj4.k(1), 4, longSparseArray, g91Var);
                c91Var2.r0(kj4.k(6), 6, longSparseArray, g91Var);
                c91Var2.r0(kj4.k(3), 2, longSparseArray, g91Var);
                c91Var2.r0(kj4.k(5), 2, longSparseArray, g91Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (int i = 0; i < longSparseArray.size(); i++) {
                    w81 w81Var = (w81) longSparseArray.valueAt(i);
                    arrayList.add(w81Var);
                    if (c91Var2.getMessagesController().b2(((w81) arrayList.get(i)).a) == null) {
                        long j = w81Var.a;
                        if (j > 0) {
                            arrayList2.add(Long.valueOf(j));
                        } else {
                            arrayList3.add(Long.valueOf(j));
                        }
                    }
                }
                Collections.sort(g91Var.d, new wa((byte) 14));
                Collections.sort(g91Var.e, new wa((byte) 14));
                Collections.sort(g91Var.f, new wa((byte) 14));
                Collections.sort(g91Var.g, new wa((byte) 14));
                Collections.sort(g91Var.h, new wa((byte) 14));
                c91Var2.getMessagesStorage().a.b(new j81(c91Var2, arrayList2, arrayList3, arrayList, g91Var, (byte) 0));
                return;
            default:
                c91 c91Var3 = this.b;
                c91Var3.f = c91.u0(kj4.k(4), 5);
                if (!c91.l0) {
                    c91Var3.n = c91.u0(kj4.k(4), 4);
                    if (!c91.l0) {
                        long u0 = c91.u0(kj4.k(0), 0);
                        c91Var3.y = u0;
                        c91Var3.y = c91.u0(kj4.k(100), 0) + u0;
                        if (!c91.l0) {
                            long u02 = c91.u0(kj4.k(2), 0);
                            c91Var3.H = u02;
                            c91Var3.H = c91.u0(kj4.k(101), 0) + u02;
                            if (!c91.l0) {
                                c91Var3.I = c91.u0(cm.Q0(), 1);
                                boolean z = g31.a;
                                if (!c91.l0) {
                                    long u03 = c91.u0(kj4.k(3), 1);
                                    c91Var3.r = u03;
                                    c91Var3.r = c91.u0(kj4.k(5), 1) + u03;
                                    if (!c91.l0) {
                                        long u04 = c91.u0(kj4.k(3), 2);
                                        c91Var3.x = u04;
                                        c91Var3.x = c91.u0(kj4.k(5), 2) + u04;
                                        if (!c91.l0) {
                                            c91Var3.J = c91.u0(new File(kj4.k(4), "acache"), 0);
                                            if (!c91.l0) {
                                                c91Var3.h = c91.u0(kj4.k(4), 3);
                                                if (!c91.l0) {
                                                    c91Var3.J += c91Var3.h;
                                                    c91Var3.s = c91.u0(kj4.k(1), 0);
                                                    c91Var3.w = c91.u0(kj4.k(6), 0);
                                                    if (!c91.l0) {
                                                        long j2 = c91Var3.f + c91Var3.n + c91Var3.H + c91Var3.I + c91Var3.s + c91Var3.y + c91Var3.r + c91Var3.x + c91Var3.w + c91Var3.J;
                                                        c91.n0 = Long.valueOf(j2);
                                                        c91Var3.K = j2;
                                                        c91.m0 = System.currentTimeMillis();
                                                        ArrayList f1 = cm.f1();
                                                        File file = (File) f1.get(0);
                                                        file.getAbsolutePath();
                                                        if (!TextUtils.isEmpty(hwa.d0)) {
                                                            int size = f1.size();
                                                            for (int i2 = 0; i2 < size; i2++) {
                                                                File file2 = (File) f1.get(i2);
                                                                if (file2.getAbsolutePath().startsWith(hwa.d0)) {
                                                                    file = file2;
                                                                }
                                                            }
                                                        }
                                                        try {
                                                            StatFs statFs = new StatFs(file.getPath());
                                                            long blockSizeLong = statFs.getBlockSizeLong();
                                                            long availableBlocksLong = statFs.getAvailableBlocksLong();
                                                            c91Var3.L = statFs.getBlockCountLong() * blockSizeLong;
                                                            c91Var3.M = availableBlocksLong * blockSizeLong;
                                                        } catch (Exception e) {
                                                            pj4.g(e, true);
                                                        }
                                                        cm.f3(new h81(c91Var3, (byte) 0));
                                                        xj4 xj4Var = c91Var3.getFileLoader().d;
                                                        xj4Var.d();
                                                        xj4Var.a.b(new h81(c91Var3, (byte) 1));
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
