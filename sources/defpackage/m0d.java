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
public final class m0d extends qec implements jr7 {
    @Override
    public final void Y(ArrayList arrayList, oec oecVar) {
        y75 y75Var = c.D(this.currentAccount).g;
        if (!y75Var.d.isEmpty()) {
            pp1.o(2131742849, null, arrayList);
        }
        ArrayList arrayList2 = y75Var.d;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            int i2 = k0d.b;
            fdc L = fdc.L(k0d.class);
            L.H = (TL_wallet.tonConnectSession) obj;
            arrayList.add(L);
        }
        arrayList.add(fdc.D(ve6.M0(2131742798, null)));
    }

    @Override
    public final CharSequence Z() {
        return ve6.M0(2131742799, null);
    }

    @Override
    public final void a0(fdc fdcVar, View view) {
        String M0;
        String str;
        TLRPC.WebDocument webDocument;
        Object obj = fdcVar.H;
        if (obj instanceof TL_wallet.tonConnectSession) {
            TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj;
            Activity parentActivity = getParentActivity();
            ysb resourceProvider = getResourceProvider();
            yv9 yv9Var = new yv9(this, tonconnectsession, (byte) 25);
            LinearLayout l = of4.l(parentActivity, 1);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            ImageView imageView = new ImageView(parentActivity);
            imageView.setImageResource(2131231247);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i = ctb.i6;
            rf0 f0 = ctb.f0(ctb.v0(i, resourceProvider), 1, -1);
            wtb M = aub.M(i);
            imageView.setBackground(f0);
            aub.j(imageView, f0, null, M, resourceProvider);
            int i2 = ctb.G6;
            aub.s(imageView, i2, resourceProvider, PorterDuff.Mode.SRC_IN);
            f4f.a(imageView);
            frameLayout.addView(imageView, uxe.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
            ne0 ne0Var = new ne0(parentActivity);
            ne0Var.setRoundRadius(gl.M(38.0f));
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && (webDocument = tonconnectmanifest.icon) != null) {
                ne0Var.q(jq5.p(b3d.c(webDocument)), "76_76", null, tonconnectsession.manifest);
            }
            frameLayout.addView(ne0Var, uxe.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
            l.addView(frameLayout, uxe.o(-1, -2));
            TextView textView = new TextView(parentActivity);
            textView.setTypeface(gl.o());
            textView.setTextSize(1, 20.0f);
            textView.setGravity(17);
            TL_wallet.tonConnectManifest tonconnectmanifest2 = tonconnectsession.manifest;
            if (tonconnectmanifest2 != null) {
                M0 = tonconnectmanifest2.name;
            } else {
                M0 = ve6.M0(2131742801, null);
            }
            textView.setText(M0);
            aub.X(textView, i2, resourceProvider);
            l.addView(textView, uxe.t(-2, -2, 49, 36, 16, 36, 0));
            TL_wallet.tonConnectManifest tonconnectmanifest3 = tonconnectsession.manifest;
            if (tonconnectmanifest3 != null) {
                str = tonconnectmanifest3.url;
            } else {
                str = null;
            }
            String K0 = gl.K0(str, false);
            if (!TextUtils.isEmpty(K0)) {
                TextView textView2 = new TextView(parentActivity);
                yo8.v(textView2, 1, 14.0f);
                aub.X(textView2, ctb.Fi, resourceProvider);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) K0);
                textView2.setText(spannableStringBuilder);
                l.addView(textView2, uxe.t(-2, -2, 49, 36, 6, 36, 0));
            }
            TextView textView3 = new TextView(parentActivity);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(ve6.M0(2131742800, null));
            aub.X(textView3, i2, resourceProvider);
            l.addView(textView3, uxe.t(-2, -2, 49, 36, 16, 36, 28));
            o51 o51Var = new o51(resourceProvider, parentActivity, true);
            o51Var.setRoundRadius(24);
            o51Var.setText(ve6.M0(2131742773, null));
            int i3 = ctb.q7;
            o51Var.setColor(ctb.v0(i3, resourceProvider));
            if (o51Var.getBackground() != null) {
                Drawable background = o51Var.getBackground();
                wtb M2 = aub.M(i3);
                o51Var.setBackground(background);
                aub.j(o51Var, background, M2, null, resourceProvider);
            }
            l.addView(o51Var, uxe.t(-1, 44, 1, 16, 0, 16, 16));
            wo7 wo7Var = new wo7(parentActivity, l, resourceProvider);
            wo7Var.show();
            imageView.setOnClickListener(new c75(wo7Var, (byte) 1));
            o51Var.setOnClickListener(new bg(o51Var, yv9Var, wo7Var, resourceProvider, (byte) 21));
        }
    }

    @Override
    public final boolean b0(fdc fdcVar, View view) {
        return false;
    }

    public final void c0(TL_wallet.tonConnectSession tonconnectsession, shc shcVar) {
        y75 y75Var = c.D(this.currentAccount).g;
        y75Var.getClass();
        gl.d3(new ug4(y75Var, tonconnectsession, shcVar, (byte) 14));
    }

    @Override
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.x1();
        this.a.setClipToPadding(false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        va vaVar;
        if (i == nr7.c4 && (vaVar = this.a) != null) {
            vaVar.g3.O(true);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, nr7.c4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, nr7.c4);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.a.setPadding(0, 0, 0, i4);
        this.a.setClipToPadding(false);
    }
}
