package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public class kbc extends ibc {
    public static final int constructor = -988359047;
    public iqb app;
    public boolean attach_menu;
    public String domain;
    public boolean from_request;

    @Override
    public String getName() {
        return "messageActionBotAllowed";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.attach_menu = TLObject.hasFlag(readInt32, 2);
        this.from_request = TLObject.hasFlag(this.flags, 8);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.domain = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.app = iqb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-988359047);
        int flag = TLObject.setFlag(this.flags, 2, this.attach_menu);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 8, this.from_request);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.domain);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.app.serializeToStream(outputSerializedData);
        }
    }
}
