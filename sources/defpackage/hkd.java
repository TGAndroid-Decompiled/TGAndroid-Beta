package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public class hkd extends gkd {
    public static final int constructor = 1395946908;

    @Override
    public String getName() {
        return "help.premiumPromo";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.status_text = inputSerializedData.readString(z);
        this.status_entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
        this.video_sections = Vector.deserializeString(inputSerializedData, z);
        this.videos = Vector.deserialize(inputSerializedData, new une((byte) 9), z);
        this.period_options = Vector.deserialize(inputSerializedData, new mid((byte) 7), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1395946908);
        outputSerializedData.writeString(this.status_text);
        Vector.serialize(outputSerializedData, this.status_entities);
        Vector.serializeString(outputSerializedData, this.video_sections);
        Vector.serialize(outputSerializedData, this.videos);
        Vector.serialize(outputSerializedData, this.period_options);
        Vector.serialize(outputSerializedData, this.users);
    }
}
