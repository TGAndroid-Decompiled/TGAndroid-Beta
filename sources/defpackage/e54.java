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
public final class e54 extends FrameLayout {
    public final pj6 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final n19 e;
    public final t7 f;
    public final boolean h;
    public final hx0 n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public float w;
    public ValueAnimator x;
    public final i54 y;

    public e54(i54 i54Var, Context context, boolean z) {
        super(context);
        float f;
        float f2;
        float f3;
        this.y = i54Var;
        this.n = new hx0(this, (byte) 4);
        this.s = false;
        this.w = 0.0f;
        this.h = z;
        if (!z) {
            Pattern pattern = i54.O1;
            float f4 = 8.0f;
            if (!mfe.h(i54Var.a).p()) {
                f3 = 16.0f;
                f2 = 28.0f;
                n19 n19Var = new n19(an.M(4.0f), i54Var.K0, context, false);
                this.e = n19Var;
                n19Var.b(qo6.M0(2131743325, null), new View.OnClickListener(this) {
                    public final e54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        e54 e54Var = this.b;
                        switch (b) {
                            case 0:
                                i54 i54Var2 = e54Var.y;
                                i54Var2.J1 = SystemClock.elapsedRealtime();
                                i54Var2.D0();
                                return;
                            case 1:
                                i54.A0(e54Var.n, e54Var.r, true, null, null);
                                e54Var.a(true, true);
                                return;
                            case 2:
                                hx0 hx0Var = e54Var.n;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = e54Var.r;
                                g24 g24Var = new g24(e54Var, (byte) 7);
                                Pattern pattern2 = i54.O1;
                                if (hx0Var != null && tL_messages_stickerSet != null && hx0Var.getFragmentView() != null) {
                                    q57.e0(hx0Var.getCurrentAccount()).k2(hx0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, hx0Var, null, true, true, g24Var, true);
                                }
                                e54Var.a(false, true);
                                return;
                            default:
                                e54Var.f.U(null, null);
                                return;
                        }
                    }
                }, false);
                n19Var.setIcon(2131624327);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) n19Var.getIconView().getLayoutParams();
                marginLayoutParams.leftMargin = an.M(1.0f);
                marginLayoutParams.topMargin = an.M(1.0f);
                int M = an.M(20.0f);
                marginLayoutParams.height = M;
                marginLayoutParams.width = M;
                ((ViewGroup.MarginLayoutParams) n19Var.getTextView().getLayoutParams()).leftMargin = an.M(3.0f);
                n19Var.getChildAt(0).setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
                addView(n19Var, tzg.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
                n19Var.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(an.M(28.0f), 1073741824));
                f4 = (an.M(16.0f) + n19Var.getMeasuredWidth()) / an.p;
            } else {
                f2 = 28.0f;
                f3 = 16.0f;
            }
            float f5 = f4;
            TextView textView = new TextView(context);
            this.c = textView;
            textView.setTypeface(an.o());
            qsd.X(textView, ord.Bi, i54Var.K0);
            int i = ord.xi;
            e4a e = grd.e(ord.u0(i, i54Var.K0), 14.0f);
            msd M2 = qsd.M(i);
            msd e2 = qsd.e(i);
            krd krdVar = i54Var.K0;
            textView.setBackground(e);
            qsd.j(textView, e, M2, e2, krdVar);
            textView.setText(qo6.M0(2131754479, null));
            textView.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
            textView.setGravity(17);
            textView.setOnClickListener(new View.OnClickListener(this) {
                public final e54 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    e54 e54Var = this.b;
                    switch (b) {
                        case 0:
                            i54 i54Var2 = e54Var.y;
                            i54Var2.J1 = SystemClock.elapsedRealtime();
                            i54Var2.D0();
                            return;
                        case 1:
                            i54.A0(e54Var.n, e54Var.r, true, null, null);
                            e54Var.a(true, true);
                            return;
                        case 2:
                            hx0 hx0Var = e54Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = e54Var.r;
                            g24 g24Var = new g24(e54Var, (byte) 7);
                            Pattern pattern2 = i54.O1;
                            if (hx0Var != null && tL_messages_stickerSet != null && hx0Var.getFragmentView() != null) {
                                q57.e0(hx0Var.getCurrentAccount()).k2(hx0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, hx0Var, null, true, true, g24Var, true);
                            }
                            e54Var.a(false, true);
                            return;
                        default:
                            e54Var.f.U(null, null);
                            return;
                    }
                }
            });
            addView(textView, tzg.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(an.M(f2), 1073741824));
            float max = Math.max(f5, (an.M(f3) + textView.getMeasuredWidth()) / an.p);
            TextView textView2 = new TextView(context);
            this.d = textView2;
            textView2.setTypeface(an.o());
            qsd.X(textView2, i, i54Var.K0);
            e4a W = ord.W(ord.u0(i, i54Var.K0) & 268435455, 4, 4);
            msd g = qsd.g(i, 15);
            krd krdVar2 = i54Var.K0;
            textView2.setBackground(W);
            qsd.j(textView2, W, null, g, krdVar2);
            textView2.setText(qo6.M0(2131744308, null));
            textView2.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
            textView2.setGravity(17);
            textView2.setOnClickListener(new View.OnClickListener(this) {
                public final e54 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    e54 e54Var = this.b;
                    switch (b) {
                        case 0:
                            i54 i54Var2 = e54Var.y;
                            i54Var2.J1 = SystemClock.elapsedRealtime();
                            i54Var2.D0();
                            return;
                        case 1:
                            i54.A0(e54Var.n, e54Var.r, true, null, null);
                            e54Var.a(true, true);
                            return;
                        case 2:
                            hx0 hx0Var = e54Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = e54Var.r;
                            g24 g24Var = new g24(e54Var, (byte) 7);
                            Pattern pattern2 = i54.O1;
                            if (hx0Var != null && tL_messages_stickerSet != null && hx0Var.getFragmentView() != null) {
                                q57.e0(hx0Var.getCurrentAccount()).k2(hx0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, hx0Var, null, true, true, g24Var, true);
                            }
                            e54Var.a(false, true);
                            return;
                        default:
                            e54Var.f.U(null, null);
                            return;
                    }
                }
            });
            textView2.setClickable(false);
            addView(textView2, tzg.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
            textView2.setAlpha(0.0f);
            textView2.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(an.M(f2), 1073741824));
            f = Math.max(max, (an.M(f3) + textView2.getMeasuredWidth()) / an.p);
        } else {
            f = 32.0f;
        }
        float f6 = f;
        Pattern pattern2 = i54.O1;
        pj6 pj6Var = new pj6(context, i54Var.K0);
        this.a = pj6Var;
        pj6Var.setPadding(an.M(2.0f), 0, an.M(2.0f), 0);
        pj6Var.setTypeface(an.o());
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        pj6Var.setEllipsize(truncateAt);
        pj6Var.setSingleLine(true);
        pj6Var.setLines(1);
        qsd.G(pj6Var, ord.D6, i54Var.K0);
        qsd.X(pj6Var, ord.d5, i54Var.K0);
        if (z) {
            pj6Var.setTextSize(1, 20.0f);
            addView(pj6Var, tzg.i(-1.0f, -2.0f, 8388659, 12.0f, 11.0f, f6, 0.0f));
            t7 t7Var = new t7(context, null, 0, ord.u0(ord.sj, i54Var.K0), false, i54Var.K0);
            this.f = t7Var;
            t7Var.setLongClickEnabled(false);
            t7Var.setSubMenuOpenSide(2);
            t7Var.setIcon(2131231253);
            int i2 = ord.wj;
            e4a d0 = ord.d0(ord.u0(i2, i54Var.K0), 1, -1);
            msd M3 = qsd.M(i2);
            krd krdVar3 = i54Var.K0;
            t7Var.setBackground(d0);
            qsd.j(t7Var, d0, null, M3, krdVar3);
            addView(t7Var, tzg.d(40, 40.0f, 53, 0.0f, 5.0f, 5.0f - (i54Var.v0 / an.p), 0.0f));
            t7Var.e(1, 2131232378, qo6.M0(2131744299, null));
            t7Var.e(2, 2131232218, qo6.M0(2131751685, null));
            t7Var.setOnClickListener(new View.OnClickListener(this) {
                public final e54 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    e54 e54Var = this.b;
                    switch (b) {
                        case 0:
                            i54 i54Var2 = e54Var.y;
                            i54Var2.J1 = SystemClock.elapsedRealtime();
                            i54Var2.D0();
                            return;
                        case 1:
                            i54.A0(e54Var.n, e54Var.r, true, null, null);
                            e54Var.a(true, true);
                            return;
                        case 2:
                            hx0 hx0Var = e54Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = e54Var.r;
                            g24 g24Var = new g24(e54Var, (byte) 7);
                            Pattern pattern22 = i54.O1;
                            if (hx0Var != null && tL_messages_stickerSet != null && hx0Var.getFragmentView() != null) {
                                q57.e0(hx0Var.getCurrentAccount()).k2(hx0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, hx0Var, null, true, true, g24Var, true);
                            }
                            e54Var.a(false, true);
                            return;
                        default:
                            e54Var.f.U(null, null);
                            return;
                    }
                }
            });
            t7Var.setDelegate(new ux3(i54Var, (byte) 5));
            t7Var.setContentDescription(qo6.M0(2131754834, null));
            return;
        }
        pj6Var.setTextSize(1, 17.0f);
        addView(pj6Var, tzg.i(-1.0f, -2.0f, 8388659, 6.0f, 10.0f, f6, 0.0f));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 13.0f);
        qsd.X(textView3, ord.k5, i54Var.K0);
        textView3.setEllipsize(truncateAt);
        textView3.setSingleLine(true);
        textView3.setLines(1);
        addView(textView3, tzg.i(-1.0f, -2.0f, 8388659, 8.0f, 31.66f, f6, 0.0f));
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
                    ofFloat.addUpdateListener(new vu1(this, (byte) 25));
                    this.x.setInterpolator(d93.h);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(f), 1073741824));
    }
}
