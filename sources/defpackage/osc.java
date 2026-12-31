package defpackage;

import android.graphics.Bitmap;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class osc extends urc {
    public Bitmap bitmap;
    public int depth;
    public int h;
    public String source;
    public boolean tried;
    public int w;

    @Override
    public final String getName() {
        return "textMath";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.source = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1657885545);
        outputSerializedData.writeString(this.source);
    }
}
