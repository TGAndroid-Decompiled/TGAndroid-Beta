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
public final class mz3 extends FrameLayout {
    public final n86 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final an8 e;
    public final r7 f;
    public final boolean h;
    public final qv0 n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public float w;
    public ValueAnimator x;
    public final qz3 y;

    public mz3(qz3 qz3Var, Context context, boolean z) {
        super(context);
        float f;
        float f2;
        float f3;
        this.y = qz3Var;
        this.n = new qv0(this, (byte) 4);
        this.s = false;
        this.w = 0.0f;
        this.h = z;
        if (!z) {
            Pattern pattern = qz3.P1;
            float f4 = 8.0f;
            if (!aec.h(qz3Var.a).p()) {
                f3 = 16.0f;
                f2 = 28.0f;
                an8 an8Var = new an8(hm.L(4.0f), qz3Var.J0, context, false);
                this.e = an8Var;
                an8Var.b(nd6.M0(2131743499, null), new View.OnClickListener(this) {
                    public final mz3 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        mz3 mz3Var = this.b;
                        switch (b) {
                            case 0:
                                qz3 qz3Var2 = mz3Var.y;
                                qz3Var2.K1 = SystemClock.elapsedRealtime();
                                qz3Var2.I0();
                                return;
                            case 1:
                                qz3.F0(mz3Var.n, mz3Var.r, true, null, null);
                                mz3Var.a(true, true);
                                return;
                            case 2:
                                qv0 qv0Var = mz3Var.n;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = mz3Var.r;
                                zw3 zw3Var = new zw3(mz3Var, (byte) 5);
                                Pattern pattern2 = qz3.P1;
                                if (qv0Var != null && tL_messages_stickerSet != null && qv0Var.getFragmentView() != null) {
                                    iu6.d0(qv0Var.getCurrentAccount()).j2(qv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, qv0Var, null, true, true, zw3Var, true);
                                }
                                mz3Var.a(false, true);
                                return;
                            default:
                                mz3Var.f.U(null, null);
                                return;
                        }
                    }
                }, false);
                an8Var.setIcon(2131624310);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) an8Var.getIconView().getLayoutParams();
                marginLayoutParams.leftMargin = hm.L(1.0f);
                marginLayoutParams.topMargin = hm.L(1.0f);
                int L = hm.L(20.0f);
                marginLayoutParams.height = L;
                marginLayoutParams.width = L;
                ((ViewGroup.MarginLayoutParams) an8Var.getTextView().getLayoutParams()).leftMargin = hm.L(3.0f);
                an8Var.getChildAt(0).setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
                addView(an8Var, dve.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
                an8Var.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(hm.L(28.0f), 1073741824));
                f4 = (hm.L(16.0f) + an8Var.getMeasuredWidth()) / hm.p;
            } else {
                f2 = 28.0f;
                f3 = 16.0f;
            }
            float f5 = f4;
            TextView textView = new TextView(context);
            this.c = textView;
            textView.setTypeface(hm.o());
            asb.X(textView, brb.Ji, qz3Var.J0);
            int i = brb.Fi;
            hg0 e = sqb.e(brb.v0(i, qz3Var.J0), 14.0f);
            wrb M = asb.M(i);
            wrb e2 = asb.e(i);
            wqb wqbVar = qz3Var.J0;
            textView.setBackground(e);
            asb.j(textView, e, M, e2, wqbVar);
            textView.setText(nd6.M0(2131754479, null));
            textView.setPadding(hm.L(18.0f), 0, hm.L(18.0f), 0);
            textView.setGravity(17);
            textView.setOnClickListener(new View.OnClickListener(this) {
                public final mz3 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    mz3 mz3Var = this.b;
                    switch (b) {
                        case 0:
                            qz3 qz3Var2 = mz3Var.y;
                            qz3Var2.K1 = SystemClock.elapsedRealtime();
                            qz3Var2.I0();
                            return;
                        case 1:
                            qz3.F0(mz3Var.n, mz3Var.r, true, null, null);
                            mz3Var.a(true, true);
                            return;
                        case 2:
                            qv0 qv0Var = mz3Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = mz3Var.r;
                            zw3 zw3Var = new zw3(mz3Var, (byte) 5);
                            Pattern pattern2 = qz3.P1;
                            if (qv0Var != null && tL_messages_stickerSet != null && qv0Var.getFragmentView() != null) {
                                iu6.d0(qv0Var.getCurrentAccount()).j2(qv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, qv0Var, null, true, true, zw3Var, true);
                            }
                            mz3Var.a(false, true);
                            return;
                        default:
                            mz3Var.f.U(null, null);
                            return;
                    }
                }
            });
            addView(textView, dve.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(hm.L(f2), 1073741824));
            float max = Math.max(f5, (hm.L(f3) + textView.getMeasuredWidth()) / hm.p);
            TextView textView2 = new TextView(context);
            this.d = textView2;
            textView2.setTypeface(hm.o());
            asb.X(textView2, i, qz3Var.J0);
            hg0 Y = brb.Y(brb.v0(i, qz3Var.J0) & 268435455, 4, 4);
            wrb g = asb.g(i, 15);
            wqb wqbVar2 = qz3Var.J0;
            textView2.setBackground(Y);
            asb.j(textView2, Y, null, g, wqbVar2);
            textView2.setText(nd6.M0(2131744480, null));
            textView2.setPadding(hm.L(12.0f), 0, hm.L(12.0f), 0);
            textView2.setGravity(17);
            textView2.setOnClickListener(new View.OnClickListener(this) {
                public final mz3 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    mz3 mz3Var = this.b;
                    switch (b) {
                        case 0:
                            qz3 qz3Var2 = mz3Var.y;
                            qz3Var2.K1 = SystemClock.elapsedRealtime();
                            qz3Var2.I0();
                            return;
                        case 1:
                            qz3.F0(mz3Var.n, mz3Var.r, true, null, null);
                            mz3Var.a(true, true);
                            return;
                        case 2:
                            qv0 qv0Var = mz3Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = mz3Var.r;
                            zw3 zw3Var = new zw3(mz3Var, (byte) 5);
                            Pattern pattern2 = qz3.P1;
                            if (qv0Var != null && tL_messages_stickerSet != null && qv0Var.getFragmentView() != null) {
                                iu6.d0(qv0Var.getCurrentAccount()).j2(qv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, qv0Var, null, true, true, zw3Var, true);
                            }
                            mz3Var.a(false, true);
                            return;
                        default:
                            mz3Var.f.U(null, null);
                            return;
                    }
                }
            });
            textView2.setClickable(false);
            addView(textView2, dve.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
            textView2.setAlpha(0.0f);
            textView2.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(hm.L(f2), 1073741824));
            f = Math.max(max, (hm.L(f3) + textView2.getMeasuredWidth()) / hm.p);
        } else {
            f = 32.0f;
        }
        float f6 = f;
        Pattern pattern2 = qz3.P1;
        n86 n86Var = new n86(context, qz3Var.J0);
        this.a = n86Var;
        n86Var.setPadding(hm.L(2.0f), 0, hm.L(2.0f), 0);
        n86Var.setTypeface(hm.o());
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        n86Var.setEllipsize(truncateAt);
        n86Var.setSingleLine(true);
        n86Var.setLines(1);
        asb.G(n86Var, brb.J6, qz3Var.J0);
        asb.X(n86Var, brb.j5, qz3Var.J0);
        if (z) {
            n86Var.setTextSize(1, 20.0f);
            addView(n86Var, dve.i(-1.0f, -2.0f, 8388659, 12.0f, 11.0f, f6, 0.0f));
            r7 r7Var = new r7(context, null, 0, brb.v0(brb.Aj, qz3Var.J0), false, qz3Var.J0);
            this.f = r7Var;
            r7Var.setLongClickEnabled(false);
            r7Var.setSubMenuOpenSide(2);
            r7Var.setIcon(2131231248);
            int i2 = brb.Ej;
            hg0 f0 = brb.f0(brb.v0(i2, qz3Var.J0), 1, -1);
            wrb M2 = asb.M(i2);
            wqb wqbVar3 = qz3Var.J0;
            r7Var.setBackground(f0);
            asb.j(r7Var, f0, null, M2, wqbVar3);
            addView(r7Var, dve.d(40, 40.0f, 53, 0.0f, 5.0f, 5.0f - (qz3Var.u0 / hm.p), 0.0f));
            r7Var.e(1, 2131232369, nd6.M0(2131744471, null));
            r7Var.e(2, 2131232209, nd6.M0(2131751695, null));
            r7Var.setOnClickListener(new View.OnClickListener(this) {
                public final mz3 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    mz3 mz3Var = this.b;
                    switch (b) {
                        case 0:
                            qz3 qz3Var2 = mz3Var.y;
                            qz3Var2.K1 = SystemClock.elapsedRealtime();
                            qz3Var2.I0();
                            return;
                        case 1:
                            qz3.F0(mz3Var.n, mz3Var.r, true, null, null);
                            mz3Var.a(true, true);
                            return;
                        case 2:
                            qv0 qv0Var = mz3Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = mz3Var.r;
                            zw3 zw3Var = new zw3(mz3Var, (byte) 5);
                            Pattern pattern22 = qz3.P1;
                            if (qv0Var != null && tL_messages_stickerSet != null && qv0Var.getFragmentView() != null) {
                                iu6.d0(qv0Var.getCurrentAccount()).j2(qv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, qv0Var, null, true, true, zw3Var, true);
                            }
                            mz3Var.a(false, true);
                            return;
                        default:
                            mz3Var.f.U(null, null);
                            return;
                    }
                }
            });
            r7Var.setDelegate(new ks3(qz3Var, (byte) 5));
            r7Var.setContentDescription(nd6.M0(2131754834, null));
            return;
        }
        n86Var.setTextSize(1, 17.0f);
        addView(n86Var, dve.i(-1.0f, -2.0f, 8388659, 6.0f, 10.0f, f6, 0.0f));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 13.0f);
        asb.X(textView3, brb.q5, qz3Var.J0);
        textView3.setEllipsize(truncateAt);
        textView3.setSingleLine(true);
        textView3.setLines(1);
        addView(textView3, dve.i(-1.0f, -2.0f, 8388659, 8.0f, 31.66f, f6, 0.0f));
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
                    ofFloat.addUpdateListener(new ft1(this, (byte) 22));
                    this.x.setInterpolator(r53.h);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(f), 1073741824));
    }
}
