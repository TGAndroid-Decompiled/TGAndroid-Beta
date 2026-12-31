package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public final class v5c extends u5c {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        w7c a = w7c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        ?? tLObject = new TLObject();
        tLObject.user_id = a.user_id;
        tLObject.access_hash = a.access_hash;
        this.peer = tLObject;
        this.story_id = inputSerializedData.readInt32(z);
    }
}
