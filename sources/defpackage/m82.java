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
public final class m82 implements kfc {
    public final byte a = 0;
    public final boolean[] b;
    public final c61 c;
    public final boolean d;
    public final wqb e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final KeyEvent.Callback j;

    public m82(String str, String[] strArr, ImageView imageView, wqb wqbVar, boolean z, int[] iArr, c61 c61Var, HorizontalScrollView horizontalScrollView, boolean[] zArr) {
        this.f = str;
        this.g = strArr;
        this.h = imageView;
        this.e = wqbVar;
        this.d = z;
        this.i = iArr;
        this.c = c61Var;
        this.j = horizontalScrollView;
        this.b = zArr;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        CharSequence V;
        byte b = this.a;
        wqb wqbVar = this.e;
        KeyEvent.Callback callback = this.j;
        Object obj3 = this.i;
        Object obj4 = this.h;
        boolean z = this.d;
        c61 c61Var = this.c;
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
                        asb.s(imageView, brb.q7, wqbVar, PorterDuff.Mode.SRC_IN);
                        if (!z) {
                            int i2 = -iArr[0];
                            iArr[0] = i2;
                            hm.A3(i2, imageView, null);
                        }
                    } else {
                        asb.s(imageView, brb.G6, wqbVar, PorterDuff.Mode.SRC_IN);
                    }
                    if (bitmap != null) {
                        imageView.setImageBitmap(bitmap);
                    }
                    c61Var.setEnabled(!bool.booleanValue());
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
                o65 o65Var = (o65) obj6;
                boolean[] zArr2 = (boolean[]) obj5;
                c cVar = (c) obj4;
                TextView textView = (TextView) obj3;
                ym7 ym7Var = (ym7) callback;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str = (String) obj2;
                if (!zArr[0] && !o65Var.m && !o65Var.n) {
                    boolean z2 = o65Var.p;
                    zArr2[0] = z2;
                    c61Var.setEnabled(z2);
                    if (zArr2[0]) {
                        if (!z) {
                            SpannableStringBuilder r = c.r(wallettransaction.fee, true);
                            CharSequence q = cVar.q(wallettransaction.fee, true);
                            if (TextUtils.isEmpty(q)) {
                                V = nd6.V(null, null, 2131742738, r);
                            } else {
                                V = nd6.V(null, null, 2131742737, r, q);
                            }
                            textView.setText(V);
                            return;
                        }
                        return;
                    }
                    if (str == null) {
                        str = nd6.M0(2131742585, null);
                        s65.m("preview", str);
                    }
                    d41.d0(str, ym7Var.F, wqbVar);
                    return;
                }
                return;
        }
    }

    public m82(boolean[] zArr, o65 o65Var, boolean[] zArr2, c61 c61Var, boolean z, c cVar, TextView textView, ym7 ym7Var, wqb wqbVar) {
        this.b = zArr;
        this.f = o65Var;
        this.g = zArr2;
        this.c = c61Var;
        this.d = z;
        this.h = cVar;
        this.i = textView;
        this.j = ym7Var;
        this.e = wqbVar;
    }
}
