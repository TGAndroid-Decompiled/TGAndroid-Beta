package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class d5d extends b5d {
    @Override
    public final String getName() {
        return "agent.providersNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1140283053);
    }
}
