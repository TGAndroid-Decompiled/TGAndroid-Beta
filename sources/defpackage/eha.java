package defpackage;

import java.util.Locale;
import java.util.UUID;
public final class eha {
    public final mzb a;
    public final skc b;

    public eha(mzb mzbVar, skc skcVar) {
        mzbVar.getClass();
        skcVar.getClass();
        this.a = mzbVar;
        this.b = skcVar;
    }

    public final xga a(xga xgaVar) {
        String str;
        int i;
        String str2;
        this.b.getClass();
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        String uuid = randomUUID.toString();
        uuid.getClass();
        String lowerCase = dlb.c(uuid, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (xgaVar != null && (str2 = xgaVar.b) != null) {
            str = str2;
        } else {
            str = lowerCase;
        }
        if (xgaVar != null) {
            i = xgaVar.c + 1;
        } else {
            i = 0;
        }
        int i2 = i;
        this.a.getClass();
        return new xga(lowerCase, str, i2, mzb.a().b);
    }
}
