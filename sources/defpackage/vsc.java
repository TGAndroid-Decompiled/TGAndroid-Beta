package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class vsc implements Vector.TLDeserializer {
    public final byte a;

    public vsc(byte b) {
        this.a = b;
    }

    @Override
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject = null;
        TLObject tLObject2 = null;
        TLObject tLObject3 = null;
        TLObject tLObject4 = null;
        TLObject tLObject5 = null;
        TLObject tLObject6 = null;
        TLObject tLObject7 = null;
        TLObject tLObject8 = null;
        TLObject tLObject9 = null;
        TLObject tLObject10 = null;
        TLObject tLObject11 = null;
        TLObject tLObject12 = null;
        TLObject tLObject13 = null;
        TLObject tLObject14 = null;
        TLObject tLObject15 = null;
        switch (this.a) {
            case 0:
                if (-305282981 != i) {
                    int i2 = tsc.a;
                } else {
                    tLObject = new TLObject();
                }
                return (tsc) TLObject.TLdeserialize("topPeer", tLObject, inputSerializedData, i, z);
            case 1:
                if (-373643672 != i) {
                    int i3 = q0c.a;
                } else {
                    tLObject15 = new TLObject();
                }
                return (q0c) TLObject.TLdeserialize("folderPeer", tLObject15, inputSerializedData, i, z);
            case 2:
                return d1c.a(inputSerializedData, i, z);
            case 3:
                int i4 = eic.a;
                if (i != -901375139) {
                    if (i == -118740917) {
                        tLObject14 = new TLObject();
                    }
                } else {
                    tLObject14 = new TLObject();
                }
                return (eic) TLObject.TLdeserialize("PeerLocated", tLObject14, inputSerializedData, i, z);
            case 4:
                return eyb.a(inputSerializedData, i, z);
            case 5:
                return blc.a(inputSerializedData, i, z);
            case 6:
                return zsc.a(inputSerializedData, i, z);
            case 7:
                if (-1083010565 != i) {
                    int i5 = k1d.a;
                } else {
                    tLObject13 = new TLObject();
                }
                return (k1d) TLObject.TLdeserialize("videoMessageTrackEvent", tLObject13, inputSerializedData, i, z);
            case 8:
                return TLRPC.WebPageAttribute.TLdeserialize(inputSerializedData, i, z);
            case 9:
                return fnc.a(inputSerializedData, i, z);
            case 10:
                int i6 = gnc.a;
                switch (i) {
                    case -2037765467:
                        tLObject12 = new TLObject();
                        break;
                    case -2036501105:
                        tLObject12 = new TLObject();
                        break;
                    case -1592506512:
                        tLObject12 = new TLObject();
                        break;
                    case -449327402:
                        tLObject12 = new TLObject();
                        break;
                    case -391902247:
                        tLObject12 = new TLObject();
                        break;
                    case 12467706:
                        tLObject12 = new TLObject();
                        break;
                    case 878931416:
                        ?? tLObject16 = new TLObject();
                        tLObject16.file_hash = new ArrayList<>();
                        tLObject12 = tLObject16;
                        break;
                    case 1717706985:
                        ?? tLObject17 = new TLObject();
                        tLObject17.file_hash = new ArrayList<>();
                        tLObject12 = tLObject17;
                        break;
                    case 2054162547:
                        tLObject12 = new TLObject();
                        break;
                }
                return (gnc) TLObject.TLdeserialize("SecureValueError", tLObject12, inputSerializedData, i, z);
            case 11:
                if (-1392388579 != i) {
                    int i7 = aqb.a;
                } else {
                    tLObject11 = new TLObject();
                }
                return (aqb) TLObject.TLdeserialize("authorization", tLObject11, inputSerializedData, i, z);
            case 12:
                return wrb.a(inputSerializedData, i, z);
            case 13:
                return uwb.a(inputSerializedData, i, z);
            case 14:
                if (54448129 != i) {
                    int i8 = pxb.a;
                } else {
                    tLObject10 = new TLObject();
                }
                return (pxb) TLObject.TLdeserialize("connectedBot", tLObject10, inputSerializedData, i, z);
            case 15:
                return TLRPC.EmojiStatus.TLdeserialize(inputSerializedData, i, z);
            case 16:
                if (-1738457409 != i) {
                    int i9 = uhc.a;
                } else {
                    tLObject9 = new TLObject();
                }
                return (uhc) TLObject.TLdeserialize("passkey", tLObject9, inputSerializedData, i, z);
            case 17:
                return TLRPC.Theme.TLdeserialize(inputSerializedData, i, z);
            case 18:
                return s1d.TLdeserialize(inputSerializedData, i, z);
            case 19:
                if (-1493633966 != i) {
                    int i10 = e2d.a;
                } else {
                    tLObject8 = new TLObject();
                }
                return (e2d) TLObject.TLdeserialize("webAuthorization", tLObject8, inputSerializedData, i, z);
            case 20:
                return i2d.a(inputSerializedData, i, z);
            case 21:
                if (-707511254 != i) {
                    int i11 = x4d.a;
                } else {
                    tLObject7 = new TLObject();
                }
                return (x4d) TLObject.TLdeserialize("agentModel", tLObject7, inputSerializedData, i, z);
            case 22:
                if (1194491015 != i) {
                    int i12 = z4d.a;
                } else {
                    tLObject6 = new TLObject();
                }
                return (z4d) TLObject.TLdeserialize("agentProvider", tLObject6, inputSerializedData, i, z);
            case 23:
                if (2018344464 != i) {
                    int i13 = a5d.a;
                } else {
                    tLObject5 = new TLObject();
                }
                return (a5d) TLObject.TLdeserialize("agent.providerKey", tLObject5, inputSerializedData, i, z);
            case 24:
                return lpb.a(inputSerializedData, i, z);
            case 25:
                return mrb.a(inputSerializedData, i, z);
            case 26:
                if (531458253 != i) {
                    int i14 = dsb.a;
                } else {
                    tLObject4 = new TLObject();
                }
                return (dsb) TLObject.TLdeserialize("channelAdminLogEvent", tLObject4, inputSerializedData, i, z);
            case 27:
                return TLRPC.ChannelParticipant.TLdeserialize(inputSerializedData, i, z);
            case 28:
                if (-1206095820 != i) {
                    int i15 = snc.a;
                } else {
                    tLObject3 = new TLObject();
                }
                return (snc) TLObject.TLdeserialize("sendAsPeer", tLObject3, inputSerializedData, i, z);
            default:
                if (1124938064 != i) {
                    int i16 = cpc.a;
                } else {
                    tLObject2 = new TLObject();
                }
                return (cpc) TLObject.TLdeserialize("sponsoredMessageReportOption", tLObject2, inputSerializedData, i, z);
        }
    }
}
