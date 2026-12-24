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
public final class s7 extends FrameLayout implements nb4, h0c {
    public int E;
    public int F;
    public jp2 G;
    public int H;
    public int I;
    public ColorFilter J;
    public int K;
    public final mn0 a;
    public jp2 b;
    public final mf0 c;
    public final ImageView d;
    public final TextView e;
    public ml4 f;
    public final c1 h;
    public final k0c n;
    public boolean r;
    public boolean s;
    public int w;
    public int x;
    public jp2 y;

    public s7(Context context, k0c k0cVar) {
        super(context);
        this.a = new mn0(0, this, a73.h, 380L, false);
        this.h = new c1(this, (byte) 4);
        this.n = k0cVar;
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        addView(mf0Var, n6f.c(32.0f, 32));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageResource(2131231277);
        addView(imageView, n6f.d(24, 24.0f, 16, 8.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 14.0f);
        addView(textView, n6f.d(-2, -2.0f, 16, 38.0f, 0.0f, 12.0f, 0.0f));
        this.x = bm.M(28.0f);
        updateColors();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        int i = this.x;
        canvas.drawRoundRect(0.0f, 0.0f, width, height, i, i, p0c.k0(this.w));
        super.dispatchDraw(canvas);
    }

    public ml4 getFilter() {
        return this.f;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.s) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(135.0f), Integer.MIN_VALUE), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void setData(ml4 ml4Var) {
        this.f = ml4Var;
        this.s = false;
        String str = ml4Var.c;
        if (str == null) {
            str = wi6.M0(ml4Var.b, null);
        }
        this.e.setText(str);
        jp2 K = p0c.K(bm.M(32.0f), ml4Var.a);
        this.b = K;
        int i = p0c.xi;
        k0c k0cVar = this.n;
        p0c.z1(K, p0c.u0(i, k0cVar), false);
        jp2 jp2Var = this.b;
        int i2 = p0c.Bi;
        p0c.z1(jp2Var, p0c.u0(i2, k0cVar), true);
        byte b = ml4Var.d;
        float f = 16.0f;
        mf0 mf0Var = this.c;
        if (b == 4) {
            TLObject tLObject = ml4Var.f;
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                if (znc.h(znc.t0).f().id == user.id) {
                    jp2 K2 = p0c.K(bm.M(32.0f), 2131231005);
                    int M = bm.M(16.0f);
                    int M2 = bm.M(16.0f);
                    K2.e = M;
                    K2.f = M2;
                    p0c.z1(K2, p0c.u0(i, k0cVar), false);
                    p0c.z1(K2, p0c.u0(i2, k0cVar), true);
                    mf0Var.setImageDrawable(K2);
                    return;
                }
                mf0Var.getImageReceiver().o0(bm.M(16.0f));
                mf0Var.getImageReceiver().S(user, this.b, null);
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                this.s = bf2.Y(chat);
                ImageReceiver imageReceiver = mf0Var.getImageReceiver();
                if (this.s) {
                    f = 10.0f;
                }
                int M3 = bm.M(f);
                this.x = M3;
                imageReceiver.o0(M3);
                mf0Var.getImageReceiver().S(chat, this.b, null);
            }
        } else if (b == 7) {
            jp2 K3 = p0c.K(bm.M(32.0f), 2131230998);
            int M4 = bm.M(16.0f);
            int M5 = bm.M(16.0f);
            K3.e = M4;
            K3.f = M5;
            p0c.z1(K3, p0c.u0(i, k0cVar), false);
            p0c.z1(K3, p0c.u0(i2, k0cVar), true);
            mf0Var.setImageDrawable(K3);
            this.y = K3;
            this.E = p0c.u0(i, k0cVar);
            this.F = p0c.u0(i2, k0cVar);
        } else {
            mf0Var.setImageDrawable(this.b);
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
        mn0 mn0Var = this.a;
        if (mn0Var.f != z) {
            c1 c1Var = this.h;
            bm.r(c1Var);
            mn0Var.a(z, true);
            if (z) {
                bm.h3(c1Var, 2000L);
            }
        }
    }

    @Override
    public final void updateColors() {
        int u0;
        float f = this.a.e;
        boolean z = this.r;
        k0c k0cVar = this.n;
        if (z) {
            u0 = p0c.p1(0.075f, p0c.u0(p0c.A6, k0cVar));
        } else {
            u0 = p0c.u0(p0c.Li, k0cVar);
        }
        int i = p0c.xi;
        int u02 = p0c.u0(i, k0cVar);
        int u03 = p0c.u0(p0c.A6, k0cVar);
        int i2 = p0c.Bi;
        int u04 = p0c.u0(i2, k0cVar);
        this.w = fp2.f(f, u0, u02);
        this.e.setTextColor(fp2.f(f, u03, u04));
        ImageView imageView = this.d;
        if (imageView.getColorFilter() != this.J || this.K != u04) {
            imageView.setColorFilter(u04);
            this.J = imageView.getColorFilter();
            this.K = u04;
        }
        imageView.setAlpha(f);
        float f2 = 0.82f * f;
        imageView.setScaleX(f2);
        imageView.setScaleY(f2);
        int u05 = p0c.u0(i, k0cVar);
        int u06 = p0c.u0(i2, k0cVar);
        jp2 jp2Var = this.b;
        if (jp2Var != null && (jp2Var != this.G || u05 != this.H || u06 != this.I)) {
            p0c.z1(jp2Var, u05, false);
            p0c.z1(this.b, u06, true);
            this.G = this.b;
            this.H = u05;
            this.I = u06;
        }
        float f3 = 1.0f - f;
        mf0 mf0Var = this.c;
        mf0Var.setAlpha(f3);
        ml4 ml4Var = this.f;
        if (ml4Var != null && ml4Var.d == 7) {
            jp2 jp2Var2 = this.y;
            if (jp2Var2 != null) {
                if (u05 != this.E || u06 != this.F) {
                    p0c.z1(jp2Var2, u05, false);
                    p0c.z1(this.y, u06, true);
                    this.E = u05;
                    this.F = u06;
                    mf0Var.invalidate();
                }
            } else {
                setData(ml4Var);
            }
        }
        invalidate();
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        if (i == 0) {
            updateColors();
            invalidate();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void o0(float f, int i) {
    }
}
