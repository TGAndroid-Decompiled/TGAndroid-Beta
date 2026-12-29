package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class lsd extends TLMethod {
    public sbc bot;
    public byte[] data;
    public n5d query_type;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-1783156701 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (hdd) TLObject.TLdeserialize("messages.botWidgetQueryAnswer", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "bots.getProfileWidgetQueryAnswer";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2055962508);
        this.bot.serializeToStream(outputSerializedData);
        this.query_type.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.data);
    }
}
