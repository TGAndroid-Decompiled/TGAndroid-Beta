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
public final class cu9 implements co9 {
    public final hu9 a;

    public cu9(hu9 hu9Var) {
        this.a = hu9Var;
    }

    @Override
    public final boolean C1(boolean z) {
        nm0 nm0Var;
        hu9 hu9Var = this.a;
        eu9 eu9Var = hu9Var.H;
        if (eu9Var != null && (nm0Var = hu9Var.y) != null) {
            return ((wp9) eu9Var).a.e4(nm0Var, z);
        }
        return false;
    }

    @Override
    public final void D(do9 do9Var, int i, int i2) {
        eu9 eu9Var;
        che textSelectionHelper;
        hu9 hu9Var = this.a;
        if (!hu9Var.J && i != i2 && (eu9Var = hu9Var.H) != null && (textSelectionHelper = ((wp9) eu9Var).a.getTextSelectionHelper()) != null) {
            hu9Var.post(new y01(this, do9Var, i2, textSelectionHelper, i, (byte) 6));
        }
    }

    @Override
    public final void F0(CharSequence charSequence) {
        eu9 eu9Var = this.a.H;
        if (eu9Var != null) {
            wp9 wp9Var = (wp9) eu9Var;
            if (charSequence != null && charSequence.length() > 0) {
                wp9Var.a.D4(charSequence.toString());
            }
        }
    }

