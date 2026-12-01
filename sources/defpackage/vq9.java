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
public final class vq9 implements sk9 {
    public final ar9 a;

    public vq9(ar9 ar9Var) {
        this.a = ar9Var;
    }

    @Override
    public final boolean H(tk9 tk9Var) {
        xk0 xk0Var;
        ar9 ar9Var = this.a;
        xq9 xq9Var = ar9Var.E;
        if (xq9Var == null || (xk0Var = ar9Var.y) == null) {
            return false;
        }
        return ((om9) xq9Var).a.a4(xk0Var, false);
    }

    @Override
    public final void I() {
        xk0 xk0Var;
        ar9 ar9Var = this.a;
        xq9 xq9Var = ar9Var.E;
        if (xq9Var != null && (xk0Var = ar9Var.y) != null) {
            ((om9) xq9Var).a.a4(xk0Var, true);
        }
    }

    @Override
    public final void P(CharSequence charSequence) {
        xq9 xq9Var = this.a.E;
        if (xq9Var != null) {
            om9 om9Var = (om9) xq9Var;
            if (charSequence != null && charSequence.length() > 0) {
                om9Var.a.A4(charSequence.toString());
            }
        }
    }

    @Override
    public final void T(Editable editable) {
        xk0 xk0Var;
        ar9 ar9Var = this.a;
        if (ar9Var.y != null) {
            ar9Var.D(editable);
            ar9Var.K();
            ar9.b(ar9Var.y.b, editable);
            ar9Var.B();
            ar9Var.G();
            int i = 0;
            if (ar9Var.m() && !ar9Var.i()) {
                ((TL_iv.pageBlockBlockquote) ar9Var.y.b).collapsed = false;
            }
            ar9Var.H();
            xq9 xq9Var = ar9Var.E;
            if (xq9Var != null) {
                en9 en9Var = ((om9) xq9Var).a;
                rl9 rl9Var = en9Var.R3;
                if (rl9Var != null) {
                    rl9Var.g();
                }
                en9Var.p3.onContentChanged();
            }
            xq9 xq9Var2 = ar9Var.E;
            if (xq9Var2 != null) {
                ((om9) xq9Var2).a.p3.b(ar9Var, ar9.E(editable.toString()));
            }
            String obj = editable.toString();
            xk0 xk0Var2 = ar9Var.y;
            if (xk0Var2 != null && obj != null && xk0Var2.c == 0 && (xk0Var2.b instanceof TL_iv.pageBlockParagraph) && obj.equals("> ")) {
                i = 6;
            }
            if (i != 0 && ar9Var.E != null) {
                ar9Var.post(new pd4(this, ar9Var.y, i, (byte) 14));
            } else {
                zq9 r = ar9.r(ar9Var.y, editable.toString());
                if (r != null && ar9Var.E != null) {
                    ar9Var.post(new ma8(this, ar9Var.y, r, (byte) 28));
                }
            }
            if (!ar9Var.W && ((xk0Var = ar9Var.y) == null || !(xk0Var.b instanceof TL_iv.pageBlockPullquote))) {
                return;
            }
            ar9Var.invalidate();
        }
    }

