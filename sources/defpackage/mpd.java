package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class mpd extends kpd {
    @Override
    public final String getName() {
        return "messages.stickersNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-244016606);
    }
}
