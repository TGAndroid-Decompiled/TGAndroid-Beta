package defpackage;

import android.os.Build;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public abstract class px2 {
    public static SpannableStringBuilder a(String str) {
        Spanned fromHtml;
        boolean z;
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                fromHtml = Html.fromHtml("<inject>" + str + "</inject>", 63, null, new nx2(new wii((byte) 16)));
            } else {
                fromHtml = Html.fromHtml("<inject>" + str + "</inject>", null, new nx2(new wii((byte) 16)));
            }
            if (fromHtml == null) {
                return null;
            }
            Object[] spans = fromHtml.getSpans(0, fromHtml.length(), Object.class);
            ArrayList arrayList = new ArrayList(spans.length);
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : spans) {
                int spanStart = fromHtml.getSpanStart(obj);
                int spanEnd = fromHtml.getSpanEnd(obj);
                if (obj instanceof StyleSpan) {
                    int style = ((StyleSpan) obj).getStyle();
                    if ((style & 1) > 0) {
                        ?? tLObject = new TLObject();
                        tLObject.offset = spanStart;
                        tLObject.length = spanEnd - spanStart;
                        arrayList.add(tLObject);
                    }
                    if ((style & 2) > 0) {
                        ?? tLObject2 = new TLObject();
                        tLObject2.offset = spanStart;
                        tLObject2.length = spanEnd - spanStart;
                        arrayList.add(tLObject2);
                    }
                } else if (obj instanceof UnderlineSpan) {
                    ?? tLObject3 = new TLObject();
                    tLObject3.offset = spanStart;
                    tLObject3.length = spanEnd - spanStart;
                    arrayList.add(tLObject3);
                } else if (obj instanceof StrikethroughSpan) {
                    ?? tLObject4 = new TLObject();
                    tLObject4.offset = spanStart;
                    tLObject4.length = spanEnd - spanStart;
                    arrayList.add(tLObject4);
                } else if (obj instanceof ox2) {
                    ox2 ox2Var = (ox2) obj;
                    byte b = ox2Var.a;
                    if (b == 0) {
                        ?? tLObject5 = new TLObject();
                        tLObject5.offset = spanStart;
                        tLObject5.length = spanEnd - spanStart;
                        arrayList.add(tLObject5);
                    } else if (b == 1) {
                        if (!TextUtils.isEmpty(ox2Var.b)) {
                            arrayList2.add(ox2Var);
                        } else {
                            ?? tLObject6 = new TLObject();
                            tLObject6.offset = spanStart;
                            tLObject6.length = spanEnd - spanStart;
                            arrayList.add(tLObject6);
                        }
                    } else if (b == 2 || b == 3) {
                        arrayList3.add(ox2Var);
                    }
                } else if (obj instanceof pn) {
                    ?? tLObject7 = new TLObject();
                    pn pnVar = (pn) obj;
                    tLObject7.document_id = pnVar.documentId;
                    tLObject7.document = pnVar.document;
                    tLObject7.offset = spanStart;
                    tLObject7.length = spanEnd - spanStart;
                    arrayList.add(tLObject7);
                }
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fromHtml.toString());
            cw6.j(arrayList, spannableStringBuilder, spannableStringBuilder, -1);
            for (Object obj2 : spans) {
                if (obj2 instanceof URLSpan) {
                    int spanStart2 = fromHtml.getSpanStart(obj2);
                    int spanEnd2 = fromHtml.getSpanEnd(obj2);
                    String charSequence = fromHtml.subSequence(spanStart2, spanEnd2).toString();
                    String url = ((URLSpan) obj2).getURL();
                    if (charSequence.equals(url)) {
                        spannableStringBuilder.setSpan(new URLSpan(url), spanStart2, spanEnd2, 33);
                    } else {
                        spannableStringBuilder.setSpan(new gff(url, null), spanStart2, spanEnd2, 33);
                    }
                }
            }
            cw6.a(arrayList, spannableStringBuilder, null);
            for (int i = 0; i < arrayList2.size(); i++) {
                ox2 ox2Var2 = (ox2) arrayList2.get(i);
                int spanStart3 = fromHtml.getSpanStart(ox2Var2);
                int spanEnd3 = fromHtml.getSpanEnd(ox2Var2);
                spannableStringBuilder.setSpan(new qk2(ox2Var2.b, spannableStringBuilder.subSequence(spanStart3, spanEnd3).toString(), true), spanStart3, spanEnd3, 33);
            }
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                ox2 ox2Var3 = (ox2) arrayList3.get(i2);
                int spanStart4 = fromHtml.getSpanStart(ox2Var3);
                int spanEnd4 = fromHtml.getSpanEnd(ox2Var3);
                if (ox2Var3.a == 3) {
                    z = true;
                } else {
                    z = false;
                }
                q69.e(spannableStringBuilder, spanStart4, spanEnd4, z);
            }
            return spannableStringBuilder;
        } catch (Exception e) {
            qe4.e("Html.fromHtml", e);
            return null;
        }
    }
}
