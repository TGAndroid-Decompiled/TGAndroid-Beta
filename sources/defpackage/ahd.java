package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
public final class ahd extends ngd {
    private int flags;

    @Override
    public final String getName() {
        return "auth.sentCode";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        this.flags = inputSerializedData.readInt32(z);
        int readInt32 = inputSerializedData.readInt32(z);
        igd igdVar = null;
        switch (readInt32) {
            case -2113903484:
                tLObject = new TLObject();
                break;
            case -1542017919:
                tLObject = new TLObject();
                break;
            case -1521934870:
                tLObject = new TLObject();
                break;
            case -1425815847:
                tLObject = new TLObject();
                break;
            case -1284008785:
                tLObject = new TLObject();
                break;
            case -1073693790:
                tLObject = new TLObject();
                break;
            case -648651719:
                tLObject = new TLObject();
                break;
            case -196020837:
                tLObject = new TLObject();
                break;
            case 10475318:
                tLObject = new TLObject();
                break;
            case 1035688326:
                tLObject = new TLObject();
                break;
            case 1398007207:
                tLObject = new TLObject();
                break;
            default:
                tLObject = null;
                break;
        }
        this.type = (ogd) TLObject.TLdeserialize("auth.SentCodeType", tLObject, inputSerializedData, readInt32, z);
        this.phone_code_hash = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            int readInt322 = inputSerializedData.readInt32(z);
            switch (readInt322) {
                case -702884114:
                    igdVar = igd.codeTypeMissedCall;
                    break;
                case 116234636:
                    igdVar = igd.codeTypeFragmentSms;
                    break;
                case 577556219:
                    igdVar = igd.codeTypeFlashCall;
                    break;
                case 1923290508:
                    igdVar = igd.codeTypeSms;
                    break;
                case 1948046307:
                    igdVar = igd.codeTypeCall;
                    break;
            }
            if (igdVar == null) {
                TLParseException.doThrowOrLog(inputSerializedData, "auth.CodeType", readInt322, z);
            }
            this.next_type = igdVar;
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.timeout = inputSerializedData.readInt32(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1577067778);
        outputSerializedData.writeInt32(this.flags);
        this.type.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.phone_code_hash);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.next_type.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.timeout);
        }
    }
}
