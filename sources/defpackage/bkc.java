package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public class bkc extends wjc {
    public urc author;
    public int published_date;

    @Override
    public final String getName() {
        return "pageBlockAuthorDate";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.author = urc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.published_date = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1162877472);
        this.author.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.published_date);
    }
}
