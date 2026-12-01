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
public final class l82 implements lhc {
    public final byte a = 0;
    public final boolean[] b;
    public final o51 c;
    public final boolean d;
    public final ysb e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final KeyEvent.Callback j;

    public l82(String str, String[] strArr, ImageView imageView, ysb ysbVar, boolean z, int[] iArr, o51 o51Var, HorizontalScrollView horizontalScrollView, boolean[] zArr) {
        this.f = str;
        this.g = strArr;
        this.h = imageView;
        this.e = ysbVar;
        this.d = z;
        this.i = iArr;
        this.c = o51Var;
        this.j = horizontalScrollView;
        this.b = zArr;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        CharSequence V;
        byte b = this.a;
        ysb ysbVar = this.e;
        KeyEvent.Callback callback = this.j;
        Object obj3 = this.i;
        Object obj4 = this.h;
        boolean z = this.d;
        o51 o51Var = this.c;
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
                        aub.s(imageView, ctb.q7, ysbVar, PorterDuff.Mode.SRC_IN);
                        if (!z) {
                            int i2 = -iArr[0];
                            iArr[0] = i2;
                            gl.B3(i2, imageView, null);
                        }
                    } else {
                        aub.s(imageView, ctb.G6, ysbVar, PorterDuff.Mode.SRC_IN);
                    }
                    if (bitmap != null) {
                        imageView.setImageBitmap(bitmap);
                    }
                    o51Var.setEnabled(!bool.booleanValue());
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
                u75 u75Var = (u75) obj6;
                boolean[] zArr2 = (boolean[]) obj5;
                c cVar = (c) obj4;
                TextView textView = (TextView) obj3;
                fo7 fo7Var = (fo7) callback;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str = (String) obj2;
                if (!zArr[0] && !u75Var.m && !u75Var.n) {
                    boolean z2 = u75Var.p;
                    zArr2[0] = z2;
                    o51Var.setEnabled(z2);
                    if (zArr2[0]) {
                        if (!z) {
                            SpannableStringBuilder r = c.r(wallettransaction.fee, true);
                            CharSequence q = cVar.q(wallettransaction.fee, true);
                            if (TextUtils.isEmpty(q)) {
                                V = ve6.V(null, null, 2131742762, r);
                            } else {
                                V = ve6.V(null, null, 2131742761, r, q);
                            }
                            textView.setText(V);
                            return;
                        }
                        return;
                    }
                    if (str == null) {
                        str = ve6.M0(2131742550, null);
                        y75.m("preview", str);
                    }
                    p31.d0(str, fo7Var.E, ysbVar);
                    return;
                }
                return;
        }
    }

    public l82(boolean[] zArr, u75 u75Var, boolean[] zArr2, o51 o51Var, boolean z, c cVar, TextView textView, fo7 fo7Var, ysb ysbVar) {
        this.b = zArr;
        this.f = u75Var;
        this.g = zArr2;
        this.c = o51Var;
        this.d = z;
        this.h = cVar;
        this.i = textView;
        this.j = fo7Var;
        this.e = ysbVar;
    }
}
