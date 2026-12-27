package defpackage;

import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
public enum hic implements TLEnum {
    codeTypeCall(1948046307),
    codeTypeFlashCall(577556219),
    codeTypeFragmentSms(116234636),
    codeTypeMissedCall(-702884114),
    codeTypeSms(1923290508);
    
    private final int constructor;

    hic(int i) {
        this.constructor = i;
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
