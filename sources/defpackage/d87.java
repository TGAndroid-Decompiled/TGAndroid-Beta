package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class d87 extends FrameLayout {
    public final ad0 a;
    public final mf0 b;
    public final xxa c;
    public final xxa d;
    public TLRPC.TL_chatInviteImporter e;
    public boolean f;

    public d87(Context context, final c87 c87Var, boolean z) {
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
        this.a = new ad0((k0c) null);
        mf0 mf0Var = new mf0(getContext());
        this.b = mf0Var;
        xxa xxaVar = new xxa(getContext());
        this.c = xxaVar;
        xxa xxaVar2 = new xxa(getContext());
        this.d = xxaVar2;
        mf0Var.setRoundRadius(bm.M(23.0f));
        if (wi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(mf0Var, n6f.d(46, 46.0f, i, 12.0f, 8.0f, 12.0f, 0.0f));
        if (wi6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        xxaVar.setGravity(i2);
        xxaVar.setMaxLines(1);
        r1c.W(xxaVar, p0c.A6, null);
        xxaVar.setTextSize(17);
        xxaVar.setTypeface(bm.o());
        boolean z2 = wi6.a0;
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
        addView(xxaVar, n6f.d(-1, -2.0f, 48, f, 12.0f, f2, 0.0f));
        if (wi6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        xxaVar2.setGravity(i3);
        xxaVar2.setMaxLines(1);
        r1c.W(xxaVar2, p0c.s6, null);
        xxaVar2.setTextSize(14);
        boolean z3 = wi6.a0;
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
        addView(xxaVar2, n6f.d(-1, -2.0f, 48, f3, 36.0f, f4, 0.0f));
        int M2 = bm.M(17.0f);
        TextView textView = new TextView(getContext());
        textView.setBackground(g0c.f(p0c.xi, 16.0f));
        if (wi6.a0) {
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
        textView.setText(wi6.M0(i5, null));
        r1c.X(textView, p0c.Bi, null);
        textView.setTextSize(14.0f);
        textView.setTypeface(bm.o());
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final d87 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                c87 c87Var2 = c87Var;
                d87 d87Var = this.b;
                switch (b) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = d87Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((p87) c87Var2).d(tL_chatInviteImporter, true);
                            return;
                        }
                        return;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = d87Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((p87) c87Var2).d(tL_chatInviteImporter2, false);
                            return;
                        }
                        return;
                }
            }
        });
        boolean z4 = wi6.a0;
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
        addView(textView, n6f.d(-2, 32.0f, i6, f5, 62.0f, f6, 0.0f));
        float e = vu8.e(textView, textView.getPaint()) + (M2 << 1);
        TextView textView2 = new TextView(getContext());
        int M3 = bm.M(16.0f);
        textView2.setBackground(p0c.h0(M3, M3, M3, M3, 0, p0c.v0(null, p0c.c6, false), -16777216));
        if (wi6.a0) {
            i7 = 5;
        } else {
            i7 = 3;
        }
        textView2.setGravity(i7 | 16);
        textView2.setMaxLines(1);
        textView2.setPadding(M2, 0, M2, 0);
        textView2.setText(wi6.M0(2131751325, null));
        r1c.X(textView2, p0c.h6, null);
        textView2.setTextSize(14.0f);
        textView2.setTypeface(bm.o());
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final d87 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                c87 c87Var2 = c87Var;
                d87 d87Var = this.b;
                switch (b) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = d87Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((p87) c87Var2).d(tL_chatInviteImporter, true);
                            return;
                        }
                        return;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = d87Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((p87) c87Var2).d(tL_chatInviteImporter2, false);
                            return;
                        }
                        return;
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, bm.M(32.0f), wi6.a0 ? 5 : 3);
        layoutParams.topMargin = bm.M(62.0f);
        if (wi6.a0) {
            M = 0;
        } else {
            M = (int) (bm.M(79.0f) + e);
        }
        layoutParams.leftMargin = M;
        layoutParams.rightMargin = wi6.a0 ? (int) (e + bm.M(79.0f)) : 0;
        addView(textView2, layoutParams);
    }

    public mf0 getAvatarImageView() {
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
            if (wi6.a0) {
                M = 0.0f;
            } else {
                M = bm.M(72.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (wi6.a0) {
                i = bm.M(72.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, p0c.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(107.0f), 1073741824));
    }
}
