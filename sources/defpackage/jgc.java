package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public class jgc extends mfc {
    @Override
    public final String getName() {
        return "messageMediaStory";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.via_mention = TLObject.hasFlag(readInt32, 2);
        this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.id = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.storyItem = e0d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1758159491);
        int flag = TLObject.setFlag(this.flags, 2, this.via_mention);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.id);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.storyItem.serializeToStream(outputSerializedData);
        }
    }
}
