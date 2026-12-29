package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class bbd extends abd {
    @Override
    public final String getName() {
        return "fragment.assignUsernameResultAssigned";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1352137268);
    }
}
