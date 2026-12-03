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
public final class or9 implements ll9 {
    public final tr9 a;

    public or9(tr9 tr9Var) {
        this.a = tr9Var;
    }

    @Override
    public final boolean F(ml9 ml9Var) {
        jl0 jl0Var;
        tr9 tr9Var = this.a;
        qr9 qr9Var = tr9Var.E;
        if (qr9Var == null || (jl0Var = tr9Var.y) == null) {
            return false;
        }
        return ((hn9) qr9Var).a.b4(jl0Var, false);
    }

    @Override
    public final void G() {
        jl0 jl0Var;
        tr9 tr9Var = this.a;
        qr9 qr9Var = tr9Var.E;
        if (qr9Var != null && (jl0Var = tr9Var.y) != null) {
            ((hn9) qr9Var).a.b4(jl0Var, true);
        }
    }

    @Override
    public final void M(CharSequence charSequence) {
        qr9 qr9Var = this.a.E;
        if (qr9Var != null) {
            hn9 hn9Var = (hn9) qr9Var;
            if (charSequence != null && charSequence.length() > 0) {
                hn9Var.a.B4(charSequence.toString());
            }
        }
    }

    @Override
    public final void O(Editable editable) {
        jl0 jl0Var;
        tr9 tr9Var = this.a;
        if (tr9Var.y != null) {
            tr9Var.D(editable);
            tr9Var.K();
            tr9.b(tr9Var.y.b, editable);
            tr9Var.B();
            tr9Var.G();
            int i = 0;
            if (tr9Var.m() && !tr9Var.i()) {
                ((TL_iv.pageBlockBlockquote) tr9Var.y.b).collapsed = false;
            }
            tr9Var.H();
            qr9 qr9Var = tr9Var.E;
            if (qr9Var != null) {
                xn9 xn9Var = ((hn9) qr9Var).a;
                km9 km9Var = xn9Var.R3;
                if (km9Var != null) {
                    km9Var.g();
                }
                xn9Var.p3.onContentChanged();
            }
            qr9 qr9Var2 = tr9Var.E;
            if (qr9Var2 != null) {
                ((hn9) qr9Var2).a.p3.b(tr9Var, tr9.E(editable.toString()));
            }
            String obj = editable.toString();
            jl0 jl0Var2 = tr9Var.y;
            if (jl0Var2 != null && obj != null && jl0Var2.c == 0 && (jl0Var2.b instanceof TL_iv.pageBlockParagraph) && obj.equals("> ")) {
                i = 6;
            }
            if (i != 0 && tr9Var.E != null) {
                tr9Var.post(new ke4(this, tr9Var.y, i, (byte) 14));
            } else {
                sr9 r = tr9.r(tr9Var.y, editable.toString());
                if (r != null && tr9Var.E != null) {
                    tr9Var.post(new ab8(this, tr9Var.y, r, (byte) 29));
                }
            }
            if (!tr9Var.W && ((jl0Var = tr9Var.y) == null || !(jl0Var.b instanceof TL_iv.pageBlockPullquote))) {
                return;
            }
            tr9Var.invalidate();
        }
    }

