package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
public final class e8d implements ywb {
    public static final n83 e;
    public final jd8 a = new jd8();
    public final jd8 b = new jd8();
    public final d8d c;
    public Inflater d;

    static {
        xu4 xu4Var = uz5.b;
        e = new n83(-9223372036854775807L, -9223372036854775807L, hp9.e);
    }

    public e8d(List list) {
        String[] split;
        int i;
        d8d d8dVar = new d8d();
        this.c = d8dVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = ovc.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split2 = str2.substring(9).split(",", -1);
                d8dVar.f = new int[split2.length];
                for (int i2 = 0; i2 < split2.length; i2++) {
                    int[] iArr = d8dVar.f;
                    try {
                        i = Integer.parseInt(split2[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        v0e.h("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split3 = str2.substring(6).trim().split("x", -1);
                if (split3.length != 2) {
                    v0e.g("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        d8dVar.g = Integer.parseInt(split3[0]);
                        d8dVar.h = Integer.parseInt(split3[1]);
                        d8dVar.d = true;
                    } catch (RuntimeException e3) {
                        v0e.h("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override
    public final owb k(int i, int i2, byte[] bArr) {
        return le9.a(this, bArr, i2);
    }

    @Override
    public final void q(byte[] r26, int r27, int r28, defpackage.xwb r29, defpackage.kx2 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e8d.q(byte[], int, int, xwb, kx2):void");
    }

    @Override
    public final int r() {
        return 2;
    }

    @Override
    public final void reset() {
    }
}
