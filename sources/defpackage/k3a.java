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
public final class k3a implements hx9 {
    public final p3a a;

    public k3a(p3a p3aVar) {
        this.a = p3aVar;
    }

    @Override
    public final void G(ix9 ix9Var, int i, int i2) {
        m3a m3aVar;
        qpd textSelectionHelper;
        p3a p3aVar = this.a;
        if (!p3aVar.J && i != i2 && (m3aVar = p3aVar.H) != null && (textSelectionHelper = ((ez9) m3aVar).a.getTextSelectionHelper()) != null) {
            p3aVar.post(new a21(this, ix9Var, i2, textSelectionHelper, i, (byte) 6));
        }
    }

    @Override
    public final void I1(ix9 ix9Var) {
        int length;
        SpannableStringBuilder spannableStringBuilder;
        boolean z;
        boolean z2;
        byte b;
        int i;
        ix9 editText;
        Editable text;
        p3a p3aVar = this.a;
        if (p3aVar.H != null && p3aVar.y != null) {
            String obj = ix9Var.getText().toString();
            ((ez9) p3aVar.H).a.s3.q(p3aVar, null);
            String E = p3a.E(obj);
            if (E != null) {
                ArrayList a = qw9.a(E);
                if (!a.isEmpty()) {
                    p3aVar.C((qw9) a.get(0));
                    return;
                }
            }
            int p = p3a.p(ix9Var.getText().toString());
            if (p != 0) {
                ((ez9) p3aVar.H).c(p3aVar.y, p);
                return;
            }
            o3a q = p3a.q(p3aVar.y, ix9Var.getText().toString());
            if (q != null) {
                ((ez9) p3aVar.H).d(p3aVar.y, q.a, q.b, q.c, q.d, q.e);
            } else if ((p3aVar.y.b instanceof TL_iv.pageBlockPullquote) && p3aVar.f.length() > 0) {
                p3aVar.f();
            } else {
                m3a m3aVar = p3aVar.H;
                jn0 jn0Var = p3aVar.y;
                uz9 uz9Var = ((ez9) m3aVar).a;
                ArrayList arrayList = uz9Var.A4;
                wde wdeVar = uz9Var.j3;
                ArrayList arrayList2 = uz9Var.w3;
                int indexOf = arrayList2.indexOf(jn0Var);
                if (indexOf >= 0) {
                    iy9 iy9Var = uz9Var.U3;
                    if (iy9Var != null) {
                        iy9Var.d();
                    }
                    View L1 = uz9Var.L1(jn0Var);
                    boolean z3 = L1 instanceof p3a;
                    if (z3) {
                        ix9 editText2 = ((p3a) L1).getEditText();
                        Editable text2 = editText2.getText();
                        length = editText2.getSelectionEnd();
                        spannableStringBuilder = text2;
                    } else {
                        SpannableStringBuilder z4 = p3a.z(jn0Var.b);
                        length = z4.length();
                        spannableStringBuilder = z4;
                    }
                    if (length < 0 || length > spannableStringBuilder.length()) {
                        length = spannableStringBuilder.length();
                    }
                    if (spannableStringBuilder.length() == 0) {
                        if (!jn0Var.k.isEmpty()) {
                            ArrayList arrayList3 = jn0Var.k;
                            arrayList3.remove(arrayList3.size() - 1);
                            uz9Var.C4();
                            wdeVar.O(false);
                            iy9 iy9Var2 = uz9Var.U3;
                            if (iy9Var2 != null) {
                                iy9Var2.h();
                            }
                            uz9Var.post(new py9(uz9Var, jn0Var, (byte) 27));
                            return;
                        } else if (jn0Var.c > 0) {
                            uz9Var.y2(indexOf);
                            uz9Var.C4();
                            wdeVar.O(false);
                            iy9 iy9Var3 = uz9Var.U3;
                            if (iy9Var3 != null) {
                                iy9Var3.h();
                            }
                            uz9Var.post(new py9(uz9Var, jn0Var, (byte) 28));
                            return;
                        }
                    }
                    CharSequence subSequence = spannableStringBuilder.subSequence(0, length);
                    CharSequence subSequence2 = spannableStringBuilder.subSequence(length, spannableStringBuilder.length());
                    TL_iv.PageBlock pageBlock = jn0Var.b;
                    ArrayList arrayList4 = jn0Var.k;
                    if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                        long a2 = sw9.a();
                        TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) jn0Var.b).caption;
                        if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                            z = true;
                            uz9Var.x3.put(Long.valueOf(a2), richText);
                        } else {
                            z = true;
                        }
                        arrayList4.add(Long.valueOf(a2));
                        pageBlock = new TL_iv.pageBlockParagraph();
                        jn0Var.b = pageBlock;
                        z2 = z;
                    } else {
                        z = true;
                        z2 = false;
                    }
                    p3a.b(pageBlock, subSequence);
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    p3a.b(pageblockparagraph, subSequence2);
                    int i2 = jn0Var.d;
                    if (i2 > 0) {
                        i2++;
                    }
                    jn0 jn0Var2 = new jn0(pageblockparagraph, jn0Var.c, i2);
                    jn0Var2.e = jn0Var.e;
                    jn0Var2.k.addAll(arrayList4);
                    int i3 = indexOf + 1;
                    arrayList2.add(i3, jn0Var2);
                    uz9Var.C4();
                    if (z2) {
                        wdeVar.O(false);
                        iy9 iy9Var4 = uz9Var.U3;
                        if (iy9Var4 != null) {
                            iy9Var4.h();
                        }
                        uz9Var.post(new py9(uz9Var, jn0Var2, (byte) 29));
                        return;
                    }
                    if (z3 && (text = (editText = ((p3a) L1).getEditText()).getText()) != null && length >= 0 && length < text.length()) {
                        editText.m2 = z;
                        text.delete(length, text.length());
                        editText.m2 = false;
                    }
                    wdeVar.T();
                    uz9Var.z4(i3);
                    int indexOf2 = arrayList.indexOf(jn0Var2);
                    if (indexOf2 < 0) {
                        wdeVar.f();
                    } else {
                        yo9 itemAnimator = uz9Var.getItemAnimator();
                        uz9Var.setItemAnimator(null);
                        wdeVar.i(indexOf2);
                        if (jn0Var.d > 0 && (i = indexOf2 + 1) < arrayList.size()) {
                            b = 1;
                            wdeVar.m(i, (arrayList.size() - indexOf2) - 1);
                        } else {
                            b = 1;
                        }
                        uz9Var.post(new qy9(uz9Var, itemAnimator, b));
                    }
                    iy9 iy9Var5 = uz9Var.U3;
                    if (iy9Var5 != null) {
                        iy9Var5.h();
                    }
                    uz9Var.post(new zy9(uz9Var, jn0Var2, (byte) 0));
                }
            }
        }
    }

    @Override
    public final boolean M(ix9 ix9Var) {
        jn0 jn0Var;
        ClipData primaryClip;
        int indexOf;
        p3a p3aVar = this.a;
        m3a m3aVar = p3aVar.H;
        if (m3aVar != null && (jn0Var = p3aVar.y) != null) {
            uz9 uz9Var = ((ez9) m3aVar).a;
            ClipboardManager clipboardManager = (ClipboardManager) uz9Var.getContext().getSystemService("clipboard");
            if (clipboardManager != null && clipboardManager.hasPrimaryClip() && (primaryClip = clipboardManager.getPrimaryClip()) != null && primaryClip.getItemCount() != 0 && primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    String htmlText = primaryClip.getItemAt(0).getHtmlText();
                    if (!TextUtils.isEmpty(htmlText)) {
                        HashMap hashMap = new HashMap();
                        try {
                            ArrayList G4 = uz9Var.G4(b0a.z(htmlText, hashMap));
                            if (!G4.isEmpty() && ((G4.size() != 1 || !uz9.K3((jn0) G4.get(0))) && (indexOf = uz9Var.w3.indexOf(jn0Var)) >= 0)) {
                                int max = Math.max(0, Math.min(ix9Var.getSelectionStart(), ix9Var.getSelectionEnd()));
                                boolean U4 = uz9Var.U4(indexOf, indexOf, max, Math.max(max, Math.max(ix9Var.getSelectionStart(), ix9Var.getSelectionEnd())), G4);
                                if (U4 && !hashMap.isEmpty()) {
                                    uz9Var.x3.putAll(hashMap);
                                }
                                return U4;
                            }
                        } catch (Exception e) {
                            mk4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
        return false;
    }

    @Override
    public final boolean Q1(boolean z) {
        jn0 jn0Var;
        p3a p3aVar = this.a;
        m3a m3aVar = p3aVar.H;
        if (m3aVar != null && (jn0Var = p3aVar.y) != null) {
            return ((ez9) m3aVar).a.e4(jn0Var, z);
        }
        return false;
    }

    @Override
    public final void a1(CharSequence charSequence) {
        m3a m3aVar = this.a.H;
        if (m3aVar != null) {
            ez9 ez9Var = (ez9) m3aVar;
            if (charSequence != null && charSequence.length() > 0) {
                ez9Var.a.D4(charSequence.toString());
            }
        }
    }

    @Override
    public final void e(ix9 ix9Var) {
        m3a m3aVar = this.a.H;
        if (m3aVar != null) {
            uz9 uz9Var = ((ez9) m3aVar).a;
            uz9Var.r4(ix9Var);
            uz9Var.s3.X(ix9Var, true);
        }
    }

    @Override
    public final boolean p() {
        p3a p3aVar = this.a;
        m3a m3aVar = p3aVar.H;
        if (m3aVar != null && p3aVar.y != null) {
            return ((ez9) m3aVar).a.e5();
        }
        return false;
    }

    @Override
    public final void v(int i, int i2) {
        iy9 iy9Var;
        p3a p3aVar = this.a;
        m3a m3aVar = p3aVar.H;
        if (m3aVar != null && p3aVar.y != null && (iy9Var = ((ez9) m3aVar).a.U3) != null) {
            iy9Var.f(i, i2);
        }
    }

    @Override
    public final boolean w0(ix9 ix9Var) {
        jn0 jn0Var;
        p3a p3aVar = this.a;
        m3a m3aVar = p3aVar.H;
        if (m3aVar == null || (jn0Var = p3aVar.y) == null) {
            return false;
        }
        return ((ez9) m3aVar).a.d4(jn0Var, false);
    }

    @Override
    public final void x0() {
        jn0 jn0Var;
        p3a p3aVar = this.a;
        m3a m3aVar = p3aVar.H;
        if (m3aVar != null && (jn0Var = p3aVar.y) != null) {
            ((ez9) m3aVar).a.d4(jn0Var, true);
        }
    }

    @Override
    public final void z1(Editable editable) {
        jn0 jn0Var;
        p3a p3aVar = this.a;
        if (p3aVar.y != null) {
            p3aVar.D(editable);
            p3aVar.K();
            p3a.b(p3aVar.y.b, editable);
            p3aVar.B();
            p3aVar.G();
            int i = 0;
            if (p3aVar.m() && !p3aVar.j()) {
                ((TL_iv.pageBlockBlockquote) p3aVar.y.b).collapsed = false;
            }
            p3aVar.H();
            m3a m3aVar = p3aVar.H;
            if (m3aVar != null) {
                uz9 uz9Var = ((ez9) m3aVar).a;
                iy9 iy9Var = uz9Var.U3;
                if (iy9Var != null) {
                    iy9Var.g();
                }
                uz9Var.s3.onContentChanged();
            }
            m3a m3aVar2 = p3aVar.H;
            if (m3aVar2 != null) {
                ((ez9) m3aVar2).a.s3.q(p3aVar, p3a.E(editable.toString()));
            }
            String obj = editable.toString();
            jn0 jn0Var2 = p3aVar.y;
            if (jn0Var2 != null && obj != null && jn0Var2.c == 0 && (jn0Var2.b instanceof TL_iv.pageBlockParagraph) && obj.equals("> ")) {
                i = 6;
            }
            if (i != 0 && p3aVar.H != null) {
                p3aVar.post(new ck4(this, p3aVar.y, i, (byte) 14));
            } else {
                o3a r = p3a.r(p3aVar.y, editable.toString());
                if (r != null && p3aVar.H != null) {
                    p3aVar.post(new zc9(this, p3aVar.y, r, (byte) 11));
                }
            }
            if (!p3aVar.c0 && ((jn0Var = p3aVar.y) == null || !(jn0Var.b instanceof TL_iv.pageBlockPullquote))) {
                return;
            }
            p3aVar.invalidate();
        }
    }
}
