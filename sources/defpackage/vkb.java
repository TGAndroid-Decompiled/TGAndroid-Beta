package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class vkb extends skb {
    @Override
    public final String getName() {
        return "attachMenuBotsNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-237467044);
    }
}
