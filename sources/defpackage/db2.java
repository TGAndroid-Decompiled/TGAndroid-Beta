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
public final class db2 implements vwc {
    public final byte a = 0;
    public final boolean[] b;
    public final d81 c;
    public final boolean d;
    public final z6c e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final KeyEvent.Callback j;

    public db2(String str, String[] strArr, ImageView imageView, z6c z6cVar, boolean z, int[] iArr, d81 d81Var, HorizontalScrollView horizontalScrollView, boolean[] zArr) {
        this.f = str;
        this.g = strArr;
        this.h = imageView;
        this.e = z6cVar;
        this.d = z;
        this.i = iArr;
        this.c = d81Var;
        this.j = horizontalScrollView;
        this.b = zArr;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        CharSequence V;
        byte b = this.a;
        z6c z6cVar = this.e;
        KeyEvent.Callback callback = this.j;
        Object obj3 = this.i;
        Object obj4 = this.h;
        boolean z = this.d;
        d81 d81Var = this.c;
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
                        f8c.s(imageView, d7c.k7, z6cVar, PorterDuff.Mode.SRC_IN);
                        if (!z) {
                            int i2 = -iArr[0];
                            iArr[0] = i2;
                            cn.E3(i2, imageView, null);
                        }
                    } else {
                        f8c.s(imageView, d7c.A6, z6cVar, PorterDuff.Mode.SRC_IN);
                    }
                    if (bitmap != null) {
                        imageView.setImageBitmap(bitmap);
                    }
                    d81Var.setEnabled(!bool.booleanValue());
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
                xg5 xg5Var = (xg5) obj6;
                boolean[] zArr2 = (boolean[]) obj5;
                c cVar = (c) obj4;
                TextView textView = (TextView) obj3;
                jy7 jy7Var = (jy7) callback;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str = (String) obj2;
                if (!zArr[0] && !xg5Var.m && !xg5Var.n) {
                    boolean z2 = xg5Var.p;
                    zArr2[0] = z2;
                    d81Var.setEnabled(z2);
                    if (zArr2[0]) {
                        if (!z) {
                            SpannableStringBuilder t = c.t(wallettransaction.fee, true);
                            CharSequence s = cVar.s(wallettransaction.fee, true);
                            if (TextUtils.isEmpty(s)) {
                                V = uo6.V(null, null, 2131742562, t);
                            } else {
                                V = uo6.V(null, null, 2131742561, t, s);
                            }
                            textView.setText(V);
                            return;
                        }
                        return;
                    }
                    if (str == null) {
                        str = uo6.M0(2131742346, null);
                        bh5.m("preview", str);
                    }
                    b61.d0(str, jy7Var.H, z6cVar);
                    return;
                }
                return;
        }
    }

    public db2(boolean[] zArr, xg5 xg5Var, boolean[] zArr2, d81 d81Var, boolean z, c cVar, TextView textView, jy7 jy7Var, z6c z6cVar) {
        this.b = zArr;
        this.f = xg5Var;
        this.g = zArr2;
        this.c = d81Var;
        this.d = z;
        this.h = cVar;
        this.i = textView;
        this.j = jy7Var;
        this.e = z6cVar;
    }
}
