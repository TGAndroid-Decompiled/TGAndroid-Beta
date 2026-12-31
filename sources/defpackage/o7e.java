package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class o7e extends TLMethod {
    public h4c peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-1571952873 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (yld) TLObject.TLdeserialize("messages.checkedHistoryImportPeer", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.checkHistoryImportPeer";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1573261059);
        this.peer.serializeToStream(outputSerializedData);
    }
}
