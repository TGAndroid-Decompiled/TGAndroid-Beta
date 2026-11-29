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
public final class byc extends pcc implements kp7 {
    @Override
    public final void Z(ArrayList arrayList, ncc nccVar) {
        s65 s65Var = c.C(this.currentAccount).g;
        if (!s65Var.d.isEmpty()) {
            bq1.o(2131742825, null, arrayList);
        }
        ArrayList arrayList2 = s65Var.d;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            int i2 = zxc.b;
            ebc K = ebc.K(zxc.class);
            K.H = (TL_wallet.tonConnectSession) obj;
            arrayList.add(K);
        }
        arrayList.add(ebc.C(nd6.M0(2131742774, null)));
    }

    @Override
    public final CharSequence a0() {
        return nd6.M0(2131742775, null);
    }

    @Override
    public final void b0(ebc ebcVar, View view) {
        String M0;
        String str;
        TLRPC.WebDocument webDocument;
        Object obj = ebcVar.H;
        if (obj instanceof TL_wallet.tonConnectSession) {
            TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj;
            Activity parentActivity = getParentActivity();
            wqb resourceProvider = getResourceProvider();
            xt9 xt9Var = new xt9(this, tonconnectsession, (byte) 25);
            LinearLayout m = ht2.m(parentActivity, 1);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            ImageView imageView = new ImageView(parentActivity);
            imageView.setImageResource(2131231245);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i = brb.i6;
            hg0 f0 = brb.f0(brb.v0(i, resourceProvider), 1, -1);
            wrb M = asb.M(i);
            imageView.setBackground(f0);
            asb.j(imageView, f0, null, M, resourceProvider);
            int i2 = brb.G6;
            asb.s(imageView, i2, resourceProvider, PorterDuff.Mode.SRC_IN);
            s1f.a(imageView);
            frameLayout.addView(imageView, dve.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
            df0 df0Var = new df0(parentActivity);
            df0Var.setRoundRadius(hm.L(38.0f));
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && (webDocument = tonconnectmanifest.icon) != null) {
                df0Var.q(ep5.p(r0d.c(webDocument)), "76_76", null, tonconnectsession.manifest);
            }
            frameLayout.addView(df0Var, dve.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
            m.addView(frameLayout, dve.o(-1, -2));
            TextView textView = new TextView(parentActivity);
            textView.setTypeface(hm.o());
            textView.setTextSize(1, 20.0f);
            textView.setGravity(17);
            TL_wallet.tonConnectManifest tonconnectmanifest2 = tonconnectsession.manifest;
            if (tonconnectmanifest2 != null) {
                M0 = tonconnectmanifest2.name;
            } else {
                M0 = nd6.M0(2131742777, null);
            }
            textView.setText(M0);
            asb.X(textView, i2, resourceProvider);
            m.addView(textView, dve.t(-2, -2, 49, 36, 16, 36, 0));
            TL_wallet.tonConnectManifest tonconnectmanifest3 = tonconnectsession.manifest;
            if (tonconnectmanifest3 != null) {
                str = tonconnectmanifest3.url;
            } else {
                str = null;
            }
            String J0 = hm.J0(str, false);
            if (!TextUtils.isEmpty(J0)) {
                TextView textView2 = new TextView(parentActivity);
                um8.v(textView2, 1, 14.0f);
                asb.X(textView2, brb.Fi, resourceProvider);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) J0);
                textView2.setText(spannableStringBuilder);
                m.addView(textView2, dve.t(-2, -2, 49, 36, 6, 36, 0));
            }
            TextView textView3 = new TextView(parentActivity);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(nd6.M0(2131742776, null));
            asb.X(textView3, i2, resourceProvider);
            m.addView(textView3, dve.t(-2, -2, 49, 36, 16, 36, 28));
            c61 c61Var = new c61(resourceProvider, parentActivity, true);
            c61Var.setRoundRadius(24);
            c61Var.setText(nd6.M0(2131742749, null));
            int i3 = brb.q7;
            c61Var.setColor(brb.v0(i3, resourceProvider));
            if (c61Var.getBackground() != null) {
                Drawable background = c61Var.getBackground();
                wrb M2 = asb.M(i3);
                c61Var.setBackground(background);
                asb.j(c61Var, background, M2, null, resourceProvider);
            }
            m.addView(c61Var, dve.t(-1, 44, 1, 16, 0, 16, 16));
            pn7 pn7Var = new pn7(parentActivity, m, resourceProvider);
            pn7Var.show();
            imageView.setOnClickListener(new w55(pn7Var, (byte) 1));
            c61Var.setOnClickListener(new ch(c61Var, xt9Var, pn7Var, resourceProvider, (byte) 21));
        }
    }

    @Override
    public final boolean c0(ebc ebcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.t1();
        this.a.setClipToPadding(false);
        return this.fragmentView;
    }

    public final void d0(TL_wallet.tonConnectSession tonconnectsession, rfc rfcVar) {
        s65 s65Var = c.C(this.currentAccount).g;
        s65Var.getClass();
        hm.c3(new wf4((Object) s65Var, (Object) tonconnectsession, (Object) rfcVar, (byte) 15));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wa waVar;
        if (i == op7.d4 && (waVar = this.a) != null) {
            waVar.g3.O(true);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, op7.d4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, op7.d4);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.a.setPadding(0, 0, 0, i4);
        this.a.setClipToPadding(false);
    }
}
