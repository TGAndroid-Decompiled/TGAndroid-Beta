package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class e9d extends d9d {
    public ArrayList<Integer> bg_colors;
    public ArrayList<Integer> palette_colors;
    public ArrayList<Integer> story_colors;

    @Override
    public final String getName() {
        return "help.peerColorProfileSet";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.palette_colors = Vector.deserializeInt(inputSerializedData, z);
        this.bg_colors = Vector.deserializeInt(inputSerializedData, z);
        this.story_colors = Vector.deserializeInt(inputSerializedData, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1987928555);
        Vector.serializeInt(outputSerializedData, this.palette_colors);
        Vector.serializeInt(outputSerializedData, this.bg_colors);
        Vector.serializeInt(outputSerializedData, this.story_colors);
    }
}
