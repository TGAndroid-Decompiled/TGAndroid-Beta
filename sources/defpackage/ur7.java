package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
public final class ur7 implements Runnable {
    public final byte a;
    public final vr7 b;

    public ur7(vr7 vr7Var, byte b) {
        this.a = b;
        this.b = vr7Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        vr7 vr7Var = this.b;
        switch (b) {
            case 0:
                vr7Var.f = null;
                Utilities.e.b(new dr7(vr7Var, new ArrayList(vr7Var.b.entrySet()), (byte) 3));
                return;
            default:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    File a = vr7Var.a();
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
                    qe4.g(e, true);
                }
                pm.h3(new dr7(vr7Var, linkedHashMap, (byte) 4));
                return;
        }
    }
}
