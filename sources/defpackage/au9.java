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
public final class au9 implements xn9 {
    public final fu9 a;

    public au9(fu9 fu9Var) {
        this.a = fu9Var;
    }

    @Override
    public final boolean E(yn9 yn9Var) {
        vl0 vl0Var;
        fu9 fu9Var = this.a;
        cu9 cu9Var = fu9Var.E;
        if (cu9Var == null || (vl0Var = fu9Var.y) == null) {
            return false;
        }
        return ((tp9) cu9Var).a.b4(vl0Var, false);
    }

    @Override
    public final void G() {
        vl0 vl0Var;
        fu9 fu9Var = this.a;
        cu9 cu9Var = fu9Var.E;
        if (cu9Var != null && (vl0Var = fu9Var.y) != null) {
            ((tp9) cu9Var).a.b4(vl0Var, true);
        }
    }

    @Override
    public final void L(CharSequence charSequence) {
        cu9 cu9Var = this.a.E;
        if (cu9Var != null) {
            tp9 tp9Var = (tp9) cu9Var;
            if (charSequence != null && charSequence.length() > 0) {
                tp9Var.a.B4(charSequence.toString());
            }
        }
    }

    @Override
    public final void Q(Editable editable) {
        int i;
        vl0 vl0Var;
        fu9 fu9Var = this.a;
        if (fu9Var.y != null) {
            fu9Var.D(editable);
            fu9Var.K();
            fu9.b(fu9Var.y.b, editable);
            fu9Var.B();
            fu9Var.G();
            if (fu9Var.m() && !fu9Var.i()) {
                ((TL_iv.pageBlockBlockquote) fu9Var.y.b).collapsed = false;
            }
            fu9Var.H();
            cu9 cu9Var = fu9Var.E;
            if (cu9Var != null) {
                jq9 jq9Var = ((tp9) cu9Var).a;
                wo9 wo9Var = jq9Var.S3;
                if (wo9Var != null) {
                    wo9Var.g();
                }
                jq9Var.q3.onContentChanged();
            }
            cu9 cu9Var2 = fu9Var.E;
            if (cu9Var2 != null) {
                ((tp9) cu9Var2).a.q3.b(fu9Var, fu9.E(editable.toString()));
            }
            String obj = editable.toString();
            vl0 vl0Var2 = fu9Var.y;
            if (vl0Var2 != null && obj != null && vl0Var2.c == 0 && (vl0Var2.b instanceof TL_iv.pageBlockParagraph) && obj.equals("> ")) {
                i = 6;
            } else {
                i = 0;
            }
            if (i != 0 && fu9Var.E != null) {
                fu9Var.post(new cf4(this, fu9Var.y, i, (byte) 14));
            } else {
                eu9 r = fu9.r(fu9Var.y, editable.toString());
                if (r != null && fu9Var.E != null) {
                    fu9Var.post(new zt9(this, fu9Var.y, r, (byte) 0));
                }
            }
            if (!fu9Var.W && ((vl0Var = fu9Var.y) == null || !(vl0Var.b instanceof TL_iv.pageBlockPullquote))) {
                return;
            }
            fu9Var.invalidate();
        }
    }

