package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class eod extends TLMethod {
    public nsb base_theme;
    public boolean dark;
    private int flags;
    public String format;
    public nbc theme;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLEnumObject.TLdeserialize(inputSerializedData, i, z, new akd((byte) 13));
    }

    @Override
    public final String getName() {
        return "account.installTheme";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        boolean z2;
        outputSerializedData.writeInt32(-953697477);
        boolean z3 = true;
        int flag = TLObject.setFlag(this.flags, 1, this.dark);
        this.flags = flag;
        if (this.theme != null) {
            z = true;
        } else {
            z = false;
        }
        int flag2 = TLObject.setFlag(flag, 2, z);
        this.flags = flag2;
        if (this.format != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        int flag3 = TLObject.setFlag(flag2, 4, z2);
        this.flags = flag3;
        if (this.base_theme == null) {
            z3 = false;
        }
        int flag4 = TLObject.setFlag(flag3, 8, z3);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.theme.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.format);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.base_theme.serializeToStream(outputSerializedData);
        }
    }
}
