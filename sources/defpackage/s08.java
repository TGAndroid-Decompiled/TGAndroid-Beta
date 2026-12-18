package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
public final class s08 implements Runnable {
    public final byte a;
    public final t08 b;

    public s08(t08 t08Var, byte b) {
        this.a = b;
        this.b = t08Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        t08 t08Var = this.b;
        switch (b) {
            case 0:
                t08Var.f = null;
                Utilities.e.b(new dq7(t08Var, new ArrayList(t08Var.b.entrySet()), (byte) 28));
                return;
            default:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    File a = t08Var.a();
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
                    pj4.g(e, true);
                }
                cm.f3(new dq7(t08Var, linkedHashMap, (byte) 29));
                return;
        }
    }
}
