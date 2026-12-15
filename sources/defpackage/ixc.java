package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
public final class ixc implements mob {
    public static final k73 e;
    public final p68 a = new p68();
    public final p68 b = new p68();
    public final hxc c;
    public Inflater d;

    static {
        uu5 uu5Var = wu5.b;
        e = new k73(-9223372036854775807L, -9223372036854775807L, fi9.e);
    }

    public ixc(List list) {
        String[] split;
        int i;
        hxc hxcVar = new hxc();
        this.c = hxcVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = gmc.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split2 = str2.substring(9).split(",", -1);
                hxcVar.f = new int[split2.length];
                for (int i2 = 0; i2 < split2.length; i2++) {
                    int[] iArr = hxcVar.f;
                    try {
                        i = Integer.parseInt(split2[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        zpd.g("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split3 = str2.substring(6).trim().split("x", -1);
                if (split3.length != 2) {
                    zpd.f("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        hxcVar.g = Integer.parseInt(split3[0]);
                        hxcVar.h = Integer.parseInt(split3[1]);
                        hxcVar.d = true;
                    } catch (RuntimeException e3) {
                        zpd.g("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override
    public final cob i(int i, int i2, byte[] bArr) {
        return ms9.c(this, bArr, i2);
    }

    @Override
    public final void l(byte[] r26, int r27, int r28, defpackage.lob r29, defpackage.ew2 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ixc.l(byte[], int, int, lob, ew2):void");
    }

    @Override
    public final int p() {
        return 2;
    }

    @Override
    public final void reset() {
    }
}
