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
public final class h1d extends mfc implements zr7 {
    @Override
    public final void Z(ArrayList arrayList, kfc kfcVar) {
        r85 r85Var = c.D(this.currentAccount).g;
        if (!r85Var.d.isEmpty()) {
            cq1.o(2131742843, null, arrayList);
        }
        ArrayList arrayList2 = r85Var.d;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            int i2 = f1d.b;
            bec L = bec.L(f1d.class);
            L.H = (TL_wallet.tonConnectSession) obj;
            arrayList.add(L);
        }
        arrayList.add(bec.D(of6.M0(2131742792, null)));
    }

    @Override
    public final CharSequence a0() {
        return of6.M0(2131742793, null);
    }

    @Override
    public final void b0(bec becVar, View view) {
        String M0;
        String str;
        TLRPC.WebDocument webDocument;
        Object obj = becVar.H;
        if (obj instanceof TL_wallet.tonConnectSession) {
            TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj;
            Activity parentActivity = getParentActivity();
            rtb resourceProvider = getResourceProvider();
            ow9 ow9Var = new ow9(this, tonconnectsession, (byte) 25);
            LinearLayout m = wt2.m(parentActivity, 1);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            ImageView imageView = new ImageView(parentActivity);
            imageView.setImageResource(2131231247);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i = wtb.i6;
            eg0 f0 = wtb.f0(wtb.v0(i, resourceProvider), 1, -1);
            qub M = uub.M(i);
            imageView.setBackground(f0);
            uub.j(imageView, f0, null, M, resourceProvider);
            int i2 = wtb.G6;
            uub.s(imageView, i2, resourceProvider, PorterDuff.Mode.SRC_IN);
            d5f.a(imageView);
            frameLayout.addView(imageView, sye.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
            af0 af0Var = new af0(parentActivity);
            af0Var.setRoundRadius(ol.M(38.0f));
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && (webDocument = tonconnectmanifest.icon) != null) {
                af0Var.q(cr5.p(a4d.c(webDocument)), "76_76", null, tonconnectsession.manifest);
            }
            frameLayout.addView(af0Var, sye.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
            m.addView(frameLayout, sye.o(-1, -2));
            TextView textView = new TextView(parentActivity);
            textView.setTypeface(ol.o());
            textView.setTextSize(1, 20.0f);
            textView.setGravity(17);
            TL_wallet.tonConnectManifest tonconnectmanifest2 = tonconnectsession.manifest;
            if (tonconnectmanifest2 != null) {
                M0 = tonconnectmanifest2.name;
            } else {
                M0 = of6.M0(2131742795, null);
            }
            textView.setText(M0);
            uub.X(textView, i2, resourceProvider);
            m.addView(textView, sye.t(-2, -2, 49, 36, 16, 36, 0));
            TL_wallet.tonConnectManifest tonconnectmanifest3 = tonconnectsession.manifest;
            if (tonconnectmanifest3 != null) {
                str = tonconnectmanifest3.url;
            } else {
                str = null;
            }
            String K0 = ol.K0(str, false);
            if (!TextUtils.isEmpty(K0)) {
                TextView textView2 = new TextView(parentActivity);
                np8.v(textView2, 1, 14.0f);
                uub.X(textView2, wtb.Fi, resourceProvider);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) K0);
                textView2.setText(spannableStringBuilder);
                m.addView(textView2, sye.t(-2, -2, 49, 36, 6, 36, 0));
            }
            TextView textView3 = new TextView(parentActivity);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(of6.M0(2131742794, null));
            uub.X(textView3, i2, resourceProvider);
            m.addView(textView3, sye.t(-2, -2, 49, 36, 16, 36, 28));
            a61 a61Var = new a61(resourceProvider, parentActivity, true);
            a61Var.setRoundRadius(24);
            a61Var.setText(of6.M0(2131742767, null));
            int i3 = wtb.q7;
            a61Var.setColor(wtb.v0(i3, resourceProvider));
            if (a61Var.getBackground() != null) {
                Drawable background = a61Var.getBackground();
                qub M2 = uub.M(i3);
                a61Var.setBackground(background);
                uub.j(a61Var, background, M2, null, resourceProvider);
            }
            m.addView(a61Var, sye.t(-1, 44, 1, 16, 0, 16, 16));
            lp7 lp7Var = new lp7(parentActivity, m, resourceProvider);
            lp7Var.show();
            imageView.setOnClickListener(new v75(lp7Var, (byte) 1));
            a61Var.setOnClickListener(new jg(a61Var, ow9Var, lp7Var, resourceProvider, (byte) 21));
        }
    }

    @Override
    public final boolean c0(bec becVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.y1();
        this.a.setClipToPadding(false);
        return this.fragmentView;
    }

    public final void d0(TL_wallet.tonConnectSession tonconnectsession, pic picVar) {
        r85 r85Var = c.D(this.currentAccount).g;
        r85Var.getClass();
        ol.d3(new oh4(r85Var, tonconnectsession, picVar, (byte) 14));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wa waVar;
        if (i == ds7.c4 && (waVar = this.a) != null) {
            waVar.g3.O(true);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ds7.c4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ds7.c4);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.a.setPadding(0, 0, 0, i4);
        this.a.setClipToPadding(false);
    }
}
