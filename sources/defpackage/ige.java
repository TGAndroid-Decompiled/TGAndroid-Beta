package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class ige extends TLMethod {
    public String file_name;
    public long import_id;
    public v2c media;
    public h4c peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return mfc.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.uploadImportedMedia";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(713433234);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.import_id);
        outputSerializedData.writeString(this.file_name);
        this.media.serializeToStream(outputSerializedData);
    }
}
