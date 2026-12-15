package defpackage;

import java.util.Locale;
import java.util.UUID;
public final class hja {
    public final d2c a;
    public final inc b;

    public hja(d2c d2cVar, inc incVar) {
        d2cVar.getClass();
        incVar.getClass();
        this.a = d2cVar;
        this.b = incVar;
    }

    public final aja a(aja ajaVar) {
        String str;
        int i;
        String str2;
        this.b.getClass();
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        String uuid = randomUUID.toString();
        uuid.getClass();
        String lowerCase = snb.c(uuid, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (ajaVar != null && (str2 = ajaVar.b) != null) {
            str = str2;
        } else {
            str = lowerCase;
        }
        if (ajaVar != null) {
            i = ajaVar.c + 1;
        } else {
            i = 0;
        }
        int i2 = i;
        this.a.getClass();
        return new aja(lowerCase, str, i2, d2c.a().b);
    }
}
