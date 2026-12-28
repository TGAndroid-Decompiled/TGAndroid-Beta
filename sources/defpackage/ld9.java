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
public abstract class ld9 {
    public static void a(dqb dqbVar, LinkedHashMap linkedHashMap, ArrayList arrayList, SpannableStringBuilder spannableStringBuilder, ja2 ja2Var, Paint.FontMetricsInt fontMetricsInt) {
        TLRPC.Document document = dqbVar.activate_animation;
        long j = document.id;
        nn e = e(document, Long.valueOf(j), fontMetricsInt);
        linkedHashMap.put(Long.valueOf(j), e);
        arrayList.add(Long.valueOf(j));
        SpannableString spannableString = new SpannableString(dqbVar.reaction);
        spannableString.setSpan(e, 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        if (ja2Var != null) {
            ja2Var.w(Long.valueOf(j), false);
        }
    }

    public static void b(TLRPC.Reaction reaction, TLRPC.Reaction reaction2, dsc dscVar) {
        if (dscVar != null) {
            int i = 0;
            boolean z = false;
            while (i < dscVar.reactions.size()) {
                TLRPC.ReactionCount reactionCount = dscVar.reactions.get(i);
                if (reaction != null && d(reactionCount.reaction, reaction)) {
                    int i2 = reactionCount.count - 1;
                    reactionCount.count = i2;
                    if (i2 <= 0) {
                        dscVar.reactions.remove(i);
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
                dscVar.reactions.add(tL_reactionCount);
            }
        }
    }

    public static boolean c(TLRPC.Reaction reaction, id9 id9Var) {
        if ((reaction instanceof TLRPC.TL_reactionEmoji) && id9Var.g == 0 && TextUtils.equals(((TLRPC.TL_reactionEmoji) reaction).emoticon, id9Var.f)) {
            return true;
        }
        if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
            long j = id9Var.g;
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

    public static void f(long j, int i, ahd ahdVar) {
        e R = LaunchActivity.R();
        if (R != null && ahdVar != null) {
            gb6 gb6Var = new gb6(21, b6f.w0, R.getResourceProvider(), R.getContext(), R);
            gb6Var.L2 = i;
            gb6Var.m1(ahdVar, true);
            gb6Var.o1(j);
            gb6Var.K2 = new kd9(R, j);
            gb6Var.show();
        }
    }
}
