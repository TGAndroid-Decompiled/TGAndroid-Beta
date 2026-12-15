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
public final class i5d extends mjc implements kv7 {
    @Override
    public final void a0(ArrayList arrayList, kjc kjcVar) {
        cb5 cb5Var = c.D(this.currentAccount).g;
        if (!cb5Var.d.isEmpty()) {
            arrayList.add(zhc.v(fi6.M0(2131742759, null)));
        }
        ArrayList arrayList2 = cb5Var.d;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            int i2 = g5d.b;
            zhc M = zhc.M(g5d.class);
            M.H = (TL_wallet.tonConnectSession) obj;
            arrayList.add(M);
        }
        arrayList.add(zhc.E(fi6.M0(2131742708, null)));
    }

    @Override
    public final CharSequence b0() {
        return fi6.M0(2131742709, null);
    }

    @Override
    public final void c0(zhc zhcVar, View view) {
        String M0;
        String str;
        TLRPC.WebDocument webDocument;
        Object obj = zhcVar.H;
        if (obj instanceof TL_wallet.tonConnectSession) {
            TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj;
            Activity parentActivity = getParentActivity();
            rxb resourceProvider = getResourceProvider();
            qo9 qo9Var = new qo9(this, tonconnectsession, (byte) 28);
            LinearLayout k = zu2.k(parentActivity, 1);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            ImageView imageView = new ImageView(parentActivity);
            imageView.setImageResource(2131231247);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i = vxb.c6;
            tv9 c0 = vxb.c0(vxb.u0(i, resourceProvider), 1, -1);
            tyb M = xyb.M(i);
            imageView.setBackground(c0);
            xyb.j(imageView, c0, null, M, resourceProvider);
            int i2 = vxb.A6;
            xyb.s(imageView, i2, resourceProvider, PorterDuff.Mode.SRC_IN);
            h9f.a(imageView);
            frameLayout.addView(imageView, x2f.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
            mf0 mf0Var = new mf0(parentActivity);
            mf0Var.setRoundRadius(bm.M(38.0f));
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && (webDocument = tonconnectmanifest.icon) != null) {
                mf0Var.q(qt5.p(b8d.c(webDocument)), "76_76", null, tonconnectsession.manifest);
            }
            frameLayout.addView(mf0Var, x2f.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
            k.addView(frameLayout, x2f.o(-1, -2));
            TextView textView = new TextView(parentActivity);
            textView.setTypeface(bm.o());
            textView.setTextSize(1, 20.0f);
            textView.setGravity(17);
            TL_wallet.tonConnectManifest tonconnectmanifest2 = tonconnectsession.manifest;
            if (tonconnectmanifest2 != null) {
                M0 = tonconnectmanifest2.name;
            } else {
                M0 = fi6.M0(2131742711, null);
            }
            textView.setText(M0);
            xyb.X(textView, i2, resourceProvider);
            k.addView(textView, x2f.t(-2, -2, 49, 36, 16, 36, 0));
            TL_wallet.tonConnectManifest tonconnectmanifest3 = tonconnectsession.manifest;
            if (tonconnectmanifest3 != null) {
                str = tonconnectmanifest3.url;
            } else {
                str = null;
            }
            String K0 = bm.K0(str, false);
            if (!TextUtils.isEmpty(K0)) {
                TextView textView2 = new TextView(parentActivity);
                zs8.w(textView2, 1, 14.0f);
                xyb.X(textView2, vxb.xi, resourceProvider);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) K0);
                textView2.setText(spannableStringBuilder);
                k.addView(textView2, x2f.t(-2, -2, 49, 36, 6, 36, 0));
            }
            TextView textView3 = new TextView(parentActivity);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(fi6.M0(2131742710, null));
            xyb.X(textView3, i2, resourceProvider);
            k.addView(textView3, x2f.t(-2, -2, 49, 36, 16, 36, 28));
            o61 o61Var = new o61(resourceProvider, parentActivity, true);
            o61Var.setRoundRadius(24);
            o61Var.setText(fi6.M0(2131742683, null));
            int i3 = vxb.k7;
            o61Var.setColor(vxb.u0(i3, resourceProvider));
            if (o61Var.getBackground() != null) {
                Drawable background = o61Var.getBackground();
                tyb M2 = xyb.M(i3);
                o61Var.setBackground(background);
                xyb.j(o61Var, background, M2, null, resourceProvider);
            }
            k.addView(o61Var, x2f.t(-1, 44, 1, 16, 0, 16, 16));
            ur7 ur7Var = new ur7(parentActivity, k, resourceProvider);
            ur7Var.show();
            imageView.setOnClickListener(new ga5(ur7Var, (byte) 1));
            o61Var.setOnClickListener(new wg(o61Var, qo9Var, ur7Var, resourceProvider, (byte) 22));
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
    public final boolean d0(zhc zhcVar, View view) {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        if (i == ov7.e4 && (zaVar = this.a) != null) {
            zaVar.h3.O(true);
        }
    }

    public final void e0(TL_wallet.tonConnectSession tonconnectsession, qmc qmcVar) {
        cb5 cb5Var = c.D(this.currentAccount).g;
        cb5Var.getClass();
        bm.f3(new mj4(cb5Var, tonconnectsession, qmcVar, (byte) 12));
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ov7.e4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ov7.e4);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.a.setPadding(0, 0, 0, i4);
        this.a.setClipToPadding(false);
    }
}
