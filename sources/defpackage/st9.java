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
public final class st9 implements on9 {
    public final xt9 a;

    public st9(xt9 xt9Var) {
        this.a = xt9Var;
    }

    @Override
    public final void A() {
        wl0 wl0Var;
        xt9 xt9Var = this.a;
        ut9 ut9Var = xt9Var.E;
        if (ut9Var != null && (wl0Var = xt9Var.y) != null) {
            ((lp9) ut9Var).a.b4(wl0Var, true);
        }
    }

    @Override
    public final void G(CharSequence charSequence) {
        ut9 ut9Var = this.a.E;
        if (ut9Var != null) {
            lp9 lp9Var = (lp9) ut9Var;
            if (charSequence != null && charSequence.length() > 0) {
                lp9Var.a.B4(charSequence.toString());
            }
        }
    }

    @Override
    public final void I(Editable editable) {
        wl0 wl0Var;
        xt9 xt9Var = this.a;
        if (xt9Var.y != null) {
            xt9Var.D(editable);
            xt9Var.K();
            xt9.b(xt9Var.y.b, editable);
            xt9Var.B();
            xt9Var.G();
            int i = 0;
            if (xt9Var.m() && !xt9Var.i()) {
                ((TL_iv.pageBlockBlockquote) xt9Var.y.b).collapsed = false;
            }
            xt9Var.H();
            ut9 ut9Var = xt9Var.E;
            if (ut9Var != null) {
                cq9 cq9Var = ((lp9) ut9Var).a;
                oo9 oo9Var = cq9Var.S3;
                if (oo9Var != null) {
                    oo9Var.g();
                }
                cq9Var.q3.onContentChanged();
            }
            ut9 ut9Var2 = xt9Var.E;
            if (ut9Var2 != null) {
                ((lp9) ut9Var2).a.q3.b(xt9Var, xt9.E(editable.toString()));
            }
            String obj = editable.toString();
            wl0 wl0Var2 = xt9Var.y;
            if (wl0Var2 != null && obj != null && wl0Var2.c == 0 && (wl0Var2.b instanceof TL_iv.pageBlockParagraph) && obj.equals("> ")) {
                i = 6;
            }
            if (i != 0 && xt9Var.E != null) {
                xt9Var.post(new bf4(this, xt9Var.y, i, (byte) 14));
            } else {
                wt9 r = xt9.r(xt9Var.y, editable.toString());
                if (r != null && xt9Var.E != null) {
                    xt9Var.post(new ep9(this, xt9Var.y, r, (byte) 1));
                }
            }
            if (!xt9Var.W && ((wl0Var = xt9Var.y) == null || !(wl0Var.b instanceof TL_iv.pageBlockPullquote))) {
                return;
            }
            xt9Var.invalidate();
        }
    }

