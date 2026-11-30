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
public final class vp9 implements sj9 {
    public final aq9 a;

    public vp9(aq9 aq9Var) {
        this.a = aq9Var;
    }

    @Override
    public final boolean E(tj9 tj9Var) {
        mk0 mk0Var;
        aq9 aq9Var = this.a;
        xp9 xp9Var = aq9Var.E;
        if (xp9Var == null || (mk0Var = aq9Var.y) == null) {
            return false;
        }
        return ((ol9) xp9Var).a.X3(mk0Var, false);
    }

    @Override
    public final void F() {
        mk0 mk0Var;
        aq9 aq9Var = this.a;
        xp9 xp9Var = aq9Var.E;
        if (xp9Var != null && (mk0Var = aq9Var.y) != null) {
            ((ol9) xp9Var).a.X3(mk0Var, true);
        }
    }

    @Override
    public final void K(CharSequence charSequence) {
        xp9 xp9Var = this.a.E;
        if (xp9Var != null) {
            ol9 ol9Var = (ol9) xp9Var;
            if (charSequence != null && charSequence.length() > 0) {
                ol9Var.a.x4(charSequence.toString());
            }
        }
    }

    @Override
    public final void M(Editable editable) {
        mk0 mk0Var;
        aq9 aq9Var = this.a;
        if (aq9Var.y != null) {
            aq9Var.D(editable);
            aq9Var.K();
            aq9.b(aq9Var.y.b, editable);
            aq9Var.B();
            aq9Var.G();
            int i = 0;
            if (aq9Var.m() && !aq9Var.i()) {
                ((TL_iv.pageBlockBlockquote) aq9Var.y.b).collapsed = false;
            }
            aq9Var.H();
            xp9 xp9Var = aq9Var.E;
            if (xp9Var != null) {
                em9 em9Var = ((ol9) xp9Var).a;
                rk9 rk9Var = em9Var.R3;
                if (rk9Var != null) {
                    rk9Var.g();
                }
                em9Var.p3.onContentChanged();
            }
            xp9 xp9Var2 = aq9Var.E;
            if (xp9Var2 != null) {
                ((ol9) xp9Var2).a.p3.b(aq9Var, aq9.E(editable.toString()));
            }
            String obj = editable.toString();
            mk0 mk0Var2 = aq9Var.y;
            if (mk0Var2 != null && obj != null && mk0Var2.c == 0 && (mk0Var2.b instanceof TL_iv.pageBlockParagraph) && obj.equals("> ")) {
                i = 6;
            }
            if (i != 0 && aq9Var.E != null) {
                aq9Var.post(new uc4(this, aq9Var.y, i, (byte) 14));
            } else {
                zp9 r = aq9.r(aq9Var.y, editable.toString());
                if (r != null && aq9Var.E != null) {
                    aq9Var.post(new h98(this, aq9Var.y, r, (byte) 29));
                }
            }
            if (!aq9Var.W && ((mk0Var = aq9Var.y) == null || !(mk0Var.b instanceof TL_iv.pageBlockPullquote))) {
                return;
            }
            aq9Var.invalidate();
        }
    }

