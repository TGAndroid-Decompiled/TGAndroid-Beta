package defpackage;

import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class q72 implements ggc {
    public final byte a = 0;
    public final boolean[] b;
    public final d51 c;
    public final boolean d;
    public final trb e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final KeyEvent.Callback j;

    public q72(String str, String[] strArr, ImageView imageView, trb trbVar, boolean z, int[] iArr, d51 d51Var, HorizontalScrollView horizontalScrollView, boolean[] zArr) {
        this.f = str;
        this.g = strArr;
        this.h = imageView;
        this.e = trbVar;
        this.d = z;
        this.i = iArr;
        this.c = d51Var;
        this.j = horizontalScrollView;
        this.b = zArr;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        CharSequence V;
        byte b = this.a;
        trb trbVar = this.e;
        KeyEvent.Callback callback = this.j;
        Object obj3 = this.i;
        Object obj4 = this.h;
        boolean z = this.d;
        d51 d51Var = this.c;
        Object obj5 = this.g;
        Object obj6 = this.f;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                ImageView imageView = (ImageView) obj4;
                int[] iArr = (int[]) obj3;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) callback;
                Bitmap bitmap = (Bitmap) obj;
                Boolean bool = (Boolean) obj2;
                if (TextUtils.equals((String) obj6, ((String[]) obj5)[0])) {
                    if (bool.booleanValue()) {
                        vsb.s(imageView, xrb.q7, trbVar, PorterDuff.Mode.SRC_IN);
                        if (!z) {
                            int i2 = -iArr[0];
                            iArr[0] = i2;
                            hl.B3(i2, imageView, null);
                        }
                    } else {
                        vsb.s(imageView, xrb.G6, trbVar, PorterDuff.Mode.SRC_IN);
                    }
                    if (bitmap != null) {
                        imageView.setImageBitmap(bitmap);
                    }
                    d51Var.setEnabled(!bool.booleanValue());
                    if (bitmap != null) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    horizontalScrollView.setVisibility(i);
                    zArr[0] = bool.booleanValue();
                    return;
                }
                return;
            default:
                w65 w65Var = (w65) obj6;
                boolean[] zArr2 = (boolean[]) obj5;
                c cVar = (c) obj4;
                TextView textView = (TextView) obj3;
                fn7 fn7Var = (fn7) callback;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str = (String) obj2;
                if (!zArr[0] && !w65Var.m && !w65Var.n) {
                    boolean z2 = w65Var.p;
                    zArr2[0] = z2;
                    d51Var.setEnabled(z2);
                    if (zArr2[0]) {
                        if (!z) {
                            SpannableStringBuilder r = c.r(wallettransaction.fee, true);
                            CharSequence q = cVar.q(wallettransaction.fee, true);
                            if (TextUtils.isEmpty(q)) {
                                V = xd6.V(null, null, 2131742762, r);
                            } else {
                                V = xd6.V(null, null, 2131742761, r, q);
                            }
                            textView.setText(V);
                            return;
                        }
                        return;
                    }
                    if (str == null) {
                        str = xd6.M0(2131742550, null);
                        a75.m("preview", str);
                    }
                    e31.d0(str, fn7Var.F, trbVar);
                    return;
                }
                return;
        }
    }

    public q72(boolean[] zArr, w65 w65Var, boolean[] zArr2, d51 d51Var, boolean z, c cVar, TextView textView, fn7 fn7Var, trb trbVar) {
        this.b = zArr;
        this.f = w65Var;
        this.g = zArr2;
        this.c = d51Var;
        this.d = z;
        this.h = cVar;
        this.i = textView;
        this.j = fn7Var;
        this.e = trbVar;
    }
}
