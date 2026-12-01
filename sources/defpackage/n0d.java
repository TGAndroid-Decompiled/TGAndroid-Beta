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
public final class n0d extends sec implements kr7 {
    @Override
    public final void Z(ArrayList arrayList, qec qecVar) {
        x75 x75Var = c.D(this.currentAccount).g;
        if (!x75Var.d.isEmpty()) {
            pp1.o(2131742847, null, arrayList);
        }
        ArrayList arrayList2 = x75Var.d;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            int i2 = l0d.b;
            hdc L = hdc.L(l0d.class);
            L.H = (TL_wallet.tonConnectSession) obj;
            arrayList.add(L);
        }
        arrayList.add(hdc.D(ue6.M0(2131742796, null)));
    }

    @Override
    public final CharSequence a0() {
        return ue6.M0(2131742797, null);
    }

    @Override
    public final void b0(hdc hdcVar, View view) {
        String M0;
        String str;
        TLRPC.WebDocument webDocument;
        Object obj = hdcVar.H;
        if (obj instanceof TL_wallet.tonConnectSession) {
            TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj;
            Activity parentActivity = getParentActivity();
            atb resourceProvider = getResourceProvider();
            zv9 zv9Var = new zv9(this, tonconnectsession, (byte) 25);
            LinearLayout l = nf4.l(parentActivity, 1);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            ImageView imageView = new ImageView(parentActivity);
            imageView.setImageResource(2131231247);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i = etb.i6;
            rf0 f0 = etb.f0(etb.v0(i, resourceProvider), 1, -1);
            ytb M = cub.M(i);
            imageView.setBackground(f0);
            cub.j(imageView, f0, null, M, resourceProvider);
            int i2 = etb.G6;
            cub.s(imageView, i2, resourceProvider, PorterDuff.Mode.SRC_IN);
            g4f.a(imageView);
            frameLayout.addView(imageView, vxe.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
            ne0 ne0Var = new ne0(parentActivity);
            ne0Var.setRoundRadius(gl.M(38.0f));
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && (webDocument = tonconnectmanifest.icon) != null) {
                ne0Var.q(iq5.p(c3d.c(webDocument)), "76_76", null, tonconnectsession.manifest);
            }
            frameLayout.addView(ne0Var, vxe.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
            l.addView(frameLayout, vxe.o(-1, -2));
            TextView textView = new TextView(parentActivity);
            textView.setTypeface(gl.o());
            textView.setTextSize(1, 20.0f);
            textView.setGravity(17);
            TL_wallet.tonConnectManifest tonconnectmanifest2 = tonconnectsession.manifest;
            if (tonconnectmanifest2 != null) {
                M0 = tonconnectmanifest2.name;
            } else {
                M0 = ue6.M0(2131742799, null);
            }
            textView.setText(M0);
            cub.X(textView, i2, resourceProvider);
            l.addView(textView, vxe.t(-2, -2, 49, 36, 16, 36, 0));
            TL_wallet.tonConnectManifest tonconnectmanifest3 = tonconnectsession.manifest;
            if (tonconnectmanifest3 != null) {
                str = tonconnectmanifest3.url;
            } else {
                str = null;
            }
            String K0 = gl.K0(str, false);
            if (!TextUtils.isEmpty(K0)) {
                TextView textView2 = new TextView(parentActivity);
                zo8.v(textView2, 1, 14.0f);
                cub.X(textView2, etb.Fi, resourceProvider);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) K0);
                textView2.setText(spannableStringBuilder);
                l.addView(textView2, vxe.t(-2, -2, 49, 36, 6, 36, 0));
            }
            TextView textView3 = new TextView(parentActivity);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(ue6.M0(2131742798, null));
            cub.X(textView3, i2, resourceProvider);
            l.addView(textView3, vxe.t(-2, -2, 49, 36, 16, 36, 28));
            o51 o51Var = new o51(resourceProvider, parentActivity, true);
            o51Var.setRoundRadius(24);
            o51Var.setText(ue6.M0(2131742771, null));
            int i3 = etb.q7;
            o51Var.setColor(etb.v0(i3, resourceProvider));
            if (o51Var.getBackground() != null) {
                Drawable background = o51Var.getBackground();
                ytb M2 = cub.M(i3);
                o51Var.setBackground(background);
                cub.j(o51Var, background, M2, null, resourceProvider);
            }
            l.addView(o51Var, vxe.t(-1, 44, 1, 16, 0, 16, 16));
            wo7 wo7Var = new wo7(parentActivity, l, resourceProvider);
            wo7Var.show();
            imageView.setOnClickListener(new b75(wo7Var, (byte) 1));
            o51Var.setOnClickListener(new bg(o51Var, zv9Var, wo7Var, resourceProvider, (byte) 21));
        }
    }

    @Override
    public final boolean c0(hdc hdcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.x1();
        this.a.setClipToPadding(false);
        return this.fragmentView;
    }

    public final void d0(TL_wallet.tonConnectSession tonconnectsession, vhc vhcVar) {
        x75 x75Var = c.D(this.currentAccount).g;
        x75Var.getClass();
        gl.d3(new tg4(x75Var, tonconnectsession, vhcVar, (byte) 14));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        va vaVar;
        if (i == or7.c4 && (vaVar = this.a) != null) {
            vaVar.g3.O(true);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, or7.c4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, or7.c4);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.a.setPadding(0, 0, 0, i4);
        this.a.setClipToPadding(false);
    }
}
