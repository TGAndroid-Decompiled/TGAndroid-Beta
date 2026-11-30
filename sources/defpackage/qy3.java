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
public final class qy3 extends FrameLayout {
    public final s76 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final rm8 e;
    public final r7 f;
    public final boolean h;
    public final qu0 n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public float w;
    public ValueAnimator x;
    public final uy3 y;

    public qy3(uy3 uy3Var, Context context, boolean z) {
        super(context);
        float f;
        float f2;
        float f3;
        this.y = uy3Var;
        this.n = new qu0(this, (byte) 4);
        this.s = false;
        this.w = 0.0f;
        this.h = z;
        if (!z) {
            Pattern pattern = uy3.P1;
            float f4 = 8.0f;
            if (!pdc.h(uy3Var.a).p()) {
                f3 = 16.0f;
                f2 = 28.0f;
                rm8 rm8Var = new rm8(gl.M(4.0f), uy3Var.J0, context, false);
                this.e = rm8Var;
                rm8Var.b(sc6.M0(2131743523, null), new View.OnClickListener(this) {
                    public final qy3 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        qy3 qy3Var = this.b;
                        switch (b) {
                            case 0:
                                uy3 uy3Var2 = qy3Var.y;
                                uy3Var2.K1 = SystemClock.elapsedRealtime();
                                uy3Var2.I0();
                                return;
                            case 1:
                                uy3.F0(qy3Var.n, qy3Var.r, true, null, null);
                                qy3Var.a(true, true);
                                return;
                            case 2:
                                qu0 qu0Var = qy3Var.n;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = qy3Var.r;
                                uw3 uw3Var = new uw3(qy3Var, (byte) 3);
                                Pattern pattern2 = uy3.P1;
                                if (qu0Var != null && tL_messages_stickerSet != null && qu0Var.getFragmentView() != null) {
                                    ot6.d0(qu0Var.getCurrentAccount()).j2(qu0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, qu0Var, null, true, true, uw3Var, true);
                                }
                                qy3Var.a(false, true);
                                return;
                            default:
                                qy3Var.f.U(null, null);
                                return;
                        }
                    }
                }, false);
                rm8Var.setIcon(2131624312);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) rm8Var.getIconView().getLayoutParams();
                marginLayoutParams.leftMargin = gl.M(1.0f);
                marginLayoutParams.topMargin = gl.M(1.0f);
                int M = gl.M(20.0f);
                marginLayoutParams.height = M;
                marginLayoutParams.width = M;
                ((ViewGroup.MarginLayoutParams) rm8Var.getTextView().getLayoutParams()).leftMargin = gl.M(3.0f);
                rm8Var.getChildAt(0).setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                addView(rm8Var, que.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
                rm8Var.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(gl.M(28.0f), 1073741824));
                f4 = (gl.M(16.0f) + rm8Var.getMeasuredWidth()) / gl.p;
            } else {
                f2 = 28.0f;
                f3 = 16.0f;
            }
            float f5 = f4;
            TextView textView = new TextView(context);
            this.c = textView;
            textView.setTypeface(gl.o());
            nrb.X(textView, pqb.Ji, uy3Var.J0);
            int i = pqb.Fi;
            hf0 e = gqb.e(pqb.v0(i, uy3Var.J0), 14.0f);
            jrb M2 = nrb.M(i);
            jrb e2 = nrb.e(i);
            kqb kqbVar = uy3Var.J0;
            textView.setBackground(e);
            nrb.j(textView, e, M2, e2, kqbVar);
            textView.setText(sc6.M0(2131754479, null));
            textView.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
            textView.setGravity(17);
            textView.setOnClickListener(new View.OnClickListener(this) {
                public final qy3 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    qy3 qy3Var = this.b;
                    switch (b) {
                        case 0:
                            uy3 uy3Var2 = qy3Var.y;
                            uy3Var2.K1 = SystemClock.elapsedRealtime();
                            uy3Var2.I0();
                            return;
                        case 1:
                            uy3.F0(qy3Var.n, qy3Var.r, true, null, null);
                            qy3Var.a(true, true);
                            return;
                        case 2:
                            qu0 qu0Var = qy3Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = qy3Var.r;
                            uw3 uw3Var = new uw3(qy3Var, (byte) 3);
                            Pattern pattern2 = uy3.P1;
                            if (qu0Var != null && tL_messages_stickerSet != null && qu0Var.getFragmentView() != null) {
                                ot6.d0(qu0Var.getCurrentAccount()).j2(qu0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, qu0Var, null, true, true, uw3Var, true);
                            }
                            qy3Var.a(false, true);
                            return;
                        default:
                            qy3Var.f.U(null, null);
                            return;
                    }
                }
            });
            addView(textView, que.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(gl.M(f2), 1073741824));
            float max = Math.max(f5, (gl.M(f3) + textView.getMeasuredWidth()) / gl.p);
            TextView textView2 = new TextView(context);
            this.d = textView2;
            textView2.setTypeface(gl.o());
            nrb.X(textView2, i, uy3Var.J0);
            hf0 Y = pqb.Y(pqb.v0(i, uy3Var.J0) & 268435455, 4, 4);
            jrb g = nrb.g(i, 15);
            kqb kqbVar2 = uy3Var.J0;
            textView2.setBackground(Y);
            nrb.j(textView2, Y, null, g, kqbVar2);
            textView2.setText(sc6.M0(2131744504, null));
            textView2.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
            textView2.setGravity(17);
            textView2.setOnClickListener(new View.OnClickListener(this) {
                public final qy3 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    qy3 qy3Var = this.b;
                    switch (b) {
                        case 0:
                            uy3 uy3Var2 = qy3Var.y;
                            uy3Var2.K1 = SystemClock.elapsedRealtime();
                            uy3Var2.I0();
                            return;
                        case 1:
                            uy3.F0(qy3Var.n, qy3Var.r, true, null, null);
                            qy3Var.a(true, true);
                            return;
                        case 2:
                            qu0 qu0Var = qy3Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = qy3Var.r;
                            uw3 uw3Var = new uw3(qy3Var, (byte) 3);
                            Pattern pattern2 = uy3.P1;
                            if (qu0Var != null && tL_messages_stickerSet != null && qu0Var.getFragmentView() != null) {
                                ot6.d0(qu0Var.getCurrentAccount()).j2(qu0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, qu0Var, null, true, true, uw3Var, true);
                            }
                            qy3Var.a(false, true);
                            return;
                        default:
                            qy3Var.f.U(null, null);
                            return;
                    }
                }
            });
            textView2.setClickable(false);
            addView(textView2, que.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
            textView2.setAlpha(0.0f);
            textView2.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(gl.M(f2), 1073741824));
            f = Math.max(max, (gl.M(f3) + textView2.getMeasuredWidth()) / gl.p);
        } else {
            f = 32.0f;
        }
        float f6 = f;
        Pattern pattern2 = uy3.P1;
        s76 s76Var = new s76(context, uy3Var.J0);
        this.a = s76Var;
        s76Var.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        s76Var.setTypeface(gl.o());
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        s76Var.setEllipsize(truncateAt);
        s76Var.setSingleLine(true);
        s76Var.setLines(1);
        nrb.G(s76Var, pqb.J6, uy3Var.J0);
        nrb.X(s76Var, pqb.j5, uy3Var.J0);
        if (z) {
            s76Var.setTextSize(1, 20.0f);
            addView(s76Var, que.i(-1.0f, -2.0f, 8388659, 12.0f, 11.0f, f6, 0.0f));
            r7 r7Var = new r7(context, null, 0, pqb.v0(pqb.Aj, uy3Var.J0), false, uy3Var.J0);
            this.f = r7Var;
            r7Var.setLongClickEnabled(false);
            r7Var.setSubMenuOpenSide(2);
            r7Var.setIcon(2131231250);
            int i2 = pqb.Ej;
            hf0 f0 = pqb.f0(pqb.v0(i2, uy3Var.J0), 1, -1);
            jrb M3 = nrb.M(i2);
            kqb kqbVar3 = uy3Var.J0;
            r7Var.setBackground(f0);
            nrb.j(r7Var, f0, null, M3, kqbVar3);
            addView(r7Var, que.d(40, 40.0f, 53, 0.0f, 5.0f, 5.0f - (uy3Var.u0 / gl.p), 0.0f));
            r7Var.e(1, 2131232371, sc6.M0(2131744495, null));
            r7Var.e(2, 2131232211, sc6.M0(2131751719, null));
            r7Var.setOnClickListener(new View.OnClickListener(this) {
                public final qy3 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    qy3 qy3Var = this.b;
                    switch (b) {
                        case 0:
                            uy3 uy3Var2 = qy3Var.y;
                            uy3Var2.K1 = SystemClock.elapsedRealtime();
                            uy3Var2.I0();
                            return;
                        case 1:
                            uy3.F0(qy3Var.n, qy3Var.r, true, null, null);
                            qy3Var.a(true, true);
                            return;
                        case 2:
                            qu0 qu0Var = qy3Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = qy3Var.r;
                            uw3 uw3Var = new uw3(qy3Var, (byte) 3);
                            Pattern pattern22 = uy3.P1;
                            if (qu0Var != null && tL_messages_stickerSet != null && qu0Var.getFragmentView() != null) {
                                ot6.d0(qu0Var.getCurrentAccount()).j2(qu0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, qu0Var, null, true, true, uw3Var, true);
                            }
                            qy3Var.a(false, true);
                            return;
                        default:
                            qy3Var.f.U(null, null);
                            return;
                    }
                }
            });
            r7Var.setDelegate(new ou3(uy3Var, (byte) 3));
            r7Var.setContentDescription(sc6.M0(2131754834, null));
            return;
        }
        s76Var.setTextSize(1, 17.0f);
        addView(s76Var, que.i(-1.0f, -2.0f, 8388659, 6.0f, 10.0f, f6, 0.0f));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 13.0f);
        nrb.X(textView3, pqb.q5, uy3Var.J0);
        textView3.setEllipsize(truncateAt);
        textView3.setSingleLine(true);
        textView3.setLines(1);
        addView(textView3, que.i(-1.0f, -2.0f, 8388659, 8.0f, 31.66f, f6, 0.0f));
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
                    this.x.setInterpolator(t43.h);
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
