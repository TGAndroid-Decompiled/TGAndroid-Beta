package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class uae extends TLMethod {
    public y6c call;
    public boolean can_self_unmute;
    private int flags;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (541839704 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (hjd) TLObject.TLdeserialize("phone.exportedGroupCallInvite", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "phone.exportGroupCallInvite";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-425040769);
        int flag = TLObject.setFlag(this.flags, 1, this.can_self_unmute);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.call.serializeToStream(outputSerializedData);
    }
}
