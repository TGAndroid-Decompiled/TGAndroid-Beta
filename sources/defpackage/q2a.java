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
public final class q2a implements ow9 {
    public final v2a a;

    public q2a(v2a v2aVar) {
        this.a = v2aVar;
    }

    @Override
    public final void E1(pw9 pw9Var) {
        int length;
        SpannableStringBuilder spannableStringBuilder;
        boolean z;
        boolean z2;
        byte b;
        int i;
        pw9 editText;
        Editable text;
        v2a v2aVar = this.a;
        if (v2aVar.H != null && v2aVar.y != null) {
            String obj = pw9Var.getText().toString();
            ((jy9) v2aVar.H).a.s3.i(v2aVar, null);
            String E = v2a.E(obj);
            if (E != null) {
                ArrayList a = xv9.a(E);
                if (!a.isEmpty()) {
                    v2aVar.C((xv9) a.get(0));
                    return;
                }
            }
            int p = v2a.p(pw9Var.getText().toString());
            if (p != 0) {
                ((jy9) v2aVar.H).c(v2aVar.y, p);
                return;
            }
            u2a q = v2a.q(v2aVar.y, pw9Var.getText().toString());
            if (q != null) {
                ((jy9) v2aVar.H).d(v2aVar.y, q.a, q.b, q.c, q.d, q.e);
            } else if ((v2aVar.y.b instanceof TL_iv.pageBlockPullquote) && v2aVar.f.length() > 0) {
                v2aVar.f();
            } else {
                s2a s2aVar = v2aVar.H;
                mn0 mn0Var = v2aVar.y;
                az9 az9Var = ((jy9) s2aVar).a;
                ArrayList arrayList = az9Var.A4;
                jtc jtcVar = az9Var.j3;
                ArrayList arrayList2 = az9Var.w3;
                int indexOf = arrayList2.indexOf(mn0Var);
                if (indexOf >= 0) {
                    ox9 ox9Var = az9Var.U3;
                    if (ox9Var != null) {
                        ox9Var.d();
                    }
                    View L1 = az9Var.L1(mn0Var);
                    boolean z3 = L1 instanceof v2a;
                    if (z3) {
                        pw9 editText2 = ((v2a) L1).getEditText();
                        Editable text2 = editText2.getText();
                        length = editText2.getSelectionEnd();
                        spannableStringBuilder = text2;
                    } else {
                        SpannableStringBuilder z4 = v2a.z(mn0Var.b);
                        length = z4.length();
                        spannableStringBuilder = z4;
                    }
                    if (length < 0 || length > spannableStringBuilder.length()) {
                        length = spannableStringBuilder.length();
                    }
                    if (spannableStringBuilder.length() == 0) {
                        if (!mn0Var.k.isEmpty()) {
                            ArrayList arrayList3 = mn0Var.k;
                            arrayList3.remove(arrayList3.size() - 1);
                            az9Var.C4();
                            jtcVar.O(false);
                            ox9 ox9Var2 = az9Var.U3;
                            if (ox9Var2 != null) {
                                ox9Var2.h();
                            }
                            az9Var.post(new vx9(az9Var, mn0Var, (byte) 27));
                            return;
                        } else if (mn0Var.c > 0) {
                            az9Var.y2(indexOf);
                            az9Var.C4();
                            jtcVar.O(false);
                            ox9 ox9Var3 = az9Var.U3;
                            if (ox9Var3 != null) {
                                ox9Var3.h();
                            }
                            az9Var.post(new vx9(az9Var, mn0Var, (byte) 28));
                            return;
                        }
                    }
                    CharSequence subSequence = spannableStringBuilder.subSequence(0, length);
                    CharSequence subSequence2 = spannableStringBuilder.subSequence(length, spannableStringBuilder.length());
                    TL_iv.PageBlock pageBlock = mn0Var.b;
                    ArrayList arrayList4 = mn0Var.k;
                    if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                        long a2 = zv9.a();
                        TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) mn0Var.b).caption;
                        if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                            z = true;
                            az9Var.x3.put(Long.valueOf(a2), richText);
                        } else {
                            z = true;
                        }
                        arrayList4.add(Long.valueOf(a2));
                        pageBlock = new TL_iv.pageBlockParagraph();
                        mn0Var.b = pageBlock;
                        z2 = z;
                    } else {
                        z = true;
                        z2 = false;
                    }
                    v2a.b(pageBlock, subSequence);
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    v2a.b(pageblockparagraph, subSequence2);
                    int i2 = mn0Var.d;
                    if (i2 > 0) {
                        i2++;
                    }
                    mn0 mn0Var2 = new mn0(pageblockparagraph, mn0Var.c, i2);
                    mn0Var2.e = mn0Var.e;
                    mn0Var2.k.addAll(arrayList4);
                    int i3 = indexOf + 1;
                    arrayList2.add(i3, mn0Var2);
                    az9Var.C4();
                    if (z2) {
                        jtcVar.O(false);
                        ox9 ox9Var4 = az9Var.U3;
                        if (ox9Var4 != null) {
                            ox9Var4.h();
                        }
                        az9Var.post(new vx9(az9Var, mn0Var2, (byte) 29));
                        return;
                    }
                    if (z3 && (text = (editText = ((v2a) L1).getEditText()).getText()) != null && length >= 0 && length < text.length()) {
                        editText.m2 = z;
                        text.delete(length, text.length());
                        editText.m2 = false;
                    }
                    jtcVar.T();
                    az9Var.z4(i3);
                    int indexOf2 = arrayList.indexOf(mn0Var2);
                    if (indexOf2 < 0) {
                        jtcVar.f();
                    } else {
                        eo9 itemAnimator = az9Var.getItemAnimator();
                        az9Var.setItemAnimator(null);
                        jtcVar.i(indexOf2);
                        if (mn0Var.d > 0 && (i = indexOf2 + 1) < arrayList.size()) {
                            b = 1;
                            jtcVar.m(i, (arrayList.size() - indexOf2) - 1);
                        } else {
                            b = 1;
                        }
                        az9Var.post(new wx9(az9Var, itemAnimator, b));
                    }
                    ox9 ox9Var5 = az9Var.U3;
                    if (ox9Var5 != null) {
                        ox9Var5.h();
                    }
                    az9Var.post(new ey9(az9Var, mn0Var2, (byte) 0));
                }
            }
        }
    }

    @Override
    public final boolean L(pw9 pw9Var) {
        mn0 mn0Var;
        ClipData primaryClip;
        int indexOf;
        v2a v2aVar = this.a;
        s2a s2aVar = v2aVar.H;
        if (s2aVar != null && (mn0Var = v2aVar.y) != null) {
            az9 az9Var = ((jy9) s2aVar).a;
            ClipboardManager clipboardManager = (ClipboardManager) az9Var.getContext().getSystemService("clipboard");
            if (clipboardManager != null && clipboardManager.hasPrimaryClip() && (primaryClip = clipboardManager.getPrimaryClip()) != null && primaryClip.getItemCount() != 0 && primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    String htmlText = primaryClip.getItemAt(0).getHtmlText();
                    if (!TextUtils.isEmpty(htmlText)) {
                        HashMap hashMap = new HashMap();
                        try {
                            ArrayList G4 = az9Var.G4(hz9.z(htmlText, hashMap));
                            if (!G4.isEmpty() && ((G4.size() != 1 || !az9.K3((mn0) G4.get(0))) && (indexOf = az9Var.w3.indexOf(mn0Var)) >= 0)) {
                                int max = Math.max(0, Math.min(pw9Var.getSelectionStart(), pw9Var.getSelectionEnd()));
                                boolean U4 = az9Var.U4(indexOf, indexOf, max, Math.max(max, Math.max(pw9Var.getSelectionStart(), pw9Var.getSelectionEnd())), G4);
                                if (U4 && !hashMap.isEmpty()) {
                                    az9Var.x3.putAll(hashMap);
                                }
                                return U4;
                            }
                        } catch (Exception e) {
                            rk4.g(e, true);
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
        mn0 mn0Var;
        v2a v2aVar = this.a;
        s2a s2aVar = v2aVar.H;
        if (s2aVar != null && (mn0Var = v2aVar.y) != null) {
            return ((jy9) s2aVar).a.e4(mn0Var, z);
        }
        return false;
    }

    @Override
    public final void X0(CharSequence charSequence) {
        s2a s2aVar = this.a.H;
        if (s2aVar != null) {
            jy9 jy9Var = (jy9) s2aVar;
            if (charSequence != null && charSequence.length() > 0) {
                jy9Var.a.D4(charSequence.toString());
            }
        }
    }

    @Override
    public final void a(pw9 pw9Var) {
        s2a s2aVar = this.a.H;
        if (s2aVar != null) {
            az9 az9Var = ((jy9) s2aVar).a;
            az9Var.r4(pw9Var);
            az9Var.s3.B(pw9Var, true);
        }
    }

    @Override
    public final boolean g() {
        v2a v2aVar = this.a;
        s2a s2aVar = v2aVar.H;
        if (s2aVar != null && v2aVar.y != null) {
            return ((jy9) s2aVar).a.e5();
        }
        return false;
    }

    @Override
    public final void t(int i, int i2) {
        ox9 ox9Var;
        v2a v2aVar = this.a;
        s2a s2aVar = v2aVar.H;
        if (s2aVar != null && v2aVar.y != null && (ox9Var = ((jy9) s2aVar).a.U3) != null) {
            ox9Var.f(i, i2);
        }
    }

    @Override
    public final boolean u0(pw9 pw9Var) {
        mn0 mn0Var;
        v2a v2aVar = this.a;
        s2a s2aVar = v2aVar.H;
        if (s2aVar == null || (mn0Var = v2aVar.y) == null) {
            return false;
        }
        return ((jy9) s2aVar).a.d4(mn0Var, false);
    }

    @Override
    public final void u1(Editable editable) {
        mn0 mn0Var;
        v2a v2aVar = this.a;
        if (v2aVar.y != null) {
            v2aVar.D(editable);
            v2aVar.K();
            v2a.b(v2aVar.y.b, editable);
            v2aVar.B();
            v2aVar.G();
            int i = 0;
            if (v2aVar.m() && !v2aVar.j()) {
                ((TL_iv.pageBlockBlockquote) v2aVar.y.b).collapsed = false;
            }
            v2aVar.H();
            s2a s2aVar = v2aVar.H;
            if (s2aVar != null) {
                az9 az9Var = ((jy9) s2aVar).a;
                ox9 ox9Var = az9Var.U3;
                if (ox9Var != null) {
                    ox9Var.g();
                }
                az9Var.s3.onContentChanged();
            }
            s2a s2aVar2 = v2aVar.H;
            if (s2aVar2 != null) {
                ((jy9) s2aVar2).a.s3.i(v2aVar, v2a.E(editable.toString()));
            }
            String obj = editable.toString();
            mn0 mn0Var2 = v2aVar.y;
            if (mn0Var2 != null && obj != null && mn0Var2.c == 0 && (mn0Var2.b instanceof TL_iv.pageBlockParagraph) && obj.equals("> ")) {
                i = 6;
            }
            if (i != 0 && v2aVar.H != null) {
                v2aVar.post(new hk4(this, v2aVar.y, i, (byte) 14));
            } else {
                u2a r = v2a.r(v2aVar.y, editable.toString());
                if (r != null && v2aVar.H != null) {
                    v2aVar.post(new ig9(this, v2aVar.y, r, (byte) 10));
                }
            }
            if (!v2aVar.c0 && ((mn0Var = v2aVar.y) == null || !(mn0Var.b instanceof TL_iv.pageBlockPullquote))) {
                return;
            }
            v2aVar.invalidate();
        }
    }

    @Override
    public final void v0() {
        mn0 mn0Var;
        v2a v2aVar = this.a;
        s2a s2aVar = v2aVar.H;
        if (s2aVar != null && (mn0Var = v2aVar.y) != null) {
            ((jy9) s2aVar).a.d4(mn0Var, true);
        }
    }

    @Override
    public final void x(pw9 pw9Var, int i, int i2) {
        s2a s2aVar;
        f5c textSelectionHelper;
        v2a v2aVar = this.a;
        if (!v2aVar.J && i != i2 && (s2aVar = v2aVar.H) != null && (textSelectionHelper = ((jy9) s2aVar).a.getTextSelectionHelper()) != null) {
            v2aVar.post(new e21(this, pw9Var, i2, textSelectionHelper, i, (byte) 6));
        }
    }
}
