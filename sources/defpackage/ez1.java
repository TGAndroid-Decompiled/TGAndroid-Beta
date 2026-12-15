package defpackage;

import android.text.TextUtils;
import android.text.TextWatcher;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ez1 implements TextWatcher {
    public boolean a;
    public boolean b;
    public String c;
    public boolean d;
    public boolean e;
    public final ChatActivityEnterView f;

    public ez1(ChatActivityEnterView chatActivityEnterView) {
        this.f = chatActivityEnterView;
    }

    @Override
    public final void afterTextChanged(android.text.Editable r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ez1.afterTextChanged(android.text.Editable):void");
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        zp3 zp3Var;
        if (!this.d) {
            ChatActivityEnterView chatActivityEnterView = this.f;
            if (chatActivityEnterView.u3) {
                if (chatActivityEnterView.l1 && (zp3Var = chatActivityEnterView.j1) != null && zp3Var.r()) {
                    return;
                }
                this.c = charSequence.toString();
            }
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        int currentPage;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        if (!this.d) {
            ChatActivityEnterView chatActivityEnterView = this.f;
            tz1 tz1Var = chatActivityEnterView.V0;
            if (tz1Var == null) {
                currentPage = mj7.d1().getInt("selected_page", 0);
            } else {
                currentPage = tz1Var.getCurrentPage();
            }
            if (currentPage != 0 && (chatActivityEnterView.y3 || chatActivityEnterView.z3)) {
                z = true;
            } else {
                z = false;
            }
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            if (i2 != 0 ? isEmpty : !isEmpty) {
                if (z) {
                    chatActivityEnterView.N1(false, true);
                }
            }
            if (chatActivityEnterView.U != chatActivityEnterView.F0.getLineCount()) {
                if (chatActivityEnterView.F0.getLineCount() >= 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (chatActivityEnterView.U >= 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z3 != z4) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                this.e = z5;
                if (!chatActivityEnterView.T && chatActivityEnterView.F0.getMeasuredWidth() > 0) {
                    chatActivityEnterView.g1(chatActivityEnterView.U, chatActivityEnterView.F0.getLineCount());
                }
                int lineCount = chatActivityEnterView.F0.getLineCount();
                chatActivityEnterView.U = lineCount;
                if (lineCount > 2 && charSequence != null && !TextUtils.isEmpty(charSequence.toString().trim())) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                chatActivityEnterView.c2(z6);
                if (chatActivityEnterView.U > 2 && charSequence != null && !TextUtils.isEmpty(charSequence.toString().trim())) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                chatActivityEnterView.j2(z7);
            } else {
                this.e = false;
            }
            if (chatActivityEnterView.H3 == 1) {
                return;
            }
            if (chatActivityEnterView.q3 && !chatActivityEnterView.D0 && !chatActivityEnterView.E0 && !chatActivityEnterView.G3 && !chatActivityEnterView.M2 && chatActivityEnterView.O2 == null && i3 > i2 && charSequence.length() > 0 && charSequence.length() == i + i3 && charSequence.charAt(charSequence.length() - 1) == '\n') {
                this.b = true;
            }
            chatActivityEnterView.M2 = false;
            chatActivityEnterView.Q(true);
            CharSequence p1 = bm.p1(charSequence.toString());
            if (chatActivityEnterView.O3 != null && !chatActivityEnterView.G3) {
                int i4 = i3 + 1;
                if (i2 > i4 || i3 - i2 > 2 || TextUtils.isEmpty(charSequence)) {
                    chatActivityEnterView.N3 = true;
                }
                e02 e02Var = chatActivityEnterView.O3;
                if (i2 <= i4 && i3 - i2 <= 2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                e02Var.w0(charSequence, z2, false);
            }
            if (chatActivityEnterView.H3 != 2 && i3 - i2 > 1) {
                this.a = true;
            }
            if (chatActivityEnterView.O2 == null && !chatActivityEnterView.W2 && p1.length() != 0 && chatActivityEnterView.r3 < System.currentTimeMillis() - 5000 && !chatActivityEnterView.G3) {
                chatActivityEnterView.r3 = System.currentTimeMillis();
                e02 e02Var2 = chatActivityEnterView.O3;
                if (e02Var2 != null) {
                    e02Var2.Y0();
                }
            }
            chatActivityEnterView.H2();
        }
    }
}
