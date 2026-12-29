package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class thd extends shd {
    private int flags;

    @Override
    public final String getName() {
        return "payments.paymentForm";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.can_save_credentials = TLObject.hasFlag(readInt32, 4);
        this.password_missing = TLObject.hasFlag(this.flags, 8);
        this.form_id = inputSerializedData.readInt64(z);
        this.bot_id = inputSerializedData.readInt64(z);
        this.title = inputSerializedData.readString(z);
        this.description = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 32)) {
            this.photo = z4d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.invoice = lcc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.provider_id = inputSerializedData.readInt64(z);
        this.url = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.native_provider = inputSerializedData.readString(z);
            this.native_params = d0c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.additional_methods = Vector.deserialize(inputSerializedData, new bgd((byte) 11), z);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            this.saved_info = skc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.saved_credentials = Vector.deserialize(inputSerializedData, new bgd((byte) 12), z);
        }
        this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1610250415);
        int flag = TLObject.setFlag(this.flags, 4, this.can_save_credentials);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 8, this.password_missing);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeInt64(this.form_id);
        outputSerializedData.writeInt64(this.bot_id);
        outputSerializedData.writeString(this.title);
        outputSerializedData.writeString(this.description);
        if (TLObject.hasFlag(this.flags, 32)) {
            this.photo.serializeToStream(outputSerializedData);
        }
        this.invoice.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.provider_id);
        outputSerializedData.writeString(this.url);
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeString(this.native_provider);
            this.native_params.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            Vector.serialize(outputSerializedData, this.additional_methods);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            this.saved_info.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serialize(outputSerializedData, this.saved_credentials);
        }
        Vector.serialize(outputSerializedData, this.users);
    }
}
