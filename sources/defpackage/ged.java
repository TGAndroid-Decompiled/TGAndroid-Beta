package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class ged extends TLObject {
    public byte[] seed;
    public long stake_ton_amount;
    public long ton_amount;

    @Override
    public final String getName() {
        return "messages.emojiGameOutcome";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.seed = inputSerializedData.readByteArray(z);
        this.stake_ton_amount = inputSerializedData.readInt64(z);
        this.ton_amount = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-634726841);
        outputSerializedData.writeByteArray(this.seed);
        outputSerializedData.writeInt64(this.stake_ton_amount);
        outputSerializedData.writeInt64(this.ton_amount);
    }
}
