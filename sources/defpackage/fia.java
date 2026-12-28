package defpackage;

import java.util.Locale;
import java.util.UUID;
public final class fia {
    public final tme a;
    public final j8f b;

    public fia(tme tmeVar, j8f j8fVar) {
        tmeVar.getClass();
        j8fVar.getClass();
        this.a = tmeVar;
        this.b = j8fVar;
    }

    public final yha a(yha yhaVar) {
        String str;
        int i;
        String str2;
        this.b.getClass();
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        String uuid = randomUUID.toString();
        uuid.getClass();
        String lowerCase = qlb.c(uuid, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (yhaVar != null && (str2 = yhaVar.b) != null) {
            str = str2;
        } else {
            str = lowerCase;
        }
        if (yhaVar != null) {
            i = yhaVar.c + 1;
        } else {
            i = 0;
        }
        int i2 = i;
        this.a.getClass();
        return new yha(lowerCase, str, i2, tme.a().b);
    }
}
