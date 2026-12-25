package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
public final class e9d implements uxb {
    public static final p93 e;
    public final yd8 a = new yd8();
    public final yd8 b = new yd8();
    public final d9d c;
    public Inflater d;

    static {
        zv4 zv4Var = x06.b;
        e = new p93(-9223372036854775807L, -9223372036854775807L, zp9.e);
    }

    public e9d(List list) {
        String[] split;
        int i;
        d9d d9dVar = new d9d();
        this.c = d9dVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = swc.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split2 = str2.substring(9).split(",", -1);
                d9dVar.f = new int[split2.length];
                for (int i2 = 0; i2 < split2.length; i2++) {
                    int[] iArr = d9dVar.f;
                    try {
                        i = Integer.parseInt(split2[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        b2e.h("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split3 = str2.substring(6).trim().split("x", -1);
                if (split3.length != 2) {
                    b2e.g("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        d9dVar.g = Integer.parseInt(split3[0]);
                        d9dVar.h = Integer.parseInt(split3[1]);
                        d9dVar.d = true;
                    } catch (RuntimeException e3) {
                        b2e.h("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override
    public final kxb j(int i, int i2, byte[] bArr) {
        return bxb.d(this, bArr, i2);
    }

    @Override
    public final void s(byte[] r26, int r27, int r28, defpackage.txb r29, defpackage.ly2 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e9d.s(byte[], int, int, txb, ly2):void");
    }

    @Override
    public final int t() {
        return 2;
    }

    @Override
    public final void reset() {
    }
}
