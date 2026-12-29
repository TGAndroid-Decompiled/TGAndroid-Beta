package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class i0c extends TLObject {
    public static final int a = 0;
    public String description;
    public h0c filter;

    @Override
    public final String getName() {
        return "dialogFilterSuggested";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.filter = h0c.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.description = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2004110666);
        this.filter.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.description);
    }
}
