package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
public final class ikf implements xmb {
    public static final m63 e;
    public final z68 a = new z68();
    public final z68 b = new z68();
    public final hkf c;
    public Inflater d;

    static {
        xr4 xr4Var = dv5.b;
        e = new m63(-9223372036854775807L, -9223372036854775807L, oh9.e);
    }

    public ikf(List list) {
        String[] split;
        int i;
        hkf hkfVar = new hkf();
        this.c = hkfVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = t7f.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split2 = str2.substring(9).split(",", -1);
                hkfVar.f = new int[split2.length];
                for (int i2 = 0; i2 < split2.length; i2++) {
                    int[] iArr = hkfVar.f;
                    try {
                        i = Integer.parseInt(split2[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        cdg.h("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split3 = str2.substring(6).trim().split("x", -1);
                if (split3.length != 2) {
                    cdg.g("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        hkfVar.g = Integer.parseInt(split3[0]);
                        hkfVar.h = Integer.parseInt(split3[1]);
                        hkfVar.d = true;
                    } catch (RuntimeException e3) {
                        cdg.h("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override
    public final void l0(byte[] r26, int r27, int r28, defpackage.wmb r29, defpackage.nv2 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ikf.l0(byte[], int, int, wmb, nv2):void");
    }

    @Override
    public final nmb q(int i, int i2, byte[] bArr) {
        return emb.e(this, bArr, i2);
    }

    @Override
    public final int r0() {
        return 2;
    }

    @Override
    public final void reset() {
    }
}
