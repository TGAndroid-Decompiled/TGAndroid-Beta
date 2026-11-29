package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
public final class jqc implements shb {
    public static final w53 e;
    public final n08 a = new n08();
    public final n08 b = new n08();
    public final iqc c;
    public Inflater d;

    static {
        iq5 iq5Var = kq5.b;
        e = new w53(-9223372036854775807L, -9223372036854775807L, bc9.e);
    }

    public jqc(List list) {
        String[] split;
        int i;
        iqc iqcVar = new iqc();
        this.c = iqcVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = ifc.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split2 = str2.substring(9).split(",", -1);
                iqcVar.f = new int[split2.length];
                for (int i2 = 0; i2 < split2.length; i2++) {
                    int[] iArr = iqcVar.f;
                    try {
                        i = Integer.parseInt(split2[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        rid.g("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split3 = str2.substring(6).trim().split("x", -1);
                if (split3.length != 2) {
                    rid.f("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        iqcVar.g = Integer.parseInt(split3[0]);
                        iqcVar.h = Integer.parseInt(split3[1]);
                        iqcVar.d = true;
                    } catch (RuntimeException e3) {
                        rid.g("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override
    public final void J(byte[] r26, int r27, int r28, defpackage.rhb r29, defpackage.tu2 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jqc.J(byte[], int, int, rhb, tu2):void");
    }

    @Override
    public final int V() {
        return 2;
    }

    @Override
    public final ihb l(int i, int i2, byte[] bArr) {
        return mk9.c(this, bArr, i2);
    }

    @Override
    public final void reset() {
    }
}
