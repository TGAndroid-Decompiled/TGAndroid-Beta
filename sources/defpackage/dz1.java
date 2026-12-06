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
        gw1 gw1Var;
        int j;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) viewGroup;
                if (this.b && !chatActivityEnterView.G3 && chatActivityEnterView.H3 <= 0 && (az1Var = chatActivityEnterView.F0) != null && az1Var.hasFocus() && editable != null && !TextUtils.isEmpty(editable.toString().trim()) && (gw1Var = chatActivityEnterView.E3) != null && !gw1Var.z() && !chatActivityEnterView.k6 && chatActivityEnterView.l() != 0 && pc.b(chatActivityEnterView.R, chatActivityEnterView.l()) != null) {
                    ul.f3(new hp1(this, (byte) 15), 250L);
                    return;
                }
                return;
            case 1:
                ak6 ak6Var = (ak6) viewGroup;
                ImageView imageView = ak6Var.f;
                if (this.b) {
                    if (imageView.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        if (ak6Var.E) {
                            imageView.callOnClick();
                        }
                        ul.V3(imageView, true, 0.1f, true, true);
                        return;
                    } else if (imageView.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        ul.V3(imageView, false, 0.1f, true, true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                ktb ktbVar = (ktb) viewGroup;
                itb itbVar = ktbVar.s0;
                if (this.b && ktbVar.y0 > 0 && ktbVar.z0 > 0 && !ktbVar.B0 && itbVar.getLayout() != null) {
                    int height = itbVar.getLayout().getHeight();
                    float f = ul.q.y / 3.0f;
                    float f2 = height;
                    if (f2 > f && (j = Utilities.j((int) ((f / f2) * ktbVar.getBaseFontSize()), ktbVar.z0, ktbVar.y0)) != ktbVar.getBaseFontSize()) {
                        ktbVar.setBaseFontSize(j);
                        Runnable runnable = ktbVar.A0;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                }
                ktbVar.t();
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

    public dz1(ak6 ak6Var, boolean z) {
        this.a = (byte) 1;
        this.c = ak6Var;
        this.b = z;
    }

    public dz1(ktb ktbVar) {
        this.a = (byte) 2;
        this.c = ktbVar;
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
