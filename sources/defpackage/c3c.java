package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class c3c extends v2c {
    public String description;
    public v2c extend_media;
    public p8c invoice;
    public byte[] payload;
    public l8c photo;
    public nub provider_data;
    public String start_param;

    @Override
    public final String getName() {
        return "inputMediaInvoice";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        this.flags = inputSerializedData.readInt32(z);
        this.title = inputSerializedData.readString(z);
        this.description = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            int readInt32 = inputSerializedData.readInt32(z);
            if (-1678949555 != readInt32) {
                tLObject = null;
            } else {
                ?? tLObject2 = new TLObject();
                tLObject2.attributes = new ArrayList<>();
                tLObject = tLObject2;
            }
            this.photo = (l8c) TLObject.TLdeserialize("inputWebDocument", tLObject, inputSerializedData, readInt32, z);
        }
        this.invoice = p8c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.payload = inputSerializedData.readByteArray(z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.provider = inputSerializedData.readString(z);
        }
        this.provider_data = nub.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.start_param = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.extend_media = v2c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1080028941);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeString(this.title);
        outputSerializedData.writeString(this.description);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.photo.serializeToStream(outputSerializedData);
        }
        this.invoice.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.payload);
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.provider);
        }
        this.provider_data.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.start_param);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.extend_media.serializeToStream(outputSerializedData);
        }
    }
}
