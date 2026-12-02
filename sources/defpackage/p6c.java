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
public final class p6c extends FrameLayout implements xsb {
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
    public ae6 R;
    public boolean S;
    public boolean T;
    public int U;
    public float V;
    public boolean W;
    public final int a;
    public ValueAnimator a0;
    public final atb b;
    public qha c;
    public final f7 d;
    public final FrameLayout.LayoutParams e;
    public final gn f;
    public final o81 h;
    public final ne0 n;
    public i6c r;
    public final bc0 s;
    public final TextView w;
    public final ImageView x;
    public boolean y;

    public p6c(int i, atb atbVar, Context context) {
        super(context);
        this.E = false;
        this.F = false;
        this.G = etb.U8;
        this.M = 1.0f;
        this.O = 0L;
        this.P = false;
        this.Q = false;
        this.a = i;
        this.b = atbVar;
        f7 f7Var = new f7(this, context);
        this.d = f7Var;
        f7Var.setWillNotDraw(false);
        f7Var.setOrientation(1);
        addView(f7Var, vxe.d(-1, -1.0f, 119, 1.0f, 0.0f, 0.0f, 0.0f));
        g4f.a(f7Var);
        gn gnVar = new gn(false, false, false);
        this.f = gnVar;
        gnVar.w(gl.M(11.0f));
        gnVar.x(gl.o());
        gnVar.u(etb.v0(etb.W8, atbVar));
        gnVar.N = gl.q.x;
        gnVar.b = 17;
        o81 o81Var = new o81(this, context, atbVar);
        this.h = o81Var;
        o81Var.setWillNotDraw(false);
        o81Var.setPadding(0, gl.M(4.0f), 0, 0);
        f7Var.addView(o81Var, vxe.r(-1, -2, 17));
        ne0 ne0Var = new ne0(context);
        this.n = ne0Var;
        FrameLayout.LayoutParams e = vxe.e(34, 34, 17);
        this.e = e;
        o81Var.addView(ne0Var, e);
        this.s = new bc0((atb) null);
        TextView textView = new TextView(context);
        this.w = textView;
        int v0 = etb.v0(etb.z6, atbVar);
        int i2 = etb.Fi;
        textView.setTextColor(yn2.f(this.V, v0, etb.v0(i2, atbVar)));
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setTypeface(gl.o());
        textView.setMaxLines(3);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        f7Var.addView(textView, vxe.t(-1, -2, 17, 4, 0, 4, 0));
        f7Var.setPadding(0, 0, 0, gl.M(4.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ShapeDrawable b0 = etb.b0(gl.M(2.33f), etb.v0(i2, atbVar));
        ytb M = cub.M(i2);
        imageView.setBackground(b0);
        cub.j(imageView, b0, M, null, atbVar);
        addView(imageView, vxe.d(6, -1.0f, 115, -3.0f, 3.0f, 0.0f, 3.0f));
        imageView.setTranslationX(-gl.M(3.0f));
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
        this.n.setRoundRadius(gl.M(f));
        if (z) {
            f2 = 7.0f;
        } else {
            f2 = 4.0f;
        }
        this.h.setPadding(0, gl.M(f2), 0, 0);
        if (z) {
            M = gl.M(28.0f);
        } else {
            M = gl.M(30.0f);
        }
        FrameLayout.LayoutParams layoutParams = this.e;
        layoutParams.width = M;
        if (z) {
            M2 = gl.M(28.0f);
        } else {
            M2 = gl.M(30.0f);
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
        ne0 ne0Var = this.n;
        if (i == 1) {
            this.Q = true;
            ne0Var.b();
            ne0Var.setAnimatedEmojiDrawable(null);
            ne0Var.setImageResource(2131232152);
            ne0Var.setScaleX(0.66f);
            ne0Var.setScaleY(0.66f);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            ne0Var.b();
            ne0Var.setAnimatedEmojiDrawable(vl.m(dgc.t0, tL_forumTopic.icon_emoji_id, null, 3));
            ne0Var.setScaleX(1.0f);
            ne0Var.setScaleY(1.0f);
        } else {
            ne0Var.setAnimatedEmojiDrawable(null);
            ne0Var.setImageDrawable(qq4.f(tL_forumTopic));
            ne0Var.setScaleX(1.0f);
            ne0Var.setScaleY(1.0f);
        }
        setSelected(z);
        g();
        boolean p2 = fg7.s1(this.a).p2(j, tL_forumTopic.id, null);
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
        hashSet.add(Integer.valueOf(etb.z6));
    }

    public final void b(boolean z, boolean z2) {
        setLayout(z);
        this.Q = true;
        this.P = true;
        String M0 = ue6.M0(2131747994, null);
        TextView textView = this.w;
        textView.setText(M0);
        textView.setVisibility(0);
        ne0 ne0Var = this.n;
        ne0Var.b();
        ne0Var.setAnimatedEmojiDrawable(null);
        ne0Var.setImageResource(2131231072);
        ne0Var.setScaleX(1.0f);
        ne0Var.setScaleY(1.0f);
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
        String M0 = ue6.M0(i, null);
        TextView textView = this.w;
        textView.setText(M0);
        if (z) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        textView.setVisibility(i2);
        ne0 ne0Var = this.n;
        ne0Var.b();
        ne0Var.setAnimatedEmojiDrawable(null);
        if (z) {
            i6c i6cVar = new i6c(getContext());
            i6cVar.b.setColor(etb.v0(etb.Fi, this.b));
            ne0Var.setImageDrawable(i6cVar);
            this.r = i6cVar;
        } else {
            ne0Var.setImageResource(2131232492);
            this.r = null;
        }
        ne0Var.setScaleX(1.0f);
        ne0Var.setScaleY(1.0f);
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
        gn gnVar = this.f;
        if (z3) {
            this.G = etb.Z5;
            SpannableStringBuilder spannableStringBuilder = this.I;
            if (spannableStringBuilder == null) {
                spannableStringBuilder = new SpannableStringBuilder("❤️");
                zn2 zn2Var = new zn2(2131231970, 0);
                zn2Var.I = 0.8f;
                zn2Var.J = 0.8f;
                zn2Var.H = 0.5f;
                zn2Var.r = -gl.M(3.0f);
                zn2Var.s = 0.0f;
                spannableStringBuilder.setSpan(zn2Var, 0, spannableStringBuilder.length(), 33);
                this.I = spannableStringBuilder;
            }
            gnVar.t(spannableStringBuilder, z4, true);
        } else if (z2) {
            if (z) {
                i3 = etb.V8;
            } else {
                i3 = etb.U8;
            }
            this.G = i3;
            SpannableStringBuilder spannableStringBuilder2 = this.H;
            if (spannableStringBuilder2 == null) {
                spannableStringBuilder2 = new SpannableStringBuilder("@");
                zn2 zn2Var2 = new zn2(2131231971, 0);
                zn2Var2.I = 0.8f;
                zn2Var2.J = 0.8f;
                zn2Var2.H = 0.5f;
                zn2Var2.r = -gl.M(3.0f);
                zn2Var2.s = 0.0f;
                spannableStringBuilder2.setSpan(zn2Var2, 0, 1, 33);
                this.H = spannableStringBuilder2;
            }
            gnVar.t(spannableStringBuilder2, z4, true);
        } else if (i > 0) {
            if (z) {
                i2 = etb.V8;
            } else {
                i2 = etb.U8;
            }
            this.G = i2;
            gnVar.t(ue6.E(i, ','), z4, true);
        } else {
            this.G = etb.V8;
            gnVar.t("", z4, true);
        }
        if (z4 && (this.J < i || ((!this.K && z2) || (!this.L && z3)))) {
            ValueAnimator valueAnimator = this.N;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.N = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.N = ofFloat;
            ofFloat.addUpdateListener(new n6c(this, (byte) 1));
            this.N.addListener(new reb(this, (byte) 9));
            m00.o(2.0f, this.N);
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
        int M = gl.M(38.0f);
        TextView textView = this.w;
        de6 de6Var = new de6(M, textView);
        de6Var.e = 0.75f;
        spannableStringBuilder.setSpan(de6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        ne0 ne0Var = this.n;
        ne0Var.b();
        ne0Var.setAnimatedEmojiDrawable(null);
        ae6 ae6Var = this.R;
        if (ae6Var == null) {
            atb atbVar = this.b;
            ae6 ae6Var2 = new ae6(atbVar);
            this.R = ae6Var2;
            ae6Var2.j(38.0f);
            this.R.setCallback(ne0Var);
            int v0 = etb.v0(etb.z6, atbVar);
            this.R.g(etb.p1(0.15f, v0), etb.p1(0.5f, v0), etb.p1(0.6f, v0), etb.p1(0.15f, v0));
            ae6Var = this.R;
            ae6Var.n = false;
        }
        ne0Var.setImageDrawable(ae6Var);
        ne0Var.setScaleX(1.0f);
        ne0Var.setScaleY(1.0f);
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
        long n = bh3.n(tL_forumTopic.from_id);
        if (n == this.O) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.O = n;
        String k = bh3.k(dgc.t0, n);
        TextView textView = this.w;
        textView.setText(k);
        textView.setVisibility(0);
        int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        ne0 ne0Var = this.n;
        bc0 bc0Var = this.s;
        int i2 = this.a;
        if (i >= 0) {
            TLRPC.User X1 = fg7.s1(i2).X1(Long.valueOf(n));
            bc0Var.q(X1);
            ne0Var.g(X1, bc0Var);
        } else {
            TLRPC.Chat M0 = fg7.s1(i2).M0(Long.valueOf(-n));
            bc0Var.p(M0);
            ne0Var.g(M0, bc0Var);
        }
        ne0Var.setScaleX(1.0f);
        ne0Var.setScaleY(1.0f);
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
        int i = etb.z6;
        atb atbVar = this.b;
        int v0 = etb.v0(i, atbVar);
        int v02 = etb.v0(etb.Fi, atbVar);
        if (this.P) {
            f = 1.0f;
        } else {
            f = this.V;
        }
        int f2 = yn2.f(f, v0, v02);
        this.S = true;
        this.U = f2;
        boolean z = this.Q;
        this.T = z;
        ne0 ne0Var = this.n;
        if (!z) {
            ne0Var.setColorFilter(null);
        } else {
            ne0Var.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        }
        ne0Var.setEmojiColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        ne0Var.invalidate();
    }

    public final void h() {
        int i;
        float f = 1.0f;
        float f2 = (1.0f - this.V) * (-gl.M(3.0f));
        ImageView imageView = this.x;
        imageView.setTranslationX(f2);
        if (this.V <= 0.0f) {
            i = 8;
        } else {
            i = 0;
        }
        imageView.setVisibility(i);
        int i2 = etb.z6;
        atb atbVar = this.b;
        int v0 = etb.v0(i2, atbVar);
        int v02 = etb.v0(etb.Fi, atbVar);
        if (!this.P) {
            f = this.V;
        }
        this.w.setTextColor(yn2.f(f, v0, v02));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(gl.M(64.0f), 1073741824), i2);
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
        ofFloat.addUpdateListener(new n6c(this, (byte) 0));
        this.a0.addListener(new d6a((byte) 11, this, z));
        this.a0.setInterpolator(q53.h);
        this.a0.setDuration(320L);
        this.a0.start();
    }

    @Override
    public final void updateColors() {
        float f;
        try {
            TextView textView = this.w;
            float f2 = 1.0f;
            atb atbVar = this.b;
            if (textView != null) {
                int v0 = etb.v0(etb.z6, atbVar);
                int v02 = etb.v0(etb.Fi, atbVar);
                if (this.P) {
                    f = 1.0f;
                } else {
                    f = this.V;
                }
                textView.setTextColor(yn2.f(f, v0, v02));
            }
            ne0 ne0Var = this.n;
            if (ne0Var != null) {
                int v03 = etb.v0(etb.z6, atbVar);
                int v04 = etb.v0(etb.Fi, atbVar);
                if (!this.P) {
                    f2 = this.V;
                }
                int f3 = yn2.f(f2, v03, v04);
                if (!this.S || f3 != this.U || this.Q != this.T) {
                    g();
                }
            }
            i6c i6cVar = this.r;
            if (i6cVar != null) {
                i6cVar.b.setColor(etb.v0(etb.Fi, atbVar));
                if (ne0Var != null) {
                    ne0Var.invalidate();
                }
            }
            if (this.R != null) {
                int v05 = etb.v0(etb.z6, atbVar);
                this.R.g(etb.p1(0.15f, v05), etb.p1(0.5f, v05), etb.p1(0.6f, v05), etb.p1(0.15f, v05));
                this.R.n = false;
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
