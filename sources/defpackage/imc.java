package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public class imc extends hmc {
    public static final int constructor = 910500618;

    @Override
    public String getName() {
        return "pollAnswerVoters";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.chosen = TLObject.hasFlag(readInt32, 1);
        this.correct = TLObject.hasFlag(this.flags, 2);
        this.option = inputSerializedData.readByteArray(z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.voters = inputSerializedData.readInt32(z);
            this.recent_voters = Vector.deserialize(inputSerializedData, new r67((byte) 26), z);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(910500618);
        int flag = TLObject.setFlag(this.flags, 1, this.chosen);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.correct);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeByteArray(this.option);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.voters);
            Vector.serialize(outputSerializedData, this.recent_voters);
        }
    }
}
