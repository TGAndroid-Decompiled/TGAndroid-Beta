package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lvc extends TLMethod {
    public TLRPC.InputFile file;
    public String file_name;
    private int flags;
    public String mime_type;
    public TLRPC.InputFile thumb;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Document.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "account.uploadTheme";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(473805619);
        int i = this.flags;
        if (this.thumb != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.file.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.thumb.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeString(this.file_name);
        outputSerializedData.writeString(this.mime_type);
    }
}
