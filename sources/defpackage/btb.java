package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class btb extends zsb {
    @Override
    public final String getName() {
        return "chatReactionsNone";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-352570692);
    }
}
