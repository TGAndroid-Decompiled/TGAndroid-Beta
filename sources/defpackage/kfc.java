package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public class kfc extends jfc {
    public static final int constructor = 1313731771;

    @Override
    public String getName() {
        return "messageFwdHeader";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.imported = TLObject.hasFlag(readInt32, 128);
        this.saved_out = TLObject.hasFlag(this.flags, 2048);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.from_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.from_name = inputSerializedData.readString(z);
        }
        this.date = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.channel_post = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.post_author = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.saved_from_peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.saved_from_msg_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.saved_from_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.saved_from_name = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.saved_date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.psa_type = inputSerializedData.readString(z);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1313731771);
        int flag = TLObject.setFlag(this.flags, 128, this.imported);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2048, this.saved_out);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.from_id.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            outputSerializedData.writeString(this.from_name);
        }
        outputSerializedData.writeInt32(this.date);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.channel_post);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.post_author);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.saved_from_peer.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.saved_from_msg_id);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.saved_from_id.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            outputSerializedData.writeString(this.saved_from_name);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            outputSerializedData.writeInt32(this.saved_date);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            outputSerializedData.writeString(this.psa_type);
        }
    }
}
