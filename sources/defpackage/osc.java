package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
public final class osc implements vjb {
    public static final v53 e;
    public final n28 a = new n28();
    public final n28 b = new n28();
    public final nsc c;
    public Inflater d;

    static {
        mr5 mr5Var = or5.b;
        e = new v53(-9223372036854775807L, -9223372036854775807L, de9.e);
    }

    public osc(List list) {
        String[] split;
        int i;
        nsc nscVar = new nsc();
        this.c = nscVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = mhc.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split2 = str2.substring(9).split(",", -1);
                nscVar.f = new int[split2.length];
                for (int i2 = 0; i2 < split2.length; i2++) {
                    int[] iArr = nscVar.f;
                    try {
                        i = Integer.parseInt(split2[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        bld.g("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split3 = str2.substring(6).trim().split("x", -1);
                if (split3.length != 2) {
                    bld.f("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        nscVar.g = Integer.parseInt(split3[0]);
                        nscVar.h = Integer.parseInt(split3[1]);
                        nscVar.d = true;
                    } catch (RuntimeException e3) {
                        bld.g("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override
    public final void B(byte[] r26, int r27, int r28, defpackage.ujb r29, defpackage.ru2 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.osc.B(byte[], int, int, ujb, ru2):void");
    }

    @Override
    public final int L() {
        return 2;
    }

    @Override
    public final ljb s(int i, int i2, byte[] bArr) {
        return nm9.c(this, bArr, i2);
    }

    @Override
    public final void reset() {
    }
}
