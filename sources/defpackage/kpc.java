package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class kpc extends ipc {
    @Override
    public final String getName() {
        return "secureFileEmpty";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1679398724);
    }
}
