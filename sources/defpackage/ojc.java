package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class ojc extends mjc {
    @Override
    public final String getName() {
        return "notifyChats";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1073230141);
    }
}
