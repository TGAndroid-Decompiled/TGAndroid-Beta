package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class u9d implements Vector.TLDeserializer {
    public final byte a;

    public u9d(byte b) {
        this.a = b;
    }

    @Override
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject = null;
        TLObject tLObject2 = null;
        TLObject tLObject3 = null;
        r1c r1cVar = null;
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
        TLObject tLObject19 = null;
        TLObject tLObject20 = null;
        TLObject tLObject21 = null;
        TLObject tLObject22 = null;
        switch (this.a) {
            case 0:
                if (2078997125 != i) {
                    int i2 = vzb.a;
                } else {
                    tLObject = new TLObject();
                }
                return (vzb) TLObject.TLdeserialize("communityPeerRequest", tLObject, inputSerializedData, i, z);
            case 1:
                if (-386039788 != i) {
                    int i3 = vkc.a;
                } else {
                    tLObject22 = new TLObject();
                }
                return (vkc) TLObject.TLdeserialize("peerBlocked", tLObject22, inputSerializedData, i, z);
            case 2:
                if (496600883 != i) {
                    int i4 = a0c.a;
                } else {
                    tLObject21 = new TLObject();
                }
                return (a0c) TLObject.TLdeserialize("contactBirthday", tLObject21, inputSerializedData, i, z);
            case 3:
                if (341499403 != i) {
                    int i5 = zzb.a;
                } else {
                    tLObject20 = new TLObject();
                }
                return (zzb) TLObject.TLdeserialize("contact", tLObject20, inputSerializedData, i, z);
            case 4:
                if (-1052885936 != i) {
                    int i6 = d4c.a;
                } else {
                    tLObject19 = new TLObject();
                }
                return (d4c) TLObject.TLdeserialize("importedContact", tLObject19, inputSerializedData, i, z);
            case 5:
                if (1558266229 != i) {
                    int i7 = pmc.a;
                } else {
                    tLObject18 = new TLObject();
                }
                return (pmc) TLObject.TLdeserialize("popularContact", tLObject18, inputSerializedData, i, z);
            case 6:
                if (-963180333 != i) {
                    int i8 = vrc.a;
                } else {
                    tLObject17 = new TLObject();
                }
                return (vrc) TLObject.TLdeserialize("sponsoredPeer", tLObject17, inputSerializedData, i, z);
            case 7:
                if (-75283823 != i) {
                    int i9 = ovc.a;
                } else {
                    ?? tLObject23 = new TLObject();
                    tLObject23.peers = new ArrayList<>();
                    tLObject16 = tLObject23;
                }
                return (ovc) TLObject.TLdeserialize("topPeerCategoryPeers", tLObject16, inputSerializedData, i, z);
            case 8:
                int i10 = y2c.a;
                if (i != 1697598577) {
                    if (i != 1810307195) {
                        if (i == 2121511845) {
                            tLObject15 = new TLObject();
                        }
                    } else {
                        tLObject15 = new TLObject();
                    }
                } else {
                    ?? tLObject24 = new TLObject();
                    tLObject24.messages = new ArrayList<>();
                    tLObject15 = tLObject24;
                }
                return (y2c) TLObject.TLdeserialize("FeedItem", tLObject15, inputSerializedData, i, z);
            case 9:
                if (-1310347068 != i) {
                    int i11 = uad.a;
                } else {
                    tLObject14 = new TLObject();
                }
                return (uad) TLObject.TLdeserialize("feed.hiddenChannel", tLObject14, inputSerializedData, i, z);
            case 10:
                if (1816553187 != i) {
                    int i12 = zad.a;
                } else {
                    tLObject13 = new TLObject();
                }
                return (zad) TLObject.TLdeserialize("feed.interestCategory", tLObject13, inputSerializedData, i, z);
            case 11:
                if (-1014526429 != i) {
                    int i13 = nbd.a;
                } else {
                    ?? tLObject25 = new TLObject();
                    tLObject25.country_codes = new ArrayList<>();
                    tLObject12 = tLObject25;
                }
                return (nbd) TLObject.TLdeserialize("help.country", tLObject12, inputSerializedData, i, z);
            case 12:
                if (1107543535 != i) {
                    int i14 = obd.a;
                } else {
                    ?? tLObject26 = new TLObject();
                    tLObject26.prefixes = new ArrayList<>();
                    tLObject26.patterns = new ArrayList<>();
                    tLObject11 = tLObject26;
                }
                return (obd) TLObject.TLdeserialize("help.countryCode", tLObject11, inputSerializedData, i, z);
            case 13:
                if (-1377014082 != i) {
                    int i15 = wbd.a;
                } else {
                    tLObject10 = new TLObject();
                }
                return (wbd) TLObject.TLdeserialize("help.peerColorOption", tLObject10, inputSerializedData, i, z);
            case 14:
                int i16 = xnc.a;
                switch (i) {
                    case -1294306862:
                        tLObject9 = new TLObject();
                        break;
                    case -1188296222:
                        tLObject9 = new TLObject();
                        break;
                    case -1140172836:
                        tLObject9 = new TLObject();
                        break;
                    case -347535331:
                        tLObject9 = new TLObject();
                        break;
                    case 1189204285:
                        tLObject9 = new TLObject();
                        break;
                }
                return (xnc) TLObject.TLdeserialize("RecentMeUrl", tLObject9, inputSerializedData, i, z);
            case 15:
                if (-7173643 != i) {
                    int i17 = dvc.a;
                } else {
                    tLObject8 = new TLObject();
                }
                return (dvc) TLObject.TLdeserialize("timezone", tLObject8, inputSerializedData, i, z);
            case 16:
                return TLRPC.StickerSet.TLdeserialize(inputSerializedData, i, z);
            case 17:
                return juc.TLdeserialize(inputSerializedData, i, z);
            case 18:
                if (-1815879042 != i) {
                    int i18 = ksb.a;
                } else {
                    tLObject7 = new TLObject();
                }
                return (ksb) TLObject.TLdeserialize("availableEffect", tLObject7, inputSerializedData, i, z);
            case 19:
                if (-1065882623 != i) {
                    int i19 = lsb.a;
                } else {
                    tLObject6 = new TLObject();
                }
                return (lsb) TLObject.TLdeserialize("availableReaction", tLObject6, inputSerializedData, i, z);
            case 20:
                if (-219353309 != i) {
                    int i20 = cxb.a;
                } else {
                    tLObject5 = new TLObject();
                }
                return (cxb) TLObject.TLdeserialize("chatAdminWithInvites", tLObject5, inputSerializedData, i, z);
            case 21:
                if (-1940201511 != i) {
                    int i21 = myb.a;
                } else {
                    tLObject4 = new TLObject();
                }
                return (myb) TLObject.TLdeserialize("chatInviteImporter", tLObject4, inputSerializedData, i, z);
            case 22:
                return h0c.TLdeserialize(inputSerializedData, i, z);
            case 23:
                return TLRPC.ForumTopic.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return g0c.TLdeserialize(inputSerializedData, i, z);
            case 25:
                int i22 = r1c.a;
                if (i != -2133693241) {
                    if (i != 154914612) {
                        if (i == 2056961449) {
                            r1cVar = new r1c();
                        }
                    } else {
                        r1cVar = new r1c();
                    }
                } else {
                    r1cVar = new r1c();
                }
                return (r1c) TLObject.TLdeserialize("EmojiGroup", r1cVar, inputSerializedData, i, z);
            case 26:
                return o2c.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TLRPC.TL_forumTopic.TLdeserialize(inputSerializedData, i, z);
            case 28:
                if (1653379620 != i) {
                    int i23 = ejc.a;
                } else {
                    tLObject3 = new TLObject();
                }
                return (ejc) TLObject.TLdeserialize("missingInvitee", tLObject3, inputSerializedData, i, z);
            default:
                if (1163625789 != i) {
                    int i24 = ric.a;
                } else {
                    tLObject2 = new TLObject();
                }
                return (ric) TLObject.TLdeserialize("messageViews", tLObject2, inputSerializedData, i, z);
        }
    }
}
