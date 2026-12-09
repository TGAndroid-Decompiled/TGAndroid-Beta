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
public final class u04 extends FrameLayout {
    public final ic6 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final ps8 e;
    public final t7 f;
    public final boolean h;
    public final zv0 n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public float w;
    public ValueAnimator x;
    public final y04 y;

    public u04(y04 y04Var, Context context, boolean z) {
        super(context);
        float f;
        float f2;
        float f3;
        this.y = y04Var;
        this.n = new zv0(this, (byte) 4);
        this.s = false;
        this.w = 0.0f;
        this.h = z;
        if (!z) {
            Pattern pattern = y04.L1;
            float f4 = 8.0f;
            if (!njc.h(y04Var.a).p()) {
                f3 = 16.0f;
                f2 = 28.0f;
                ps8 ps8Var = new ps8(bm.M(4.0f), y04Var.H0, context, false);
                this.e = ps8Var;
                ps8Var.b(kh6.M0(2131743464, null), new View.OnClickListener(this) {
                    public final u04 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        u04 u04Var = this.b;
                        switch (b) {
                            case 0:
                                y04 y04Var2 = u04Var.y;
                                y04Var2.G1 = SystemClock.elapsedRealtime();
                                y04Var2.C0();
                                return;
                            case 1:
                                y04.z0(u04Var.n, u04Var.r, true, null, null);
                                u04Var.a(true, true);
                                return;
                            case 2:
                                zv0 zv0Var = u04Var.n;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = u04Var.r;
                                ux3 ux3Var = new ux3(u04Var, (byte) 7);
                                Pattern pattern2 = y04.L1;
                                if (zv0Var != null && tL_messages_stickerSet != null && zv0Var.getFragmentView() != null) {
                                    dy6.d0(zv0Var.getCurrentAccount()).j2(zv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, zv0Var, null, true, true, ux3Var, true);
                                }
                                u04Var.a(false, true);
                                return;
                            default:
                                u04Var.f.U(null, null);
                                return;
                        }
                    }
                }, false);
                ps8Var.setIcon(2131624313);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ps8Var.getIconView().getLayoutParams();
                marginLayoutParams.leftMargin = bm.M(1.0f);
                marginLayoutParams.topMargin = bm.M(1.0f);
                int M = bm.M(20.0f);
                marginLayoutParams.height = M;
                marginLayoutParams.width = M;
                ((ViewGroup.MarginLayoutParams) ps8Var.getTextView().getLayoutParams()).leftMargin = bm.M(3.0f);
                ps8Var.getChildAt(0).setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                addView(ps8Var, k1f.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
                ps8Var.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(bm.M(28.0f), 1073741824));
                f4 = (bm.M(16.0f) + ps8Var.getMeasuredWidth()) / bm.p;
            } else {
                f2 = 28.0f;
                f3 = 16.0f;
            }
            float f5 = f4;
            TextView textView = new TextView(context);
            this.c = textView;
            textView.setTypeface(bm.o());
            lxb.X(textView, nwb.Hi, y04Var.H0);
            int i = nwb.Di;
            pg0 e = ewb.e(nwb.w0(i, y04Var.H0), 14.0f);
            hxb M2 = lxb.M(i);
            hxb e2 = lxb.e(i);
            iwb iwbVar = y04Var.H0;
            textView.setBackground(e);
            lxb.j(textView, e, M2, e2, iwbVar);
            textView.setText(kh6.M0(2131754479, null));
            textView.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
            textView.setGravity(17);
            textView.setOnClickListener(new View.OnClickListener(this) {
                public final u04 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    u04 u04Var = this.b;
                    switch (b) {
                        case 0:
                            y04 y04Var2 = u04Var.y;
                            y04Var2.G1 = SystemClock.elapsedRealtime();
                            y04Var2.C0();
                            return;
                        case 1:
                            y04.z0(u04Var.n, u04Var.r, true, null, null);
                            u04Var.a(true, true);
                            return;
                        case 2:
                            zv0 zv0Var = u04Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = u04Var.r;
                            ux3 ux3Var = new ux3(u04Var, (byte) 7);
                            Pattern pattern2 = y04.L1;
                            if (zv0Var != null && tL_messages_stickerSet != null && zv0Var.getFragmentView() != null) {
                                dy6.d0(zv0Var.getCurrentAccount()).j2(zv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, zv0Var, null, true, true, ux3Var, true);
                            }
                            u04Var.a(false, true);
                            return;
                        default:
                            u04Var.f.U(null, null);
                            return;
                    }
                }
            });
            addView(textView, k1f.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(bm.M(f2), 1073741824));
            float max = Math.max(f5, (bm.M(f3) + textView.getMeasuredWidth()) / bm.p);
            TextView textView2 = new TextView(context);
            this.d = textView2;
            textView2.setTypeface(bm.o());
            lxb.X(textView2, i, y04Var.H0);
            pg0 Y = nwb.Y(nwb.w0(i, y04Var.H0) & 268435455, 4, 4);
            hxb g = lxb.g(i, 15);
            iwb iwbVar2 = y04Var.H0;
            textView2.setBackground(Y);
            lxb.j(textView2, Y, null, g, iwbVar2);
            textView2.setText(kh6.M0(2131744445, null));
            textView2.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
            textView2.setGravity(17);
            textView2.setOnClickListener(new View.OnClickListener(this) {
                public final u04 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    u04 u04Var = this.b;
                    switch (b) {
                        case 0:
                            y04 y04Var2 = u04Var.y;
                            y04Var2.G1 = SystemClock.elapsedRealtime();
                            y04Var2.C0();
                            return;
                        case 1:
                            y04.z0(u04Var.n, u04Var.r, true, null, null);
                            u04Var.a(true, true);
                            return;
                        case 2:
                            zv0 zv0Var = u04Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = u04Var.r;
                            ux3 ux3Var = new ux3(u04Var, (byte) 7);
                            Pattern pattern2 = y04.L1;
                            if (zv0Var != null && tL_messages_stickerSet != null && zv0Var.getFragmentView() != null) {
                                dy6.d0(zv0Var.getCurrentAccount()).j2(zv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, zv0Var, null, true, true, ux3Var, true);
                            }
                            u04Var.a(false, true);
                            return;
                        default:
                            u04Var.f.U(null, null);
                            return;
                    }
                }
            });
            textView2.setClickable(false);
            addView(textView2, k1f.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
            textView2.setAlpha(0.0f);
            textView2.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(bm.M(f2), 1073741824));
            f = Math.max(max, (bm.M(f3) + textView2.getMeasuredWidth()) / bm.p);
        } else {
            f = 32.0f;
        }
        float f6 = f;
        Pattern pattern2 = y04.L1;
        ic6 ic6Var = new ic6(context, y04Var.H0);
        this.a = ic6Var;
        ic6Var.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        ic6Var.setTypeface(bm.o());
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        ic6Var.setEllipsize(truncateAt);
        ic6Var.setSingleLine(true);
        ic6Var.setLines(1);
        lxb.G(ic6Var, nwb.J6, y04Var.H0);
        lxb.X(ic6Var, nwb.j5, y04Var.H0);
        if (z) {
            ic6Var.setTextSize(1, 20.0f);
            addView(ic6Var, k1f.i(-1.0f, -2.0f, 8388659, 12.0f, 11.0f, f6, 0.0f));
            t7 t7Var = new t7(context, null, 0, nwb.w0(nwb.yj, y04Var.H0), false, y04Var.H0);
            this.f = t7Var;
            t7Var.setLongClickEnabled(false);
            t7Var.setSubMenuOpenSide(2);
            t7Var.setIcon(2131231250);
            int i2 = nwb.Cj;
            pg0 f0 = nwb.f0(nwb.w0(i2, y04Var.H0), 1, -1);
            hxb M3 = lxb.M(i2);
            iwb iwbVar3 = y04Var.H0;
            t7Var.setBackground(f0);
            lxb.j(t7Var, f0, null, M3, iwbVar3);
            addView(t7Var, k1f.d(40, 40.0f, 53, 0.0f, 5.0f, 5.0f - (y04Var.s0 / bm.p), 0.0f));
            t7Var.e(1, 2131232373, kh6.M0(2131744436, null));
            t7Var.e(2, 2131232213, kh6.M0(2131751720, null));
            t7Var.setOnClickListener(new View.OnClickListener(this) {
                public final u04 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    u04 u04Var = this.b;
                    switch (b) {
                        case 0:
                            y04 y04Var2 = u04Var.y;
                            y04Var2.G1 = SystemClock.elapsedRealtime();
                            y04Var2.C0();
                            return;
                        case 1:
                            y04.z0(u04Var.n, u04Var.r, true, null, null);
                            u04Var.a(true, true);
                            return;
                        case 2:
                            zv0 zv0Var = u04Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = u04Var.r;
                            ux3 ux3Var = new ux3(u04Var, (byte) 7);
                            Pattern pattern22 = y04.L1;
                            if (zv0Var != null && tL_messages_stickerSet != null && zv0Var.getFragmentView() != null) {
                                dy6.d0(zv0Var.getCurrentAccount()).j2(zv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, zv0Var, null, true, true, ux3Var, true);
                            }
                            u04Var.a(false, true);
                            return;
                        default:
                            u04Var.f.U(null, null);
                            return;
                    }
                }
            });
            t7Var.setDelegate(new nw3(y04Var, (byte) 4));
            t7Var.setContentDescription(kh6.M0(2131754834, null));
            return;
        }
        ic6Var.setTextSize(1, 17.0f);
        addView(ic6Var, k1f.i(-1.0f, -2.0f, 8388659, 6.0f, 10.0f, f6, 0.0f));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 13.0f);
        lxb.X(textView3, nwb.q5, y04Var.H0);
        textView3.setEllipsize(truncateAt);
        textView3.setSingleLine(true);
        textView3.setLines(1);
        addView(textView3, k1f.i(-1.0f, -2.0f, 8388659, 8.0f, 31.66f, f6, 0.0f));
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
                    ofFloat.addUpdateListener(new eq1(this, (byte) 25));
                    this.x.setInterpolator(t63.h);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(f), 1073741824));
    }
}
