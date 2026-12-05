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
public final class us9 implements sm9 {
    public final zs9 a;

    public us9(zs9 zs9Var) {
        this.a = zs9Var;
    }

    @Override
    public final boolean F(tm9 tm9Var) {
        kl0 kl0Var;
        zs9 zs9Var = this.a;
        ws9 ws9Var = zs9Var.E;
        if (ws9Var == null || (kl0Var = zs9Var.y) == null) {
            return false;
        }
        return ((no9) ws9Var).a.a4(kl0Var, false);
    }

    @Override
    public final void G() {
        kl0 kl0Var;
        zs9 zs9Var = this.a;
        ws9 ws9Var = zs9Var.E;
        if (ws9Var != null && (kl0Var = zs9Var.y) != null) {
            ((no9) ws9Var).a.a4(kl0Var, true);
        }
    }

    @Override
    public final void J(CharSequence charSequence) {
        ws9 ws9Var = this.a.E;
        if (ws9Var != null) {
            no9 no9Var = (no9) ws9Var;
            if (charSequence != null && charSequence.length() > 0) {
                no9Var.a.A4(charSequence.toString());
            }
        }
    }

    @Override
    public final void M(Editable editable) {
        int i;
        kl0 kl0Var;
        zs9 zs9Var = this.a;
        if (zs9Var.y != null) {
            zs9Var.D(editable);
            zs9Var.K();
            zs9.b(zs9Var.y.b, editable);
            zs9Var.B();
            zs9Var.G();
            if (zs9Var.m() && !zs9Var.i()) {
                ((TL_iv.pageBlockBlockquote) zs9Var.y.b).collapsed = false;
            }
            zs9Var.H();
            ws9 ws9Var = zs9Var.E;
            if (ws9Var != null) {
                dp9 dp9Var = ((no9) ws9Var).a;
                rn9 rn9Var = dp9Var.R3;
                if (rn9Var != null) {
                    rn9Var.g();
                }
                dp9Var.p3.onContentChanged();
            }
            ws9 ws9Var2 = zs9Var.E;
            if (ws9Var2 != null) {
                ((no9) ws9Var2).a.p3.b(zs9Var, zs9.E(editable.toString()));
            }
            String obj = editable.toString();
            kl0 kl0Var2 = zs9Var.y;
            if (kl0Var2 != null && obj != null && kl0Var2.c == 0 && (kl0Var2.b instanceof TL_iv.pageBlockParagraph) && obj.equals("> ")) {
                i = 6;
            } else {
                i = 0;
            }
            if (i != 0 && zs9Var.E != null) {
                zs9Var.post(new ue4(this, zs9Var.y, i, (byte) 14));
            } else {
                ys9 r = zs9.r(zs9Var.y, editable.toString());
                if (r != null && zs9Var.E != null) {
                    zs9Var.post(new ts9(this, zs9Var.y, r, (byte) 0));
                }
            }
            if (!zs9Var.W && ((kl0Var = zs9Var.y) == null || !(kl0Var.b instanceof TL_iv.pageBlockPullquote))) {
                return;
            }
            zs9Var.invalidate();
        }
    }

