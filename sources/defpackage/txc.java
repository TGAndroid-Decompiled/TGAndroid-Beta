package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
public final class txc implements wob {
    public static final k73 e;
    public final t68 a = new t68();
    public final t68 b = new t68();
    public final sxc c;
    public Inflater d;

    static {
        xu5 xu5Var = zu5.b;
        e = new k73(-9223372036854775807L, -9223372036854775807L, ji9.e);
    }

    public txc(List list) {
        String[] split;
        int i;
        sxc sxcVar = new sxc();
        this.c = sxcVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = pmc.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split2 = str2.substring(9).split(",", -1);
                sxcVar.f = new int[split2.length];
                for (int i2 = 0; i2 < split2.length; i2++) {
                    int[] iArr = sxcVar.f;
                    try {
                        i = Integer.parseInt(split2[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        lqd.g("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split3 = str2.substring(6).trim().split("x", -1);
                if (split3.length != 2) {
                    lqd.f("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        sxcVar.g = Integer.parseInt(split3[0]);
                        sxcVar.h = Integer.parseInt(split3[1]);
                        sxcVar.d = true;
                    } catch (RuntimeException e3) {
                        lqd.g("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override
    public final mob j(int i, int i2, byte[] bArr) {
        return qs9.c(this, bArr, i2);
    }

    @Override
    public final void m(byte[] r26, int r27, int r28, defpackage.vob r29, defpackage.ew2 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.txc.m(byte[], int, int, vob, ew2):void");
    }

    @Override
    public final int p() {
        return 2;
    }

    @Override
    public final void reset() {
    }
}
