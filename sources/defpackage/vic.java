package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class vic extends TLObject {
    public TLRPC.TL_textWithEntities description;
    public String suggestion;
    public TLRPC.TL_textWithEntities title;
    public String url;

    @Override
    public final String getName() {
        return "pendingSuggestion";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.suggestion = inputSerializedData.readString(z);
        this.title = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.description = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.url = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-404214254);
        outputSerializedData.writeString(this.suggestion);
        this.title.serializeToStream(outputSerializedData);
        this.description.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.url);
    }
}
