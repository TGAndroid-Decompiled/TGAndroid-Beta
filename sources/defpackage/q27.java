package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class q27 extends FrameLayout {
    public final rc0 a;
    public final df0 b;
    public final yoa c;
    public final yoa d;
    public TLRPC.TL_chatInviteImporter e;
    public boolean f;

    public q27(Context context, final p27 p27Var, boolean z) {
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
        int L;
        this.a = new rc0((wqb) null);
        df0 df0Var = new df0(getContext());
        this.b = df0Var;
        yoa yoaVar = new yoa(getContext());
        this.c = yoaVar;
        yoa yoaVar2 = new yoa(getContext());
        this.d = yoaVar2;
        df0Var.setRoundRadius(hm.L(23.0f));
        if (nd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(df0Var, dve.d(46, 46.0f, i, 12.0f, 8.0f, 12.0f, 0.0f));
        if (nd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        yoaVar.setGravity(i2);
        yoaVar.setMaxLines(1);
        asb.W(yoaVar, brb.G6, null);
        yoaVar.setTextSize(17);
        yoaVar.setTypeface(hm.o());
        boolean z2 = nd6.a0;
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
        addView(yoaVar, dve.d(-1, -2.0f, 48, f, 12.0f, f2, 0.0f));
        if (nd6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        yoaVar2.setGravity(i3);
        yoaVar2.setMaxLines(1);
        asb.W(yoaVar2, brb.y6, null);
        yoaVar2.setTextSize(14);
        boolean z3 = nd6.a0;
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
        addView(yoaVar2, dve.d(-1, -2.0f, 48, f3, 36.0f, f4, 0.0f));
        int L2 = hm.L(17.0f);
        TextView textView = new TextView(getContext());
        textView.setBackground(sqb.f(brb.Fi, 16.0f));
        if (nd6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        textView.setGravity(i4 | 16);
        textView.setMaxLines(1);
        textView.setPadding(L2, 0, L2, 0);
        if (z) {
            i5 = 2131754371;
        } else {
            i5 = 2131754366;
        }
        textView.setText(nd6.M0(i5, null));
        asb.X(textView, brb.Ji, null);
        textView.setTextSize(14.0f);
        textView.setTypeface(hm.o());
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final q27 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                p27 p27Var2 = p27Var;
                q27 q27Var = this.b;
                switch (b) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = q27Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((c37) p27Var2).d(tL_chatInviteImporter, true);
                            return;
                        }
                        return;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = q27Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((c37) p27Var2).d(tL_chatInviteImporter2, false);
                            return;
                        }
                        return;
                }
            }
        });
        boolean z4 = nd6.a0;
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
        addView(textView, dve.d(-2, 32.0f, i6, f5, 62.0f, f6, 0.0f));
        float measureText = textView.getPaint().measureText(textView.getText().toString()) + (L2 << 1);
        TextView textView2 = new TextView(getContext());
        int L3 = hm.L(16.0f);
        textView2.setBackground(brb.i0(L3, L3, L3, L3, 0, brb.w0(null, brb.i6, false), -16777216));
        if (nd6.a0) {
            i7 = 5;
        } else {
            i7 = 3;
        }
        textView2.setGravity(i7 | 16);
        textView2.setMaxLines(1);
        textView2.setPadding(L2, 0, L2, 0);
        textView2.setText(nd6.M0(2131751302, null));
        asb.X(textView2, brb.n6, null);
        textView2.setTextSize(14.0f);
        textView2.setTypeface(hm.o());
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final q27 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                p27 p27Var2 = p27Var;
                q27 q27Var = this.b;
                switch (b) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = q27Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((c37) p27Var2).d(tL_chatInviteImporter, true);
                            return;
                        }
                        return;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = q27Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((c37) p27Var2).d(tL_chatInviteImporter2, false);
                            return;
                        }
                        return;
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, hm.L(32.0f), nd6.a0 ? 5 : 3);
        layoutParams.topMargin = hm.L(62.0f);
        if (nd6.a0) {
            L = 0;
        } else {
            L = (int) (hm.L(79.0f) + measureText);
        }
        layoutParams.leftMargin = L;
        layoutParams.rightMargin = nd6.a0 ? (int) (measureText + hm.L(79.0f)) : 0;
        addView(textView2, layoutParams);
    }

    public df0 getAvatarImageView() {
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
        float L;
        int i;
        super.onDraw(canvas);
        if (this.f) {
            if (nd6.a0) {
                L = 0.0f;
            } else {
                L = hm.L(72.0f);
            }
            float f = L;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (nd6.a0) {
                i = hm.L(72.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, brb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(107.0f), 1073741824));
    }
}
