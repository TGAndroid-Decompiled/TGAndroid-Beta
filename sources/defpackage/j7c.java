package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLParseException;
public enum j7c implements TLEnum {
    reactionNotificationsFromAll(1268654752),
    reactionNotificationsFromContacts(-1161583078);
    
    private final int constructor;

    j7c(int i) {
        this.constructor = i;
    }

    public static j7c a(InputSerializedData inputSerializedData, int i, boolean z) {
        j7c j7cVar;
        if (i != -1161583078) {
            if (i != 1268654752) {
                j7cVar = null;
            } else {
                j7cVar = reactionNotificationsFromAll;
            }
        } else {
            j7cVar = reactionNotificationsFromContacts;
        }
        if (j7cVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "ReactionNotificationsFrom", i, z);
        }
        return j7cVar;
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
