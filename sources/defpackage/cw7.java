package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
public final class cw7 implements Runnable {
    public final byte a;
    public final dw7 b;

    public cw7(dw7 dw7Var, byte b) {
        this.a = b;
        this.b = dw7Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        dw7 dw7Var = this.b;
        switch (b) {
            case 0:
                dw7Var.f = null;
                Utilities.e.b(new lv7(dw7Var, new ArrayList(dw7Var.b.entrySet()), (byte) 3));
                return;
            default:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    File a = dw7Var.a();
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
                    ug4.g(e, true);
                }
                nm.h3(new lv7(dw7Var, linkedHashMap, (byte) 4));
                return;
        }
    }
}
