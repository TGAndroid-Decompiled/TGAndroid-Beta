package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
public final class c1d implements frb {
    public static final f73 e;
    public final m88 a = new m88();
    public final m88 b = new m88();
    public final b1d c;
    public Inflater d;

    static {
        jv5 jv5Var = lv5.b;
        e = new f73(-9223372036854775807L, -9223372036854775807L, gk9.e);
    }

    public c1d(List list) {
        String[] split;
        int i;
        b1d b1dVar = new b1d();
        this.c = b1dVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = spc.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split2 = str2.substring(9).split(",", -1);
                b1dVar.f = new int[split2.length];
                for (int i2 = 0; i2 < split2.length; i2++) {
                    int[] iArr = b1dVar.f;
                    try {
                        i = Integer.parseInt(split2[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        rtd.g("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split3 = str2.substring(6).trim().split("x", -1);
                if (split3.length != 2) {
                    rtd.f("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        b1dVar.g = Integer.parseInt(split3[0]);
                        b1dVar.h = Integer.parseInt(split3[1]);
                        b1dVar.d = true;
                    } catch (RuntimeException e3) {
                        rtd.g("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override
    public final vqb k(int i, int i2, byte[] bArr) {
        return nu9.c(this, bArr, i2);
    }

    @Override
    public final void n(byte[] r26, int r27, int r28, defpackage.erb r29, defpackage.cw2 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c1d.n(byte[], int, int, erb, cw2):void");
    }

    @Override
    public final int o() {
        return 2;
    }

    @Override
    public final void reset() {
    }
}