    @Override
    public final boolean M(do9 do9Var) {
        nm0 nm0Var;
        ClipData primaryClip;
        int indexOf;
        hu9 hu9Var = this.a;
        eu9 eu9Var = hu9Var.H;
        if (eu9Var != null && (nm0Var = hu9Var.y) != null) {
            mq9 mq9Var = ((wp9) eu9Var).a;
            ClipboardManager clipboardManager = (ClipboardManager) mq9Var.getContext().getSystemService("clipboard");
            if (clipboardManager != null && clipboardManager.hasPrimaryClip() && (primaryClip = clipboardManager.getPrimaryClip()) != null && primaryClip.getItemCount() != 0 && primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    String htmlText = primaryClip.getItemAt(0).getHtmlText();
                    if (!TextUtils.isEmpty(htmlText)) {
                        HashMap hashMap = new HashMap();
                        try {
                            ArrayList G4 = mq9Var.G4(tq9.z(htmlText, hashMap));
                            if (!G4.isEmpty() && ((G4.size() != 1 || !mq9.K3((nm0) G4.get(0))) && (indexOf = mq9Var.w3.indexOf(nm0Var)) >= 0)) {
                                int max = Math.max(0, Math.min(do9Var.getSelectionStart(), do9Var.getSelectionEnd()));
                                boolean U4 = mq9Var.U4(indexOf, indexOf, max, Math.max(max, Math.max(do9Var.getSelectionStart(), do9Var.getSelectionEnd())), G4);
                                if (U4 && !hashMap.isEmpty()) {
                                    mq9Var.x3.putAll(hashMap);
                                }
                                return U4;
                            }
                        } catch (Exception e) {
                            tg4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
        return false;
    }

    @Override
    public final boolean S(do9 do9Var) {
        nm0 nm0Var;
        hu9 hu9Var = this.a;
        eu9 eu9Var = hu9Var.H;
        if (eu9Var == null || (nm0Var = hu9Var.y) == null) {
            return false;
        }
        return ((wp9) eu9Var).a.d4(nm0Var, false);
    }

    @Override
    public final void a(do9 do9Var) {
        eu9 eu9Var = this.a.H;
        if (eu9Var != null) {
            mq9 mq9Var = ((wp9) eu9Var).a;
            mq9Var.r4(do9Var);
            mq9Var.s3.L(do9Var, true);
        }
    }

    @Override
    public final boolean h() {
        hu9 hu9Var = this.a;
        eu9 eu9Var = hu9Var.H;
        if (eu9Var != null && hu9Var.y != null) {
            return ((wp9) eu9Var).a.e5();
        }
        return false;
    }

    @Override
    public final void h1(Editable editable) {
        nm0 nm0Var;
        hu9 hu9Var = this.a;
        if (hu9Var.y != null) {
            hu9Var.D(editable);
            hu9Var.K();
            hu9.b(hu9Var.y.b, editable);
            hu9Var.B();
            hu9Var.G();
            int i = 0;
            if (hu9Var.m() && !hu9Var.j()) {
                ((TL_iv.pageBlockBlockquote) hu9Var.y.b).collapsed = false;
            }
            hu9Var.H();
            eu9 eu9Var = hu9Var.H;
            if (eu9Var != null) {
                mq9 mq9Var = ((wp9) eu9Var).a;
                bp9 bp9Var = mq9Var.U3;
                if (bp9Var != null) {
                    bp9Var.g();
                }
                mq9Var.s3.onContentChanged();
            }
            eu9 eu9Var2 = hu9Var.H;
            if (eu9Var2 != null) {
                ((wp9) eu9Var2).a.s3.c(hu9Var, hu9.E(editable.toString()));
            }
            String obj = editable.toString();
            nm0 nm0Var2 = hu9Var.y;
            if (nm0Var2 != null && obj != null && nm0Var2.c == 0 && (nm0Var2.b instanceof TL_iv.pageBlockParagraph) && obj.equals("> ")) {
                i = 6;
            }
            if (i != 0 && hu9Var.H != null) {
                hu9Var.post(new kg4(this, hu9Var.y, i, (byte) 14));
            } else {
                gu9 r = hu9.r(hu9Var.y, editable.toString());
                if (r != null && hu9Var.H != null) {
                    hu9Var.post(new d89(this, hu9Var.y, r, (byte) 10));
                }
            }
            if (!hu9Var.c0 && ((nm0Var = hu9Var.y) == null || !(nm0Var.b instanceof TL_iv.pageBlockPullquote))) {
                return;
            }
            hu9Var.invalidate();
        }
    }

    @Override
    public final void q0() {
        nm0 nm0Var;
        hu9 hu9Var = this.a;
        eu9 eu9Var = hu9Var.H;
        if (eu9Var != null && (nm0Var = hu9Var.y) != null) {
            ((wp9) eu9Var).a.d4(nm0Var, true);
        }
    }

    @Override
    public final void w1(do9 do9Var) {
        int length;
        SpannableStringBuilder spannableStringBuilder;
        boolean z;
        boolean z2;
        byte b;
        int i;
        do9 editText;
        Editable text;
        hu9 hu9Var = this.a;
        if (hu9Var.H != null && hu9Var.y != null) {
            String obj = do9Var.getText().toString();
            ((wp9) hu9Var.H).a.s3.c(hu9Var, null);
            String E = hu9.E(obj);
            if (E != null) {
                ArrayList a = ln9.a(E);
                if (!a.isEmpty()) {
                    hu9Var.C((ln9) a.get(0));
                    return;
                }
            }
            int p = hu9.p(do9Var.getText().toString());
            if (p != 0) {
                ((wp9) hu9Var.H).c(hu9Var.y, p);
                return;
            }
            gu9 q = hu9.q(hu9Var.y, do9Var.getText().toString());
            if (q != null) {
                ((wp9) hu9Var.H).d(hu9Var.y, q.a, q.b, q.c, q.d, q.e);
            } else if ((hu9Var.y.b instanceof TL_iv.pageBlockPullquote) && hu9Var.f.length() > 0) {
                hu9Var.f();
            } else {
                eu9 eu9Var = hu9Var.H;
                nm0 nm0Var = hu9Var.y;
                mq9 mq9Var = ((wp9) eu9Var).a;
                ArrayList arrayList = mq9Var.A4;
                o4f o4fVar = mq9Var.j3;
                ArrayList arrayList2 = mq9Var.w3;
                int indexOf = arrayList2.indexOf(nm0Var);
                if (indexOf >= 0) {
                    bp9 bp9Var = mq9Var.U3;
                    if (bp9Var != null) {
                        bp9Var.d();
                    }
                    View L1 = mq9Var.L1(nm0Var);
                    boolean z3 = L1 instanceof hu9;
                    if (z3) {
                        do9 editText2 = ((hu9) L1).getEditText();
                        Editable text2 = editText2.getText();
                        length = editText2.getSelectionEnd();
                        spannableStringBuilder = text2;
                    } else {
                        SpannableStringBuilder z4 = hu9.z(nm0Var.b);
                        length = z4.length();
                        spannableStringBuilder = z4;
                    }
                    if (length < 0 || length > spannableStringBuilder.length()) {
                        length = spannableStringBuilder.length();
                    }
                    if (spannableStringBuilder.length() == 0) {
                        if (!nm0Var.k.isEmpty()) {
                            ArrayList arrayList3 = nm0Var.k;
                            arrayList3.remove(arrayList3.size() - 1);
                            mq9Var.C4();
                            o4fVar.O(false);
                            bp9 bp9Var2 = mq9Var.U3;
                            if (bp9Var2 != null) {
                                bp9Var2.h();
                            }
                            mq9Var.post(new ip9(mq9Var, nm0Var, (byte) 27));
                            return;
                        } else if (nm0Var.c > 0) {
                            mq9Var.y2(indexOf);
                            mq9Var.C4();
                            o4fVar.O(false);
                            bp9 bp9Var3 = mq9Var.U3;
                            if (bp9Var3 != null) {
                                bp9Var3.h();
                            }
                            mq9Var.post(new ip9(mq9Var, nm0Var, (byte) 28));
                            return;
                        }
                    }
                    CharSequence subSequence = spannableStringBuilder.subSequence(0, length);
                    CharSequence subSequence2 = spannableStringBuilder.subSequence(length, spannableStringBuilder.length());
                    TL_iv.PageBlock pageBlock = nm0Var.b;
                    ArrayList arrayList4 = nm0Var.k;
                    if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                        long a2 = nn9.a();
                        TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) nm0Var.b).caption;
                        if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                            z = true;
                            mq9Var.x3.put(Long.valueOf(a2), richText);
                        } else {
                            z = true;
                        }
                        arrayList4.add(Long.valueOf(a2));
                        pageBlock = new TL_iv.pageBlockParagraph();
                        nm0Var.b = pageBlock;
                        z2 = z;
                    } else {
                        z = true;
                        z2 = false;
                    }
                    hu9.b(pageBlock, subSequence);
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    hu9.b(pageblockparagraph, subSequence2);
                    int i2 = nm0Var.d;
                    if (i2 > 0) {
                        i2++;
                    }
                    nm0 nm0Var2 = new nm0(pageblockparagraph, nm0Var.c, i2);
                    nm0Var2.e = nm0Var.e;
                    nm0Var2.k.addAll(arrayList4);
                    int i3 = indexOf + 1;
                    arrayList2.add(i3, nm0Var2);
                    mq9Var.C4();
                    if (z2) {
                        o4fVar.O(false);
                        bp9 bp9Var4 = mq9Var.U3;
                        if (bp9Var4 != null) {
                            bp9Var4.h();
                        }
                        mq9Var.post(new ip9(mq9Var, nm0Var2, (byte) 29));
                        return;
                    }
                    if (z3 && (text = (editText = ((hu9) L1).getEditText()).getText()) != null && length >= 0 && length < text.length()) {
                        editText.m2 = z;
                        text.delete(length, text.length());
                        editText.m2 = false;
                    }
                    o4fVar.T();
                    mq9Var.z4(i3);
                    int indexOf2 = arrayList.indexOf(nm0Var2);
                    if (indexOf2 < 0) {
                        o4fVar.f();
                    } else {
                        tf9 itemAnimator = mq9Var.getItemAnimator();
                        mq9Var.setItemAnimator(null);
                        o4fVar.i(indexOf2);
                        if (nm0Var.d > 0 && (i = indexOf2 + 1) < arrayList.size()) {
                            b = 1;
                            o4fVar.m(i, (arrayList.size() - indexOf2) - 1);
                        } else {
                            b = 1;
                        }
                        mq9Var.post(new jp9(mq9Var, itemAnimator, b));
                    }
                    bp9 bp9Var5 = mq9Var.U3;
                    if (bp9Var5 != null) {
                        bp9Var5.h();
                    }
                    mq9Var.post(new rp9(mq9Var, nm0Var2, (byte) 0));
                }
            }
        }
    }

    @Override
    public final void x(int i, int i2) {
        bp9 bp9Var;
        hu9 hu9Var = this.a;
        eu9 eu9Var = hu9Var.H;
        if (eu9Var != null && hu9Var.y != null && (bp9Var = ((wp9) eu9Var).a.U3) != null) {
            bp9Var.f(i, i2);
        }
    }
}
