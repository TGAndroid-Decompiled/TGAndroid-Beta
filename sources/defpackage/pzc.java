package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class pzc extends TLObject {
    public static final int a = 0;
    public long document_id;
    public ArrayList<String> keyword;

    @Override
    public final String getName() {
        return "stickerKeyword";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.document_id = inputSerializedData.readInt64(z);
        this.keyword = Vector.deserializeString(inputSerializedData, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-50416996);
        outputSerializedData.writeInt64(this.document_id);
        Vector.serializeString(outputSerializedData, this.keyword);
    }
}
