package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
public final class fvc implements jmb {
    public static final s63 e;
    public final r48 a = new r48();
    public final r48 b = new r48();
    public final evc c;
    public Inflater d;

    static {
        ws5 ws5Var = ys5.b;
        e = new s63(-9223372036854775807L, -9223372036854775807L, ig9.e);
    }

    public fvc(List list) {
        String[] split;
        int i;
        evc evcVar = new evc();
        this.c = evcVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = dkc.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split2 = str2.substring(9).split(",", -1);
                evcVar.f = new int[split2.length];
                for (int i2 = 0; i2 < split2.length; i2++) {
                    int[] iArr = evcVar.f;
                    try {
                        i = Integer.parseInt(split2[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        vnd.g("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split3 = str2.substring(6).trim().split("x", -1);
                if (split3.length != 2) {
                    vnd.f("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        evcVar.g = Integer.parseInt(split3[0]);
                        evcVar.h = Integer.parseInt(split3[1]);
                        evcVar.d = true;
                    } catch (RuntimeException e3) {
                        vnd.g("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override
    public final zlb o(int i, int i2, byte[] bArr) {
        return to9.c(this, bArr, i2);
    }

    @Override
    public final void s(byte[] r26, int r27, int r28, defpackage.imb r29, defpackage.ov2 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fvc.s(byte[], int, int, imb, ov2):void");
    }

    @Override
    public final int u() {
        return 2;
    }

    @Override
    public final void reset() {
    }
}
