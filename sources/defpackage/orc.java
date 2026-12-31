package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class orc extends nrc {
    @Override
    public final String getName() {
        return "requirementToContactEmpty";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(84580409);
    }
}
