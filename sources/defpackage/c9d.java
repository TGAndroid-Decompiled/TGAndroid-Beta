package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class c9d extends TLObject {
    public ArrayList<String> lang_codes;
    public ArrayList<utb> media;

    @Override
    public final String getName() {
        return "bots.previewInfo";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.media = Vector.deserialize(inputSerializedData, new wxc((byte) 24), z);
        this.lang_codes = Vector.deserializeString(inputSerializedData, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(212278628);
        Vector.serialize(outputSerializedData, this.media);
        Vector.serializeString(outputSerializedData, this.lang_codes);
    }
}
