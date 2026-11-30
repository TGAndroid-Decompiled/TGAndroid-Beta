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
public final class no9 implements li9 {
    public final so9 a;

    public no9(so9 so9Var) {
        this.a = so9Var;
    }

    @Override
    public final boolean F(mi9 mi9Var) {
        mk0 mk0Var;
        so9 so9Var = this.a;
        po9 po9Var = so9Var.E;
        if (po9Var == null || (mk0Var = so9Var.y) == null) {
            return false;
        }
        return ((hk9) po9Var).a.X3(mk0Var, false);
    }

    @Override
    public final void G() {
        mk0 mk0Var;
        so9 so9Var = this.a;
        po9 po9Var = so9Var.E;
        if (po9Var != null && (mk0Var = so9Var.y) != null) {
            ((hk9) po9Var).a.X3(mk0Var, true);
        }
    }

    @Override
    public final void M(CharSequence charSequence) {
        po9 po9Var = this.a.E;
        if (po9Var != null) {
            hk9 hk9Var = (hk9) po9Var;
            if (charSequence != null && charSequence.length() > 0) {
                hk9Var.a.x4(charSequence.toString());
            }
        }
    }

    @Override
    public final void Q(Editable editable) {
        mk0 mk0Var;
        so9 so9Var = this.a;
        if (so9Var.y != null) {
            so9Var.D(editable);
            so9Var.K();
            so9.b(so9Var.y.b, editable);
            so9Var.B();
            so9Var.G();
            int i = 0;
            if (so9Var.m() && !so9Var.i()) {
                ((TL_iv.pageBlockBlockquote) so9Var.y.b).collapsed = false;
            }
            so9Var.H();
            po9 po9Var = so9Var.E;
            if (po9Var != null) {
                xk9 xk9Var = ((hk9) po9Var).a;
                kj9 kj9Var = xk9Var.R3;
                if (kj9Var != null) {
                    kj9Var.g();
                }
                xk9Var.p3.onContentChanged();
            }
            po9 po9Var2 = so9Var.E;
            if (po9Var2 != null) {
                ((hk9) po9Var2).a.p3.b(so9Var, so9.E(editable.toString()));
            }
            String obj = editable.toString();
            mk0 mk0Var2 = so9Var.y;
            if (mk0Var2 != null && obj != null && mk0Var2.c == 0 && (mk0Var2.b instanceof TL_iv.pageBlockParagraph) && obj.equals("> ")) {
                i = 6;
            }
            if (i != 0 && so9Var.E != null) {
                so9Var.post(new oc4(this, so9Var.y, i, (byte) 14));
            } else {
                ro9 r = so9.r(so9Var.y, editable.toString());
                if (r != null && so9Var.E != null) {
                    so9Var.post(new a88(this, so9Var.y, r, (byte) 29));
                }
            }
            if (!so9Var.W && ((mk0Var = so9Var.y) == null || !(mk0Var.b instanceof TL_iv.pageBlockPullquote))) {
                return;
            }
            so9Var.invalidate();
        }
    }

