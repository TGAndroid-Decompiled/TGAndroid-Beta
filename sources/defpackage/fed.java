package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class fed extends ded {
    @Override
    public final String getName() {
        return "messages.stickersNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-244016606);
    }
}
