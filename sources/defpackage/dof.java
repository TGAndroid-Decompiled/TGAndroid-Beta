package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
public final class dof implements fpb {
    public static final n63 e;
    public final r88 a = new r88();
    public final r88 b = new r88();
    public final cof c;
    public Inflater d;

    static {
        yr4 yr4Var = fv5.b;
        e = new n63(-9223372036854775807L, -9223372036854775807L, gj9.e);
    }

    public dof(List list) {
        String[] split;
        int i;
        cof cofVar = new cof();
        this.c = cofVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = lbf.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split2 = str2.substring(9).split(",", -1);
                cofVar.f = new int[split2.length];
                for (int i2 = 0; i2 < split2.length; i2++) {
                    int[] iArr = cofVar.f;
                    try {
                        i = Integer.parseInt(split2[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        tgg.h("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split3 = str2.substring(6).trim().split("x", -1);
                if (split3.length != 2) {
                    tgg.g("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        cofVar.g = Integer.parseInt(split3[0]);
                        cofVar.h = Integer.parseInt(split3[1]);
                        cofVar.d = true;
                    } catch (RuntimeException e3) {
                        tgg.h("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override
    public final void k0(byte[] r26, int r27, int r28, defpackage.epb r29, defpackage.ov2 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dof.k0(byte[], int, int, epb, ov2):void");
    }

    @Override
    public final int m0() {
        return 2;
    }

    @Override
    public final vob q(int i, int i2, byte[] bArr) {
        return mob.e(this, bArr, i2);
    }

    @Override
    public final void reset() {
    }
}