    @Override
    public final void U(mi9 mi9Var) {
        int length;
        SpannableStringBuilder spannableStringBuilder;
        boolean z;
        boolean z2;
        byte b;
        int i;
        mi9 editText;
        Editable text;
        so9 so9Var = this.a;
        if (so9Var.E != null && so9Var.y != null) {
            String obj = mi9Var.getText().toString();
            ((hk9) so9Var.E).a.p3.b(so9Var, null);
            String E = so9.E(obj);
            if (E != null) {
                ArrayList a = uh9.a(E);
                if (!a.isEmpty()) {
                    so9Var.C((uh9) a.get(0));
                    return;
                }
            }
            int p = so9.p(mi9Var.getText().toString());
            if (p != 0) {
                ((hk9) so9Var.E).c(so9Var.y, p);
                return;
            }
            ro9 q = so9.q(so9Var.y, mi9Var.getText().toString());
            if (q != null) {
                ((hk9) so9Var.E).d(so9Var.y, q.a, q.b, q.c, q.d, q.e);
            } else if ((so9Var.y.b instanceof TL_iv.pageBlockPullquote) && so9Var.f.length() > 0) {
                so9Var.f();
            } else {
                po9 po9Var = so9Var.E;
                mk0 mk0Var = so9Var.y;
                xk9 xk9Var = ((hk9) po9Var).a;
                ArrayList arrayList = xk9Var.x4;
                ccc cccVar = xk9Var.g3;
                ArrayList arrayList2 = xk9Var.t3;
                int indexOf = arrayList2.indexOf(mk0Var);
                if (indexOf >= 0) {
                    kj9 kj9Var = xk9Var.R3;
                    if (kj9Var != null) {
                        kj9Var.d();
                    }
                    View F1 = xk9Var.F1(mk0Var);
                    boolean z3 = F1 instanceof so9;
                    if (z3) {
                        mi9 editText2 = ((so9) F1).getEditText();
                        Editable text2 = editText2.getText();
                        length = editText2.getSelectionEnd();
                        spannableStringBuilder = text2;
                    } else {
                        SpannableStringBuilder z4 = so9.z(mk0Var.b);
                        length = z4.length();
                        spannableStringBuilder = z4;
                    }
                    if (length < 0 || length > spannableStringBuilder.length()) {
                        length = spannableStringBuilder.length();
                    }
                    if (spannableStringBuilder.length() == 0) {
                        if (!mk0Var.k.isEmpty()) {
                            ArrayList arrayList3 = mk0Var.k;
                            arrayList3.remove(arrayList3.size() - 1);
                            xk9Var.w4();
                            cccVar.O(false);
                            kj9 kj9Var2 = xk9Var.R3;
                            if (kj9Var2 != null) {
                                kj9Var2.h();
                            }
                            xk9Var.post(new rj9(xk9Var, mk0Var, (byte) 27));
                            return;
                        } else if (mk0Var.c > 0) {
                            xk9Var.s2(indexOf);
                            xk9Var.w4();
                            cccVar.O(false);
                            kj9 kj9Var3 = xk9Var.R3;
                            if (kj9Var3 != null) {
                                kj9Var3.h();
                            }
                            xk9Var.post(new rj9(xk9Var, mk0Var, (byte) 28));
                            return;
                        }
                    }
                    CharSequence subSequence = spannableStringBuilder.subSequence(0, length);
                    CharSequence subSequence2 = spannableStringBuilder.subSequence(length, spannableStringBuilder.length());
                    TL_iv.PageBlock pageBlock = mk0Var.b;
                    ArrayList arrayList4 = mk0Var.k;
                    if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                        long a2 = wh9.a();
                        TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) mk0Var.b).caption;
                        if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                            z = true;
                            xk9Var.u3.put(Long.valueOf(a2), richText);
                        } else {
                            z = true;
                        }
                        arrayList4.add(Long.valueOf(a2));
                        pageBlock = new TL_iv.pageBlockParagraph();
                        mk0Var.b = pageBlock;
                        z2 = z;
                    } else {
                        z = true;
                        z2 = false;
                    }
                    so9.b(pageBlock, subSequence);
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    so9.b(pageblockparagraph, subSequence2);
                    int i2 = mk0Var.d;
                    if (i2 > 0) {
                        i2++;
                    }
                    mk0 mk0Var2 = new mk0(pageblockparagraph, mk0Var.c, i2);
                    mk0Var2.e = mk0Var.e;
                    mk0Var2.k.addAll(arrayList4);
                    int i3 = indexOf + 1;
                    arrayList2.add(i3, mk0Var2);
                    xk9Var.w4();
                    if (z2) {
                        cccVar.O(false);
                        kj9 kj9Var4 = xk9Var.R3;
                        if (kj9Var4 != null) {
                            kj9Var4.h();
                        }
                        xk9Var.post(new rj9(xk9Var, mk0Var2, (byte) 29));
                        return;
                    }
                    if (z3 && (text = (editText = ((so9) F1).getEditText()).getText()) != null && length >= 0 && length < text.length()) {
                        editText.j2 = z;
                        text.delete(length, text.length());
                        editText.j2 = false;
                    }
                    cccVar.T();
                    xk9Var.t4(i3);
                    int indexOf2 = arrayList.indexOf(mk0Var2);
                    if (indexOf2 < 0) {
                        cccVar.f();
                    } else {
                        w99 itemAnimator = xk9Var.getItemAnimator();
                        xk9Var.setItemAnimator(null);
                        cccVar.i(indexOf2);
                        if (mk0Var.d > 0 && (i = indexOf2 + 1) < arrayList.size()) {
                            b = 1;
                            cccVar.l(i, (arrayList.size() - indexOf2) - 1);
                        } else {
                            b = 1;
                        }
                        xk9Var.post(new sj9(xk9Var, itemAnimator, b));
                    }
                    kj9 kj9Var5 = xk9Var.R3;
                    if (kj9Var5 != null) {
                        kj9Var5.h();
                    }
                    xk9Var.post(new bk9(xk9Var, mk0Var2, (byte) 0));
                }
            }
        }
    }

    @Override
    public final boolean W(boolean z) {
        mk0 mk0Var;
        so9 so9Var = this.a;
        po9 po9Var = so9Var.E;
        if (po9Var != null && (mk0Var = so9Var.y) != null) {
            return ((hk9) po9Var).a.Y3(mk0Var, z);
        }
        return false;
    }

    @Override
    public final void e(mi9 mi9Var) {
        po9 po9Var = this.a.E;
        if (po9Var != null) {
            xk9 xk9Var = ((hk9) po9Var).a;
            xk9Var.l4(mi9Var);
            xk9Var.p3.j(mi9Var, true);
        }
    }

    @Override
    public final boolean i() {
        so9 so9Var = this.a;
        po9 po9Var = so9Var.E;
        if (po9Var != null && so9Var.y != null) {
            return ((hk9) po9Var).a.Y4();
        }
        return false;
    }

    @Override
    public final void l(int i, int i2) {
        kj9 kj9Var;
        so9 so9Var = this.a;
        po9 po9Var = so9Var.E;
        if (po9Var != null && so9Var.y != null && (kj9Var = ((hk9) po9Var).a.R3) != null) {
            kj9Var.f(i, i2);
        }
    }

    @Override
    public final void s(mi9 mi9Var, int i, int i2) {
        po9 po9Var;
        qob textSelectionHelper;
        so9 so9Var = this.a;
        if (!so9Var.G && i != i2 && (po9Var = so9Var.E) != null && (textSelectionHelper = ((hk9) po9Var).a.getTextSelectionHelper()) != null) {
            so9Var.post(new iz0(this, mi9Var, i2, textSelectionHelper, i, (byte) 6));
        }
    }

    @Override
    public final boolean w(mi9 mi9Var) {
        mk0 mk0Var;
        ClipData primaryClip;
        int indexOf;
        so9 so9Var = this.a;
        po9 po9Var = so9Var.E;
        if (po9Var != null && (mk0Var = so9Var.y) != null) {
            xk9 xk9Var = ((hk9) po9Var).a;
            ClipboardManager clipboardManager = (ClipboardManager) xk9Var.getContext().getSystemService("clipboard");
            if (clipboardManager != null && clipboardManager.hasPrimaryClip() && (primaryClip = clipboardManager.getPrimaryClip()) != null && primaryClip.getItemCount() != 0 && primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    String htmlText = primaryClip.getItemAt(0).getHtmlText();
                    if (!TextUtils.isEmpty(htmlText)) {
                        HashMap hashMap = new HashMap();
                        try {
                            ArrayList A4 = xk9Var.A4(el9.z(htmlText, hashMap));
                            if (!A4.isEmpty() && ((A4.size() != 1 || !xk9.E3((mk0) A4.get(0))) && (indexOf = xk9Var.t3.indexOf(mk0Var)) >= 0)) {
                                int max = Math.max(0, Math.min(mi9Var.getSelectionStart(), mi9Var.getSelectionEnd()));
                                boolean O4 = xk9Var.O4(indexOf, indexOf, max, Math.max(max, Math.max(mi9Var.getSelectionStart(), mi9Var.getSelectionEnd())), A4);
                                if (O4 && !hashMap.isEmpty()) {
                                    xk9Var.u3.putAll(hashMap);
                                }
                                return O4;
                            }
                        } catch (Exception e) {
                            yc4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
        return false;
    }
}
