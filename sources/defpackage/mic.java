package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public class mic extends lic {
    public static final int constructor = 1269016922;

    @Override
    public String getName() {
        return "messageReactor";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.top = TLObject.hasFlag(readInt32, 1);
        this.my = TLObject.hasFlag(this.flags, 2);
        this.anonymous = TLObject.hasFlag(this.flags, 4);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.peer_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.count = inputSerializedData.readInt32(z);
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1269016922);
        int flag = TLObject.setFlag(this.flags, 1, this.top);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.my);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.anonymous);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.peer_id.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt32(this.count);
    }
}
