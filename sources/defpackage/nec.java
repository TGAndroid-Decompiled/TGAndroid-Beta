package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.json.TLJsonBuilder;
import org.telegram.tgnet.json.TLJsonParser;
public class nec extends fec {
    public TLRPC.Document document;
    public long document_id;

    @Override
    public final void deserializeFromJson(TLJsonParser tLJsonParser) {
        this.offset = tLJsonParser.readInt32("offset", 0);
        this.length = tLJsonParser.readInt32("length", 0);
        this.document_id = tLJsonParser.readInt64("document_id", 0L);
    }

    @Override
    public final String getName() {
        return "messageEntityCustomEmoji";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.offset = inputSerializedData.readInt32(z);
        this.length = inputSerializedData.readInt32(z);
        this.document_id = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToJson(TLJsonBuilder tLJsonBuilder) {
        tLJsonBuilder.writeString("_", "messageEntityCustomEmoji");
        tLJsonBuilder.writeInt32("offset", this.offset);
        tLJsonBuilder.writeInt32("length", this.length);
        tLJsonBuilder.writeInt64("document_id", this.document_id);
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-925956616);
        outputSerializedData.writeInt32(this.offset);
        outputSerializedData.writeInt32(this.length);
        outputSerializedData.writeInt64(this.document_id);
    }
}
