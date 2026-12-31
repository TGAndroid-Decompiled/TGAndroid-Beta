package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public class pfc extends mfc {
    public String emoticon;
    public nmd game_outcome;
    public int value;

    @Override
    public final String getName() {
        return "messageMediaDice";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        this.flags = inputSerializedData.readInt32(z);
        this.value = inputSerializedData.readInt32(z);
        this.emoticon = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            int readInt32 = inputSerializedData.readInt32(z);
            if (-634726841 != readInt32) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
            this.game_outcome = (nmd) TLObject.TLdeserialize("messages.emojiGameOutcome", tLObject, inputSerializedData, readInt32, z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(147581959);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt32(this.value);
        outputSerializedData.writeString(this.emoticon);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.game_outcome.serializeToStream(outputSerializedData);
        }
    }
}
