package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class ewd extends TLMethod {
    public final byte a;

    public ewd(byte b) {
        this.a = b;
    }

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        TLObject tLObject2;
        TLObject tLObject3;
        TLObject tLObject4;
        TLObject tLObject5;
        TLObject tLObject6;
        TLObject tLObject7;
        TLObject tLObject8;
        TLObject tLObject9;
        TLObject tLObject10;
        TLObject tLObject11;
        TLObject tLObject12;
        TLObject tLObject13;
        TLObject tLObject14;
        TLObject tLObject15;
        TLObject tLObject16;
        bid bidVar;
        TLObject tLObject17;
        TLObject tLObject18;
        jkd jkdVar;
        TLObject tLObject19;
        TLObject tLObject20;
        switch (this.a) {
            case 0:
                return qfd.a(inputSerializedData, i, z);
            case 1:
                if (-1194283041 != i) {
                    tLObject = null;
                } else {
                    tLObject = new TLObject();
                }
                return (hkb) TLObject.TLdeserialize("accountDaysTTL", tLObject, inputSerializedData, i, z);
            case 2:
                if (1275039392 != i) {
                    tLObject2 = null;
                } else {
                    ?? tLObject21 = new TLObject();
                    tLObject21.authorizations = new ArrayList<>();
                    tLObject2 = tLObject21;
                }
                return (udd) TLObject.TLdeserialize("account.authorizations", tLObject2, inputSerializedData, i, z);
            case 3:
                if (1674235686 != i) {
                    tLObject3 = null;
                } else {
                    tLObject3 = new TLObject();
                }
                return (vdd) TLObject.TLdeserialize("account.autoDownloadSettings", tLObject3, inputSerializedData, i, z);
            case 4:
                if (-331111727 != i) {
                    tLObject4 = null;
                } else {
                    ?? tLObject22 = new TLObject();
                    tLObject22.links = new ArrayList<>();
                    tLObject22.chats = new ArrayList<>();
                    tLObject22.users = new ArrayList<>();
                    tLObject4 = tLObject22;
                }
                return (wdd) TLObject.TLdeserialize("account.businessChatLinks", tLObject4, inputSerializedData, i, z);
            case 5:
                if (400029819 != i) {
                    tLObject5 = null;
                } else {
                    ?? tLObject23 = new TLObject();
                    tLObject23.connected_bots = new ArrayList<>();
                    tLObject23.users = new ArrayList<>();
                    tLObject5 = tLObject23;
                }
                return (aed) TLObject.TLdeserialize("account.connectedBots", tLObject5, inputSerializedData, i, z);
            case 6:
                if (1474462241 != i) {
                    tLObject6 = null;
                } else {
                    tLObject6 = new TLObject();
                }
                return (bed) TLObject.TLdeserialize("account.contentSettings", tLObject6, inputSerializedData, i, z);
            case 7:
                return qyb.a(inputSerializedData, i, z);
            case 8:
                if (-119494116 != i) {
                    tLObject7 = null;
                } else {
                    ?? tLObject24 = new TLObject();
                    tLObject24.passkeys = new ArrayList<>();
                    tLObject7 = tLObject24;
                }
                return (ked) TLObject.TLdeserialize("account.passkeys", tLObject7, inputSerializedData, i, z);
            case 9:
                if (1910827608 != i) {
                    tLObject8 = null;
                } else {
                    tLObject8 = new TLObject();
                }
                return (yqc) TLObject.TLdeserialize("reactionsNotifySettings", tLObject8, inputSerializedData, i, z);
            case 10:
                return g8d.a(inputSerializedData, i, z);
            case 11:
                if (-313079300 != i) {
                    tLObject9 = null;
                } else {
                    ?? tLObject25 = new TLObject();
                    tLObject25.authorizations = new ArrayList<>();
                    tLObject25.users = new ArrayList<>();
                    tLObject9 = tLObject25;
                }
                return (pfd) TLObject.TLdeserialize("account.webAuthorizations", tLObject9, inputSerializedData, i, z);
            case 12:
                if (-513057567 != i) {
                    tLObject10 = null;
                } else {
                    tLObject10 = new TLObject();
                }
                return (jed) TLObject.TLdeserialize("account.passkeyRegistrationOptions", tLObject10, inputSerializedData, i, z);
            case 13:
                if (-531519848 != i) {
                    tLObject11 = null;
                } else {
                    tLObject11 = new TLObject();
                }
                return (gfd) TLObject.TLdeserialize("account.simBindNonce", tLObject11, inputSerializedData, i, z);
            case 14:
                if (i != -478701471) {
                    if (i != -383330754) {
                        if (i != -370148227) {
                            tLObject12 = null;
                        } else {
                            tLObject12 = new TLObject();
                        }
                    } else {
                        tLObject12 = new TLObject();
                    }
                } else {
                    tLObject12 = new TLObject();
                }
                return (red) TLObject.TLdeserialize("account.ResetPasswordResult", tLObject12, inputSerializedData, i, z);
            case 15:
                return agd.a(inputSerializedData, i, z);
            case 16:
                if (-1012759713 != i) {
                    tLObject13 = null;
                } else {
                    tLObject13 = new TLObject();
                }
                return (kgd) TLObject.TLdeserialize("auth.loggedOut", tLObject13, inputSerializedData, i, z);
            case 17:
                if (326715557 != i) {
                    tLObject14 = null;
                } else {
                    tLObject14 = new TLObject();
                }
                return (mgd) TLObject.TLdeserialize("auth.passwordRecovery", tLObject14, inputSerializedData, i, z);
            case 18:
                return vld.a(inputSerializedData, i, z);
            case 19:
                if (-1456996667 != i) {
                    tLObject15 = null;
                } else {
                    ?? tLObject26 = new TLObject();
                    tLObject26.dates = new ArrayList<>();
                    tLObject26.chats = new ArrayList<>();
                    tLObject26.users = new ArrayList<>();
                    tLObject15 = tLObject26;
                }
                return (knd) TLObject.TLdeserialize("messages.inactiveChats", tLObject15, inputSerializedData, i, z);
            case 20:
                return vld.a(inputSerializedData, i, z);
            case 21:
                if (1103040667 != i) {
                    tLObject16 = null;
                } else {
                    tLObject16 = new TLObject();
                }
                return (pxb) TLObject.TLdeserialize("exportedContactToken", tLObject16, inputSerializedData, i, z);
            case 22:
                if (290452237 != i) {
                    bidVar = null;
                } else {
                    bidVar = new bid();
                }
                return (bid) TLObject.TLdeserialize("contacts.contactBirthdays", bidVar, inputSerializedData, i, z);
            case 23:
                return ayb.a(inputSerializedData, i, z);
            case 24:
                if (415997816 != i) {
                    tLObject17 = null;
                } else {
                    tLObject17 = new TLObject();
                }
                return (vjd) TLObject.TLdeserialize("help.inviteText", tLObject17, inputSerializedData, i, z);
            case 25:
                if (-1910892683 != i) {
                    tLObject18 = null;
                } else {
                    tLObject18 = new TLObject();
                }
                return (ejc) TLObject.TLdeserialize("nearestDc", tLObject18, inputSerializedData, i, z);
            case 26:
                return gkd.TLdeserialize(inputSerializedData, i, z);
            case 27:
                if (i != -1942390465) {
                    if (i != -1728664459) {
                        if (i != 145021050) {
                            jkdVar = null;
                        } else {
                            jkdVar = new jkd();
                        }
                    } else {
                        jkdVar = new TLObject();
                    }
                } else {
                    jkd jkdVar2 = new jkd();
                    jkdVar2.pending_suggestions = new ArrayList<>();
                    jkdVar2.dismissed_suggestions = new ArrayList<>();
                    jkdVar = jkdVar2;
                }
                return (ikd) TLObject.TLdeserialize("help.PromoData", jkdVar, inputSerializedData, i, z);
            case 28:
                if (398898678 != i) {
                    tLObject19 = null;
                } else {
                    tLObject19 = new TLObject();
                }
                return (nkd) TLObject.TLdeserialize("help.support", tLObject19, inputSerializedData, i, z);
            default:
                if (i != -483352705) {
                    if (i != 686618977) {
                        tLObject20 = null;
                    } else {
                        tLObject20 = new TLObject();
                    }
                } else {
                    tLObject20 = new TLObject();
                }
                return (pkd) TLObject.TLdeserialize("help.TermsOfServiceUpdate", tLObject20, inputSerializedData, i, z);
        }
    }

    @Override
    public final String getName() {
        switch (this.a) {
            case 0:
                return "account.deleteWebBrowserSettingsExceptions";
            case 1:
                return "account.getAccountTTL";
            case 2:
                return "account.getAuthorizations";
            case 3:
                return "account.getAutoDownloadSettings";
            case 4:
                return "account.getBusinessChatLinks";
            case 5:
                return "account.getConnectedBots";
            case 6:
                return "account.getContentSettings";
            case 7:
                return "account.getGlobalPrivacySettings";
            case 8:
                return "account.getPasskeys";
            case 9:
                return "account.getReactionsNotifySettings";
            case 10:
                return "account.getSimBindState";
            case 11:
                return "account.getWebAuthorizations";
            case 12:
                return "account.initPasskeyRegistration";
            case 13:
                return "account.requestSimBindNative";
            case 14:
                return "account.resetPassword";
            case 15:
                return "agent.getSettings";
            case 16:
                return "auth.logOut";
            case 17:
                return "auth.requestPasswordRecovery";
            case 18:
                return "channels.getGroupsForDiscussion";
            case 19:
                return "channels.getInactiveChannels";
            case 20:
                return "communities.getJoinedCommunities";
            case 21:
                return "contacts.exportContactToken";
            case 22:
                return "contacts.getBirthdays";
            case 23:
                return "feed.getSettings";
            case 24:
                return "help.getInviteText";
            case 25:
                return "help.getNearestDc";
            case 26:
                return "help.getPremiumPromo";
            case 27:
                return "help.getPromoData";
            case 28:
                return "help.getSupport";
            default:
                return "help.getTermsOfServiceUpdate";
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(-2036304291);
                return;
            case 1:
                outputSerializedData.writeInt32(150761757);
                return;
            case 2:
                outputSerializedData.writeInt32(-484392616);
                return;
            case 3:
                outputSerializedData.writeInt32(1457130303);
                return;
            case 4:
                outputSerializedData.writeInt32(1869667809);
                return;
            case 5:
                outputSerializedData.writeInt32(1319421967);
                return;
            case 6:
                outputSerializedData.writeInt32(-1952756306);
                return;
            case 7:
                outputSerializedData.writeInt32(-349483786);
                return;
            case 8:
                outputSerializedData.writeInt32(-367063982);
                return;
            case 9:
                outputSerializedData.writeInt32(115172684);
                return;
            case 10:
                outputSerializedData.writeInt32(1317694125);
                return;
            case 11:
                outputSerializedData.writeInt32(405695855);
                return;
            case 12:
                outputSerializedData.writeInt32(1117079528);
                return;
            case 13:
                outputSerializedData.writeInt32(1351613444);
                return;
            case 14:
                outputSerializedData.writeInt32(-1828139493);
                return;
            case 15:
                outputSerializedData.writeInt32(-82864297);
                return;
            case 16:
                outputSerializedData.writeInt32(1047706137);
                return;
            case 17:
                outputSerializedData.writeInt32(-661144474);
                return;
            case 18:
                outputSerializedData.writeInt32(-170208392);
                return;
            case 19:
                outputSerializedData.writeInt32(300429806);
                return;
            case 20:
                outputSerializedData.writeInt32(-1503401936);
                return;
            case 21:
                outputSerializedData.writeInt32(-127582169);
                return;
            case 22:
                outputSerializedData.writeInt32(-621959068);
                return;
            case 23:
                outputSerializedData.writeInt32(-935281209);
                return;
            case 24:
                outputSerializedData.writeInt32(1295590211);
                return;
            case 25:
                outputSerializedData.writeInt32(531836966);
                return;
            case 26:
                outputSerializedData.writeInt32(-1206152236);
                return;
            case 27:
                outputSerializedData.writeInt32(-1063816159);
                return;
            case 28:
                outputSerializedData.writeInt32(-1663104819);
                return;
            default:
                outputSerializedData.writeInt32(749019089);
                return;
        }
    }
}
