package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class asc extends TLMethod {
    public final byte a;

    public asc(byte b) {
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
        djc djcVar;
        TLObject tLObject14;
        TLObject tLObject15;
        TLObject tLObject16;
        TLObject tLObject17;
        TLObject tLObject18;
        TLObject tLObject19;
        TLObject tLObject20;
        ppc ppcVar;
        TLObject tLObject21;
        TLObject tLObject22;
        switch (this.a) {
            case 0:
                if (-1194283041 != i) {
                    tLObject = null;
                } else {
                    tLObject = new TLObject();
                }
                return (i1c) TLObject.TLdeserialize("accountDaysTTL", tLObject, inputSerializedData, i, z);
            case 1:
                if (1674235686 != i) {
                    tLObject2 = null;
                } else {
                    tLObject2 = new TLObject();
                }
                return (ugc) TLObject.TLdeserialize("account.autoDownloadSettings", tLObject2, inputSerializedData, i, z);
            case 2:
                if (-331111727 != i) {
                    tLObject3 = null;
                } else {
                    ?? tLObject23 = new TLObject();
                    tLObject23.links = new ArrayList<>();
                    tLObject23.chats = new ArrayList<>();
                    tLObject23.users = new ArrayList<>();
                    tLObject3 = tLObject23;
                }
                return (vgc) TLObject.TLdeserialize("account.businessChatLinks", tLObject3, inputSerializedData, i, z);
            case 3:
                if (400029819 != i) {
                    tLObject4 = null;
                } else {
                    ?? tLObject24 = new TLObject();
                    tLObject24.connected_bots = new ArrayList<>();
                    tLObject24.users = new ArrayList<>();
                    tLObject4 = tLObject24;
                }
                return (zgc) TLObject.TLdeserialize("account.connectedBots", tLObject4, inputSerializedData, i, z);
            case 4:
                if (1474462241 != i) {
                    tLObject5 = null;
                } else {
                    tLObject5 = new TLObject();
                }
                return (ahc) TLObject.TLdeserialize("account.contentSettings", tLObject5, inputSerializedData, i, z);
            case 5:
                if (-119494116 != i) {
                    tLObject6 = null;
                } else {
                    ?? tLObject25 = new TLObject();
                    tLObject25.passkeys = new ArrayList<>();
                    tLObject6 = tLObject25;
                }
                return (ghc) TLObject.TLdeserialize("account.passkeys", tLObject6, inputSerializedData, i, z);
            case 6:
                if (-313079300 != i) {
                    tLObject7 = null;
                } else {
                    ?? tLObject26 = new TLObject();
                    tLObject26.authorizations = new ArrayList<>();
                    tLObject26.users = new ArrayList<>();
                    tLObject7 = tLObject26;
                }
                return (aic) TLObject.TLdeserialize("account.webAuthorizations", tLObject7, inputSerializedData, i, z);
            case 7:
                if (-513057567 != i) {
                    tLObject8 = null;
                } else {
                    tLObject8 = new TLObject();
                }
                return (fhc) TLObject.TLdeserialize("account.passkeyRegistrationOptions", tLObject8, inputSerializedData, i, z);
            case 8:
                if (-531519848 != i) {
                    tLObject9 = null;
                } else {
                    tLObject9 = new TLObject();
                }
                return (shc) TLObject.TLdeserialize("account.simBindNonce", tLObject9, inputSerializedData, i, z);
            case 9:
                if (i != -478701471) {
                    if (i != -383330754) {
                        if (i != -370148227) {
                            tLObject10 = null;
                        } else {
                            tLObject10 = new TLObject();
                        }
                    } else {
                        tLObject10 = new TLObject();
                    }
                } else {
                    tLObject10 = new TLObject();
                }
                return (hhc) TLObject.TLdeserialize("account.ResetPasswordResult", tLObject10, inputSerializedData, i, z);
            case 10:
                if (326715557 != i) {
                    tLObject11 = null;
                } else {
                    tLObject11 = new TLObject();
                }
                return (kic) TLObject.TLdeserialize("auth.passwordRecovery", tLObject11, inputSerializedData, i, z);
            case 11:
                return glc.a(inputSerializedData, i, z);
            case 12:
                if (-1456996667 != i) {
                    tLObject12 = null;
                } else {
                    ?? tLObject27 = new TLObject();
                    tLObject27.dates = new ArrayList<>();
                    tLObject27.chats = new ArrayList<>();
                    tLObject27.users = new ArrayList<>();
                    tLObject12 = tLObject27;
                }
                return (jmc) TLObject.TLdeserialize("messages.inactiveChats", tLObject12, inputSerializedData, i, z);
            case 13:
                return glc.a(inputSerializedData, i, z);
            case 14:
                if (1103040667 != i) {
                    tLObject13 = null;
                } else {
                    tLObject13 = new TLObject();
                }
                return (a3c) TLObject.TLdeserialize("exportedContactToken", tLObject13, inputSerializedData, i, z);
            case 15:
                if (290452237 != i) {
                    djcVar = null;
                } else {
                    djcVar = new djc();
                }
                return (djc) TLObject.TLdeserialize("contacts.contactBirthdays", djcVar, inputSerializedData, i, z);
            case 16:
                return i3c.a(inputSerializedData, i, z);
            case 17:
                if (415997816 != i) {
                    tLObject14 = null;
                } else {
                    tLObject14 = new TLObject();
                }
                return (ekc) TLObject.TLdeserialize("help.inviteText", tLObject14, inputSerializedData, i, z);
            case 18:
                if (-1910892683 != i) {
                    tLObject15 = null;
                } else {
                    tLObject15 = new TLObject();
                }
                return (b6c) TLObject.TLdeserialize("nearestDc", tLObject15, inputSerializedData, i, z);
            case 19:
                if (398898678 != i) {
                    tLObject16 = null;
                } else {
                    tLObject16 = new TLObject();
                }
                return (pkc) TLObject.TLdeserialize("help.support", tLObject16, inputSerializedData, i, z);
            case 20:
                if (i != -483352705) {
                    if (i != 686618977) {
                        tLObject17 = null;
                    } else {
                        tLObject17 = new TLObject();
                    }
                } else {
                    tLObject17 = new TLObject();
                }
                return (qkc) TLObject.TLdeserialize("help.TermsOfServiceUpdate", tLObject17, inputSerializedData, i, z);
            case 21:
                if (1135897376 != i) {
                    tLObject18 = null;
                } else {
                    tLObject18 = new TLObject();
                }
                return (m2c) TLObject.TLdeserialize("defaultHistoryTTL", tLObject18, inputSerializedData, i, z);
            case 22:
                if (718878489 != i) {
                    tLObject19 = null;
                } else {
                    ?? tLObject28 = new TLObject();
                    tLObject28.filters = new ArrayList<>();
                    tLObject19 = tLObject28;
                }
                return (plc) TLObject.TLdeserialize("messages.dialogFilters", tLObject19, inputSerializedData, i, z);
            case 23:
                if (-1144199998 != i) {
                    tLObject20 = null;
                } else {
                    ?? tLObject29 = new TLObject();
                    tLObject29.rates = new ArrayList<>();
                    tLObject20 = tLObject29;
                }
                return (coc) TLObject.TLdeserialize("payments.currencyRates", tLObject20, inputSerializedData, i, z);
            case 24:
                return l2c.a(inputSerializedData, i, z);
            case 25:
                if (-1696454430 != i) {
                    ppcVar = null;
                } else {
                    ppcVar = new ppc();
                }
                return (ppc) TLObject.TLdeserialize("premium.myBoosts", ppcVar, inputSerializedData, i, z);
            case 26:
                return glc.a(inputSerializedData, i, z);
            case 27:
                if (428373505 != i) {
                    tLObject21 = null;
                } else {
                    tLObject21 = new TLObject();
                }
                return (dqc) TLObject.TLdeserialize("toncenter.streamingUrl", tLObject21, inputSerializedData, i, z);
            default:
                if (-1108800883 != i) {
                    tLObject22 = null;
                } else {
                    tLObject22 = new TLObject();
                }
                return (sqc) TLObject.TLdeserialize("wallet.existingBalance", tLObject22, inputSerializedData, i, z);
        }
    }

    @Override
    public final String getName() {
        switch (this.a) {
            case 0:
                return "account.getAccountTTL";
            case 1:
                return "account.getAutoDownloadSettings";
            case 2:
                return "account.getBusinessChatLinks";
            case 3:
                return "account.getConnectedBots";
            case 4:
                return "account.getContentSettings";
            case 5:
                return "account.getPasskeys";
            case 6:
                return "account.getWebAuthorizations";
            case 7:
                return "account.initPasskeyRegistration";
            case 8:
                return "account.requestSimBindNative";
            case 9:
                return "account.resetPassword";
            case 10:
                return "auth.requestPasswordRecovery";
            case 11:
                return "channels.getGroupsForDiscussion";
            case 12:
                return "channels.getInactiveChannels";
            case 13:
                return "communities.getJoinedCommunities";
            case 14:
                return "contacts.exportContactToken";
            case 15:
                return "contacts.getBirthdays";
            case 16:
                return "feed.getSettings";
            case 17:
                return "help.getInviteText";
            case 18:
                return "help.getNearestDc";
            case 19:
                return "help.getSupport";
            case 20:
                return "help.getTermsOfServiceUpdate";
            case 21:
                return "messages.getDefaultHistoryTTL";
            case 22:
                return "messages.getDialogFilters";
            case 23:
                return "payments.getCurrencyRates";
            case 24:
                return "phone.getCallConfig";
            case 25:
                return "premium.getMyBoosts";
            case 26:
                return "stories.getChatsToSend";
            case 27:
                return "toncenter.getStreamingUrl";
            default:
                return "wallet.getExistingWaltBalance";
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(150761757);
                return;
            case 1:
                outputSerializedData.writeInt32(1457130303);
                return;
            case 2:
                outputSerializedData.writeInt32(1869667809);
                return;
            case 3:
                outputSerializedData.writeInt32(1319421967);
                return;
            case 4:
                outputSerializedData.writeInt32(-1952756306);
                return;
            case 5:
                outputSerializedData.writeInt32(-367063982);
                return;
            case 6:
                outputSerializedData.writeInt32(405695855);
                return;
            case 7:
                outputSerializedData.writeInt32(1117079528);
                return;
            case 8:
                outputSerializedData.writeInt32(1351613444);
                return;
            case 9:
                outputSerializedData.writeInt32(-1828139493);
                return;
            case 10:
                outputSerializedData.writeInt32(-661144474);
                return;
            case 11:
                outputSerializedData.writeInt32(-170208392);
                return;
            case 12:
                outputSerializedData.writeInt32(300429806);
                return;
            case 13:
                outputSerializedData.writeInt32(-1503401936);
                return;
            case 14:
                outputSerializedData.writeInt32(-127582169);
                return;
            case 15:
                outputSerializedData.writeInt32(-621959068);
                return;
            case 16:
                outputSerializedData.writeInt32(-935281209);
                return;
            case 17:
                outputSerializedData.writeInt32(1295590211);
                return;
            case 18:
                outputSerializedData.writeInt32(531836966);
                return;
            case 19:
                outputSerializedData.writeInt32(-1663104819);
                return;
            case 20:
                outputSerializedData.writeInt32(749019089);
                return;
            case 21:
                outputSerializedData.writeInt32(1703637384);
                return;
            case 22:
                outputSerializedData.writeInt32(-271283063);
                return;
            case 23:
                outputSerializedData.writeInt32(-749108248);
                return;
            case 24:
                outputSerializedData.writeInt32(1430593449);
                return;
            case 25:
                outputSerializedData.writeInt32(199719754);
                return;
            case 26:
                outputSerializedData.writeInt32(-1519744160);
                return;
            case 27:
                outputSerializedData.writeInt32(-844143673);
                return;
            default:
                outputSerializedData.writeInt32(1763656544);
                return;
        }
    }
}
