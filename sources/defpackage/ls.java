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
public final class ls extends FrameLayout implements as7 {
    public final int a;
    public final oa6 b;
    public final Runnable c;

    public ls(Context context, int i, stb stbVar, Runnable runnable, cf3 cf3Var) {
        super(context);
        int i2;
        this.a = i;
        this.c = runnable;
        jx2.r(i).B();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, sye.e(-1, -2, 17));
        ImageView imageView = new ImageView(context);
        int M = pl.M(80.0f);
        int i3 = wtb.K7;
        ShapeDrawable K = wtb.K(M, wtb.v0(i3, stbVar));
        qub M2 = uub.M(i3);
        imageView.setBackground(K);
        uub.j(imageView, K, M2, null, stbVar);
        imageView.setImageResource(2131231608);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (cf3Var != null) {
            i2 = 14;
        } else {
            i2 = 0;
        }
        linearLayout.addView(imageView, sye.t(80, 80, 49, 0, i2, 0, 14));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        uub.X(textView, wtb.j5, stbVar);
        textView.setTypeface(pl.o());
        textView.setGravity(1);
        textView.setText(qf6.M0(2131754152, null));
        linearLayout.addView(textView, sye.t(-1, -2, 1, 32, 0, 32, 9));
        oa6 oa6Var = new oa6(context, null);
        this.b = oa6Var;
        oa6Var.setTextSize(1, 14.0f);
        uub.X(oa6Var, wtb.z6, stbVar);
        oa6Var.setGravity(1);
        b();
        linearLayout.addView(oa6Var, sye.t(-1, -2, 1, 32, 0, 32, 25));
        linearLayout.addView(a(2131232060, qf6.N0("ArchiveHintSection1"), qf6.N0("ArchiveHintSection1Info"), stbVar), sye.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(2131232061, qf6.N0("ArchiveHintSection2"), qf6.N0("ArchiveHintSection2Info"), stbVar), sye.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(2131232063, qf6.N0("ArchiveHintSection3"), qf6.N0("ArchiveHintSection3Info"), stbVar), sye.t(-1, -2, 7, 32, 0, 32, 16));
        if (cf3Var != null) {
            b61 i4 = zzb.i(24, stbVar, context, true);
            i4.i(qf6.N0("GotIt"), false, true);
            i4.setOnClickListener(new k1(cf3Var, (byte) 9));
            linearLayout.addView(i4, sye.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
        }
    }

    public final FrameLayout a(int i, String str, String str2, stb stbVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        ImageView imageView = new ImageView(getContext());
        int i2 = wtb.j5;
        uub.s(imageView, i2, stbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(i);
        frameLayout.addView(imageView, sye.d(24, 24.0f, 51, 0.0f, 8.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        uub.X(textView, i2, stbVar);
        textView.setTypeface(pl.o());
        textView.setTextSize(0, pl.M(14.0f));
        textView.setText(str);
        linearLayout.addView(textView, sye.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(getContext());
        uub.X(textView2, wtb.z6, stbVar);
        textView2.setTextSize(0, pl.M(14.0f));
        textView2.setText(str2);
        linearLayout.addView(textView2, sye.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, sye.d(-1, -2.0f, 55, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void b() {
        boolean z;
        String str;
        TLRPC.GlobalPrivacySettings globalPrivacySettings = jx2.r(this.a).Y;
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
        String N0 = qf6.N0(str);
        int i = wtb.Xc;
        SpannableStringBuilder P2 = pl.P2(N0, i, 0, this.c, null);
        SpannableString spannableString = new SpannableString(">");
        Drawable mutate = getContext().getResources().getDrawable(2131232067).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        no2 no2Var = new no2(0, mutate);
        no2Var.a(i);
        no2Var.c(pl.M(18.0f));
        no2Var.F = pl.M(11.0f);
        no2Var.r = -pl.M(5.0f);
        spannableString.setSpan(no2Var, 0, spannableString.length(), 33);
        this.b.setText(pl.I2(P2, spannableString, ">"));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.k0) {
            b();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.f(this.a).b(this, es7.k0);
        b();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(this.a).n(this, es7.k0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(pl.M(400.0f), View.MeasureSpec.getSize(i)), 1073741824), i2);
    }
}
