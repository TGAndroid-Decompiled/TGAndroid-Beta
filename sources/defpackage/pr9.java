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
public final class pr9 implements ml9 {
    public final ur9 a;

    public pr9(ur9 ur9Var) {
        this.a = ur9Var;
    }

    @Override
    public final boolean F(nl9 nl9Var) {
        kl0 kl0Var;
        ur9 ur9Var = this.a;
        rr9 rr9Var = ur9Var.E;
        if (rr9Var == null || (kl0Var = ur9Var.y) == null) {
            return false;
        }
        return ((hn9) rr9Var).a.b4(kl0Var, false);
    }

    @Override
    public final void G() {
        kl0 kl0Var;
        ur9 ur9Var = this.a;
        rr9 rr9Var = ur9Var.E;
        if (rr9Var != null && (kl0Var = ur9Var.y) != null) {
            ((hn9) rr9Var).a.b4(kl0Var, true);
        }
    }

    @Override
    public final void M(CharSequence charSequence) {
        rr9 rr9Var = this.a.E;
        if (rr9Var != null) {
            hn9 hn9Var = (hn9) rr9Var;
            if (charSequence != null && charSequence.length() > 0) {
                hn9Var.a.B4(charSequence.toString());
            }
        }
    }

    @Override
    public final void O(Editable editable) {
        kl0 kl0Var;
        ur9 ur9Var = this.a;
        if (ur9Var.y != null) {
            ur9Var.D(editable);
            ur9Var.K();
            ur9.b(ur9Var.y.b, editable);
            ur9Var.B();
            ur9Var.G();
            int i = 0;
            if (ur9Var.m() && !ur9Var.i()) {
                ((TL_iv.pageBlockBlockquote) ur9Var.y.b).collapsed = false;
            }
            ur9Var.H();
            rr9 rr9Var = ur9Var.E;
            if (rr9Var != null) {
                xn9 xn9Var = ((hn9) rr9Var).a;
                lm9 lm9Var = xn9Var.R3;
                if (lm9Var != null) {
                    lm9Var.g();
                }
                xn9Var.p3.onContentChanged();
            }
            rr9 rr9Var2 = ur9Var.E;
            if (rr9Var2 != null) {
                ((hn9) rr9Var2).a.p3.b(ur9Var, ur9.E(editable.toString()));
            }
            String obj = editable.toString();
            kl0 kl0Var2 = ur9Var.y;
            if (kl0Var2 != null && obj != null && kl0Var2.c == 0 && (kl0Var2.b instanceof TL_iv.pageBlockParagraph) && obj.equals("> ")) {
                i = 6;
            }
            if (i != 0 && ur9Var.E != null) {
                ur9Var.post(new le4(this, ur9Var.y, i, (byte) 14));
            } else {
                tr9 r = ur9.r(ur9Var.y, editable.toString());
                if (r != null && ur9Var.E != null) {
                    ur9Var.post(new bb8(this, ur9Var.y, r, (byte) 29));
                }
            }
            if (!ur9Var.W && ((kl0Var = ur9Var.y) == null || !(kl0Var.b instanceof TL_iv.pageBlockPullquote))) {
                return;
            }
            ur9Var.invalidate();
        }
    }

