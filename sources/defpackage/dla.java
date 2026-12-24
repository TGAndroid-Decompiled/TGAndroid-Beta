package defpackage;

import java.util.Locale;
import java.util.UUID;
public final class dla {
    public final q4c a;
    public final iqc b;

    public dla(q4c q4cVar, iqc iqcVar) {
        q4cVar.getClass();
        iqcVar.getClass();
        this.a = q4cVar;
        this.b = iqcVar;
    }

    public final wka a(wka wkaVar) {
        String str;
        int i;
        String str2;
        this.b.getClass();
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        String uuid = randomUUID.toString();
        uuid.getClass();
        String lowerCase = rpb.c(uuid, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (wkaVar != null && (str2 = wkaVar.b) != null) {
            str = str2;
        } else {
            str = lowerCase;
        }
        if (wkaVar != null) {
            i = wkaVar.c + 1;
        } else {
            i = 0;
        }
        int i2 = i;
        this.a.getClass();
        return new wka(lowerCase, str, i2, q4c.a().b);
    }
}
