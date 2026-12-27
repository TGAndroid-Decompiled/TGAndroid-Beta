package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class b1c implements Vector.TLDeserializer {
    public final byte a;

    public b1c(byte b) {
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
        switch (this.a) {
            case 1:
                if (302717625 != i) {
                    int i2 = x1c.a;
                } else {
                    tLObject = new TLObject();
                }
                return (x1c) TLObject.TLdeserialize("businessWeeklyOpen", tLObject, inputSerializedData, i, z);
            case 2:
                int i3 = v2c.a;
                if (i != -709641735) {
                    if (i == 594408994) {
                        ?? tLObject14 = new TLObject();
                        tLObject14.emoticons = new ArrayList<>();
                        tLObject13 = tLObject14;
                    }
                } else {
                    ?? tLObject15 = new TLObject();
                    tLObject15.emoticons = new ArrayList<>();
                    tLObject13 = tLObject15;
                }
                return (v2c) TLObject.TLdeserialize("EmojiKeyword", tLObject13, inputSerializedData, i, z);
            case 3:
                return TL_keyboard.KeyboardButton.TLdeserialize(inputSerializedData, i, z);
            case 4:
                return TLRPC.LangPackString.TLdeserialize(inputSerializedData, i, z);
            case 5:
                return TL_iv.pageTableCell.TLdeserialize(inputSerializedData, i, z);
            case 6:
                if (2030298073 != i) {
                    int i4 = z5c.a;
                } else {
                    tLObject12 = new TLObject();
                }
                return (z5c) TLObject.TLdeserialize("messageReportOption", tLObject12, inputSerializedData, i, z);
            case 7:
                if (-305282981 != i) {
                    int i5 = t9c.a;
                } else {
                    tLObject11 = new TLObject();
                }
                return (t9c) TLObject.TLdeserialize("topPeer", tLObject11, inputSerializedData, i, z);
            case 8:
                if (-373643672 != i) {
                    int i6 = j3c.a;
                } else {
                    tLObject10 = new TLObject();
                }
                return (j3c) TLObject.TLdeserialize("folderPeer", tLObject10, inputSerializedData, i, z);
            case 9:
                int i7 = u6c.a;
                if (i != -901375139) {
                    if (i == -118740917) {
                        tLObject9 = new TLObject();
                    }
                } else {
                    tLObject9 = new TLObject();
                }
                return (u6c) TLObject.TLdeserialize("PeerLocated", tLObject9, inputSerializedData, i, z);
            case 10:
                return TLRPC.DialogPeer.TLdeserialize(inputSerializedData, i, z);
            case 11:
                return i7c.a(inputSerializedData, i, z);
            case 12:
                if (-1083010565 != i) {
                    int i8 = ggc.a;
                } else {
                    tLObject8 = new TLObject();
                }
                return (ggc) TLObject.TLdeserialize("videoMessageTrackEvent", tLObject8, inputSerializedData, i, z);
            case 13:
                return TL_account.TL_businessChatLink.TLdeserialize(inputSerializedData, i, z);
            case 14:
                return TLRPC.ChatTheme.TLdeserialize(inputSerializedData, i, z);
            case 15:
                return TL_account.TL_connectedBot.TLdeserialize(inputSerializedData, i, z);
            case 16:
                if (-1738457409 != i) {
                    int i9 = m6c.a;
                } else {
                    tLObject7 = new TLObject();
                }
                return (m6c) TLObject.TLdeserialize("passkey", tLObject7, inputSerializedData, i, z);
            case 17:
                return TLRPC.Theme.TLdeserialize(inputSerializedData, i, z);
            case 18:
                return TLRPC.WallPaper.TLdeserialize(inputSerializedData, i, z);
            case 19:
                return TLRPC.TL_webAuthorization.TLdeserialize(inputSerializedData, i, z);
            case 20:
                if (-707511254 != i) {
                    int i10 = bic.a;
                } else {
                    tLObject6 = new TLObject();
                }
                return (bic) TLObject.TLdeserialize("agentModel", tLObject6, inputSerializedData, i, z);
            case 21:
                return TL_agent.agentProvider.TLdeserialize(inputSerializedData, i, z);
            case 22:
                return q1c.a(inputSerializedData, i, z);
            case 23:
                return TLRPC.TL_channelAdminLogEvent.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return TLRPC.ChannelParticipant.TLdeserialize(inputSerializedData, i, z);
            case 25:
                if (1124938064 != i) {
                    int i11 = x8c.a;
                } else {
                    tLObject5 = new TLObject();
                }
                return (x8c) TLObject.TLdeserialize("sponsoredMessageReportOption", tLObject5, inputSerializedData, i, z);
            case 26:
                return TL_chatlists.TL_exportedChatlistInvite.TLdeserialize(inputSerializedData, i, z);
            case 27:
                if (2078997125 != i) {
                    int i12 = i2c.a;
                } else {
                    tLObject4 = new TLObject();
                }
                return (i2c) TLObject.TLdeserialize("communityPeerRequest", tLObject4, inputSerializedData, i, z);
            case 28:
                if (-386039788 != i) {
                    int i13 = t6c.a;
                } else {
                    tLObject3 = new TLObject();
                }
                return (t6c) TLObject.TLdeserialize("peerBlocked", tLObject3, inputSerializedData, i, z);
            default:
                if (496600883 != i) {
                    int i14 = k2c.a;
                } else {
                    tLObject2 = new TLObject();
                }
                return (k2c) TLObject.TLdeserialize("contactBirthday", tLObject2, inputSerializedData, i, z);
        }
    }
}
