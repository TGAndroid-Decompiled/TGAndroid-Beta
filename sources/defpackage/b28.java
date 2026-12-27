package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
public final class b28 implements Runnable {
    public final byte a;
    public final c28 b;

    public b28(c28 c28Var, byte b) {
        this.a = b;
        this.b = c28Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        c28 c28Var = this.b;
        switch (b) {
            case 0:
                c28Var.f = null;
                Utilities.e.b(new y18(c28Var, new ArrayList(c28Var.b.entrySet()), (byte) 1));
                return;
            default:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    File a = c28Var.a();
                    if (a.exists()) {
                        SerializedData serializedData = new SerializedData(a);
                        if (serializedData.readInt32(false) == 1) {
                            i = serializedData.readInt32(false);
                        } else {
                            i = 0;
                        }
                        for (int i2 = 0; i2 < i; i2++) {
                            String readString = serializedData.readString(false);
                            ?? obj = new Object();
                            obj.a = serializedData.readString(false);
                            TLRPC.TL_textWithEntities TLdeserialize = TLRPC.TL_textWithEntities.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                            obj.b = TLdeserialize;
                            if (readString != null && TLdeserialize != null) {
                                linkedHashMap.put(readString, obj);
                            }
                        }
                        serializedData.cleanup();
                    }
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                an.h3(new y18(c28Var, linkedHashMap, (byte) 2));
                return;
        }
    }
}
