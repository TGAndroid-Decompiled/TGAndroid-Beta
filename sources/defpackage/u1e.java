package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class u1e extends TLMethod {
    public w7c bot;
    public boolean enabled;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLEnumObject.TLdeserialize(inputSerializedData, i, z, new ctd((byte) 14));
    }

    @Override
    public final String getName() {
        return "bots.toggleUserEmojiStatusPermission";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(115237778);
        this.bot.serializeToStream(outputSerializedData);
        outputSerializedData.writeBool(this.enabled);
    }
}
