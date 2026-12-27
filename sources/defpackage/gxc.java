package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gxc extends TLMethod {
    public TLRPC.InputUser bot;
    public String lang_code;
    public TLRPC.InputMedia media;
    public TLRPC.InputMedia new_media;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return q1c.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "bots.editPreviewMedia";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2061148049);
        this.bot.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.lang_code);
        this.media.serializeToStream(outputSerializedData);
        this.new_media.serializeToStream(outputSerializedData);
    }
}
