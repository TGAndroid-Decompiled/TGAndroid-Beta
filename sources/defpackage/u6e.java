package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class u6e extends TLMethod {
    public String path;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != 1722786150) {
            if (i != 1783556146) {
                tLObject = null;
            } else {
                ?? tLObject2 = new TLObject();
                tLObject2.entities = new ArrayList<>();
                tLObject = tLObject2;
            }
        } else {
            tLObject = new TLObject();
        }
        return (sjd) TLObject.TLdeserialize("help.DeepLinkInfo", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "help.getDeepLinkInfo";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1072547679);
        outputSerializedData.writeString(this.path);
    }
}
