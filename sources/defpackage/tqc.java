package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
public enum tqc implements TLEnum {
    reactionNotificationsFromAll(1268654752),
    reactionNotificationsFromContacts(-1161583078);
    
    private final int constructor;

    tqc(int i) {
        this.constructor = i;
    }

    public static tqc a(InputSerializedData inputSerializedData, int i, boolean z) {
        tqc tqcVar;
        if (i != -1161583078) {
            if (i != 1268654752) {
                tqcVar = null;
            } else {
                tqcVar = reactionNotificationsFromAll;
            }
        } else {
            tqcVar = reactionNotificationsFromContacts;
        }
        if (tqcVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "ReactionNotificationsFrom", i, z);
        }
        return tqcVar;
    }

    @Override
    public final boolean is(TLObject tLObject) {
        return loa.d(this, tLObject);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
