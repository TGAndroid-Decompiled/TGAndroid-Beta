package defpackage;

import android.text.TextWatcher;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.regex.Pattern;
public final class bp2 implements TextWatcher {
    public final byte a;
    public final Object b;
    public Object c;
    public final ViewGroup d;

    public bp2(cp2 cp2Var) {
        this.a = (byte) 0;
        this.d = cp2Var;
        this.b = Pattern.compile("^[0-9a-fA-F]*$");
    }

    @Override
    public final void afterTextChanged(android.text.Editable r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bp2.afterTextChanged(android.text.Editable):void");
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

    public bp2(ImageView imageView, vx6 vx6Var, nl3 nl3Var) {
        this.a = (byte) 1;
        this.b = imageView;
        this.c = vx6Var;
        this.d = nl3Var;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }
}
