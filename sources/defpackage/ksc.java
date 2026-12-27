package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ksc extends TLMethod {
    public long hash;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.EmojiList.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "account.getDefaultProfilePhotoEmojis";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-495647960);
        outputSerializedData.writeInt64(this.hash);
    }
}