    @Override
    public final void P(tm9 tm9Var) {
        int length;
        SpannableStringBuilder spannableStringBuilder;
        boolean z;
        boolean z2;
        byte b;
        int i;
        tm9 editText;
        Editable text;
        zs9 zs9Var = this.a;
        if (zs9Var.E != null && zs9Var.y != null) {
            String obj = tm9Var.getText().toString();
            ((no9) zs9Var.E).a.p3.b(zs9Var, null);
            String E = zs9.E(obj);
            if (E != null) {
                ArrayList a = bm9.a(E);
                if (!a.isEmpty()) {
                    zs9Var.C((bm9) a.get(0));
                    return;
                }
            }
            int p = zs9.p(tm9Var.getText().toString());
            if (p != 0) {
                ((no9) zs9Var.E).c(zs9Var.y, p);
                return;
            }
            ys9 q = zs9.q(zs9Var.y, tm9Var.getText().toString());
            if (q != null) {
                ((no9) zs9Var.E).d(zs9Var.y, q.a, q.b, q.c, q.d, q.e);
            } else if ((zs9Var.y.b instanceof TL_iv.pageBlockPullquote) && zs9Var.f.length() > 0) {
                zs9Var.f();
            } else {
                ws9 ws9Var = zs9Var.E;
                kl0 kl0Var = zs9Var.y;
                dp9 dp9Var = ((no9) ws9Var).a;
                ArrayList arrayList = dp9Var.x4;
                ahc ahcVar = dp9Var.g3;
                ArrayList arrayList2 = dp9Var.t3;
                int indexOf = arrayList2.indexOf(kl0Var);
                if (indexOf >= 0) {
                    rn9 rn9Var = dp9Var.R3;
                    if (rn9Var != null) {
                        rn9Var.d();
                    }
                    View I1 = dp9Var.I1(kl0Var);
                    boolean z3 = I1 instanceof zs9;
                    if (z3) {
                        tm9 editText2 = ((zs9) I1).getEditText();
                        Editable text2 = editText2.getText();
                        length = editText2.getSelectionEnd();
                        spannableStringBuilder = text2;
                    } else {
                        SpannableStringBuilder z4 = zs9.z(kl0Var.b);
                        length = z4.length();
                        spannableStringBuilder = z4;
                    }
                    if (length < 0 || length > spannableStringBuilder.length()) {
                        length = spannableStringBuilder.length();
                    }
                    if (spannableStringBuilder.length() == 0) {
                        if (!kl0Var.k.isEmpty()) {
                            ArrayList arrayList3 = kl0Var.k;
                            arrayList3.remove(arrayList3.size() - 1);
                            dp9Var.z4();
                            ahcVar.O(false);
                            rn9 rn9Var2 = dp9Var.R3;
                            if (rn9Var2 != null) {
                                rn9Var2.h();
                            }
                            dp9Var.post(new yn9(dp9Var, kl0Var, (byte) 27));
                            return;
                        } else if (kl0Var.c > 0) {
                            dp9Var.v2(indexOf);
                            dp9Var.z4();
                            ahcVar.O(false);
                            rn9 rn9Var3 = dp9Var.R3;
                            if (rn9Var3 != null) {
                                rn9Var3.h();
                            }
                            dp9Var.post(new yn9(dp9Var, kl0Var, (byte) 28));
                            return;
                        }
                    }
                    CharSequence subSequence = spannableStringBuilder.subSequence(0, length);
                    CharSequence subSequence2 = spannableStringBuilder.subSequence(length, spannableStringBuilder.length());
                    TL_iv.PageBlock pageBlock = kl0Var.b;
                    ArrayList arrayList4 = kl0Var.k;
                    if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                        long a2 = dm9.a();
                        TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) kl0Var.b).caption;
                        if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                            z = true;
                            dp9Var.u3.put(Long.valueOf(a2), richText);
                        } else {
                            z = true;
                        }
                        arrayList4.add(Long.valueOf(a2));
                        pageBlock = new TL_iv.pageBlockParagraph();
                        kl0Var.b = pageBlock;
                        z2 = z;
                    } else {
                        z = true;
                        z2 = false;
                    }
                    zs9.b(pageBlock, subSequence);
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    zs9.b(pageblockparagraph, subSequence2);
                    int i2 = kl0Var.d;
                    if (i2 > 0) {
                        i2++;
                    }
                    kl0 kl0Var2 = new kl0(pageblockparagraph, kl0Var.c, i2);
                    kl0Var2.e = kl0Var.e;
                    kl0Var2.k.addAll(arrayList4);
                    int i3 = indexOf + 1;
                    arrayList2.add(i3, kl0Var2);
                    dp9Var.z4();
                    if (z2) {
                        ahcVar.O(false);
                        rn9 rn9Var4 = dp9Var.R3;
                        if (rn9Var4 != null) {
                            rn9Var4.h();
                        }
                        dp9Var.post(new yn9(dp9Var, kl0Var2, (byte) 29));
                        return;
                    }
                    if (z3 && (text = (editText = ((zs9) I1).getEditText()).getText()) != null && length >= 0 && length < text.length()) {
                        editText.j2 = z;
                        text.delete(length, text.length());
                        editText.j2 = false;
                    }
                    ahcVar.T();
                    dp9Var.w4(i3);
                    int indexOf2 = arrayList.indexOf(kl0Var2);
                    if (indexOf2 < 0) {
                        ahcVar.f();
                    } else {
                        de9 itemAnimator = dp9Var.getItemAnimator();
                        dp9Var.setItemAnimator(null);
                        ahcVar.i(indexOf2);
                        if (kl0Var.d > 0 && (i = indexOf2 + 1) < arrayList.size()) {
                            b = 1;
                            ahcVar.m(i, (arrayList.size() - indexOf2) - 1);
                        } else {
                            b = 1;
                        }
                        dp9Var.post(new zn9(dp9Var, itemAnimator, b));
                    }
                    rn9 rn9Var5 = dp9Var.R3;
                    if (rn9Var5 != null) {
                        rn9Var5.h();
                    }
                    dp9Var.post(new ho9(dp9Var, kl0Var2, (byte) 0));
                }
            }
        }
    }

    @Override
    public final boolean R(boolean z) {
        kl0 kl0Var;
        zs9 zs9Var = this.a;
        ws9 ws9Var = zs9Var.E;
        if (ws9Var != null && (kl0Var = zs9Var.y) != null) {
            return ((no9) ws9Var).a.b4(kl0Var, z);
        }
        return false;
    }

    @Override
    public final void e(tm9 tm9Var) {
        ws9 ws9Var = this.a.E;
        if (ws9Var != null) {
            dp9 dp9Var = ((no9) ws9Var).a;
            dp9Var.o4(tm9Var);
            dp9Var.p3.g(tm9Var, true);
        }
    }

    @Override
    public final boolean j() {
        zs9 zs9Var = this.a;
        ws9 ws9Var = zs9Var.E;
        if (ws9Var != null && zs9Var.y != null) {
            return ((no9) ws9Var).a.b5();
        }
        return false;
    }

    @Override
    public final void p(int i, int i2) {
        rn9 rn9Var;
        zs9 zs9Var = this.a;
        ws9 ws9Var = zs9Var.E;
        if (ws9Var != null && zs9Var.y != null && (rn9Var = ((no9) ws9Var).a.R3) != null) {
            rn9Var.f(i, i2);
        }
    }

    @Override
    public final void s(tm9 tm9Var, int i, int i2) {
        ws9 ws9Var;
        mtb textSelectionHelper;
        zs9 zs9Var = this.a;
        if (!zs9Var.G && i != i2 && (ws9Var = zs9Var.E) != null && (textSelectionHelper = ((no9) ws9Var).a.getTextSelectionHelper()) != null) {
            zs9Var.post(new g01(this, tm9Var, i2, textSelectionHelper, i, (byte) 6));
        }
    }

    @Override
    public final boolean w(tm9 tm9Var) {
        kl0 kl0Var;
        ClipData primaryClip;
        int indexOf;
        zs9 zs9Var = this.a;
        ws9 ws9Var = zs9Var.E;
        if (ws9Var != null && (kl0Var = zs9Var.y) != null) {
            dp9 dp9Var = ((no9) ws9Var).a;
            ClipboardManager clipboardManager = (ClipboardManager) dp9Var.getContext().getSystemService("clipboard");
            if (clipboardManager != null && clipboardManager.hasPrimaryClip() && (primaryClip = clipboardManager.getPrimaryClip()) != null && primaryClip.getItemCount() != 0 && primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    String htmlText = primaryClip.getItemAt(0).getHtmlText();
                    if (!TextUtils.isEmpty(htmlText)) {
                        HashMap hashMap = new HashMap();
                        try {
                            ArrayList D4 = dp9Var.D4(kp9.z(htmlText, hashMap));
                            if (!D4.isEmpty() && ((D4.size() != 1 || !dp9.H3((kl0) D4.get(0))) && (indexOf = dp9Var.t3.indexOf(kl0Var)) >= 0)) {
                                int max = Math.max(0, Math.min(tm9Var.getSelectionStart(), tm9Var.getSelectionEnd()));
                                boolean R4 = dp9Var.R4(indexOf, indexOf, max, Math.max(max, Math.max(tm9Var.getSelectionStart(), tm9Var.getSelectionEnd())), D4);
                                if (R4 && !hashMap.isEmpty()) {
                                    dp9Var.u3.putAll(hashMap);
                                }
                                return R4;
                            }
                        } catch (Exception e) {
                            ef4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
        return false;
    }
}
