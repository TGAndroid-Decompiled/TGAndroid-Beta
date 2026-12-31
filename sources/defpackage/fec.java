package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.json.TLJsonBuilder;
import org.telegram.tgnet.json.TLJsonParser;
public abstract class fec extends TLObject implements TLJsonBuilder.Serializable, TLJsonParser.Deserializable {
    public boolean collapsed;
    public int flags;
    public String language;
    public int length;
    public int offset;
    public String url;

    public static fec TLJsonDeserialize(TLJsonParser tLJsonParser) {
        ?? r0;
        String readString = tLJsonParser.readString("_", "");
        readString.getClass();
        char c = 65535;
        switch (readString.hashCode()) {
            case -1731928199:
                if (readString.equals("messageEntityPre")) {
                    c = 0;
                    break;
                }
                break;
            case -1731923387:
                if (readString.equals("messageEntityUrl")) {
                    c = 1;
                    break;
                }
                break;
            case -1686171154:
                if (readString.equals("messageEntityBotCommand")) {
                    c = 2;
                    break;
                }
                break;
            case -1567478056:
                if (readString.equals("messageEntityTextUrl")) {
                    c = 3;
                    break;
                }
                break;
            case -629418598:
                if (readString.equals("messageEntityItalic")) {
                    c = 4;
                    break;
                }
                break;
            case -598493813:
                if (readString.equals("messageEntityTonAddress")) {
                    c = 5;
                    break;
                }
                break;
            case -572457365:
                if (readString.equals("messageEntityMentionName")) {
                    c = 6;
                    break;
                }
                break;
            case -434471392:
                if (readString.equals("messageEntityUnknown")) {
                    c = 7;
                    break;
                }
                break;
            case -342623460:
                if (readString.equals("messageEntityStrike")) {
                    c = '\b';
                    break;
                }
                break;
            case 405366109:
                if (readString.equals("messageEntityCashtag")) {
                    c = '\t';
                    break;
                }
                break;
            case 545648608:
                if (readString.equals("messageEntityFormattedDate")) {
                    c = '\n';
                    break;
                }
                break;
            case 547917218:
                if (readString.equals("messageEntityHashtag")) {
                    c = 11;
                    break;
                }
                break;
            case 800714688:
                if (readString.equals("messageEntityMention")) {
                    c = '\f';
                    break;
                }
                break;
            case 1207008034:
                if (readString.equals("messageEntityUnderline")) {
                    c = '\r';
                    break;
                }
                break;
            case 1305443450:
                if (readString.equals("messageEntityDiffDelete")) {
                    c = 14;
                    break;
                }
                break;
            case 1358075333:
                if (readString.equals("messageEntityDiffReplace")) {
                    c = 15;
                    break;
                }
                break;
            case 1457109384:
                if (readString.equals("messageEntityDiffInsert")) {
                    c = 16;
                    break;
                }
                break;
            case 1836851321:
                if (readString.equals("messageEntityBlockquote")) {
                    c = 17;
                    break;
                }
                break;
            case 1856469547:
                if (readString.equals("messageEntityCustomEmoji")) {
                    c = 18;
                    break;
                }
                break;
            case 2054003442:
                if (readString.equals("messageEntityEmail")) {
                    c = 19;
                    break;
                }
                break;
            case 2064026820:
                if (readString.equals("messageEntityPhone")) {
                    c = 20;
                    break;
                }
                break;
            case 2091769942:
                if (readString.equals("messageEntityBankCard")) {
                    c = 21;
                    break;
                }
                break;
            case 2144381039:
                if (readString.equals("messageEntityBold")) {
                    c = 22;
                    break;
                }
                break;
            case 2144410583:
                if (readString.equals("messageEntityCode")) {
                    c = 23;
                    break;
                }
                break;
            case 2146288536:
                if (readString.equals("messageEntitySpoiler")) {
                    c = 24;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                r0 = new TLObject();
                break;
            case 1:
                r0 = new TLObject();
                break;
            case 2:
                r0 = new TLObject();
                break;
            case 3:
                r0 = new TLObject();
                break;
            case 4:
                r0 = new TLObject();
                break;
            case 5:
                r0 = new TLObject();
                break;
            case 6:
                r0 = new TLObject();
                break;
            case 7:
                r0 = new TLObject();
                break;
            case '\b':
                r0 = new TLObject();
                break;
            case '\t':
                r0 = new TLObject();
                break;
            case '\n':
                r0 = new TLObject();
                break;
            case 11:
                r0 = new TLObject();
                break;
            case '\f':
                r0 = new TLObject();
                break;
            case '\r':
                r0 = new TLObject();
                break;
            case 14:
                r0 = new TLObject();
                break;
            case 15:
                r0 = new TLObject();
                break;
            case 16:
                r0 = new TLObject();
                break;
            case 17:
                r0 = new TLObject();
                break;
            case 18:
                r0 = new TLObject();
                break;
            case 19:
                r0 = new TLObject();
                break;
            case 20:
                r0 = new TLObject();
                break;
            case 21:
                r0 = new TLObject();
                break;
            case 22:
                r0 = new TLObject();
                break;
            case 23:
                r0 = new TLObject();
                break;
            case 24:
                r0 = new TLObject();
                break;
            default:
                r0 = 0;
                break;
        }
        return (fec) TLJsonParser.deserialize(r0, tLJsonParser);
    }

    public static fec TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -2106619040:
                tLObject = new TLObject();
                break;
            case -1874147385:
                tLObject = new TLObject();
                break;
            case -1687559349:
                tLObject = new TLObject();
                break;
            case -1672577397:
                tLObject = new TLObject();
                break;
            case -1148011883:
                tLObject = new TLObject();
                break;
            case -1117713463:
                tLObject = new TLObject();
                break;
            case -1090087980:
                tLObject = new TLObject();
                break;
            case -960371289:
                tLObject = new TLObject();
                break;
            case -925956616:
                tLObject = new TLObject();
                break;
            case -595914432:
                tLObject = new TLObject();
                break;
            case -238245204:
                tLObject = new TLObject();
                break;
            case -100378723:
                tLObject = new TLObject();
                break;
            case -39075891:
                tLObject = new TLObject();
                break;
            case 34469328:
                tLObject = new TLRPC.TL_messageEntityBlockquote_layer180();
                break;
            case 106086853:
                tLObject = new TLObject();
                break;
            case 546203849:
                tLObject = new TLObject();
                break;
            case 681706865:
                tLObject = new TLObject();
                break;
            case 852137487:
                tLObject = new TLObject();
                break;
            case 892193368:
                tLObject = new TLRPC.TL_messageEntityMentionName_layer131();
                break;
            case 1280209983:
                tLObject = new TLObject();
                break;
            case 1692693954:
                tLObject = new TLObject();
                break;
            case 1827637959:
                tLObject = new TLObject();
                break;
            case 1859134776:
                tLObject = new TLObject();
                break;
            case 1868782349:
                tLObject = new TLObject();
                break;
            case 1903653142:
                tLObject = new TLObject();
                break;
            case 1938967520:
                tLObject = new TLObject();
                break;
            case 1981704948:
                tLObject = new TLObject();
                break;
            case 1990644519:
                tLObject = new TLObject();
                break;
            default:
                tLObject = null;
                break;
        }
        return (fec) TLObject.TLdeserialize("MessageEntity", tLObject, inputSerializedData, i, z);
    }
}
