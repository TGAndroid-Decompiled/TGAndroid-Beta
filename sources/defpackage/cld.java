package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class cld implements Vector.TLDeserializer {
    public final byte a;

    public cld(byte b) {
        this.a = b;
    }

    @Override
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject = null;
        TLObject tLObject2 = null;
        TLObject tLObject3 = null;
        TLObject tLObject4 = null;
        TLObject tLObject5 = null;
        switch (this.a) {
            case 0:
                return TL_keyboard.KeyboardInlineButtonRow.TLdeserialize(inputSerializedData, i, z);
            case 1:
                if (2002815875 != i) {
                    int i2 = s5c.a;
                } else {
                    ?? tLObject6 = new TLObject();
                    tLObject6.buttons = new ArrayList<>();
                    tLObject = tLObject6;
                }
                return (s5c) TLObject.TLdeserialize("keyboardButtonRow", tLObject, inputSerializedData, i, z);
            case 2:
                return TLRPC.SecureFile.TLdeserialize(inputSerializedData, i, z);
            case 3:
                if (1170331218 != i) {
                    int i3 = t8c.a;
                } else {
                    tLObject5 = new TLObject();
                }
                return (t8c) TLObject.TLdeserialize("shareThemeBackdropOption", tLObject5, inputSerializedData, i, z);
            case 4:
                return TLRPC.Reaction.TLdeserialize(inputSerializedData, i, z);
            case 5:
                return TLRPC.TL_themeSettings.TLdeserialize(inputSerializedData, i, z);
            case 6:
                return x9c.a(inputSerializedData, i, z);
            case 7:
                return TLRPC.TL_fileHash.TLdeserialize(inputSerializedData, i, z);
            case 8:
                return TLRPC.TL_premiumGiftOption.TLdeserialize(inputSerializedData, i, z);
            case 9:
                return TLRPC.WebPageAttribute.TLdeserialize(inputSerializedData, i, z);
            case 10:
                return TLRPC.EmojiStatus.TLdeserialize(inputSerializedData, i, z);
            case 11:
                return TL_account.WebDomainException.TLdeserialize(inputSerializedData, i, z);
            case 12:
                return d8c.a(inputSerializedData, i, z);
            case 13:
                return TLRPC.TL_secureValue.TLdeserialize(inputSerializedData, i, z);
            case 14:
                int i4 = h8c.a;
                switch (i) {
                    case -2037765467:
                        tLObject4 = new TLObject();
                        break;
                    case -2036501105:
                        tLObject4 = new TLObject();
                        break;
                    case -1592506512:
                        tLObject4 = new TLObject();
                        break;
                    case -449327402:
                        tLObject4 = new TLObject();
                        break;
                    case -391902247:
                        tLObject4 = new TLObject();
                        break;
                    case 12467706:
                        tLObject4 = new TLObject();
                        break;
                    case 878931416:
                        ?? tLObject7 = new TLObject();
                        tLObject7.file_hash = new ArrayList<>();
                        tLObject4 = tLObject7;
                        break;
                    case 1717706985:
                        ?? tLObject8 = new TLObject();
                        tLObject8.file_hash = new ArrayList<>();
                        tLObject4 = tLObject8;
                        break;
                    case 2054162547:
                        tLObject4 = new TLObject();
                        break;
                }
                return (h8c) TLObject.TLdeserialize("SecureValueError", tLObject4, inputSerializedData, i, z);
            case 15:
                return TLRPC.TL_authorization.TLdeserialize(inputSerializedData, i, z);
            case 16:
                return TL_account.inputSimBindDiagnosticSubscription.TLdeserialize(inputSerializedData, i, z);
            case 17:
                return TL_account.inputSimSlot.TLdeserialize(inputSerializedData, i, z);
            case 18:
                return TLRPC.PrivacyRule.TLdeserialize(inputSerializedData, i, z);
            case 19:
                if (2018344464 != i) {
                    int i5 = dic.a;
                } else {
                    tLObject3 = new TLObject();
                }
                return (dic) TLObject.TLdeserialize("agent.providerKey", tLObject3, inputSerializedData, i, z);
            case 20:
                return TL_aicompose.AiComposeTone.TLdeserialize(inputSerializedData, i, z);
            case 21:
                return TLRPC.BotCommand.TLdeserialize(inputSerializedData, i, z);
            case 22:
                int i6 = d3c.a;
                if (i != 1697598577) {
                    if (i != 1810307195) {
                        if (i == 2121511845) {
                            tLObject2 = new TLObject();
                        }
                    } else {
                        tLObject2 = new TLObject();
                    }
                } else {
                    ?? tLObject9 = new TLObject();
                    tLObject9.messages = new ArrayList<>();
                    tLObject2 = tLObject9;
                }
                return (d3c) TLObject.TLdeserialize("FeedItem", tLObject2, inputSerializedData, i, z);
            case 23:
                return TL_feed.InterestCategory.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return TL_iv.PageBlock.TLdeserialize(inputSerializedData, i, z);
            case 25:
                return TLRPC.InputPhoto.TLdeserialize(inputSerializedData, i, z);
            case 26:
                return TL_keyboard.PageButton.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TL_iv.PageListItem.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TL_iv.PageListOrderedItem.TLdeserialize(inputSerializedData, i, z);
            default:
                return TL_iv.pageRelatedArticle.TLdeserialize(inputSerializedData, i, z);
        }
    }
}
