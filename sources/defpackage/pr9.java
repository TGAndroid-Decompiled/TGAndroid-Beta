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
        jl0 jl0Var;
        ur9 ur9Var = this.a;
        rr9 rr9Var = ur9Var.E;
        if (rr9Var == null || (jl0Var = ur9Var.y) == null) {
            return false;
        }
        return ((in9) rr9Var).a.b4(jl0Var, false);
    }

    @Override
    public final void G() {
        jl0 jl0Var;
        ur9 ur9Var = this.a;
        rr9 rr9Var = ur9Var.E;
        if (rr9Var != null && (jl0Var = ur9Var.y) != null) {
            ((in9) rr9Var).a.b4(jl0Var, true);
        }
    }

    @Override
    public final void M(CharSequence charSequence) {
        rr9 rr9Var = this.a.E;
        if (rr9Var != null) {
            in9 in9Var = (in9) rr9Var;
            if (charSequence != null && charSequence.length() > 0) {
                in9Var.a.B4(charSequence.toString());
            }
        }
    }

    @Override
    public final void O(Editable editable) {
        jl0 jl0Var;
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
                yn9 yn9Var = ((in9) rr9Var).a;
                lm9 lm9Var = yn9Var.R3;
                if (lm9Var != null) {
                    lm9Var.g();
                }
                yn9Var.p3.onContentChanged();
            }
            rr9 rr9Var2 = ur9Var.E;
            if (rr9Var2 != null) {
                ((in9) rr9Var2).a.p3.b(ur9Var, ur9.E(editable.toString()));
            }
            String obj = editable.toString();
            jl0 jl0Var2 = ur9Var.y;
            if (jl0Var2 != null && obj != null && jl0Var2.c == 0 && (jl0Var2.b instanceof TL_iv.pageBlockParagraph) && obj.equals("> ")) {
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
            if (!ur9Var.W && ((jl0Var = ur9Var.y) == null || !(jl0Var.b instanceof TL_iv.pageBlockPullquote))) {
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
            ((in9) ur9Var.E).a.p3.b(ur9Var, null);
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
                ((in9) ur9Var.E).c(ur9Var.y, p);
                return;
            }
            tr9 q = ur9.q(ur9Var.y, nl9Var.getText().toString());
            if (q != null) {
                ((in9) ur9Var.E).d(ur9Var.y, q.a, q.b, q.c, q.d, q.e);
            } else if ((ur9Var.y.b instanceof TL_iv.pageBlockPullquote) && ur9Var.f.length() > 0) {
                ur9Var.f();
            } else {
                rr9 rr9Var = ur9Var.E;
                jl0 jl0Var = ur9Var.y;
                yn9 yn9Var = ((in9) rr9Var).a;
                ArrayList arrayList = yn9Var.x4;
                lfc lfcVar = yn9Var.g3;
                ArrayList arrayList2 = yn9Var.t3;
                int indexOf = arrayList2.indexOf(jl0Var);
                if (indexOf >= 0) {
                    lm9 lm9Var = yn9Var.R3;
                    if (lm9Var != null) {
                        lm9Var.d();
                    }
                    View J1 = yn9Var.J1(jl0Var);
                    boolean z3 = J1 instanceof ur9;
                    if (z3) {
                        nl9 editText2 = ((ur9) J1).getEditText();
                        Editable text2 = editText2.getText();
                        length = editText2.getSelectionEnd();
                        spannableStringBuilder = text2;
                    } else {
                        SpannableStringBuilder z4 = ur9.z(jl0Var.b);
                        length = z4.length();
                        spannableStringBuilder = z4;
                    }
                    if (length < 0 || length > spannableStringBuilder.length()) {
                        length = spannableStringBuilder.length();
                    }
                    if (spannableStringBuilder.length() == 0) {
                        if (!jl0Var.k.isEmpty()) {
                            ArrayList arrayList3 = jl0Var.k;
                            arrayList3.remove(arrayList3.size() - 1);
                            yn9Var.A4();
                            lfcVar.O(false);
                            lm9 lm9Var2 = yn9Var.R3;
                            if (lm9Var2 != null) {
                                lm9Var2.h();
                            }
                            yn9Var.post(new sm9(yn9Var, jl0Var, (byte) 27));
                            return;
                        } else if (jl0Var.c > 0) {
                            yn9Var.w2(indexOf);
                            yn9Var.A4();
                            lfcVar.O(false);
                            lm9 lm9Var3 = yn9Var.R3;
                            if (lm9Var3 != null) {
                                lm9Var3.h();
                            }
                            yn9Var.post(new sm9(yn9Var, jl0Var, (byte) 28));
                            return;
                        }
                    }
                    CharSequence subSequence = spannableStringBuilder.subSequence(0, length);
                    CharSequence subSequence2 = spannableStringBuilder.subSequence(length, spannableStringBuilder.length());
                    TL_iv.PageBlock pageBlock = jl0Var.b;
                    ArrayList arrayList4 = jl0Var.k;
                    if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                        long a2 = xk9.a();
                        TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) jl0Var.b).caption;
                        if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                            z = true;
                            yn9Var.u3.put(Long.valueOf(a2), richText);
                        } else {
                            z = true;
                        }
                        arrayList4.add(Long.valueOf(a2));
                        pageBlock = new TL_iv.pageBlockParagraph();
                        jl0Var.b = pageBlock;
                        z2 = z;
                    } else {
                        z = true;
                        z2 = false;
                    }
                    ur9.b(pageBlock, subSequence);
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    ur9.b(pageblockparagraph, subSequence2);
                    int i2 = jl0Var.d;
                    if (i2 > 0) {
                        i2++;
                    }
                    jl0 jl0Var2 = new jl0(pageblockparagraph, jl0Var.c, i2);
                    jl0Var2.e = jl0Var.e;
                    jl0Var2.k.addAll(arrayList4);
                    int i3 = indexOf + 1;
                    arrayList2.add(i3, jl0Var2);
                    yn9Var.A4();
                    if (z2) {
                        lfcVar.O(false);
                        lm9 lm9Var4 = yn9Var.R3;
                        if (lm9Var4 != null) {
                            lm9Var4.h();
                        }
                        yn9Var.post(new sm9(yn9Var, jl0Var2, (byte) 29));
                        return;
                    }
                    if (z3 && (text = (editText = ((ur9) J1).getEditText()).getText()) != null && length >= 0 && length < text.length()) {
                        editText.j2 = z;
                        text.delete(length, text.length());
                        editText.j2 = false;
                    }
                    lfcVar.T();
                    yn9Var.x4(i3);
                    int indexOf2 = arrayList.indexOf(jl0Var2);
                    if (indexOf2 < 0) {
                        lfcVar.f();
                    } else {
                        xc9 itemAnimator = yn9Var.getItemAnimator();
                        yn9Var.setItemAnimator(null);
                        lfcVar.i(indexOf2);
                        if (jl0Var.d > 0 && (i = indexOf2 + 1) < arrayList.size()) {
                            b = 1;
                            lfcVar.m(i, (arrayList.size() - indexOf2) - 1);
                        } else {
                            b = 1;
                        }
                        yn9Var.post(new tm9(yn9Var, itemAnimator, b));
                    }
                    lm9 lm9Var5 = yn9Var.R3;
                    if (lm9Var5 != null) {
                        lm9Var5.h();
                    }
                    yn9Var.post(new cn9(yn9Var, jl0Var2, (byte) 0));
                }
            }
        }
    }

    @Override
    public final boolean S(boolean z) {
        jl0 jl0Var;
        ur9 ur9Var = this.a;
        rr9 rr9Var = ur9Var.E;
        if (rr9Var != null && (jl0Var = ur9Var.y) != null) {
            return ((in9) rr9Var).a.c4(jl0Var, z);
        }
        return false;
    }

    @Override
    public final void e(nl9 nl9Var) {
        rr9 rr9Var = this.a.E;
        if (rr9Var != null) {
            yn9 yn9Var = ((in9) rr9Var).a;
            yn9Var.p4(nl9Var);
            yn9Var.p3.g(nl9Var, true);
        }
    }

    @Override
    public final boolean h() {
        ur9 ur9Var = this.a;
        rr9 rr9Var = ur9Var.E;
        if (rr9Var != null && ur9Var.y != null) {
            return ((in9) rr9Var).a.c5();
        }
        return false;
    }

    @Override
    public final void p(int i, int i2) {
        lm9 lm9Var;
        ur9 ur9Var = this.a;
        rr9 rr9Var = ur9Var.E;
        if (rr9Var != null && ur9Var.y != null && (lm9Var = ((in9) rr9Var).a.R3) != null) {
            lm9Var.f(i, i2);
        }
    }

    @Override
    public final void s(nl9 nl9Var, int i, int i2) {
        rr9 rr9Var;
        zrb textSelectionHelper;
        ur9 ur9Var = this.a;
        if (!ur9Var.G && i != i2 && (rr9Var = ur9Var.E) != null && (textSelectionHelper = ((in9) rr9Var).a.getTextSelectionHelper()) != null) {
            ur9Var.post(new f01(this, nl9Var, i2, textSelectionHelper, i, (byte) 6));
        }
    }

    @Override
    public final boolean z(nl9 nl9Var) {
        jl0 jl0Var;
        ClipData primaryClip;
        int indexOf;
        ur9 ur9Var = this.a;
        rr9 rr9Var = ur9Var.E;
        if (rr9Var != null && (jl0Var = ur9Var.y) != null) {
            yn9 yn9Var = ((in9) rr9Var).a;
            ClipboardManager clipboardManager = (ClipboardManager) yn9Var.getContext().getSystemService("clipboard");
            if (clipboardManager != null && clipboardManager.hasPrimaryClip() && (primaryClip = clipboardManager.getPrimaryClip()) != null && primaryClip.getItemCount() != 0 && primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    String htmlText = primaryClip.getItemAt(0).getHtmlText();
                    if (!TextUtils.isEmpty(htmlText)) {
                        HashMap hashMap = new HashMap();
                        try {
                            ArrayList E4 = yn9Var.E4(fo9.z(htmlText, hashMap));
                            if (!E4.isEmpty() && ((E4.size() != 1 || !yn9.I3((jl0) E4.get(0))) && (indexOf = yn9Var.t3.indexOf(jl0Var)) >= 0)) {
                                int max = Math.max(0, Math.min(nl9Var.getSelectionStart(), nl9Var.getSelectionEnd()));
                                boolean S4 = yn9Var.S4(indexOf, indexOf, max, Math.max(max, Math.max(nl9Var.getSelectionStart(), nl9Var.getSelectionEnd())), E4);
                                if (S4 && !hashMap.isEmpty()) {
                                    yn9Var.u3.putAll(hashMap);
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
