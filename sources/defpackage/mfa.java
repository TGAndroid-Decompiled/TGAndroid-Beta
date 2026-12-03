package defpackage;

import java.util.Locale;
import java.util.UUID;
public final class mfa {
    public final oxb a;
    public final wic b;

    public mfa(oxb oxbVar, wic wicVar) {
        oxbVar.getClass();
        wicVar.getClass();
        this.a = oxbVar;
        this.b = wicVar;
    }

    public final ffa a(ffa ffaVar) {
        String str;
        int i;
        String str2;
        this.b.getClass();
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        String uuid = randomUUID.toString();
        uuid.getClass();
        String lowerCase = ijb.c(uuid, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (ffaVar != null && (str2 = ffaVar.b) != null) {
            str = str2;
        } else {
            str = lowerCase;
        }
        if (ffaVar != null) {
            i = ffaVar.c + 1;
        } else {
            i = 0;
        }
        int i2 = i;
        this.a.getClass();
        return new ffa(lowerCase, str, i2, oxb.a().b);
    }
}