    @Override
    public final void W(tk9 tk9Var) {
        int length;
        SpannableStringBuilder spannableStringBuilder;
        boolean z;
        boolean z2;
        byte b;
        int i;
        tk9 editText;
        Editable text;
        ar9 ar9Var = this.a;
        if (ar9Var.E != null && ar9Var.y != null) {
            String obj = tk9Var.getText().toString();
            ((om9) ar9Var.E).a.p3.b(ar9Var, null);
            String E = ar9.E(obj);
            if (E != null) {
                ArrayList a = bk9.a(E);
                if (!a.isEmpty()) {
                    ar9Var.C((bk9) a.get(0));
                    return;
                }
            }
            int p = ar9.p(tk9Var.getText().toString());
            if (p != 0) {
                ((om9) ar9Var.E).c(ar9Var.y, p);
                return;
            }
            zq9 q = ar9.q(ar9Var.y, tk9Var.getText().toString());
            if (q != null) {
                ((om9) ar9Var.E).d(ar9Var.y, q.a, q.b, q.c, q.d, q.e);
            } else if ((ar9Var.y.b instanceof TL_iv.pageBlockPullquote) && ar9Var.f.length() > 0) {
                ar9Var.f();
            } else {
                xq9 xq9Var = ar9Var.E;
                xk0 xk0Var = ar9Var.y;
                en9 en9Var = ((om9) xq9Var).a;
                ArrayList arrayList = en9Var.x4;
                lec lecVar = en9Var.g3;
                ArrayList arrayList2 = en9Var.t3;
                int indexOf = arrayList2.indexOf(xk0Var);
                if (indexOf >= 0) {
                    rl9 rl9Var = en9Var.R3;
                    if (rl9Var != null) {
                        rl9Var.d();
                    }
                    View I1 = en9Var.I1(xk0Var);
                    boolean z3 = I1 instanceof ar9;
                    if (z3) {
                        tk9 editText2 = ((ar9) I1).getEditText();
                        Editable text2 = editText2.getText();
                        length = editText2.getSelectionEnd();
                        spannableStringBuilder = text2;
                    } else {
                        SpannableStringBuilder z4 = ar9.z(xk0Var.b);
                        length = z4.length();
                        spannableStringBuilder = z4;
                    }
                    if (length < 0 || length > spannableStringBuilder.length()) {
                        length = spannableStringBuilder.length();
                    }
                    if (spannableStringBuilder.length() == 0) {
                        if (!xk0Var.k.isEmpty()) {
                            ArrayList arrayList3 = xk0Var.k;
                            arrayList3.remove(arrayList3.size() - 1);
                            en9Var.z4();
                            lecVar.O(false);
                            rl9 rl9Var2 = en9Var.R3;
                            if (rl9Var2 != null) {
                                rl9Var2.h();
                            }
                            en9Var.post(new yl9(en9Var, xk0Var, (byte) 27));
                            return;
                        } else if (xk0Var.c > 0) {
                            en9Var.v2(indexOf);
                            en9Var.z4();
                            lecVar.O(false);
                            rl9 rl9Var3 = en9Var.R3;
                            if (rl9Var3 != null) {
                                rl9Var3.h();
                            }
                            en9Var.post(new yl9(en9Var, xk0Var, (byte) 28));
                            return;
                        }
                    }
                    CharSequence subSequence = spannableStringBuilder.subSequence(0, length);
                    CharSequence subSequence2 = spannableStringBuilder.subSequence(length, spannableStringBuilder.length());
                    TL_iv.PageBlock pageBlock = xk0Var.b;
                    ArrayList arrayList4 = xk0Var.k;
                    if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                        long a2 = dk9.a();
                        TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) xk0Var.b).caption;
                        if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                            z = true;
                            en9Var.u3.put(Long.valueOf(a2), richText);
                        } else {
                            z = true;
                        }
                        arrayList4.add(Long.valueOf(a2));
                        pageBlock = new TL_iv.pageBlockParagraph();
                        xk0Var.b = pageBlock;
                        z2 = z;
                    } else {
                        z = true;
                        z2 = false;
                    }
                    ar9.b(pageBlock, subSequence);
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    ar9.b(pageblockparagraph, subSequence2);
                    int i2 = xk0Var.d;
                    if (i2 > 0) {
                        i2++;
                    }
                    xk0 xk0Var2 = new xk0(pageblockparagraph, xk0Var.c, i2);
                    xk0Var2.e = xk0Var.e;
                    xk0Var2.k.addAll(arrayList4);
                    int i3 = indexOf + 1;
                    arrayList2.add(i3, xk0Var2);
                    en9Var.z4();
                    if (z2) {
                        lecVar.O(false);
                        rl9 rl9Var4 = en9Var.R3;
                        if (rl9Var4 != null) {
                            rl9Var4.h();
                        }
                        en9Var.post(new yl9(en9Var, xk0Var2, (byte) 29));
                        return;
                    }
                    if (z3 && (text = (editText = ((ar9) I1).getEditText()).getText()) != null && length >= 0 && length < text.length()) {
                        editText.j2 = z;
                        text.delete(length, text.length());
                        editText.j2 = false;
                    }
                    lecVar.T();
                    en9Var.w4(i3);
                    int indexOf2 = arrayList.indexOf(xk0Var2);
                    if (indexOf2 < 0) {
                        lecVar.f();
                    } else {
                        dc9 itemAnimator = en9Var.getItemAnimator();
                        en9Var.setItemAnimator(null);
                        lecVar.i(indexOf2);
                        if (xk0Var.d > 0 && (i = indexOf2 + 1) < arrayList.size()) {
                            b = 1;
                            lecVar.l(i, (arrayList.size() - indexOf2) - 1);
                        } else {
                            b = 1;
                        }
                        en9Var.post(new zl9(en9Var, itemAnimator, b));
                    }
                    rl9 rl9Var5 = en9Var.R3;
                    if (rl9Var5 != null) {
                        rl9Var5.h();
                    }
                    en9Var.post(new im9(en9Var, xk0Var2, (byte) 0));
                }
            }
        }
    }

    @Override
    public final boolean Y(boolean z) {
        xk0 xk0Var;
        ar9 ar9Var = this.a;
        xq9 xq9Var = ar9Var.E;
        if (xq9Var != null && (xk0Var = ar9Var.y) != null) {
            return ((om9) xq9Var).a.b4(xk0Var, z);
        }
        return false;
    }

    @Override
    public final void e(tk9 tk9Var) {
        xq9 xq9Var = this.a.E;
        if (xq9Var != null) {
            en9 en9Var = ((om9) xq9Var).a;
            en9Var.o4(tk9Var);
            en9Var.p3.g(tk9Var, true);
        }
    }

    @Override
    public final boolean h() {
        ar9 ar9Var = this.a;
        xq9 xq9Var = ar9Var.E;
        if (xq9Var != null && ar9Var.y != null) {
            return ((om9) xq9Var).a.b5();
        }
        return false;
    }

    @Override
    public final void m(int i, int i2) {
        rl9 rl9Var;
        ar9 ar9Var = this.a;
        xq9 xq9Var = ar9Var.E;
        if (xq9Var != null && ar9Var.y != null && (rl9Var = ((om9) xq9Var).a.R3) != null) {
            rl9Var.f(i, i2);
        }
    }

    @Override
    public final void u(tk9 tk9Var, int i, int i2) {
        xq9 xq9Var;
        brb textSelectionHelper;
        ar9 ar9Var = this.a;
        if (!ar9Var.G && i != i2 && (xq9Var = ar9Var.E) != null && (textSelectionHelper = ((om9) xq9Var).a.getTextSelectionHelper()) != null) {
            ar9Var.post(new tz0(this, tk9Var, i2, textSelectionHelper, i, (byte) 6));
        }
    }

    @Override
    public final boolean z(tk9 tk9Var) {
        xk0 xk0Var;
        ClipData primaryClip;
        int indexOf;
        ar9 ar9Var = this.a;
        xq9 xq9Var = ar9Var.E;
        if (xq9Var != null && (xk0Var = ar9Var.y) != null) {
            en9 en9Var = ((om9) xq9Var).a;
            ClipboardManager clipboardManager = (ClipboardManager) en9Var.getContext().getSystemService("clipboard");
            if (clipboardManager != null && clipboardManager.hasPrimaryClip() && (primaryClip = clipboardManager.getPrimaryClip()) != null && primaryClip.getItemCount() != 0 && primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    String htmlText = primaryClip.getItemAt(0).getHtmlText();
                    if (!TextUtils.isEmpty(htmlText)) {
                        HashMap hashMap = new HashMap();
                        try {
                            ArrayList D4 = en9Var.D4(ln9.z(htmlText, hashMap));
                            if (!D4.isEmpty() && ((D4.size() != 1 || !en9.H3((xk0) D4.get(0))) && (indexOf = en9Var.t3.indexOf(xk0Var)) >= 0)) {
                                int max = Math.max(0, Math.min(tk9Var.getSelectionStart(), tk9Var.getSelectionEnd()));
                                boolean R4 = en9Var.R4(indexOf, indexOf, max, Math.max(max, Math.max(tk9Var.getSelectionStart(), tk9Var.getSelectionEnd())), D4);
                                if (R4 && !hashMap.isEmpty()) {
                                    en9Var.u3.putAll(hashMap);
                                }
                                return R4;
                            }
                        } catch (Exception e) {
                            zd4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
        return false;
    }
}
