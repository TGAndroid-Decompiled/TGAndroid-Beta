package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_keyboard;
public final class kac extends TLObject {
    public static final int a = 0;
    public ArrayList<TL_keyboard.KeyboardButton> buttons;

    @Override
    public final String getName() {
        return "keyboardButtonRow";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.buttons = Vector.deserialize(inputSerializedData, new dpb((byte) 16), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2002815875);
        Vector.serialize(outputSerializedData, this.buttons);
    }
}
