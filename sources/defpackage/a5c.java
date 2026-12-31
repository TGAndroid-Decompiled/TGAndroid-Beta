package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class a5c extends z4c {
    @Override
    public final String getName() {
        return "inputPrivacyValueAllowAll";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(407582158);
    }
}
