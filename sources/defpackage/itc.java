package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
public final class itc implements nkb {
    public static final o63 e;
    public final c38 a = new c38();
    public final c38 b = new c38();
    public final htc c;
    public Inflater d;

    static {
        gs5 gs5Var = is5.b;
        e = new o63(-9223372036854775807L, -9223372036854775807L, se9.e);
    }

    public itc(List list) {
        String[] split;
        int i;
        htc htcVar = new htc();
        this.c = htcVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = gic.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split2 = str2.substring(9).split(",", -1);
                htcVar.f = new int[split2.length];
                for (int i2 = 0; i2 < split2.length; i2++) {
                    int[] iArr = htcVar.f;
                    try {
                        i = Integer.parseInt(split2[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        amd.g("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split3 = str2.substring(6).trim().split("x", -1);
                if (split3.length != 2) {
                    amd.f("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        htcVar.g = Integer.parseInt(split3[0]);
                        htcVar.h = Integer.parseInt(split3[1]);
                        htcVar.d = true;
                    } catch (RuntimeException e3) {
                        amd.g("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override
    public final void E(byte[] r26, int r27, int r28, defpackage.mkb r29, defpackage.kv2 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.itc.E(byte[], int, int, mkb, kv2):void");
    }

    @Override
    public final int K() {
        return 2;
    }

    @Override
    public final dkb s(int i, int i2, byte[] bArr) {
        return cn9.c(this, bArr, i2);
    }

    @Override
    public final void reset() {
    }
}
