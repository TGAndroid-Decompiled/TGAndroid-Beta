package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class hz1 implements TextWatcher {
    public final byte a;
    public boolean b;
    public final ViewGroup c;

    public hz1(ChatActivityEnterView chatActivityEnterView) {
        this.a = (byte) 0;
        this.c = chatActivityEnterView;
        this.b = true;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        ez1 ez1Var;
        kw1 kw1Var;
        int j;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) viewGroup;
                if (this.b && !chatActivityEnterView.G3 && chatActivityEnterView.H3 <= 0 && (ez1Var = chatActivityEnterView.F0) != null && ez1Var.hasFocus() && editable != null && !TextUtils.isEmpty(editable.toString().trim()) && (kw1Var = chatActivityEnterView.E3) != null && !kw1Var.z() && !chatActivityEnterView.k6 && chatActivityEnterView.l() != 0 && qc.b(chatActivityEnterView.R, chatActivityEnterView.l()) != null) {
                    bm.g3(new wj1(this, (byte) 17), 250L);
                    return;
                }
                return;
            case 1:
                fl6 fl6Var = (fl6) viewGroup;
                ImageView imageView = fl6Var.f;
                if (this.b) {
                    if (imageView.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        if (fl6Var.E) {
                            imageView.callOnClick();
                        }
                        bm.W3(imageView, true, 0.1f, true, true);
                        return;
                    } else if (imageView.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        bm.W3(imageView, false, 0.1f, true, true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                gub gubVar = (gub) viewGroup;
                eub eubVar = gubVar.s0;
                if (this.b && gubVar.y0 > 0 && gubVar.z0 > 0 && !gubVar.B0 && eubVar.getLayout() != null) {
                    int height = eubVar.getLayout().getHeight();
                    float f = bm.q.y / 3.0f;
                    float f2 = height;
                    if (f2 > f && (j = Utilities.j((int) ((f / f2) * gubVar.getBaseFontSize()), gubVar.z0, gubVar.y0)) != gubVar.getBaseFontSize()) {
                        gubVar.setBaseFontSize(j);
                        Runnable runnable = gubVar.A0;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                }
                gubVar.t();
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

    public hz1(fl6 fl6Var, boolean z) {
        this.a = (byte) 1;
        this.c = fl6Var;
        this.b = z;
    }

    public hz1(gub gubVar) {
        this.a = (byte) 2;
        this.c = gubVar;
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
