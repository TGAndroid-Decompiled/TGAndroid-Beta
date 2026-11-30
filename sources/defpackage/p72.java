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
public final class p72 implements zec {
    public final byte a = 0;
    public final boolean[] b;
    public final d51 c;
    public final boolean d;
    public final kqb e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final KeyEvent.Callback j;

    public p72(String str, String[] strArr, ImageView imageView, kqb kqbVar, boolean z, int[] iArr, d51 d51Var, HorizontalScrollView horizontalScrollView, boolean[] zArr) {
        this.f = str;
        this.g = strArr;
        this.h = imageView;
        this.e = kqbVar;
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
        kqb kqbVar = this.e;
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
                        nrb.s(imageView, pqb.q7, kqbVar, PorterDuff.Mode.SRC_IN);
                        if (!z) {
                            int i2 = -iArr[0];
                            iArr[0] = i2;
                            gl.B3(i2, imageView, null);
                        }
                    } else {
                        nrb.s(imageView, pqb.G6, kqbVar, PorterDuff.Mode.SRC_IN);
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
                t55 t55Var = (t55) obj6;
                boolean[] zArr2 = (boolean[]) obj5;
                c cVar = (c) obj4;
                TextView textView = (TextView) obj3;
                dm7 dm7Var = (dm7) callback;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str = (String) obj2;
                if (!zArr[0] && !t55Var.m && !t55Var.n) {
                    boolean z2 = t55Var.p;
                    zArr2[0] = z2;
                    d51Var.setEnabled(z2);
                    if (zArr2[0]) {
                        if (!z) {
                            SpannableStringBuilder r = c.r(wallettransaction.fee, true);
                            CharSequence q = cVar.q(wallettransaction.fee, true);
                            if (TextUtils.isEmpty(q)) {
                                V = sc6.V(null, null, 2131742762, r);
                            } else {
                                V = sc6.V(null, null, 2131742761, r, q);
                            }
                            textView.setText(V);
                            return;
                        }
                        return;
                    }
                    if (str == null) {
                        str = sc6.M0(2131742609, null);
                        x55.m("preview", str);
                    }
                    e31.d0(str, dm7Var.F, kqbVar);
                    return;
                }
                return;
        }
    }

    public p72(boolean[] zArr, t55 t55Var, boolean[] zArr2, d51 d51Var, boolean z, c cVar, TextView textView, dm7 dm7Var, kqb kqbVar) {
        this.b = zArr;
        this.f = t55Var;
        this.g = zArr2;
        this.c = d51Var;
        this.d = z;
        this.h = cVar;
        this.i = textView;
        this.j = dm7Var;
        this.e = kqbVar;
    }
}
