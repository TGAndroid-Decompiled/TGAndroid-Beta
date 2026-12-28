package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class i6c extends h6c {
    @Override
    public final String getName() {
        return "inputPrivacyValueAllowAll";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(407582158);
    }
}
