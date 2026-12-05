package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
public final class qs7 implements Runnable {
    public final byte a;
    public final rs7 b;

    public qs7(rs7 rs7Var, byte b) {
        this.a = b;
        this.b = rs7Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        rs7 rs7Var = this.b;
        switch (b) {
            case 0:
                rs7Var.f = null;
                Utilities.e.b(new mj7(rs7Var, new ArrayList(rs7Var.b.entrySet()), (byte) 16));
                return;
            default:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    File a = rs7Var.a();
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
                    ef4.g(e, true);
                }
                pl.e3(new mj7(rs7Var, linkedHashMap, (byte) 17));
                return;
        }
    }
}
