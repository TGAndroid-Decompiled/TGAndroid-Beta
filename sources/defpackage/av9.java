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
public final class av9 implements xo9 {
    public final fv9 a;

    public av9(fv9 fv9Var) {
        this.a = fv9Var;
    }

    @Override
    public final void F1(yo9 yo9Var) {
        int length;
        SpannableStringBuilder spannableStringBuilder;
        boolean z;
        boolean z2;
        byte b;
        int i;
        yo9 editText;
        Editable text;
        fv9 fv9Var = this.a;
        if (fv9Var.E != null && fv9Var.y != null) {
            String obj = yo9Var.getText().toString();
            ((tq9) fv9Var.E).a.q3.b(fv9Var, null);
            String E = fv9.E(obj);
            if (E != null) {
                ArrayList a = fo9.a(E);
                if (!a.isEmpty()) {
                    fv9Var.C((fo9) a.get(0));
                    return;
                }
            }
            int p = fv9.p(yo9Var.getText().toString());
            if (p != 0) {
                ((tq9) fv9Var.E).c(fv9Var.y, p);
                return;
            }
            ev9 q = fv9.q(fv9Var.y, yo9Var.getText().toString());
            if (q != null) {
                ((tq9) fv9Var.E).d(fv9Var.y, q.a, q.b, q.c, q.d, q.e);
            } else if ((fv9Var.y.b instanceof TL_iv.pageBlockPullquote) && fv9Var.f.length() > 0) {
                fv9Var.f();
            } else {
                cv9 cv9Var = fv9Var.E;
                wl0 wl0Var = fv9Var.y;
                jr9 jr9Var = ((tq9) cv9Var).a;
                ArrayList arrayList = jr9Var.y4;
                rjc rjcVar = jr9Var.h3;
                ArrayList arrayList2 = jr9Var.u3;
                int indexOf = arrayList2.indexOf(wl0Var);
                if (indexOf >= 0) {
                    xp9 xp9Var = jr9Var.S3;
                    if (xp9Var != null) {
                        xp9Var.d();
                    }
                    View J1 = jr9Var.J1(wl0Var);
                    boolean z3 = J1 instanceof fv9;
                    if (z3) {
                        yo9 editText2 = ((fv9) J1).getEditText();
                        Editable text2 = editText2.getText();
                        length = editText2.getSelectionEnd();
                        spannableStringBuilder = text2;
                    } else {
                        SpannableStringBuilder z4 = fv9.z(wl0Var.b);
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
                            jr9Var.A4();
                            rjcVar.O(false);
                            xp9 xp9Var2 = jr9Var.S3;
                            if (xp9Var2 != null) {
                                xp9Var2.h();
                            }
                            jr9Var.post(new fq9(jr9Var, wl0Var, (byte) 27));
                            return;
                        } else if (wl0Var.c > 0) {
                            jr9Var.w2(indexOf);
                            jr9Var.A4();
                            rjcVar.O(false);
                            xp9 xp9Var3 = jr9Var.S3;
                            if (xp9Var3 != null) {
                                xp9Var3.h();
                            }
                            jr9Var.post(new fq9(jr9Var, wl0Var, (byte) 28));
                            return;
                        }
                    }
                    CharSequence subSequence = spannableStringBuilder.subSequence(0, length);
                    CharSequence subSequence2 = spannableStringBuilder.subSequence(length, spannableStringBuilder.length());
                    TL_iv.PageBlock pageBlock = wl0Var.b;
                    ArrayList arrayList4 = wl0Var.k;
                    if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                        long a2 = ho9.a();
                        TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) wl0Var.b).caption;
                        if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                            z = true;
                            jr9Var.v3.put(Long.valueOf(a2), richText);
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
                    fv9.b(pageBlock, subSequence);
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    fv9.b(pageblockparagraph, subSequence2);
                    int i2 = wl0Var.d;
                    if (i2 > 0) {
                        i2++;
                    }
                    wl0 wl0Var2 = new wl0(pageblockparagraph, wl0Var.c, i2);
                    wl0Var2.e = wl0Var.e;
                    wl0Var2.k.addAll(arrayList4);
                    int i3 = indexOf + 1;
                    arrayList2.add(i3, wl0Var2);
                    jr9Var.A4();
                    if (z2) {
                        rjcVar.O(false);
                        xp9 xp9Var4 = jr9Var.S3;
                        if (xp9Var4 != null) {
                            xp9Var4.h();
                        }
                        jr9Var.post(new fq9(jr9Var, wl0Var2, (byte) 29));
                        return;
                    }
                    if (z3 && (text = (editText = ((fv9) J1).getEditText()).getText()) != null && length >= 0 && length < text.length()) {
                        editText.j2 = z;
                        text.delete(length, text.length());
                        editText.j2 = false;
                    }
                    rjcVar.T();
                    jr9Var.x4(i3);
                    int indexOf2 = arrayList.indexOf(wl0Var2);
                    if (indexOf2 < 0) {
                        rjcVar.f();
                    } else {
                        ng9 itemAnimator = jr9Var.getItemAnimator();
                        jr9Var.setItemAnimator(null);
                        rjcVar.i(indexOf2);
                        if (wl0Var.d > 0 && (i = indexOf2 + 1) < arrayList.size()) {
                            b = 1;
                            rjcVar.m(i, (arrayList.size() - indexOf2) - 1);
                        } else {
                            b = 1;
                        }
                        jr9Var.post(new gq9(jr9Var, itemAnimator, b));
                    }
                    xp9 xp9Var5 = jr9Var.S3;
                    if (xp9Var5 != null) {
                        xp9Var5.h();
                    }
                    jr9Var.post(new oq9(jr9Var, wl0Var2, (byte) 0));
                }
            }
        }
    }

    @Override
    public final void I(yo9 yo9Var, int i, int i2) {
        cv9 cv9Var;
        fwb textSelectionHelper;
        fv9 fv9Var = this.a;
        if (!fv9Var.G && i != i2 && (cv9Var = fv9Var.E) != null && (textSelectionHelper = ((tq9) cv9Var).a.getTextSelectionHelper()) != null) {
            fv9Var.post(new q01(this, yo9Var, i2, textSelectionHelper, i, (byte) 6));
        }
    }

    @Override
    public final boolean O1(boolean z) {
        wl0 wl0Var;
        fv9 fv9Var = this.a;
        cv9 cv9Var = fv9Var.E;
        if (cv9Var != null && (wl0Var = fv9Var.y) != null) {
            return ((tq9) cv9Var).a.c4(wl0Var, z);
        }
        return false;
    }

    @Override
    public final boolean U(yo9 yo9Var) {
        wl0 wl0Var;
        ClipData primaryClip;
        int indexOf;
        fv9 fv9Var = this.a;
        cv9 cv9Var = fv9Var.E;
        if (cv9Var != null && (wl0Var = fv9Var.y) != null) {
            jr9 jr9Var = ((tq9) cv9Var).a;
            ClipboardManager clipboardManager = (ClipboardManager) jr9Var.getContext().getSystemService("clipboard");
            if (clipboardManager != null && clipboardManager.hasPrimaryClip() && (primaryClip = clipboardManager.getPrimaryClip()) != null && primaryClip.getItemCount() != 0 && primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    String htmlText = primaryClip.getItemAt(0).getHtmlText();
                    if (!TextUtils.isEmpty(htmlText)) {
                        HashMap hashMap = new HashMap();
                        try {
                            ArrayList E4 = jr9Var.E4(qr9.z(htmlText, hashMap));
                            if (!E4.isEmpty() && ((E4.size() != 1 || !jr9.I3((wl0) E4.get(0))) && (indexOf = jr9Var.u3.indexOf(wl0Var)) >= 0)) {
                                int max = Math.max(0, Math.min(yo9Var.getSelectionStart(), yo9Var.getSelectionEnd()));
                                boolean S4 = jr9Var.S4(indexOf, indexOf, max, Math.max(max, Math.max(yo9Var.getSelectionStart(), yo9Var.getSelectionEnd())), E4);
                                if (S4 && !hashMap.isEmpty()) {
                                    jr9Var.v3.putAll(hashMap);
                                }
                                return S4;
                            }
                        } catch (Exception e) {
                            bg4.g(e, true);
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
        cv9 cv9Var = this.a.E;
        if (cv9Var != null) {
            tq9 tq9Var = (tq9) cv9Var;
            if (charSequence != null && charSequence.length() > 0) {
                tq9Var.a.B4(charSequence.toString());
            }
        }
    }

    @Override
    public final void d(yo9 yo9Var) {
        cv9 cv9Var = this.a.E;
        if (cv9Var != null) {
            jr9 jr9Var = ((tq9) cv9Var).a;
            jr9Var.p4(yo9Var);
            jr9Var.q3.r(yo9Var, true);
        }
    }

    @Override
    public final boolean l() {
        fv9 fv9Var = this.a;
        cv9 cv9Var = fv9Var.E;
        if (cv9Var != null && fv9Var.y != null) {
            return ((tq9) cv9Var).a.c5();
        }
        return false;
    }

    @Override
    public final void l1(Editable editable) {
        wl0 wl0Var;
        fv9 fv9Var = this.a;
        if (fv9Var.y != null) {
            fv9Var.D(editable);
            fv9Var.K();
            fv9.b(fv9Var.y.b, editable);
            fv9Var.B();
            fv9Var.G();
            int i = 0;
            if (fv9Var.m() && !fv9Var.i()) {
                ((TL_iv.pageBlockBlockquote) fv9Var.y.b).collapsed = false;
            }
            fv9Var.H();
            cv9 cv9Var = fv9Var.E;
            if (cv9Var != null) {
                jr9 jr9Var = ((tq9) cv9Var).a;
                xp9 xp9Var = jr9Var.S3;
                if (xp9Var != null) {
                    xp9Var.g();
                }
                jr9Var.q3.onContentChanged();
            }
            cv9 cv9Var2 = fv9Var.E;
            if (cv9Var2 != null) {
                ((tq9) cv9Var2).a.q3.b(fv9Var, fv9.E(editable.toString()));
            }
            String obj = editable.toString();
            wl0 wl0Var2 = fv9Var.y;
            if (wl0Var2 != null && obj != null && wl0Var2.c == 0 && (wl0Var2.b instanceof TL_iv.pageBlockParagraph) && obj.equals("> ")) {
                i = 6;
            }
            if (i != 0 && fv9Var.E != null) {
                fv9Var.post(new rf4(this, fv9Var.y, i, (byte) 14));
            } else {
                ev9 r = fv9.r(fv9Var.y, editable.toString());
                if (r != null && fv9Var.E != null) {
                    fv9Var.post(new eq9(this, fv9Var.y, r, (byte) 3));
                }
            }
            if (!fv9Var.W && ((wl0Var = fv9Var.y) == null || !(wl0Var.b instanceof TL_iv.pageBlockPullquote))) {
                return;
            }
            fv9Var.invalidate();
        }
    }

    @Override
    public final boolean s0(yo9 yo9Var) {
        wl0 wl0Var;
        fv9 fv9Var = this.a;
        cv9 cv9Var = fv9Var.E;
        if (cv9Var == null || (wl0Var = fv9Var.y) == null) {
            return false;
        }
        return ((tq9) cv9Var).a.b4(wl0Var, false);
    }

    @Override
    public final void v0() {
        wl0 wl0Var;
        fv9 fv9Var = this.a;
        cv9 cv9Var = fv9Var.E;
        if (cv9Var != null && (wl0Var = fv9Var.y) != null) {
            ((tq9) cv9Var).a.b4(wl0Var, true);
        }
    }

    @Override
    public final void z(int i, int i2) {
        xp9 xp9Var;
        fv9 fv9Var = this.a;
        cv9 cv9Var = fv9Var.E;
        if (cv9Var != null && fv9Var.y != null && (xp9Var = ((tq9) cv9Var).a.S3) != null) {
            xp9Var.f(i, i2);
        }
    }
}
