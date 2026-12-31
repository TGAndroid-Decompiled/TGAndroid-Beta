package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class eme extends TLMethod {
    public int album_id;
    public int limit;
    public int offset;
    public h4c peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return itd.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "stories.getAlbumStories";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1400869535);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.album_id);
        outputSerializedData.writeInt32(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }
}