    @Override
    public final void Q(tj9 tj9Var) {
        int length;
        SpannableStringBuilder spannableStringBuilder;
        boolean z;
        boolean z2;
        byte b;
        int i;
        tj9 editText;
        Editable text;
        aq9 aq9Var = this.a;
        if (aq9Var.E != null && aq9Var.y != null) {
            String obj = tj9Var.getText().toString();
            ((ol9) aq9Var.E).a.p3.b(aq9Var, null);
            String E = aq9.E(obj);
            if (E != null) {
                ArrayList a = bj9.a(E);
                if (!a.isEmpty()) {
                    aq9Var.C((bj9) a.get(0));
                    return;
                }
            }
            int p = aq9.p(tj9Var.getText().toString());
            if (p != 0) {
                ((ol9) aq9Var.E).c(aq9Var.y, p);
                return;
            }
            zp9 q = aq9.q(aq9Var.y, tj9Var.getText().toString());
            if (q != null) {
                ((ol9) aq9Var.E).d(aq9Var.y, q.a, q.b, q.c, q.d, q.e);
            } else if ((aq9Var.y.b instanceof TL_iv.pageBlockPullquote) && aq9Var.f.length() > 0) {
                aq9Var.f();
            } else {
                xp9 xp9Var = aq9Var.E;
                mk0 mk0Var = aq9Var.y;
                em9 em9Var = ((ol9) xp9Var).a;
                ArrayList arrayList = em9Var.x4;
                jdc jdcVar = em9Var.g3;
                ArrayList arrayList2 = em9Var.t3;
                int indexOf = arrayList2.indexOf(mk0Var);
                if (indexOf >= 0) {
                    rk9 rk9Var = em9Var.R3;
                    if (rk9Var != null) {
                        rk9Var.d();
                    }
                    View F1 = em9Var.F1(mk0Var);
                    boolean z3 = F1 instanceof aq9;
                    if (z3) {
                        tj9 editText2 = ((aq9) F1).getEditText();
                        Editable text2 = editText2.getText();
                        length = editText2.getSelectionEnd();
                        spannableStringBuilder = text2;
                    } else {
                        SpannableStringBuilder z4 = aq9.z(mk0Var.b);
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
                            em9Var.w4();
                            jdcVar.O(false);
                            rk9 rk9Var2 = em9Var.R3;
                            if (rk9Var2 != null) {
                                rk9Var2.h();
                            }
                            em9Var.post(new yk9(em9Var, mk0Var, (byte) 27));
                            return;
                        } else if (mk0Var.c > 0) {
                            em9Var.s2(indexOf);
                            em9Var.w4();
                            jdcVar.O(false);
                            rk9 rk9Var3 = em9Var.R3;
                            if (rk9Var3 != null) {
                                rk9Var3.h();
                            }
                            em9Var.post(new yk9(em9Var, mk0Var, (byte) 28));
                            return;
                        }
                    }
                    CharSequence subSequence = spannableStringBuilder.subSequence(0, length);
                    CharSequence subSequence2 = spannableStringBuilder.subSequence(length, spannableStringBuilder.length());
                    TL_iv.PageBlock pageBlock = mk0Var.b;
                    ArrayList arrayList4 = mk0Var.k;
                    if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                        long a2 = dj9.a();
                        TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) mk0Var.b).caption;
                        if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                            z = true;
                            em9Var.u3.put(Long.valueOf(a2), richText);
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
                    aq9.b(pageBlock, subSequence);
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    aq9.b(pageblockparagraph, subSequence2);
                    int i2 = mk0Var.d;
                    if (i2 > 0) {
                        i2++;
                    }
                    mk0 mk0Var2 = new mk0(pageblockparagraph, mk0Var.c, i2);
                    mk0Var2.e = mk0Var.e;
                    mk0Var2.k.addAll(arrayList4);
                    int i3 = indexOf + 1;
                    arrayList2.add(i3, mk0Var2);
                    em9Var.w4();
                    if (z2) {
                        jdcVar.O(false);
                        rk9 rk9Var4 = em9Var.R3;
                        if (rk9Var4 != null) {
                            rk9Var4.h();
                        }
                        em9Var.post(new yk9(em9Var, mk0Var2, (byte) 29));
                        return;
                    }
                    if (z3 && (text = (editText = ((aq9) F1).getEditText()).getText()) != null && length >= 0 && length < text.length()) {
                        editText.j2 = z;
                        text.delete(length, text.length());
                        editText.j2 = false;
                    }
                    jdcVar.T();
                    em9Var.t4(i3);
                    int indexOf2 = arrayList.indexOf(mk0Var2);
                    if (indexOf2 < 0) {
                        jdcVar.f();
                    } else {
                        cb9 itemAnimator = em9Var.getItemAnimator();
                        em9Var.setItemAnimator(null);
                        jdcVar.i(indexOf2);
                        if (mk0Var.d > 0 && (i = indexOf2 + 1) < arrayList.size()) {
                            b = 1;
                            jdcVar.l(i, (arrayList.size() - indexOf2) - 1);
                        } else {
                            b = 1;
                        }
                        em9Var.post(new zk9(em9Var, itemAnimator, b));
                    }
                    rk9 rk9Var5 = em9Var.R3;
                    if (rk9Var5 != null) {
                        rk9Var5.h();
                    }
                    em9Var.post(new il9(em9Var, mk0Var2, (byte) 0));
                }
            }
        }
    }

    @Override
    public final boolean S(boolean z) {
        mk0 mk0Var;
        aq9 aq9Var = this.a;
        xp9 xp9Var = aq9Var.E;
        if (xp9Var != null && (mk0Var = aq9Var.y) != null) {
            return ((ol9) xp9Var).a.Y3(mk0Var, z);
        }
        return false;
    }

    @Override
    public final void e(tj9 tj9Var) {
        xp9 xp9Var = this.a.E;
        if (xp9Var != null) {
            em9 em9Var = ((ol9) xp9Var).a;
            em9Var.l4(tj9Var);
            em9Var.p3.u(tj9Var, true);
        }
    }

    @Override
    public final boolean h() {
        aq9 aq9Var = this.a;
        xp9 xp9Var = aq9Var.E;
        if (xp9Var != null && aq9Var.y != null) {
            return ((ol9) xp9Var).a.Y4();
        }
        return false;
    }

    @Override
    public final void m(int i, int i2) {
        rk9 rk9Var;
        aq9 aq9Var = this.a;
        xp9 xp9Var = aq9Var.E;
        if (xp9Var != null && aq9Var.y != null && (rk9Var = ((ol9) xp9Var).a.R3) != null) {
            rk9Var.f(i, i2);
        }
    }

    @Override
    public final void q(tj9 tj9Var, int i, int i2) {
        xp9 xp9Var;
        ypb textSelectionHelper;
        aq9 aq9Var = this.a;
        if (!aq9Var.G && i != i2 && (xp9Var = aq9Var.E) != null && (textSelectionHelper = ((ol9) xp9Var).a.getTextSelectionHelper()) != null) {
            aq9Var.post(new iz0(this, tj9Var, i2, textSelectionHelper, i, (byte) 6));
        }
    }

    @Override
    public final boolean v(tj9 tj9Var) {
        mk0 mk0Var;
        ClipData primaryClip;
        int indexOf;
        aq9 aq9Var = this.a;
        xp9 xp9Var = aq9Var.E;
        if (xp9Var != null && (mk0Var = aq9Var.y) != null) {
            em9 em9Var = ((ol9) xp9Var).a;
            ClipboardManager clipboardManager = (ClipboardManager) em9Var.getContext().getSystemService("clipboard");
            if (clipboardManager != null && clipboardManager.hasPrimaryClip() && (primaryClip = clipboardManager.getPrimaryClip()) != null && primaryClip.getItemCount() != 0 && primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    String htmlText = primaryClip.getItemAt(0).getHtmlText();
                    if (!TextUtils.isEmpty(htmlText)) {
                        HashMap hashMap = new HashMap();
                        try {
                            ArrayList A4 = em9Var.A4(lm9.z(htmlText, hashMap));
                            if (!A4.isEmpty() && ((A4.size() != 1 || !em9.E3((mk0) A4.get(0))) && (indexOf = em9Var.t3.indexOf(mk0Var)) >= 0)) {
                                int max = Math.max(0, Math.min(tj9Var.getSelectionStart(), tj9Var.getSelectionEnd()));
                                boolean O4 = em9Var.O4(indexOf, indexOf, max, Math.max(max, Math.max(tj9Var.getSelectionStart(), tj9Var.getSelectionEnd())), A4);
                                if (O4 && !hashMap.isEmpty()) {
                                    em9Var.u3.putAll(hashMap);
                                }
                                return O4;
                            }
                        } catch (Exception e) {
                            ed4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
        return false;
    }
}
