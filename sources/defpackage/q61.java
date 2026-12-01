package defpackage;

import android.os.StatFs;
import android.text.TextUtils;
import android.util.LongSparseArray;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
public final class q61 implements Runnable {
    public final byte a;
    public final l71 b;

    public q61(l71 l71Var, byte b) {
        this.a = b;
        this.b = l71Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                l71 l71Var = this.b;
                l71Var.resumeDelayedFragmentAnimation();
                l71Var.L = false;
                l71Var.z0(true);
                l71Var.x0();
                return;
            case 1:
                l71 l71Var2 = this.b;
                l71Var2.getFileLoader().d.c();
                p71 p71Var = new p71(false);
                LongSparseArray longSparseArray = new LongSparseArray();
                l71Var2.j0(ud4.k(4), 6, longSparseArray, p71Var);
                l71Var2.j0(ud4.k(0), 0, longSparseArray, p71Var);
                l71Var2.j0(ud4.k(100), 0, longSparseArray, p71Var);
                l71Var2.j0(ud4.k(2), 1, longSparseArray, p71Var);
                l71Var2.j0(ud4.k(101), 1, longSparseArray, p71Var);
                l71Var2.j0(ud4.k(1), 4, longSparseArray, p71Var);
                l71Var2.j0(ud4.k(6), 6, longSparseArray, p71Var);
                l71Var2.j0(ud4.k(3), 2, longSparseArray, p71Var);
                l71Var2.j0(ud4.k(5), 2, longSparseArray, p71Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (int i = 0; i < longSparseArray.size(); i++) {
                    f71 f71Var = (f71) longSparseArray.valueAt(i);
                    arrayList.add(f71Var);
                    if (l71Var2.getMessagesController().b2(((f71) arrayList.get(i)).a) == null) {
                        long j = f71Var.a;
                        if (j > 0) {
                            arrayList2.add(Long.valueOf(j));
                        } else {
                            arrayList3.add(Long.valueOf(j));
                        }
                    }
                }
                Collections.sort(p71Var.d, new sa((byte) 14));
                Collections.sort(p71Var.e, new sa((byte) 14));
                Collections.sort(p71Var.f, new sa((byte) 14));
                Collections.sort(p71Var.g, new sa((byte) 14));
                Collections.sort(p71Var.h, new sa((byte) 14));
                l71Var2.getMessagesStorage().a.c(new s61(l71Var2, arrayList2, arrayList3, arrayList, p71Var, (byte) 0));
                return;
            default:
                l71 l71Var3 = this.b;
                l71Var3.f = l71.m0(ud4.k(4), 5);
                if (!l71.i0) {
                    l71Var3.n = l71.m0(ud4.k(4), 4);
                    if (!l71.i0) {
                        long m0 = l71.m0(ud4.k(0), 0);
                        l71Var3.y = m0;
                        l71Var3.y = l71.m0(ud4.k(100), 0) + m0;
                        if (!l71.i0) {
                            long m02 = l71.m0(ud4.k(2), 0);
                            l71Var3.E = m02;
                            l71Var3.E = l71.m0(ud4.k(101), 0) + m02;
                            if (!l71.i0) {
                                l71Var3.F = l71.m0(gl.P0(), 1);
                                boolean z = r11.a;
                                if (!l71.i0) {
                                    long m03 = l71.m0(ud4.k(3), 1);
                                    l71Var3.r = m03;
                                    l71Var3.r = l71.m0(ud4.k(5), 1) + m03;
                                    if (!l71.i0) {
                                        long m04 = l71.m0(ud4.k(3), 2);
                                        l71Var3.x = m04;
                                        l71Var3.x = l71.m0(ud4.k(5), 2) + m04;
                                        if (!l71.i0) {
                                            l71Var3.G = l71.m0(new File(ud4.k(4), "acache"), 0);
                                            if (!l71.i0) {
                                                l71Var3.h = l71.m0(ud4.k(4), 3);
                                                if (!l71.i0) {
                                                    l71Var3.G += l71Var3.h;
                                                    l71Var3.s = l71.m0(ud4.k(1), 0);
                                                    l71Var3.w = l71.m0(ud4.k(6), 0);
                                                    if (!l71.i0) {
                                                        long j2 = l71Var3.f + l71Var3.n + l71Var3.E + l71Var3.F + l71Var3.s + l71Var3.y + l71Var3.r + l71Var3.x + l71Var3.w + l71Var3.G;
                                                        l71.k0 = Long.valueOf(j2);
                                                        l71Var3.H = j2;
                                                        l71.j0 = System.currentTimeMillis();
                                                        ArrayList d1 = gl.d1();
                                                        File file = (File) d1.get(0);
                                                        file.getAbsolutePath();
                                                        if (!TextUtils.isEmpty(sja.e0)) {
                                                            int size = d1.size();
                                                            for (int i2 = 0; i2 < size; i2++) {
                                                                File file2 = (File) d1.get(i2);
                                                                if (file2.getAbsolutePath().startsWith(sja.e0)) {
                                                                    file = file2;
                                                                }
                                                            }
                                                        }
                                                        try {
                                                            StatFs statFs = new StatFs(file.getPath());
                                                            long blockSizeLong = statFs.getBlockSizeLong();
                                                            long availableBlocksLong = statFs.getAvailableBlocksLong();
                                                            l71Var3.I = statFs.getBlockCountLong() * blockSizeLong;
                                                            l71Var3.J = availableBlocksLong * blockSizeLong;
                                                        } catch (Exception e) {
                                                            zd4.g(e, true);
                                                        }
                                                        gl.d3(new q61(l71Var3, (byte) 0));
                                                        fe4 fe4Var = l71Var3.getFileLoader().d;
                                                        fe4Var.d();
                                                        fe4Var.a.c(new q61(l71Var3, (byte) 1));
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
