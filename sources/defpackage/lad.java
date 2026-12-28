package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public class lad extends kad {
    public static final int constructor = -534646026;

    @Override
    public String getName() {
        return "messages.botResults";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.gallery = TLObject.hasFlag(readInt32, 1);
        this.query_id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.next_offset = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.switch_pm = n1c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            int readInt322 = inputSerializedData.readInt32(z);
            if (-1250781739 != readInt322) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
            this.switch_webview = (o1c) TLObject.TLdeserialize("inlineBotWebView", tLObject, inputSerializedData, readInt322, z);
        }
        this.results = Vector.deserialize(inputSerializedData, new wbe((byte) 22), z);
        this.cache_time = inputSerializedData.readInt32(z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-534646026);
        int flag = TLObject.setFlag(this.flags, 1, this.gallery);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.query_id);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.next_offset);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.switch_pm.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.switch_webview.serializeToStream(outputSerializedData);
        }
        Vector.serialize(outputSerializedData, this.results);
        outputSerializedData.writeInt32(this.cache_time);
        Vector.serialize(outputSerializedData, this.users);
    }
}
