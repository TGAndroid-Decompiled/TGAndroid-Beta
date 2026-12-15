package defpackage;

import android.text.TextWatcher;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.regex.Pattern;
public final class dp2 implements TextWatcher {
    public final byte a;
    public final Object b;
    public Object c;
    public final ViewGroup d;

    public dp2(ep2 ep2Var) {
        this.a = (byte) 0;
        this.d = ep2Var;
        this.b = Pattern.compile("^[0-9a-fA-F]*$");
    }

    @Override
    public final void afterTextChanged(android.text.Editable r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dp2.afterTextChanged(android.text.Editable):void");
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

    public dp2(ImageView imageView, tw6 tw6Var, ol3 ol3Var) {
        this.a = (byte) 1;
        this.b = imageView;
        this.c = tw6Var;
        this.d = ol3Var;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }
}
