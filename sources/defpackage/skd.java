package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class skd extends TLMethod {
    public final byte a;

    public skd(byte b) {
        this.a = b;
    }

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        TLObject tLObject2;
        switch (this.a) {
            case 0:
                if (236939414 != i) {
                    tLObject = null;
                } else {
                    ?? tLObject3 = new TLObject();
                    tLObject3.sessions = new ArrayList<>();
                    tLObject = tLObject3;
                }
                return (brc) TLObject.TLdeserialize("wallet.tonConnectSessions", tLObject, inputSerializedData, i, z);
            default:
                if (-1713105145 != i) {
                    tLObject2 = null;
                } else {
                    tLObject2 = new TLObject();
                }
                return (wqc) TLObject.TLdeserialize("wallet.proofChallenge", tLObject2, inputSerializedData, i, z);
        }
    }

    @Override
    public final String getName() {
        switch (this.a) {
            case 0:
                return "wallet.tonConnectGetSessions";
            default:
                return "wallet.getProofChallenge";
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(-1476414098);
                return;
            default:
                outputSerializedData.writeInt32(539354775);
                return;
        }
    }
}
