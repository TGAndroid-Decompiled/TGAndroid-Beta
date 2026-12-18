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
public final class d44 extends FrameLayout {
    public final mi6 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final d09 e;
    public final t7 f;
    public final boolean h;
    public final nw0 n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public float w;
    public ValueAnimator x;
    public final h44 y;

    public d44(h44 h44Var, Context context, boolean z) {
        super(context);
        float f;
        float f2;
        float f3;
        this.y = h44Var;
        this.n = new nw0(this, (byte) 4);
        this.s = false;
        this.w = 0.0f;
        this.h = z;
        if (!z) {
            Pattern pattern = h44.O1;
            float f4 = 8.0f;
            if (!ztc.h(h44Var.a).p()) {
                f3 = 16.0f;
                f2 = 28.0f;
                d09 d09Var = new d09(cm.M(4.0f), h44Var.K0, context, false);
                this.e = d09Var;
                d09Var.b(on6.M0(2131743398, null), new View.OnClickListener(this) {
                    public final d44 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        d44 d44Var = this.b;
                        switch (b) {
                            case 0:
                                h44 h44Var2 = d44Var.y;
                                h44Var2.J1 = SystemClock.elapsedRealtime();
                                h44Var2.C0();
                                return;
                            case 1:
                                h44.y0(d44Var.n, d44Var.r, true, null, null);
                                d44Var.a(true, true);
                                return;
                            case 2:
                                nw0 nw0Var = d44Var.n;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = d44Var.r;
                                b24 b24Var = new b24(d44Var, (byte) 4);
                                Pattern pattern2 = h44.O1;
                                if (nw0Var != null && tL_messages_stickerSet != null && nw0Var.getFragmentView() != null) {
                                    l47.d0(nw0Var.getCurrentAccount()).j2(nw0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, nw0Var, null, true, true, b24Var, true);
                                }
                                d44Var.a(false, true);
                                return;
                            default:
                                d44Var.f.U(null, null);
                                return;
                        }
                    }
                }, false);
                d09Var.setIcon(2131624326);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) d09Var.getIconView().getLayoutParams();
                marginLayoutParams.leftMargin = cm.M(1.0f);
                marginLayoutParams.topMargin = cm.M(1.0f);
                int M = cm.M(20.0f);
                marginLayoutParams.height = M;
                marginLayoutParams.width = M;
                ((ViewGroup.MarginLayoutParams) d09Var.getTextView().getLayoutParams()).leftMargin = cm.M(3.0f);
                d09Var.getChildAt(0).setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
                addView(d09Var, zdf.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
                d09Var.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(cm.M(28.0f), 1073741824));
                f4 = (cm.M(16.0f) + d09Var.getMeasuredWidth()) / cm.p;
            } else {
                f2 = 28.0f;
                f3 = 16.0f;
            }
            float f5 = f4;
            TextView textView = new TextView(context);
            this.c = textView;
            textView.setTypeface(cm.o());
            m7c.X(textView, j6c.Bi, h44Var.K0);
            int i = j6c.xi;
            w2a e = b6c.e(j6c.u0(i, h44Var.K0), 14.0f);
            i7c M2 = m7c.M(i);
            i7c e2 = m7c.e(i);
            f6c f6cVar = h44Var.K0;
            textView.setBackground(e);
            m7c.j(textView, e, M2, e2, f6cVar);
            textView.setText(on6.M0(2131754479, null));
            textView.setPadding(cm.M(18.0f), 0, cm.M(18.0f), 0);
            textView.setGravity(17);
            textView.setOnClickListener(new View.OnClickListener(this) {
                public final d44 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    d44 d44Var = this.b;
                    switch (b) {
                        case 0:
                            h44 h44Var2 = d44Var.y;
                            h44Var2.J1 = SystemClock.elapsedRealtime();
                            h44Var2.C0();
                            return;
                        case 1:
                            h44.y0(d44Var.n, d44Var.r, true, null, null);
                            d44Var.a(true, true);
                            return;
                        case 2:
                            nw0 nw0Var = d44Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = d44Var.r;
                            b24 b24Var = new b24(d44Var, (byte) 4);
                            Pattern pattern2 = h44.O1;
                            if (nw0Var != null && tL_messages_stickerSet != null && nw0Var.getFragmentView() != null) {
                                l47.d0(nw0Var.getCurrentAccount()).j2(nw0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, nw0Var, null, true, true, b24Var, true);
                            }
                            d44Var.a(false, true);
                            return;
                        default:
                            d44Var.f.U(null, null);
                            return;
                    }
                }
            });
            addView(textView, zdf.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(cm.M(f2), 1073741824));
            float max = Math.max(f5, (cm.M(f3) + textView.getMeasuredWidth()) / cm.p);
            TextView textView2 = new TextView(context);
            this.d = textView2;
            textView2.setTypeface(cm.o());
            m7c.X(textView2, i, h44Var.K0);
            w2a V = j6c.V(j6c.u0(i, h44Var.K0) & 268435455, 4, 4);
            i7c g = m7c.g(i, 15);
            f6c f6cVar2 = h44Var.K0;
            textView2.setBackground(V);
            m7c.j(textView2, V, null, g, f6cVar2);
            textView2.setText(on6.M0(2131744379, null));
            textView2.setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
            textView2.setGravity(17);
            textView2.setOnClickListener(new View.OnClickListener(this) {
                public final d44 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    d44 d44Var = this.b;
                    switch (b) {
                        case 0:
                            h44 h44Var2 = d44Var.y;
                            h44Var2.J1 = SystemClock.elapsedRealtime();
                            h44Var2.C0();
                            return;
                        case 1:
                            h44.y0(d44Var.n, d44Var.r, true, null, null);
                            d44Var.a(true, true);
                            return;
                        case 2:
                            nw0 nw0Var = d44Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = d44Var.r;
                            b24 b24Var = new b24(d44Var, (byte) 4);
                            Pattern pattern2 = h44.O1;
                            if (nw0Var != null && tL_messages_stickerSet != null && nw0Var.getFragmentView() != null) {
                                l47.d0(nw0Var.getCurrentAccount()).j2(nw0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, nw0Var, null, true, true, b24Var, true);
                            }
                            d44Var.a(false, true);
                            return;
                        default:
                            d44Var.f.U(null, null);
                            return;
                    }
                }
            });
            textView2.setClickable(false);
            addView(textView2, zdf.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
            textView2.setAlpha(0.0f);
            textView2.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(cm.M(f2), 1073741824));
            f = Math.max(max, (cm.M(f3) + textView2.getMeasuredWidth()) / cm.p);
        } else {
            f = 32.0f;
        }
        float f6 = f;
        Pattern pattern2 = h44.O1;
        mi6 mi6Var = new mi6(context, h44Var.K0);
        this.a = mi6Var;
        mi6Var.setPadding(cm.M(2.0f), 0, cm.M(2.0f), 0);
        mi6Var.setTypeface(cm.o());
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        mi6Var.setEllipsize(truncateAt);
        mi6Var.setSingleLine(true);
        mi6Var.setLines(1);
        m7c.G(mi6Var, j6c.D6, h44Var.K0);
        m7c.X(mi6Var, j6c.d5, h44Var.K0);
        if (z) {
            mi6Var.setTextSize(1, 20.0f);
            addView(mi6Var, zdf.i(-1.0f, -2.0f, 8388659, 12.0f, 11.0f, f6, 0.0f));
            t7 t7Var = new t7(context, null, 0, j6c.u0(j6c.sj, h44Var.K0), false, h44Var.K0);
            this.f = t7Var;
            t7Var.setLongClickEnabled(false);
            t7Var.setSubMenuOpenSide(2);
            t7Var.setIcon(2131231252);
            int i2 = j6c.wj;
            w2a c0 = j6c.c0(j6c.u0(i2, h44Var.K0), 1, -1);
            i7c M3 = m7c.M(i2);
            f6c f6cVar3 = h44Var.K0;
            t7Var.setBackground(c0);
            m7c.j(t7Var, c0, null, M3, f6cVar3);
            addView(t7Var, zdf.d(40, 40.0f, 53, 0.0f, 5.0f, 5.0f - (h44Var.v0 / cm.p), 0.0f));
            t7Var.e(1, 2131232377, on6.M0(2131744370, null));
            t7Var.e(2, 2131232217, on6.M0(2131751721, null));
            t7Var.setOnClickListener(new View.OnClickListener(this) {
                public final d44 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    d44 d44Var = this.b;
                    switch (b) {
                        case 0:
                            h44 h44Var2 = d44Var.y;
                            h44Var2.J1 = SystemClock.elapsedRealtime();
                            h44Var2.C0();
                            return;
                        case 1:
                            h44.y0(d44Var.n, d44Var.r, true, null, null);
                            d44Var.a(true, true);
                            return;
                        case 2:
                            nw0 nw0Var = d44Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = d44Var.r;
                            b24 b24Var = new b24(d44Var, (byte) 4);
                            Pattern pattern22 = h44.O1;
                            if (nw0Var != null && tL_messages_stickerSet != null && nw0Var.getFragmentView() != null) {
                                l47.d0(nw0Var.getCurrentAccount()).j2(nw0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, nw0Var, null, true, true, b24Var, true);
                            }
                            d44Var.a(false, true);
                            return;
                        default:
                            d44Var.f.U(null, null);
                            return;
                    }
                }
            });
            t7Var.setDelegate(new b04(h44Var, (byte) 2));
            t7Var.setContentDescription(on6.M0(2131754834, null));
            return;
        }
        mi6Var.setTextSize(1, 17.0f);
        addView(mi6Var, zdf.i(-1.0f, -2.0f, 8388659, 6.0f, 10.0f, f6, 0.0f));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 13.0f);
        m7c.X(textView3, j6c.k5, h44Var.K0);
        textView3.setEllipsize(truncateAt);
        textView3.setSingleLine(true);
        textView3.setLines(1);
        addView(textView3, zdf.i(-1.0f, -2.0f, 8388659, 8.0f, 31.66f, f6, 0.0f));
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
                    ofFloat.addUpdateListener(new h12(this, (byte) 24));
                    this.x.setInterpolator(i83.h);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(f), 1073741824));
    }
}
