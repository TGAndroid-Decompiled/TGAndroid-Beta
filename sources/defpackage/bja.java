package defpackage;

import java.util.Locale;
import java.util.UUID;
public final class bja {
    public final s1c a;
    public final wmc b;

    public bja(s1c s1cVar, wmc wmcVar) {
        s1cVar.getClass();
        wmcVar.getClass();
        this.a = s1cVar;
        this.b = wmcVar;
    }

    public final uia a(uia uiaVar) {
        String str;
        int i;
        String str2;
        this.b.getClass();
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        String uuid = randomUUID.toString();
        uuid.getClass();
        String lowerCase = gnb.c(uuid, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (uiaVar != null && (str2 = uiaVar.b) != null) {
            str = str2;
        } else {
            str = lowerCase;
        }
        if (uiaVar != null) {
            i = uiaVar.c + 1;
        } else {
            i = 0;
        }
        int i2 = i;
        this.a.getClass();
        return new uia(lowerCase, str, i2, s1c.a().b);
    }
}
