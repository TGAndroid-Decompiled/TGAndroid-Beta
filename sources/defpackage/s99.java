package defpackage;

import android.graphics.Paint;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public abstract class s99 {
    public static void a(blb blbVar, LinkedHashMap linkedHashMap, ArrayList arrayList, SpannableStringBuilder spannableStringBuilder, d92 d92Var, Paint.FontMetricsInt fontMetricsInt) {
        TLRPC.Document document = blbVar.activate_animation;
        long j = document.id;
        pn e = e(document, Long.valueOf(j), fontMetricsInt);
        linkedHashMap.put(Long.valueOf(j), e);
        arrayList.add(Long.valueOf(j));
        SpannableString spannableString = new SpannableString(blbVar.reaction);
        spannableString.setSpan(e, 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        if (d92Var != null) {
            d92Var.w(Long.valueOf(j), false);
        }
    }

    public static void b(qqc qqcVar, qqc qqcVar2, x0d x0dVar) {
        if (x0dVar != null) {
            int i = 0;
            boolean z = false;
            while (i < x0dVar.reactions.size()) {
                rqc rqcVar = x0dVar.reactions.get(i);
                if (qqcVar != null && d(rqcVar.reaction, qqcVar)) {
                    int i2 = rqcVar.count - 1;
                    rqcVar.count = i2;
                    if (i2 <= 0) {
                        x0dVar.reactions.remove(i);
                        i--;
                        i++;
                    }
                }
                if (qqcVar2 != null && d(rqcVar.reaction, qqcVar2)) {
                    rqcVar.count++;
                    z = true;
                }
                i++;
            }
            if (!z) {
                ?? tLObject = new TLObject();
                tLObject.count = 1;
                tLObject.reaction = qqcVar2;
                x0dVar.reactions.add(tLObject);
            }
        }
    }

    public static boolean c(qqc qqcVar, p99 p99Var) {
        if ((qqcVar instanceof vqc) && p99Var.g == 0 && TextUtils.equals(((vqc) qqcVar).emoticon, p99Var.f)) {
            return true;
        }
        if (qqcVar instanceof uqc) {
            long j = p99Var.g;
            if (j != 0 && ((uqc) qqcVar).document_id == j) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean d(qqc qqcVar, qqc qqcVar2) {
        if ((qqcVar instanceof vqc) && (qqcVar2 instanceof vqc) && TextUtils.equals(((vqc) qqcVar).emoticon, ((vqc) qqcVar2).emoticon)) {
            return true;
        }
        if ((qqcVar instanceof uqc) && (qqcVar2 instanceof uqc) && ((uqc) qqcVar).document_id == ((uqc) qqcVar2).document_id) {
            return true;
        }
        return false;
    }

    public static pn e(TLRPC.Document document, Long l, Paint.FontMetricsInt fontMetricsInt) {
        pn pnVar;
        if (document != null) {
            pnVar = new pn(document.id, 1.0f, fontMetricsInt);
            pnVar.document = document;
        } else {
            pnVar = new pn(l.longValue(), 1.0f, fontMetricsInt);
        }
        pnVar.cacheType = en.f();
        return pnVar;
    }

    public static void f(long j, int i, osd osdVar) {
        e R = LaunchActivity.R();
        if (R != null && osdVar != null) {
            z76 z76Var = new z76(21, zhf.w0, R.getResourceProvider(), R.getContext(), R);
            z76Var.L2 = i;
            z76Var.m1(osdVar, true);
            z76Var.o1(j);
            z76Var.K2 = new r99(R, j);
            z76Var.show();
        }
    }
}
