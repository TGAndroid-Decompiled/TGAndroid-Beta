package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
public final class pvc implements bnb {
    public static final w63 e;
    public final o58 a = new o58();
    public final o58 b = new o58();
    public final ovc c;
    public Inflater d;

    static {
        zt5 zt5Var = bu5.b;
        e = new w63(-9223372036854775807L, -9223372036854775807L, dh9.e);
    }

    public pvc(List list) {
        String[] split;
        int i;
        ovc ovcVar = new ovc();
        this.c = ovcVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = nkc.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split2 = str2.substring(9).split(",", -1);
                ovcVar.f = new int[split2.length];
                for (int i2 = 0; i2 < split2.length; i2++) {
                    int[] iArr = ovcVar.f;
                    try {
                        i = Integer.parseInt(split2[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        hod.g("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split3 = str2.substring(6).trim().split("x", -1);
                if (split3.length != 2) {
                    hod.f("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        ovcVar.g = Integer.parseInt(split3[0]);
                        ovcVar.h = Integer.parseInt(split3[1]);
                        ovcVar.d = true;
                    } catch (RuntimeException e3) {
                        hod.g("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override
    public final rmb i(int i, int i2, byte[] bArr) {
        return gp9.c(this, bArr, i2);
    }

    @Override
    public final void r(byte[] r26, int r27, int r28, defpackage.anb r29, defpackage.sv2 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pvc.r(byte[], int, int, anb, sv2):void");
    }

    @Override
    public final int s() {
        return 2;
    }

    @Override
    public final void reset() {
    }
}
