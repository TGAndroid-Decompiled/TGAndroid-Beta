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
public final class p3d extends thc implements nu7 {
    @Override
    public final void a0(ArrayList arrayList, rhc rhcVar) {
        la5 la5Var = c.D(this.currentAccount).g;
        if (!la5Var.d.isEmpty()) {
            arrayList.add(ggc.v(jh6.M0(2131742776, null)));
        }
        ArrayList arrayList2 = la5Var.d;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            int i2 = n3d.b;
            ggc L = ggc.L(n3d.class);
            L.H = (TL_wallet.tonConnectSession) obj;
            arrayList.add(L);
        }
        arrayList.add(ggc.D(jh6.M0(2131742725, null)));
    }

    @Override
    public final CharSequence b0() {
        return jh6.M0(2131742726, null);
    }

    @Override
    public final void c0(ggc ggcVar, View view) {
        String M0;
        String str;
        TLRPC.WebDocument webDocument;
        Object obj = ggcVar.H;
        if (obj instanceof TL_wallet.tonConnectSession) {
            TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj;
            Activity parentActivity = getParentActivity();
            ewb resourceProvider = getResourceProvider();
            yn9 yn9Var = new yn9(this, tonconnectsession, (byte) 26);
            LinearLayout l = ku2.l(parentActivity, 1);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            ImageView imageView = new ImageView(parentActivity);
            imageView.setImageResource(2131231247);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i = jwb.i6;
            pg0 f0 = jwb.f0(jwb.w0(i, resourceProvider), 1, -1);
            dxb M = hxb.M(i);
            imageView.setBackground(f0);
            hxb.j(imageView, f0, null, M, resourceProvider);
            int i2 = jwb.G6;
            hxb.s(imageView, i2, resourceProvider, PorterDuff.Mode.SRC_IN);
            n7f.a(imageView);
            frameLayout.addView(imageView, b1f.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
            lf0 lf0Var = new lf0(parentActivity);
            lf0Var.setRoundRadius(am.M(38.0f));
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && (webDocument = tonconnectmanifest.icon) != null) {
                lf0Var.q(vs5.p(g6d.c(webDocument)), "76_76", null, tonconnectsession.manifest);
            }
            frameLayout.addView(lf0Var, b1f.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
            l.addView(frameLayout, b1f.o(-1, -2));
            TextView textView = new TextView(parentActivity);
            textView.setTypeface(am.o());
            textView.setTextSize(1, 20.0f);
            textView.setGravity(17);
            TL_wallet.tonConnectManifest tonconnectmanifest2 = tonconnectsession.manifest;
            if (tonconnectmanifest2 != null) {
                M0 = tonconnectmanifest2.name;
            } else {
                M0 = jh6.M0(2131742728, null);
            }
            textView.setText(M0);
            hxb.X(textView, i2, resourceProvider);
            l.addView(textView, b1f.t(-2, -2, 49, 36, 16, 36, 0));
            TL_wallet.tonConnectManifest tonconnectmanifest3 = tonconnectsession.manifest;
            if (tonconnectmanifest3 != null) {
                str = tonconnectmanifest3.url;
            } else {
                str = null;
            }
            String K0 = am.K0(str, false);
            if (!TextUtils.isEmpty(K0)) {
                TextView textView2 = new TextView(parentActivity);
                zr8.v(textView2, 1, 14.0f);
                hxb.X(textView2, jwb.Di, resourceProvider);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) K0);
                textView2.setText(spannableStringBuilder);
                l.addView(textView2, b1f.t(-2, -2, 49, 36, 6, 36, 0));
            }
            TextView textView3 = new TextView(parentActivity);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(jh6.M0(2131742727, null));
            hxb.X(textView3, i2, resourceProvider);
            l.addView(textView3, b1f.t(-2, -2, 49, 36, 16, 36, 28));
            l61 l61Var = new l61(resourceProvider, parentActivity, true);
            l61Var.setRoundRadius(24);
            l61Var.setText(jh6.M0(2131742700, null));
            int i3 = jwb.q7;
            l61Var.setColor(jwb.w0(i3, resourceProvider));
            if (l61Var.getBackground() != null) {
                Drawable background = l61Var.getBackground();
                dxb M2 = hxb.M(i3);
                l61Var.setBackground(background);
                hxb.j(l61Var, background, M2, null, resourceProvider);
            }
            l.addView(l61Var, b1f.t(-1, 44, 1, 16, 0, 16, 16));
            yq7 yq7Var = new yq7(parentActivity, l, resourceProvider);
            yq7Var.show();
            imageView.setOnClickListener(new p95(yq7Var, (byte) 1));
            l61Var.setOnClickListener(new vg(l61Var, yn9Var, yq7Var, resourceProvider, (byte) 22));
        }
    }

    @Override
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.y1();
        this.a.setClipToPadding(false);
        return this.fragmentView;
    }

    @Override
    public final boolean d0(ggc ggcVar, View view) {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ya yaVar;
        if (i == ru7.e4 && (yaVar = this.a) != null) {
            yaVar.h3.O(true);
        }
    }

    public final void e0(TL_wallet.tonConnectSession tonconnectsession, xkc xkcVar) {
        la5 la5Var = c.D(this.currentAccount).g;
        la5Var.getClass();
        am.f3(new qi4(la5Var, tonconnectsession, xkcVar, (byte) 12));
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ru7.e4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ru7.e4);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.a.setPadding(0, 0, 0, i4);
        this.a.setClipToPadding(false);
    }
}
