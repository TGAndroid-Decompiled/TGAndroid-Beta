package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
public final class qu7 implements Runnable {
    public final byte a;
    public final ru7 b;

    public qu7(ru7 ru7Var, byte b) {
        this.a = b;
        this.b = ru7Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        ru7 ru7Var = this.b;
        switch (b) {
            case 0:
                ru7Var.f = null;
                Utilities.e.b(new gl7(ru7Var, new ArrayList(ru7Var.b.entrySet()), (byte) 18));
                return;
            default:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    File a = ru7Var.a();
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
                    cg4.g(e, true);
                }
                bm.f3(new gl7(ru7Var, linkedHashMap, (byte) 19));
                return;
        }
    }
}
