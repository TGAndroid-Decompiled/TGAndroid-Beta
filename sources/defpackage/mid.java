package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class mid implements Vector.TLDeserializer {
    public final byte a;

    public mid(byte b) {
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
        gwb gwbVar = null;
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
        switch (this.a) {
            case 0:
                if (-75283823 != i) {
                    int i2 = x1d.a;
                } else {
                    ?? tLObject21 = new TLObject();
                    tLObject21.peers = new ArrayList<>();
                    tLObject = tLObject21;
                }
                return (x1d) TLObject.TLdeserialize("topPeerCategoryPeers", tLObject, inputSerializedData, i, z);
            case 1:
                int i3 = vxb.a;
                if (i != 1697598577) {
                    if (i != 1810307195) {
                        if (i == 2121511845) {
                            tLObject20 = new TLObject();
                        }
                    } else {
                        tLObject20 = new TLObject();
                    }
                } else {
                    ?? tLObject22 = new TLObject();
                    tLObject22.messages = new ArrayList<>();
                    tLObject20 = tLObject22;
                }
                return (vxb) TLObject.TLdeserialize("FeedItem", tLObject20, inputSerializedData, i, z);
            case 2:
                if (-1310347068 != i) {
                    int i4 = xid.a;
                } else {
                    tLObject19 = new TLObject();
                }
                return (xid) TLObject.TLdeserialize("feed.hiddenChannel", tLObject19, inputSerializedData, i, z);
            case 3:
                if (1816553187 != i) {
                    int i5 = cjd.a;
                } else {
                    tLObject18 = new TLObject();
                }
                return (cjd) TLObject.TLdeserialize("feed.interestCategory", tLObject18, inputSerializedData, i, z);
            case 4:
                if (-1014526429 != i) {
                    int i6 = qjd.a;
                } else {
                    ?? tLObject23 = new TLObject();
                    tLObject23.country_codes = new ArrayList<>();
                    tLObject17 = tLObject23;
                }
                return (qjd) TLObject.TLdeserialize("help.country", tLObject17, inputSerializedData, i, z);
            case 5:
                if (1107543535 != i) {
                    int i7 = rjd.a;
                } else {
                    ?? tLObject24 = new TLObject();
                    tLObject24.prefixes = new ArrayList<>();
                    tLObject24.patterns = new ArrayList<>();
                    tLObject16 = tLObject24;
                }
                return (rjd) TLObject.TLdeserialize("help.countryCode", tLObject16, inputSerializedData, i, z);
            case 6:
                if (-1377014082 != i) {
                    int i8 = zjd.a;
                } else {
                    tLObject15 = new TLObject();
                }
                return (zjd) TLObject.TLdeserialize("help.peerColorOption", tLObject15, inputSerializedData, i, z);
            case 7:
                int i9 = rpc.a;
                if (i != -1225711938) {
                    if (i == 1596792306) {
                        tLObject14 = new TLObject();
                    }
                } else {
                    tLObject14 = new TLObject();
                }
                return (rpc) TLObject.TLdeserialize("PremiumSubscriptionOption", tLObject14, inputSerializedData, i, z);
            case 8:
                int i10 = arc.a;
                switch (i) {
                    case -1294306862:
                        tLObject13 = new TLObject();
                        break;
                    case -1188296222:
                        tLObject13 = new TLObject();
                        break;
                    case -1140172836:
                        tLObject13 = new TLObject();
                        break;
                    case -347535331:
                        tLObject13 = new TLObject();
                        break;
                    case 1189204285:
                        tLObject13 = new TLObject();
                        break;
                }
                return (arc) TLObject.TLdeserialize("RecentMeUrl", tLObject13, inputSerializedData, i, z);
            case 9:
                if (-7173643 != i) {
                    int i11 = l1d.a;
                } else {
                    tLObject12 = new TLObject();
                }
                return (l1d) TLObject.TLdeserialize("timezone", tLObject12, inputSerializedData, i, z);
            case 10:
                return rzc.TLdeserialize(inputSerializedData, i, z);
            case 11:
                return szc.a(inputSerializedData, i, z);
            case 12:
                if (-1815879042 != i) {
                    int i12 = alb.a;
                } else {
                    tLObject11 = new TLObject();
                }
                return (alb) TLObject.TLdeserialize("availableEffect", tLObject11, inputSerializedData, i, z);
            case 13:
                if (-1065882623 != i) {
                    int i13 = blb.a;
                } else {
                    tLObject10 = new TLObject();
                }
                return (blb) TLObject.TLdeserialize("availableReaction", tLObject10, inputSerializedData, i, z);
            case 14:
                return pmb.a(inputSerializedData, i, z);
            case 15:
                if (-219353309 != i) {
                    int i14 = kqb.a;
                } else {
                    tLObject9 = new TLObject();
                }
                return (kqb) TLObject.TLdeserialize("chatAdminWithInvites", tLObject9, inputSerializedData, i, z);
            case 16:
                if (-1940201511 != i) {
                    int i15 = csb.a;
                } else {
                    tLObject8 = new TLObject();
                }
                return (csb) TLObject.TLdeserialize("chatInviteImporter", tLObject8, inputSerializedData, i, z);
            case 17:
                return rub.a(inputSerializedData, i, z);
            case 18:
                return fyb.TLdeserialize(inputSerializedData, i, z);
            case 19:
                return qub.a(inputSerializedData, i, z);
            case 20:
                int i16 = gwb.a;
                if (i != -2133693241) {
                    if (i != 154914612) {
                        if (i == 2056961449) {
                            gwbVar = new gwb();
                        }
                    } else {
                        gwbVar = new gwb();
                    }
                } else {
                    gwbVar = new gwb();
                }
                return (gwb) TLObject.TLdeserialize("EmojiGroup", gwbVar, inputSerializedData, i, z);
            case 21:
                return kxb.a(inputSerializedData, i, z);
            case 22:
                if (1653379620 != i) {
                    int i17 = cjc.a;
                } else {
                    tLObject7 = new TLObject();
                }
                return (cjc) TLObject.TLdeserialize("missingInvitee", tLObject7, inputSerializedData, i, z);
            case 23:
                if (1163625789 != i) {
                    int i18 = shc.a;
                } else {
                    tLObject6 = new TLObject();
                }
                return (shc) TLObject.TLdeserialize("messageViews", tLObject6, inputSerializedData, i, z);
            case 24:
                return atc.a(inputSerializedData, i, z);
            case 25:
                if (-881854424 != i) {
                    int i19 = dtc.a;
                } else {
                    tLObject5 = new TLObject();
                }
                return (dtc) TLObject.TLdeserialize("savedReactionTag", tLObject5, inputSerializedData, i, z);
            case 26:
                if (-911191137 != i) {
                    int i20 = ntc.a;
                } else {
                    tLObject4 = new TLObject();
                }
                return (ntc) TLObject.TLdeserialize("searchResultsCalendarPeriod", tLObject4, inputSerializedData, i, z);
            case 27:
                if (2137295719 != i) {
                    int i21 = otc.a;
                } else {
                    tLObject3 = new TLObject();
                }
                return (otc) TLObject.TLdeserialize("searchResultPosition", tLObject3, inputSerializedData, i, z);
            case 28:
                if (2109703795 != i) {
                    int i22 = cwc.a;
                } else {
                    ?? tLObject25 = new TLObject();
                    tLObject25.entities = new ArrayList<>();
                    tLObject2 = tLObject25;
                }
                return (cwc) TLObject.TLdeserialize("sponsoredMessage", tLObject2, inputSerializedData, i, z);
            default:
                return trc.a(inputSerializedData, i, z);
        }
    }
}
