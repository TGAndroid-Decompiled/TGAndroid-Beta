package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class b02 implements TextWatcher {
    public final byte a;
    public boolean b;
    public final ViewGroup c;

    public b02(ChatActivityEnterView chatActivityEnterView) {
        this.a = (byte) 0;
        this.c = chatActivityEnterView;
        this.b = true;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        yz1 yz1Var;
        zw1 zw1Var;
        int j;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) viewGroup;
                if (this.b && !chatActivityEnterView.J3 && chatActivityEnterView.K3 <= 0 && (yz1Var = chatActivityEnterView.I0) != null && yz1Var.hasFocus() && editable != null && !TextUtils.isEmpty(editable.toString().trim()) && (zw1Var = chatActivityEnterView.H3) != null && !zw1Var.B() && !chatActivityEnterView.n6 && chatActivityEnterView.m() != 0 && qc.b(chatActivityEnterView.U, chatActivityEnterView.m()) != null) {
                    cm.g3(new fq1(this, (byte) 14), 250L);
                    return;
                }
                return;
            case 1:
                kr6 kr6Var = (kr6) viewGroup;
                ImageView imageView = kr6Var.f;
                if (this.b) {
                    if (imageView.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        if (kr6Var.H) {
                            imageView.callOnClick();
                        }
                        cm.W3(imageView, true, 0.1f, true, true);
                        return;
                    } else if (imageView.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        cm.W3(imageView, false, 0.1f, true, true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                b4c b4cVar = (b4c) viewGroup;
                z3c z3cVar = b4cVar.v0;
                if (this.b && b4cVar.B0 > 0 && b4cVar.C0 > 0 && !b4cVar.E0 && z3cVar.getLayout() != null) {
                    int height = z3cVar.getLayout().getHeight();
                    float f = cm.q.y / 3.0f;
                    float f2 = height;
                    if (f2 > f && (j = Utilities.j((int) ((f / f2) * b4cVar.getBaseFontSize()), b4cVar.C0, b4cVar.B0)) != b4cVar.getBaseFontSize()) {
                        b4cVar.setBaseFontSize(j);
                        Runnable runnable = b4cVar.D0;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                }
                b4cVar.t();
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        boolean z = false;
        switch (this.a) {
            case 0:
                if (charSequence == null || TextUtils.isEmpty(charSequence.toString().trim())) {
                    z = true;
                }
                this.b = z;
                return;
            case 1:
                return;
            default:
                if (i3 > 3) {
                    z = true;
                }
                this.b = z;
                return;
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    public b02(kr6 kr6Var, boolean z) {
        this.a = (byte) 1;
        this.c = kr6Var;
        this.b = z;
    }

    public b02(b4c b4cVar) {
        this.a = (byte) 2;
        this.c = b4cVar;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }
}
