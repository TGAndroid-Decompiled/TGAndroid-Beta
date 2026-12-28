package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class uzb extends tzb {
    public static final int constructor = -73705384;

    @Override
    public String getName() {
        return "ephemeralMessage";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.out = TLObject.hasFlag(readInt32, 1);
        this.welcome = TLObject.hasFlag(this.flags, 32);
        this.invert_media = TLObject.hasFlag(this.flags, 128);
        this.noforwards = TLObject.hasFlag(this.flags, 4096);
        this.transcribed = TLObject.hasFlag(this.flags, 8192);
        this.id = inputSerializedData.readInt32(z);
        this.from_id = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 512)) {
            this.peer_id = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.receiver_id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.top_msg_id = inputSerializedData.readInt32(z);
        }
        this.date = inputSerializedData.readInt32(z);
        this.message = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 16384)) {
            this.transcription_timestamps = Vector.deserialize(inputSerializedData, new wbe((byte) 17), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.entities = Vector.deserialize(inputSerializedData, new j57((byte) 28), z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.media = TLRPC.MessageMedia.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.reply_markup = TLRPC.ReplyMarkup.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.reply_to = TLRPC.MessageReplyHeader.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.rich_message = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.chat_instance = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            this.anchor_msg_id = inputSerializedData.readInt32(z);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        outputSerializedData.writeInt32(-73705384);
        boolean z7 = true;
        int flag = TLObject.setFlag(this.flags, 1, this.out);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 32, this.welcome);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 128, this.invert_media);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 4096, this.noforwards);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 8192, this.transcribed);
        this.flags = flag5;
        if (this.peer_id != null) {
            z = true;
        } else {
            z = false;
        }
        int flag6 = TLObject.setFlag(flag5, 512, z);
        this.flags = flag6;
        if (this.transcription_timestamps != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        int flag7 = TLObject.setFlag(flag6, 16384, z2);
        this.flags = flag7;
        if (this.entities != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        int flag8 = TLObject.setFlag(flag7, 4, z3);
        this.flags = flag8;
        if (this.media != null) {
            z4 = true;
        } else {
            z4 = false;
        }
        int flag9 = TLObject.setFlag(flag8, 8, z4);
        this.flags = flag9;
        if (this.reply_markup != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        int flag10 = TLObject.setFlag(flag9, 16, z5);
        this.flags = flag10;
        if (this.reply_to != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        int flag11 = TLObject.setFlag(flag10, 64, z6);
        this.flags = flag11;
        if (this.rich_message == null) {
            z7 = false;
        }
        int flag12 = TLObject.setFlag(flag11, 256, z7);
        this.flags = flag12;
        outputSerializedData.writeInt32(flag12);
        outputSerializedData.writeInt32(this.id);
        this.from_id.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 512)) {
            this.peer_id.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt64(this.receiver_id);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.top_msg_id);
        }
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeString(this.message);
        if (TLObject.hasFlag(this.flags, 16384)) {
            Vector.serialize(outputSerializedData, this.transcription_timestamps);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            Vector.serialize(outputSerializedData, this.entities);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.media.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.reply_markup.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.reply_to.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.rich_message.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            outputSerializedData.writeInt64(this.chat_instance);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            outputSerializedData.writeInt32(this.anchor_msg_id);
        }
    }
}
