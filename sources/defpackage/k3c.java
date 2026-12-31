package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class k3c extends v2c {
    public byte[] client_seed;
    public String game_hash;
    public long ton_amount;

    @Override
    public final String getName() {
        return "inputMediaStakeDice";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.game_hash = inputSerializedData.readString(z);
        this.ton_amount = inputSerializedData.readInt64(z);
        this.client_seed = inputSerializedData.readByteArray(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-207018934);
        outputSerializedData.writeString(this.game_hash);
        outputSerializedData.writeInt64(this.ton_amount);
        outputSerializedData.writeByteArray(this.client_seed);
    }
}
