package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
public enum clc implements TLEnum {
    reactionNotificationsFromAll(1268654752),
    reactionNotificationsFromContacts(-1161583078);
    
    private final int constructor;

    clc(int i) {
        this.constructor = i;
    }

    public static clc a(InputSerializedData inputSerializedData, int i, boolean z) {
        clc clcVar;
        if (i != -1161583078) {
            if (i != 1268654752) {
                clcVar = null;
            } else {
                clcVar = reactionNotificationsFromAll;
            }
        } else {
            clcVar = reactionNotificationsFromContacts;
        }
        if (clcVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "ReactionNotificationsFrom", i, z);
        }
        return clcVar;
    }

    @Override
    public final boolean is(TLObject tLObject) {
        return emb.d(this, tLObject);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
