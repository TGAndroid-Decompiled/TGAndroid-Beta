package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class uwd extends TLMethod {
    public long hash;
    public g8c peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        nad nadVar;
        if (i != 273664114) {
            if (i != 1509940017) {
                nadVar = null;
            } else {
                nadVar = new nad();
            }
        } else {
            nadVar = new nad();
        }
        return (nad) TLObject.TLdeserialize("ephemeral.WelcomeMessages", nadVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "ephemeral.getWelcomeMessages";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-610614899);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.hash);
    }
}