    @Override
    public final void M(pn9 pn9Var) {
        int length;
        SpannableStringBuilder spannableStringBuilder;
        boolean z;
        boolean z2;
        byte b;
        int i;
        pn9 editText;
        Editable text;
        xt9 xt9Var = this.a;
        if (xt9Var.E != null && xt9Var.y != null) {
            String obj = pn9Var.getText().toString();
            ((lp9) xt9Var.E).a.q3.b(xt9Var, null);
            String E = xt9.E(obj);
            if (E != null) {
                ArrayList a = xm9.a(E);
                if (!a.isEmpty()) {
                    xt9Var.C((xm9) a.get(0));
                    return;
                }
            }
            int p = xt9.p(pn9Var.getText().toString());
            if (p != 0) {
                ((lp9) xt9Var.E).c(xt9Var.y, p);
                return;
            }
            wt9 q = xt9.q(xt9Var.y, pn9Var.getText().toString());
            if (q != null) {
                ((lp9) xt9Var.E).d(xt9Var.y, q.a, q.b, q.c, q.d, q.e);
            } else if ((xt9Var.y.b instanceof TL_iv.pageBlockPullquote) && xt9Var.f.length() > 0) {
                xt9Var.f();
            } else {
                ut9 ut9Var = xt9Var.E;
                wl0 wl0Var = xt9Var.y;
                cq9 cq9Var = ((lp9) ut9Var).a;
                ArrayList arrayList = cq9Var.y4;
                rhc rhcVar = cq9Var.h3;
                ArrayList arrayList2 = cq9Var.u3;
                int indexOf = arrayList2.indexOf(wl0Var);
                if (indexOf >= 0) {
                    oo9 oo9Var = cq9Var.S3;
                    if (oo9Var != null) {
                        oo9Var.d();
                    }
                    View J1 = cq9Var.J1(wl0Var);
                    boolean z3 = J1 instanceof xt9;
                    if (z3) {
                        pn9 editText2 = ((xt9) J1).getEditText();
                        Editable text2 = editText2.getText();
                        length = editText2.getSelectionEnd();
                        spannableStringBuilder = text2;
                    } else {
                        SpannableStringBuilder z4 = xt9.z(wl0Var.b);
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
                            cq9Var.A4();
                            rhcVar.O(false);
                            oo9 oo9Var2 = cq9Var.S3;
                            if (oo9Var2 != null) {
                                oo9Var2.h();
                            }
                            cq9Var.post(new vo9(cq9Var, wl0Var, (byte) 27));
                            return;
                        } else if (wl0Var.c > 0) {
                            cq9Var.w2(indexOf);
                            cq9Var.A4();
                            rhcVar.O(false);
                            oo9 oo9Var3 = cq9Var.S3;
                            if (oo9Var3 != null) {
                                oo9Var3.h();
                            }
                            cq9Var.post(new vo9(cq9Var, wl0Var, (byte) 28));
                            return;
                        }
                    }
                    CharSequence subSequence = spannableStringBuilder.subSequence(0, length);
                    CharSequence subSequence2 = spannableStringBuilder.subSequence(length, spannableStringBuilder.length());
                    TL_iv.PageBlock pageBlock = wl0Var.b;
                    ArrayList arrayList4 = wl0Var.k;
                    if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                        long a2 = zm9.a();
                        TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) wl0Var.b).caption;
                        if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                            z = true;
                            cq9Var.v3.put(Long.valueOf(a2), richText);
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
                    xt9.b(pageBlock, subSequence);
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    xt9.b(pageblockparagraph, subSequence2);
                    int i2 = wl0Var.d;
                    if (i2 > 0) {
                        i2++;
                    }
                    wl0 wl0Var2 = new wl0(pageblockparagraph, wl0Var.c, i2);
                    wl0Var2.e = wl0Var.e;
                    wl0Var2.k.addAll(arrayList4);
                    int i3 = indexOf + 1;
                    arrayList2.add(i3, wl0Var2);
                    cq9Var.A4();
                    if (z2) {
                        rhcVar.O(false);
                        oo9 oo9Var4 = cq9Var.S3;
                        if (oo9Var4 != null) {
                            oo9Var4.h();
                        }
                        cq9Var.post(new vo9(cq9Var, wl0Var2, (byte) 29));
                        return;
                    }
                    if (z3 && (text = (editText = ((xt9) J1).getEditText()).getText()) != null && length >= 0 && length < text.length()) {
                        editText.j2 = z;
                        text.delete(length, text.length());
                        editText.j2 = false;
                    }
                    rhcVar.T();
                    cq9Var.x4(i3);
                    int indexOf2 = arrayList.indexOf(wl0Var2);
                    if (indexOf2 < 0) {
                        rhcVar.f();
                    } else {
                        if9 itemAnimator = cq9Var.getItemAnimator();
                        cq9Var.setItemAnimator(null);
                        rhcVar.i(indexOf2);
                        if (wl0Var.d > 0 && (i = indexOf2 + 1) < arrayList.size()) {
                            b = 1;
                            rhcVar.m(i, (arrayList.size() - indexOf2) - 1);
                        } else {
                            b = 1;
                        }
                        cq9Var.post(new wo9(cq9Var, itemAnimator, b));
                    }
                    oo9 oo9Var5 = cq9Var.S3;
                    if (oo9Var5 != null) {
                        oo9Var5.h();
                    }
                    cq9Var.post(new fp9(cq9Var, wl0Var2, (byte) 0));
                }
            }
        }
    }

    @Override
    public final boolean O(boolean z) {
        wl0 wl0Var;
        xt9 xt9Var = this.a;
        ut9 ut9Var = xt9Var.E;
        if (ut9Var != null && (wl0Var = xt9Var.y) != null) {
            return ((lp9) ut9Var).a.c4(wl0Var, z);
        }
        return false;
    }

    @Override
    public final void d(pn9 pn9Var) {
        ut9 ut9Var = this.a.E;
        if (ut9Var != null) {
            cq9 cq9Var = ((lp9) ut9Var).a;
            cq9Var.p4(pn9Var);
            cq9Var.q3.j(pn9Var, true);
        }
    }

    @Override
    public final boolean h() {
        xt9 xt9Var = this.a;
        ut9 ut9Var = xt9Var.E;
        if (ut9Var != null && xt9Var.y != null) {
            return ((lp9) ut9Var).a.c5();
        }
        return false;
    }

    @Override
    public final void k(int i, int i2) {
        oo9 oo9Var;
        xt9 xt9Var = this.a;
        ut9 ut9Var = xt9Var.E;
        if (ut9Var != null && xt9Var.y != null && (oo9Var = ((lp9) ut9Var).a.S3) != null) {
            oo9Var.f(i, i2);
        }
    }

    @Override
    public final void n(pn9 pn9Var, int i, int i2) {
        ut9 ut9Var;
        lub textSelectionHelper;
        xt9 xt9Var = this.a;
        if (!xt9Var.G && i != i2 && (ut9Var = xt9Var.E) != null && (textSelectionHelper = ((lp9) ut9Var).a.getTextSelectionHelper()) != null) {
            xt9Var.post(new q01(this, pn9Var, i2, textSelectionHelper, i, (byte) 6));
        }
    }

    @Override
    public final boolean x(pn9 pn9Var) {
        wl0 wl0Var;
        ClipData primaryClip;
        int indexOf;
        xt9 xt9Var = this.a;
        ut9 ut9Var = xt9Var.E;
        if (ut9Var != null && (wl0Var = xt9Var.y) != null) {
            cq9 cq9Var = ((lp9) ut9Var).a;
            ClipboardManager clipboardManager = (ClipboardManager) cq9Var.getContext().getSystemService("clipboard");
            if (clipboardManager != null && clipboardManager.hasPrimaryClip() && (primaryClip = clipboardManager.getPrimaryClip()) != null && primaryClip.getItemCount() != 0 && primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    String htmlText = primaryClip.getItemAt(0).getHtmlText();
                    if (!TextUtils.isEmpty(htmlText)) {
                        HashMap hashMap = new HashMap();
                        try {
                            ArrayList E4 = cq9Var.E4(jq9.z(htmlText, hashMap));
                            if (!E4.isEmpty() && ((E4.size() != 1 || !cq9.I3((wl0) E4.get(0))) && (indexOf = cq9Var.u3.indexOf(wl0Var)) >= 0)) {
                                int max = Math.max(0, Math.min(pn9Var.getSelectionStart(), pn9Var.getSelectionEnd()));
                                boolean S4 = cq9Var.S4(indexOf, indexOf, max, Math.max(max, Math.max(pn9Var.getSelectionStart(), pn9Var.getSelectionEnd())), E4);
                                if (S4 && !hashMap.isEmpty()) {
                                    cq9Var.v3.putAll(hashMap);
                                }
                                return S4;
                            }
                        } catch (Exception e) {
                            lf4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
        return false;
    }

    @Override
    public final boolean z(pn9 pn9Var) {
        wl0 wl0Var;
        xt9 xt9Var = this.a;
        ut9 ut9Var = xt9Var.E;
        if (ut9Var == null || (wl0Var = xt9Var.y) == null) {
            return false;
        }
        return ((lp9) ut9Var).a.b4(wl0Var, false);
    }
}
