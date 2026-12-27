package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class adc extends x9c {
    public long bot_id;
    public boolean confirmed;
    public int date;
    public String device;
    private int flags;
    public String location;

    @Override
    public final String getName() {
        return "updateNewBotConnection";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.confirmed = TLObject.hasFlag(readInt32, 1);
        this.bot_id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.date = inputSerializedData.readInt32(z);
            this.device = inputSerializedData.readString(z);
            this.location = inputSerializedData.readString(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1306491994);
        int flag = TLObject.setFlag(this.flags, 1, this.confirmed);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.bot_id);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.device);
            outputSerializedData.writeString(this.location);
        }
    }
}
