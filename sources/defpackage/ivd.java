package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class ivd extends TLMethod {
    public String lang_code;
    public String lang_pack;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-288727837 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (oac) TLObject.TLdeserialize("langPackLanguage", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "langpack.getLanguage";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1784243458);
        outputSerializedData.writeString(this.lang_pack);
        outputSerializedData.writeString(this.lang_code);
    }
}
