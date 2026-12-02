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
public final class pz3 extends FrameLayout {
    public final t96 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final fp8 e;
    public final r7 f;
    public final boolean h;
    public final cv0 n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public float w;
    public ValueAnimator x;
    public final tz3 y;

    public pz3(tz3 tz3Var, Context context, boolean z) {
        super(context);
        float f;
        float f2;
        float f3;
        this.y = tz3Var;
        this.n = new cv0(this, (byte) 4);
        this.s = false;
        this.w = 0.0f;
        this.h = z;
        if (!z) {
            Pattern pattern = tz3.L1;
            float f4 = 8.0f;
            if (!dgc.h(tz3Var.a).p()) {
                f3 = 16.0f;
                f2 = 28.0f;
                fp8 fp8Var = new fp8(gl.M(4.0f), tz3Var.H0, context, false);
                this.e = fp8Var;
                fp8Var.b(ue6.M0(2131743518, null), new View.OnClickListener(this) {
                    public final pz3 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        pz3 pz3Var = this.b;
                        switch (b) {
                            case 0:
                                tz3 tz3Var2 = pz3Var.y;
                                tz3Var2.G1 = SystemClock.elapsedRealtime();
                                tz3Var2.C0();
                                return;
                            case 1:
                                tz3.z0(pz3Var.n, pz3Var.r, true, null, null);
                                pz3Var.a(true, true);
                                return;
                            case 2:
                                cv0 cv0Var = pz3Var.n;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = pz3Var.r;
                                zw3 zw3Var = new zw3(pz3Var, (byte) 6);
                                Pattern pattern2 = tz3.L1;
                                if (cv0Var != null && tL_messages_stickerSet != null && cv0Var.getFragmentView() != null) {
                                    nv6.d0(cv0Var.getCurrentAccount()).j2(cv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, cv0Var, null, true, true, zw3Var, true);
                                }
                                pz3Var.a(false, true);
                                return;
                            default:
                                pz3Var.f.U(null, null);
                                return;
                        }
                    }
                }, false);
                fp8Var.setIcon(2131624312);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) fp8Var.getIconView().getLayoutParams();
                marginLayoutParams.leftMargin = gl.M(1.0f);
                marginLayoutParams.topMargin = gl.M(1.0f);
                int M = gl.M(20.0f);
                marginLayoutParams.height = M;
                marginLayoutParams.width = M;
                ((ViewGroup.MarginLayoutParams) fp8Var.getTextView().getLayoutParams()).leftMargin = gl.M(3.0f);
                fp8Var.getChildAt(0).setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                addView(fp8Var, vxe.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
                fp8Var.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(gl.M(28.0f), 1073741824));
                f4 = (gl.M(16.0f) + fp8Var.getMeasuredWidth()) / gl.p;
            } else {
                f2 = 28.0f;
                f3 = 16.0f;
            }
            float f5 = f4;
            TextView textView = new TextView(context);
            this.c = textView;
            textView.setTypeface(gl.o());
            cub.X(textView, etb.Ji, tz3Var.H0);
            int i = etb.Fi;
            rf0 e = wsb.e(etb.v0(i, tz3Var.H0), 14.0f);
            ytb M2 = cub.M(i);
            ytb e2 = cub.e(i);
            atb atbVar = tz3Var.H0;
            textView.setBackground(e);
            cub.j(textView, e, M2, e2, atbVar);
            textView.setText(ue6.M0(2131754479, null));
            textView.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
            textView.setGravity(17);
            textView.setOnClickListener(new View.OnClickListener(this) {
                public final pz3 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    pz3 pz3Var = this.b;
                    switch (b) {
                        case 0:
                            tz3 tz3Var2 = pz3Var.y;
                            tz3Var2.G1 = SystemClock.elapsedRealtime();
                            tz3Var2.C0();
                            return;
                        case 1:
                            tz3.z0(pz3Var.n, pz3Var.r, true, null, null);
                            pz3Var.a(true, true);
                            return;
                        case 2:
                            cv0 cv0Var = pz3Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = pz3Var.r;
                            zw3 zw3Var = new zw3(pz3Var, (byte) 6);
                            Pattern pattern2 = tz3.L1;
                            if (cv0Var != null && tL_messages_stickerSet != null && cv0Var.getFragmentView() != null) {
                                nv6.d0(cv0Var.getCurrentAccount()).j2(cv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, cv0Var, null, true, true, zw3Var, true);
                            }
                            pz3Var.a(false, true);
                            return;
                        default:
                            pz3Var.f.U(null, null);
                            return;
                    }
                }
            });
            addView(textView, vxe.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(gl.M(f2), 1073741824));
            float max = Math.max(f5, (gl.M(f3) + textView.getMeasuredWidth()) / gl.p);
            TextView textView2 = new TextView(context);
            this.d = textView2;
            textView2.setTypeface(gl.o());
            cub.X(textView2, i, tz3Var.H0);
            rf0 Y = etb.Y(etb.v0(i, tz3Var.H0) & 268435455, 4, 4);
            ytb g = cub.g(i, 15);
            atb atbVar2 = tz3Var.H0;
            textView2.setBackground(Y);
            cub.j(textView2, Y, null, g, atbVar2);
            textView2.setText(ue6.M0(2131744499, null));
            textView2.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
            textView2.setGravity(17);
            textView2.setOnClickListener(new View.OnClickListener(this) {
                public final pz3 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    pz3 pz3Var = this.b;
                    switch (b) {
                        case 0:
                            tz3 tz3Var2 = pz3Var.y;
                            tz3Var2.G1 = SystemClock.elapsedRealtime();
                            tz3Var2.C0();
                            return;
                        case 1:
                            tz3.z0(pz3Var.n, pz3Var.r, true, null, null);
                            pz3Var.a(true, true);
                            return;
                        case 2:
                            cv0 cv0Var = pz3Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = pz3Var.r;
                            zw3 zw3Var = new zw3(pz3Var, (byte) 6);
                            Pattern pattern2 = tz3.L1;
                            if (cv0Var != null && tL_messages_stickerSet != null && cv0Var.getFragmentView() != null) {
                                nv6.d0(cv0Var.getCurrentAccount()).j2(cv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, cv0Var, null, true, true, zw3Var, true);
                            }
                            pz3Var.a(false, true);
                            return;
                        default:
                            pz3Var.f.U(null, null);
                            return;
                    }
                }
            });
            textView2.setClickable(false);
            addView(textView2, vxe.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
            textView2.setAlpha(0.0f);
            textView2.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(gl.M(f2), 1073741824));
            f = Math.max(max, (gl.M(f3) + textView2.getMeasuredWidth()) / gl.p);
        } else {
            f = 32.0f;
        }
        float f6 = f;
        Pattern pattern2 = tz3.L1;
        t96 t96Var = new t96(context, tz3Var.H0);
        this.a = t96Var;
        t96Var.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        t96Var.setTypeface(gl.o());
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        t96Var.setEllipsize(truncateAt);
        t96Var.setSingleLine(true);
        t96Var.setLines(1);
        cub.G(t96Var, etb.J6, tz3Var.H0);
        cub.X(t96Var, etb.j5, tz3Var.H0);
        if (z) {
            t96Var.setTextSize(1, 20.0f);
            addView(t96Var, vxe.i(-1.0f, -2.0f, 8388659, 12.0f, 11.0f, f6, 0.0f));
            r7 r7Var = new r7(context, null, 0, etb.v0(etb.Aj, tz3Var.H0), false, tz3Var.H0);
            this.f = r7Var;
            r7Var.setLongClickEnabled(false);
            r7Var.setSubMenuOpenSide(2);
            r7Var.setIcon(2131231250);
            int i2 = etb.Ej;
            rf0 f0 = etb.f0(etb.v0(i2, tz3Var.H0), 1, -1);
            ytb M3 = cub.M(i2);
            atb atbVar3 = tz3Var.H0;
            r7Var.setBackground(f0);
            cub.j(r7Var, f0, null, M3, atbVar3);
            addView(r7Var, vxe.d(40, 40.0f, 53, 0.0f, 5.0f, 5.0f - (tz3Var.s0 / gl.p), 0.0f));
            r7Var.e(1, 2131232371, ue6.M0(2131744490, null));
            r7Var.e(2, 2131232211, ue6.M0(2131751719, null));
            r7Var.setOnClickListener(new View.OnClickListener(this) {
                public final pz3 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    pz3 pz3Var = this.b;
                    switch (b) {
                        case 0:
                            tz3 tz3Var2 = pz3Var.y;
                            tz3Var2.G1 = SystemClock.elapsedRealtime();
                            tz3Var2.C0();
                            return;
                        case 1:
                            tz3.z0(pz3Var.n, pz3Var.r, true, null, null);
                            pz3Var.a(true, true);
                            return;
                        case 2:
                            cv0 cv0Var = pz3Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = pz3Var.r;
                            zw3 zw3Var = new zw3(pz3Var, (byte) 6);
                            Pattern pattern22 = tz3.L1;
                            if (cv0Var != null && tL_messages_stickerSet != null && cv0Var.getFragmentView() != null) {
                                nv6.d0(cv0Var.getCurrentAccount()).j2(cv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, cv0Var, null, true, true, zw3Var, true);
                            }
                            pz3Var.a(false, true);
                            return;
                        default:
                            pz3Var.f.U(null, null);
                            return;
                    }
                }
            });
            r7Var.setDelegate(new ov3(tz3Var, (byte) 3));
            r7Var.setContentDescription(ue6.M0(2131754834, null));
            return;
        }
        t96Var.setTextSize(1, 17.0f);
        addView(t96Var, vxe.i(-1.0f, -2.0f, 8388659, 6.0f, 10.0f, f6, 0.0f));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 13.0f);
        cub.X(textView3, etb.q5, tz3Var.H0);
        textView3.setEllipsize(truncateAt);
        textView3.setSingleLine(true);
        textView3.setLines(1);
        addView(textView3, vxe.i(-1.0f, -2.0f, 8388659, 8.0f, 31.66f, f6, 0.0f));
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
                    ofFloat.addUpdateListener(new ts1(this, (byte) 24));
                    this.x.setInterpolator(q53.h);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(f), 1073741824));
    }
}
