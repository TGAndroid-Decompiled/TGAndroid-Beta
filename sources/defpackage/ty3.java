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
public final class ty3 extends FrameLayout {
    public final v86 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final zn8 e;
    public final r7 f;
    public final boolean h;
    public final qu0 n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public float w;
    public ValueAnimator x;
    public final xy3 y;

    public ty3(xy3 xy3Var, Context context, boolean z) {
        super(context);
        float f;
        float f2;
        float f3;
        this.y = xy3Var;
        this.n = new qu0(this, (byte) 4);
        this.s = false;
        this.w = 0.0f;
        this.h = z;
        if (!z) {
            Pattern pattern = xy3.P1;
            float f4 = 8.0f;
            if (!wec.h(xy3Var.a).p()) {
                f3 = 16.0f;
                f2 = 28.0f;
                zn8 zn8Var = new zn8(hl.M(4.0f), xy3Var.J0, context, false);
                this.e = zn8Var;
                zn8Var.b(xd6.M0(2131743523, null), new View.OnClickListener(this) {
                    public final ty3 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        ty3 ty3Var = this.b;
                        switch (b) {
                            case 0:
                                xy3 xy3Var2 = ty3Var.y;
                                xy3Var2.K1 = SystemClock.elapsedRealtime();
                                xy3Var2.I0();
                                return;
                            case 1:
                                xy3.F0(ty3Var.n, ty3Var.r, true, null, null);
                                ty3Var.a(true, true);
                                return;
                            case 2:
                                qu0 qu0Var = ty3Var.n;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = ty3Var.r;
                                xw3 xw3Var = new xw3(ty3Var, (byte) 3);
                                Pattern pattern2 = xy3.P1;
                                if (qu0Var != null && tL_messages_stickerSet != null && qu0Var.getFragmentView() != null) {
                                    qu6.d0(qu0Var.getCurrentAccount()).j2(qu0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, qu0Var, null, true, true, xw3Var, true);
                                }
                                ty3Var.a(false, true);
                                return;
                            default:
                                ty3Var.f.U(null, null);
                                return;
                        }
                    }
                }, false);
                zn8Var.setIcon(2131624312);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) zn8Var.getIconView().getLayoutParams();
                marginLayoutParams.leftMargin = hl.M(1.0f);
                marginLayoutParams.topMargin = hl.M(1.0f);
                int M = hl.M(20.0f);
                marginLayoutParams.height = M;
                marginLayoutParams.width = M;
                ((ViewGroup.MarginLayoutParams) zn8Var.getTextView().getLayoutParams()).leftMargin = hl.M(3.0f);
                zn8Var.getChildAt(0).setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
                addView(zn8Var, rwe.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
                zn8Var.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(hl.M(28.0f), 1073741824));
                f4 = (hl.M(16.0f) + zn8Var.getMeasuredWidth()) / hl.p;
            } else {
                f2 = 28.0f;
                f3 = 16.0f;
            }
            float f5 = f4;
            TextView textView = new TextView(context);
            this.c = textView;
            textView.setTypeface(hl.o());
            vsb.X(textView, xrb.Ji, xy3Var.J0);
            int i = xrb.Fi;
            hf0 e = prb.e(xrb.v0(i, xy3Var.J0), 14.0f);
            rsb M2 = vsb.M(i);
            rsb e2 = vsb.e(i);
            trb trbVar = xy3Var.J0;
            textView.setBackground(e);
            vsb.j(textView, e, M2, e2, trbVar);
            textView.setText(xd6.M0(2131754479, null));
            textView.setPadding(hl.M(18.0f), 0, hl.M(18.0f), 0);
            textView.setGravity(17);
            textView.setOnClickListener(new View.OnClickListener(this) {
                public final ty3 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    ty3 ty3Var = this.b;
                    switch (b) {
                        case 0:
                            xy3 xy3Var2 = ty3Var.y;
                            xy3Var2.K1 = SystemClock.elapsedRealtime();
                            xy3Var2.I0();
                            return;
                        case 1:
                            xy3.F0(ty3Var.n, ty3Var.r, true, null, null);
                            ty3Var.a(true, true);
                            return;
                        case 2:
                            qu0 qu0Var = ty3Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = ty3Var.r;
                            xw3 xw3Var = new xw3(ty3Var, (byte) 3);
                            Pattern pattern2 = xy3.P1;
                            if (qu0Var != null && tL_messages_stickerSet != null && qu0Var.getFragmentView() != null) {
                                qu6.d0(qu0Var.getCurrentAccount()).j2(qu0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, qu0Var, null, true, true, xw3Var, true);
                            }
                            ty3Var.a(false, true);
                            return;
                        default:
                            ty3Var.f.U(null, null);
                            return;
                    }
                }
            });
            addView(textView, rwe.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(hl.M(f2), 1073741824));
            float max = Math.max(f5, (hl.M(f3) + textView.getMeasuredWidth()) / hl.p);
            TextView textView2 = new TextView(context);
            this.d = textView2;
            textView2.setTypeface(hl.o());
            vsb.X(textView2, i, xy3Var.J0);
            hf0 Y = xrb.Y(xrb.v0(i, xy3Var.J0) & 268435455, 4, 4);
            rsb g = vsb.g(i, 15);
            trb trbVar2 = xy3Var.J0;
            textView2.setBackground(Y);
            vsb.j(textView2, Y, null, g, trbVar2);
            textView2.setText(xd6.M0(2131744504, null));
            textView2.setPadding(hl.M(12.0f), 0, hl.M(12.0f), 0);
            textView2.setGravity(17);
            textView2.setOnClickListener(new View.OnClickListener(this) {
                public final ty3 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    ty3 ty3Var = this.b;
                    switch (b) {
                        case 0:
                            xy3 xy3Var2 = ty3Var.y;
                            xy3Var2.K1 = SystemClock.elapsedRealtime();
                            xy3Var2.I0();
                            return;
                        case 1:
                            xy3.F0(ty3Var.n, ty3Var.r, true, null, null);
                            ty3Var.a(true, true);
                            return;
                        case 2:
                            qu0 qu0Var = ty3Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = ty3Var.r;
                            xw3 xw3Var = new xw3(ty3Var, (byte) 3);
                            Pattern pattern2 = xy3.P1;
                            if (qu0Var != null && tL_messages_stickerSet != null && qu0Var.getFragmentView() != null) {
                                qu6.d0(qu0Var.getCurrentAccount()).j2(qu0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, qu0Var, null, true, true, xw3Var, true);
                            }
                            ty3Var.a(false, true);
                            return;
                        default:
                            ty3Var.f.U(null, null);
                            return;
                    }
                }
            });
            textView2.setClickable(false);
            addView(textView2, rwe.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
            textView2.setAlpha(0.0f);
            textView2.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(hl.M(f2), 1073741824));
            f = Math.max(max, (hl.M(f3) + textView2.getMeasuredWidth()) / hl.p);
        } else {
            f = 32.0f;
        }
        float f6 = f;
        Pattern pattern2 = xy3.P1;
        v86 v86Var = new v86(context, xy3Var.J0);
        this.a = v86Var;
        v86Var.setPadding(hl.M(2.0f), 0, hl.M(2.0f), 0);
        v86Var.setTypeface(hl.o());
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        v86Var.setEllipsize(truncateAt);
        v86Var.setSingleLine(true);
        v86Var.setLines(1);
        vsb.G(v86Var, xrb.J6, xy3Var.J0);
        vsb.X(v86Var, xrb.j5, xy3Var.J0);
        if (z) {
            v86Var.setTextSize(1, 20.0f);
            addView(v86Var, rwe.i(-1.0f, -2.0f, 8388659, 12.0f, 11.0f, f6, 0.0f));
            r7 r7Var = new r7(context, null, 0, xrb.v0(xrb.Aj, xy3Var.J0), false, xy3Var.J0);
            this.f = r7Var;
            r7Var.setLongClickEnabled(false);
            r7Var.setSubMenuOpenSide(2);
            r7Var.setIcon(2131231250);
            int i2 = xrb.Ej;
            hf0 f0 = xrb.f0(xrb.v0(i2, xy3Var.J0), 1, -1);
            rsb M3 = vsb.M(i2);
            trb trbVar3 = xy3Var.J0;
            r7Var.setBackground(f0);
            vsb.j(r7Var, f0, null, M3, trbVar3);
            addView(r7Var, rwe.d(40, 40.0f, 53, 0.0f, 5.0f, 5.0f - (xy3Var.u0 / hl.p), 0.0f));
            r7Var.e(1, 2131232371, xd6.M0(2131744495, null));
            r7Var.e(2, 2131232211, xd6.M0(2131751719, null));
            r7Var.setOnClickListener(new View.OnClickListener(this) {
                public final ty3 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    ty3 ty3Var = this.b;
                    switch (b) {
                        case 0:
                            xy3 xy3Var2 = ty3Var.y;
                            xy3Var2.K1 = SystemClock.elapsedRealtime();
                            xy3Var2.I0();
                            return;
                        case 1:
                            xy3.F0(ty3Var.n, ty3Var.r, true, null, null);
                            ty3Var.a(true, true);
                            return;
                        case 2:
                            qu0 qu0Var = ty3Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = ty3Var.r;
                            xw3 xw3Var = new xw3(ty3Var, (byte) 3);
                            Pattern pattern22 = xy3.P1;
                            if (qu0Var != null && tL_messages_stickerSet != null && qu0Var.getFragmentView() != null) {
                                qu6.d0(qu0Var.getCurrentAccount()).j2(qu0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, qu0Var, null, true, true, xw3Var, true);
                            }
                            ty3Var.a(false, true);
                            return;
                        default:
                            ty3Var.f.U(null, null);
                            return;
                    }
                }
            });
            r7Var.setDelegate(new yu3(xy3Var, (byte) 2));
            r7Var.setContentDescription(xd6.M0(2131754834, null));
            return;
        }
        v86Var.setTextSize(1, 17.0f);
        addView(v86Var, rwe.i(-1.0f, -2.0f, 8388659, 6.0f, 10.0f, f6, 0.0f));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 13.0f);
        vsb.X(textView3, xrb.q5, xy3Var.J0);
        textView3.setEllipsize(truncateAt);
        textView3.setSingleLine(true);
        textView3.setLines(1);
        addView(textView3, rwe.i(-1.0f, -2.0f, 8388659, 8.0f, 31.66f, f6, 0.0f));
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
                    ofFloat.addUpdateListener(new dz1(this, (byte) 21));
                    this.x.setInterpolator(v43.h);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(f), 1073741824));
    }
}
