package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class ks extends FrameLayout implements zr7 {
    public final int a;
    public final ma6 b;
    public final Runnable c;

    public ks(Context context, int i, rtb rtbVar, Runnable runnable, bf3 bf3Var) {
        super(context);
        int i2;
        this.a = i;
        this.c = runnable;
        ix2.r(i).B();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, sye.e(-1, -2, 17));
        ImageView imageView = new ImageView(context);
        int M = ol.M(80.0f);
        int i3 = wtb.K7;
        ShapeDrawable K = wtb.K(M, wtb.v0(i3, rtbVar));
        qub M2 = uub.M(i3);
        imageView.setBackground(K);
        uub.j(imageView, K, M2, null, rtbVar);
        imageView.setImageResource(2131231608);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (bf3Var != null) {
            i2 = 14;
        } else {
            i2 = 0;
        }
        linearLayout.addView(imageView, sye.t(80, 80, 49, 0, i2, 0, 14));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        uub.X(textView, wtb.j5, rtbVar);
        textView.setTypeface(ol.o());
        textView.setGravity(1);
        textView.setText(of6.M0(2131754152, null));
        linearLayout.addView(textView, sye.t(-1, -2, 1, 32, 0, 32, 9));
        ma6 ma6Var = new ma6(context, null);
        this.b = ma6Var;
        ma6Var.setTextSize(1, 14.0f);
        uub.X(ma6Var, wtb.z6, rtbVar);
        ma6Var.setGravity(1);
        b();
        linearLayout.addView(ma6Var, sye.t(-1, -2, 1, 32, 0, 32, 25));
        linearLayout.addView(a(2131232060, of6.N0("ArchiveHintSection1"), of6.N0("ArchiveHintSection1Info"), rtbVar), sye.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(2131232061, of6.N0("ArchiveHintSection2"), of6.N0("ArchiveHintSection2Info"), rtbVar), sye.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(2131232063, of6.N0("ArchiveHintSection3"), of6.N0("ArchiveHintSection3Info"), rtbVar), sye.t(-1, -2, 7, 32, 0, 32, 16));
        if (bf3Var != null) {
            a61 i4 = ttb.i(24, rtbVar, context, true);
            i4.i(of6.N0("GotIt"), false, true);
            i4.setOnClickListener(new k1(bf3Var, (byte) 9));
            linearLayout.addView(i4, sye.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
        }
    }

    public final FrameLayout a(int i, String str, String str2, rtb rtbVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        ImageView imageView = new ImageView(getContext());
        int i2 = wtb.j5;
        uub.s(imageView, i2, rtbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(i);
        frameLayout.addView(imageView, sye.d(24, 24.0f, 51, 0.0f, 8.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        uub.X(textView, i2, rtbVar);
        textView.setTypeface(ol.o());
        textView.setTextSize(0, ol.M(14.0f));
        textView.setText(str);
        linearLayout.addView(textView, sye.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(getContext());
        uub.X(textView2, wtb.z6, rtbVar);
        textView2.setTextSize(0, ol.M(14.0f));
        textView2.setText(str2);
        linearLayout.addView(textView2, sye.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, sye.d(-1, -2.0f, 55, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void b() {
        boolean z;
        String str;
        TLRPC.GlobalPrivacySettings globalPrivacySettings = ix2.r(this.a).Y;
        if (globalPrivacySettings != null) {
            z = globalPrivacySettings.keep_archived_unmuted;
        } else {
            z = true;
        }
        if (z) {
            str = "ArchiveHintSubtitle";
        } else {
            str = "ArchiveHintSubtitleUnmutedMove";
        }
        String N0 = of6.N0(str);
        int i = wtb.Xc;
        SpannableStringBuilder O2 = ol.O2(N0, i, 0, this.c, null);
        SpannableString spannableString = new SpannableString(">");
        Drawable mutate = getContext().getResources().getDrawable(2131232067).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        mo2 mo2Var = new mo2(0, mutate);
        mo2Var.a(i);
        mo2Var.c(ol.M(18.0f));
        mo2Var.F = ol.M(11.0f);
        mo2Var.r = -ol.M(5.0f);
        spannableString.setSpan(mo2Var, 0, spannableString.length(), 33);
        this.b.setText(ol.H2(O2, spannableString, ">"));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.k0) {
            b();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ds7.f(this.a).b(this, ds7.k0);
        b();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ds7.f(this.a).n(this, ds7.k0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(ol.M(400.0f), View.MeasureSpec.getSize(i)), 1073741824), i2);
    }
}
