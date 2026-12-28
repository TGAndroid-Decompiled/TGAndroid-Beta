package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class d3d extends b3d {
    @Override
    public final String getName() {
        return "account.chatThemesNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-535699004);
    }
}