    @Override
    public final void T(yn9 yn9Var) {
        int length;
        SpannableStringBuilder spannableStringBuilder;
        boolean z;
        boolean z2;
        byte b;
        int i;
        yn9 editText;
        Editable text;
        fu9 fu9Var = this.a;
        if (fu9Var.E != null && fu9Var.y != null) {
            String obj = yn9Var.getText().toString();
            ((tp9) fu9Var.E).a.q3.b(fu9Var, null);
            String E = fu9.E(obj);
            if (E != null) {
                ArrayList a = gn9.a(E);
                if (!a.isEmpty()) {
                    fu9Var.C((gn9) a.get(0));
                    return;
                }
            }
            int p = fu9.p(yn9Var.getText().toString());
            if (p != 0) {
                ((tp9) fu9Var.E).c(fu9Var.y, p);
                return;
            }
            eu9 q = fu9.q(fu9Var.y, yn9Var.getText().toString());
            if (q != null) {
                ((tp9) fu9Var.E).d(fu9Var.y, q.a, q.b, q.c, q.d, q.e);
            } else if ((fu9Var.y.b instanceof TL_iv.pageBlockPullquote) && fu9Var.f.length() > 0) {
                fu9Var.f();
            } else {
                cu9 cu9Var = fu9Var.E;
                vl0 vl0Var = fu9Var.y;
                jq9 jq9Var = ((tp9) cu9Var).a;
                ArrayList arrayList = jq9Var.y4;
                bic bicVar = jq9Var.h3;
                ArrayList arrayList2 = jq9Var.u3;
                int indexOf = arrayList2.indexOf(vl0Var);
                if (indexOf >= 0) {
                    wo9 wo9Var = jq9Var.S3;
                    if (wo9Var != null) {
                        wo9Var.d();
                    }
                    View J1 = jq9Var.J1(vl0Var);
                    boolean z3 = J1 instanceof fu9;
                    if (z3) {
                        yn9 editText2 = ((fu9) J1).getEditText();
                        Editable text2 = editText2.getText();
                        length = editText2.getSelectionEnd();
                        spannableStringBuilder = text2;
                    } else {
                        SpannableStringBuilder z4 = fu9.z(vl0Var.b);
                        length = z4.length();
                        spannableStringBuilder = z4;
                    }
                    if (length < 0 || length > spannableStringBuilder.length()) {
                        length = spannableStringBuilder.length();
                    }
                    if (spannableStringBuilder.length() == 0) {
                        if (!vl0Var.k.isEmpty()) {
                            ArrayList arrayList3 = vl0Var.k;
                            arrayList3.remove(arrayList3.size() - 1);
                            jq9Var.A4();
                            bicVar.O(false);
                            wo9 wo9Var2 = jq9Var.S3;
                            if (wo9Var2 != null) {
                                wo9Var2.h();
                            }
                            jq9Var.post(new dp9(jq9Var, vl0Var, (byte) 27));
                            return;
                        } else if (vl0Var.c > 0) {
                            jq9Var.w2(indexOf);
                            jq9Var.A4();
                            bicVar.O(false);
                            wo9 wo9Var3 = jq9Var.S3;
                            if (wo9Var3 != null) {
                                wo9Var3.h();
                            }
                            jq9Var.post(new dp9(jq9Var, vl0Var, (byte) 28));
                            return;
                        }
                    }
                    CharSequence subSequence = spannableStringBuilder.subSequence(0, length);
                    CharSequence subSequence2 = spannableStringBuilder.subSequence(length, spannableStringBuilder.length());
                    TL_iv.PageBlock pageBlock = vl0Var.b;
                    ArrayList arrayList4 = vl0Var.k;
                    if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                        long a2 = in9.a();
                        TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) vl0Var.b).caption;
                        if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                            z = true;
                            jq9Var.v3.put(Long.valueOf(a2), richText);
                        } else {
                            z = true;
                        }
                        arrayList4.add(Long.valueOf(a2));
                        pageBlock = new TL_iv.pageBlockParagraph();
                        vl0Var.b = pageBlock;
                        z2 = z;
                    } else {
                        z = true;
                        z2 = false;
                    }
                    fu9.b(pageBlock, subSequence);
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    fu9.b(pageblockparagraph, subSequence2);
                    int i2 = vl0Var.d;
                    if (i2 > 0) {
                        i2++;
                    }
                    vl0 vl0Var2 = new vl0(pageblockparagraph, vl0Var.c, i2);
                    vl0Var2.e = vl0Var.e;
                    vl0Var2.k.addAll(arrayList4);
                    int i3 = indexOf + 1;
                    arrayList2.add(i3, vl0Var2);
                    jq9Var.A4();
                    if (z2) {
                        bicVar.O(false);
                        wo9 wo9Var4 = jq9Var.S3;
                        if (wo9Var4 != null) {
                            wo9Var4.h();
                        }
                        jq9Var.post(new dp9(jq9Var, vl0Var2, (byte) 29));
                        return;
                    }
                    if (z3 && (text = (editText = ((fu9) J1).getEditText()).getText()) != null && length >= 0 && length < text.length()) {
                        editText.j2 = z;
                        text.delete(length, text.length());
                        editText.j2 = false;
                    }
                    bicVar.T();
                    jq9Var.x4(i3);
                    int indexOf2 = arrayList.indexOf(vl0Var2);
                    if (indexOf2 < 0) {
                        bicVar.f();
                    } else {
                        rf9 itemAnimator = jq9Var.getItemAnimator();
                        jq9Var.setItemAnimator(null);
                        bicVar.i(indexOf2);
                        if (vl0Var.d > 0 && (i = indexOf2 + 1) < arrayList.size()) {
                            b = 1;
                            bicVar.m(i, (arrayList.size() - indexOf2) - 1);
                        } else {
                            b = 1;
                        }
                        jq9Var.post(new ep9(jq9Var, itemAnimator, b));
                    }
                    wo9 wo9Var5 = jq9Var.S3;
                    if (wo9Var5 != null) {
                        wo9Var5.h();
                    }
                    jq9Var.post(new np9(jq9Var, vl0Var2, (byte) 0));
                }
            }
        }
    }

    @Override
    public final boolean V(boolean z) {
        vl0 vl0Var;
        fu9 fu9Var = this.a;
        cu9 cu9Var = fu9Var.E;
        if (cu9Var != null && (vl0Var = fu9Var.y) != null) {
            return ((tp9) cu9Var).a.c4(vl0Var, z);
        }
        return false;
    }

    @Override
    public final void d(yn9 yn9Var) {
        cu9 cu9Var = this.a.E;
        if (cu9Var != null) {
            jq9 jq9Var = ((tp9) cu9Var).a;
            jq9Var.p4(yn9Var);
            jq9Var.q3.m(yn9Var, true);
        }
    }

    @Override
    public final boolean h() {
        fu9 fu9Var = this.a;
        cu9 cu9Var = fu9Var.E;
        if (cu9Var != null && fu9Var.y != null) {
            return ((tp9) cu9Var).a.c5();
        }
        return false;
    }

    @Override
    public final void k(int i, int i2) {
        wo9 wo9Var;
        fu9 fu9Var = this.a;
        cu9 cu9Var = fu9Var.E;
        if (cu9Var != null && fu9Var.y != null && (wo9Var = ((tp9) cu9Var).a.S3) != null) {
            wo9Var.f(i, i2);
        }
    }

    @Override
    public final void t(yn9 yn9Var, int i, int i2) {
        cu9 cu9Var;
        pub textSelectionHelper;
        fu9 fu9Var = this.a;
        if (!fu9Var.G && i != i2 && (cu9Var = fu9Var.E) != null && (textSelectionHelper = ((tp9) cu9Var).a.getTextSelectionHelper()) != null) {
            fu9Var.post(new q01(this, yn9Var, i2, textSelectionHelper, i, (byte) 6));
        }
    }

    @Override
    public final boolean y(yn9 yn9Var) {
        vl0 vl0Var;
        ClipData primaryClip;
        int indexOf;
        fu9 fu9Var = this.a;
        cu9 cu9Var = fu9Var.E;
        if (cu9Var != null && (vl0Var = fu9Var.y) != null) {
            jq9 jq9Var = ((tp9) cu9Var).a;
            ClipboardManager clipboardManager = (ClipboardManager) jq9Var.getContext().getSystemService("clipboard");
            if (clipboardManager != null && clipboardManager.hasPrimaryClip() && (primaryClip = clipboardManager.getPrimaryClip()) != null && primaryClip.getItemCount() != 0 && primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    String htmlText = primaryClip.getItemAt(0).getHtmlText();
                    if (!TextUtils.isEmpty(htmlText)) {
                        HashMap hashMap = new HashMap();
                        try {
                            ArrayList E4 = jq9Var.E4(qq9.z(htmlText, hashMap));
                            if (!E4.isEmpty() && ((E4.size() != 1 || !jq9.I3((vl0) E4.get(0))) && (indexOf = jq9Var.u3.indexOf(vl0Var)) >= 0)) {
                                int max = Math.max(0, Math.min(yn9Var.getSelectionStart(), yn9Var.getSelectionEnd()));
                                boolean S4 = jq9Var.S4(indexOf, indexOf, max, Math.max(max, Math.max(yn9Var.getSelectionStart(), yn9Var.getSelectionEnd())), E4);
                                if (S4 && !hashMap.isEmpty()) {
                                    jq9Var.v3.putAll(hashMap);
                                }
                                return S4;
                            }
                        } catch (Exception e) {
                            mf4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
        return false;
    }
}
