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
public final class fb2 implements dyc {
    public final byte a = 0;
    public final boolean[] b;
    public final f81 c;
    public final boolean d;
    public final h8c e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final KeyEvent.Callback j;

    public fb2(String str, String[] strArr, ImageView imageView, h8c h8cVar, boolean z, int[] iArr, f81 f81Var, HorizontalScrollView horizontalScrollView, boolean[] zArr) {
        this.f = str;
        this.g = strArr;
        this.h = imageView;
        this.e = h8cVar;
        this.d = z;
        this.i = iArr;
        this.c = f81Var;
        this.j = horizontalScrollView;
        this.b = zArr;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        CharSequence V;
        byte b = this.a;
        h8c h8cVar = this.e;
        KeyEvent.Callback callback = this.j;
        Object obj3 = this.i;
        Object obj4 = this.h;
        boolean z = this.d;
        f81 f81Var = this.c;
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
                        n9c.s(imageView, l8c.k7, h8cVar, PorterDuff.Mode.SRC_IN);
                        if (!z) {
                            int i2 = -iArr[0];
                            iArr[0] = i2;
                            cn.E3(i2, imageView, null);
                        }
                    } else {
                        n9c.s(imageView, l8c.A6, h8cVar, PorterDuff.Mode.SRC_IN);
                    }
                    if (bitmap != null) {
                        imageView.setImageBitmap(bitmap);
                    }
                    f81Var.setEnabled(!bool.booleanValue());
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
                bh5 bh5Var = (bh5) obj6;
                boolean[] zArr2 = (boolean[]) obj5;
                c cVar = (c) obj4;
                TextView textView = (TextView) obj3;
                xy7 xy7Var = (xy7) callback;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str = (String) obj2;
                if (!zArr[0] && !bh5Var.m && !bh5Var.n) {
                    boolean z2 = bh5Var.p;
                    zArr2[0] = z2;
                    f81Var.setEnabled(z2);
                    if (zArr2[0]) {
                        if (!z) {
                            SpannableStringBuilder t = c.t(wallettransaction.fee, true);
                            CharSequence s = cVar.s(wallettransaction.fee, true);
                            if (TextUtils.isEmpty(s)) {
                                V = xo6.V(null, null, 2131742559, t);
                            } else {
                                V = xo6.V(null, null, 2131742558, t, s);
                            }
                            textView.setText(V);
                            return;
                        }
                        return;
                    }
                    if (str == null) {
                        str = xo6.M0(2131742343, null);
                        fh5.m("preview", str);
                    }
                    d61.d0(str, xy7Var.H, h8cVar);
                    return;
                }
                return;
        }
    }

    public fb2(boolean[] zArr, bh5 bh5Var, boolean[] zArr2, f81 f81Var, boolean z, c cVar, TextView textView, xy7 xy7Var, h8c h8cVar) {
        this.b = zArr;
        this.f = bh5Var;
        this.g = zArr2;
        this.c = f81Var;
        this.d = z;
        this.h = cVar;
        this.i = textView;
        this.j = xy7Var;
        this.e = h8cVar;
    }
}
