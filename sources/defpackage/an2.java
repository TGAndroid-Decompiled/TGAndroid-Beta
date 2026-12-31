package defpackage;

import android.text.TextWatcher;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.regex.Pattern;
public final class an2 implements TextWatcher {
    public final byte a;
    public final Object b;
    public Object c;
    public final ViewGroup d;

    public an2(bn2 bn2Var) {
        this.a = (byte) 0;
        this.d = bn2Var;
        this.b = Pattern.compile("^[0-9a-fA-F]*$");
    }

    @Override
    public final void afterTextChanged(android.text.Editable r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.an2.afterTextChanged(android.text.Editable):void");
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.a) {
            case 0:
                this.c = charSequence.toString();
                return;
            default:
                return;
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    public an2(ImageView imageView, eu6 eu6Var, mk3 mk3Var) {
        this.a = (byte) 1;
        this.b = imageView;
        this.c = eu6Var;
        this.d = mk3Var;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }
}
