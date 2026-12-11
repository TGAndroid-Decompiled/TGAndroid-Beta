package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class dz1 implements TextWatcher {
    public final byte a;
    public boolean b;
    public final ViewGroup c;

    public dz1(ChatActivityEnterView chatActivityEnterView) {
        this.a = (byte) 0;
        this.c = chatActivityEnterView;
        this.b = true;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        az1 az1Var;
        hw1 hw1Var;
        int j;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) viewGroup;
                if (this.b && !chatActivityEnterView.G3 && chatActivityEnterView.H3 <= 0 && (az1Var = chatActivityEnterView.F0) != null && az1Var.hasFocus() && editable != null && !TextUtils.isEmpty(editable.toString().trim()) && (hw1Var = chatActivityEnterView.E3) != null && !hw1Var.z() && !chatActivityEnterView.k6 && chatActivityEnterView.l() != 0 && pc.b(chatActivityEnterView.R, chatActivityEnterView.l()) != null) {
                    am.g3(new jp1(this, (byte) 15), 250L);
                    return;
                }
                return;
            case 1:
                el6 el6Var = (el6) viewGroup;
                ImageView imageView = el6Var.f;
                if (this.b) {
                    if (imageView.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        if (el6Var.E) {
                            imageView.callOnClick();
                        }
                        am.W3(imageView, true, 0.1f, true, true);
                        return;
                    } else if (imageView.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        am.W3(imageView, false, 0.1f, true, true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                bub bubVar = (bub) viewGroup;
                ztb ztbVar = bubVar.s0;
                if (this.b && bubVar.y0 > 0 && bubVar.z0 > 0 && !bubVar.B0 && ztbVar.getLayout() != null) {
                    int height = ztbVar.getLayout().getHeight();
                    float f = am.q.y / 3.0f;
                    float f2 = height;
                    if (f2 > f && (j = Utilities.j((int) ((f / f2) * bubVar.getBaseFontSize()), bubVar.z0, bubVar.y0)) != bubVar.getBaseFontSize()) {
                        bubVar.setBaseFontSize(j);
                        Runnable runnable = bubVar.A0;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                }
                bubVar.t();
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

    public dz1(el6 el6Var, boolean z) {
        this.a = (byte) 1;
        this.c = el6Var;
        this.b = z;
    }

    public dz1(bub bubVar) {
        this.a = (byte) 2;
        this.c = bubVar;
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
