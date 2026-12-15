package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
public final class pu7 implements Runnable {
    public final byte a;
    public final qu7 b;

    public pu7(qu7 qu7Var, byte b) {
        this.a = b;
        this.b = qu7Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        qu7 qu7Var = this.b;
        switch (b) {
            case 0:
                qu7Var.f = null;
                Utilities.e.b(new fl7(qu7Var, new ArrayList(qu7Var.b.entrySet()), (byte) 18));
                return;
            default:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    File a = qu7Var.a();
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
                    bg4.g(e, true);
                }
                bm.f3(new fl7(qu7Var, linkedHashMap, (byte) 19));
                return;
        }
    }
}
