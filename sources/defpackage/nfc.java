package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class nfc extends mfc {
    public byte[] option;

    @Override
    public final String getName() {
        return "messagePeerVote";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.option = inputSerializedData.readByteArray(z);
        this.date = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1228133028);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.option);
        outputSerializedData.writeInt32(this.date);
    }
}
