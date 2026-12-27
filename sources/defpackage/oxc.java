package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
public final class oxc extends TLMethod {
    public TLRPC.InputUser bot;
    public String webapp_req_id;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_keyboard.KeyboardButton.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "bots.getRequestedWebViewButton";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1088047117);
        this.bot.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.webapp_req_id);
    }
}
