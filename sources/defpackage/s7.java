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
public final class s7 extends FrameLayout implements qb4, zxb {
    public int E;
    public int F;
    public lp2 G;
    public int H;
    public int I;
    public ColorFilter J;
    public int K;
    public final on0 a;
    public lp2 b;
    public final mf0 c;
    public final ImageView d;
    public final TextView e;
    public ql4 f;
    public final c1 h;
    public final cyb n;
    public boolean r;
    public boolean s;
    public int w;
    public int x;
    public lp2 y;

    public s7(Context context, cyb cybVar) {
        super(context);
        this.a = new on0(0, this, f73.h, 380L, false);
        this.h = new c1(this, (byte) 4);
        this.n = cybVar;
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        addView(mf0Var, l3f.c(32.0f, 32));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageResource(2131231275);
        addView(imageView, l3f.d(24, 24.0f, 16, 8.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 14.0f);
        addView(textView, l3f.d(-2, -2.0f, 16, 38.0f, 0.0f, 12.0f, 0.0f));
        this.x = bm.M(28.0f);
        updateColors();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        int i = this.x;
        canvas.drawRoundRect(0.0f, 0.0f, width, height, i, i, gyb.j0(this.w));
        super.dispatchDraw(canvas);
    }

    public ql4 getFilter() {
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

    public void setData(ql4 ql4Var) {
        this.f = ql4Var;
        this.s = false;
        String str = ql4Var.c;
        if (str == null) {
            str = ki6.M0(ql4Var.b, null);
        }
        this.e.setText(str);
        lp2 J = gyb.J(bm.M(32.0f), ql4Var.a);
        this.b = J;
        int i = gyb.xi;
        cyb cybVar = this.n;
        gyb.z1(J, gyb.u0(i, cybVar), false);
        lp2 lp2Var = this.b;
        int i2 = gyb.Bi;
        gyb.z1(lp2Var, gyb.u0(i2, cybVar), true);
        byte b = ql4Var.d;
        float f = 16.0f;
        mf0 mf0Var = this.c;
        if (b == 4) {
            TLObject tLObject = ql4Var.f;
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                if (ilc.h(ilc.t0).f().id == user.id) {
                    lp2 J2 = gyb.J(bm.M(32.0f), 2131231005);
                    int M = bm.M(16.0f);
                    int M2 = bm.M(16.0f);
                    J2.e = M;
                    J2.f = M2;
                    gyb.z1(J2, gyb.u0(i, cybVar), false);
                    gyb.z1(J2, gyb.u0(i2, cybVar), true);
                    mf0Var.setImageDrawable(J2);
                    return;
                }
                mf0Var.getImageReceiver().q0(bm.M(16.0f));
                mf0Var.getImageReceiver().U(user, this.b, null);
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                this.s = bf2.Y(chat);
                ImageReceiver imageReceiver = mf0Var.getImageReceiver();
                if (this.s) {
                    f = 10.0f;
                }
                int M3 = bm.M(f);
                this.x = M3;
                imageReceiver.q0(M3);
                mf0Var.getImageReceiver().U(chat, this.b, null);
            }
        } else if (b == 7) {
            lp2 J3 = gyb.J(bm.M(32.0f), 2131230998);
            int M4 = bm.M(16.0f);
            int M5 = bm.M(16.0f);
            J3.e = M4;
            J3.f = M5;
            gyb.z1(J3, gyb.u0(i, cybVar), false);
            gyb.z1(J3, gyb.u0(i2, cybVar), true);
            mf0Var.setImageDrawable(J3);
            this.y = J3;
            this.E = gyb.u0(i, cybVar);
            this.F = gyb.u0(i2, cybVar);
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
        on0 on0Var = this.a;
        if (on0Var.f != z) {
            c1 c1Var = this.h;
            bm.r(c1Var);
            on0Var.a(z, true);
            if (z) {
                bm.g3(c1Var, 2000L);
            }
        }
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        if (i == 0) {
            updateColors();
            invalidate();
        }
    }

    @Override
    public final void updateColors() {
        int u0;
        float f = this.a.e;
        boolean z = this.r;
        cyb cybVar = this.n;
        if (z) {
            u0 = gyb.p1(0.075f, gyb.u0(gyb.A6, cybVar));
        } else {
            u0 = gyb.u0(gyb.Li, cybVar);
        }
        int i = gyb.xi;
        int u02 = gyb.u0(i, cybVar);
        int u03 = gyb.u0(gyb.A6, cybVar);
        int i2 = gyb.Bi;
        int u04 = gyb.u0(i2, cybVar);
        this.w = hp2.f(f, u0, u02);
        this.e.setTextColor(hp2.f(f, u03, u04));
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
        int u05 = gyb.u0(i, cybVar);
        int u06 = gyb.u0(i2, cybVar);
        lp2 lp2Var = this.b;
        if (lp2Var != null && (lp2Var != this.G || u05 != this.H || u06 != this.I)) {
            gyb.z1(lp2Var, u05, false);
            gyb.z1(this.b, u06, true);
            this.G = this.b;
            this.H = u05;
            this.I = u06;
        }
        float f3 = 1.0f - f;
        mf0 mf0Var = this.c;
        mf0Var.setAlpha(f3);
        ql4 ql4Var = this.f;
        if (ql4Var != null && ql4Var.d == 7) {
            lp2 lp2Var2 = this.y;
            if (lp2Var2 != null) {
                if (u05 != this.E || u06 != this.F) {
                    gyb.z1(lp2Var2, u05, false);
                    gyb.z1(this.y, u06, true);
                    this.E = u05;
                    this.F = u06;
                    mf0Var.invalidate();
                }
            } else {
                setData(ql4Var);
            }
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void E(float f, int i) {
    }
}
