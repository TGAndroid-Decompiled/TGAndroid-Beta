package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class n7d extends a2d {
    public ArrayList<gfc> extended_media;
    public bnc peer;
    public int story_id;

    @Override
    public final String getName() {
        return "updateStoryExtendedMedia";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.story_id = inputSerializedData.readInt32(z);
        this.extended_media = Vector.deserialize(inputSerializedData, new nkb((byte) 27), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1237315438);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.story_id);
        Vector.serialize(outputSerializedData, this.extended_media);
    }
}
