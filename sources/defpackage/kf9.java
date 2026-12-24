package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executors;
public final class kf9 {
    public final short a;
    public final Object b;
    public final Object c;
    public Object d;

    public kf9(long j, jzb jzbVar) {
        this.a = (int) j;
        this.c = jzbVar;
        String str = ayc.a;
        this.b = Executors.newSingleThreadScheduledExecutor(new kw2("WatchdogTimer", (byte) 2));
    }

    public final int a() {
        short s = this.a;
        if (s != 2) {
            if (s != 3) {
                return 0;
            }
            return 512;
        }
        return 2048;
    }

    public kf9(int i, String str, int i2, ArrayList arrayList, byte[] bArr) {
        List unmodifiableList;
        this.c = str;
        this.a = i2;
        if (arrayList == null) {
            unmodifiableList = Collections.EMPTY_LIST;
        } else {
            unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
        }
        this.d = unmodifiableList;
        this.b = bArr;
    }

    public kf9(UUID uuid, int i, byte[] bArr, UUID[] uuidArr) {
        this.c = uuid;
        this.a = i;
        this.b = bArr;
        this.d = uuidArr;
    }
}
