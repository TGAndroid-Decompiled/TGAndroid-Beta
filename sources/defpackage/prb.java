package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
public class prb extends orb {
    public static final int constructor = -147976487;

    @Override
    public String getName() {
        return "botVerification";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.bot_id = inputSerializedData.readInt64(z);
        this.icon = inputSerializedData.readInt64(z);
        this.description = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-147976487);
        outputSerializedData.writeInt64(this.bot_id);
        outputSerializedData.writeInt64(this.icon);
        this.description.serializeToStream(outputSerializedData);
    }
}
