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
public final class rxc extends ecc implements ap7 {
    @Override
    public final void X(ArrayList arrayList, ccc cccVar) {
        x55 x55Var = c.C(this.currentAccount).g;
        if (!x55Var.d.isEmpty()) {
            dp1.o(2131742849, null, arrayList);
        }
        ArrayList arrayList2 = x55Var.d;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            int i2 = pxc.b;
            tac K = tac.K(pxc.class);
            K.H = (TL_wallet.tonConnectSession) obj;
            arrayList.add(K);
        }
        arrayList.add(tac.C(sc6.M0(2131742798, null)));
    }

    @Override
    public final CharSequence Y() {
        return sc6.M0(2131742799, null);
    }

    @Override
    public final void Z(tac tacVar, View view) {
        String M0;
        String str;
        TLRPC.WebDocument webDocument;
        Object obj = tacVar.H;
        if (obj instanceof TL_wallet.tonConnectSession) {
            TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj;
            Activity parentActivity = getParentActivity();
            kqb resourceProvider = getResourceProvider();
            tw9 tw9Var = new tw9(this, tonconnectsession, (byte) 24);
            LinearLayout m = ks2.m(parentActivity, 1);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            ImageView imageView = new ImageView(parentActivity);
            imageView.setImageResource(2131231247);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i = pqb.i6;
            hf0 f0 = pqb.f0(pqb.v0(i, resourceProvider), 1, -1);
            jrb M = nrb.M(i);
            imageView.setBackground(f0);
            nrb.j(imageView, f0, null, M, resourceProvider);
            int i2 = pqb.G6;
            nrb.s(imageView, i2, resourceProvider, PorterDuff.Mode.SRC_IN);
            g1f.a(imageView);
            frameLayout.addView(imageView, que.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
            de0 de0Var = new de0(parentActivity);
            de0Var.setRoundRadius(gl.M(38.0f));
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && (webDocument = tonconnectmanifest.icon) != null) {
                de0Var.q(io5.p(g0d.c(webDocument)), "76_76", null, tonconnectsession.manifest);
            }
            frameLayout.addView(de0Var, que.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
            m.addView(frameLayout, que.o(-1, -2));
            TextView textView = new TextView(parentActivity);
            textView.setTypeface(gl.o());
            textView.setTextSize(1, 20.0f);
            textView.setGravity(17);
            TL_wallet.tonConnectManifest tonconnectmanifest2 = tonconnectsession.manifest;
            if (tonconnectmanifest2 != null) {
                M0 = tonconnectmanifest2.name;
            } else {
                M0 = sc6.M0(2131742801, null);
            }
            textView.setText(M0);
            nrb.X(textView, i2, resourceProvider);
            m.addView(textView, que.t(-2, -2, 49, 36, 16, 36, 0));
            TL_wallet.tonConnectManifest tonconnectmanifest3 = tonconnectsession.manifest;
            if (tonconnectmanifest3 != null) {
                str = tonconnectmanifest3.url;
            } else {
                str = null;
            }
            String K0 = gl.K0(str, false);
            if (!TextUtils.isEmpty(K0)) {
                TextView textView2 = new TextView(parentActivity);
                km8.v(textView2, 1, 14.0f);
                nrb.X(textView2, pqb.Fi, resourceProvider);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) K0);
                textView2.setText(spannableStringBuilder);
                m.addView(textView2, que.t(-2, -2, 49, 36, 6, 36, 0));
            }
            TextView textView3 = new TextView(parentActivity);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(sc6.M0(2131742800, null));
            nrb.X(textView3, i2, resourceProvider);
            m.addView(textView3, que.t(-2, -2, 49, 36, 16, 36, 28));
            d51 d51Var = new d51(resourceProvider, parentActivity, true);
            d51Var.setRoundRadius(24);
            d51Var.setText(sc6.M0(2131742773, null));
            int i3 = pqb.q7;
            d51Var.setColor(pqb.v0(i3, resourceProvider));
            if (d51Var.getBackground() != null) {
                Drawable background = d51Var.getBackground();
                jrb M2 = nrb.M(i3);
                d51Var.setBackground(background);
                nrb.j(d51Var, background, M2, null, resourceProvider);
            }
            m.addView(d51Var, que.t(-1, 44, 1, 16, 0, 16, 16));
            um7 um7Var = new um7(parentActivity, m, resourceProvider);
            um7Var.show();
            imageView.setOnClickListener(new b55(um7Var, (byte) 1));
            d51Var.setOnClickListener(new bg(d51Var, tw9Var, um7Var, resourceProvider, (byte) 21));
        }
    }

    @Override
    public final boolean a0(tac tacVar, View view) {
        return false;
    }

    public final void b0(TL_wallet.tonConnectSession tonconnectsession, gfc gfcVar) {
        x55 x55Var = c.C(this.currentAccount).g;
        x55Var.getClass();
        gl.d3(new of4(x55Var, tonconnectsession, gfcVar, (byte) 15));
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
        va vaVar;
        if (i == ep7.d4 && (vaVar = this.a) != null) {
            vaVar.g3.O(true);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ep7.d4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ep7.d4);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.a.setPadding(0, 0, 0, i4);
        this.a.setClipToPadding(false);
    }
}
