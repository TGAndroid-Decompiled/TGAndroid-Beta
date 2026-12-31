package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class nlc extends wjc {
    public ArrayList<jmc> articles;
    public urc title;

    @Override
    public final String getName() {
        return "pageBlockRelatedArticles";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.title = urc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.articles = Vector.deserialize(inputSerializedData, new zgc((byte) 4), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(370236054);
        this.title.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.articles);
    }
}
