package defpackage;

import org.telegram.tgnet.NativeByteBuffer;
public abstract class a77 {
    public static void a(fac facVar, thc thcVar) {
        thcVar.voiceTranscription = facVar.voiceTranscription;
        thcVar.voiceTranscriptionOpen = facVar.voiceTranscriptionOpen;
        thcVar.voiceTranscriptionFinal = facVar.voiceTranscriptionFinal;
        thcVar.voiceTranscriptionForce = facVar.voiceTranscriptionForce;
        thcVar.voiceTranscriptionRated = facVar.voiceTranscriptionRated;
        thcVar.voiceTranscriptionId = facVar.voiceTranscriptionId;
        thcVar.voiceTranscriptionLocal = facVar.voiceTranscriptionLocal;
        thcVar.voiceTranscriptionWords = facVar.voiceTranscriptionWords;
        thcVar.voiceTranscriptionExpanded = facVar.voiceTranscriptionExpanded;
        thcVar.premiumEffectWasPlayed = facVar.premiumEffectWasPlayed;
        thcVar.originalLanguage = facVar.originalLanguage;
        thcVar.videoSpeechLanguage = facVar.videoSpeechLanguage;
        thcVar.translatedToLanguage = facVar.translatedToLanguage;
        thcVar.translatedPoll = facVar.translatedPoll;
        thcVar.translatedText = facVar.translatedText;
        thcVar.translatedRichMessage = facVar.translatedRichMessage;
        thcVar.errorAllowedPriceStars = facVar.errorAllowedPriceStars;
        thcVar.errorNewPriceStars = facVar.errorNewPriceStars;
        thcVar.translatedVoiceTranscription = facVar.translatedVoiceTranscription;
        thcVar.summarizedOpen = facVar.summarizedOpen;
        thcVar.summaryText = facVar.summaryText;
        thcVar.translatedSummaryText = facVar.translatedSummaryText;
        thcVar.translatedSummaryLanguage = facVar.translatedSummaryLanguage;
    }

    public static void b(fac facVar, NativeByteBuffer nativeByteBuffer) {
        if (nativeByteBuffer == null) {
            return;
        }
        int readInt32 = nativeByteBuffer.readInt32(true);
        if (readInt32 == 1) {
            new z67(facVar).readParams(nativeByteBuffer, true);
        } else {
            tk4.h(loa.k(readInt32, "can't read params version = "));
        }
    }

    public static NativeByteBuffer c(fac facVar) {
        gac gacVar = facVar.action;
        if ((!(gacVar instanceof xbc) || !((xbc) gacVar).comment_encrypted_preparing) && facVar.voiceTranscription == null && facVar.translatedVoiceTranscription == null && !facVar.voiceTranscriptionOpen && !facVar.summarizedOpen && facVar.summaryText == null && facVar.translatedSummaryLanguage == null && facVar.translatedSummaryText == null && !facVar.voiceTranscriptionFinal && !facVar.voiceTranscriptionRated && !facVar.voiceTranscriptionForce && facVar.voiceTranscriptionId == 0 && !facVar.voiceTranscriptionLocal && facVar.voiceTranscriptionWords == null && !facVar.voiceTranscriptionExpanded && !facVar.premiumEffectWasPlayed && facVar.originalLanguage == null && facVar.videoSpeechLanguage == null && facVar.translatedToLanguage == null && facVar.translatedPoll == null && facVar.translatedText == null && facVar.translatedRichMessage == null && facVar.errorAllowedPriceStars == 0 && facVar.errorNewPriceStars == 0) {
            return null;
        }
        z67 z67Var = new z67(facVar);
        try {
            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(z67Var.getObjectSize());
            z67Var.serializeToStream(nativeByteBuffer);
            return nativeByteBuffer;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
