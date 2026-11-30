package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class q7 extends FrameLayout implements b94, hqb {
    public int E;
    public int F;
    public in2 G;
    public int H;
    public int I;
    public ColorFilter J;
    public int K;
    public final fm0 a;
    public in2 b;
    public final de0 c;
    public final ImageView d;
    public final TextView e;
    public mi4 f;
    public final c1 h;
    public final kqb n;
    public boolean r;
    public boolean s;
    public int w;
    public int x;
    public in2 y;

    public q7(Context context, kqb kqbVar) {
        super(context);
        this.a = new fm0(0, this, t43.h, 380L, false);
        this.h = new c1(this, (byte) 4);
        this.n = kqbVar;
        de0 de0Var = new de0(context);
        this.c = de0Var;
        addView(de0Var, que.c(32.0f, 32));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageResource(2131231275);
        addView(imageView, que.d(24, 24.0f, 16, 8.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 14.0f);
        addView(textView, que.d(-2, -2.0f, 16, 38.0f, 0.0f, 12.0f, 0.0f));
        this.x = gl.M(28.0f);
        updateColors();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        int i = this.x;
        canvas.drawRoundRect(0.0f, 0.0f, width, height, i, i, pqb.l0(this.w));
        super.dispatchDraw(canvas);
    }

    public mi4 getFilter() {
        return this.f;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.s) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(gl.M(135.0f), Integer.MIN_VALUE), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void setData(mi4 mi4Var) {
        this.f = mi4Var;
        this.s = false;
        String str = mi4Var.c;
        if (str == null) {
            str = sc6.M0(mi4Var.b, null);
        }
        this.e.setText(str);
        in2 M = pqb.M(gl.M(32.0f), mi4Var.a);
        this.b = M;
        int i = pqb.Fi;
        kqb kqbVar = this.n;
        pqb.z1(M, pqb.v0(i, kqbVar), false);
        in2 in2Var = this.b;
        int i2 = pqb.Ji;
        pqb.z1(in2Var, pqb.v0(i2, kqbVar), true);
        byte b = mi4Var.d;
        float f = 16.0f;
        de0 de0Var = this.c;
        if (b == 4) {
            TLObject tLObject = mi4Var.f;
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                if (pdc.h(pdc.t0).f().id == user.id) {
                    in2 M2 = pqb.M(gl.M(32.0f), 2131231005);
                    int M3 = gl.M(16.0f);
                    int M4 = gl.M(16.0f);
                    M2.e = M3;
                    M2.f = M4;
                    pqb.z1(M2, pqb.v0(i, kqbVar), false);
                    pqb.z1(M2, pqb.v0(i2, kqbVar), true);
                    de0Var.setImageDrawable(M2);
                    return;
                }
                de0Var.getImageReceiver().q0(gl.M(16.0f));
                de0Var.getImageReceiver().U(user, this.b, null);
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                this.s = fd2.Y(chat);
                ImageReceiver imageReceiver = de0Var.getImageReceiver();
                if (this.s) {
                    f = 10.0f;
                }
                int M5 = gl.M(f);
                this.x = M5;
                imageReceiver.q0(M5);
                de0Var.getImageReceiver().U(chat, this.b, null);
            }
        } else if (b == 7) {
            in2 M6 = pqb.M(gl.M(32.0f), 2131230998);
            int M7 = gl.M(16.0f);
            int M8 = gl.M(16.0f);
            M6.e = M7;
            M6.f = M8;
            pqb.z1(M6, pqb.v0(i, kqbVar), false);
            pqb.z1(M6, pqb.v0(i2, kqbVar), true);
            de0Var.setImageDrawable(M6);
            this.y = M6;
            this.E = pqb.v0(i, kqbVar);
            this.F = pqb.v0(i2, kqbVar);
        } else {
            de0Var.setImageDrawable(this.b);
        }
    }

    public void setExpanded(boolean z) {
        TextView textView = this.e;
        if (z) {
            textView.setVisibility(0);
            return;
        }
        textView.setVisibility(8);
        setSelectedForDelete(false);
    }

    public void setSelectedForDelete(boolean z) {
        fm0 fm0Var = this.a;
        if (fm0Var.f != z) {
            c1 c1Var = this.h;
            gl.r(c1Var);
            fm0Var.a(z, true);
            if (z) {
                gl.e3(c1Var, 2000L);
            }
        }
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
        if (i == 0) {
            updateColors();
            invalidate();
        }
    }

    @Override
    public final void updateColors() {
        int v0;
        float f = this.a.e;
        boolean z = this.r;
        kqb kqbVar = this.n;
        if (z) {
            v0 = pqb.p1(0.075f, pqb.v0(pqb.G6, kqbVar));
        } else {
            v0 = pqb.v0(pqb.Ti, kqbVar);
        }
        int i = pqb.Fi;
        int v02 = pqb.v0(i, kqbVar);
        int v03 = pqb.v0(pqb.G6, kqbVar);
        int i2 = pqb.Ji;
        int v04 = pqb.v0(i2, kqbVar);
        this.w = en2.f(f, v0, v02);
        this.e.setTextColor(en2.f(f, v03, v04));
        ImageView imageView = this.d;
        if (imageView.getColorFilter() != this.J || this.K != v04) {
            imageView.setColorFilter(v04);
            this.J = imageView.getColorFilter();
            this.K = v04;
        }
        imageView.setAlpha(f);
        float f2 = 0.82f * f;
        imageView.setScaleX(f2);
        imageView.setScaleY(f2);
        int v05 = pqb.v0(i, kqbVar);
        int v06 = pqb.v0(i2, kqbVar);
        in2 in2Var = this.b;
        if (in2Var != null && (in2Var != this.G || v05 != this.H || v06 != this.I)) {
            pqb.z1(in2Var, v05, false);
            pqb.z1(this.b, v06, true);
            this.G = this.b;
            this.H = v05;
            this.I = v06;
        }
        float f3 = 1.0f - f;
        de0 de0Var = this.c;
        de0Var.setAlpha(f3);
        mi4 mi4Var = this.f;
        if (mi4Var != null && mi4Var.d == 7) {
            in2 in2Var2 = this.y;
            if (in2Var2 != null) {
                if (v05 != this.E || v06 != this.F) {
                    pqb.z1(in2Var2, v05, false);
                    pqb.z1(this.y, v06, true);
                    this.E = v05;
                    this.F = v06;
                    de0Var.invalidate();
                }
            } else {
                setData(mi4Var);
            }
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void v0(float f, int i) {
    }
}
