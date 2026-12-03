package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class h7c extends FrameLayout implements otb {
    public boolean E;
    public boolean F;
    public int G;
    public SpannableStringBuilder H;
    public SpannableStringBuilder I;
    public int J;
    public boolean K;
    public boolean L;
    public float M;
    public ValueAnimator N;
    public long O;
    public boolean P;
    public boolean Q;
    public ue6 R;
    public boolean S;
    public boolean T;
    public int U;
    public float V;
    public boolean W;
    public final int a;
    public ValueAnimator a0;
    public final rtb b;
    public fia c;
    public final f7 d;
    public final FrameLayout.LayoutParams e;
    public final tn f;
    public final a91 h;
    public final af0 n;
    public a7c r;
    public final oc0 s;
    public final TextView w;
    public final ImageView x;
    public boolean y;

    public h7c(int i, rtb rtbVar, Context context) {
        super(context);
        this.E = false;
        this.F = false;
        this.G = wtb.U8;
        this.M = 1.0f;
        this.O = 0L;
        this.P = false;
        this.Q = false;
        this.a = i;
        this.b = rtbVar;
        f7 f7Var = new f7(this, context);
        this.d = f7Var;
        f7Var.setWillNotDraw(false);
        f7Var.setOrientation(1);
        addView(f7Var, sye.d(-1, -1.0f, 119, 1.0f, 0.0f, 0.0f, 0.0f));
        d5f.a(f7Var);
        tn tnVar = new tn(false, false, false);
        this.f = tnVar;
        tnVar.w(ol.M(11.0f));
        tnVar.x(ol.o());
        tnVar.u(wtb.v0(wtb.W8, rtbVar));
        tnVar.N = ol.q.x;
        tnVar.b = 17;
        a91 a91Var = new a91(this, context, rtbVar);
        this.h = a91Var;
        a91Var.setWillNotDraw(false);
        a91Var.setPadding(0, ol.M(4.0f), 0, 0);
        f7Var.addView(a91Var, sye.r(-1, -2, 17));
        af0 af0Var = new af0(context);
        this.n = af0Var;
        FrameLayout.LayoutParams e = sye.e(34, 34, 17);
        this.e = e;
        a91Var.addView(af0Var, e);
        this.s = new oc0((rtb) null);
        TextView textView = new TextView(context);
        this.w = textView;
        int v0 = wtb.v0(wtb.z6, rtbVar);
        int i2 = wtb.Fi;
        textView.setTextColor(lo2.f(this.V, v0, wtb.v0(i2, rtbVar)));
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setTypeface(ol.o());
        textView.setMaxLines(3);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        f7Var.addView(textView, sye.t(-1, -2, 17, 4, 0, 4, 0));
        f7Var.setPadding(0, 0, 0, ol.M(4.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ShapeDrawable b0 = wtb.b0(ol.M(2.33f), wtb.v0(i2, rtbVar));
        qub M = uub.M(i2);
        imageView.setBackground(b0);
        uub.j(imageView, b0, M, null, rtbVar);
        addView(imageView, sye.d(6, -1.0f, 115, -3.0f, 3.0f, 0.0f, 3.0f));
        imageView.setTranslationX(-ol.M(3.0f));
        imageView.setVisibility(8);
    }

    private void setLayout(boolean z) {
        float f;
        float f2;
        int M;
        int M2;
        if (this.E == z) {
            return;
        }
        this.E = z;
        if (z) {
            f = 36.0f;
        } else {
            f = 3.0f;
        }
        this.n.setRoundRadius(ol.M(f));
        if (z) {
            f2 = 7.0f;
        } else {
            f2 = 4.0f;
        }
        this.h.setPadding(0, ol.M(f2), 0, 0);
        if (z) {
            M = ol.M(28.0f);
        } else {
            M = ol.M(30.0f);
        }
        FrameLayout.LayoutParams layoutParams = this.e;
        layoutParams.width = M;
        if (z) {
            M2 = ol.M(28.0f);
        } else {
            M2 = ol.M(30.0f);
        }
        layoutParams.height = M2;
    }

    public final void a(long j, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        setLayout(false);
        long j2 = this.O;
        long j3 = tL_forumTopic.id;
        if (j2 == j3) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.Q = false;
        this.O = j3;
        this.P = false;
        String str = tL_forumTopic.title;
        TextView textView = this.w;
        textView.setText(str);
        textView.setVisibility(0);
        int i = tL_forumTopic.id;
        af0 af0Var = this.n;
        if (i == 1) {
            this.Q = true;
            af0Var.b();
            af0Var.setAnimatedEmojiDrawable(null);
            af0Var.setImageResource(2131232152);
            af0Var.setScaleX(0.66f);
            af0Var.setScaleY(0.66f);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            af0Var.b();
            af0Var.setAnimatedEmojiDrawable(dm.m(xgc.t0, tL_forumTopic.icon_emoji_id, null, 3));
            af0Var.setScaleX(1.0f);
            af0Var.setScaleY(1.0f);
        } else {
            af0Var.setAnimatedEmojiDrawable(null);
            af0Var.setImageDrawable(jr4.f(tL_forumTopic));
            af0Var.setScaleX(1.0f);
            af0Var.setScaleY(1.0f);
        }
        setSelected(z);
        g();
        boolean p2 = yg7.s1(this.a).p2(j, tL_forumTopic.id, null);
        int i2 = tL_forumTopic.unread_count;
        if (tL_forumTopic.unread_mentions_count > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (tL_forumTopic.unread_reactions_count > 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        d(i2, p2, z3, z4, z2);
        boolean z5 = tL_forumTopic.pinned;
        if (this.F != z5) {
            this.F = z5;
        }
        h();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.z6));
    }

    public final void b(boolean z, boolean z2) {
        setLayout(z);
        this.Q = true;
        this.P = true;
        String M0 = of6.M0(2131747994, null);
        TextView textView = this.w;
        textView.setText(M0);
        textView.setVisibility(0);
        af0 af0Var = this.n;
        af0Var.b();
        af0Var.setAnimatedEmojiDrawable(null);
        af0Var.setImageResource(2131231072);
        af0Var.setScaleX(1.0f);
        af0Var.setScaleY(1.0f);
        setSelected(z2);
        g();
        h();
        d(0, true, false, false, false);
        if (this.F) {
            this.F = false;
        }
    }

    public final void c(boolean z, boolean z2, boolean z3) {
        int i;
        int i2;
        setLayout(z2);
        this.O = -1L;
        this.Q = true;
        this.P = false;
        if (z) {
            i = 2131753049;
        } else {
            i = 2131754273;
        }
        String M0 = of6.M0(i, null);
        TextView textView = this.w;
        textView.setText(M0);
        if (z) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        textView.setVisibility(i2);
        af0 af0Var = this.n;
        af0Var.b();
        af0Var.setAnimatedEmojiDrawable(null);
        if (z) {
            a7c a7cVar = new a7c(getContext());
            a7cVar.b.setColor(wtb.v0(wtb.Fi, this.b));
            af0Var.setImageDrawable(a7cVar);
            this.r = a7cVar;
        } else {
            af0Var.setImageResource(2131232492);
            this.r = null;
        }
        af0Var.setScaleX(1.0f);
        af0Var.setScaleY(1.0f);
        setSelected(z3);
        g();
        h();
        d(0, true, false, false, false);
        if (this.F) {
            this.F = false;
        }
    }

    public final void d(int i, boolean z, boolean z2, boolean z3, boolean z4) {
        int i2;
        int i3;
        tn tnVar = this.f;
        if (z3) {
            this.G = wtb.Z5;
            SpannableStringBuilder spannableStringBuilder = this.I;
            if (spannableStringBuilder == null) {
                spannableStringBuilder = new SpannableStringBuilder("❤️");
                mo2 mo2Var = new mo2(2131231970, 0);
                mo2Var.I = 0.8f;
                mo2Var.J = 0.8f;
                mo2Var.H = 0.5f;
                mo2Var.r = -ol.M(3.0f);
                mo2Var.s = 0.0f;
                spannableStringBuilder.setSpan(mo2Var, 0, spannableStringBuilder.length(), 33);
                this.I = spannableStringBuilder;
            }
            tnVar.t(spannableStringBuilder, z4, true);
        } else if (z2) {
            if (z) {
                i3 = wtb.V8;
            } else {
                i3 = wtb.U8;
            }
            this.G = i3;
            SpannableStringBuilder spannableStringBuilder2 = this.H;
            if (spannableStringBuilder2 == null) {
                spannableStringBuilder2 = new SpannableStringBuilder("@");
                mo2 mo2Var2 = new mo2(2131231971, 0);
                mo2Var2.I = 0.8f;
                mo2Var2.J = 0.8f;
                mo2Var2.H = 0.5f;
                mo2Var2.r = -ol.M(3.0f);
                mo2Var2.s = 0.0f;
                spannableStringBuilder2.setSpan(mo2Var2, 0, 1, 33);
                this.H = spannableStringBuilder2;
            }
            tnVar.t(spannableStringBuilder2, z4, true);
        } else if (i > 0) {
            if (z) {
                i2 = wtb.V8;
            } else {
                i2 = wtb.U8;
            }
            this.G = i2;
            tnVar.t(of6.E(i, ','), z4, true);
        } else {
            this.G = wtb.V8;
            tnVar.t("", z4, true);
        }
        if (z4 && (this.J < i || ((!this.K && z2) || (!this.L && z3)))) {
            ValueAnimator valueAnimator = this.N;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.N = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.N = ofFloat;
            ofFloat.addUpdateListener(new f7c(this, (byte) 1));
            this.N.addListener(new jfb(this, (byte) 9));
            z00.o(2.0f, this.N);
            this.N.setDuration(200L);
            this.N.start();
        }
        this.J = i;
        this.K = z2;
        this.L = z3;
        this.h.invalidate();
    }

    public final void e() {
        setLayout(false);
        this.O = -1L;
        this.Q = true;
        this.P = false;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        int M = ol.M(38.0f);
        TextView textView = this.w;
        xe6 xe6Var = new xe6(M, textView);
        xe6Var.e = 0.75f;
        spannableStringBuilder.setSpan(xe6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        af0 af0Var = this.n;
        af0Var.b();
        af0Var.setAnimatedEmojiDrawable(null);
        ue6 ue6Var = this.R;
        if (ue6Var == null) {
            rtb rtbVar = this.b;
            ue6 ue6Var2 = new ue6(rtbVar);
            this.R = ue6Var2;
            ue6Var2.j(38.0f);
            this.R.setCallback(af0Var);
            int v0 = wtb.v0(wtb.z6, rtbVar);
            this.R.g(wtb.p1(0.15f, v0), wtb.p1(0.5f, v0), wtb.p1(0.6f, v0), wtb.p1(0.15f, v0));
            ue6Var = this.R;
            ue6Var.n = false;
        }
        af0Var.setImageDrawable(ue6Var);
        af0Var.setScaleX(1.0f);
        af0Var.setScaleY(1.0f);
        setSelected(false);
        g();
        d(0, true, false, false, false);
        if (this.F) {
            this.F = false;
        }
        h();
    }

    public final void f(TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        boolean z2;
        boolean z3;
        setLayout(true);
        this.P = false;
        this.Q = false;
        long n = uh3.n(tL_forumTopic.from_id);
        if (n == this.O) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.O = n;
        String k = uh3.k(xgc.t0, n);
        TextView textView = this.w;
        textView.setText(k);
        textView.setVisibility(0);
        int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        af0 af0Var = this.n;
        oc0 oc0Var = this.s;
        int i2 = this.a;
        if (i >= 0) {
            TLRPC.User X1 = yg7.s1(i2).X1(Long.valueOf(n));
            oc0Var.q(X1);
            af0Var.g(X1, oc0Var);
        } else {
            TLRPC.Chat M0 = yg7.s1(i2).M0(Long.valueOf(-n));
            oc0Var.p(M0);
            af0Var.g(M0, oc0Var);
        }
        af0Var.setScaleX(1.0f);
        af0Var.setScaleY(1.0f);
        h();
        setSelected(z);
        int i3 = tL_forumTopic.unread_count;
        if (tL_forumTopic.unread_reactions_count > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        d(i3, false, false, z3, z2);
        if (this.F) {
            this.F = false;
        }
    }

    public final void g() {
        float f;
        int i = wtb.z6;
        rtb rtbVar = this.b;
        int v0 = wtb.v0(i, rtbVar);
        int v02 = wtb.v0(wtb.Fi, rtbVar);
        if (this.P) {
            f = 1.0f;
        } else {
            f = this.V;
        }
        int f2 = lo2.f(f, v0, v02);
        this.S = true;
        this.U = f2;
        boolean z = this.Q;
        this.T = z;
        af0 af0Var = this.n;
        if (!z) {
            af0Var.setColorFilter(null);
        } else {
            af0Var.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        }
        af0Var.setEmojiColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        af0Var.invalidate();
    }

    public final void h() {
        int i;
        float f = 1.0f;
        float f2 = (1.0f - this.V) * (-ol.M(3.0f));
        ImageView imageView = this.x;
        imageView.setTranslationX(f2);
        if (this.V <= 0.0f) {
            i = 8;
        } else {
            i = 0;
        }
        imageView.setVisibility(i);
        int i2 = wtb.z6;
        rtb rtbVar = this.b;
        int v0 = wtb.v0(i2, rtbVar);
        int v02 = wtb.v0(wtb.Fi, rtbVar);
        if (!this.P) {
            f = this.V;
        }
        this.w.setTextColor(lo2.f(f, v0, v02));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(ol.M(64.0f), 1073741824), i2);
    }

    public void setReorder(boolean z) {
        this.y = z;
        this.d.invalidate();
    }

    @Override
    public void setSelected(boolean z) {
        float f;
        if (this.W == z) {
            return;
        }
        this.W = z;
        ValueAnimator valueAnimator = this.a0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.V;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.a0 = ofFloat;
        ofFloat.addUpdateListener(new f7c(this, (byte) 0));
        this.a0.addListener(new s6a((byte) 11, this, z));
        this.a0.setInterpolator(j63.h);
        this.a0.setDuration(320L);
        this.a0.start();
    }

    @Override
    public final void updateColors() {
        float f;
        try {
            TextView textView = this.w;
            float f2 = 1.0f;
            rtb rtbVar = this.b;
            if (textView != null) {
                int v0 = wtb.v0(wtb.z6, rtbVar);
                int v02 = wtb.v0(wtb.Fi, rtbVar);
                if (this.P) {
                    f = 1.0f;
                } else {
                    f = this.V;
                }
                textView.setTextColor(lo2.f(f, v0, v02));
            }
            af0 af0Var = this.n;
            if (af0Var != null) {
                int v03 = wtb.v0(wtb.z6, rtbVar);
                int v04 = wtb.v0(wtb.Fi, rtbVar);
                if (!this.P) {
                    f2 = this.V;
                }
                int f3 = lo2.f(f2, v03, v04);
                if (!this.S || f3 != this.U || this.Q != this.T) {
                    g();
                }
            }
            a7c a7cVar = this.r;
            if (a7cVar != null) {
                a7cVar.b.setColor(wtb.v0(wtb.Fi, rtbVar));
                if (af0Var != null) {
                    af0Var.invalidate();
                }
            }
            if (this.R != null) {
                int v05 = wtb.v0(wtb.z6, rtbVar);
                this.R.g(wtb.p1(0.15f, v05), wtb.p1(0.5f, v05), wtb.p1(0.6f, v05), wtb.p1(0.15f, v05));
                this.R.n = false;
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
