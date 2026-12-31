package defpackage;

import org.telegram.tgnet.TLObject;
public abstract class mbi {
    public static void a(sec secVar, int i) {
        secVar.flags = i;
        secVar.relative = TLObject.hasFlag(i, 1);
        secVar.short_time = TLObject.hasFlag(i, 2);
        secVar.long_time = TLObject.hasFlag(i, 4);
        secVar.short_date = TLObject.hasFlag(i, 8);
        secVar.long_date = TLObject.hasFlag(i, 16);
        secVar.day_of_week = TLObject.hasFlag(i, 32);
    }
}
