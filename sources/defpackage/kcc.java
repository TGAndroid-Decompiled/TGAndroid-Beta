package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class kcc extends ibc {
    public long game_id;

    @Override
    public final String getName() {
        return "messageActionGameScore";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.game_id = inputSerializedData.readInt64(z);
        this.score = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1834538890);
        outputSerializedData.writeInt64(this.game_id);
        outputSerializedData.writeInt32(this.score);
    }
}
