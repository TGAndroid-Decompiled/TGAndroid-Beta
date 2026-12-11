package defpackage;

import java.util.Locale;
import java.util.UUID;
public final class rha {
    public final b0c a;
    public final dlc b;

    public rha(b0c b0cVar, dlc dlcVar) {
        b0cVar.getClass();
        dlcVar.getClass();
        this.a = b0cVar;
        this.b = dlcVar;
    }

    public final kha a(kha khaVar) {
        String str;
        int i;
        String str2;
        this.b.getClass();
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        String uuid = randomUUID.toString();
        uuid.getClass();
        String lowerCase = ulb.c(uuid, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (khaVar != null && (str2 = khaVar.b) != null) {
            str = str2;
        } else {
            str = lowerCase;
        }
        if (khaVar != null) {
            i = khaVar.c + 1;
        } else {
            i = 0;
        }
        int i2 = i;
        this.a.getClass();
        return new kha(lowerCase, str, i2, b0c.a().b);
    }
}
