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
public final class i14 extends FrameLayout {
    public final id6 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final lt8 e;
    public final t7 f;
    public final boolean h;
    public final zv0 n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public float w;
    public ValueAnimator x;
    public final m14 y;

    public i14(m14 m14Var, Context context, boolean z) {
        super(context);
        float f;
        float f2;
        float f3;
        this.y = m14Var;
        this.n = new zv0(this, (byte) 4);
        this.s = false;
        this.w = 0.0f;
        this.h = z;
        if (!z) {
            Pattern pattern = m14.L1;
            float f4 = 8.0f;
            if (!ilc.h(m14Var.a).p()) {
                f3 = 16.0f;
                f2 = 28.0f;
                lt8 lt8Var = new lt8(bm.M(4.0f), m14Var.H0, context, false);
                this.e = lt8Var;
                lt8Var.b(ki6.M0(2131743434, null), new View.OnClickListener(this) {
                    public final i14 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        i14 i14Var = this.b;
                        switch (b) {
                            case 0:
                                m14 m14Var2 = i14Var.y;
                                m14Var2.G1 = SystemClock.elapsedRealtime();
                                m14Var2.C0();
                                return;
                            case 1:
                                m14.z0(i14Var.n, i14Var.r, true, null, null);
                                i14Var.a(true, true);
                                return;
                            case 2:
                                zv0 zv0Var = i14Var.n;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = i14Var.r;
                                wy3 wy3Var = new wy3(i14Var, (byte) 5);
                                Pattern pattern2 = m14.L1;
                                if (zv0Var != null && tL_messages_stickerSet != null && zv0Var.getFragmentView() != null) {
                                    sy6.d0(zv0Var.getCurrentAccount()).j2(zv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, zv0Var, null, true, true, wy3Var, true);
                                }
                                i14Var.a(false, true);
                                return;
                            default:
                                i14Var.f.U(null, null);
                                return;
                        }
                    }
                }, false);
                lt8Var.setIcon(2131624313);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) lt8Var.getIconView().getLayoutParams();
                marginLayoutParams.leftMargin = bm.M(1.0f);
                marginLayoutParams.topMargin = bm.M(1.0f);
                int M = bm.M(20.0f);
                marginLayoutParams.height = M;
                marginLayoutParams.width = M;
                ((ViewGroup.MarginLayoutParams) lt8Var.getTextView().getLayoutParams()).leftMargin = bm.M(3.0f);
                lt8Var.getChildAt(0).setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                addView(lt8Var, l3f.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
                lt8Var.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(bm.M(28.0f), 1073741824));
                f4 = (bm.M(16.0f) + lt8Var.getMeasuredWidth()) / bm.p;
            } else {
                f2 = 28.0f;
                f3 = 16.0f;
            }
            float f5 = f4;
            TextView textView = new TextView(context);
            this.c = textView;
            textView.setTypeface(bm.o());
            izb.X(textView, gyb.Bi, m14Var.H0);
            int i = gyb.xi;
            zv9 e = yxb.e(gyb.u0(i, m14Var.H0), 14.0f);
            ezb M2 = izb.M(i);
            ezb e2 = izb.e(i);
            cyb cybVar = m14Var.H0;
            textView.setBackground(e);
            izb.j(textView, e, M2, e2, cybVar);
            textView.setText(ki6.M0(2131754479, null));
            textView.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
            textView.setGravity(17);
            textView.setOnClickListener(new View.OnClickListener(this) {
                public final i14 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    i14 i14Var = this.b;
                    switch (b) {
                        case 0:
                            m14 m14Var2 = i14Var.y;
                            m14Var2.G1 = SystemClock.elapsedRealtime();
                            m14Var2.C0();
                            return;
                        case 1:
                            m14.z0(i14Var.n, i14Var.r, true, null, null);
                            i14Var.a(true, true);
                            return;
                        case 2:
                            zv0 zv0Var = i14Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = i14Var.r;
                            wy3 wy3Var = new wy3(i14Var, (byte) 5);
                            Pattern pattern2 = m14.L1;
                            if (zv0Var != null && tL_messages_stickerSet != null && zv0Var.getFragmentView() != null) {
                                sy6.d0(zv0Var.getCurrentAccount()).j2(zv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, zv0Var, null, true, true, wy3Var, true);
                            }
                            i14Var.a(false, true);
                            return;
                        default:
                            i14Var.f.U(null, null);
                            return;
                    }
                }
            });
            addView(textView, l3f.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(bm.M(f2), 1073741824));
            float max = Math.max(f5, (bm.M(f3) + textView.getMeasuredWidth()) / bm.p);
            TextView textView2 = new TextView(context);
            this.d = textView2;
            textView2.setTypeface(bm.o());
            izb.X(textView2, i, m14Var.H0);
            zv9 V = gyb.V(gyb.u0(i, m14Var.H0) & 268435455, 4, 4);
            ezb g = izb.g(i, 15);
            cyb cybVar2 = m14Var.H0;
            textView2.setBackground(V);
            izb.j(textView2, V, null, g, cybVar2);
            textView2.setText(ki6.M0(2131744415, null));
            textView2.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
            textView2.setGravity(17);
            textView2.setOnClickListener(new View.OnClickListener(this) {
                public final i14 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    i14 i14Var = this.b;
                    switch (b) {
                        case 0:
                            m14 m14Var2 = i14Var.y;
                            m14Var2.G1 = SystemClock.elapsedRealtime();
                            m14Var2.C0();
                            return;
                        case 1:
                            m14.z0(i14Var.n, i14Var.r, true, null, null);
                            i14Var.a(true, true);
                            return;
                        case 2:
                            zv0 zv0Var = i14Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = i14Var.r;
                            wy3 wy3Var = new wy3(i14Var, (byte) 5);
                            Pattern pattern2 = m14.L1;
                            if (zv0Var != null && tL_messages_stickerSet != null && zv0Var.getFragmentView() != null) {
                                sy6.d0(zv0Var.getCurrentAccount()).j2(zv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, zv0Var, null, true, true, wy3Var, true);
                            }
                            i14Var.a(false, true);
                            return;
                        default:
                            i14Var.f.U(null, null);
                            return;
                    }
                }
            });
            textView2.setClickable(false);
            addView(textView2, l3f.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
            textView2.setAlpha(0.0f);
            textView2.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(bm.M(f2), 1073741824));
            f = Math.max(max, (bm.M(f3) + textView2.getMeasuredWidth()) / bm.p);
        } else {
            f = 32.0f;
        }
        float f6 = f;
        Pattern pattern2 = m14.L1;
        id6 id6Var = new id6(context, m14Var.H0);
        this.a = id6Var;
        id6Var.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        id6Var.setTypeface(bm.o());
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        id6Var.setEllipsize(truncateAt);
        id6Var.setSingleLine(true);
        id6Var.setLines(1);
        izb.G(id6Var, gyb.D6, m14Var.H0);
        izb.X(id6Var, gyb.d5, m14Var.H0);
        if (z) {
            id6Var.setTextSize(1, 20.0f);
            addView(id6Var, l3f.i(-1.0f, -2.0f, 8388659, 12.0f, 11.0f, f6, 0.0f));
            t7 t7Var = new t7(context, null, 0, gyb.u0(gyb.sj, m14Var.H0), false, m14Var.H0);
            this.f = t7Var;
            t7Var.setLongClickEnabled(false);
            t7Var.setSubMenuOpenSide(2);
            t7Var.setIcon(2131231250);
            int i2 = gyb.wj;
            zv9 c0 = gyb.c0(gyb.u0(i2, m14Var.H0), 1, -1);
            ezb M3 = izb.M(i2);
            cyb cybVar3 = m14Var.H0;
            t7Var.setBackground(c0);
            izb.j(t7Var, c0, null, M3, cybVar3);
            addView(t7Var, l3f.d(40, 40.0f, 53, 0.0f, 5.0f, 5.0f - (m14Var.s0 / bm.p), 0.0f));
            t7Var.e(1, 2131232373, ki6.M0(2131744406, null));
            t7Var.e(2, 2131232213, ki6.M0(2131751721, null));
            t7Var.setOnClickListener(new View.OnClickListener(this) {
                public final i14 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    i14 i14Var = this.b;
                    switch (b) {
                        case 0:
                            m14 m14Var2 = i14Var.y;
                            m14Var2.G1 = SystemClock.elapsedRealtime();
                            m14Var2.C0();
                            return;
                        case 1:
                            m14.z0(i14Var.n, i14Var.r, true, null, null);
                            i14Var.a(true, true);
                            return;
                        case 2:
                            zv0 zv0Var = i14Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = i14Var.r;
                            wy3 wy3Var = new wy3(i14Var, (byte) 5);
                            Pattern pattern22 = m14.L1;
                            if (zv0Var != null && tL_messages_stickerSet != null && zv0Var.getFragmentView() != null) {
                                sy6.d0(zv0Var.getCurrentAccount()).j2(zv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, zv0Var, null, true, true, wy3Var, true);
                            }
                            i14Var.a(false, true);
                            return;
                        default:
                            i14Var.f.U(null, null);
                            return;
                    }
                }
            });
            t7Var.setDelegate(new hx3(m14Var, (byte) 3));
            t7Var.setContentDescription(ki6.M0(2131754834, null));
            return;
        }
        id6Var.setTextSize(1, 17.0f);
        addView(id6Var, l3f.i(-1.0f, -2.0f, 8388659, 6.0f, 10.0f, f6, 0.0f));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 13.0f);
        izb.X(textView3, gyb.k5, m14Var.H0);
        textView3.setEllipsize(truncateAt);
        textView3.setSingleLine(true);
        textView3.setLines(1);
        addView(textView3, l3f.i(-1.0f, -2.0f, 8388659, 8.0f, 31.66f, f6, 0.0f));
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
                    this.x.setInterpolator(f73.h);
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
