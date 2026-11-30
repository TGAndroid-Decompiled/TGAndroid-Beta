package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class jzc extends ldc implements hq7 {
    @Override
    public final void Y(ArrayList arrayList, jdc jdcVar) {
        a75 a75Var = c.D(this.currentAccount).g;
        if (!a75Var.d.isEmpty()) {
            dp1.o(2131742849, null, arrayList);
        }
        ArrayList arrayList2 = a75Var.d;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            int i2 = hzc.b;
            acc K = acc.K(hzc.class);
            K.H = (TL_wallet.tonConnectSession) obj;
            arrayList.add(K);
        }
        arrayList.add(acc.C(xd6.M0(2131742798, null)));
    }

    @Override
    public final CharSequence Z() {
        return xd6.M0(2131742799, null);
    }

    @Override
    public final void a0(acc accVar, View view) {
        String M0;
        String str;
        TLRPC.WebDocument webDocument;
        Object obj = accVar.H;
        if (obj instanceof TL_wallet.tonConnectSession) {
            TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj;
            Activity parentActivity = getParentActivity();
            trb resourceProvider = getResourceProvider();
            wu9 wu9Var = new wu9(this, tonconnectsession, (byte) 25);
            LinearLayout l = se4.l(parentActivity, 1);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            ImageView imageView = new ImageView(parentActivity);
            imageView.setImageResource(2131231247);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i = xrb.i6;
            hf0 f0 = xrb.f0(xrb.v0(i, resourceProvider), 1, -1);
            rsb M = vsb.M(i);
            imageView.setBackground(f0);
            vsb.j(imageView, f0, null, M, resourceProvider);
            int i2 = xrb.G6;
            vsb.s(imageView, i2, resourceProvider, PorterDuff.Mode.SRC_IN);
            c3f.a(imageView);
            frameLayout.addView(imageView, rwe.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
            de0 de0Var = new de0(parentActivity);
            de0Var.setRoundRadius(hl.M(38.0f));
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && (webDocument = tonconnectmanifest.icon) != null) {
                de0Var.q(mp5.p(y1d.c(webDocument)), "76_76", null, tonconnectsession.manifest);
            }
            frameLayout.addView(de0Var, rwe.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
            l.addView(frameLayout, rwe.o(-1, -2));
            TextView textView = new TextView(parentActivity);
            textView.setTypeface(hl.o());
            textView.setTextSize(1, 20.0f);
            textView.setGravity(17);
            TL_wallet.tonConnectManifest tonconnectmanifest2 = tonconnectsession.manifest;
            if (tonconnectmanifest2 != null) {
                M0 = tonconnectmanifest2.name;
            } else {
                M0 = xd6.M0(2131742801, null);
            }
            textView.setText(M0);
            vsb.X(textView, i2, resourceProvider);
            l.addView(textView, rwe.t(-2, -2, 49, 36, 16, 36, 0));
            TL_wallet.tonConnectManifest tonconnectmanifest3 = tonconnectsession.manifest;
            if (tonconnectmanifest3 != null) {
                str = tonconnectmanifest3.url;
            } else {
                str = null;
            }
            String K0 = hl.K0(str, false);
            if (!TextUtils.isEmpty(K0)) {
                TextView textView2 = new TextView(parentActivity);
                tn8.v(textView2, 1, 14.0f);
                vsb.X(textView2, xrb.Fi, resourceProvider);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) K0);
                textView2.setText(spannableStringBuilder);
                l.addView(textView2, rwe.t(-2, -2, 49, 36, 6, 36, 0));
            }
            TextView textView3 = new TextView(parentActivity);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(xd6.M0(2131742800, null));
            vsb.X(textView3, i2, resourceProvider);
            l.addView(textView3, rwe.t(-2, -2, 49, 36, 16, 36, 28));
            d51 d51Var = new d51(resourceProvider, parentActivity, true);
            d51Var.setRoundRadius(24);
            d51Var.setText(xd6.M0(2131742773, null));
            int i3 = xrb.q7;
            d51Var.setColor(xrb.v0(i3, resourceProvider));
            if (d51Var.getBackground() != null) {
                Drawable background = d51Var.getBackground();
                rsb M2 = vsb.M(i3);
                d51Var.setBackground(background);
                vsb.j(d51Var, background, M2, null, resourceProvider);
            }
            l.addView(d51Var, rwe.t(-1, 44, 1, 16, 0, 16, 16));
            wn7 wn7Var = new wn7(parentActivity, l, resourceProvider);
            wn7Var.show();
            imageView.setOnClickListener(new e65(wn7Var, (byte) 1));
            d51Var.setOnClickListener(new cg(d51Var, wu9Var, wn7Var, resourceProvider, (byte) 21));
        }
    }

    @Override
    public final boolean b0(acc accVar, View view) {
        return false;
    }

    public final void c0(TL_wallet.tonConnectSession tonconnectsession, ngc ngcVar) {
        a75 a75Var = c.D(this.currentAccount).g;
        a75Var.getClass();
        hl.d3(new uf4(a75Var, tonconnectsession, ngcVar, (byte) 15));
    }

    @Override
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.u1();
        this.a.setClipToPadding(false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wa waVar;
        if (i == lq7.c4 && (waVar = this.a) != null) {
            waVar.g3.O(true);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, lq7.c4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, lq7.c4);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.a.setPadding(0, 0, 0, i4);
        this.a.setClipToPadding(false);
    }
}
