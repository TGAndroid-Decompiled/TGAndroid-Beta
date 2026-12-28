package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class fzb extends ezb {
    public ArrayList<String> emoticons;
    public String keyword;

    @Override
    public final String getName() {
        return "emojiKeyword";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.keyword = inputSerializedData.readString(z);
        this.emoticons = Vector.deserializeString(inputSerializedData, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-709641735);
        outputSerializedData.writeString(this.keyword);
        Vector.serializeString(outputSerializedData, this.emoticons);
    }
}
