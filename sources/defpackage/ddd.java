package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class ddd implements Vector.TLDeserializer {
    public final byte a;

    public ddd(byte b) {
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
        TLObject tLObject16 = null;
        TLObject tLObject17 = null;
        TLObject tLObject18 = null;
        switch (this.a) {
            case 0:
                return ucd.TLdeserialize(inputSerializedData, i, z);
            case 1:
                return guc.a(inputSerializedData, i, z);
            case 2:
                int i2 = huc.a;
                switch (i) {
                    case -2037765467:
                        tLObject = new TLObject();
                        break;
                    case -2036501105:
                        tLObject = new TLObject();
                        break;
                    case -1592506512:
                        tLObject = new TLObject();
                        break;
                    case -449327402:
                        tLObject = new TLObject();
                        break;
                    case -391902247:
                        tLObject = new TLObject();
                        break;
                    case 12467706:
                        tLObject = new TLObject();
                        break;
                    case 878931416:
                        ?? tLObject19 = new TLObject();
                        tLObject19.file_hash = new ArrayList<>();
                        tLObject = tLObject19;
                        break;
                    case 1717706985:
                        ?? tLObject20 = new TLObject();
                        tLObject20.file_hash = new ArrayList<>();
                        tLObject = tLObject20;
                        break;
                    case 2054162547:
                        tLObject = new TLObject();
                        break;
                }
                return (huc) TLObject.TLdeserialize("SecureValueError", tLObject, inputSerializedData, i, z);
            case 3:
                if (-1392388579 != i) {
                    int i3 = ykb.a;
                } else {
                    tLObject18 = new TLObject();
                }
                return (ykb) TLObject.TLdeserialize("authorization", tLObject18, inputSerializedData, i, z);
            case 4:
                return lnb.a(inputSerializedData, i, z);
            case 5:
                return dtb.a(inputSerializedData, i, z);
            case 6:
                if (54448129 != i) {
                    int i4 = hub.a;
                } else {
                    tLObject17 = new TLObject();
                }
                return (hub) TLObject.TLdeserialize("connectedBot", tLObject17, inputSerializedData, i, z);
            case 7:
                return rwb.TLdeserialize(inputSerializedData, i, z);
            case 8:
                if (-1738457409 != i) {
                    int i5 = tmc.a;
                } else {
                    tLObject16 = new TLObject();
                }
                return (tmc) TLObject.TLdeserialize("passkey", tLObject16, inputSerializedData, i, z);
            case 9:
                return c1d.a(inputSerializedData, i, z);
            case 10:
                return ibd.TLdeserialize(inputSerializedData, i, z);
            case 11:
                if (-1493633966 != i) {
                    int i6 = ncd.a;
                } else {
                    tLObject15 = new TLObject();
                }
                return (ncd) TLObject.TLdeserialize("webAuthorization", tLObject15, inputSerializedData, i, z);
            case 12:
                return scd.a(inputSerializedData, i, z);
            case 13:
                if (-707511254 != i) {
                    int i7 = tfd.a;
                } else {
                    tLObject14 = new TLObject();
                }
                return (tfd) TLObject.TLdeserialize("agentModel", tLObject14, inputSerializedData, i, z);
            case 14:
                if (1194491015 != i) {
                    int i8 = vfd.a;
                } else {
                    tLObject13 = new TLObject();
                }
                return (vfd) TLObject.TLdeserialize("agentProvider", tLObject13, inputSerializedData, i, z);
            case 15:
                if (2018344464 != i) {
                    int i9 = wfd.a;
                } else {
                    tLObject12 = new TLObject();
                }
                return (wfd) TLObject.TLdeserialize("agent.providerKey", tLObject12, inputSerializedData, i, z);
            case 16:
                return ikb.a(inputSerializedData, i, z);
            case 17:
                return wmb.a(inputSerializedData, i, z);
            case 18:
                if (531458253 != i) {
                    int i10 = snb.a;
                } else {
                    tLObject11 = new TLObject();
                }
                return (snb) TLObject.TLdeserialize("channelAdminLogEvent", tLObject11, inputSerializedData, i, z);
            case 19:
                return TLRPC.ChannelParticipant.TLdeserialize(inputSerializedData, i, z);
            case 20:
                if (-1206095820 != i) {
                    int i11 = tuc.a;
                } else {
                    tLObject10 = new TLObject();
                }
                return (tuc) TLObject.TLdeserialize("sendAsPeer", tLObject10, inputSerializedData, i, z);
            case 21:
                if (1124938064 != i) {
                    int i12 = dwc.a;
                } else {
                    tLObject9 = new TLObject();
                }
                return (dwc) TLObject.TLdeserialize("sponsoredMessageReportOption", tLObject9, inputSerializedData, i, z);
            case 22:
                return oxb.a(inputSerializedData, i, z);
            case 23:
                if (2078997125 != i) {
                    int i13 = fub.a;
                } else {
                    tLObject8 = new TLObject();
                }
                return (fub) TLObject.TLdeserialize("communityPeerRequest", tLObject8, inputSerializedData, i, z);
            case 24:
                if (-386039788 != i) {
                    int i14 = cnc.a;
                } else {
                    tLObject7 = new TLObject();
                }
                return (cnc) TLObject.TLdeserialize("peerBlocked", tLObject7, inputSerializedData, i, z);
            case 25:
                if (496600883 != i) {
                    int i15 = kub.a;
                } else {
                    tLObject6 = new TLObject();
                }
                return (kub) TLObject.TLdeserialize("contactBirthday", tLObject6, inputSerializedData, i, z);
            case 26:
                if (341499403 != i) {
                    int i16 = jub.a;
                } else {
                    tLObject5 = new TLObject();
                }
                return (jub) TLObject.TLdeserialize("contact", tLObject5, inputSerializedData, i, z);
            case 27:
                if (-1052885936 != i) {
                    int i17 = gzb.a;
                } else {
                    tLObject4 = new TLObject();
                }
                return (gzb) TLObject.TLdeserialize("importedContact", tLObject4, inputSerializedData, i, z);
            case 28:
                if (1558266229 != i) {
                    int i18 = lpc.a;
                } else {
                    tLObject3 = new TLObject();
                }
                return (lpc) TLObject.TLdeserialize("popularContact", tLObject3, inputSerializedData, i, z);
            default:
                if (-963180333 != i) {
                    int i19 = ewc.a;
                } else {
                    tLObject2 = new TLObject();
                }
                return (ewc) TLObject.TLdeserialize("sponsoredPeer", tLObject2, inputSerializedData, i, z);
        }
    }
}
