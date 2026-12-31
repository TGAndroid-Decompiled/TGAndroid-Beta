package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class vbe extends TLMethod {
    public long hash;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -2069878259) {
            if (i != -402498398) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.gifs = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (ood) TLObject.TLdeserialize("messages.SavedGifs", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.getSavedGifs";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1559270965);
        outputSerializedData.writeInt64(this.hash);
    }
}
