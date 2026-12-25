package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
public final class i54 extends FrameLayout {
    public final tj6 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final r09 e;
    public final t7 f;
    public final boolean h;
    public final lx0 n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public float w;
    public ValueAnimator x;
    public final m54 y;

    public i54(m54 m54Var, Context context, boolean z) {
        super(context);
        float f;
        float f2;
        float f3;
        this.y = m54Var;
        this.n = new lx0(this, (byte) 4);
        this.s = false;
        this.w = 0.0f;
        this.h = z;
        if (!z) {
            Pattern pattern = m54.O1;
            float f4 = 8.0f;
            if (!yuc.h(m54Var.a).p()) {
                f3 = 16.0f;
                f2 = 28.0f;
                r09 r09Var = new r09(cn.M(4.0f), m54Var.K0, context, false);
                this.e = r09Var;
                r09Var.b(uo6.M0(2131743325, null), new View.OnClickListener(this) {
                    public final i54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        i54 i54Var = this.b;
                        switch (b) {
                            case 0:
                                m54 m54Var2 = i54Var.y;
                                m54Var2.J1 = SystemClock.elapsedRealtime();
                                m54Var2.D0();
                                return;
                            case 1:
                                m54.A0(i54Var.n, i54Var.r, true, null, null);
                                i54Var.a(true, true);
                                return;
                            case 2:
                                lx0 lx0Var = i54Var.n;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = i54Var.r;
                                b24 b24Var = new b24(i54Var, (byte) 9);
                                Pattern pattern2 = m54.O1;
                                if (lx0Var != null && tL_messages_stickerSet != null && lx0Var.getFragmentView() != null) {
                                    i57.e0(lx0Var.getCurrentAccount()).k2(lx0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, lx0Var, null, true, true, b24Var, true);
                                }
                                i54Var.a(false, true);
                                return;
                            default:
                                i54Var.f.U(null, null);
                                return;
                        }
                    }
                }, false);
                r09Var.setIcon(2131624327);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) r09Var.getIconView().getLayoutParams();
                marginLayoutParams.leftMargin = cn.M(1.0f);
                marginLayoutParams.topMargin = cn.M(1.0f);
                int M = cn.M(20.0f);
                marginLayoutParams.height = M;
                marginLayoutParams.width = M;
                ((ViewGroup.MarginLayoutParams) r09Var.getTextView().getLayoutParams()).leftMargin = cn.M(3.0f);
                r09Var.getChildAt(0).setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
                addView(r09Var, eff.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
                r09Var.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(cn.M(28.0f), 1073741824));
                f4 = (cn.M(16.0f) + r09Var.getMeasuredWidth()) / cn.p;
            } else {
                f2 = 28.0f;
                f3 = 16.0f;
            }
            float f5 = f4;
            TextView textView = new TextView(context);
            this.c = textView;
            textView.setTypeface(cn.o());
            f8c.X(textView, d7c.Bi, m54Var.K0);
            int i = d7c.xi;
            k3a e = v6c.e(d7c.u0(i, m54Var.K0), 14.0f);
            b8c M2 = f8c.M(i);
            b8c e2 = f8c.e(i);
            z6c z6cVar = m54Var.K0;
            textView.setBackground(e);
            f8c.j(textView, e, M2, e2, z6cVar);
            textView.setText(uo6.M0(2131754479, null));
            textView.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
            textView.setGravity(17);
            textView.setOnClickListener(new View.OnClickListener(this) {
                public final i54 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    i54 i54Var = this.b;
                    switch (b) {
                        case 0:
                            m54 m54Var2 = i54Var.y;
                            m54Var2.J1 = SystemClock.elapsedRealtime();
                            m54Var2.D0();
                            return;
                        case 1:
                            m54.A0(i54Var.n, i54Var.r, true, null, null);
                            i54Var.a(true, true);
                            return;
                        case 2:
                            lx0 lx0Var = i54Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = i54Var.r;
                            b24 b24Var = new b24(i54Var, (byte) 9);
                            Pattern pattern2 = m54.O1;
                            if (lx0Var != null && tL_messages_stickerSet != null && lx0Var.getFragmentView() != null) {
                                i57.e0(lx0Var.getCurrentAccount()).k2(lx0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, lx0Var, null, true, true, b24Var, true);
                            }
                            i54Var.a(false, true);
                            return;
                        default:
                            i54Var.f.U(null, null);
                            return;
                    }
                }
            });
            addView(textView, eff.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(cn.M(f2), 1073741824));
            float max = Math.max(f5, (cn.M(f3) + textView.getMeasuredWidth()) / cn.p);
            TextView textView2 = new TextView(context);
            this.d = textView2;
            textView2.setTypeface(cn.o());
            f8c.X(textView2, i, m54Var.K0);
            k3a W = d7c.W(d7c.u0(i, m54Var.K0) & 268435455, 4, 4);
            b8c g = f8c.g(i, 15);
            z6c z6cVar2 = m54Var.K0;
            textView2.setBackground(W);
            f8c.j(textView2, W, null, g, z6cVar2);
            textView2.setText(uo6.M0(2131744308, null));
            textView2.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
            textView2.setGravity(17);
            textView2.setOnClickListener(new View.OnClickListener(this) {
                public final i54 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    i54 i54Var = this.b;
                    switch (b) {
                        case 0:
                            m54 m54Var2 = i54Var.y;
                            m54Var2.J1 = SystemClock.elapsedRealtime();
                            m54Var2.D0();
                            return;
                        case 1:
                            m54.A0(i54Var.n, i54Var.r, true, null, null);
                            i54Var.a(true, true);
                            return;
                        case 2:
                            lx0 lx0Var = i54Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = i54Var.r;
                            b24 b24Var = new b24(i54Var, (byte) 9);
                            Pattern pattern2 = m54.O1;
                            if (lx0Var != null && tL_messages_stickerSet != null && lx0Var.getFragmentView() != null) {
                                i57.e0(lx0Var.getCurrentAccount()).k2(lx0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, lx0Var, null, true, true, b24Var, true);
                            }
                            i54Var.a(false, true);
                            return;
                        default:
                            i54Var.f.U(null, null);
                            return;
                    }
                }
            });
            textView2.setClickable(false);
            addView(textView2, eff.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
            textView2.setAlpha(0.0f);
            textView2.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(cn.M(f2), 1073741824));
            f = Math.max(max, (cn.M(f3) + textView2.getMeasuredWidth()) / cn.p);
        } else {
            f = 32.0f;
        }
        float f6 = f;
        Pattern pattern2 = m54.O1;
        tj6 tj6Var = new tj6(context, m54Var.K0);
        this.a = tj6Var;
        tj6Var.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        tj6Var.setTypeface(cn.o());
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        tj6Var.setEllipsize(truncateAt);
        tj6Var.setSingleLine(true);
        tj6Var.setLines(1);
        f8c.G(tj6Var, d7c.D6, m54Var.K0);
        f8c.X(tj6Var, d7c.d5, m54Var.K0);
        if (z) {
            tj6Var.setTextSize(1, 20.0f);
            addView(tj6Var, eff.i(-1.0f, -2.0f, 8388659, 12.0f, 11.0f, f6, 0.0f));
            t7 t7Var = new t7(context, null, 0, d7c.u0(d7c.sj, m54Var.K0), false, m54Var.K0);
            this.f = t7Var;
            t7Var.setLongClickEnabled(false);
            t7Var.setSubMenuOpenSide(2);
            t7Var.setIcon(2131231253);
            int i2 = d7c.wj;
            k3a d0 = d7c.d0(d7c.u0(i2, m54Var.K0), 1, -1);
            b8c M3 = f8c.M(i2);
            z6c z6cVar3 = m54Var.K0;
            t7Var.setBackground(d0);
            f8c.j(t7Var, d0, null, M3, z6cVar3);
            addView(t7Var, eff.d(40, 40.0f, 53, 0.0f, 5.0f, 5.0f - (m54Var.v0 / cn.p), 0.0f));
            t7Var.e(1, 2131232378, uo6.M0(2131744299, null));
            t7Var.e(2, 2131232218, uo6.M0(2131751685, null));
            t7Var.setOnClickListener(new View.OnClickListener(this) {
                public final i54 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    i54 i54Var = this.b;
                    switch (b) {
                        case 0:
                            m54 m54Var2 = i54Var.y;
                            m54Var2.J1 = SystemClock.elapsedRealtime();
                            m54Var2.D0();
                            return;
                        case 1:
                            m54.A0(i54Var.n, i54Var.r, true, null, null);
                            i54Var.a(true, true);
                            return;
                        case 2:
                            lx0 lx0Var = i54Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = i54Var.r;
                            b24 b24Var = new b24(i54Var, (byte) 9);
                            Pattern pattern22 = m54.O1;
                            if (lx0Var != null && tL_messages_stickerSet != null && lx0Var.getFragmentView() != null) {
                                i57.e0(lx0Var.getCurrentAccount()).k2(lx0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, lx0Var, null, true, true, b24Var, true);
                            }
                            i54Var.a(false, true);
                            return;
                        default:
                            i54Var.f.U(null, null);
                            return;
                    }
                }
            });
            t7Var.setDelegate(new yx3(m54Var, (byte) 5));
            t7Var.setContentDescription(uo6.M0(2131754834, null));
            return;
        }
        tj6Var.setTextSize(1, 17.0f);
        addView(tj6Var, eff.i(-1.0f, -2.0f, 8388659, 6.0f, 10.0f, f6, 0.0f));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 13.0f);
        f8c.X(textView3, d7c.k5, m54Var.K0);
        textView3.setEllipsize(truncateAt);
        textView3.setSingleLine(true);
        textView3.setLines(1);
        addView(textView3, eff.i(-1.0f, -2.0f, 8388659, 8.0f, 31.66f, f6, 0.0f));
    }

    public final void a(boolean z, boolean z2) {
        TextView textView;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        if (this.s != z) {
            this.s = z;
            ValueAnimator valueAnimator = this.x;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.x = null;
            }
            TextView textView2 = this.c;
            if (textView2 != null && (textView = this.d) != null) {
                textView2.setClickable(!z);
                textView.setClickable(z);
                float f7 = 0.0f;
                if (z2) {
                    float f8 = this.w;
                    if (z) {
                        f7 = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f8, f7);
                    this.x = ofFloat;
                    ofFloat.addUpdateListener(new av1(this, (byte) 25));
                    this.x.setInterpolator(k93.h);
                    this.x.setDuration(250L);
                    this.x.start();
                    return;
                }
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                this.w = f;
                if (z) {
                    f2 = 0.0f;
                } else {
                    f2 = 1.0f;
                }
                textView2.setScaleX(f2);
                if (z) {
                    f3 = 0.0f;
                } else {
                    f3 = 1.0f;
                }
                textView2.setScaleY(f3);
                if (z) {
                    f4 = 0.0f;
                } else {
                    f4 = 1.0f;
                }
                textView2.setAlpha(f4);
                if (z) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                textView.setScaleX(f5);
                if (z) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                textView.setScaleY(f6);
                if (z) {
                    f7 = 1.0f;
                }
                textView.setAlpha(f7);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        if (this.h) {
            f = 42.0f;
        } else {
            f = 56.0f;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(f), 1073741824));
    }
}
