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
public final class k04 extends FrameLayout {
    public final ma6 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final tp8 e;
    public final r7 f;
    public final boolean h;
    public final ov0 n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public float w;
    public ValueAnimator x;
    public final o04 y;

    public k04(o04 o04Var, Context context, boolean z) {
        super(context);
        float f;
        float f2;
        float f3;
        this.y = o04Var;
        this.n = new ov0(this, (byte) 4);
        this.s = false;
        this.w = 0.0f;
        this.h = z;
        if (!z) {
            Pattern pattern = o04.L1;
            float f4 = 8.0f;
            if (!xgc.h(o04Var.a).p()) {
                f3 = 16.0f;
                f2 = 28.0f;
                tp8 tp8Var = new tp8(ol.M(4.0f), o04Var.H0, context, false);
                this.e = tp8Var;
                tp8Var.b(of6.M0(2131743517, null), new View.OnClickListener(this) {
                    public final k04 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        k04 k04Var = this.b;
                        switch (b) {
                            case 0:
                                o04 o04Var2 = k04Var.y;
                                o04Var2.G1 = SystemClock.elapsedRealtime();
                                o04Var2.C0();
                                return;
                            case 1:
                                o04.z0(k04Var.n, k04Var.r, true, null, null);
                                k04Var.a(true, true);
                                return;
                            case 2:
                                ov0 ov0Var = k04Var.n;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = k04Var.r;
                                xx3 xx3Var = new xx3(k04Var, (byte) 5);
                                Pattern pattern2 = o04.L1;
                                if (ov0Var != null && tL_messages_stickerSet != null && ov0Var.getFragmentView() != null) {
                                    gw6.d0(ov0Var.getCurrentAccount()).j2(ov0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, ov0Var, null, true, true, xx3Var, true);
                                }
                                k04Var.a(false, true);
                                return;
                            default:
                                k04Var.f.U(null, null);
                                return;
                        }
                    }
                }, false);
                tp8Var.setIcon(2131624312);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tp8Var.getIconView().getLayoutParams();
                marginLayoutParams.leftMargin = ol.M(1.0f);
                marginLayoutParams.topMargin = ol.M(1.0f);
                int M = ol.M(20.0f);
                marginLayoutParams.height = M;
                marginLayoutParams.width = M;
                ((ViewGroup.MarginLayoutParams) tp8Var.getTextView().getLayoutParams()).leftMargin = ol.M(3.0f);
                tp8Var.getChildAt(0).setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
                addView(tp8Var, sye.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
                tp8Var.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(ol.M(28.0f), 1073741824));
                f4 = (ol.M(16.0f) + tp8Var.getMeasuredWidth()) / ol.p;
            } else {
                f2 = 28.0f;
                f3 = 16.0f;
            }
            float f5 = f4;
            TextView textView = new TextView(context);
            this.c = textView;
            textView.setTypeface(ol.o());
            uub.X(textView, wtb.Ji, o04Var.H0);
            int i = wtb.Fi;
            eg0 e = ntb.e(wtb.v0(i, o04Var.H0), 14.0f);
            qub M2 = uub.M(i);
            qub e2 = uub.e(i);
            rtb rtbVar = o04Var.H0;
            textView.setBackground(e);
            uub.j(textView, e, M2, e2, rtbVar);
            textView.setText(of6.M0(2131754479, null));
            textView.setPadding(ol.M(18.0f), 0, ol.M(18.0f), 0);
            textView.setGravity(17);
            textView.setOnClickListener(new View.OnClickListener(this) {
                public final k04 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    k04 k04Var = this.b;
                    switch (b) {
                        case 0:
                            o04 o04Var2 = k04Var.y;
                            o04Var2.G1 = SystemClock.elapsedRealtime();
                            o04Var2.C0();
                            return;
                        case 1:
                            o04.z0(k04Var.n, k04Var.r, true, null, null);
                            k04Var.a(true, true);
                            return;
                        case 2:
                            ov0 ov0Var = k04Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = k04Var.r;
                            xx3 xx3Var = new xx3(k04Var, (byte) 5);
                            Pattern pattern2 = o04.L1;
                            if (ov0Var != null && tL_messages_stickerSet != null && ov0Var.getFragmentView() != null) {
                                gw6.d0(ov0Var.getCurrentAccount()).j2(ov0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, ov0Var, null, true, true, xx3Var, true);
                            }
                            k04Var.a(false, true);
                            return;
                        default:
                            k04Var.f.U(null, null);
                            return;
                    }
                }
            });
            addView(textView, sye.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(ol.M(f2), 1073741824));
            float max = Math.max(f5, (ol.M(f3) + textView.getMeasuredWidth()) / ol.p);
            TextView textView2 = new TextView(context);
            this.d = textView2;
            textView2.setTypeface(ol.o());
            uub.X(textView2, i, o04Var.H0);
            eg0 Y = wtb.Y(wtb.v0(i, o04Var.H0) & 268435455, 4, 4);
            qub g = uub.g(i, 15);
            rtb rtbVar2 = o04Var.H0;
            textView2.setBackground(Y);
            uub.j(textView2, Y, null, g, rtbVar2);
            textView2.setText(of6.M0(2131744498, null));
            textView2.setPadding(ol.M(12.0f), 0, ol.M(12.0f), 0);
            textView2.setGravity(17);
            textView2.setOnClickListener(new View.OnClickListener(this) {
                public final k04 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    k04 k04Var = this.b;
                    switch (b) {
                        case 0:
                            o04 o04Var2 = k04Var.y;
                            o04Var2.G1 = SystemClock.elapsedRealtime();
                            o04Var2.C0();
                            return;
                        case 1:
                            o04.z0(k04Var.n, k04Var.r, true, null, null);
                            k04Var.a(true, true);
                            return;
                        case 2:
                            ov0 ov0Var = k04Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = k04Var.r;
                            xx3 xx3Var = new xx3(k04Var, (byte) 5);
                            Pattern pattern2 = o04.L1;
                            if (ov0Var != null && tL_messages_stickerSet != null && ov0Var.getFragmentView() != null) {
                                gw6.d0(ov0Var.getCurrentAccount()).j2(ov0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, ov0Var, null, true, true, xx3Var, true);
                            }
                            k04Var.a(false, true);
                            return;
                        default:
                            k04Var.f.U(null, null);
                            return;
                    }
                }
            });
            textView2.setClickable(false);
            addView(textView2, sye.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
            textView2.setAlpha(0.0f);
            textView2.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(ol.M(f2), 1073741824));
            f = Math.max(max, (ol.M(f3) + textView2.getMeasuredWidth()) / ol.p);
        } else {
            f = 32.0f;
        }
        float f6 = f;
        Pattern pattern2 = o04.L1;
        ma6 ma6Var = new ma6(context, o04Var.H0);
        this.a = ma6Var;
        ma6Var.setPadding(ol.M(2.0f), 0, ol.M(2.0f), 0);
        ma6Var.setTypeface(ol.o());
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        ma6Var.setEllipsize(truncateAt);
        ma6Var.setSingleLine(true);
        ma6Var.setLines(1);
        uub.G(ma6Var, wtb.J6, o04Var.H0);
        uub.X(ma6Var, wtb.j5, o04Var.H0);
        if (z) {
            ma6Var.setTextSize(1, 20.0f);
            addView(ma6Var, sye.i(-1.0f, -2.0f, 8388659, 12.0f, 11.0f, f6, 0.0f));
            r7 r7Var = new r7(context, null, 0, wtb.v0(wtb.Aj, o04Var.H0), false, o04Var.H0);
            this.f = r7Var;
            r7Var.setLongClickEnabled(false);
            r7Var.setSubMenuOpenSide(2);
            r7Var.setIcon(2131231250);
            int i2 = wtb.Ej;
            eg0 f0 = wtb.f0(wtb.v0(i2, o04Var.H0), 1, -1);
            qub M3 = uub.M(i2);
            rtb rtbVar3 = o04Var.H0;
            r7Var.setBackground(f0);
            uub.j(r7Var, f0, null, M3, rtbVar3);
            addView(r7Var, sye.d(40, 40.0f, 53, 0.0f, 5.0f, 5.0f - (o04Var.s0 / ol.p), 0.0f));
            r7Var.e(1, 2131232371, of6.M0(2131744489, null));
            r7Var.e(2, 2131232211, of6.M0(2131751719, null));
            r7Var.setOnClickListener(new View.OnClickListener(this) {
                public final k04 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    k04 k04Var = this.b;
                    switch (b) {
                        case 0:
                            o04 o04Var2 = k04Var.y;
                            o04Var2.G1 = SystemClock.elapsedRealtime();
                            o04Var2.C0();
                            return;
                        case 1:
                            o04.z0(k04Var.n, k04Var.r, true, null, null);
                            k04Var.a(true, true);
                            return;
                        case 2:
                            ov0 ov0Var = k04Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = k04Var.r;
                            xx3 xx3Var = new xx3(k04Var, (byte) 5);
                            Pattern pattern22 = o04.L1;
                            if (ov0Var != null && tL_messages_stickerSet != null && ov0Var.getFragmentView() != null) {
                                gw6.d0(ov0Var.getCurrentAccount()).j2(ov0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, ov0Var, null, true, true, xx3Var, true);
                            }
                            k04Var.a(false, true);
                            return;
                        default:
                            k04Var.f.U(null, null);
                            return;
                    }
                }
            });
            r7Var.setDelegate(new iw3(o04Var, (byte) 3));
            r7Var.setContentDescription(of6.M0(2131754834, null));
            return;
        }
        ma6Var.setTextSize(1, 17.0f);
        addView(ma6Var, sye.i(-1.0f, -2.0f, 8388659, 6.0f, 10.0f, f6, 0.0f));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 13.0f);
        uub.X(textView3, wtb.q5, o04Var.H0);
        textView3.setEllipsize(truncateAt);
        textView3.setSingleLine(true);
        textView3.setLines(1);
        addView(textView3, sye.i(-1.0f, -2.0f, 8388659, 8.0f, 31.66f, f6, 0.0f));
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
                    ofFloat.addUpdateListener(new gt1(this, (byte) 24));
                    this.x.setInterpolator(j63.h);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(f), 1073741824));
    }
}
