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
public final class a2f extends yde implements a38 {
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
        if (i == e38.i4 && (zaVar = this.a) != null) {
            zaVar.j3.O(true);
        }
    }

    @Override
    public final void h0(ArrayList arrayList, wde wdeVar) {
        wg5 wg5Var = c.F(this.currentAccount).g;
        if (!wg5Var.d.isEmpty()) {
            arrayList.add(lce.v(qo6.M0(2131742650, null)));
        }
        ArrayList arrayList2 = wg5Var.d;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            int i2 = y1f.b;
            lce M = lce.M(y1f.class);
            M.H = (TL_wallet.tonConnectSession) obj;
            arrayList.add(M);
        }
        arrayList.add(lce.E(qo6.M0(2131742598, null)));
    }

    @Override
    public final CharSequence i0() {
        return qo6.M0(2131742599, null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void j0(lce lceVar, View view) {
        String M0;
        String str;
        TLRPC.WebDocument webDocument;
        Object obj = lceVar.H;
        if (obj instanceof TL_wallet.tonConnectSession) {
            TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj;
            Activity parentActivity = getParentActivity();
            krd resourceProvider = getResourceProvider();
            xze xzeVar = new xze(this, tonconnectsession, (byte) 3);
            LinearLayout m = kl4.m(parentActivity, 1);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            ImageView imageView = new ImageView(parentActivity);
            imageView.setImageResource(2131231250);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i = ord.c6;
            e4a d0 = ord.d0(ord.u0(i, resourceProvider), 1, -1);
            msd M = qsd.M(i);
            imageView.setBackground(d0);
            qsd.j(imageView, d0, null, M, resourceProvider);
            int i2 = ord.A6;
            qsd.s(imageView, i2, resourceProvider, PorterDuff.Mode.SRC_IN);
            m6h.a(imageView);
            frameLayout.addView(imageView, tzg.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
            vg0 vg0Var = new vg0(parentActivity);
            vg0Var.setRoundRadius(an.M(38.0f));
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && (webDocument = tonconnectmanifest.icon) != null) {
                vg0Var.q(oz5.p(r4f.c(webDocument)), "76_76", null, tonconnectsession.manifest);
            }
            frameLayout.addView(vg0Var, tzg.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
            m.addView(frameLayout, tzg.o(-1, -2));
            TextView textView = new TextView(parentActivity);
            textView.setTypeface(an.o());
            textView.setTextSize(1, 20.0f);
            textView.setGravity(17);
            TL_wallet.tonConnectManifest tonconnectmanifest2 = tonconnectsession.manifest;
            if (tonconnectmanifest2 != null) {
                M0 = tonconnectmanifest2.name;
            } else {
                M0 = qo6.M0(2131742601, null);
            }
            textView.setText(M0);
            qsd.X(textView, i2, resourceProvider);
            m.addView(textView, tzg.t(-2, -2, 49, 36, 16, 36, 0));
            TL_wallet.tonConnectManifest tonconnectmanifest3 = tonconnectsession.manifest;
            if (tonconnectmanifest3 != null) {
                str = tonconnectmanifest3.url;
            } else {
                str = null;
            }
            String L0 = an.L0(str, false);
            if (!TextUtils.isEmpty(L0)) {
                TextView textView2 = new TextView(parentActivity);
                g19.w(textView2, 1, 14.0f);
                qsd.X(textView2, ord.xi, resourceProvider);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) L0);
                textView2.setText(spannableStringBuilder);
                m.addView(textView2, tzg.t(-2, -2, 49, 36, 6, 36, 0));
            }
            TextView textView3 = new TextView(parentActivity);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(qo6.M0(2131742600, null));
            qsd.X(textView3, i2, resourceProvider);
            m.addView(textView3, tzg.t(-2, -2, 49, 36, 16, 36, 28));
            z71 z71Var = new z71(resourceProvider, parentActivity, true);
            z71Var.setRoundRadius(24);
            z71Var.setText(qo6.M0(2131742573, null));
            int i3 = ord.k7;
            z71Var.setColor(ord.u0(i3, resourceProvider));
            if (z71Var.getBackground() != null) {
                Drawable background = z71Var.getBackground();
                msd M2 = qsd.M(i3);
                z71Var.setBackground(background);
                qsd.j(z71Var, background, M2, null, resourceProvider);
            }
            m.addView(z71Var, tzg.t(-1, 44, 1, 16, 0, 16, 16));
            lz7 lz7Var = new lz7(parentActivity, m, resourceProvider);
            lz7Var.show();
            imageView.setOnClickListener(new bg5(lz7Var, (byte) 1));
            z71Var.setOnClickListener(new wh(z71Var, xzeVar, lz7Var, resourceProvider, (byte) 22));
        }
    }

    @Override
    public final boolean k0(lce lceVar, View view) {
        return false;
    }

    public final void l0(TL_wallet.tonConnectSession tonconnectsession, qhe qheVar) {
        wg5 wg5Var = c.F(this.currentAccount).g;
        wg5Var.getClass();
        an.h3(new jn4(wg5Var, tonconnectsession, qheVar, (byte) 14));
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, e38.i4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, e38.i4);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.a.setPadding(0, 0, 0, i4);
        this.a.setClipToPadding(false);
    }
}
