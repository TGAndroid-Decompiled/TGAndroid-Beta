package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.json.TLJsonBuilder;
import org.telegram.tgnet.json.TLJsonParser;
public final class gec extends fec {
    public w7c user_id;

    @Override
    public final void deserializeFromJson(TLJsonParser tLJsonParser) {
        throw new UnsupportedOperationException("inputMessageEntityMentionName has no JSON");
    }

    @Override
    public final String getName() {
        return "inputMessageEntityMentionName";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.offset = inputSerializedData.readInt32(z);
        this.length = inputSerializedData.readInt32(z);
        this.user_id = w7c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToJson(TLJsonBuilder tLJsonBuilder) {
        throw new UnsupportedOperationException("inputMessageEntityMentionName has no JSON");
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(546203849);
        outputSerializedData.writeInt32(this.offset);
        outputSerializedData.writeInt32(this.length);
        this.user_id.serializeToStream(outputSerializedData);
    }
}
