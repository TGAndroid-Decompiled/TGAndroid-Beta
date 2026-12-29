package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
public enum jqc implements TLEnum {
    secureValueTypeAddress(-874308058),
    secureValueTypeBankStatement(-1995211763),
    secureValueTypeDriverLicense(115615172),
    secureValueTypeEmail(-1908627474),
    secureValueTypeIdentityCard(-1596951477),
    secureValueTypeInternalPassport(-1717268701),
    secureValueTypePassport(1034709504),
    secureValueTypePassportRegistration(-1713143702),
    secureValueTypePersonalDetails(-1658158621),
    secureValueTypePhone(-1289704741),
    secureValueTypeRentalAgreement(-1954007928),
    secureValueTypeTemporaryRegistration(-368907213),
    secureValueTypeUtilityBill(-63531698);
    
    private final int constructor;

    jqc(int i) {
        this.constructor = i;
    }

    public static jqc a(InputSerializedData inputSerializedData, int i, boolean z) {
        jqc jqcVar;
        switch (i) {
            case -1995211763:
                jqcVar = secureValueTypeBankStatement;
                break;
            case -1954007928:
                jqcVar = secureValueTypeRentalAgreement;
                break;
            case -1908627474:
                jqcVar = secureValueTypeEmail;
                break;
            case -1717268701:
                jqcVar = secureValueTypeInternalPassport;
                break;
            case -1713143702:
                jqcVar = secureValueTypePassportRegistration;
                break;
            case -1658158621:
                jqcVar = secureValueTypePersonalDetails;
                break;
            case -1596951477:
                jqcVar = secureValueTypeIdentityCard;
                break;
            case -1289704741:
                jqcVar = secureValueTypePhone;
                break;
            case -874308058:
                jqcVar = secureValueTypeAddress;
                break;
            case -368907213:
                jqcVar = secureValueTypeTemporaryRegistration;
                break;
            case -63531698:
                jqcVar = secureValueTypeUtilityBill;
                break;
            case 115615172:
                jqcVar = secureValueTypeDriverLicense;
                break;
            case 1034709504:
                jqcVar = secureValueTypePassport;
                break;
            default:
                jqcVar = null;
                break;
        }
        if (jqcVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "SecureValueType", i, z);
        }
        return jqcVar;
    }

    @Override
    public final boolean is(TLObject tLObject) {
        return mob.d(this, tLObject);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
