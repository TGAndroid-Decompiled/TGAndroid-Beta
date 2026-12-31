package defpackage;

import android.animation.ObjectAnimator;
import android.text.Editable;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.CharacterStyle;
import android.text.style.ParagraphStyle;
import android.text.style.SuggestionSpan;
import android.util.Pair;
import android.view.ViewGroup;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.ui.LaunchActivity;
public final class tj implements TextWatcher {
    public final byte a;
    public int b;
    public boolean c;
    public Object d;

    public tj(zv3 zv3Var, int i, boolean z) {
        this.a = (byte) 2;
        this.d = zv3Var;
        this.b = i;
        this.c = z;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String str;
        int i;
        boolean z = true;
        switch (this.a) {
            case 0:
                rk rkVar = (rk) this.d;
                if (!this.c) {
                    int length = editable.length();
                    int i2 = this.b;
                    if (length > i2) {
                        this.c = true;
                        editable.delete(i2, editable.length());
                        pm.E3(rkVar);
                        try {
                            rkVar.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        this.c = false;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                qc1 qc1Var = (qc1) this.d;
                jc1 jc1Var = qc1Var.g0;
                xo xoVar = qc1Var.w;
                qc1Var.x = Character.codePointCount(editable, 0, editable.length());
                int captionLimit = qc1Var.getCaptionLimit();
                int i3 = qc1Var.x;
                if (i3 + 25 > captionLimit) {
                    str = String.valueOf(captionLimit - i3);
                } else {
                    str = null;
                }
                xoVar.a();
                xoVar.setText(str);
                if (qc1Var.x >= captionLimit) {
                    i = -1280137;
                } else {
                    i = -1;
                }
                xoVar.setTextColor(i);
                if (qc1Var.x > captionLimit && !zhf.h(qc1Var.b0).p() && qc1Var.x < qc1Var.getCaptionPremiumLimit() && qc1Var.x > this.b && (qc1Var.e() || gg7.w1(qc1Var.b0).R3())) {
                    int i4 = -qc1Var.R;
                    qc1Var.R = i4;
                    pm.F3(i4, xoVar, null);
                    dy0.APP_ERROR.a();
                }
                int i5 = qc1Var.x;
                this.b = i5;
                if (i5 <= captionLimit) {
                    z = false;
                }
                if (z != this.c) {
                    qc1Var.q(z);
                }
                this.c = z;
                if (!qc1Var.c0) {
                    pm.r(jc1Var);
                    pm.i3(jc1Var, 1500L);
                }
                qc1Var.c0 = false;
                pm.h3(new ct0(this, (byte) 22));
                return;
            case 2:
                int i6 = this.b;
                zv3 zv3Var = (zv3) this.d;
                yv3 yv3Var = zv3Var.d;
                if (!zv3Var.c) {
                    if (i6 > 0 && editable != null && editable.length() > i6) {
                        zv3Var.c = true;
                        yv3Var.setText(editable.subSequence(0, i6));
                        yv3Var.setSelection(yv3Var.length());
                        zv3Var.c = false;
                    }
                    zv3Var.b(editable);
                }
                if (this.c) {
                    return;
                }
                while (true) {
                    int indexOf = editable.toString().indexOf("\n");
                    if (indexOf >= 0) {
                        editable.delete(indexOf, indexOf + 1);
                    } else {
                        return;
                    }
                }
            case 3:
                return;
            default:
                vj6 vj6Var = (vj6) this.d;
                n7 n7Var = vj6Var.c;
                if (!this.c) {
                    vj6Var.p(true);
                    pm.r(vj6Var.c0);
                    vj6Var.n(false);
                    if (TextUtils.isEmpty(editable)) {
                        vj6Var.H = false;
                    }
                    if (!vj6Var.o(editable.toString())) {
                        vj6Var.r(true);
                        this.c = true;
                        if (n7Var.getSelectionEnd() < n7Var.getText().length()) {
                            z = false;
                        }
                        if (!vj6Var.H) {
                            String str2 = vj6Var.O;
                            n7Var.setText(str2.substring(0, Utilities.j(this.b, str2.length(), 0)));
                            if (z) {
                                n7Var.setSelection(n7Var.getText().length());
                            }
                        }
                        this.c = false;
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        int i4 = 0;
        switch (this.a) {
            case 0:
                return;
            case 1:
                qc1 qc1Var = (qc1) this.d;
                ObjectAnimator objectAnimator = qc1Var.j0;
                if (objectAnimator == null || !objectAnimator.isRunning()) {
                    qc1Var.e0 = qc1Var.f.getEditText().getScrollY();
                    qc1Var.d0 = true;
                    return;
                }
                return;
            case 2:
                zv3 zv3Var = (zv3) this.d;
                if (!zv3Var.c) {
                    zv3Var.r = false;
                    return;
                }
                return;
            case 3:
                if (!this.c) {
                    HashMap hashMap = new HashMap();
                    boolean z = charSequence instanceof Spannable;
                    if (z) {
                        Spannable spannable = (Spannable) charSequence;
                        CharacterStyle[] characterStyleArr = (CharacterStyle[]) spannable.getSpans(0, spannable.length(), CharacterStyle.class);
                        ParagraphStyle[] paragraphStyleArr = (ParagraphStyle[]) spannable.getSpans(0, spannable.length(), ParagraphStyle.class);
                        if (characterStyleArr != null && characterStyleArr.length > 0) {
                            for (CharacterStyle characterStyle : characterStyleArr) {
                                if (characterStyle != null && !(characterStyle instanceof SuggestionSpan)) {
                                    hashMap.put(characterStyle, new Pair(Integer.valueOf(spannable.getSpanStart(characterStyle)), Integer.valueOf(spannable.getSpanEnd(characterStyle))));
                                }
                            }
                        }
                        if (paragraphStyleArr != null && paragraphStyleArr.length > 0) {
                            for (ParagraphStyle paragraphStyle : paragraphStyleArr) {
                                if (paragraphStyle != null && !(paragraphStyle instanceof SuggestionSpan)) {
                                    hashMap.put(paragraphStyle, new Pair(Integer.valueOf(spannable.getSpanStart(paragraphStyle)), Integer.valueOf(spannable.getSpanEnd(paragraphStyle))));
                                }
                            }
                        }
                    }
                    this.d = hashMap;
                    if (z) {
                        i4 = ((SuggestionSpan[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), SuggestionSpan.class)).length;
                    }
                    this.b = i4;
                    return;
                }
                return;
            default:
                if (!this.c && charSequence != null && ((vj6) this.d).O != null) {
                    this.b = vj6.s(charSequence.toString()).length();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        int i4;
        switch (this.a) {
            case 0:
                return;
            case 1:
                qc1 qc1Var = (qc1) this.d;
                lc1 lc1Var = qc1Var.f;
                if (!lc1Var.getEditText().h) {
                    if (qc1Var.Q == null) {
                        mc1 mc1Var = new mc1(qc1Var, qc1Var.getContext(), qc1Var.y, LaunchActivity.R(), new j63(), (byte) 0);
                        qc1Var.Q = mc1Var;
                        qc1Var.a0 = new rn0(qc1Var.S, mc1Var, 0, false);
                        qc1Var.Q.p(new tq9(qc1Var, (byte) 15));
                        en0 en0Var = qc1Var.k0;
                        if (en0Var != null) {
                            mc1 mc1Var2 = qc1Var.Q;
                            cn0 c = en0Var.c(mc1Var2, null, false);
                            c.q(u3h.i(qc1Var.a));
                            mc1Var2.setBackgroundDrawable(c);
                        }
                        qc1Var.b.addView(qc1Var.Q, g2i.e(-1, -1, 83));
                        qc1Var.w();
                    }
                    if (qc1Var.Q.getAdapter() != null) {
                        d57 adapter = qc1Var.Q.getAdapter();
                        gg7.w1(qc1Var.b0).b2(Long.valueOf(qc1Var.y));
                        iqb O0 = gg7.w1(qc1Var.b0).O0(Long.valueOf(-qc1Var.y));
                        adapter.getClass();
                        adapter.p0 = O0;
                        qc1Var.Q.getAdapter().U(charSequence, lc1Var.getEditText().getSelectionStart(), null, false, false);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                return;
            case 3:
                if (!this.c) {
                    boolean z = charSequence instanceof Spannable;
                    if (z) {
                        i4 = ((SuggestionSpan[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), SuggestionSpan.class)).length;
                    } else {
                        i4 = 0;
                    }
                    HashMap hashMap = (HashMap) this.d;
                    if (hashMap != null) {
                        if ((i4 > 0 || this.b > 0) && i == 0 && i2 == i3) {
                            this.c = true;
                            if (z) {
                                Spannable spannable = (Spannable) charSequence;
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (spannable.getSpanStart(entry.getKey()) == -1) {
                                        spannable.setSpan(entry.getKey(), ((Integer) ((Pair) entry.getValue()).first).intValue(), ((Integer) ((Pair) entry.getValue()).second).intValue(), 33);
                                    }
                                }
                            }
                            this.c = false;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    public tj(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.d = viewGroup;
    }

    public tj() {
        this.a = (byte) 3;
    }

    public tj(int i, rk rkVar) {
        this.a = (byte) 0;
        this.b = i;
        this.d = rkVar;
    }

    private final void a(Editable editable) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void e(int i, int i2, int i3, CharSequence charSequence) {
    }
}
