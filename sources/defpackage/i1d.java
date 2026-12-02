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
public final class i1d extends nfc implements as7 {
    @Override
    public final void Z(ArrayList arrayList, lfc lfcVar) {
        s85 s85Var = c.D(this.currentAccount).g;
        if (!s85Var.d.isEmpty()) {
            cq1.o(2131742843, null, arrayList);
        }
        ArrayList arrayList2 = s85Var.d;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            int i2 = g1d.b;
            cec L = cec.L(g1d.class);
            L.H = (TL_wallet.tonConnectSession) obj;
            arrayList.add(L);
        }
        arrayList.add(cec.D(pf6.M0(2131742792, null)));
    }

    @Override
    public final CharSequence a0() {
        return pf6.M0(2131742793, null);
    }

    @Override
    public final void b0(cec cecVar, View view) {
        String M0;
        String str;
        TLRPC.WebDocument webDocument;
        Object obj = cecVar.H;
        if (obj instanceof TL_wallet.tonConnectSession) {
            TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj;
            Activity parentActivity = getParentActivity();
            stb resourceProvider = getResourceProvider();
            pw9 pw9Var = new pw9(this, tonconnectsession, (byte) 25);
            LinearLayout m = wt2.m(parentActivity, 1);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            ImageView imageView = new ImageView(parentActivity);
            imageView.setImageResource(2131231247);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i = xtb.i6;
            eg0 f0 = xtb.f0(xtb.v0(i, resourceProvider), 1, -1);
            rub M = vub.M(i);
            imageView.setBackground(f0);
            vub.j(imageView, f0, null, M, resourceProvider);
            int i2 = xtb.G6;
            vub.s(imageView, i2, resourceProvider, PorterDuff.Mode.SRC_IN);
            e5f.a(imageView);
            frameLayout.addView(imageView, tye.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
            af0 af0Var = new af0(parentActivity);
            af0Var.setRoundRadius(ol.M(38.0f));
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && (webDocument = tonconnectmanifest.icon) != null) {
                af0Var.q(dr5.p(b4d.c(webDocument)), "76_76", null, tonconnectsession.manifest);
            }
            frameLayout.addView(af0Var, tye.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
            m.addView(frameLayout, tye.o(-1, -2));
            TextView textView = new TextView(parentActivity);
            textView.setTypeface(ol.o());
            textView.setTextSize(1, 20.0f);
            textView.setGravity(17);
            TL_wallet.tonConnectManifest tonconnectmanifest2 = tonconnectsession.manifest;
            if (tonconnectmanifest2 != null) {
                M0 = tonconnectmanifest2.name;
            } else {
                M0 = pf6.M0(2131742795, null);
            }
            textView.setText(M0);
            vub.X(textView, i2, resourceProvider);
            m.addView(textView, tye.t(-2, -2, 49, 36, 16, 36, 0));
            TL_wallet.tonConnectManifest tonconnectmanifest3 = tonconnectsession.manifest;
            if (tonconnectmanifest3 != null) {
                str = tonconnectmanifest3.url;
            } else {
                str = null;
            }
            String K0 = ol.K0(str, false);
            if (!TextUtils.isEmpty(K0)) {
                TextView textView2 = new TextView(parentActivity);
                op8.v(textView2, 1, 14.0f);
                vub.X(textView2, xtb.Fi, resourceProvider);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) K0);
                textView2.setText(spannableStringBuilder);
                m.addView(textView2, tye.t(-2, -2, 49, 36, 6, 36, 0));
            }
            TextView textView3 = new TextView(parentActivity);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(pf6.M0(2131742794, null));
            vub.X(textView3, i2, resourceProvider);
            m.addView(textView3, tye.t(-2, -2, 49, 36, 16, 36, 28));
            a61 a61Var = new a61(resourceProvider, parentActivity, true);
            a61Var.setRoundRadius(24);
            a61Var.setText(pf6.M0(2131742767, null));
            int i3 = xtb.q7;
            a61Var.setColor(xtb.v0(i3, resourceProvider));
            if (a61Var.getBackground() != null) {
                Drawable background = a61Var.getBackground();
                rub M2 = vub.M(i3);
                a61Var.setBackground(background);
                vub.j(a61Var, background, M2, null, resourceProvider);
            }
            m.addView(a61Var, tye.t(-1, 44, 1, 16, 0, 16, 16));
            mp7 mp7Var = new mp7(parentActivity, m, resourceProvider);
            mp7Var.show();
            imageView.setOnClickListener(new w75(mp7Var, (byte) 1));
            a61Var.setOnClickListener(new jg(a61Var, pw9Var, mp7Var, resourceProvider, (byte) 21));
        }
    }

    @Override
    public final boolean c0(cec cecVar, View view) {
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

    public final void d0(TL_wallet.tonConnectSession tonconnectsession, qic qicVar) {
        s85 s85Var = c.D(this.currentAccount).g;
        s85Var.getClass();
        ol.d3(new ph4(s85Var, tonconnectsession, qicVar, (byte) 14));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wa waVar;
        if (i == es7.c4 && (waVar = this.a) != null) {
            waVar.g3.O(true);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, es7.c4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, es7.c4);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.a.setPadding(0, 0, 0, i4);
        this.a.setClipToPadding(false);
    }
}
