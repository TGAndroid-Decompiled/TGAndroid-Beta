package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.json.TLJsonBuilder;
import org.telegram.tgnet.json.TLJsonParser;
public final class qec extends fec {
    public String old_text;

    @Override
    public final void deserializeFromJson(TLJsonParser tLJsonParser) {
        this.offset = tLJsonParser.readInt32("offset", 0);
        this.length = tLJsonParser.readInt32("length", 0);
        this.old_text = tLJsonParser.readString("old_text", "");
    }

    @Override
    public final String getName() {
        return "messageEntityDiffReplace";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.offset = inputSerializedData.readInt32(z);
        this.length = inputSerializedData.readInt32(z);
        this.old_text = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToJson(TLJsonBuilder tLJsonBuilder) {
        tLJsonBuilder.writeString("_", "messageEntityDiffReplace");
        tLJsonBuilder.writeInt32("offset", this.offset);
        tLJsonBuilder.writeInt32("length", this.length);
        tLJsonBuilder.writeString("old_text", this.old_text);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-960371289);
        outputSerializedData.writeInt32(this.offset);
        outputSerializedData.writeInt32(this.length);
        outputSerializedData.writeString(this.old_text);
    }
}
