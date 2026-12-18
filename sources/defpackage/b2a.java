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
public final class b2a implements xv9 {
    public final g2a a;

    public b2a(g2a g2aVar) {
        this.a = g2aVar;
    }

    @Override
    public final void F(yv9 yv9Var, int i, int i2) {
        d2a d2aVar;
        k4c textSelectionHelper;
        g2a g2aVar = this.a;
        if (!g2aVar.J && i != i2 && (d2aVar = g2aVar.H) != null && (textSelectionHelper = ((tx9) d2aVar).a.getTextSelectionHelper()) != null) {
            g2aVar.post(new g11(this, yv9Var, i2, textSelectionHelper, i, (byte) 6));
        }
    }

    @Override
    public final void F1(yv9 yv9Var) {
        int length;
        SpannableStringBuilder spannableStringBuilder;
        boolean z;
        boolean z2;
        byte b;
        int i;
        yv9 editText;
        Editable text;
        g2a g2aVar = this.a;
        if (g2aVar.H != null && g2aVar.y != null) {
            String obj = yv9Var.getText().toString();
            ((tx9) g2aVar.H).a.t3.d(g2aVar, null);
            String E = g2a.E(obj);
            if (E != null) {
                ArrayList a = fv9.a(E);
                if (!a.isEmpty()) {
                    g2aVar.C((fv9) a.get(0));
                    return;
                }
            }
            int p = g2a.p(yv9Var.getText().toString());
            if (p != 0) {
                ((tx9) g2aVar.H).c(g2aVar.y, p);
                return;
            }
            f2a q = g2a.q(g2aVar.y, yv9Var.getText().toString());
            if (q != null) {
                ((tx9) g2aVar.H).d(g2aVar.y, q.a, q.b, q.c, q.d, q.e);
            } else if ((g2aVar.y.b instanceof TL_iv.pageBlockPullquote) && g2aVar.f.length() > 0) {
                g2aVar.f();
            } else {
                d2a d2aVar = g2aVar.H;
                mm0 mm0Var = g2aVar.y;
                ky9 ky9Var = ((tx9) d2aVar).a;
                ArrayList arrayList = ky9Var.B4;
                ksc kscVar = ky9Var.k3;
                ArrayList arrayList2 = ky9Var.x3;
                int indexOf = arrayList2.indexOf(mm0Var);
                if (indexOf >= 0) {
                    xw9 xw9Var = ky9Var.V3;
                    if (xw9Var != null) {
                        xw9Var.d();
                    }
                    View J1 = ky9Var.J1(mm0Var);
                    boolean z3 = J1 instanceof g2a;
                    if (z3) {
                        yv9 editText2 = ((g2a) J1).getEditText();
                        Editable text2 = editText2.getText();
                        length = editText2.getSelectionEnd();
                        spannableStringBuilder = text2;
                    } else {
                        SpannableStringBuilder z4 = g2a.z(mm0Var.b);
                        length = z4.length();
                        spannableStringBuilder = z4;
                    }
                    if (length < 0 || length > spannableStringBuilder.length()) {
                        length = spannableStringBuilder.length();
                    }
                    if (spannableStringBuilder.length() == 0) {
                        if (!mm0Var.k.isEmpty()) {
                            ArrayList arrayList3 = mm0Var.k;
                            arrayList3.remove(arrayList3.size() - 1);
                            ky9Var.A4();
                            kscVar.O(false);
                            xw9 xw9Var2 = ky9Var.V3;
                            if (xw9Var2 != null) {
                                xw9Var2.h();
                            }
                            ky9Var.post(new ex9(ky9Var, mm0Var, (byte) 27));
                            return;
                        } else if (mm0Var.c > 0) {
                            ky9Var.w2(indexOf);
                            ky9Var.A4();
                            kscVar.O(false);
                            xw9 xw9Var3 = ky9Var.V3;
                            if (xw9Var3 != null) {
                                xw9Var3.h();
                            }
                            ky9Var.post(new ex9(ky9Var, mm0Var, (byte) 28));
                            return;
                        }
                    }
                    CharSequence subSequence = spannableStringBuilder.subSequence(0, length);
                    CharSequence subSequence2 = spannableStringBuilder.subSequence(length, spannableStringBuilder.length());
                    TL_iv.PageBlock pageBlock = mm0Var.b;
                    ArrayList arrayList4 = mm0Var.k;
                    if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                        long a2 = hv9.a();
                        TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) mm0Var.b).caption;
                        if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                            z = true;
                            ky9Var.y3.put(Long.valueOf(a2), richText);
                        } else {
                            z = true;
                        }
                        arrayList4.add(Long.valueOf(a2));
                        pageBlock = new TL_iv.pageBlockParagraph();
                        mm0Var.b = pageBlock;
                        z2 = z;
                    } else {
                        z = true;
                        z2 = false;
                    }
                    g2a.b(pageBlock, subSequence);
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    g2a.b(pageblockparagraph, subSequence2);
                    int i2 = mm0Var.d;
                    if (i2 > 0) {
                        i2++;
                    }
                    mm0 mm0Var2 = new mm0(pageblockparagraph, mm0Var.c, i2);
                    mm0Var2.e = mm0Var.e;
                    mm0Var2.k.addAll(arrayList4);
                    int i3 = indexOf + 1;
                    arrayList2.add(i3, mm0Var2);
                    ky9Var.A4();
                    if (z2) {
                        kscVar.O(false);
                        xw9 xw9Var4 = ky9Var.V3;
                        if (xw9Var4 != null) {
                            xw9Var4.h();
                        }
                        ky9Var.post(new ex9(ky9Var, mm0Var2, (byte) 29));
                        return;
                    }
                    if (z3 && (text = (editText = ((g2a) J1).getEditText()).getText()) != null && length >= 0 && length < text.length()) {
                        editText.m2 = z;
                        text.delete(length, text.length());
                        editText.m2 = false;
                    }
                    kscVar.T();
                    ky9Var.x4(i3);
                    int indexOf2 = arrayList.indexOf(mm0Var2);
                    if (indexOf2 < 0) {
                        kscVar.f();
                    } else {
                        ln9 itemAnimator = ky9Var.getItemAnimator();
                        ky9Var.setItemAnimator(null);
                        kscVar.i(indexOf2);
                        if (mm0Var.d > 0 && (i = indexOf2 + 1) < arrayList.size()) {
                            b = 1;
                            kscVar.m(i, (arrayList.size() - indexOf2) - 1);
                        } else {
                            b = 1;
                        }
                        ky9Var.post(new fx9(ky9Var, itemAnimator, b));
                    }
                    xw9 xw9Var5 = ky9Var.V3;
                    if (xw9Var5 != null) {
                        xw9Var5.h();
                    }
                    ky9Var.post(new ox9(ky9Var, mm0Var2, (byte) 0));
                }
            }
        }
    }

    @Override
    public final boolean N(yv9 yv9Var) {
        mm0 mm0Var;
        ClipData primaryClip;
        int indexOf;
        g2a g2aVar = this.a;
        d2a d2aVar = g2aVar.H;
        if (d2aVar != null && (mm0Var = g2aVar.y) != null) {
            ky9 ky9Var = ((tx9) d2aVar).a;
            ClipboardManager clipboardManager = (ClipboardManager) ky9Var.getContext().getSystemService("clipboard");
            if (clipboardManager != null && clipboardManager.hasPrimaryClip() && (primaryClip = clipboardManager.getPrimaryClip()) != null && primaryClip.getItemCount() != 0 && primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    String htmlText = primaryClip.getItemAt(0).getHtmlText();
                    if (!TextUtils.isEmpty(htmlText)) {
                        HashMap hashMap = new HashMap();
                        try {
                            ArrayList E4 = ky9Var.E4(ry9.z(htmlText, hashMap));
                            if (!E4.isEmpty() && ((E4.size() != 1 || !ky9.I3((mm0) E4.get(0))) && (indexOf = ky9Var.x3.indexOf(mm0Var)) >= 0)) {
                                int max = Math.max(0, Math.min(yv9Var.getSelectionStart(), yv9Var.getSelectionEnd()));
                                boolean S4 = ky9Var.S4(indexOf, indexOf, max, Math.max(max, Math.max(yv9Var.getSelectionStart(), yv9Var.getSelectionEnd())), E4);
                                if (S4 && !hashMap.isEmpty()) {
                                    ky9Var.y3.putAll(hashMap);
                                }
                                return S4;
                            }
                        } catch (Exception e) {
                            pj4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
        return false;
    }

    @Override
    public final boolean N1(boolean z) {
        mm0 mm0Var;
        g2a g2aVar = this.a;
        d2a d2aVar = g2aVar.H;
        if (d2aVar != null && (mm0Var = g2aVar.y) != null) {
            return ((tx9) d2aVar).a.c4(mm0Var, z);
        }
        return false;
    }

    @Override
    public final void Z0(CharSequence charSequence) {
        d2a d2aVar = this.a.H;
        if (d2aVar != null) {
            tx9 tx9Var = (tx9) d2aVar;
            if (charSequence != null && charSequence.length() > 0) {
                tx9Var.a.B4(charSequence.toString());
            }
        }
    }

    @Override
    public final void a(yv9 yv9Var) {
        d2a d2aVar = this.a.H;
        if (d2aVar != null) {
            ky9 ky9Var = ((tx9) d2aVar).a;
            ky9Var.p4(yv9Var);
            ky9Var.t3.x(yv9Var, true);
        }
    }

    @Override
    public final boolean l() {
        g2a g2aVar = this.a;
        d2a d2aVar = g2aVar.H;
        if (d2aVar != null && g2aVar.y != null) {
            return ((tx9) d2aVar).a.c5();
        }
        return false;
    }

    @Override
    public final void u(int i, int i2) {
        xw9 xw9Var;
        g2a g2aVar = this.a;
        d2a d2aVar = g2aVar.H;
        if (d2aVar != null && g2aVar.y != null && (xw9Var = ((tx9) d2aVar).a.V3) != null) {
            xw9Var.f(i, i2);
        }
    }

    @Override
    public final boolean w0(yv9 yv9Var) {
        mm0 mm0Var;
        g2a g2aVar = this.a;
        d2a d2aVar = g2aVar.H;
        if (d2aVar == null || (mm0Var = g2aVar.y) == null) {
            return false;
        }
        return ((tx9) d2aVar).a.b4(mm0Var, false);
    }

    @Override
    public final void w1(Editable editable) {
        mm0 mm0Var;
        g2a g2aVar = this.a;
        if (g2aVar.y != null) {
            g2aVar.D(editable);
            g2aVar.K();
            g2a.b(g2aVar.y.b, editable);
            g2aVar.B();
            g2aVar.G();
            int i = 0;
            if (g2aVar.m() && !g2aVar.i()) {
                ((TL_iv.pageBlockBlockquote) g2aVar.y.b).collapsed = false;
            }
            g2aVar.H();
            d2a d2aVar = g2aVar.H;
            if (d2aVar != null) {
                ky9 ky9Var = ((tx9) d2aVar).a;
                xw9 xw9Var = ky9Var.V3;
                if (xw9Var != null) {
                    xw9Var.g();
                }
                ky9Var.t3.onContentChanged();
            }
            d2a d2aVar2 = g2aVar.H;
            if (d2aVar2 != null) {
                ((tx9) d2aVar2).a.t3.d(g2aVar, g2a.E(editable.toString()));
            }
            String obj = editable.toString();
            mm0 mm0Var2 = g2aVar.y;
            if (mm0Var2 != null && obj != null && mm0Var2.c == 0 && (mm0Var2.b instanceof TL_iv.pageBlockParagraph) && obj.equals("> ")) {
                i = 6;
            }
            if (i != 0 && g2aVar.H != null) {
                g2aVar.post(new fj4(this, g2aVar.y, i, (byte) 14));
            } else {
                f2a r = g2a.r(g2aVar.y, editable.toString());
                if (r != null && g2aVar.H != null) {
                    g2aVar.post(new es9(this, g2aVar.y, r, (byte) 6));
                }
            }
            if (!g2aVar.c0 && ((mm0Var = g2aVar.y) == null || !(mm0Var.b instanceof TL_iv.pageBlockPullquote))) {
                return;
            }
            g2aVar.invalidate();
        }
    }

    @Override
    public final void x0() {
        mm0 mm0Var;
        g2a g2aVar = this.a;
        d2a d2aVar = g2aVar.H;
        if (d2aVar != null && (mm0Var = g2aVar.y) != null) {
            ((tx9) d2aVar).a.b4(mm0Var, true);
        }
    }
}
