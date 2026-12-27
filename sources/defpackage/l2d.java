package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_feed;
public final class l2d extends TLMethod {
    public ArrayList<TL_feed.InputFeedPost> posts;
    public String to_lang;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_messages_translateResult.TLdeserialize(inputSerializedData, i, z);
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
