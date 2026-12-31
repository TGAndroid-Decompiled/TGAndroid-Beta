package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.json.TLJsonBuilder;
import org.telegram.tgnet.json.TLJsonParser;
public final class kec extends fec {
    @Override
    public final void deserializeFromJson(TLJsonParser tLJsonParser) {
        this.offset = tLJsonParser.readInt32("offset", 0);
        this.length = tLJsonParser.readInt32("length", 0);
    }

    @Override
    public final String getName() {
        return "messageEntityBotCommand";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.offset = inputSerializedData.readInt32(z);
        this.length = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToJson(TLJsonBuilder tLJsonBuilder) {
        tLJsonBuilder.writeString("_", "messageEntityBotCommand");
        tLJsonBuilder.writeInt32("offset", this.offset);
        tLJsonBuilder.writeInt32("length", this.length);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1827637959);
        outputSerializedData.writeInt32(this.offset);
        outputSerializedData.writeInt32(this.length);
    }
}
