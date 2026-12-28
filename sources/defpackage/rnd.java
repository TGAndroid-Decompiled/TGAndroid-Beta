package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class rnd extends TLMethod {
    public p3c file;
    private int flags;
    public boolean for_chat;
    public String mime_type;
    public t1d settings;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return s1d.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "account.uploadWallPaper";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-476410109);
        int flag = TLObject.setFlag(this.flags, 1, this.for_chat);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.file.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.mime_type);
        this.settings.serializeToStream(outputSerializedData);
    }
}
