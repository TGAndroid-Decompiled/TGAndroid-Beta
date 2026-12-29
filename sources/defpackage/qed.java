package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class qed extends oed {
    @Override
    public final String getName() {
        return "messages.favedStickersNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1634752813);
    }
}
