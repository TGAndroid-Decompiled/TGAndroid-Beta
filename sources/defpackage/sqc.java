package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public class sqc extends rqc {
    public static final int constructor = -1546531968;

    @Override
    public String getName() {
        return "reactionCount";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.chosen_order = inputSerializedData.readInt32(z);
        }
        this.reaction = qqc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.count = inputSerializedData.readInt32(z);
        this.chosen = TLObject.hasFlag(this.flags, 1);
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1546531968);
        outputSerializedData.writeInt32(this.flags);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.chosen_order);
        }
        this.reaction.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.count);
    }
}
