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
public final class egd extends msc implements r18 {
    @Override
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.y1();
        this.a.setClipToPadding(false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        if (i == v18.e4 && (zaVar = this.a) != null) {
            zaVar.k3.O(true);
        }
    }

    @Override
    public final void g0(ArrayList arrayList, ksc kscVar) {
        wf5 wf5Var = c.D(this.currentAccount).g;
        if (!wf5Var.d.isEmpty()) {
            arrayList.add(zqc.v(on6.M0(2131742723, null)));
        }
        ArrayList arrayList2 = wf5Var.d;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            int i2 = cgd.b;
            zqc M = zqc.M(cgd.class);
            M.H = (TL_wallet.tonConnectSession) obj;
            arrayList.add(M);
        }
        arrayList.add(zqc.E(on6.M0(2131742671, null)));
    }

    @Override
    public final CharSequence h0() {
        return on6.M0(2131742672, null);
    }

    @Override
    public final void i0(zqc zqcVar, View view) {
        String M0;
        String str;
        TLRPC.WebDocument webDocument;
        Object obj = zqcVar.H;
        if (obj instanceof TL_wallet.tonConnectSession) {
            TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj;
            Activity parentActivity = getParentActivity();
            f6c resourceProvider = getResourceProvider();
            tv9 tv9Var = new tv9(this, tonconnectsession, (byte) 28);
            LinearLayout m = nk4.m(parentActivity, 1);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            ImageView imageView = new ImageView(parentActivity);
            imageView.setImageResource(2131231249);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i = j6c.c6;
            w2a c0 = j6c.c0(j6c.u0(i, resourceProvider), 1, -1);
            i7c M = m7c.M(i);
            imageView.setBackground(c0);
            m7c.j(imageView, c0, null, M, resourceProvider);
            int i2 = j6c.A6;
            m7c.s(imageView, i2, resourceProvider, PorterDuff.Mode.SRC_IN);
            nkf.a(imageView);
            frameLayout.addView(imageView, zdf.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
            xf0 xf0Var = new xf0(parentActivity);
            xf0Var.setRoundRadius(cm.M(38.0f));
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && (webDocument = tonconnectmanifest.icon) != null) {
                xf0Var.q(qy5.p(vid.c(webDocument)), "76_76", null, tonconnectsession.manifest);
            }
            frameLayout.addView(xf0Var, zdf.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
            m.addView(frameLayout, zdf.o(-1, -2));
            TextView textView = new TextView(parentActivity);
            textView.setTypeface(cm.o());
            textView.setTextSize(1, 20.0f);
            textView.setGravity(17);
            TL_wallet.tonConnectManifest tonconnectmanifest2 = tonconnectsession.manifest;
            if (tonconnectmanifest2 != null) {
                M0 = tonconnectmanifest2.name;
            } else {
                M0 = on6.M0(2131742674, null);
            }
            textView.setText(M0);
            m7c.X(textView, i2, resourceProvider);
            m.addView(textView, zdf.t(-2, -2, 49, 36, 16, 36, 0));
            TL_wallet.tonConnectManifest tonconnectmanifest3 = tonconnectsession.manifest;
            if (tonconnectmanifest3 != null) {
                str = tonconnectmanifest3.url;
            } else {
                str = null;
            }
            String K0 = cm.K0(str, false);
            if (!TextUtils.isEmpty(K0)) {
                TextView textView2 = new TextView(parentActivity);
                wz8.w(textView2, 1, 14.0f);
                m7c.X(textView2, j6c.xi, resourceProvider);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) K0);
                textView2.setText(spannableStringBuilder);
                m.addView(textView2, zdf.t(-2, -2, 49, 36, 6, 36, 0));
            }
            TextView textView3 = new TextView(parentActivity);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(on6.M0(2131742673, null));
            m7c.X(textView3, i2, resourceProvider);
            m.addView(textView3, zdf.t(-2, -2, 49, 36, 16, 36, 28));
            f71 f71Var = new f71(resourceProvider, parentActivity, true);
            f71Var.setRoundRadius(24);
            f71Var.setText(on6.M0(2131742646, null));
            int i3 = j6c.k7;
            f71Var.setColor(j6c.u0(i3, resourceProvider));
            if (f71Var.getBackground() != null) {
                Drawable background = f71Var.getBackground();
                i7c M2 = m7c.M(i3);
                f71Var.setBackground(background);
                m7c.j(f71Var, background, M2, null, resourceProvider);
            }
            m.addView(f71Var, zdf.t(-1, 44, 1, 16, 0, 16, 16));
            dy7 dy7Var = new dy7(parentActivity, m, resourceProvider);
            dy7Var.show();
            imageView.setOnClickListener(new ze5(dy7Var, (byte) 1));
            f71Var.setOnClickListener(new xg(f71Var, tv9Var, dy7Var, resourceProvider, (byte) 22));
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(zqc zqcVar, View view) {
        return false;
    }

    public final void k0(TL_wallet.tonConnectSession tonconnectsession, yvc yvcVar) {
        wf5 wf5Var = c.D(this.currentAccount).g;
        wf5Var.getClass();
        cm.f3(new dn4(wf5Var, tonconnectsession, yvcVar, (byte) 12));
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, v18.e4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v18.e4);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.a.setPadding(0, 0, 0, i4);
        this.a.setClipToPadding(false);
    }
}
