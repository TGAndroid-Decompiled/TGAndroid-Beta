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
public final class f92 implements qmc {
    public final byte a = 0;
    public final boolean[] b;
    public final o61 c;
    public final boolean d;
    public final yxb e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final KeyEvent.Callback j;

    public f92(String str, String[] strArr, ImageView imageView, yxb yxbVar, boolean z, int[] iArr, o61 o61Var, HorizontalScrollView horizontalScrollView, boolean[] zArr) {
        this.f = str;
        this.g = strArr;
        this.h = imageView;
        this.e = yxbVar;
        this.d = z;
        this.i = iArr;
        this.c = o61Var;
        this.j = horizontalScrollView;
        this.b = zArr;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        CharSequence V;
        byte b = this.a;
        yxb yxbVar = this.e;
        KeyEvent.Callback callback = this.j;
        Object obj3 = this.i;
        Object obj4 = this.h;
        boolean z = this.d;
        o61 o61Var = this.c;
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
                        ezb.s(imageView, cyb.k7, yxbVar, PorterDuff.Mode.SRC_IN);
                        if (!z) {
                            int i2 = -iArr[0];
                            iArr[0] = i2;
                            bm.D3(i2, imageView, null);
                        }
                    } else {
                        ezb.s(imageView, cyb.A6, yxbVar, PorterDuff.Mode.SRC_IN);
                    }
                    if (bitmap != null) {
                        imageView.setImageBitmap(bitmap);
                    }
                    o61Var.setEnabled(!bool.booleanValue());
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
                ab5 ab5Var = (ab5) obj6;
                boolean[] zArr2 = (boolean[]) obj5;
                c cVar = (c) obj4;
                TextView textView = (TextView) obj3;
                gr7 gr7Var = (gr7) callback;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str = (String) obj2;
                if (!zArr[0] && !ab5Var.m && !ab5Var.n) {
                    boolean z2 = ab5Var.p;
                    zArr2[0] = z2;
                    o61Var.setEnabled(z2);
                    if (zArr2[0]) {
                        if (!z) {
                            SpannableStringBuilder r = c.r(wallettransaction.fee, true);
                            CharSequence q = cVar.q(wallettransaction.fee, true);
                            if (TextUtils.isEmpty(q)) {
                                V = hi6.V(null, null, 2131742672, r);
                            } else {
                                V = hi6.V(null, null, 2131742671, r, q);
                            }
                            textView.setText(V);
                            return;
                        }
                        return;
                    }
                    if (str == null) {
                        str = hi6.M0(2131742457, null);
                        eb5.m("preview", str);
                    }
                    m41.d0(str, gr7Var.E, yxbVar);
                    return;
                }
                return;
        }
    }

    public f92(boolean[] zArr, ab5 ab5Var, boolean[] zArr2, o61 o61Var, boolean z, c cVar, TextView textView, gr7 gr7Var, yxb yxbVar) {
        this.b = zArr;
        this.f = ab5Var;
        this.g = zArr2;
        this.c = o61Var;
        this.d = z;
        this.h = cVar;
        this.i = textView;
        this.j = gr7Var;
        this.e = yxbVar;
    }
}
