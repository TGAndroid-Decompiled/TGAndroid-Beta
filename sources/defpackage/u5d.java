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
public final class u5d extends vjc implements ov7 {
    @Override
    public final void a0(ArrayList arrayList, tjc tjcVar) {
        fb5 fb5Var = c.D(this.currentAccount).g;
        if (!fb5Var.d.isEmpty()) {
            arrayList.add(iic.v(ii6.M0(2131742759, null)));
        }
        ArrayList arrayList2 = fb5Var.d;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            int i2 = s5d.b;
            iic M = iic.M(s5d.class);
            M.H = (TL_wallet.tonConnectSession) obj;
            arrayList.add(M);
        }
        arrayList.add(iic.E(ii6.M0(2131742708, null)));
    }

    @Override
    public final CharSequence b0() {
        return ii6.M0(2131742709, null);
    }

    @Override
    public final void c0(iic iicVar, View view) {
        String M0;
        String str;
        TLRPC.WebDocument webDocument;
        Object obj = iicVar.H;
        if (obj instanceof TL_wallet.tonConnectSession) {
            TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj;
            Activity parentActivity = getParentActivity();
            ayb resourceProvider = getResourceProvider();
            uo9 uo9Var = new uo9(this, tonconnectsession, (byte) 28);
            LinearLayout k = zu2.k(parentActivity, 1);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            ImageView imageView = new ImageView(parentActivity);
            imageView.setImageResource(2131231247);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i = eyb.c6;
            xv9 c0 = eyb.c0(eyb.u0(i, resourceProvider), 1, -1);
            czb M = gzb.M(i);
            imageView.setBackground(c0);
            gzb.j(imageView, c0, null, M, resourceProvider);
            int i2 = eyb.A6;
            gzb.s(imageView, i2, resourceProvider, PorterDuff.Mode.SRC_IN);
            t9f.a(imageView);
            frameLayout.addView(imageView, j3f.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
            mf0 mf0Var = new mf0(parentActivity);
            mf0Var.setRoundRadius(bm.M(38.0f));
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && (webDocument = tonconnectmanifest.icon) != null) {
                mf0Var.q(tt5.p(n8d.c(webDocument)), "76_76", null, tonconnectsession.manifest);
            }
            frameLayout.addView(mf0Var, j3f.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
            k.addView(frameLayout, j3f.o(-1, -2));
            TextView textView = new TextView(parentActivity);
            textView.setTypeface(bm.o());
            textView.setTextSize(1, 20.0f);
            textView.setGravity(17);
            TL_wallet.tonConnectManifest tonconnectmanifest2 = tonconnectsession.manifest;
            if (tonconnectmanifest2 != null) {
                M0 = tonconnectmanifest2.name;
            } else {
                M0 = ii6.M0(2131742711, null);
            }
            textView.setText(M0);
            gzb.X(textView, i2, resourceProvider);
            k.addView(textView, j3f.t(-2, -2, 49, 36, 16, 36, 0));
            TL_wallet.tonConnectManifest tonconnectmanifest3 = tonconnectsession.manifest;
            if (tonconnectmanifest3 != null) {
                str = tonconnectmanifest3.url;
            } else {
                str = null;
            }
            String K0 = bm.K0(str, false);
            if (!TextUtils.isEmpty(K0)) {
                TextView textView2 = new TextView(parentActivity);
                dt8.w(textView2, 1, 14.0f);
                gzb.X(textView2, eyb.xi, resourceProvider);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) K0);
                textView2.setText(spannableStringBuilder);
                k.addView(textView2, j3f.t(-2, -2, 49, 36, 6, 36, 0));
            }
            TextView textView3 = new TextView(parentActivity);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(ii6.M0(2131742710, null));
            gzb.X(textView3, i2, resourceProvider);
            k.addView(textView3, j3f.t(-2, -2, 49, 36, 16, 36, 28));
            o61 o61Var = new o61(resourceProvider, parentActivity, true);
            o61Var.setRoundRadius(24);
            o61Var.setText(ii6.M0(2131742683, null));
            int i3 = eyb.k7;
            o61Var.setColor(eyb.u0(i3, resourceProvider));
            if (o61Var.getBackground() != null) {
                Drawable background = o61Var.getBackground();
                czb M2 = gzb.M(i3);
                o61Var.setBackground(background);
                gzb.j(o61Var, background, M2, null, resourceProvider);
            }
            k.addView(o61Var, j3f.t(-1, 44, 1, 16, 0, 16, 16));
            yr7 yr7Var = new yr7(parentActivity, k, resourceProvider);
            yr7Var.show();
            imageView.setOnClickListener(new ja5(yr7Var, (byte) 1));
            o61Var.setOnClickListener(new wg(o61Var, uo9Var, yr7Var, resourceProvider, (byte) 22));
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
    public final boolean d0(iic iicVar, View view) {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        if (i == sv7.e4 && (zaVar = this.a) != null) {
            zaVar.h3.O(true);
        }
    }

    public final void e0(TL_wallet.tonConnectSession tonconnectsession, zmc zmcVar) {
        fb5 fb5Var = c.D(this.currentAccount).g;
        fb5Var.getClass();
        bm.f3(new pj4(fb5Var, tonconnectsession, zmcVar, (byte) 12));
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, sv7.e4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, sv7.e4);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.a.setPadding(0, 0, 0, i4);
        this.a.setClipToPadding(false);
    }
}
