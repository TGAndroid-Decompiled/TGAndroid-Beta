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
public final class a24 extends FrameLayout {
    public final kd6 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final ct8 e;
    public final r7 f;
    public final boolean h;
    public final hw0 n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public float w;
    public ValueAnimator x;
    public final e24 y;

    public a24(e24 e24Var, Context context, boolean z) {
        super(context);
        float f;
        float f2;
        float f3;
        this.y = e24Var;
        this.n = new hw0(this, (byte) 4);
        this.s = false;
        this.w = 0.0f;
        this.h = z;
        if (!z) {
            Pattern pattern = e24.O1;
            float f4 = 8.0f;
            if (!b6f.h(e24Var.a).p()) {
                f3 = 16.0f;
                f2 = 28.0f;
                ct8 ct8Var = new ct8(nm.M(4.0f), e24Var.K0, context, false);
                this.e = ct8Var;
                ct8Var.b(ki6.M0(2131743325, null), new View.OnClickListener(this) {
                    public final a24 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        a24 a24Var = this.b;
                        switch (b) {
                            case 0:
                                e24 e24Var2 = a24Var.y;
                                e24Var2.J1 = SystemClock.elapsedRealtime();
                                e24Var2.D0();
                                return;
                            case 1:
                                e24.A0(a24Var.n, a24Var.r, true, null, null);
                                a24Var.a(true, true);
                                return;
                            case 2:
                                hw0 hw0Var = a24Var.n;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = a24Var.r;
                                wy3 wy3Var = new wy3(a24Var, (byte) 9);
                                Pattern pattern2 = e24.O1;
                                if (hw0Var != null && tL_messages_stickerSet != null && hw0Var.getFragmentView() != null) {
                                    sy6.e0(hw0Var.getCurrentAccount()).k2(hw0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, hw0Var, null, true, true, wy3Var, true);
                                }
                                a24Var.a(false, true);
                                return;
                            default:
                                a24Var.f.U(null, null);
                                return;
                        }
                    }
                }, false);
                ct8Var.setIcon(2131624327);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ct8Var.getIconView().getLayoutParams();
                marginLayoutParams.leftMargin = nm.M(1.0f);
                marginLayoutParams.topMargin = nm.M(1.0f);
                int M = nm.M(20.0f);
                marginLayoutParams.height = M;
                marginLayoutParams.width = M;
                ((ViewGroup.MarginLayoutParams) ct8Var.getTextView().getLayoutParams()).leftMargin = nm.M(3.0f);
                ct8Var.getChildAt(0).setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
                addView(ct8Var, nqh.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
                ct8Var.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(nm.M(28.0f), 1073741824));
                f4 = (nm.M(16.0f) + ct8Var.getMeasuredWidth()) / nm.p;
            } else {
                f2 = 28.0f;
                f3 = 16.0f;
            }
            float f5 = f4;
            TextView textView = new TextView(context);
            this.c = textView;
            textView.setTypeface(nm.o());
            cke.X(textView, aje.Bi, e24Var.K0);
            int i = aje.xi;
            wu9 e = sie.e(aje.u0(i, e24Var.K0), 14.0f);
            yje M2 = cke.M(i);
            yje e2 = cke.e(i);
            wie wieVar = e24Var.K0;
            textView.setBackground(e);
            cke.j(textView, e, M2, e2, wieVar);
            textView.setText(ki6.M0(2131754479, null));
            textView.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
            textView.setGravity(17);
            textView.setOnClickListener(new View.OnClickListener(this) {
                public final a24 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    a24 a24Var = this.b;
                    switch (b) {
                        case 0:
                            e24 e24Var2 = a24Var.y;
                            e24Var2.J1 = SystemClock.elapsedRealtime();
                            e24Var2.D0();
                            return;
                        case 1:
                            e24.A0(a24Var.n, a24Var.r, true, null, null);
                            a24Var.a(true, true);
                            return;
                        case 2:
                            hw0 hw0Var = a24Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = a24Var.r;
                            wy3 wy3Var = new wy3(a24Var, (byte) 9);
                            Pattern pattern2 = e24.O1;
                            if (hw0Var != null && tL_messages_stickerSet != null && hw0Var.getFragmentView() != null) {
                                sy6.e0(hw0Var.getCurrentAccount()).k2(hw0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, hw0Var, null, true, true, wy3Var, true);
                            }
                            a24Var.a(false, true);
                            return;
                        default:
                            a24Var.f.U(null, null);
                            return;
                    }
                }
            });
            addView(textView, nqh.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(nm.M(f2), 1073741824));
            float max = Math.max(f5, (nm.M(f3) + textView.getMeasuredWidth()) / nm.p);
            TextView textView2 = new TextView(context);
            this.d = textView2;
            textView2.setTypeface(nm.o());
            cke.X(textView2, i, e24Var.K0);
            wu9 W = aje.W(aje.u0(i, e24Var.K0) & 268435455, 4, 4);
            yje g = cke.g(i, 15);
            wie wieVar2 = e24Var.K0;
            textView2.setBackground(W);
            cke.j(textView2, W, null, g, wieVar2);
            textView2.setText(ki6.M0(2131744308, null));
            textView2.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
            textView2.setGravity(17);
            textView2.setOnClickListener(new View.OnClickListener(this) {
                public final a24 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    a24 a24Var = this.b;
                    switch (b) {
                        case 0:
                            e24 e24Var2 = a24Var.y;
                            e24Var2.J1 = SystemClock.elapsedRealtime();
                            e24Var2.D0();
                            return;
                        case 1:
                            e24.A0(a24Var.n, a24Var.r, true, null, null);
                            a24Var.a(true, true);
                            return;
                        case 2:
                            hw0 hw0Var = a24Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = a24Var.r;
                            wy3 wy3Var = new wy3(a24Var, (byte) 9);
                            Pattern pattern2 = e24.O1;
                            if (hw0Var != null && tL_messages_stickerSet != null && hw0Var.getFragmentView() != null) {
                                sy6.e0(hw0Var.getCurrentAccount()).k2(hw0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, hw0Var, null, true, true, wy3Var, true);
                            }
                            a24Var.a(false, true);
                            return;
                        default:
                            a24Var.f.U(null, null);
                            return;
                    }
                }
            });
            textView2.setClickable(false);
            addView(textView2, nqh.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
            textView2.setAlpha(0.0f);
            textView2.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(nm.M(f2), 1073741824));
            f = Math.max(max, (nm.M(f3) + textView2.getMeasuredWidth()) / nm.p);
        } else {
            f = 32.0f;
        }
        float f6 = f;
        Pattern pattern2 = e24.O1;
        kd6 kd6Var = new kd6(context, e24Var.K0);
        this.a = kd6Var;
        kd6Var.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        kd6Var.setTypeface(nm.o());
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        kd6Var.setEllipsize(truncateAt);
        kd6Var.setSingleLine(true);
        kd6Var.setLines(1);
        cke.G(kd6Var, aje.D6, e24Var.K0);
        cke.X(kd6Var, aje.d5, e24Var.K0);
        if (z) {
            kd6Var.setTextSize(1, 20.0f);
            addView(kd6Var, nqh.i(-1.0f, -2.0f, 8388659, 12.0f, 11.0f, f6, 0.0f));
            r7 r7Var = new r7(context, null, 0, aje.u0(aje.sj, e24Var.K0), false, e24Var.K0);
            this.f = r7Var;
            r7Var.setLongClickEnabled(false);
            r7Var.setSubMenuOpenSide(2);
            r7Var.setIcon(2131231253);
            int i2 = aje.wj;
            wu9 d0 = aje.d0(aje.u0(i2, e24Var.K0), 1, -1);
            yje M3 = cke.M(i2);
            wie wieVar3 = e24Var.K0;
            r7Var.setBackground(d0);
            cke.j(r7Var, d0, null, M3, wieVar3);
            addView(r7Var, nqh.d(40, 40.0f, 53, 0.0f, 5.0f, 5.0f - (e24Var.v0 / nm.p), 0.0f));
            r7Var.e(1, 2131232378, ki6.M0(2131744299, null));
            r7Var.e(2, 2131232218, ki6.M0(2131751685, null));
            r7Var.setOnClickListener(new View.OnClickListener(this) {
                public final a24 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    a24 a24Var = this.b;
                    switch (b) {
                        case 0:
                            e24 e24Var2 = a24Var.y;
                            e24Var2.J1 = SystemClock.elapsedRealtime();
                            e24Var2.D0();
                            return;
                        case 1:
                            e24.A0(a24Var.n, a24Var.r, true, null, null);
                            a24Var.a(true, true);
                            return;
                        case 2:
                            hw0 hw0Var = a24Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = a24Var.r;
                            wy3 wy3Var = new wy3(a24Var, (byte) 9);
                            Pattern pattern22 = e24.O1;
                            if (hw0Var != null && tL_messages_stickerSet != null && hw0Var.getFragmentView() != null) {
                                sy6.e0(hw0Var.getCurrentAccount()).k2(hw0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, hw0Var, null, true, true, wy3Var, true);
                            }
                            a24Var.a(false, true);
                            return;
                        default:
                            a24Var.f.U(null, null);
                            return;
                    }
                }
            });
            r7Var.setDelegate(new tu3(e24Var, (byte) 5));
            r7Var.setContentDescription(ki6.M0(2131754834, null));
            return;
        }
        kd6Var.setTextSize(1, 17.0f);
        addView(kd6Var, nqh.i(-1.0f, -2.0f, 8388659, 6.0f, 10.0f, f6, 0.0f));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 13.0f);
        cke.X(textView3, aje.k5, e24Var.K0);
        textView3.setEllipsize(truncateAt);
        textView3.setSingleLine(true);
        textView3.setLines(1);
        addView(textView3, nqh.i(-1.0f, -2.0f, 8388659, 8.0f, 31.66f, f6, 0.0f));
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
                    ofFloat.addUpdateListener(new ht1(this, (byte) 25));
                    this.x.setInterpolator(h63.h);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(f), 1073741824));
    }
}
