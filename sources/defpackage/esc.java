package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_account;
public final class esc extends TLMethod {
    public long hash;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.EmojiStatuses.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "account.getChannelDefaultEmojiStatuses";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1999087573);
        outputSerializedData.writeInt64(this.hash);
    }
}
