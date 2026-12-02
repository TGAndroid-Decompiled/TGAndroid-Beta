package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
public final class jtc implements okb {
    public static final o63 e;
    public final d38 a = new d38();
    public final d38 b = new d38();
    public final itc c;
    public Inflater d;

    static {
        hs5 hs5Var = js5.b;
        e = new o63(-9223372036854775807L, -9223372036854775807L, te9.e);
    }

    public jtc(List list) {
        String[] split;
        int i;
        itc itcVar = new itc();
        this.c = itcVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = hic.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split2 = str2.substring(9).split(",", -1);
                itcVar.f = new int[split2.length];
                for (int i2 = 0; i2 < split2.length; i2++) {
                    int[] iArr = itcVar.f;
                    try {
                        i = Integer.parseInt(split2[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        bmd.g("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split3 = str2.substring(6).trim().split("x", -1);
                if (split3.length != 2) {
                    bmd.f("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        itcVar.g = Integer.parseInt(split3[0]);
                        itcVar.h = Integer.parseInt(split3[1]);
                        itcVar.d = true;
                    } catch (RuntimeException e3) {
                        bmd.g("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override
    public final void E(byte[] r26, int r27, int r28, defpackage.nkb r29, defpackage.kv2 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jtc.E(byte[], int, int, nkb, kv2):void");
    }

    @Override
    public final int K() {
        return 2;
    }

    @Override
    public final ekb s(int i, int i2, byte[] bArr) {
        return dn9.c(this, bArr, i2);
    }

    @Override
    public final void reset() {
    }
}
