package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
public enum suc implements TLEnum {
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

    suc(int i) {
        this.constructor = i;
    }

    public static suc a(InputSerializedData inputSerializedData, int i, boolean z) {
        suc sucVar;
        switch (i) {
            case -1995211763:
                sucVar = secureValueTypeBankStatement;
                break;
            case -1954007928:
                sucVar = secureValueTypeRentalAgreement;
                break;
            case -1908627474:
                sucVar = secureValueTypeEmail;
                break;
            case -1717268701:
                sucVar = secureValueTypeInternalPassport;
                break;
            case -1713143702:
                sucVar = secureValueTypePassportRegistration;
                break;
            case -1658158621:
                sucVar = secureValueTypePersonalDetails;
                break;
            case -1596951477:
                sucVar = secureValueTypeIdentityCard;
                break;
            case -1289704741:
                sucVar = secureValueTypePhone;
                break;
            case -874308058:
                sucVar = secureValueTypeAddress;
                break;
            case -368907213:
                sucVar = secureValueTypeTemporaryRegistration;
                break;
            case -63531698:
                sucVar = secureValueTypeUtilityBill;
                break;
            case 115615172:
                sucVar = secureValueTypeDriverLicense;
                break;
            case 1034709504:
                sucVar = secureValueTypePassport;
                break;
            default:
                sucVar = null;
                break;
        }
        if (sucVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "SecureValueType", i, z);
        }
        return sucVar;
    }

    @Override
    public final boolean is(TLObject tLObject) {
        return loa.d(this, tLObject);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
