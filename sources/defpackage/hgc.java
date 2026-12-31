package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public class hgc extends mfc {
    public mfc attached_media;
    public soc poll;
    public apc results;

    @Override
    public final String getName() {
        return "messageMediaPoll";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.poll = soc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.results = apc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.attached_media = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(2000637542);
        int i = this.flags;
        if (this.attached_media != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.poll.serializeToStream(outputSerializedData);
        this.results.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.attached_media.serializeToStream(outputSerializedData);
        }
    }
}
