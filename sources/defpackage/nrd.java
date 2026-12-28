package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class nrd extends TLMethod {
    public h2c channel;
    public x7c stickerset;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLEnumObject.TLdeserialize(inputSerializedData, i, z, new dhd((byte) 14));
    }

    @Override
    public final String getName() {
        return "channels.setEmojiStickers";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1020866743);
        this.channel.serializeToStream(outputSerializedData);
        this.stickerset.serializeToStream(outputSerializedData);
    }
}
