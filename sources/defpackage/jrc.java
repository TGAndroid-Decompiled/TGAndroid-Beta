package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
public final class jrc implements pib {
    public static final a53 e;
    public final i18 a = new i18();
    public final i18 b = new i18();
    public final irc c;
    public Inflater d;

    static {
        qq5 qq5Var = sq5.b;
        e = new a53(-9223372036854775807L, -9223372036854775807L, yc9.e);
    }

    public jrc(List list) {
        String[] split;
        int i;
        irc ircVar = new irc();
        this.c = ircVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = egc.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split2 = str2.substring(9).split(",", -1);
                ircVar.f = new int[split2.length];
                for (int i2 = 0; i2 < split2.length; i2++) {
                    int[] iArr = ircVar.f;
                    try {
                        i = Integer.parseInt(split2[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        xjd.g("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split3 = str2.substring(6).trim().split("x", -1);
                if (split3.length != 2) {
                    xjd.f("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        ircVar.g = Integer.parseInt(split3[0]);
                        ircVar.h = Integer.parseInt(split3[1]);
                        ircVar.d = true;
                    } catch (RuntimeException e3) {
                        xjd.g("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override
    public final fib e(int i, int i2, byte[] bArr) {
        return jl9.c(this, bArr, i2);
    }

    @Override
    public final void l(byte[] r26, int r27, int r28, defpackage.oib r29, defpackage.xt2 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jrc.l(byte[], int, int, oib, xt2):void");
    }

    @Override
    public final int r() {
        return 2;
    }

    @Override
    public final void reset() {
    }
}
