package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class nne extends TLMethod {
    public long hash;
    public w7c id;
    public int limit;
    public int offset;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -477656412) {
            if (i != 883094167) {
                tLObject = null;
            } else {
                ?? tLObject2 = new TLObject();
                tLObject2.documents = new ArrayList<>();
                tLObject = tLObject2;
            }
        } else {
            tLObject = new TLObject();
        }
        return (hud) TLObject.TLdeserialize("users.SavedMusic", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "users.getSavedMusic";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2022539235);
        this.id.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.offset);
        outputSerializedData.writeInt32(this.limit);
        outputSerializedData.writeInt64(this.hash);
    }
}
