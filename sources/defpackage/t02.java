package defpackage;

import android.text.TextUtils;
import android.text.TextWatcher;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class t02 implements TextWatcher {
    public boolean a;
    public boolean b;
    public String c;
    public boolean d;
    public boolean e;
    public final ChatActivityEnterView f;

    public t02(ChatActivityEnterView chatActivityEnterView) {
        this.f = chatActivityEnterView;
    }

    @Override
    public final void afterTextChanged(android.text.Editable r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t02.afterTextChanged(android.text.Editable):void");
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        nt3 nt3Var;
        if (!this.d) {
            ChatActivityEnterView chatActivityEnterView = this.f;
            if (chatActivityEnterView.x3) {
                if (chatActivityEnterView.o1 && (nt3Var = chatActivityEnterView.m1) != null && nt3Var.r()) {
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
            j12 j12Var = chatActivityEnterView.Y0;
            if (j12Var == null) {
                currentPage = kq7.f1().getInt("selected_page", 0);
            } else {
                currentPage = j12Var.getCurrentPage();
            }
            if (currentPage != 0 && (chatActivityEnterView.B3 || chatActivityEnterView.C3)) {
                z = true;
            } else {
                z = false;
            }
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            if (i2 != 0 ? isEmpty : !isEmpty) {
                if (z) {
                    chatActivityEnterView.U1(false, true);
                }
            }
            if (chatActivityEnterView.a0 != chatActivityEnterView.I0.getLineCount()) {
                if (chatActivityEnterView.I0.getLineCount() >= 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (chatActivityEnterView.a0 >= 4) {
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
                if (!chatActivityEnterView.W && chatActivityEnterView.I0.getMeasuredWidth() > 0) {
                    chatActivityEnterView.n1(chatActivityEnterView.a0, chatActivityEnterView.I0.getLineCount());
                }
                int lineCount = chatActivityEnterView.I0.getLineCount();
                chatActivityEnterView.a0 = lineCount;
                if (lineCount > 2 && charSequence != null && !TextUtils.isEmpty(charSequence.toString().trim())) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                chatActivityEnterView.j2(z6);
                if (chatActivityEnterView.a0 > 2 && charSequence != null && !TextUtils.isEmpty(charSequence.toString().trim())) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                chatActivityEnterView.q2(z7);
            } else {
                this.e = false;
            }
            if (chatActivityEnterView.K3 == 1) {
                return;
            }
            if (chatActivityEnterView.t3 && !chatActivityEnterView.G0 && !chatActivityEnterView.H0 && !chatActivityEnterView.J3 && !chatActivityEnterView.P2 && chatActivityEnterView.R2 == null && i3 > i2 && charSequence.length() > 0 && charSequence.length() == i + i3 && charSequence.charAt(charSequence.length() - 1) == '\n') {
                this.b = true;
            }
            chatActivityEnterView.P2 = false;
            chatActivityEnterView.R(true);
            CharSequence q1 = an.q1(charSequence.toString());
            if (chatActivityEnterView.R3 != null && !chatActivityEnterView.J3) {
                int i4 = i3 + 1;
                if (i2 > i4 || i3 - i2 > 2 || TextUtils.isEmpty(charSequence)) {
                    chatActivityEnterView.Q3 = true;
                }
                t12 t12Var = chatActivityEnterView.R3;
                if (i2 <= i4 && i3 - i2 <= 2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                t12Var.A0(charSequence, z2, false);
            }
            if (chatActivityEnterView.K3 != 2 && i3 - i2 > 1) {
                this.a = true;
            }
            if (chatActivityEnterView.R2 == null && !chatActivityEnterView.Z2 && q1.length() != 0 && chatActivityEnterView.u3 < System.currentTimeMillis() - 5000 && !chatActivityEnterView.J3) {
                chatActivityEnterView.u3 = System.currentTimeMillis();
                t12 t12Var2 = chatActivityEnterView.R3;
                if (t12Var2 != null) {
                    t12Var2.a1();
                }
            }
            chatActivityEnterView.Q2();
        }
    }
}
