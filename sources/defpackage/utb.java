package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class utb extends TLObject {
    public int date;
    public TLRPC.MessageMedia media;

    public static utb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (602479523 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (utb) TLObject.TLdeserialize("botPreviewMedia", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "botPreviewMedia";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.date = inputSerializedData.readInt32(z);
        this.media = TLRPC.MessageMedia.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(602479523);
        outputSerializedData.writeInt32(this.date);
        this.media.serializeToStream(outputSerializedData);
    }
}
