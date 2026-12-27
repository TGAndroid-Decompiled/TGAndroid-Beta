package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class egd extends TLMethod {
    public TLRPC.InputGroupCall call;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-790330702 != i) {
            tLObject = null;
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.channels = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (hpc) TLObject.TLdeserialize("phone.groupCallStreamChannels", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "phone.getGroupCallStreamChannels";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(447879488);
        this.call.serializeToStream(outputSerializedData);
    }
}
