package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class l9e extends TLMethod {
    public int hash;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1626924713) {
            if (i != 1989032621) {
                tLObject = null;
            } else {
                ?? tLObject2 = new TLObject();
                tLObject2.reactions = new ArrayList<>();
                tLObject = tLObject2;
            }
        } else {
            tLObject = new TLObject();
        }
        return (fld) TLObject.TLdeserialize("messages.AvailableReactions", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.getAvailableReactions";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(417243308);
        outputSerializedData.writeInt32(this.hash);
    }
}
