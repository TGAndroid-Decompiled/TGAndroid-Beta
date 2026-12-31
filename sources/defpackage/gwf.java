package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
public final class gwf implements uhb {
    public static final y43 e;
    public final h48 a = new h48();
    public final h48 b = new h48();
    public final fwf c;
    public Inflater d;

    static {
        mp4 mp4Var = vr5.b;
        e = new y43(-9223372036854775807L, -9223372036854775807L, wd9.e);
    }

    public gwf(List list) {
        String[] split;
        int i;
        fwf fwfVar = new fwf();
        this.c = fwfVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = pjf.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split2 = str2.substring(9).split(",", -1);
                fwfVar.f = new int[split2.length];
                for (int i2 = 0; i2 < split2.length; i2++) {
                    int[] iArr = fwfVar.f;
                    try {
                        i = Integer.parseInt(split2[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        log.h("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split3 = str2.substring(6).trim().split("x", -1);
                if (split3.length != 2) {
                    log.g("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        fwfVar.g = Integer.parseInt(split3[0]);
                        fwfVar.h = Integer.parseInt(split3[1]);
                        fwfVar.d = true;
                    } catch (RuntimeException e3) {
                        log.h("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override
    public final void O0(byte[] r26, int r27, int r28, defpackage.thb r29, defpackage.zt2 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gwf.O0(byte[], int, int, thb, zt2):void");
    }

    @Override
    public final int b1() {
        return 2;
    }

    @Override
    public final khb g0(int i, int i2, byte[] bArr) {
        return loa.e(this, bArr, i2);
    }

    @Override
    public final void reset() {
    }
}
