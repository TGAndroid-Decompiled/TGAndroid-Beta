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
public final class r3a implements ox9 {
    public final w3a a;

    public r3a(w3a w3aVar) {
        this.a = w3aVar;
    }

    @Override
    public final void F1(px9 px9Var) {
        int length;
        SpannableStringBuilder spannableStringBuilder;
        boolean z;
        boolean z2;
        byte b;
        int i;
        px9 editText;
        Editable text;
        w3a w3aVar = this.a;
        if (w3aVar.H != null && w3aVar.y != null) {
            String obj = px9Var.getText().toString();
            ((lz9) w3aVar.H).a.s3.i(w3aVar, null);
            String E = w3a.E(obj);
            if (E != null) {
                ArrayList a = xw9.a(E);
                if (!a.isEmpty()) {
                    w3aVar.C((xw9) a.get(0));
                    return;
                }
            }
            int p = w3a.p(px9Var.getText().toString());
            if (p != 0) {
                ((lz9) w3aVar.H).c(w3aVar.y, p);
                return;
            }
            v3a q = w3a.q(w3aVar.y, px9Var.getText().toString());
            if (q != null) {
                ((lz9) w3aVar.H).d(w3aVar.y, q.a, q.b, q.c, q.d, q.e);
            } else if ((w3aVar.y.b instanceof TL_iv.pageBlockPullquote) && w3aVar.f.length() > 0) {
                w3aVar.f();
            } else {
                t3a t3aVar = w3aVar.H;
                nn0 nn0Var = w3aVar.y;
                b0a b0aVar = ((lz9) t3aVar).a;
                ArrayList arrayList = b0aVar.A4;
                suc sucVar = b0aVar.j3;
                ArrayList arrayList2 = b0aVar.w3;
                int indexOf = arrayList2.indexOf(nn0Var);
                if (indexOf >= 0) {
                    py9 py9Var = b0aVar.U3;
                    if (py9Var != null) {
                        py9Var.d();
                    }
                    View K1 = b0aVar.K1(nn0Var);
                    boolean z3 = K1 instanceof w3a;
                    if (z3) {
                        px9 editText2 = ((w3a) K1).getEditText();
                        Editable text2 = editText2.getText();
                        length = editText2.getSelectionEnd();
                        spannableStringBuilder = text2;
                    } else {
                        SpannableStringBuilder z4 = w3a.z(nn0Var.b);
                        length = z4.length();
                        spannableStringBuilder = z4;
                    }
                    if (length < 0 || length > spannableStringBuilder.length()) {
                        length = spannableStringBuilder.length();
                    }
                    if (spannableStringBuilder.length() == 0) {
                        if (!nn0Var.k.isEmpty()) {
                            ArrayList arrayList3 = nn0Var.k;
                            arrayList3.remove(arrayList3.size() - 1);
                            b0aVar.B4();
                            sucVar.O(false);
                            py9 py9Var2 = b0aVar.U3;
                            if (py9Var2 != null) {
                                py9Var2.h();
                            }
                            b0aVar.post(new wy9(b0aVar, nn0Var, (byte) 27));
                            return;
                        } else if (nn0Var.c > 0) {
                            b0aVar.x2(indexOf);
                            b0aVar.B4();
                            sucVar.O(false);
                            py9 py9Var3 = b0aVar.U3;
                            if (py9Var3 != null) {
                                py9Var3.h();
                            }
                            b0aVar.post(new wy9(b0aVar, nn0Var, (byte) 28));
                            return;
                        }
                    }
                    CharSequence subSequence = spannableStringBuilder.subSequence(0, length);
                    CharSequence subSequence2 = spannableStringBuilder.subSequence(length, spannableStringBuilder.length());
                    TL_iv.PageBlock pageBlock = nn0Var.b;
                    ArrayList arrayList4 = nn0Var.k;
                    if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                        long a2 = zw9.a();
                        TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) nn0Var.b).caption;
                        if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                            z = true;
                            b0aVar.x3.put(Long.valueOf(a2), richText);
                        } else {
                            z = true;
                        }
                        arrayList4.add(Long.valueOf(a2));
                        pageBlock = new TL_iv.pageBlockParagraph();
                        nn0Var.b = pageBlock;
                        z2 = z;
                    } else {
                        z = true;
                        z2 = false;
                    }
                    w3a.b(pageBlock, subSequence);
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    w3a.b(pageblockparagraph, subSequence2);
                    int i2 = nn0Var.d;
                    if (i2 > 0) {
                        i2++;
                    }
                    nn0 nn0Var2 = new nn0(pageblockparagraph, nn0Var.c, i2);
                    nn0Var2.e = nn0Var.e;
                    nn0Var2.k.addAll(arrayList4);
                    int i3 = indexOf + 1;
                    arrayList2.add(i3, nn0Var2);
                    b0aVar.B4();
                    if (z2) {
                        sucVar.O(false);
                        py9 py9Var4 = b0aVar.U3;
                        if (py9Var4 != null) {
                            py9Var4.h();
                        }
                        b0aVar.post(new wy9(b0aVar, nn0Var2, (byte) 29));
                        return;
                    }
                    if (z3 && (text = (editText = ((w3a) K1).getEditText()).getText()) != null && length >= 0 && length < text.length()) {
                        editText.m2 = z;
                        text.delete(length, text.length());
                        editText.m2 = false;
                    }
                    sucVar.T();
                    b0aVar.y4(i3);
                    int indexOf2 = arrayList.indexOf(nn0Var2);
                    if (indexOf2 < 0) {
                        sucVar.f();
                    } else {
                        ep9 itemAnimator = b0aVar.getItemAnimator();
                        b0aVar.setItemAnimator(null);
                        sucVar.i(indexOf2);
                        if (nn0Var.d > 0 && (i = indexOf2 + 1) < arrayList.size()) {
                            b = 1;
                            sucVar.m(i, (arrayList.size() - indexOf2) - 1);
                        } else {
                            b = 1;
                        }
                        b0aVar.post(new xy9(b0aVar, itemAnimator, b));
                    }
                    py9 py9Var5 = b0aVar.U3;
                    if (py9Var5 != null) {
                        py9Var5.h();
                    }
                    b0aVar.post(new gz9(b0aVar, nn0Var2, (byte) 0));
                }
            }
        }
    }

    @Override
    public final boolean L(px9 px9Var) {
        nn0 nn0Var;
        ClipData primaryClip;
        int indexOf;
        w3a w3aVar = this.a;
        t3a t3aVar = w3aVar.H;
        if (t3aVar != null && (nn0Var = w3aVar.y) != null) {
            b0a b0aVar = ((lz9) t3aVar).a;
            ClipboardManager clipboardManager = (ClipboardManager) b0aVar.getContext().getSystemService("clipboard");
            if (clipboardManager != null && clipboardManager.hasPrimaryClip() && (primaryClip = clipboardManager.getPrimaryClip()) != null && primaryClip.getItemCount() != 0 && primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    String htmlText = primaryClip.getItemAt(0).getHtmlText();
                    if (!TextUtils.isEmpty(htmlText)) {
                        HashMap hashMap = new HashMap();
                        try {
                            ArrayList F4 = b0aVar.F4(i0a.z(htmlText, hashMap));
                            if (!F4.isEmpty() && ((F4.size() != 1 || !b0a.J3((nn0) F4.get(0))) && (indexOf = b0aVar.w3.indexOf(nn0Var)) >= 0)) {
                                int max = Math.max(0, Math.min(px9Var.getSelectionStart(), px9Var.getSelectionEnd()));
                                boolean T4 = b0aVar.T4(indexOf, indexOf, max, Math.max(max, Math.max(px9Var.getSelectionStart(), px9Var.getSelectionEnd())), F4);
                                if (T4 && !hashMap.isEmpty()) {
                                    b0aVar.x3.putAll(hashMap);
                                }
                                return T4;
                            }
                        } catch (Exception e) {
                            tk4.g(e, true);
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
        nn0 nn0Var;
        w3a w3aVar = this.a;
        t3a t3aVar = w3aVar.H;
        if (t3aVar != null && (nn0Var = w3aVar.y) != null) {
            return ((lz9) t3aVar).a.d4(nn0Var, z);
        }
        return false;
    }

    @Override
    public final void Y0(CharSequence charSequence) {
        t3a t3aVar = this.a.H;
        if (t3aVar != null) {
            lz9 lz9Var = (lz9) t3aVar;
            if (charSequence != null && charSequence.length() > 0) {
                lz9Var.a.C4(charSequence.toString());
            }
        }
    }

    @Override
    public final void a(px9 px9Var) {
        t3a t3aVar = this.a.H;
        if (t3aVar != null) {
            b0a b0aVar = ((lz9) t3aVar).a;
            b0aVar.q4(px9Var);
            b0aVar.s3.B(px9Var, true);
        }
    }

    @Override
    public final boolean g() {
        w3a w3aVar = this.a;
        t3a t3aVar = w3aVar.H;
        if (t3aVar != null && w3aVar.y != null) {
            return ((lz9) t3aVar).a.d5();
        }
        return false;
    }

    @Override
    public final void t(int i, int i2) {
        py9 py9Var;
        w3a w3aVar = this.a;
        t3a t3aVar = w3aVar.H;
        if (t3aVar != null && w3aVar.y != null && (py9Var = ((lz9) t3aVar).a.U3) != null) {
            py9Var.f(i, i2);
        }
    }

    @Override
    public final boolean v0(px9 px9Var) {
        nn0 nn0Var;
        w3a w3aVar = this.a;
        t3a t3aVar = w3aVar.H;
        if (t3aVar == null || (nn0Var = w3aVar.y) == null) {
            return false;
        }
        return ((lz9) t3aVar).a.c4(nn0Var, false);
    }

    @Override
    public final void v1(Editable editable) {
        nn0 nn0Var;
        w3a w3aVar = this.a;
        if (w3aVar.y != null) {
            w3aVar.D(editable);
            w3aVar.K();
            w3a.b(w3aVar.y.b, editable);
            w3aVar.B();
            w3aVar.G();
            int i = 0;
            if (w3aVar.m() && !w3aVar.j()) {
                ((TL_iv.pageBlockBlockquote) w3aVar.y.b).collapsed = false;
            }
            w3aVar.H();
            t3a t3aVar = w3aVar.H;
            if (t3aVar != null) {
                b0a b0aVar = ((lz9) t3aVar).a;
                py9 py9Var = b0aVar.U3;
                if (py9Var != null) {
                    py9Var.g();
                }
                b0aVar.s3.onContentChanged();
            }
            t3a t3aVar2 = w3aVar.H;
            if (t3aVar2 != null) {
                ((lz9) t3aVar2).a.s3.i(w3aVar, w3a.E(editable.toString()));
            }
            String obj = editable.toString();
            nn0 nn0Var2 = w3aVar.y;
            if (nn0Var2 != null && obj != null && nn0Var2.c == 0 && (nn0Var2.b instanceof TL_iv.pageBlockParagraph) && obj.equals("> ")) {
                i = 6;
            }
            if (i != 0 && w3aVar.H != null) {
                w3aVar.post(new jk4(this, w3aVar.y, i, (byte) 14));
            } else {
                v3a r = w3a.r(w3aVar.y, editable.toString());
                if (r != null && w3aVar.H != null) {
                    w3aVar.post(new dd9(this, w3aVar.y, r, (byte) 11));
                }
            }
            if (!w3aVar.c0 && ((nn0Var = w3aVar.y) == null || !(nn0Var.b instanceof TL_iv.pageBlockPullquote))) {
                return;
            }
            w3aVar.invalidate();
        }
    }

    @Override
    public final void w0() {
        nn0 nn0Var;
        w3a w3aVar = this.a;
        t3a t3aVar = w3aVar.H;
        if (t3aVar != null && (nn0Var = w3aVar.y) != null) {
            ((lz9) t3aVar).a.c4(nn0Var, true);
        }
    }

    @Override
    public final void x(px9 px9Var, int i, int i2) {
        t3a t3aVar;
        m6c textSelectionHelper;
        w3a w3aVar = this.a;
        if (!w3aVar.J && i != i2 && (t3aVar = w3aVar.H) != null && (textSelectionHelper = ((lz9) t3aVar).a.getTextSelectionHelper()) != null) {
            w3aVar.post(new g21(this, px9Var, i2, textSelectionHelper, i, (byte) 6));
        }
    }
}
