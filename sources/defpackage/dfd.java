package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class dfd extends cfd {
    public long hash;
    public ArrayList<TLRPC.Document> ringtones;

    @Override
    public final String getName() {
        return "account.savedRingtones";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt64(z);
        this.ringtones = Vector.deserialize(inputSerializedData, new une((byte) 9), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1041683259);
        outputSerializedData.writeInt64(this.hash);
        Vector.serialize(outputSerializedData, this.ringtones);
    }
}
