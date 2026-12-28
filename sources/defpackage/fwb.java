package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class fwb extends dwb {
    public static final int constructor = 1553807106;
    public orb bot_verification;
    public boolean broadcast;
    public int flags;
    public boolean isPublic;

    @Override
    public String getName() {
        return "chatInvite";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.channel = TLObject.hasFlag(readInt32, 1);
        this.broadcast = TLObject.hasFlag(this.flags, 2);
        this.isPublic = TLObject.hasFlag(this.flags, 4);
        this.megagroup = TLObject.hasFlag(this.flags, 8);
        this.request_needed = TLObject.hasFlag(this.flags, 64);
        this.verified = TLObject.hasFlag(this.flags, 128);
        this.scam = TLObject.hasFlag(this.flags, 256);
        this.fake = TLObject.hasFlag(this.flags, 512);
        this.can_refulfill_subscription = TLObject.hasFlag(this.flags, 2048);
        this.title = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 32)) {
            this.about = inputSerializedData.readString(z);
        }
        this.photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.participants_count = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.participants = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
        }
        this.color = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.subscription_pricing = rqc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 4096)) {
            this.subscription_form_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 8192)) {
            this.bot_verification = orb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1553807106);
        boolean z = true;
        int flag = TLObject.setFlag(this.flags, 1, this.channel);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.broadcast);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.isPublic);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.megagroup);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 64, this.request_needed);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 128, this.verified);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 256, this.scam);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 512, this.fake);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, 2048, this.can_refulfill_subscription);
        this.flags = flag9;
        if (this.about == null) {
            z = false;
        }
        int flag10 = TLObject.setFlag(flag9, 32, z);
        this.flags = flag10;
        outputSerializedData.writeInt32(flag10);
        outputSerializedData.writeString(this.title);
        if (TLObject.hasFlag(this.flags, 32)) {
            outputSerializedData.writeString(this.about);
        }
        this.photo.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.participants_count);
        if (TLObject.hasFlag(this.flags, 16)) {
            Vector.serialize(outputSerializedData, this.participants);
        }
        outputSerializedData.writeInt32(this.color);
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.subscription_pricing.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4096)) {
            outputSerializedData.writeInt64(this.subscription_form_id);
        }
        if (TLObject.hasFlag(this.flags, 8192)) {
            this.bot_verification.serializeToStream(outputSerializedData);
        }
    }
}
