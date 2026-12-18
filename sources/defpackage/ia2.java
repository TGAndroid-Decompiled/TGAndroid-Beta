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
public final class ia2 implements rvc {
    public final byte a = 0;
    public final boolean[] b;
    public final f71 c;
    public final boolean d;
    public final f6c e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final KeyEvent.Callback j;

    public ia2(String str, String[] strArr, ImageView imageView, f6c f6cVar, boolean z, int[] iArr, f71 f71Var, HorizontalScrollView horizontalScrollView, boolean[] zArr) {
        this.f = str;
        this.g = strArr;
        this.h = imageView;
        this.e = f6cVar;
        this.d = z;
        this.i = iArr;
        this.c = f71Var;
        this.j = horizontalScrollView;
        this.b = zArr;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        CharSequence V;
        byte b = this.a;
        f6c f6cVar = this.e;
        KeyEvent.Callback callback = this.j;
        Object obj3 = this.i;
        Object obj4 = this.h;
        boolean z = this.d;
        f71 f71Var = this.c;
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
                        m7c.s(imageView, j6c.k7, f6cVar, PorterDuff.Mode.SRC_IN);
                        if (!z) {
                            int i2 = -iArr[0];
                            iArr[0] = i2;
                            cm.D3(i2, imageView, null);
                        }
                    } else {
                        m7c.s(imageView, j6c.A6, f6cVar, PorterDuff.Mode.SRC_IN);
                    }
                    if (bitmap != null) {
                        imageView.setImageBitmap(bitmap);
                    }
                    f71Var.setEnabled(!bool.booleanValue());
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
                sf5 sf5Var = (sf5) obj6;
                boolean[] zArr2 = (boolean[]) obj5;
                c cVar = (c) obj4;
                TextView textView = (TextView) obj3;
                mx7 mx7Var = (mx7) callback;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str = (String) obj2;
                if (!zArr[0] && !sf5Var.m && !sf5Var.n) {
                    boolean z2 = sf5Var.p;
                    zArr2[0] = z2;
                    f71Var.setEnabled(z2);
                    if (zArr2[0]) {
                        if (!z) {
                            SpannableStringBuilder r = c.r(wallettransaction.fee, true);
                            CharSequence q = cVar.q(wallettransaction.fee, true);
                            if (TextUtils.isEmpty(q)) {
                                V = on6.V(null, null, 2131742635, r);
                            } else {
                                V = on6.V(null, null, 2131742634, r, q);
                            }
                            textView.setText(V);
                            return;
                        }
                        return;
                    }
                    if (str == null) {
                        str = on6.M0(2131742419, null);
                        wf5.m("preview", str);
                    }
                    d51.d0(str, mx7Var.H, f6cVar);
                    return;
                }
                return;
        }
    }

    public ia2(boolean[] zArr, sf5 sf5Var, boolean[] zArr2, f71 f71Var, boolean z, c cVar, TextView textView, mx7 mx7Var, f6c f6cVar) {
        this.b = zArr;
        this.f = sf5Var;
        this.g = zArr2;
        this.c = f71Var;
        this.d = z;
        this.h = cVar;
        this.i = textView;
        this.j = mx7Var;
        this.e = f6cVar;
    }
}
