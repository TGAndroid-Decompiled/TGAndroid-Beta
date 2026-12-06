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
public final class d92 implements fkc {
    public final byte a = 0;
    public final boolean[] b;
    public final g61 c;
    public final boolean d;
    public final nvb e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final KeyEvent.Callback j;

    public d92(String str, String[] strArr, ImageView imageView, nvb nvbVar, boolean z, int[] iArr, g61 g61Var, HorizontalScrollView horizontalScrollView, boolean[] zArr) {
        this.f = str;
        this.g = strArr;
        this.h = imageView;
        this.e = nvbVar;
        this.d = z;
        this.i = iArr;
        this.c = g61Var;
        this.j = horizontalScrollView;
        this.b = zArr;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        CharSequence V;
        byte b = this.a;
        nvb nvbVar = this.e;
        KeyEvent.Callback callback = this.j;
        Object obj3 = this.i;
        Object obj4 = this.h;
        boolean z = this.d;
        g61 g61Var = this.c;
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
                        qwb.s(imageView, svb.q7, nvbVar, PorterDuff.Mode.SRC_IN);
                        if (!z) {
                            int i2 = -iArr[0];
                            iArr[0] = i2;
                            ul.C3(i2, imageView, null);
                        }
                    } else {
                        qwb.s(imageView, svb.G6, nvbVar, PorterDuff.Mode.SRC_IN);
                    }
                    if (bitmap != null) {
                        imageView.setImageBitmap(bitmap);
                    }
                    g61Var.setEnabled(!bool.booleanValue());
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
                d95 d95Var = (d95) obj6;
                boolean[] zArr2 = (boolean[]) obj5;
                c cVar = (c) obj4;
                TextView textView = (TextView) obj3;
                mp7 mp7Var = (mp7) callback;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str = (String) obj2;
                if (!zArr[0] && !d95Var.m && !d95Var.n) {
                    boolean z2 = d95Var.p;
                    zArr2[0] = z2;
                    g61Var.setEnabled(z2);
                    if (zArr2[0]) {
                        if (!z) {
                            SpannableStringBuilder r = c.r(wallettransaction.fee, true);
                            CharSequence q = cVar.q(wallettransaction.fee, true);
                            if (TextUtils.isEmpty(q)) {
                                V = fg6.V(null, null, 2131742712, r);
                            } else {
                                V = fg6.V(null, null, 2131742711, r, q);
                            }
                            textView.setText(V);
                            return;
                        }
                        return;
                    }
                    if (str == null) {
                        str = fg6.M0(2131742500, null);
                        h95.m("preview", str);
                    }
                    h41.d0(str, mp7Var.E, nvbVar);
                    return;
                }
                return;
        }
    }

    public d92(boolean[] zArr, d95 d95Var, boolean[] zArr2, g61 g61Var, boolean z, c cVar, TextView textView, mp7 mp7Var, nvb nvbVar) {
        this.b = zArr;
        this.f = d95Var;
        this.g = zArr2;
        this.c = g61Var;
        this.d = z;
        this.h = cVar;
        this.i = textView;
        this.j = mp7Var;
        this.e = nvbVar;
    }
}
