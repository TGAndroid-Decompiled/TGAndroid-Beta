package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class pfe extends TLMethod {
    public w7c bot;
    public boolean enabled;
    private int flags;
    public boolean write_allowed;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLEnumObject.TLdeserialize(inputSerializedData, i, z, new ctd((byte) 14));
    }

    @Override
    public final String getName() {
        return "messages.toggleBotInAttachMenu";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1777704297);
        int flag = TLObject.setFlag(this.flags, 1, this.write_allowed);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.bot.serializeToStream(outputSerializedData);
        outputSerializedData.writeBool(this.enabled);
    }
}
