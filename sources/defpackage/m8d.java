package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class m8d extends k8d {
    @Override
    public final String getName() {
        return "help.appConfigNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2094949405);
    }
}
