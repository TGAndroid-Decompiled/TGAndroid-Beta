package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class rvc extends zsc {
    public final byte a;

    @Override
    public final String getName() {
        switch (this.a) {
            case 0:
                return "updateLoginToken";
            default:
                return "updateStarGiftCraftFail";
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(1448076945);
                return;
            default:
                outputSerializedData.writeInt32(-1408818108);
                return;
        }
    }
}
