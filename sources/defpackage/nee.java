package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class nee extends TLMethod {
    public boolean exclude_featured;
    private int flags;
    public long hash;
    public String q;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return cnd.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.searchEmojiStickerSets";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1833678516);
        int flag = TLObject.setFlag(this.flags, 1, this.exclude_featured);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.q);
        outputSerializedData.writeInt64(this.hash);
    }
}
