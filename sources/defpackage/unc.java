package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
public enum unc implements TLEnum {
    reactionNotificationsFromAll(1268654752),
    reactionNotificationsFromContacts(-1161583078);
    
    private final int constructor;

    unc(int i) {
        this.constructor = i;
    }

    public static unc a(InputSerializedData inputSerializedData, int i, boolean z) {
        unc uncVar;
        if (i != -1161583078) {
            if (i != 1268654752) {
                uncVar = null;
            } else {
                uncVar = reactionNotificationsFromAll;
            }
        } else {
            uncVar = reactionNotificationsFromContacts;
        }
        if (uncVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "ReactionNotificationsFrom", i, z);
        }
        return uncVar;
    }

    @Override
    public final boolean is(TLObject tLObject) {
        return mob.d(this, tLObject);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
