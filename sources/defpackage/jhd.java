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
public final class jhd extends ltc implements r28 {
    @Override
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.z1();
        this.a.setClipToPadding(false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        if (i == v28.i4 && (zaVar = this.a) != null) {
            zaVar.j3.O(true);
        }
    }

    @Override
    public final void g0(ArrayList arrayList, jtc jtcVar) {
        bh5 bh5Var = c.F(this.currentAccount).g;
        if (!bh5Var.d.isEmpty()) {
            arrayList.add(yrc.v(uo6.M0(2131742650, null)));
        }
        ArrayList arrayList2 = bh5Var.d;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            int i2 = hhd.b;
            yrc M = yrc.M(hhd.class);
            M.H = (TL_wallet.tonConnectSession) obj;
            arrayList.add(M);
        }
        arrayList.add(yrc.E(uo6.M0(2131742598, null)));
    }

    @Override
    public final CharSequence h0() {
        return uo6.M0(2131742599, null);
    }

    @Override
    public final void i0(yrc yrcVar, View view) {
        String M0;
        String str;
        TLRPC.WebDocument webDocument;
        Object obj = yrcVar.H;
        if (obj instanceof TL_wallet.tonConnectSession) {
            TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj;
            Activity parentActivity = getParentActivity();
            z6c resourceProvider = getResourceProvider();
            gfd gfdVar = new gfd(this, tonconnectsession, (byte) 3);
            LinearLayout m = pl4.m(parentActivity, 1);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            ImageView imageView = new ImageView(parentActivity);
            imageView.setImageResource(2131231250);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i = d7c.c6;
            k3a d0 = d7c.d0(d7c.u0(i, resourceProvider), 1, -1);
            b8c M = f8c.M(i);
            imageView.setBackground(d0);
            f8c.j(imageView, d0, null, M, resourceProvider);
            int i2 = d7c.A6;
            f8c.s(imageView, i2, resourceProvider, PorterDuff.Mode.SRC_IN);
            slf.a(imageView);
            frameLayout.addView(imageView, eff.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
            yg0 yg0Var = new yg0(parentActivity);
            yg0Var.setRoundRadius(cn.M(38.0f));
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && (webDocument = tonconnectmanifest.icon) != null) {
                yg0Var.q(tz5.p(bkd.c(webDocument)), "76_76", null, tonconnectsession.manifest);
            }
            frameLayout.addView(yg0Var, eff.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
            m.addView(frameLayout, eff.o(-1, -2));
            TextView textView = new TextView(parentActivity);
            textView.setTypeface(cn.o());
            textView.setTextSize(1, 20.0f);
            textView.setGravity(17);
            TL_wallet.tonConnectManifest tonconnectmanifest2 = tonconnectsession.manifest;
            if (tonconnectmanifest2 != null) {
                M0 = tonconnectmanifest2.name;
            } else {
                M0 = uo6.M0(2131742601, null);
            }
            textView.setText(M0);
            f8c.X(textView, i2, resourceProvider);
            m.addView(textView, eff.t(-2, -2, 49, 36, 16, 36, 0));
            TL_wallet.tonConnectManifest tonconnectmanifest3 = tonconnectsession.manifest;
            if (tonconnectmanifest3 != null) {
                str = tonconnectmanifest3.url;
            } else {
                str = null;
            }
            String L0 = cn.L0(str, false);
            if (!TextUtils.isEmpty(L0)) {
                TextView textView2 = new TextView(parentActivity);
                k09.w(textView2, 1, 14.0f);
                f8c.X(textView2, d7c.xi, resourceProvider);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) L0);
                textView2.setText(spannableStringBuilder);
                m.addView(textView2, eff.t(-2, -2, 49, 36, 6, 36, 0));
            }
            TextView textView3 = new TextView(parentActivity);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(uo6.M0(2131742600, null));
            f8c.X(textView3, i2, resourceProvider);
            m.addView(textView3, eff.t(-2, -2, 49, 36, 16, 36, 28));
            d81 d81Var = new d81(resourceProvider, parentActivity, true);
            d81Var.setRoundRadius(24);
            d81Var.setText(uo6.M0(2131742573, null));
            int i3 = d7c.k7;
            d81Var.setColor(d7c.u0(i3, resourceProvider));
            if (d81Var.getBackground() != null) {
                Drawable background = d81Var.getBackground();
                b8c M2 = f8c.M(i3);
                d81Var.setBackground(background);
                f8c.j(d81Var, background, M2, null, resourceProvider);
            }
            m.addView(d81Var, eff.t(-1, 44, 1, 16, 0, 16, 16));
            az7 az7Var = new az7(parentActivity, m, resourceProvider);
            az7Var.show();
            imageView.setOnClickListener(new fg5(az7Var, (byte) 1));
            d81Var.setOnClickListener(new xh(d81Var, gfdVar, az7Var, resourceProvider, (byte) 22));
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(yrc yrcVar, View view) {
        return false;
    }

    public final void k0(TL_wallet.tonConnectSession tonconnectsession, cxc cxcVar) {
        bh5 bh5Var = c.F(this.currentAccount).g;
        bh5Var.getClass();
        cn.g3(new on4(bh5Var, tonconnectsession, cxcVar, (byte) 14));
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, v28.i4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v28.i4);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.a.setPadding(0, 0, 0, i4);
        this.a.setClipToPadding(false);
    }
}
