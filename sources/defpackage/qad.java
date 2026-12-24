package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
public final class qad implements azb {
    public static final r93 e;
    public final ye8 a = new ye8();
    public final ye8 b = new ye8();
    public final pad c;
    public Inflater d;

    static {
        bw4 bw4Var = b16.b;
        e = new r93(-9223372036854775807L, -9223372036854775807L, zq9.e);
    }

    public qad(List list) {
        String[] split;
        int i;
        pad padVar = new pad();
        this.c = padVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = ayc.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split2 = str2.substring(9).split(",", -1);
                padVar.f = new int[split2.length];
                for (int i2 = 0; i2 < split2.length; i2++) {
                    int[] iArr = padVar.f;
                    try {
                        i = Integer.parseInt(split2[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        j3e.h("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split3 = str2.substring(6).trim().split("x", -1);
                if (split3.length != 2) {
                    j3e.g("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        padVar.g = Integer.parseInt(split3[0]);
                        padVar.h = Integer.parseInt(split3[1]);
                        padVar.d = true;
                    } catch (RuntimeException e3) {
                        j3e.h("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override
    public final pyb j(int i, int i2, byte[] bArr) {
        return xyb.d(this, bArr, i2);
    }

    @Override
    public final void s(byte[] r26, int r27, int r28, defpackage.zyb r29, defpackage.ny2 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qad.s(byte[], int, int, zyb, ny2):void");
    }

    @Override
    public final int t() {
        return 2;
    }

    @Override
    public final void reset() {
    }
}
