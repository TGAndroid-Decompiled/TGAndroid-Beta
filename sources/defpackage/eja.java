package defpackage;

import java.util.Locale;
import java.util.UUID;
public final class eja {
    public final z1c a;
    public final dnc b;

    public eja(z1c z1cVar, dnc dncVar) {
        z1cVar.getClass();
        dncVar.getClass();
        this.a = z1cVar;
        this.b = dncVar;
    }

    public final xia a(xia xiaVar) {
        String str;
        int i;
        String str2;
        this.b.getClass();
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        String uuid = randomUUID.toString();
        uuid.getClass();
        String lowerCase = nnb.c(uuid, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (xiaVar != null && (str2 = xiaVar.b) != null) {
            str = str2;
        } else {
            str = lowerCase;
        }
        if (xiaVar != null) {
            i = xiaVar.c + 1;
        } else {
            i = 0;
        }
        int i2 = i;
        this.a.getClass();
        return new xia(lowerCase, str, i2, z1c.a().b);
    }
}
