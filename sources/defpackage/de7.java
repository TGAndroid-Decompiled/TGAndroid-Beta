package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class de7 extends FrameLayout {
    public final le0 a;
    public final yg0 b;
    public final p5b c;
    public final p5b d;
    public TLRPC.TL_chatInviteImporter e;
    public boolean f;

    public de7(Context context, final ce7 ce7Var, boolean z) {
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
        this.a = new le0((h8c) null);
        yg0 yg0Var = new yg0(getContext());
        this.b = yg0Var;
        p5b p5bVar = new p5b(getContext());
        this.c = p5bVar;
        p5b p5bVar2 = new p5b(getContext());
        this.d = p5bVar2;
        yg0Var.setRoundRadius(cn.M(23.0f));
        if (xo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(yg0Var, mgf.d(46, 46.0f, i, 12.0f, 8.0f, 12.0f, 0.0f));
        if (xo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        p5bVar.setGravity(i2);
        p5bVar.setMaxLines(1);
        n9c.W(p5bVar, l8c.A6, null);
        p5bVar.setTextSize(17);
        p5bVar.setTypeface(cn.o());
        boolean z2 = xo6.a0;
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
        addView(p5bVar, mgf.d(-1, -2.0f, 48, f, 12.0f, f2, 0.0f));
        if (xo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        p5bVar2.setGravity(i3);
        p5bVar2.setMaxLines(1);
        n9c.W(p5bVar2, l8c.s6, null);
        p5bVar2.setTextSize(14);
        boolean z3 = xo6.a0;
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
        addView(p5bVar2, mgf.d(-1, -2.0f, 48, f3, 36.0f, f4, 0.0f));
        int M2 = cn.M(17.0f);
        TextView textView = new TextView(getContext());
        textView.setBackground(d8c.f(l8c.xi, 16.0f));
        if (xo6.a0) {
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
        textView.setText(xo6.M0(i5, null));
        n9c.X(textView, l8c.Bi, null);
        textView.setTextSize(14.0f);
        textView.setTypeface(cn.o());
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final de7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                ce7 ce7Var2 = ce7Var;
                de7 de7Var = this.b;
                switch (b) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = de7Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((qe7) ce7Var2).d(tL_chatInviteImporter, true);
                            return;
                        }
                        return;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = de7Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((qe7) ce7Var2).d(tL_chatInviteImporter2, false);
                            return;
                        }
                        return;
                }
            }
        });
        boolean z4 = xo6.a0;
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
        addView(textView, mgf.d(-2, 32.0f, i6, f5, 62.0f, f6, 0.0f));
        float e = j19.e(textView, textView.getPaint()) + (M2 << 1);
        TextView textView2 = new TextView(getContext());
        int M3 = cn.M(16.0f);
        textView2.setBackground(l8c.h0(M3, M3, M3, M3, 0, l8c.v0(null, l8c.c6, false), -16777216));
        if (xo6.a0) {
            i7 = 5;
        } else {
            i7 = 3;
        }
        textView2.setGravity(i7 | 16);
        textView2.setMaxLines(1);
        textView2.setPadding(M2, 0, M2, 0);
        textView2.setText(xo6.M0(2131751292, null));
        n9c.X(textView2, l8c.h6, null);
        textView2.setTextSize(14.0f);
        textView2.setTypeface(cn.o());
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final de7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                ce7 ce7Var2 = ce7Var;
                de7 de7Var = this.b;
                switch (b) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = de7Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((qe7) ce7Var2).d(tL_chatInviteImporter, true);
                            return;
                        }
                        return;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = de7Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((qe7) ce7Var2).d(tL_chatInviteImporter2, false);
                            return;
                        }
                        return;
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, cn.M(32.0f), xo6.a0 ? 5 : 3);
        layoutParams.topMargin = cn.M(62.0f);
        if (xo6.a0) {
            M = 0;
        } else {
            M = (int) (cn.M(79.0f) + e);
        }
        layoutParams.leftMargin = M;
        layoutParams.rightMargin = xo6.a0 ? (int) (e + cn.M(79.0f)) : 0;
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
            if (xo6.a0) {
                M = 0.0f;
            } else {
                M = cn.M(72.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (xo6.a0) {
                i = cn.M(72.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, l8c.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(107.0f), 1073741824));
    }
}
