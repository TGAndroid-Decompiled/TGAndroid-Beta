package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
public enum rnc implements TLEnum {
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

    rnc(int i) {
        this.constructor = i;
    }

    public static rnc a(InputSerializedData inputSerializedData, int i, boolean z) {
        rnc rncVar;
        switch (i) {
            case -1995211763:
                rncVar = secureValueTypeBankStatement;
                break;
            case -1954007928:
                rncVar = secureValueTypeRentalAgreement;
                break;
            case -1908627474:
                rncVar = secureValueTypeEmail;
                break;
            case -1717268701:
                rncVar = secureValueTypeInternalPassport;
                break;
            case -1713143702:
                rncVar = secureValueTypePassportRegistration;
                break;
            case -1658158621:
                rncVar = secureValueTypePersonalDetails;
                break;
            case -1596951477:
                rncVar = secureValueTypeIdentityCard;
                break;
            case -1289704741:
                rncVar = secureValueTypePhone;
                break;
            case -874308058:
                rncVar = secureValueTypeAddress;
                break;
            case -368907213:
                rncVar = secureValueTypeTemporaryRegistration;
                break;
            case -63531698:
                rncVar = secureValueTypeUtilityBill;
                break;
            case 115615172:
                rncVar = secureValueTypeDriverLicense;
                break;
            case 1034709504:
                rncVar = secureValueTypePassport;
                break;
            default:
                rncVar = null;
                break;
        }
        if (rncVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "SecureValueType", i, z);
        }
        return rncVar;
    }

    @Override
    public final boolean is(TLObject tLObject) {
        return emb.d(this, tLObject);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
