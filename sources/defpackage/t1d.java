package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class t1d extends TLObject {
    public static final int a = 0;
    public byte[] body;
    public int expires;
    private int flags;
    public int msg_id;
    public long session_id;
    public String topic;
    public String trace_id;

    @Override
    public final String getName() {
        return "tonConnectRequest";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.session_id = inputSerializedData.readInt64(z);
        this.msg_id = inputSerializedData.readInt32(z);
        this.body = inputSerializedData.readByteArray(z);
        this.expires = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.topic = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.trace_id = inputSerializedData.readString(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-1587575533);
        int i = this.flags;
        boolean z2 = false;
        if (this.topic != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        if (this.trace_id != null) {
            z2 = true;
        }
        int flag2 = TLObject.setFlag(flag, 2, z2);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeInt64(this.session_id);
        outputSerializedData.writeInt32(this.msg_id);
        outputSerializedData.writeByteArray(this.body);
        outputSerializedData.writeInt32(this.expires);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.topic);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.trace_id);
        }
    }
}
