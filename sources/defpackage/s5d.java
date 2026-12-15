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
public final class s5d extends tjc implements nv7 {
    @Override
    public final void a0(ArrayList arrayList, rjc rjcVar) {
        eb5 eb5Var = c.D(this.currentAccount).g;
        if (!eb5Var.d.isEmpty()) {
            arrayList.add(gic.v(hi6.M0(2131742759, null)));
        }
        ArrayList arrayList2 = eb5Var.d;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            int i2 = q5d.b;
            gic M = gic.M(q5d.class);
            M.H = (TL_wallet.tonConnectSession) obj;
            arrayList.add(M);
        }
        arrayList.add(gic.E(hi6.M0(2131742708, null)));
    }

    @Override
    public final CharSequence b0() {
        return hi6.M0(2131742709, null);
    }

    @Override
    public final void c0(gic gicVar, View view) {
        String M0;
        String str;
        TLRPC.WebDocument webDocument;
        Object obj = gicVar.H;
        if (obj instanceof TL_wallet.tonConnectSession) {
            TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj;
            Activity parentActivity = getParentActivity();
            yxb resourceProvider = getResourceProvider();
            to9 to9Var = new to9(this, tonconnectsession, (byte) 28);
            LinearLayout k = zu2.k(parentActivity, 1);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            ImageView imageView = new ImageView(parentActivity);
            imageView.setImageResource(2131231247);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i = cyb.c6;
            wv9 c0 = cyb.c0(cyb.u0(i, resourceProvider), 1, -1);
            azb M = ezb.M(i);
            imageView.setBackground(c0);
            ezb.j(imageView, c0, null, M, resourceProvider);
            int i2 = cyb.A6;
            ezb.s(imageView, i2, resourceProvider, PorterDuff.Mode.SRC_IN);
            r9f.a(imageView);
            frameLayout.addView(imageView, h3f.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
            mf0 mf0Var = new mf0(parentActivity);
            mf0Var.setRoundRadius(bm.M(38.0f));
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && (webDocument = tonconnectmanifest.icon) != null) {
                mf0Var.q(st5.p(k8d.c(webDocument)), "76_76", null, tonconnectsession.manifest);
            }
            frameLayout.addView(mf0Var, h3f.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
            k.addView(frameLayout, h3f.o(-1, -2));
            TextView textView = new TextView(parentActivity);
            textView.setTypeface(bm.o());
            textView.setTextSize(1, 20.0f);
            textView.setGravity(17);
            TL_wallet.tonConnectManifest tonconnectmanifest2 = tonconnectsession.manifest;
            if (tonconnectmanifest2 != null) {
                M0 = tonconnectmanifest2.name;
            } else {
                M0 = hi6.M0(2131742711, null);
            }
            textView.setText(M0);
            ezb.X(textView, i2, resourceProvider);
            k.addView(textView, h3f.t(-2, -2, 49, 36, 16, 36, 0));
            TL_wallet.tonConnectManifest tonconnectmanifest3 = tonconnectsession.manifest;
            if (tonconnectmanifest3 != null) {
                str = tonconnectmanifest3.url;
            } else {
                str = null;
            }
            String K0 = bm.K0(str, false);
            if (!TextUtils.isEmpty(K0)) {
                TextView textView2 = new TextView(parentActivity);
                ct8.w(textView2, 1, 14.0f);
                ezb.X(textView2, cyb.xi, resourceProvider);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) K0);
                textView2.setText(spannableStringBuilder);
                k.addView(textView2, h3f.t(-2, -2, 49, 36, 6, 36, 0));
            }
            TextView textView3 = new TextView(parentActivity);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(hi6.M0(2131742710, null));
            ezb.X(textView3, i2, resourceProvider);
            k.addView(textView3, h3f.t(-2, -2, 49, 36, 16, 36, 28));
            o61 o61Var = new o61(resourceProvider, parentActivity, true);
            o61Var.setRoundRadius(24);
            o61Var.setText(hi6.M0(2131742683, null));
            int i3 = cyb.k7;
            o61Var.setColor(cyb.u0(i3, resourceProvider));
            if (o61Var.getBackground() != null) {
                Drawable background = o61Var.getBackground();
                azb M2 = ezb.M(i3);
                o61Var.setBackground(background);
                ezb.j(o61Var, background, M2, null, resourceProvider);
            }
            k.addView(o61Var, h3f.t(-1, 44, 1, 16, 0, 16, 16));
            xr7 xr7Var = new xr7(parentActivity, k, resourceProvider);
            xr7Var.show();
            imageView.setOnClickListener(new ia5(xr7Var, (byte) 1));
            o61Var.setOnClickListener(new wg(o61Var, to9Var, xr7Var, resourceProvider, (byte) 22));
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
    public final boolean d0(gic gicVar, View view) {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        if (i == rv7.e4 && (zaVar = this.a) != null) {
            zaVar.h3.O(true);
        }
    }

    public final void e0(TL_wallet.tonConnectSession tonconnectsession, xmc xmcVar) {
        eb5 eb5Var = c.D(this.currentAccount).g;
        eb5Var.getClass();
        bm.f3(new oj4(eb5Var, tonconnectsession, xmcVar, (byte) 12));
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, rv7.e4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, rv7.e4);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.a.setPadding(0, 0, 0, i4);
        this.a.setClipToPadding(false);
    }
}
