package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.Vector;
public final class jac extends TLObject {
    public static final int a = 0;
    public int active_subscription_count;
    public boolean ambiguous;
    public int check_date;
    public gac env;
    public int flags;
    public boolean fresh;
    public String ios_auth_status;
    public String ios_hint;
    public int matched_subscription_id;
    public boolean permission_prompted;
    public long seq;
    public ArrayList<iac> slots;
    public src status;
    public String trigger;

    @Override
    public final String getName() {
        return "inputSimStatus";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        src srcVar;
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.fresh = TLObject.hasFlag(readInt32, 1);
        this.ambiguous = TLObject.hasFlag(this.flags, 4);
        this.permission_prompted = TLObject.hasFlag(this.flags, 256);
        int readInt322 = inputSerializedData.readInt32(z);
        TLObject tLObject = null;
        switch (readInt322) {
            case -2102227530:
                srcVar = src.simMatchStatusSimMissing;
                break;
            case 49415304:
                srcVar = src.simMatchStatusNoNumberOnSim;
                break;
            case 199010177:
                srcVar = src.simMatchStatusNoPermission;
                break;
            case 924559884:
                srcVar = src.simMatchStatusUnsupported;
                break;
            case 1386872376:
                srcVar = src.simMatchStatusMatched;
                break;
            case 1682022436:
                srcVar = src.simMatchStatusNumberMismatch;
                break;
            default:
                srcVar = null;
                break;
        }
        if (srcVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "SimMatchStatus", readInt322, z);
        }
        this.status = srcVar;
        this.trigger = inputSerializedData.readString(z);
        this.seq = inputSerializedData.readInt64(z);
        this.check_date = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.matched_subscription_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.slots = Vector.deserialize(inputSerializedData, new xrb((byte) 12), z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.active_subscription_count = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            int readInt323 = inputSerializedData.readInt32(z);
            if (1799126836 == readInt323) {
                tLObject = new TLObject();
            }
            this.env = (gac) TLObject.TLdeserialize("inputSimEnvironment", tLObject, inputSerializedData, readInt323, z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.ios_auth_status = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            this.ios_hint = inputSerializedData.readString(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        boolean z2;
        boolean z3;
        outputSerializedData.writeInt32(-1093926184);
        boolean z4 = true;
        int flag = TLObject.setFlag(this.flags, 1, this.fresh);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.ambiguous);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 256, this.permission_prompted);
        this.flags = flag3;
        if (this.slots != null) {
            z = true;
        } else {
            z = false;
        }
        int flag4 = TLObject.setFlag(flag3, 8, z);
        this.flags = flag4;
        if (this.env != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        int flag5 = TLObject.setFlag(flag4, 32, z2);
        this.flags = flag5;
        if (this.ios_auth_status != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        int flag6 = TLObject.setFlag(flag5, 64, z3);
        this.flags = flag6;
        if (this.ios_hint == null) {
            z4 = false;
        }
        int flag7 = TLObject.setFlag(flag6, 128, z4);
        this.flags = flag7;
        outputSerializedData.writeInt32(flag7);
        this.status.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.trigger);
        outputSerializedData.writeInt64(this.seq);
        outputSerializedData.writeInt32(this.check_date);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.matched_subscription_id);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            Vector.serialize(outputSerializedData, this.slots);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeInt32(this.active_subscription_count);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.env.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            outputSerializedData.writeString(this.ios_auth_status);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            outputSerializedData.writeString(this.ios_hint);
        }
    }
}
