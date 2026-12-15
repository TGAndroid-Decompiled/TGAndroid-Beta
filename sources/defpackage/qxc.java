package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
public final class qxc implements tob {
    public static final k73 e;
    public final s68 a = new s68();
    public final s68 b = new s68();
    public final pxc c;
    public Inflater d;

    static {
        wu5 wu5Var = yu5.b;
        e = new k73(-9223372036854775807L, -9223372036854775807L, ii9.e);
    }

    public qxc(List list) {
        String[] split;
        int i;
        pxc pxcVar = new pxc();
        this.c = pxcVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = nmc.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split2 = str2.substring(9).split(",", -1);
                pxcVar.f = new int[split2.length];
                for (int i2 = 0; i2 < split2.length; i2++) {
                    int[] iArr = pxcVar.f;
                    try {
                        i = Integer.parseInt(split2[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        jqd.g("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split3 = str2.substring(6).trim().split("x", -1);
                if (split3.length != 2) {
                    jqd.f("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        pxcVar.g = Integer.parseInt(split3[0]);
                        pxcVar.h = Integer.parseInt(split3[1]);
                        pxcVar.d = true;
                    } catch (RuntimeException e3) {
                        jqd.g("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override
    public final job j(int i, int i2, byte[] bArr) {
        return ps9.c(this, bArr, i2);
    }

    @Override
    public final void m(byte[] r26, int r27, int r28, defpackage.sob r29, defpackage.ew2 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qxc.m(byte[], int, int, sob, ew2):void");
    }

    @Override
    public final int p() {
        return 2;
    }

    @Override
    public final void reset() {
    }
}
