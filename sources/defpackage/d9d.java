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
public final class d9d extends lmc implements tw7 {
    @Override
    public final void Z(ArrayList arrayList, jmc jmcVar) {
        pb5 pb5Var = c.F(this.currentAccount).g;
        if (!pb5Var.d.isEmpty()) {
            arrayList.add(ykc.v(wi6.M0(2131742678, null)));
        }
        ArrayList arrayList2 = pb5Var.d;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            int i2 = b9d.b;
            ykc M = ykc.M(b9d.class);
            M.H = (TL_wallet.tonConnectSession) obj;
            arrayList.add(M);
        }
        arrayList.add(ykc.E(wi6.M0(2131742626, null)));
    }

    @Override
    public final CharSequence a0() {
        return wi6.M0(2131742627, null);
    }

    @Override
    public final void b0(ykc ykcVar, View view) {
        String M0;
        String str;
        TLRPC.WebDocument webDocument;
        Object obj = ykcVar.H;
        if (obj instanceof TL_wallet.tonConnectSession) {
            TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj;
            Activity parentActivity = getParentActivity();
            k0c resourceProvider = getResourceProvider();
            a7d a7dVar = new a7d(this, tonconnectsession, (byte) 3);
            LinearLayout k = xu2.k(parentActivity, 1);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            ImageView imageView = new ImageView(parentActivity);
            imageView.setImageResource(2131231249);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i = p0c.c6;
            tx9 d0 = p0c.d0(p0c.u0(i, resourceProvider), 1, -1);
            n1c M = r1c.M(i);
            imageView.setBackground(d0);
            r1c.j(imageView, d0, null, M, resourceProvider);
            int i2 = p0c.A6;
            r1c.s(imageView, i2, resourceProvider, PorterDuff.Mode.SRC_IN);
            cdf.a(imageView);
            frameLayout.addView(imageView, o6f.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
            mf0 mf0Var = new mf0(parentActivity);
            mf0Var.setRoundRadius(bm.M(38.0f));
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && (webDocument = tonconnectmanifest.icon) != null) {
                mf0Var.q(gu5.p(vbd.c(webDocument)), "76_76", null, tonconnectsession.manifest);
            }
            frameLayout.addView(mf0Var, o6f.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
            k.addView(frameLayout, o6f.o(-1, -2));
            TextView textView = new TextView(parentActivity);
            textView.setTypeface(bm.o());
            textView.setTextSize(1, 20.0f);
            textView.setGravity(17);
            TL_wallet.tonConnectManifest tonconnectmanifest2 = tonconnectsession.manifest;
            if (tonconnectmanifest2 != null) {
                M0 = tonconnectmanifest2.name;
            } else {
                M0 = wi6.M0(2131742629, null);
            }
            textView.setText(M0);
            r1c.X(textView, i2, resourceProvider);
            k.addView(textView, o6f.t(-2, -2, 49, 36, 16, 36, 0));
            TL_wallet.tonConnectManifest tonconnectmanifest3 = tonconnectsession.manifest;
            if (tonconnectmanifest3 != null) {
                str = tonconnectmanifest3.url;
            } else {
                str = null;
            }
            String L0 = bm.L0(str, false);
            if (!TextUtils.isEmpty(L0)) {
                TextView textView2 = new TextView(parentActivity);
                vu8.w(textView2, 1, 14.0f);
                r1c.X(textView2, p0c.xi, resourceProvider);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) L0);
                textView2.setText(spannableStringBuilder);
                k.addView(textView2, o6f.t(-2, -2, 49, 36, 6, 36, 0));
            }
            TextView textView3 = new TextView(parentActivity);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(wi6.M0(2131742628, null));
            r1c.X(textView3, i2, resourceProvider);
            k.addView(textView3, o6f.t(-2, -2, 49, 36, 16, 36, 28));
            l61 l61Var = new l61(resourceProvider, parentActivity, true);
            l61Var.setRoundRadius(24);
            l61Var.setText(wi6.M0(2131742601, null));
            int i3 = p0c.k7;
            l61Var.setColor(p0c.u0(i3, resourceProvider));
            if (l61Var.getBackground() != null) {
                Drawable background = l61Var.getBackground();
                n1c M2 = r1c.M(i3);
                l61Var.setBackground(background);
                r1c.j(l61Var, background, M2, null, resourceProvider);
            }
            k.addView(l61Var, o6f.t(-1, 44, 1, 16, 0, 16, 16));
            ct7 ct7Var = new ct7(parentActivity, k, resourceProvider);
            ct7Var.show();
            imageView.setOnClickListener(new sa5(ct7Var, (byte) 1));
            l61Var.setOnClickListener(new wg(l61Var, a7dVar, ct7Var, resourceProvider, (byte) 22));
        }
    }

    @Override
    public final boolean c0(ykc ykcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.z1();
        this.a.setClipToPadding(false);
        return this.fragmentView;
    }

    public final void d0(TL_wallet.tonConnectSession tonconnectsession, cqc cqcVar) {
        pb5 pb5Var = c.F(this.currentAccount).g;
        pb5Var.getClass();
        bm.g3(new ui4(pb5Var, tonconnectsession, cqcVar, (byte) 14));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        if (i == xw7.h4 && (zaVar = this.a) != null) {
            zaVar.g3.O(true);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, xw7.h4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, xw7.h4);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.a.setPadding(0, 0, 0, i4);
        this.a.setClipToPadding(false);
    }
}
