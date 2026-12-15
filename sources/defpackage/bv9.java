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
public final class bv9 implements yo9 {
    public final gv9 a;

    public bv9(gv9 gv9Var) {
        this.a = gv9Var;
    }

    @Override
    public final void F1(zo9 zo9Var) {
        int length;
        SpannableStringBuilder spannableStringBuilder;
        boolean z;
        boolean z2;
        byte b;
        int i;
        zo9 editText;
        Editable text;
        gv9 gv9Var = this.a;
        if (gv9Var.E != null && gv9Var.y != null) {
            String obj = zo9Var.getText().toString();
            ((uq9) gv9Var.E).a.q3.b(gv9Var, null);
            String E = gv9.E(obj);
            if (E != null) {
                ArrayList a = go9.a(E);
                if (!a.isEmpty()) {
                    gv9Var.C((go9) a.get(0));
                    return;
                }
            }
            int p = gv9.p(zo9Var.getText().toString());
            if (p != 0) {
                ((uq9) gv9Var.E).c(gv9Var.y, p);
                return;
            }
            fv9 q = gv9.q(gv9Var.y, zo9Var.getText().toString());
            if (q != null) {
                ((uq9) gv9Var.E).d(gv9Var.y, q.a, q.b, q.c, q.d, q.e);
            } else if ((gv9Var.y.b instanceof TL_iv.pageBlockPullquote) && gv9Var.f.length() > 0) {
                gv9Var.f();
            } else {
                dv9 dv9Var = gv9Var.E;
                wl0 wl0Var = gv9Var.y;
                kr9 kr9Var = ((uq9) dv9Var).a;
                ArrayList arrayList = kr9Var.y4;
                tjc tjcVar = kr9Var.h3;
                ArrayList arrayList2 = kr9Var.u3;
                int indexOf = arrayList2.indexOf(wl0Var);
                if (indexOf >= 0) {
                    yp9 yp9Var = kr9Var.S3;
                    if (yp9Var != null) {
                        yp9Var.d();
                    }
                    View J1 = kr9Var.J1(wl0Var);
                    boolean z3 = J1 instanceof gv9;
                    if (z3) {
                        zo9 editText2 = ((gv9) J1).getEditText();
                        Editable text2 = editText2.getText();
                        length = editText2.getSelectionEnd();
                        spannableStringBuilder = text2;
                    } else {
                        SpannableStringBuilder z4 = gv9.z(wl0Var.b);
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
                            kr9Var.A4();
                            tjcVar.O(false);
                            yp9 yp9Var2 = kr9Var.S3;
                            if (yp9Var2 != null) {
                                yp9Var2.h();
                            }
                            kr9Var.post(new gq9(kr9Var, wl0Var, (byte) 27));
                            return;
                        } else if (wl0Var.c > 0) {
                            kr9Var.w2(indexOf);
                            kr9Var.A4();
                            tjcVar.O(false);
                            yp9 yp9Var3 = kr9Var.S3;
                            if (yp9Var3 != null) {
                                yp9Var3.h();
                            }
                            kr9Var.post(new gq9(kr9Var, wl0Var, (byte) 28));
                            return;
                        }
                    }
                    CharSequence subSequence = spannableStringBuilder.subSequence(0, length);
                    CharSequence subSequence2 = spannableStringBuilder.subSequence(length, spannableStringBuilder.length());
                    TL_iv.PageBlock pageBlock = wl0Var.b;
                    ArrayList arrayList4 = wl0Var.k;
                    if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                        long a2 = io9.a();
                        TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) wl0Var.b).caption;
                        if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                            z = true;
                            kr9Var.v3.put(Long.valueOf(a2), richText);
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
                    gv9.b(pageBlock, subSequence);
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    gv9.b(pageblockparagraph, subSequence2);
                    int i2 = wl0Var.d;
                    if (i2 > 0) {
                        i2++;
                    }
                    wl0 wl0Var2 = new wl0(pageblockparagraph, wl0Var.c, i2);
                    wl0Var2.e = wl0Var.e;
                    wl0Var2.k.addAll(arrayList4);
                    int i3 = indexOf + 1;
                    arrayList2.add(i3, wl0Var2);
                    kr9Var.A4();
                    if (z2) {
                        tjcVar.O(false);
                        yp9 yp9Var4 = kr9Var.S3;
                        if (yp9Var4 != null) {
                            yp9Var4.h();
                        }
                        kr9Var.post(new gq9(kr9Var, wl0Var2, (byte) 29));
                        return;
                    }
                    if (z3 && (text = (editText = ((gv9) J1).getEditText()).getText()) != null && length >= 0 && length < text.length()) {
                        editText.j2 = z;
                        text.delete(length, text.length());
                        editText.j2 = false;
                    }
                    tjcVar.T();
                    kr9Var.x4(i3);
                    int indexOf2 = arrayList.indexOf(wl0Var2);
                    if (indexOf2 < 0) {
                        tjcVar.f();
                    } else {
                        og9 itemAnimator = kr9Var.getItemAnimator();
                        kr9Var.setItemAnimator(null);
                        tjcVar.i(indexOf2);
                        if (wl0Var.d > 0 && (i = indexOf2 + 1) < arrayList.size()) {
                            b = 1;
                            tjcVar.m(i, (arrayList.size() - indexOf2) - 1);
                        } else {
                            b = 1;
                        }
                        kr9Var.post(new hq9(kr9Var, itemAnimator, b));
                    }
                    yp9 yp9Var5 = kr9Var.S3;
                    if (yp9Var5 != null) {
                        yp9Var5.h();
                    }
                    kr9Var.post(new pq9(kr9Var, wl0Var2, (byte) 0));
                }
            }
        }
    }

    @Override
    public final void I(zo9 zo9Var, int i, int i2) {
        dv9 dv9Var;
        hwb textSelectionHelper;
        gv9 gv9Var = this.a;
        if (!gv9Var.G && i != i2 && (dv9Var = gv9Var.E) != null && (textSelectionHelper = ((uq9) dv9Var).a.getTextSelectionHelper()) != null) {
            gv9Var.post(new q01(this, zo9Var, i2, textSelectionHelper, i, (byte) 6));
        }
    }

    @Override
    public final boolean O1(boolean z) {
        wl0 wl0Var;
        gv9 gv9Var = this.a;
        dv9 dv9Var = gv9Var.E;
        if (dv9Var != null && (wl0Var = gv9Var.y) != null) {
            return ((uq9) dv9Var).a.c4(wl0Var, z);
        }
        return false;
    }

    @Override
    public final boolean U(zo9 zo9Var) {
        wl0 wl0Var;
        ClipData primaryClip;
        int indexOf;
        gv9 gv9Var = this.a;
        dv9 dv9Var = gv9Var.E;
        if (dv9Var != null && (wl0Var = gv9Var.y) != null) {
            kr9 kr9Var = ((uq9) dv9Var).a;
            ClipboardManager clipboardManager = (ClipboardManager) kr9Var.getContext().getSystemService("clipboard");
            if (clipboardManager != null && clipboardManager.hasPrimaryClip() && (primaryClip = clipboardManager.getPrimaryClip()) != null && primaryClip.getItemCount() != 0 && primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    String htmlText = primaryClip.getItemAt(0).getHtmlText();
                    if (!TextUtils.isEmpty(htmlText)) {
                        HashMap hashMap = new HashMap();
                        try {
                            ArrayList E4 = kr9Var.E4(rr9.z(htmlText, hashMap));
                            if (!E4.isEmpty() && ((E4.size() != 1 || !kr9.I3((wl0) E4.get(0))) && (indexOf = kr9Var.u3.indexOf(wl0Var)) >= 0)) {
                                int max = Math.max(0, Math.min(zo9Var.getSelectionStart(), zo9Var.getSelectionEnd()));
                                boolean S4 = kr9Var.S4(indexOf, indexOf, max, Math.max(max, Math.max(zo9Var.getSelectionStart(), zo9Var.getSelectionEnd())), E4);
                                if (S4 && !hashMap.isEmpty()) {
                                    kr9Var.v3.putAll(hashMap);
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
        dv9 dv9Var = this.a.E;
        if (dv9Var != null) {
            uq9 uq9Var = (uq9) dv9Var;
            if (charSequence != null && charSequence.length() > 0) {
                uq9Var.a.B4(charSequence.toString());
            }
        }
    }

    @Override
    public final void d(zo9 zo9Var) {
        dv9 dv9Var = this.a.E;
        if (dv9Var != null) {
            kr9 kr9Var = ((uq9) dv9Var).a;
            kr9Var.p4(zo9Var);
            kr9Var.q3.r(zo9Var, true);
        }
    }

    @Override
    public final boolean l() {
        gv9 gv9Var = this.a;
        dv9 dv9Var = gv9Var.E;
        if (dv9Var != null && gv9Var.y != null) {
            return ((uq9) dv9Var).a.c5();
        }
        return false;
    }

    @Override
    public final void l1(Editable editable) {
        wl0 wl0Var;
        gv9 gv9Var = this.a;
        if (gv9Var.y != null) {
            gv9Var.D(editable);
            gv9Var.K();
            gv9.b(gv9Var.y.b, editable);
            gv9Var.B();
            gv9Var.G();
            int i = 0;
            if (gv9Var.m() && !gv9Var.i()) {
                ((TL_iv.pageBlockBlockquote) gv9Var.y.b).collapsed = false;
            }
            gv9Var.H();
            dv9 dv9Var = gv9Var.E;
            if (dv9Var != null) {
                kr9 kr9Var = ((uq9) dv9Var).a;
                yp9 yp9Var = kr9Var.S3;
                if (yp9Var != null) {
                    yp9Var.g();
                }
                kr9Var.q3.onContentChanged();
            }
            dv9 dv9Var2 = gv9Var.E;
            if (dv9Var2 != null) {
                ((uq9) dv9Var2).a.q3.b(gv9Var, gv9.E(editable.toString()));
            }
            String obj = editable.toString();
            wl0 wl0Var2 = gv9Var.y;
            if (wl0Var2 != null && obj != null && wl0Var2.c == 0 && (wl0Var2.b instanceof TL_iv.pageBlockParagraph) && obj.equals("> ")) {
                i = 6;
            }
            if (i != 0 && gv9Var.E != null) {
                gv9Var.post(new sf4(this, gv9Var.y, i, (byte) 14));
            } else {
                fv9 r = gv9.r(gv9Var.y, editable.toString());
                if (r != null && gv9Var.E != null) {
                    gv9Var.post(new fq9(this, gv9Var.y, r, (byte) 3));
                }
            }
            if (!gv9Var.W && ((wl0Var = gv9Var.y) == null || !(wl0Var.b instanceof TL_iv.pageBlockPullquote))) {
                return;
            }
            gv9Var.invalidate();
        }
    }

    @Override
    public final boolean s0(zo9 zo9Var) {
        wl0 wl0Var;
        gv9 gv9Var = this.a;
        dv9 dv9Var = gv9Var.E;
        if (dv9Var == null || (wl0Var = gv9Var.y) == null) {
            return false;
        }
        return ((uq9) dv9Var).a.b4(wl0Var, false);
    }

    @Override
    public final void v0() {
        wl0 wl0Var;
        gv9 gv9Var = this.a;
        dv9 dv9Var = gv9Var.E;
        if (dv9Var != null && (wl0Var = gv9Var.y) != null) {
            ((uq9) dv9Var).a.b4(wl0Var, true);
        }
    }

    @Override
    public final void z(int i, int i2) {
        yp9 yp9Var;
        gv9 gv9Var = this.a;
        dv9 dv9Var = gv9Var.E;
        if (dv9Var != null && gv9Var.y != null && (yp9Var = ((uq9) dv9Var).a.S3) != null) {
            yp9Var.f(i, i2);
        }
    }
}
