package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class ppc extends mpc {
    @Override
    public final String getName() {
        return "securePasswordKdfAlgoUnknown";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(4883767);
    }
}
