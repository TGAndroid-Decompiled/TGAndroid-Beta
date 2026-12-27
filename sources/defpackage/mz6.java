package defpackage;

import android.util.SparseArray;
import java.util.Arrays;
import java.util.List;
public final class mz6 implements aha {
    public final zl2 a;
    public final SparseArray b;
    public final long c;
    public final int d;

    public mz6(SparseArray sparseArray, long j, int i, long j2, long j3) {
        zl2 zl2Var;
        int i2;
        this.b = sparseArray;
        this.c = j;
        this.d = i;
        List list = (List) sparseArray.get(i);
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            int[] iArr = new int[size];
            long[] jArr = new long[size];
            long[] jArr2 = new long[size];
            long[] jArr3 = new long[size];
            int i3 = 0;
            for (int i4 = 0; i4 < size; i4++) {
                lz6 lz6Var = (lz6) list.get(i4);
                jArr3[i4] = lz6Var.a;
                jArr[i4] = lz6Var.b;
            }
            while (true) {
                i2 = size - 1;
                if (i3 >= i2) {
                    break;
                }
                int i5 = i3 + 1;
                iArr[i3] = (int) (jArr[i5] - jArr[i3]);
                jArr2[i3] = jArr3[i5] - jArr3[i3];
                i3 = i5;
            }
            int i6 = i2;
            while (i6 > 0 && jArr3[i6] >= j) {
                i6--;
            }
            iArr[i6] = (int) ((j2 + j3) - jArr[i6]);
            jArr2[i6] = j - jArr3[i6];
            if (i6 < i2) {
                rmf.g("MatroskaExtractor", "Discarding trailing cue points with timestamps greater than total duration.");
                int i7 = i6 + 1;
                iArr = Arrays.copyOf(iArr, i7);
                jArr = Arrays.copyOf(jArr, i7);
                jArr2 = Arrays.copyOf(jArr2, i7);
                jArr3 = Arrays.copyOf(jArr3, i7);
            }
            zl2Var = new zl2(iArr, jArr, jArr2, jArr3);
        } else {
            zl2Var = null;
        }
        this.a = zl2Var;
    }

    @Override
    public final boolean c() {
        List list = (List) this.b.get(this.d);
        if (list != null && !list.isEmpty()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean d() {
        return false;
    }

    @Override
    public final zga e(long j) {
        zl2 zl2Var = this.a;
        if (zl2Var != null) {
            return zl2Var.e(j);
        }
        cha chaVar = cha.c;
        return new zga(chaVar, chaVar);
    }

    @Override
    public final long h() {
        return this.c;
    }
}
