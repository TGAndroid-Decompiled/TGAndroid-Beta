package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_keyboard;
public final class g9c extends TLObject {
    public static final int a = 0;
    public ArrayList<TL_keyboard.KeyboardButton> buttons;

    @Override
    public final String getName() {
        return "keyboardButtonRow";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.buttons = Vector.deserialize(inputSerializedData, new nkb((byte) 23), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2002815875);
        Vector.serialize(outputSerializedData, this.buttons);
    }
}
