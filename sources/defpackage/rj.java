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
public final class rj implements TextWatcher {
    public final byte a;
    public int b;
    public boolean c;
    public Object d;

    public rj(qx3 qx3Var, int i, boolean z) {
        this.a = (byte) 2;
        this.d = qx3Var;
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
                pk pkVar = (pk) this.d;
                if (!this.c) {
                    int length = editable.length();
                    int i2 = this.b;
                    if (length > i2) {
                        this.c = true;
                        editable.delete(i2, editable.length());
                        nm.E3(pkVar);
                        try {
                            pkVar.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        this.c = false;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                fd1 fd1Var = (fd1) this.d;
                yc1 yc1Var = fd1Var.g0;
                vo voVar = fd1Var.w;
                fd1Var.x = Character.codePointCount(editable, 0, editable.length());
                int captionLimit = fd1Var.getCaptionLimit();
                int i3 = fd1Var.x;
                if (i3 + 25 > captionLimit) {
                    str = String.valueOf(captionLimit - i3);
                } else {
                    str = null;
                }
                voVar.a();
                voVar.setText(str);
                if (fd1Var.x >= captionLimit) {
                    i = -1280137;
                } else {
                    i = -1;
                }
                voVar.setTextColor(i);
                if (fd1Var.x > captionLimit && !t9f.h(fd1Var.b0).p() && fd1Var.x < fd1Var.getCaptionPremiumLimit() && fd1Var.x > this.b && (fd1Var.e() || mk7.w1(fd1Var.b0).R3())) {
                    int i4 = -fd1Var.R;
                    fd1Var.R = i4;
                    nm.F3(i4, voVar, null);
                    oy0.APP_ERROR.a();
                }
                int i5 = fd1Var.x;
                this.b = i5;
                if (i5 <= captionLimit) {
                    z = false;
                }
                if (z != this.c) {
                    fd1Var.q(z);
                }
                this.c = z;
                if (!fd1Var.c0) {
                    nm.r(yc1Var);
                    nm.i3(yc1Var, 1500L);
                }
                fd1Var.c0 = false;
                nm.h3(new nt0(this, (byte) 22));
                return;
            case 2:
                int i6 = this.b;
                qx3 qx3Var = (qx3) this.d;
                px3 px3Var = qx3Var.d;
                if (!qx3Var.c) {
                    if (i6 > 0 && editable != null && editable.length() > i6) {
                        qx3Var.c = true;
                        px3Var.setText(editable.subSequence(0, i6));
                        px3Var.setSelection(px3Var.length());
                        qx3Var.c = false;
                    }
                    qx3Var.b(editable);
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
                mn6 mn6Var = (mn6) this.d;
                l7 l7Var = mn6Var.c;
                if (!this.c) {
                    mn6Var.q(true);
                    nm.r(mn6Var.c0);
                    mn6Var.n(false);
                    if (TextUtils.isEmpty(editable)) {
                        mn6Var.H = false;
                    }
                    if (!mn6Var.o(editable.toString())) {
                        mn6Var.s(true);
                        this.c = true;
                        if (l7Var.getSelectionEnd() < l7Var.getText().length()) {
                            z = false;
                        }
                        if (!mn6Var.H) {
                            String str2 = mn6Var.O;
                            l7Var.setText(str2.substring(0, Utilities.j(this.b, str2.length(), 0)));
                            if (z) {
                                l7Var.setSelection(l7Var.getText().length());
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
                fd1 fd1Var = (fd1) this.d;
                ObjectAnimator objectAnimator = fd1Var.j0;
                if (objectAnimator == null || !objectAnimator.isRunning()) {
                    fd1Var.e0 = fd1Var.f.getEditText().getScrollY();
                    fd1Var.d0 = true;
                    return;
                }
                return;
            case 2:
                qx3 qx3Var = (qx3) this.d;
                if (!qx3Var.c) {
                    qx3Var.r = false;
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
                if (!this.c && charSequence != null && ((mn6) this.d).O != null) {
                    this.b = mn6.t(charSequence.toString()).length();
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
                fd1 fd1Var = (fd1) this.d;
                ad1 ad1Var = fd1Var.f;
                if (!ad1Var.getEditText().h) {
                    if (fd1Var.Q == null) {
                        bd1 bd1Var = new bd1(fd1Var, fd1Var.getContext(), fd1Var.y, LaunchActivity.R(), new y73(), (byte) 0);
                        fd1Var.Q = bd1Var;
                        fd1Var.a0 = new xn0(fd1Var.S, bd1Var, 0, false);
                        fd1Var.Q.p(new sw9(fd1Var, (byte) 15));
                        kn0 kn0Var = fd1Var.k0;
                        if (kn0Var != null) {
                            bd1 bd1Var2 = fd1Var.Q;
                            in0 c = kn0Var.c(bd1Var2, null, false);
                            c.q(awg.i(fd1Var.a));
                            bd1Var2.setBackgroundDrawable(c);
                        }
                        fd1Var.b.addView(fd1Var.Q, euh.e(-1, -1, 83));
                        fd1Var.w();
                    }
                    if (fd1Var.Q.getAdapter() != null) {
                        d97 adapter = fd1Var.Q.getAdapter();
                        mk7.w1(fd1Var.b0).b2(Long.valueOf(fd1Var.y));
                        bxb O0 = mk7.w1(fd1Var.b0).O0(Long.valueOf(-fd1Var.y));
                        adapter.getClass();
                        adapter.p0 = O0;
                        fd1Var.Q.getAdapter().U(charSequence, ad1Var.getEditText().getSelectionStart(), null, false, false);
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

    public rj(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.d = viewGroup;
    }

    public rj() {
        this.a = (byte) 3;
    }

    public rj(int i, pk pkVar) {
        this.a = (byte) 0;
        this.b = i;
        this.d = pkVar;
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
