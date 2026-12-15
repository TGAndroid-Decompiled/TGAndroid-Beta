package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_iv;
public final class ev9 implements ap9 {
    public final jv9 a;

    public ev9(jv9 jv9Var) {
        this.a = jv9Var;
    }

    @Override
    public final void F1(bp9 bp9Var) {
        int length;
        SpannableStringBuilder spannableStringBuilder;
        boolean z;
        boolean z2;
        byte b;
        int i;
        bp9 editText;
        Editable text;
        jv9 jv9Var = this.a;
        if (jv9Var.E != null && jv9Var.y != null) {
            String obj = bp9Var.getText().toString();
            ((wq9) jv9Var.E).a.q3.b(jv9Var, null);
            String E = jv9.E(obj);
            if (E != null) {
                ArrayList a = io9.a(E);
                if (!a.isEmpty()) {
                    jv9Var.C((io9) a.get(0));
                    return;
                }
            }
            int p = jv9.p(bp9Var.getText().toString());
            if (p != 0) {
                ((wq9) jv9Var.E).c(jv9Var.y, p);
                return;
            }
            iv9 q = jv9.q(jv9Var.y, bp9Var.getText().toString());
            if (q != null) {
                ((wq9) jv9Var.E).d(jv9Var.y, q.a, q.b, q.c, q.d, q.e);
            } else if ((jv9Var.y.b instanceof TL_iv.pageBlockPullquote) && jv9Var.f.length() > 0) {
                jv9Var.f();
            } else {
                gv9 gv9Var = jv9Var.E;
                wl0 wl0Var = jv9Var.y;
                mr9 mr9Var = ((wq9) gv9Var).a;
                ArrayList arrayList = mr9Var.y4;
                vjc vjcVar = mr9Var.h3;
                ArrayList arrayList2 = mr9Var.u3;
                int indexOf = arrayList2.indexOf(wl0Var);
                if (indexOf >= 0) {
                    aq9 aq9Var = mr9Var.S3;
                    if (aq9Var != null) {
                        aq9Var.d();
                    }
                    View J1 = mr9Var.J1(wl0Var);
                    boolean z3 = J1 instanceof jv9;
                    if (z3) {
                        bp9 editText2 = ((jv9) J1).getEditText();
                        Editable text2 = editText2.getText();
                        length = editText2.getSelectionEnd();
                        spannableStringBuilder = text2;
                    } else {
                        SpannableStringBuilder z4 = jv9.z(wl0Var.b);
                        length = z4.length();
                        spannableStringBuilder = z4;
                    }
                    if (length < 0 || length > spannableStringBuilder.length()) {
                        length = spannableStringBuilder.length();
                    }
                    if (spannableStringBuilder.length() == 0) {
                        if (!wl0Var.k.isEmpty()) {
                            ArrayList arrayList3 = wl0Var.k;
                            arrayList3.remove(arrayList3.size() - 1);
                            mr9Var.A4();
                            vjcVar.O(false);
                            aq9 aq9Var2 = mr9Var.S3;
                            if (aq9Var2 != null) {
                                aq9Var2.h();
                            }
                            mr9Var.post(new iq9(mr9Var, wl0Var, (byte) 27));
                            return;
                        } else if (wl0Var.c > 0) {
                            mr9Var.w2(indexOf);
                            mr9Var.A4();
                            vjcVar.O(false);
                            aq9 aq9Var3 = mr9Var.S3;
                            if (aq9Var3 != null) {
                                aq9Var3.h();
                            }
                            mr9Var.post(new iq9(mr9Var, wl0Var, (byte) 28));
                            return;
                        }
                    }
                    CharSequence subSequence = spannableStringBuilder.subSequence(0, length);
                    CharSequence subSequence2 = spannableStringBuilder.subSequence(length, spannableStringBuilder.length());
                    TL_iv.PageBlock pageBlock = wl0Var.b;
                    ArrayList arrayList4 = wl0Var.k;
                    if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                        long a2 = ko9.a();
                        TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) wl0Var.b).caption;
                        if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                            z = true;
                            mr9Var.v3.put(Long.valueOf(a2), richText);
                        } else {
                            z = true;
                        }
                        arrayList4.add(Long.valueOf(a2));
                        pageBlock = new TL_iv.pageBlockParagraph();
                        wl0Var.b = pageBlock;
                        z2 = z;
                    } else {
                        z = true;
                        z2 = false;
                    }
                    jv9.b(pageBlock, subSequence);
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    jv9.b(pageblockparagraph, subSequence2);
                    int i2 = wl0Var.d;
                    if (i2 > 0) {
                        i2++;
                    }
                    wl0 wl0Var2 = new wl0(pageblockparagraph, wl0Var.c, i2);
                    wl0Var2.e = wl0Var.e;
                    wl0Var2.k.addAll(arrayList4);
                    int i3 = indexOf + 1;
                    arrayList2.add(i3, wl0Var2);
                    mr9Var.A4();
                    if (z2) {
                        vjcVar.O(false);
                        aq9 aq9Var4 = mr9Var.S3;
                        if (aq9Var4 != null) {
                            aq9Var4.h();
                        }
                        mr9Var.post(new iq9(mr9Var, wl0Var2, (byte) 29));
                        return;
                    }
                    if (z3 && (text = (editText = ((jv9) J1).getEditText()).getText()) != null && length >= 0 && length < text.length()) {
                        editText.j2 = z;
                        text.delete(length, text.length());
                        editText.j2 = false;
                    }
                    vjcVar.T();
                    mr9Var.x4(i3);
                    int indexOf2 = arrayList.indexOf(wl0Var2);
                    if (indexOf2 < 0) {
                        vjcVar.f();
                    } else {
                        qg9 itemAnimator = mr9Var.getItemAnimator();
                        mr9Var.setItemAnimator(null);
                        vjcVar.i(indexOf2);
                        if (wl0Var.d > 0 && (i = indexOf2 + 1) < arrayList.size()) {
                            b = 1;
                            vjcVar.m(i, (arrayList.size() - indexOf2) - 1);
                        } else {
                            b = 1;
                        }
                        mr9Var.post(new jq9(mr9Var, itemAnimator, b));
                    }
                    aq9 aq9Var5 = mr9Var.S3;
                    if (aq9Var5 != null) {
                        aq9Var5.h();
                    }
                    mr9Var.post(new rq9(mr9Var, wl0Var2, (byte) 0));
                }
            }
        }
    }

    @Override
    public final void I(bp9 bp9Var, int i, int i2) {
        gv9 gv9Var;
        jwb textSelectionHelper;
        jv9 jv9Var = this.a;
        if (!jv9Var.G && i != i2 && (gv9Var = jv9Var.E) != null && (textSelectionHelper = ((wq9) gv9Var).a.getTextSelectionHelper()) != null) {
            jv9Var.post(new q01(this, bp9Var, i2, textSelectionHelper, i, (byte) 6));
        }
    }

    @Override
    public final boolean O1(boolean z) {
        wl0 wl0Var;
        jv9 jv9Var = this.a;
        gv9 gv9Var = jv9Var.E;
        if (gv9Var != null && (wl0Var = jv9Var.y) != null) {
            return ((wq9) gv9Var).a.c4(wl0Var, z);
        }
        return false;
    }

    @Override
    public final boolean U(bp9 bp9Var) {
        wl0 wl0Var;
        ClipData primaryClip;
        int indexOf;
        jv9 jv9Var = this.a;
        gv9 gv9Var = jv9Var.E;
        if (gv9Var != null && (wl0Var = jv9Var.y) != null) {
            mr9 mr9Var = ((wq9) gv9Var).a;
            ClipboardManager clipboardManager = (ClipboardManager) mr9Var.getContext().getSystemService("clipboard");
            if (clipboardManager != null && clipboardManager.hasPrimaryClip() && (primaryClip = clipboardManager.getPrimaryClip()) != null && primaryClip.getItemCount() != 0 && primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    String htmlText = primaryClip.getItemAt(0).getHtmlText();
                    if (!TextUtils.isEmpty(htmlText)) {
                        HashMap hashMap = new HashMap();
                        try {
                            ArrayList E4 = mr9Var.E4(tr9.z(htmlText, hashMap));
                            if (!E4.isEmpty() && ((E4.size() != 1 || !mr9.I3((wl0) E4.get(0))) && (indexOf = mr9Var.u3.indexOf(wl0Var)) >= 0)) {
                                int max = Math.max(0, Math.min(bp9Var.getSelectionStart(), bp9Var.getSelectionEnd()));
                                boolean S4 = mr9Var.S4(indexOf, indexOf, max, Math.max(max, Math.max(bp9Var.getSelectionStart(), bp9Var.getSelectionEnd())), E4);
                                if (S4 && !hashMap.isEmpty()) {
                                    mr9Var.v3.putAll(hashMap);
                                }
                                return S4;
                            }
                        } catch (Exception e) {
                            cg4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
        return false;
    }

    @Override
    public final void U0(CharSequence charSequence) {
        gv9 gv9Var = this.a.E;
        if (gv9Var != null) {
            wq9 wq9Var = (wq9) gv9Var;
            if (charSequence != null && charSequence.length() > 0) {
                wq9Var.a.B4(charSequence.toString());
            }
        }
    }

    @Override
    public final void d(bp9 bp9Var) {
        gv9 gv9Var = this.a.E;
        if (gv9Var != null) {
            mr9 mr9Var = ((wq9) gv9Var).a;
            mr9Var.p4(bp9Var);
            mr9Var.q3.r(bp9Var, true);
        }
    }

    @Override
    public final boolean l() {
        jv9 jv9Var = this.a;
        gv9 gv9Var = jv9Var.E;
        if (gv9Var != null && jv9Var.y != null) {
            return ((wq9) gv9Var).a.c5();
        }
        return false;
    }

    @Override
    public final void l1(Editable editable) {
        wl0 wl0Var;
        jv9 jv9Var = this.a;
        if (jv9Var.y != null) {
            jv9Var.D(editable);
            jv9Var.K();
            jv9.b(jv9Var.y.b, editable);
            jv9Var.B();
            jv9Var.G();
            int i = 0;
            if (jv9Var.m() && !jv9Var.i()) {
                ((TL_iv.pageBlockBlockquote) jv9Var.y.b).collapsed = false;
            }
            jv9Var.H();
            gv9 gv9Var = jv9Var.E;
            if (gv9Var != null) {
                mr9 mr9Var = ((wq9) gv9Var).a;
                aq9 aq9Var = mr9Var.S3;
                if (aq9Var != null) {
                    aq9Var.g();
                }
                mr9Var.q3.onContentChanged();
            }
            gv9 gv9Var2 = jv9Var.E;
            if (gv9Var2 != null) {
                ((wq9) gv9Var2).a.q3.b(jv9Var, jv9.E(editable.toString()));
            }
            String obj = editable.toString();
            wl0 wl0Var2 = jv9Var.y;
            if (wl0Var2 != null && obj != null && wl0Var2.c == 0 && (wl0Var2.b instanceof TL_iv.pageBlockParagraph) && obj.equals("> ")) {
                i = 6;
            }
            if (i != 0 && jv9Var.E != null) {
                jv9Var.post(new sf4(this, jv9Var.y, i, (byte) 14));
            } else {
                iv9 r = jv9.r(jv9Var.y, editable.toString());
                if (r != null && jv9Var.E != null) {
                    jv9Var.post(new hq9(this, jv9Var.y, r, (byte) 3));
                }
            }
            if (!jv9Var.W && ((wl0Var = jv9Var.y) == null || !(wl0Var.b instanceof TL_iv.pageBlockPullquote))) {
                return;
            }
            jv9Var.invalidate();
        }
    }

    @Override
    public final boolean s0(bp9 bp9Var) {
        wl0 wl0Var;
        jv9 jv9Var = this.a;
        gv9 gv9Var = jv9Var.E;
        if (gv9Var == null || (wl0Var = jv9Var.y) == null) {
            return false;
        }
        return ((wq9) gv9Var).a.b4(wl0Var, false);
    }

    @Override
    public final void v0() {
        wl0 wl0Var;
        jv9 jv9Var = this.a;
        gv9 gv9Var = jv9Var.E;
        if (gv9Var != null && (wl0Var = jv9Var.y) != null) {
            ((wq9) gv9Var).a.b4(wl0Var, true);
        }
    }

    @Override
    public final void z(int i, int i2) {
        aq9 aq9Var;
        jv9 jv9Var = this.a;
        gv9 gv9Var = jv9Var.E;
        if (gv9Var != null && jv9Var.y != null && (aq9Var = ((wq9) gv9Var).a.S3) != null) {
            aq9Var.f(i, i2);
        }
    }
}
