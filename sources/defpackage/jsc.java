package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
public final class jsc implements rjb {
    public static final v53 e;
    public final j28 a = new j28();
    public final j28 b = new j28();
    public final isc c;
    public Inflater d;

    static {
        mr5 mr5Var = or5.b;
        e = new v53(-9223372036854775807L, -9223372036854775807L, zd9.e);
    }

    public jsc(List list) {
        String[] split;
        int i;
        isc iscVar = new isc();
        this.c = iscVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = ghc.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split2 = str2.substring(9).split(",", -1);
                iscVar.f = new int[split2.length];
                for (int i2 = 0; i2 < split2.length; i2++) {
                    int[] iArr = iscVar.f;
                    try {
                        i = Integer.parseInt(split2[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        xkd.g("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split3 = str2.substring(6).trim().split("x", -1);
                if (split3.length != 2) {
                    xkd.f("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        iscVar.g = Integer.parseInt(split3[0]);
                        iscVar.h = Integer.parseInt(split3[1]);
                        iscVar.d = true;
                    } catch (RuntimeException e3) {
                        xkd.g("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override
    public final void B(byte[] r26, int r27, int r28, defpackage.qjb r29, defpackage.ru2 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jsc.B(byte[], int, int, qjb, ru2):void");
    }

    @Override
    public final int L() {
        return 2;
    }

    @Override
    public final hjb s(int i, int i2, byte[] bArr) {
        return jm9.c(this, bArr, i2);
    }

    @Override
    public final void reset() {
    }
}
