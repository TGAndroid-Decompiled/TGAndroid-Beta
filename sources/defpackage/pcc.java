package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class pcc extends x9c {
    public final byte a;

    public pcc(byte b) {
        this.a = b;
    }

    @Override
    public final String getName() {
        switch (this.a) {
            case 0:
                return "updateLoginToken";
            case 1:
                return "updateMasks";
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
            case 1:
                outputSerializedData.writeInt32(-1809079651);
                return;
            default:
                outputSerializedData.writeInt32(-1408818108);
                return;
        }
    }
}