    @Override
    public final void P(ml9 ml9Var) {
        int length;
        SpannableStringBuilder spannableStringBuilder;
        boolean z;
        boolean z2;
        byte b;
        int i;
        ml9 editText;
        Editable text;
        tr9 tr9Var = this.a;
        if (tr9Var.E != null && tr9Var.y != null) {
            String obj = ml9Var.getText().toString();
            ((hn9) tr9Var.E).a.p3.b(tr9Var, null);
            String E = tr9.E(obj);
            if (E != null) {
                ArrayList a = uk9.a(E);
                if (!a.isEmpty()) {
                    tr9Var.C((uk9) a.get(0));
                    return;
                }
            }
            int p = tr9.p(ml9Var.getText().toString());
            if (p != 0) {
                ((hn9) tr9Var.E).c(tr9Var.y, p);
                return;
            }
            sr9 q = tr9.q(tr9Var.y, ml9Var.getText().toString());
            if (q != null) {
                ((hn9) tr9Var.E).d(tr9Var.y, q.a, q.b, q.c, q.d, q.e);
            } else if ((tr9Var.y.b instanceof TL_iv.pageBlockPullquote) && tr9Var.f.length() > 0) {
                tr9Var.f();
            } else {
                qr9 qr9Var = tr9Var.E;
                jl0 jl0Var = tr9Var.y;
                xn9 xn9Var = ((hn9) qr9Var).a;
                ArrayList arrayList = xn9Var.x4;
                kfc kfcVar = xn9Var.g3;
                ArrayList arrayList2 = xn9Var.t3;
                int indexOf = arrayList2.indexOf(jl0Var);
                if (indexOf >= 0) {
                    km9 km9Var = xn9Var.R3;
                    if (km9Var != null) {
                        km9Var.d();
                    }
                    View J1 = xn9Var.J1(jl0Var);
                    boolean z3 = J1 instanceof tr9;
                    if (z3) {
                        ml9 editText2 = ((tr9) J1).getEditText();
                        Editable text2 = editText2.getText();
                        length = editText2.getSelectionEnd();
                        spannableStringBuilder = text2;
                    } else {
                        SpannableStringBuilder z4 = tr9.z(jl0Var.b);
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
                            xn9Var.A4();
                            kfcVar.O(false);
                            km9 km9Var2 = xn9Var.R3;
                            if (km9Var2 != null) {
                                km9Var2.h();
                            }
                            xn9Var.post(new rm9(xn9Var, jl0Var, (byte) 27));
                            return;
                        } else if (jl0Var.c > 0) {
                            xn9Var.w2(indexOf);
                            xn9Var.A4();
                            kfcVar.O(false);
                            km9 km9Var3 = xn9Var.R3;
                            if (km9Var3 != null) {
                                km9Var3.h();
                            }
                            xn9Var.post(new rm9(xn9Var, jl0Var, (byte) 28));
                            return;
                        }
                    }
                    CharSequence subSequence = spannableStringBuilder.subSequence(0, length);
                    CharSequence subSequence2 = spannableStringBuilder.subSequence(length, spannableStringBuilder.length());
                    TL_iv.PageBlock pageBlock = jl0Var.b;
                    ArrayList arrayList4 = jl0Var.k;
                    if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                        long a2 = wk9.a();
                        TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) jl0Var.b).caption;
                        if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                            z = true;
                            xn9Var.u3.put(Long.valueOf(a2), richText);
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
                    tr9.b(pageBlock, subSequence);
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    tr9.b(pageblockparagraph, subSequence2);
                    int i2 = jl0Var.d;
                    if (i2 > 0) {
                        i2++;
                    }
                    jl0 jl0Var2 = new jl0(pageblockparagraph, jl0Var.c, i2);
                    jl0Var2.e = jl0Var.e;
                    jl0Var2.k.addAll(arrayList4);
                    int i3 = indexOf + 1;
                    arrayList2.add(i3, jl0Var2);
                    xn9Var.A4();
                    if (z2) {
                        kfcVar.O(false);
                        km9 km9Var4 = xn9Var.R3;
                        if (km9Var4 != null) {
                            km9Var4.h();
                        }
                        xn9Var.post(new rm9(xn9Var, jl0Var2, (byte) 29));
                        return;
                    }
                    if (z3 && (text = (editText = ((tr9) J1).getEditText()).getText()) != null && length >= 0 && length < text.length()) {
                        editText.j2 = z;
                        text.delete(length, text.length());
                        editText.j2 = false;
                    }
                    kfcVar.T();
                    xn9Var.x4(i3);
                    int indexOf2 = arrayList.indexOf(jl0Var2);
                    if (indexOf2 < 0) {
                        kfcVar.f();
                    } else {
                        wc9 itemAnimator = xn9Var.getItemAnimator();
                        xn9Var.setItemAnimator(null);
                        kfcVar.i(indexOf2);
                        if (jl0Var.d > 0 && (i = indexOf2 + 1) < arrayList.size()) {
                            b = 1;
                            kfcVar.m(i, (arrayList.size() - indexOf2) - 1);
                        } else {
                            b = 1;
                        }
                        xn9Var.post(new sm9(xn9Var, itemAnimator, b));
                    }
                    km9 km9Var5 = xn9Var.R3;
                    if (km9Var5 != null) {
                        km9Var5.h();
                    }
                    xn9Var.post(new bn9(xn9Var, jl0Var2, (byte) 0));
                }
            }
        }
    }

    @Override
    public final boolean S(boolean z) {
        jl0 jl0Var;
        tr9 tr9Var = this.a;
        qr9 qr9Var = tr9Var.E;
        if (qr9Var != null && (jl0Var = tr9Var.y) != null) {
            return ((hn9) qr9Var).a.c4(jl0Var, z);
        }
        return false;
    }

    @Override
    public final void e(ml9 ml9Var) {
        qr9 qr9Var = this.a.E;
        if (qr9Var != null) {
            xn9 xn9Var = ((hn9) qr9Var).a;
            xn9Var.p4(ml9Var);
            xn9Var.p3.g(ml9Var, true);
        }
    }

    @Override
    public final boolean h() {
        tr9 tr9Var = this.a;
        qr9 qr9Var = tr9Var.E;
        if (qr9Var != null && tr9Var.y != null) {
            return ((hn9) qr9Var).a.c5();
        }
        return false;
    }

    @Override
    public final void p(int i, int i2) {
        km9 km9Var;
        tr9 tr9Var = this.a;
        qr9 qr9Var = tr9Var.E;
        if (qr9Var != null && tr9Var.y != null && (km9Var = ((hn9) qr9Var).a.R3) != null) {
            km9Var.f(i, i2);
        }
    }

    @Override
    public final void s(ml9 ml9Var, int i, int i2) {
        qr9 qr9Var;
        yrb textSelectionHelper;
        tr9 tr9Var = this.a;
        if (!tr9Var.G && i != i2 && (qr9Var = tr9Var.E) != null && (textSelectionHelper = ((hn9) qr9Var).a.getTextSelectionHelper()) != null) {
            tr9Var.post(new f01(this, ml9Var, i2, textSelectionHelper, i, (byte) 6));
        }
    }

    @Override
    public final boolean z(ml9 ml9Var) {
        jl0 jl0Var;
        ClipData primaryClip;
        int indexOf;
        tr9 tr9Var = this.a;
        qr9 qr9Var = tr9Var.E;
        if (qr9Var != null && (jl0Var = tr9Var.y) != null) {
            xn9 xn9Var = ((hn9) qr9Var).a;
            ClipboardManager clipboardManager = (ClipboardManager) xn9Var.getContext().getSystemService("clipboard");
            if (clipboardManager != null && clipboardManager.hasPrimaryClip() && (primaryClip = clipboardManager.getPrimaryClip()) != null && primaryClip.getItemCount() != 0 && primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    String htmlText = primaryClip.getItemAt(0).getHtmlText();
                    if (!TextUtils.isEmpty(htmlText)) {
                        HashMap hashMap = new HashMap();
                        try {
                            ArrayList E4 = xn9Var.E4(eo9.z(htmlText, hashMap));
                            if (!E4.isEmpty() && ((E4.size() != 1 || !xn9.I3((jl0) E4.get(0))) && (indexOf = xn9Var.t3.indexOf(jl0Var)) >= 0)) {
                                int max = Math.max(0, Math.min(ml9Var.getSelectionStart(), ml9Var.getSelectionEnd()));
                                boolean S4 = xn9Var.S4(indexOf, indexOf, max, Math.max(max, Math.max(ml9Var.getSelectionStart(), ml9Var.getSelectionEnd())), E4);
                                if (S4 && !hashMap.isEmpty()) {
                                    xn9Var.u3.putAll(hashMap);
                                }
                                return S4;
                            }
                        } catch (Exception e) {
                            ue4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
        return false;
    }
}
