package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class jxd extends TLMethod {
    public ArrayList<f6c> posts;
    public String to_lang;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        chd chdVar;
        if (870003448 != i) {
            chdVar = null;
        } else {
            chdVar = new chd();
        }
        return (chd) TLObject.TLdeserialize("messages.translateResult", chdVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "feed.translatePosts";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-422086306);
        Vector.serialize(outputSerializedData, this.posts);
        outputSerializedData.writeString(this.to_lang);
    }
}
