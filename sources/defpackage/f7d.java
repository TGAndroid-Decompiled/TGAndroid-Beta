package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
public final class f7d extends TLObject {
    public static final int a = 0;
    public boolean bound;
    public int flags;
    public long last_seq;
    public boolean limited;
    public int next_check;
    public boolean primary;
    public rrc prompt;
    public boolean required;
    public boolean restricted;
    public int until_date;
    public boolean weak;

    @Override
    public final String getName() {
        return "account.simBindState";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        rrc rrcVar;
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.bound = TLObject.hasFlag(readInt32, 1);
        this.primary = TLObject.hasFlag(this.flags, 2);
        this.weak = TLObject.hasFlag(this.flags, 4);
        this.required = TLObject.hasFlag(this.flags, 16);
        this.restricted = TLObject.hasFlag(this.flags, 32);
        this.limited = TLObject.hasFlag(this.flags, 64);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.until_date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            int readInt322 = inputSerializedData.readInt32(z);
            if (readInt322 != -583290743) {
                if (readInt322 != 585150448) {
                    if (readInt322 != 1815256967) {
                        rrcVar = null;
                    } else {
                        rrcVar = rrc.simBindPromptBind;
                    }
                } else {
                    rrcVar = rrc.simBindPromptPermission;
                }
            } else {
                rrcVar = rrc.simBindPromptWarning;
            }
            if (rrcVar == null) {
                TLParseException.doThrowOrLog(inputSerializedData, "SimBindPrompt", readInt322, z);
            }
            this.prompt = rrcVar;
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.next_check = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.last_seq = inputSerializedData.readInt64(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(102119109);
        boolean z = true;
        int flag = TLObject.setFlag(this.flags, 1, this.bound);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.primary);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.weak);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 16, this.required);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 32, this.restricted);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 64, this.limited);
        this.flags = flag6;
        if (this.prompt == null) {
            z = false;
        }
        int flag7 = TLObject.setFlag(flag6, 128, z);
        this.flags = flag7;
        outputSerializedData.writeInt32(flag7);
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt32(this.until_date);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            this.prompt.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            outputSerializedData.writeInt32(this.next_check);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            outputSerializedData.writeInt64(this.last_seq);
        }
    }
}
