package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class n7c extends c7c {
    private int flags;
    public TLRPC.TL_textWithEntities message;
    public boolean show_name;
    public String slug;
    public g8c to_id;
    public boolean ton;

    @Override
    public final String getName() {
        return "inputInvoiceStarGiftResale";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.ton = TLObject.hasFlag(readInt32, 1);
        this.show_name = TLObject.hasFlag(this.flags, 4);
        this.slug = inputSerializedData.readString(z);
        this.to_id = g8c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.message = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-374290856);
        boolean z = true;
        int flag = TLObject.setFlag(this.flags, 1, this.ton);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.show_name);
        this.flags = flag2;
        if (this.message == null) {
            z = false;
        }
        int flag3 = TLObject.setFlag(flag2, 2, z);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        outputSerializedData.writeString(this.slug);
        this.to_id.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.message.serializeToStream(outputSerializedData);
        }
    }
}
