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
public final class b24 extends FrameLayout {
    public final od6 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final uu8 e;
    public final r7 f;
    public final boolean h;
    public final hw0 n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public float w;
    public ValueAnimator x;
    public final f24 y;

    public b24(f24 f24Var, Context context, boolean z) {
        super(context);
        float f;
        float f2;
        float f3;
        this.y = f24Var;
        this.n = new hw0(this, (byte) 4);
        this.s = false;
        this.w = 0.0f;
        this.h = z;
        if (!z) {
            Pattern pattern = f24.O1;
            float f4 = 8.0f;
            if (!t9f.h(f24Var.a).p()) {
                f3 = 16.0f;
                f2 = 28.0f;
                uu8 uu8Var = new uu8(nm.M(4.0f), f24Var.K0, context, false);
                this.e = uu8Var;
                uu8Var.b(fj6.M0(2131743291, null), new View.OnClickListener(this) {
                    public final b24 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        b24 b24Var = this.b;
                        switch (b) {
                            case 0:
                                f24 f24Var2 = b24Var.y;
                                f24Var2.J1 = SystemClock.elapsedRealtime();
                                f24Var2.D0();
                                return;
                            case 1:
                                f24.A0(b24Var.n, b24Var.r, true, null, null);
                                b24Var.a(true, true);
                                return;
                            case 2:
                                hw0 hw0Var = b24Var.n;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = b24Var.r;
                                xy3 xy3Var = new xy3(b24Var, (byte) 9);
                                Pattern pattern2 = f24.O1;
                                if (hw0Var != null && tL_messages_stickerSet != null && hw0Var.getFragmentView() != null) {
                                    zz6.e0(hw0Var.getCurrentAccount()).k2(hw0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, hw0Var, null, true, true, xy3Var, true);
                                }
                                b24Var.a(false, true);
                                return;
                            default:
                                b24Var.f.V(null, null);
                                return;
                        }
                    }
                }, false);
                uu8Var.setIcon(2131624327);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) uu8Var.getIconView().getLayoutParams();
                marginLayoutParams.leftMargin = nm.M(1.0f);
                marginLayoutParams.topMargin = nm.M(1.0f);
                int M = nm.M(20.0f);
                marginLayoutParams.height = M;
                marginLayoutParams.width = M;
                ((ViewGroup.MarginLayoutParams) uu8Var.getTextView().getLayoutParams()).leftMargin = nm.M(3.0f);
                uu8Var.getChildAt(0).setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
                addView(uu8Var, euh.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
                uu8Var.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(nm.M(28.0f), 1073741824));
                f4 = (nm.M(16.0f) + uu8Var.getMeasuredWidth()) / nm.p;
            } else {
                f2 = 28.0f;
                f3 = 16.0f;
            }
            float f5 = f4;
            TextView textView = new TextView(context);
            this.c = textView;
            textView.setTypeface(nm.o());
            ane.X(textView, yle.Bi, f24Var.K0);
            int i = yle.xi;
            qw9 e = qle.e(yle.u0(i, f24Var.K0), 14.0f);
            wme M2 = ane.M(i);
            wme e2 = ane.e(i);
            ule uleVar = f24Var.K0;
            textView.setBackground(e);
            ane.j(textView, e, M2, e2, uleVar);
            textView.setText(fj6.M0(2131754479, null));
            textView.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
            textView.setGravity(17);
            textView.setOnClickListener(new View.OnClickListener(this) {
                public final b24 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    b24 b24Var = this.b;
                    switch (b) {
                        case 0:
                            f24 f24Var2 = b24Var.y;
                            f24Var2.J1 = SystemClock.elapsedRealtime();
                            f24Var2.D0();
                            return;
                        case 1:
                            f24.A0(b24Var.n, b24Var.r, true, null, null);
                            b24Var.a(true, true);
                            return;
                        case 2:
                            hw0 hw0Var = b24Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = b24Var.r;
                            xy3 xy3Var = new xy3(b24Var, (byte) 9);
                            Pattern pattern2 = f24.O1;
                            if (hw0Var != null && tL_messages_stickerSet != null && hw0Var.getFragmentView() != null) {
                                zz6.e0(hw0Var.getCurrentAccount()).k2(hw0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, hw0Var, null, true, true, xy3Var, true);
                            }
                            b24Var.a(false, true);
                            return;
                        default:
                            b24Var.f.V(null, null);
                            return;
                    }
                }
            });
            addView(textView, euh.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(nm.M(f2), 1073741824));
            float max = Math.max(f5, (nm.M(f3) + textView.getMeasuredWidth()) / nm.p);
            TextView textView2 = new TextView(context);
            this.d = textView2;
            textView2.setTypeface(nm.o());
            ane.X(textView2, i, f24Var.K0);
            qw9 W = yle.W(yle.u0(i, f24Var.K0) & 268435455, 4, 4);
            wme g = ane.g(i, 15);
            ule uleVar2 = f24Var.K0;
            textView2.setBackground(W);
            ane.j(textView2, W, null, g, uleVar2);
            textView2.setText(fj6.M0(2131744275, null));
            textView2.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
            textView2.setGravity(17);
            textView2.setOnClickListener(new View.OnClickListener(this) {
                public final b24 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    b24 b24Var = this.b;
                    switch (b) {
                        case 0:
                            f24 f24Var2 = b24Var.y;
                            f24Var2.J1 = SystemClock.elapsedRealtime();
                            f24Var2.D0();
                            return;
                        case 1:
                            f24.A0(b24Var.n, b24Var.r, true, null, null);
                            b24Var.a(true, true);
                            return;
                        case 2:
                            hw0 hw0Var = b24Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = b24Var.r;
                            xy3 xy3Var = new xy3(b24Var, (byte) 9);
                            Pattern pattern2 = f24.O1;
                            if (hw0Var != null && tL_messages_stickerSet != null && hw0Var.getFragmentView() != null) {
                                zz6.e0(hw0Var.getCurrentAccount()).k2(hw0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, hw0Var, null, true, true, xy3Var, true);
                            }
                            b24Var.a(false, true);
                            return;
                        default:
                            b24Var.f.V(null, null);
                            return;
                    }
                }
            });
            textView2.setClickable(false);
            addView(textView2, euh.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
            textView2.setAlpha(0.0f);
            textView2.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(nm.M(f2), 1073741824));
            f = Math.max(max, (nm.M(f3) + textView2.getMeasuredWidth()) / nm.p);
        } else {
            f = 32.0f;
        }
        float f6 = f;
        Pattern pattern2 = f24.O1;
        od6 od6Var = new od6(context, f24Var.K0);
        this.a = od6Var;
        od6Var.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        od6Var.setTypeface(nm.o());
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        od6Var.setEllipsize(truncateAt);
        od6Var.setSingleLine(true);
        od6Var.setLines(1);
        ane.G(od6Var, yle.D6, f24Var.K0);
        ane.X(od6Var, yle.d5, f24Var.K0);
        if (z) {
            od6Var.setTextSize(1, 20.0f);
            addView(od6Var, euh.i(-1.0f, -2.0f, 8388659, 12.0f, 11.0f, f6, 0.0f));
            r7 r7Var = new r7(context, null, 0, yle.u0(yle.sj, f24Var.K0), false, f24Var.K0);
            this.f = r7Var;
            r7Var.setLongClickEnabled(false);
            r7Var.setSubMenuOpenSide(2);
            r7Var.setIcon(2131231253);
            int i2 = yle.wj;
            qw9 d0 = yle.d0(yle.u0(i2, f24Var.K0), 1, -1);
            wme M3 = ane.M(i2);
            ule uleVar3 = f24Var.K0;
            r7Var.setBackground(d0);
            ane.j(r7Var, d0, null, M3, uleVar3);
            addView(r7Var, euh.d(40, 40.0f, 53, 0.0f, 5.0f, 5.0f - (f24Var.v0 / nm.p), 0.0f));
            r7Var.e(1, 2131232378, fj6.M0(2131744266, null));
            r7Var.e(2, 2131232218, fj6.M0(2131751685, null));
            r7Var.setOnClickListener(new View.OnClickListener(this) {
                public final b24 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    b24 b24Var = this.b;
                    switch (b) {
                        case 0:
                            f24 f24Var2 = b24Var.y;
                            f24Var2.J1 = SystemClock.elapsedRealtime();
                            f24Var2.D0();
                            return;
                        case 1:
                            f24.A0(b24Var.n, b24Var.r, true, null, null);
                            b24Var.a(true, true);
                            return;
                        case 2:
                            hw0 hw0Var = b24Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = b24Var.r;
                            xy3 xy3Var = new xy3(b24Var, (byte) 9);
                            Pattern pattern22 = f24.O1;
                            if (hw0Var != null && tL_messages_stickerSet != null && hw0Var.getFragmentView() != null) {
                                zz6.e0(hw0Var.getCurrentAccount()).k2(hw0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, hw0Var, null, true, true, xy3Var, true);
                            }
                            b24Var.a(false, true);
                            return;
                        default:
                            b24Var.f.V(null, null);
                            return;
                    }
                }
            });
            r7Var.setDelegate(new uu3(f24Var, (byte) 5));
            r7Var.setContentDescription(fj6.M0(2131754834, null));
            return;
        }
        od6Var.setTextSize(1, 17.0f);
        addView(od6Var, euh.i(-1.0f, -2.0f, 8388659, 6.0f, 10.0f, f6, 0.0f));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 13.0f);
        ane.X(textView3, yle.k5, f24Var.K0);
        textView3.setEllipsize(truncateAt);
        textView3.setSingleLine(true);
        textView3.setLines(1);
        addView(textView3, euh.i(-1.0f, -2.0f, 8388659, 8.0f, 31.66f, f6, 0.0f));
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
                    ofFloat.addUpdateListener(new jt1(this, (byte) 25));
                    this.x.setInterpolator(i63.h);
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
