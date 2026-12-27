package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ugc extends TLObject {
    public TLRPC.TL_autoDownloadSettings high;
    public TLRPC.TL_autoDownloadSettings low;
    public TLRPC.TL_autoDownloadSettings medium;

    @Override
    public final String getName() {
        return "account.autoDownloadSettings";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.low = TLRPC.TL_autoDownloadSettings.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.medium = TLRPC.TL_autoDownloadSettings.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.high = TLRPC.TL_autoDownloadSettings.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1674235686);
        this.low.serializeToStream(outputSerializedData);
        this.medium.serializeToStream(outputSerializedData);
        this.high.serializeToStream(outputSerializedData);
    }
}