    @Override
    public final void P(nl9 nl9Var) {
        int length;
        SpannableStringBuilder spannableStringBuilder;
        boolean z;
        boolean z2;
        byte b;
        int i;
        nl9 editText;
        Editable text;
        ur9 ur9Var = this.a;
        if (ur9Var.E != null && ur9Var.y != null) {
            String obj = nl9Var.getText().toString();
            ((hn9) ur9Var.E).a.p3.b(ur9Var, null);
            String E = ur9.E(obj);
            if (E != null) {
                ArrayList a = vk9.a(E);
                if (!a.isEmpty()) {
                    ur9Var.C((vk9) a.get(0));
                    return;
                }
            }
            int p = ur9.p(nl9Var.getText().toString());
            if (p != 0) {
                ((hn9) ur9Var.E).c(ur9Var.y, p);
                return;
            }
            tr9 q = ur9.q(ur9Var.y, nl9Var.getText().toString());
            if (q != null) {
                ((hn9) ur9Var.E).d(ur9Var.y, q.a, q.b, q.c, q.d, q.e);
            } else if ((ur9Var.y.b instanceof TL_iv.pageBlockPullquote) && ur9Var.f.length() > 0) {
                ur9Var.f();
            } else {
                rr9 rr9Var = ur9Var.E;
                kl0 kl0Var = ur9Var.y;
                xn9 xn9Var = ((hn9) rr9Var).a;
                ArrayList arrayList = xn9Var.x4;
                lfc lfcVar = xn9Var.g3;
                ArrayList arrayList2 = xn9Var.t3;
                int indexOf = arrayList2.indexOf(kl0Var);
                if (indexOf >= 0) {
                    lm9 lm9Var = xn9Var.R3;
                    if (lm9Var != null) {
                        lm9Var.d();
                    }
                    View J1 = xn9Var.J1(kl0Var);
                    boolean z3 = J1 instanceof ur9;
                    if (z3) {
                        nl9 editText2 = ((ur9) J1).getEditText();
                        Editable text2 = editText2.getText();
                        length = editText2.getSelectionEnd();
                        spannableStringBuilder = text2;
                    } else {
                        SpannableStringBuilder z4 = ur9.z(kl0Var.b);
                        length = z4.length();
                        spannableStringBuilder = z4;
                    }
                    if (length < 0 || length > spannableStringBuilder.length()) {
                        length = spannableStringBuilder.length();
                    }
                    if (spannableStringBuilder.length() == 0) {
                        if (!kl0Var.k.isEmpty()) {
                            ArrayList arrayList3 = kl0Var.k;
                            arrayList3.remove(arrayList3.size() - 1);
                            xn9Var.A4();
                            lfcVar.O(false);
                            lm9 lm9Var2 = xn9Var.R3;
                            if (lm9Var2 != null) {
                                lm9Var2.h();
                            }
                            xn9Var.post(new sm9(xn9Var, kl0Var, (byte) 27));
                            return;
                        } else if (kl0Var.c > 0) {
                            xn9Var.w2(indexOf);
                            xn9Var.A4();
                            lfcVar.O(false);
                            lm9 lm9Var3 = xn9Var.R3;
                            if (lm9Var3 != null) {
                                lm9Var3.h();
                            }
                            xn9Var.post(new sm9(xn9Var, kl0Var, (byte) 28));
                            return;
                        }
                    }
                    CharSequence subSequence = spannableStringBuilder.subSequence(0, length);
                    CharSequence subSequence2 = spannableStringBuilder.subSequence(length, spannableStringBuilder.length());
                    TL_iv.PageBlock pageBlock = kl0Var.b;
                    ArrayList arrayList4 = kl0Var.k;
                    if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                        long a2 = xk9.a();
                        TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) kl0Var.b).caption;
                        if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                            z = true;
                            xn9Var.u3.put(Long.valueOf(a2), richText);
                        } else {
                            z = true;
                        }
                        arrayList4.add(Long.valueOf(a2));
                        pageBlock = new TL_iv.pageBlockParagraph();
                        kl0Var.b = pageBlock;
                        z2 = z;
                    } else {
                        z = true;
                        z2 = false;
                    }
                    ur9.b(pageBlock, subSequence);
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    ur9.b(pageblockparagraph, subSequence2);
                    int i2 = kl0Var.d;
                    if (i2 > 0) {
                        i2++;
                    }
                    kl0 kl0Var2 = new kl0(pageblockparagraph, kl0Var.c, i2);
                    kl0Var2.e = kl0Var.e;
                    kl0Var2.k.addAll(arrayList4);
                    int i3 = indexOf + 1;
                    arrayList2.add(i3, kl0Var2);
                    xn9Var.A4();
                    if (z2) {
                        lfcVar.O(false);
                        lm9 lm9Var4 = xn9Var.R3;
                        if (lm9Var4 != null) {
                            lm9Var4.h();
                        }
                        xn9Var.post(new sm9(xn9Var, kl0Var2, (byte) 29));
                        return;
                    }
                    if (z3 && (text = (editText = ((ur9) J1).getEditText()).getText()) != null && length >= 0 && length < text.length()) {
                        editText.j2 = z;
                        text.delete(length, text.length());
                        editText.j2 = false;
                    }
                    lfcVar.T();
                    xn9Var.x4(i3);
                    int indexOf2 = arrayList.indexOf(kl0Var2);
                    if (indexOf2 < 0) {
                        lfcVar.f();
                    } else {
                        xc9 itemAnimator = xn9Var.getItemAnimator();
                        xn9Var.setItemAnimator(null);
                        lfcVar.i(indexOf2);
                        if (kl0Var.d > 0 && (i = indexOf2 + 1) < arrayList.size()) {
                            b = 1;
                            lfcVar.m(i, (arrayList.size() - indexOf2) - 1);
                        } else {
                            b = 1;
                        }
                        xn9Var.post(new tm9(xn9Var, itemAnimator, b));
                    }
                    lm9 lm9Var5 = xn9Var.R3;
                    if (lm9Var5 != null) {
                        lm9Var5.h();
                    }
                    xn9Var.post(new cn9(xn9Var, kl0Var2, (byte) 0));
                }
            }
        }
    }

    @Override
    public final boolean S(boolean z) {
        kl0 kl0Var;
        ur9 ur9Var = this.a;
        rr9 rr9Var = ur9Var.E;
        if (rr9Var != null && (kl0Var = ur9Var.y) != null) {
            return ((hn9) rr9Var).a.c4(kl0Var, z);
        }
        return false;
    }

    @Override
    public final void e(nl9 nl9Var) {
        rr9 rr9Var = this.a.E;
        if (rr9Var != null) {
            xn9 xn9Var = ((hn9) rr9Var).a;
            xn9Var.p4(nl9Var);
            xn9Var.p3.g(nl9Var, true);
        }
    }

    @Override
    public final boolean h() {
        ur9 ur9Var = this.a;
        rr9 rr9Var = ur9Var.E;
        if (rr9Var != null && ur9Var.y != null) {
            return ((hn9) rr9Var).a.c5();
        }
        return false;
    }

    @Override
    public final void p(int i, int i2) {
        lm9 lm9Var;
        ur9 ur9Var = this.a;
        rr9 rr9Var = ur9Var.E;
        if (rr9Var != null && ur9Var.y != null && (lm9Var = ((hn9) rr9Var).a.R3) != null) {
            lm9Var.f(i, i2);
        }
    }

    @Override
    public final void s(nl9 nl9Var, int i, int i2) {
        rr9 rr9Var;
        zrb textSelectionHelper;
        ur9 ur9Var = this.a;
        if (!ur9Var.G && i != i2 && (rr9Var = ur9Var.E) != null && (textSelectionHelper = ((hn9) rr9Var).a.getTextSelectionHelper()) != null) {
            ur9Var.post(new g01(this, nl9Var, i2, textSelectionHelper, i, (byte) 6));
        }
    }

    @Override
    public final boolean z(nl9 nl9Var) {
        kl0 kl0Var;
        ClipData primaryClip;
        int indexOf;
        ur9 ur9Var = this.a;
        rr9 rr9Var = ur9Var.E;
        if (rr9Var != null && (kl0Var = ur9Var.y) != null) {
            xn9 xn9Var = ((hn9) rr9Var).a;
            ClipboardManager clipboardManager = (ClipboardManager) xn9Var.getContext().getSystemService("clipboard");
            if (clipboardManager != null && clipboardManager.hasPrimaryClip() && (primaryClip = clipboardManager.getPrimaryClip()) != null && primaryClip.getItemCount() != 0 && primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    String htmlText = primaryClip.getItemAt(0).getHtmlText();
                    if (!TextUtils.isEmpty(htmlText)) {
                        HashMap hashMap = new HashMap();
                        try {
                            ArrayList E4 = xn9Var.E4(eo9.z(htmlText, hashMap));
                            if (!E4.isEmpty() && ((E4.size() != 1 || !xn9.I3((kl0) E4.get(0))) && (indexOf = xn9Var.t3.indexOf(kl0Var)) >= 0)) {
                                int max = Math.max(0, Math.min(nl9Var.getSelectionStart(), nl9Var.getSelectionEnd()));
                                boolean S4 = xn9Var.S4(indexOf, indexOf, max, Math.max(max, Math.max(nl9Var.getSelectionStart(), nl9Var.getSelectionEnd())), E4);
                                if (S4 && !hashMap.isEmpty()) {
                                    xn9Var.u3.putAll(hashMap);
                                }
                                return S4;
                            }
                        } catch (Exception e) {
                            ve4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
        return false;
    }
}
