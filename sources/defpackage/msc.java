package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
public final class msc implements ujb {
    public static final v53 e;
    public final m28 a = new m28();
    public final m28 b = new m28();
    public final lsc c;
    public Inflater d;

    static {
        nr5 nr5Var = pr5.b;
        e = new v53(-9223372036854775807L, -9223372036854775807L, ce9.e);
    }

    public msc(List list) {
        String[] split;
        int i;
        lsc lscVar = new lsc();
        this.c = lscVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = jhc.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split2 = str2.substring(9).split(",", -1);
                lscVar.f = new int[split2.length];
                for (int i2 = 0; i2 < split2.length; i2++) {
                    int[] iArr = lscVar.f;
                    try {
                        i = Integer.parseInt(split2[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        ald.g("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split3 = str2.substring(6).trim().split("x", -1);
                if (split3.length != 2) {
                    ald.f("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        lscVar.g = Integer.parseInt(split3[0]);
                        lscVar.h = Integer.parseInt(split3[1]);
                        lscVar.d = true;
                    } catch (RuntimeException e3) {
                        ald.g("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override
    public final void B(byte[] r26, int r27, int r28, defpackage.tjb r29, defpackage.ru2 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.msc.B(byte[], int, int, tjb, ru2):void");
    }

    @Override
    public final int L() {
        return 2;
    }

    @Override
    public final kjb s(int i, int i2, byte[] bArr) {
        return mm9.c(this, bArr, i2);
    }

    @Override
    public final void reset() {
    }
}
