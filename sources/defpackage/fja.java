package defpackage;

import java.util.Locale;
import java.util.UUID;
public final class fja {
    public final b2c a;
    public final fnc b;

    public fja(b2c b2cVar, fnc fncVar) {
        b2cVar.getClass();
        fncVar.getClass();
        this.a = b2cVar;
        this.b = fncVar;
    }

    public final yia a(yia yiaVar) {
        String str;
        int i;
        String str2;
        this.b.getClass();
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        String uuid = randomUUID.toString();
        uuid.getClass();
        String lowerCase = qnb.c(uuid, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (yiaVar != null && (str2 = yiaVar.b) != null) {
            str = str2;
        } else {
            str = lowerCase;
        }
        if (yiaVar != null) {
            i = yiaVar.c + 1;
        } else {
            i = 0;
        }
        int i2 = i;
        this.a.getClass();
        return new yia(lowerCase, str, i2, b2c.a().b);
    }
}
