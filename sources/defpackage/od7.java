package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class od7 extends FrameLayout {
    public final le0 a;
    public final yg0 b;
    public final q4b c;
    public final q4b d;
    public TLRPC.TL_chatInviteImporter e;
    public boolean f;

    public od7(Context context, final nd7 nd7Var, boolean z) {
        super(context);
        int i;
        int i2;
        float f;
        float f2;
        int i3;
        float f3;
        float f4;
        int i4;
        int i5;
        int i6;
        float f5;
        float f6;
        int i7;
        int M;
        this.a = new le0((z6c) null);
        yg0 yg0Var = new yg0(getContext());
        this.b = yg0Var;
        q4b q4bVar = new q4b(getContext());
        this.c = q4bVar;
        q4b q4bVar2 = new q4b(getContext());
        this.d = q4bVar2;
        yg0Var.setRoundRadius(cn.M(23.0f));
        if (uo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(yg0Var, eff.d(46, 46.0f, i, 12.0f, 8.0f, 12.0f, 0.0f));
        if (uo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        q4bVar.setGravity(i2);
        q4bVar.setMaxLines(1);
        f8c.W(q4bVar, d7c.A6, null);
        q4bVar.setTextSize(17);
        q4bVar.setTypeface(cn.o());
        boolean z2 = uo6.a0;
        if (z2) {
            f = 12.0f;
        } else {
            f = 74.0f;
        }
        if (z2) {
            f2 = 74.0f;
        } else {
            f2 = 12.0f;
        }
        addView(q4bVar, eff.d(-1, -2.0f, 48, f, 12.0f, f2, 0.0f));
        if (uo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        q4bVar2.setGravity(i3);
        q4bVar2.setMaxLines(1);
        f8c.W(q4bVar2, d7c.s6, null);
        q4bVar2.setTextSize(14);
        boolean z3 = uo6.a0;
        if (z3) {
            f3 = 12.0f;
        } else {
            f3 = 74.0f;
        }
        if (z3) {
            f4 = 74.0f;
        } else {
            f4 = 12.0f;
        }
        addView(q4bVar2, eff.d(-1, -2.0f, 48, f3, 36.0f, f4, 0.0f));
        int M2 = cn.M(17.0f);
        TextView textView = new TextView(getContext());
        textView.setBackground(v6c.f(d7c.xi, 16.0f));
        if (uo6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        textView.setGravity(i4 | 16);
        textView.setMaxLines(1);
        textView.setPadding(M2, 0, M2, 0);
        if (z) {
            i5 = 2131754371;
        } else {
            i5 = 2131754366;
        }
        textView.setText(uo6.M0(i5, null));
        f8c.X(textView, d7c.Bi, null);
        textView.setTextSize(14.0f);
        textView.setTypeface(cn.o());
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final od7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                nd7 nd7Var2 = nd7Var;
                od7 od7Var = this.b;
                switch (b) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = od7Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((be7) nd7Var2).d(tL_chatInviteImporter, true);
                            return;
                        }
                        return;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = od7Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((be7) nd7Var2).d(tL_chatInviteImporter2, false);
                            return;
                        }
                        return;
                }
            }
        });
        boolean z4 = uo6.a0;
        if (z4) {
            i6 = 5;
            f5 = 0.0f;
        } else {
            i6 = 3;
            f5 = 73.0f;
        }
        if (z4) {
            f6 = 73.0f;
        } else {
            f6 = 0.0f;
        }
        addView(textView, eff.d(-2, 32.0f, i6, f5, 62.0f, f6, 0.0f));
        float e = k09.e(textView, textView.getPaint()) + (M2 << 1);
        TextView textView2 = new TextView(getContext());
        int M3 = cn.M(16.0f);
        textView2.setBackground(d7c.h0(M3, M3, M3, M3, 0, d7c.v0(null, d7c.c6, false), -16777216));
        if (uo6.a0) {
            i7 = 5;
        } else {
            i7 = 3;
        }
        textView2.setGravity(i7 | 16);
        textView2.setMaxLines(1);
        textView2.setPadding(M2, 0, M2, 0);
        textView2.setText(uo6.M0(2131751292, null));
        f8c.X(textView2, d7c.h6, null);
        textView2.setTextSize(14.0f);
        textView2.setTypeface(cn.o());
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final od7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                nd7 nd7Var2 = nd7Var;
                od7 od7Var = this.b;
                switch (b) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = od7Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((be7) nd7Var2).d(tL_chatInviteImporter, true);
                            return;
                        }
                        return;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = od7Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((be7) nd7Var2).d(tL_chatInviteImporter2, false);
                            return;
                        }
                        return;
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, cn.M(32.0f), uo6.a0 ? 5 : 3);
        layoutParams.topMargin = cn.M(62.0f);
        if (uo6.a0) {
            M = 0;
        } else {
            M = (int) (cn.M(79.0f) + e);
        }
        layoutParams.leftMargin = M;
        layoutParams.rightMargin = uo6.a0 ? (int) (e + cn.M(79.0f)) : 0;
        addView(textView2, layoutParams);
    }

    public yg0 getAvatarImageView() {
        return this.b;
    }

    public TLRPC.TL_chatInviteImporter getImporter() {
        return this.e;
    }

    public String getStatus() {
        return this.d.getText().toString();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        super.onDraw(canvas);
        if (this.f) {
            if (uo6.a0) {
                M = 0.0f;
            } else {
                M = cn.M(72.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (uo6.a0) {
                i = cn.M(72.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, d7c.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(107.0f), 1073741824));
    }
}
