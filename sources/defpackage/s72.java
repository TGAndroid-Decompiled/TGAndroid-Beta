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
public final class s72 implements rjf {
    public final byte a = 0;
    public final boolean[] b;
    public final k61 c;
    public final boolean d;
    public final wue e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final KeyEvent.Callback j;

    public s72(String str, String[] strArr, ImageView imageView, wue wueVar, boolean z, int[] iArr, k61 k61Var, HorizontalScrollView horizontalScrollView, boolean[] zArr) {
        this.f = str;
        this.g = strArr;
        this.h = imageView;
        this.e = wueVar;
        this.d = z;
        this.i = iArr;
        this.c = k61Var;
        this.j = horizontalScrollView;
        this.b = zArr;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        CharSequence V;
        byte b = this.a;
        wue wueVar = this.e;
        KeyEvent.Callback callback = this.j;
        Object obj3 = this.i;
        Object obj4 = this.h;
        boolean z = this.d;
        k61 k61Var = this.c;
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
                        bwe.s(imageView, ave.k7, wueVar, PorterDuff.Mode.SRC_IN);
                        if (!z) {
                            int i2 = -iArr[0];
                            iArr[0] = i2;
                            pm.F3(i2, imageView, null);
                        }
                    } else {
                        bwe.s(imageView, ave.A6, wueVar, PorterDuff.Mode.SRC_IN);
                    }
                    if (bitmap != null) {
                        imageView.setImageBitmap(bitmap);
                    }
                    k61Var.setEnabled(!bool.booleanValue());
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
                x95 x95Var = (x95) obj6;
                boolean[] zArr2 = (boolean[]) obj5;
                c cVar = (c) obj4;
                TextView textView = (TextView) obj3;
                no7 no7Var = (no7) callback;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str = (String) obj2;
                if (!zArr[0] && !x95Var.m && !x95Var.n) {
                    boolean z2 = x95Var.p;
                    zArr2[0] = z2;
                    k61Var.setEnabled(z2);
                    if (zArr2[0]) {
                        if (!z) {
                            SpannableStringBuilder t = c.t(wallettransaction.fee, true);
                            CharSequence s = cVar.s(wallettransaction.fee, true);
                            if (TextUtils.isEmpty(s)) {
                                V = rf6.V(null, null, 2131742525, t);
                            } else {
                                V = rf6.V(null, null, 2131742524, t, s);
                            }
                            textView.setText(V);
                            return;
                        }
                        return;
                    }
                    if (str == null) {
                        str = rf6.M0(2131742309, null);
                        aa5.m("preview", str);
                    }
                    j41.e0(str, no7Var.H, wueVar);
                    return;
                }
                return;
        }
    }

    public s72(boolean[] zArr, x95 x95Var, boolean[] zArr2, k61 k61Var, boolean z, c cVar, TextView textView, no7 no7Var, wue wueVar) {
        this.b = zArr;
        this.f = x95Var;
        this.g = zArr2;
        this.c = k61Var;
        this.d = z;
        this.h = cVar;
        this.i = textView;
        this.j = no7Var;
        this.e = wueVar;
    }
}
