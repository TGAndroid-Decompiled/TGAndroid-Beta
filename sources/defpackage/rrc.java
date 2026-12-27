package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class rrc extends TLMethod {
    public TLRPC.InputDocument document;
    private int flags;
    public ArrayList<TLRPC.TL_inputThemeSettings> settings;
    public String slug;
    public String title;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Theme.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "account.createTheme";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(1697530880);
        int i = this.flags;
        boolean z2 = false;
        if (this.document != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 4, z);
        this.flags = flag;
        if (this.settings != null) {
            z2 = true;
        }
        int flag2 = TLObject.setFlag(flag, 8, z2);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeString(this.slug);
        outputSerializedData.writeString(this.title);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.document.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            Vector.serialize(outputSerializedData, this.settings);
        }
    }
}
