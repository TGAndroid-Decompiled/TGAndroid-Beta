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
public final class sid extends uuc implements f38 {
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
        if (i == j38.i4 && (zaVar = this.a) != null) {
            zaVar.j3.O(true);
        }
    }

    @Override
    public final void g0(ArrayList arrayList, suc sucVar) {
        fh5 fh5Var = c.F(this.currentAccount).g;
        if (!fh5Var.d.isEmpty()) {
            arrayList.add(htc.v(xo6.M0(2131742647, null)));
        }
        ArrayList arrayList2 = fh5Var.d;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            int i2 = qid.b;
            htc M = htc.M(qid.class);
            M.H = (TL_wallet.tonConnectSession) obj;
            arrayList.add(M);
        }
        arrayList.add(htc.E(xo6.M0(2131742595, null)));
    }

    @Override
    public final CharSequence h0() {
        return xo6.M0(2131742596, null);
    }

    @Override
    public final void i0(htc htcVar, View view) {
        String M0;
        String str;
        TLRPC.WebDocument webDocument;
        Object obj = htcVar.H;
        if (obj instanceof TL_wallet.tonConnectSession) {
            TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj;
            Activity parentActivity = getParentActivity();
            h8c resourceProvider = getResourceProvider();
            scd scdVar = new scd(this, tonconnectsession, (byte) 4);
            LinearLayout m = rl4.m(parentActivity, 1);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            ImageView imageView = new ImageView(parentActivity);
            imageView.setImageResource(2131231250);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i = l8c.c6;
            l4a d0 = l8c.d0(l8c.u0(i, resourceProvider), 1, -1);
            j9c M = n9c.M(i);
            imageView.setBackground(d0);
            n9c.j(imageView, d0, null, M, resourceProvider);
            int i2 = l8c.A6;
            n9c.s(imageView, i2, resourceProvider, PorterDuff.Mode.SRC_IN);
            anf.a(imageView);
            frameLayout.addView(imageView, mgf.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
            yg0 yg0Var = new yg0(parentActivity);
            yg0Var.setRoundRadius(cn.M(38.0f));
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && (webDocument = tonconnectmanifest.icon) != null) {
                yg0Var.q(xz5.p(kld.c(webDocument)), "76_76", null, tonconnectsession.manifest);
            }
            frameLayout.addView(yg0Var, mgf.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
            m.addView(frameLayout, mgf.o(-1, -2));
            TextView textView = new TextView(parentActivity);
            textView.setTypeface(cn.o());
            textView.setTextSize(1, 20.0f);
            textView.setGravity(17);
            TL_wallet.tonConnectManifest tonconnectmanifest2 = tonconnectsession.manifest;
            if (tonconnectmanifest2 != null) {
                M0 = tonconnectmanifest2.name;
            } else {
                M0 = xo6.M0(2131742598, null);
            }
            textView.setText(M0);
            n9c.X(textView, i2, resourceProvider);
            m.addView(textView, mgf.t(-2, -2, 49, 36, 16, 36, 0));
            TL_wallet.tonConnectManifest tonconnectmanifest3 = tonconnectsession.manifest;
            if (tonconnectmanifest3 != null) {
                str = tonconnectmanifest3.url;
            } else {
                str = null;
            }
            String L0 = cn.L0(str, false);
            if (!TextUtils.isEmpty(L0)) {
                TextView textView2 = new TextView(parentActivity);
                j19.w(textView2, 1, 14.0f);
                n9c.X(textView2, l8c.xi, resourceProvider);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) L0);
                textView2.setText(spannableStringBuilder);
                m.addView(textView2, mgf.t(-2, -2, 49, 36, 6, 36, 0));
            }
            TextView textView3 = new TextView(parentActivity);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(xo6.M0(2131742597, null));
            n9c.X(textView3, i2, resourceProvider);
            m.addView(textView3, mgf.t(-2, -2, 49, 36, 16, 36, 28));
            f81 f81Var = new f81(resourceProvider, parentActivity, true);
            f81Var.setRoundRadius(24);
            f81Var.setText(xo6.M0(2131742570, null));
            int i3 = l8c.k7;
            f81Var.setColor(l8c.u0(i3, resourceProvider));
            if (f81Var.getBackground() != null) {
                Drawable background = f81Var.getBackground();
                j9c M2 = n9c.M(i3);
                f81Var.setBackground(background);
                n9c.j(f81Var, background, M2, null, resourceProvider);
            }
            m.addView(f81Var, mgf.t(-1, 44, 1, 16, 0, 16, 16));
            oz7 oz7Var = new oz7(parentActivity, m, resourceProvider);
            oz7Var.show();
            imageView.setOnClickListener(new jg5(oz7Var, (byte) 1));
            f81Var.setOnClickListener(new xh(f81Var, scdVar, oz7Var, resourceProvider, (byte) 22));
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(htc htcVar, View view) {
        return false;
    }

    public final void k0(TL_wallet.tonConnectSession tonconnectsession, kyc kycVar) {
        fh5 fh5Var = c.F(this.currentAccount).g;
        fh5Var.getClass();
        cn.g3(new qn4(fh5Var, tonconnectsession, kycVar, (byte) 14));
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, j38.i4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, j38.i4);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.a.setPadding(0, 0, 0, i4);
        this.a.setClipToPadding(false);
    }
}
