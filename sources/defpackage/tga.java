package defpackage;

import java.util.Locale;
import java.util.UUID;
public final class tga {
    public final fzb a;
    public final lkc b;

    public tga(fzb fzbVar, lkc lkcVar) {
        fzbVar.getClass();
        lkcVar.getClass();
        this.a = fzbVar;
        this.b = lkcVar;
    }

    public final mga a(mga mgaVar) {
        String str;
        int i;
        String str2;
        this.b.getClass();
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        String uuid = randomUUID.toString();
        uuid.getClass();
        String lowerCase = vkb.c(uuid, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (mgaVar != null && (str2 = mgaVar.b) != null) {
            str = str2;
        } else {
            str = lowerCase;
        }
        if (mgaVar != null) {
            i = mgaVar.c + 1;
        } else {
            i = 0;
        }
        int i2 = i;
        this.a.getClass();
        return new mga(lowerCase, str, i2, fzb.a().b);
    }
}
