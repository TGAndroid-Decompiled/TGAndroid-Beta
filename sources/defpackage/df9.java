package defpackage;

import android.graphics.Paint;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public abstract class df9 {
    public static void a(lsb lsbVar, LinkedHashMap linkedHashMap, ArrayList arrayList, SpannableStringBuilder spannableStringBuilder, ka2 ka2Var, Paint.FontMetricsInt fontMetricsInt) {
        TLRPC.Document document = lsbVar.activate_animation;
        long j = document.id;
        nn e = e(document, Long.valueOf(j), fontMetricsInt);
        linkedHashMap.put(Long.valueOf(j), e);
        arrayList.add(Long.valueOf(j));
        SpannableString spannableString = new SpannableString(lsbVar.reaction);
        spannableString.setSpan(e, 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        if (ka2Var != null) {
            ka2Var.w(Long.valueOf(j), false);
        }
    }

    public static void b(TLRPC.Reaction reaction, TLRPC.Reaction reaction2, vuc vucVar) {
        if (vucVar != null) {
            int i = 0;
            boolean z = false;
            while (i < vucVar.reactions.size()) {
                TLRPC.ReactionCount reactionCount = vucVar.reactions.get(i);
                if (reaction != null && d(reactionCount.reaction, reaction)) {
                    int i2 = reactionCount.count - 1;
                    reactionCount.count = i2;
                    if (i2 <= 0) {
                        vucVar.reactions.remove(i);
                        i--;
                        i++;
                    }
                }
                if (reaction2 != null && d(reactionCount.reaction, reaction2)) {
                    reactionCount.count++;
                    z = true;
                }
                i++;
            }
            if (!z) {
                TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                tL_reactionCount.count = 1;
                tL_reactionCount.reaction = reaction2;
                vucVar.reactions.add(tL_reactionCount);
            }
        }
    }

    public static boolean c(TLRPC.Reaction reaction, af9 af9Var) {
        if ((reaction instanceof TLRPC.TL_reactionEmoji) && af9Var.g == 0 && TextUtils.equals(((TLRPC.TL_reactionEmoji) reaction).emoticon, af9Var.f)) {
            return true;
        }
        if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
            long j = af9Var.g;
            if (j != 0 && ((TLRPC.TL_reactionCustomEmoji) reaction).document_id == j) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean d(TLRPC.Reaction reaction, TLRPC.Reaction reaction2) {
        if ((reaction instanceof TLRPC.TL_reactionEmoji) && (reaction2 instanceof TLRPC.TL_reactionEmoji) && TextUtils.equals(((TLRPC.TL_reactionEmoji) reaction).emoticon, ((TLRPC.TL_reactionEmoji) reaction2).emoticon)) {
            return true;
        }
        if ((reaction instanceof TLRPC.TL_reactionCustomEmoji) && (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) && ((TLRPC.TL_reactionCustomEmoji) reaction).document_id == ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id) {
            return true;
        }
        return false;
    }

    public static nn e(TLRPC.Document document, Long l, Paint.FontMetricsInt fontMetricsInt) {
        nn nnVar;
        if (document != null) {
            nnVar = new nn(document.id, 1.0f, fontMetricsInt);
            nnVar.document = document;
        } else {
            nnVar = new nn(l.longValue(), 1.0f, fontMetricsInt);
        }
        nnVar.cacheType = cn.f();
        return nnVar;
    }

    public static void f(long j, int i, ujd ujdVar) {
        e R = LaunchActivity.R();
        if (R != null && ujdVar != null) {
            kb6 kb6Var = new kb6(21, t9f.w0, R.getResourceProvider(), R.getContext(), R);
            kb6Var.L2 = i;
            kb6Var.m1(ujdVar, true);
            kb6Var.o1(j);
            kb6Var.K2 = new cf9(R, j);
            kb6Var.show();
        }
    }
}
