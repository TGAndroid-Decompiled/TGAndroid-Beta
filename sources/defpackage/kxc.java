package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kxc extends TLMethod {
    public TLRPC.InputUser bot;
    public String lang_code;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (212278628 != i) {
            tLObject = null;
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.media = new ArrayList<>();
            tLObject2.lang_codes = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (mic) TLObject.TLdeserialize("bots.previewInfo", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "bots.getPreviewInfo";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1111143341);
        this.bot.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.lang_code);
    }
}
