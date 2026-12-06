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
public final class qs extends FrameLayout implements ut7 {
    public final int a;
    public final db6 b;
    public final Runnable c;

    public qs(Context context, int i, nvb nvbVar, Runnable runnable, hf3 hf3Var) {
        super(context);
        int i2;
        this.a = i;
        this.c = runnable;
        nx2.r(i).B();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, n0f.e(-1, -2, 17));
        ImageView imageView = new ImageView(context);
        int M = ul.M(80.0f);
        int i3 = svb.K7;
        ShapeDrawable K = svb.K(M, svb.w0(i3, nvbVar));
        mwb M2 = qwb.M(i3);
        imageView.setBackground(K);
        qwb.j(imageView, K, M2, null, nvbVar);
        imageView.setImageResource(2131231608);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (hf3Var != null) {
            i2 = 14;
        } else {
            i2 = 0;
        }
        linearLayout.addView(imageView, n0f.t(80, 80, 49, 0, i2, 0, 14));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        qwb.X(textView, svb.j5, nvbVar);
        textView.setTypeface(ul.o());
        textView.setGravity(1);
        textView.setText(fg6.M0(2131754152, null));
        linearLayout.addView(textView, n0f.t(-1, -2, 1, 32, 0, 32, 9));
        db6 db6Var = new db6(context, null);
        this.b = db6Var;
        db6Var.setTextSize(1, 14.0f);
        qwb.X(db6Var, svb.z6, nvbVar);
        db6Var.setGravity(1);
        b();
        linearLayout.addView(db6Var, n0f.t(-1, -2, 1, 32, 0, 32, 25));
        linearLayout.addView(a(2131232060, fg6.N0("ArchiveHintSection1"), fg6.N0("ArchiveHintSection1Info"), nvbVar), n0f.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(2131232061, fg6.N0("ArchiveHintSection2"), fg6.N0("ArchiveHintSection2Info"), nvbVar), n0f.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(2131232063, fg6.N0("ArchiveHintSection3"), fg6.N0("ArchiveHintSection3Info"), nvbVar), n0f.t(-1, -2, 7, 32, 0, 32, 16));
        if (hf3Var != null) {
            g61 i4 = pvb.i(24, nvbVar, context, true);
            i4.i(fg6.N0("GotIt"), false, true);
            i4.setOnClickListener(new k1(hf3Var, (byte) 9));
            linearLayout.addView(i4, n0f.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
        }
    }

    public final FrameLayout a(int i, String str, String str2, nvb nvbVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        ImageView imageView = new ImageView(getContext());
        int i2 = svb.j5;
        qwb.s(imageView, i2, nvbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(i);
        frameLayout.addView(imageView, n0f.d(24, 24.0f, 51, 0.0f, 8.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        qwb.X(textView, i2, nvbVar);
        textView.setTypeface(ul.o());
        textView.setTextSize(0, ul.M(14.0f));
        textView.setText(str);
        linearLayout.addView(textView, n0f.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(getContext());
        qwb.X(textView2, svb.z6, nvbVar);
        textView2.setTextSize(0, ul.M(14.0f));
        textView2.setText(str2);
        linearLayout.addView(textView2, n0f.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, n0f.d(-1, -2.0f, 55, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void b() {
        boolean z;
        String str;
        TLRPC.GlobalPrivacySettings globalPrivacySettings = nx2.r(this.a).Y;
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
        String N0 = fg6.N0(str);
        int i = svb.Xc;
        SpannableStringBuilder P2 = ul.P2(N0, i, 0, this.c, null);
        SpannableString spannableString = new SpannableString(">");
        Drawable mutate = getContext().getResources().getDrawable(2131232067).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        ro2 ro2Var = new ro2(0, mutate);
        ro2Var.a(i);
        ro2Var.c(ul.M(18.0f));
        ro2Var.F = ul.M(11.0f);
        ro2Var.r = -ul.M(5.0f);
        spannableString.setSpan(ro2Var, 0, spannableString.length(), 33);
        this.b.setText(ul.I2(P2, spannableString, ">"));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.m0) {
            b();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yt7.f(this.a).b(this, yt7.m0);
        b();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.f(this.a).n(this, yt7.m0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(ul.M(400.0f), View.MeasureSpec.getSize(i)), 1073741824), i2);
    }
}
