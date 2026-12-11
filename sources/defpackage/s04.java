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
public final class s04 extends FrameLayout {
    public final hc6 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final fs8 e;
    public final t7 f;
    public final boolean h;
    public final zv0 n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public float w;
    public ValueAnimator x;
    public final w04 y;

    public s04(w04 w04Var, Context context, boolean z) {
        super(context);
        float f;
        float f2;
        float f3;
        this.y = w04Var;
        this.n = new zv0(this, (byte) 4);
        this.s = false;
        this.w = 0.0f;
        this.h = z;
        if (!z) {
            Pattern pattern = w04.L1;
            float f4 = 8.0f;
            if (!djc.h(w04Var.a).p()) {
                f3 = 16.0f;
                f2 = 28.0f;
                fs8 fs8Var = new fs8(am.M(4.0f), w04Var.H0, context, false);
                this.e = fs8Var;
                fs8Var.b(jh6.M0(2131743450, null), new View.OnClickListener(this) {
                    public final s04 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        s04 s04Var = this.b;
                        switch (b) {
                            case 0:
                                w04 w04Var2 = s04Var.y;
                                w04Var2.G1 = SystemClock.elapsedRealtime();
                                w04Var2.C0();
                                return;
                            case 1:
                                w04.z0(s04Var.n, s04Var.r, true, null, null);
                                s04Var.a(true, true);
                                return;
                            case 2:
                                zv0 zv0Var = s04Var.n;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = s04Var.r;
                                fy3 fy3Var = new fy3(s04Var, (byte) 5);
                                Pattern pattern2 = w04.L1;
                                if (zv0Var != null && tL_messages_stickerSet != null && zv0Var.getFragmentView() != null) {
                                    rx6.d0(zv0Var.getCurrentAccount()).j2(zv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, zv0Var, null, true, true, fy3Var, true);
                                }
                                s04Var.a(false, true);
                                return;
                            default:
                                s04Var.f.U(null, null);
                                return;
                        }
                    }
                }, false);
                fs8Var.setIcon(2131624313);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) fs8Var.getIconView().getLayoutParams();
                marginLayoutParams.leftMargin = am.M(1.0f);
                marginLayoutParams.topMargin = am.M(1.0f);
                int M = am.M(20.0f);
                marginLayoutParams.height = M;
                marginLayoutParams.width = M;
                ((ViewGroup.MarginLayoutParams) fs8Var.getTextView().getLayoutParams()).leftMargin = am.M(3.0f);
                fs8Var.getChildAt(0).setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
                addView(fs8Var, b1f.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
                fs8Var.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(am.M(28.0f), 1073741824));
                f4 = (am.M(16.0f) + fs8Var.getMeasuredWidth()) / am.p;
            } else {
                f2 = 28.0f;
                f3 = 16.0f;
            }
            float f5 = f4;
            TextView textView = new TextView(context);
            this.c = textView;
            textView.setTypeface(am.o());
            hxb.X(textView, jwb.Hi, w04Var.H0);
            int i = jwb.Di;
            pg0 e = awb.e(jwb.w0(i, w04Var.H0), 14.0f);
            dxb M2 = hxb.M(i);
            dxb e2 = hxb.e(i);
            ewb ewbVar = w04Var.H0;
            textView.setBackground(e);
            hxb.j(textView, e, M2, e2, ewbVar);
            textView.setText(jh6.M0(2131754479, null));
            textView.setPadding(am.M(18.0f), 0, am.M(18.0f), 0);
            textView.setGravity(17);
            textView.setOnClickListener(new View.OnClickListener(this) {
                public final s04 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    s04 s04Var = this.b;
                    switch (b) {
                        case 0:
                            w04 w04Var2 = s04Var.y;
                            w04Var2.G1 = SystemClock.elapsedRealtime();
                            w04Var2.C0();
                            return;
                        case 1:
                            w04.z0(s04Var.n, s04Var.r, true, null, null);
                            s04Var.a(true, true);
                            return;
                        case 2:
                            zv0 zv0Var = s04Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = s04Var.r;
                            fy3 fy3Var = new fy3(s04Var, (byte) 5);
                            Pattern pattern2 = w04.L1;
                            if (zv0Var != null && tL_messages_stickerSet != null && zv0Var.getFragmentView() != null) {
                                rx6.d0(zv0Var.getCurrentAccount()).j2(zv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, zv0Var, null, true, true, fy3Var, true);
                            }
                            s04Var.a(false, true);
                            return;
                        default:
                            s04Var.f.U(null, null);
                            return;
                    }
                }
            });
            addView(textView, b1f.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(am.M(f2), 1073741824));
            float max = Math.max(f5, (am.M(f3) + textView.getMeasuredWidth()) / am.p);
            TextView textView2 = new TextView(context);
            this.d = textView2;
            textView2.setTypeface(am.o());
            hxb.X(textView2, i, w04Var.H0);
            pg0 Y = jwb.Y(jwb.w0(i, w04Var.H0) & 268435455, 4, 4);
            dxb g = hxb.g(i, 15);
            ewb ewbVar2 = w04Var.H0;
            textView2.setBackground(Y);
            hxb.j(textView2, Y, null, g, ewbVar2);
            textView2.setText(jh6.M0(2131744431, null));
            textView2.setPadding(am.M(12.0f), 0, am.M(12.0f), 0);
            textView2.setGravity(17);
            textView2.setOnClickListener(new View.OnClickListener(this) {
                public final s04 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    s04 s04Var = this.b;
                    switch (b) {
                        case 0:
                            w04 w04Var2 = s04Var.y;
                            w04Var2.G1 = SystemClock.elapsedRealtime();
                            w04Var2.C0();
                            return;
                        case 1:
                            w04.z0(s04Var.n, s04Var.r, true, null, null);
                            s04Var.a(true, true);
                            return;
                        case 2:
                            zv0 zv0Var = s04Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = s04Var.r;
                            fy3 fy3Var = new fy3(s04Var, (byte) 5);
                            Pattern pattern2 = w04.L1;
                            if (zv0Var != null && tL_messages_stickerSet != null && zv0Var.getFragmentView() != null) {
                                rx6.d0(zv0Var.getCurrentAccount()).j2(zv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, zv0Var, null, true, true, fy3Var, true);
                            }
                            s04Var.a(false, true);
                            return;
                        default:
                            s04Var.f.U(null, null);
                            return;
                    }
                }
            });
            textView2.setClickable(false);
            addView(textView2, b1f.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
            textView2.setAlpha(0.0f);
            textView2.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(am.M(f2), 1073741824));
            f = Math.max(max, (am.M(f3) + textView2.getMeasuredWidth()) / am.p);
        } else {
            f = 32.0f;
        }
        float f6 = f;
        Pattern pattern2 = w04.L1;
        hc6 hc6Var = new hc6(context, w04Var.H0);
        this.a = hc6Var;
        hc6Var.setPadding(am.M(2.0f), 0, am.M(2.0f), 0);
        hc6Var.setTypeface(am.o());
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        hc6Var.setEllipsize(truncateAt);
        hc6Var.setSingleLine(true);
        hc6Var.setLines(1);
        hxb.G(hc6Var, jwb.J6, w04Var.H0);
        hxb.X(hc6Var, jwb.j5, w04Var.H0);
        if (z) {
            hc6Var.setTextSize(1, 20.0f);
            addView(hc6Var, b1f.i(-1.0f, -2.0f, 8388659, 12.0f, 11.0f, f6, 0.0f));
            t7 t7Var = new t7(context, null, 0, jwb.w0(jwb.yj, w04Var.H0), false, w04Var.H0);
            this.f = t7Var;
            t7Var.setLongClickEnabled(false);
            t7Var.setSubMenuOpenSide(2);
            t7Var.setIcon(2131231250);
            int i2 = jwb.Cj;
            pg0 f0 = jwb.f0(jwb.w0(i2, w04Var.H0), 1, -1);
            dxb M3 = hxb.M(i2);
            ewb ewbVar3 = w04Var.H0;
            t7Var.setBackground(f0);
            hxb.j(t7Var, f0, null, M3, ewbVar3);
            addView(t7Var, b1f.d(40, 40.0f, 53, 0.0f, 5.0f, 5.0f - (w04Var.s0 / am.p), 0.0f));
            t7Var.e(1, 2131232373, jh6.M0(2131744422, null));
            t7Var.e(2, 2131232213, jh6.M0(2131751721, null));
            t7Var.setOnClickListener(new View.OnClickListener(this) {
                public final s04 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    s04 s04Var = this.b;
                    switch (b) {
                        case 0:
                            w04 w04Var2 = s04Var.y;
                            w04Var2.G1 = SystemClock.elapsedRealtime();
                            w04Var2.C0();
                            return;
                        case 1:
                            w04.z0(s04Var.n, s04Var.r, true, null, null);
                            s04Var.a(true, true);
                            return;
                        case 2:
                            zv0 zv0Var = s04Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = s04Var.r;
                            fy3 fy3Var = new fy3(s04Var, (byte) 5);
                            Pattern pattern22 = w04.L1;
                            if (zv0Var != null && tL_messages_stickerSet != null && zv0Var.getFragmentView() != null) {
                                rx6.d0(zv0Var.getCurrentAccount()).j2(zv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, zv0Var, null, true, true, fy3Var, true);
                            }
                            s04Var.a(false, true);
                            return;
                        default:
                            s04Var.f.U(null, null);
                            return;
                    }
                }
            });
            t7Var.setDelegate(new lw3(w04Var, (byte) 4));
            t7Var.setContentDescription(jh6.M0(2131754834, null));
            return;
        }
        hc6Var.setTextSize(1, 17.0f);
        addView(hc6Var, b1f.i(-1.0f, -2.0f, 8388659, 6.0f, 10.0f, f6, 0.0f));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 13.0f);
        hxb.X(textView3, jwb.q5, w04Var.H0);
        textView3.setEllipsize(truncateAt);
        textView3.setSingleLine(true);
        textView3.setLines(1);
        addView(textView3, b1f.i(-1.0f, -2.0f, 8388659, 8.0f, 31.66f, f6, 0.0f));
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
                    ofFloat.addUpdateListener(new h02(this, (byte) 23));
                    this.x.setInterpolator(r63.h);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(f), 1073741824));
    }
}
