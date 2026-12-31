package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class fac extends TLObject {
    public gac action;
    public int date;
    public int destroyTime;
    public long destroyTimeMillis;
    public long dialog_id;
    public int edit_date;
    public boolean edit_hide;
    public long effect;
    public int ephemeralAnchorMsgId;
    public long ephemeralReceiverBotId;
    public long errorAllowedPriceStars;
    public long errorNewPriceStars;
    public int expire_date;
    public uxb factcheck;
    public int flags;
    public int flags2;
    public int forwards;
    public int from_boosts_applied;
    public bnc from_id;
    public String from_rank;
    public boolean from_scheduled;
    public jfc fwd_from;
    public long grouped_id;
    public bnc guestchat_via_from;
    public int id;
    public boolean invert_media;
    public boolean isThreadMessage;
    public int layer;
    public boolean legacy;
    public mfc media;
    public boolean media_unread;
    public boolean mentioned;
    public String message;
    public boolean noforwards;
    public boolean offline;
    public String originalLanguage;
    public boolean out;
    public long paid_message_stars;
    public boolean paid_suggested_post_stars;
    public boolean paid_suggested_post_ton;
    public HashMap<String, String> params;
    public bnc peer_id;
    public boolean pinned;
    public SparseArray<String> pollMediaAttachPaths;
    public boolean post;
    public String post_author;
    public boolean preTranscriptionLayout;
    public boolean premiumEffectWasPlayed;
    public i5c quick_reply_shortcut;
    public int quick_reply_shortcut_id;
    public long random_id;
    public ygc reactions;
    public boolean reactions_are_possible;
    public int realId;
    public fhc replies;
    public fac replyMessage;
    public e0d replyStory;
    public TLRPC.ReplyMarkup reply_markup;
    public ihc reply_to;
    public int report_delivery_until_date;
    public int reqId;
    public trc rich_message;
    public bnc saved_peer_id;
    public int schedule_repeat_period;
    public int seq_in;
    public int seq_out;
    public boolean silent;
    public b1d suggested_post;
    public boolean summarizedOpen;
    public TLRPC.TL_textWithEntities summaryText;
    public String summary_from_language;
    public boolean transcribed;
    public ArrayList<z1d> transcription_timestamps;
    public ccf translatedPoll;
    public trc translatedRichMessage;
    public String translatedSummaryLanguage;
    public TLRPC.TL_textWithEntities translatedSummaryText;
    public TLRPC.TL_textWithEntities translatedText;
    public String translatedToLanguage;
    public TLRPC.TL_textWithEntities translatedVoiceTranscription;
    public int ttl;
    public int ttl_period;
    public boolean unread;
    public long via_bot_id;
    public String via_bot_name;
    public long via_business_bot_id;
    public String videoSpeechLanguage;
    public boolean video_processing_pending;
    public int views;
    public String voiceTranscription;
    public boolean voiceTranscriptionExpanded;
    public boolean voiceTranscriptionFinal;
    public boolean voiceTranscriptionForce;
    public long voiceTranscriptionId;
    public boolean voiceTranscriptionLocal;
    public boolean voiceTranscriptionOpen;
    public boolean voiceTranscriptionRated;
    public int[] voiceTranscriptionWords;
    public boolean welcomeTemplateFirst;
    public boolean with_my_score;
    public ArrayList<fec> entities = new ArrayList<>();
    public ArrayList<rrc> restriction_reason = new ArrayList<>();
    public int send_state = 0;
    public int fwd_msg_id = 0;
    public String attachPath = "";
    public int local_id = 0;
    public int stickerVerified = 1;
    public int translatedUntranslatedStart = -1;

    public static fac TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        fac facVar;
        switch (i) {
            case -2082087340:
                facVar = new fac();
                break;
            case -2049520670:
                facVar = new fac();
                break;
            case -1868117372:
                facVar = new fac();
                break;
            case -1864508399:
                facVar = new TLRPC.TL_message_layer72();
                break;
            case -1808510398:
                facVar = new fac();
                break;
            case -1779470549:
                facVar = new fac();
                break;
            case -1761756183:
                facVar = new fac();
                break;
            case -1743401272:
                facVar = new fac();
                break;
            case -1665888023:
                facVar = new fac();
                break;
            case -1642487306:
                facVar = new xhc((byte) 0);
                break;
            case -1618124613:
                facVar = new TLRPC.TL_messageService_old();
                break;
            case -1553471722:
                facVar = new TLRPC.TL_messageForwarded_old2();
                break;
            case -1502839044:
                facVar = new fac();
                break;
            case -1481959023:
                facVar = new TLRPC.TL_message_old3();
                break;
            case -1188071729:
                facVar = new fac();
                break;
            case -1125940270:
                facVar = new fac();
                break;
            case -1109353426:
                facVar = new fac();
                break;
            case -1066691065:
                facVar = new xhc((byte) 4);
                break;
            case -1063525281:
                facVar = new TLRPC.TL_message_layer68();
                break;
            case -1023016155:
                facVar = new TLRPC.TL_message_old4();
                break;
            case -913120932:
                facVar = new TLRPC.TL_message_layer47();
                break;
            case -741178048:
                facVar = new xhc((byte) 3);
                break;
            case -356721331:
                facVar = new fac();
                break;
            case -260565816:
                facVar = new TLRPC.TL_message_old5();
                break;
            case -117332866:
                facVar = new fac();
                break;
            case 99903492:
                facVar = new TLRPC.TL_messageForwarded_old();
                break;
            case 495384334:
                facVar = new TLRPC.TL_messageService_old2();
                break;
            case 508332649:
                facVar = new fac();
                break;
            case 585853626:
                facVar = new TLRPC.TL_message_old();
                break;
            case 592953125:
                facVar = new fac();
                break;
            case 678405636:
                facVar = new xhc((byte) 1);
                break;
            case 721967202:
                facVar = new xhc((byte) 2);
                break;
            case 736885382:
                facVar = new TLRPC.TL_message_old6();
                break;
            case 940666592:
                facVar = new fac();
                break;
            case 988112002:
                facVar = new fac();
                break;
            case 1157215293:
                facVar = new TLRPC.TL_message_layer104();
                break;
            case 1160515173:
                facVar = new TLRPC.TL_message_layer117();
                break;
            case 1431655928:
                facVar = new TLRPC.TL_message_secret_old();
                break;
            case 1431655929:
                facVar = new TLRPC.TL_message_secret_layer72();
                break;
            case 1431655930:
                facVar = new TLRPC.TL_message_secret();
                break;
            case 1450613171:
                facVar = new TLRPC.TL_message_old2();
                break;
            case 1487813065:
                facVar = new fac();
                break;
            case 1537633299:
                facVar = new TLRPC.TL_message_old7();
                break;
            case 1979759059:
                facVar = new fac();
                facVar.preTranscriptionLayout = true;
                break;
            case 1992213009:
                facVar = new fac();
                break;
            case 2055212554:
                facVar = new fac();
                break;
            default:
                facVar = null;
                break;
        }
        fac facVar2 = (fac) TLObject.TLdeserialize("Message", facVar, inputSerializedData, i, z);
        if (facVar2 != null) {
            if ((facVar2 instanceof uhc) && (facVar2.flags & 1) == 0) {
                facVar2.peer_id = new TLObject();
            }
            if (facVar2.from_id == null) {
                if (facVar2.id < 0 && facVar2.random_id == 0) {
                    facVar2.from_id = new TLObject();
                    return facVar2;
                }
                facVar2.from_id = facVar2.peer_id;
            }
        }
        return facVar2;
    }
}
