package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class l67 extends FrameLayout {
    public final zc0 a;
    public final lf0 b;
    public final qua c;
    public final qua d;
    public TLRPC.TL_chatInviteImporter e;
    public boolean f;

    public l67(Context context, final k67 k67Var, boolean z) {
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
        this.a = new zc0((iwb) null);
        lf0 lf0Var = new lf0(getContext());
        this.b = lf0Var;
        qua quaVar = new qua(getContext());
        this.c = quaVar;
        qua quaVar2 = new qua(getContext());
        this.d = quaVar2;
        lf0Var.setRoundRadius(bm.M(23.0f));
        if (kh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(lf0Var, k1f.d(46, 46.0f, i, 12.0f, 8.0f, 12.0f, 0.0f));
        if (kh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        quaVar.setGravity(i2);
        quaVar.setMaxLines(1);
        lxb.W(quaVar, nwb.G6, null);
        quaVar.setTextSize(17);
        quaVar.setTypeface(bm.o());
        boolean z2 = kh6.a0;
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
        addView(quaVar, k1f.d(-1, -2.0f, 48, f, 12.0f, f2, 0.0f));
        if (kh6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        quaVar2.setGravity(i3);
        quaVar2.setMaxLines(1);
        lxb.W(quaVar2, nwb.y6, null);
        quaVar2.setTextSize(14);
        boolean z3 = kh6.a0;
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
        addView(quaVar2, k1f.d(-1, -2.0f, 48, f3, 36.0f, f4, 0.0f));
        int M2 = bm.M(17.0f);
        TextView textView = new TextView(getContext());
        textView.setBackground(ewb.f(nwb.Di, 16.0f));
        if (kh6.a0) {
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
        textView.setText(kh6.M0(i5, null));
        lxb.X(textView, nwb.Hi, null);
        textView.setTextSize(14.0f);
        textView.setTypeface(bm.o());
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final l67 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                k67 k67Var2 = k67Var;
                l67 l67Var = this.b;
                switch (b) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = l67Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((x67) k67Var2).d(tL_chatInviteImporter, true);
                            return;
                        }
                        return;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = l67Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((x67) k67Var2).d(tL_chatInviteImporter2, false);
                            return;
                        }
                        return;
                }
            }
        });
        boolean z4 = kh6.a0;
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
        addView(textView, k1f.d(-2, 32.0f, i6, f5, 62.0f, f6, 0.0f));
        float measureText = textView.getPaint().measureText(textView.getText().toString()) + (M2 << 1);
        TextView textView2 = new TextView(getContext());
        int M3 = bm.M(16.0f);
        textView2.setBackground(nwb.i0(M3, M3, M3, M3, 0, nwb.x0(null, nwb.i6, false), -16777216));
        if (kh6.a0) {
            i7 = 5;
        } else {
            i7 = 3;
        }
        textView2.setGravity(i7 | 16);
        textView2.setMaxLines(1);
        textView2.setPadding(M2, 0, M2, 0);
        textView2.setText(kh6.M0(2131751327, null));
        lxb.X(textView2, nwb.n6, null);
        textView2.setTextSize(14.0f);
        textView2.setTypeface(bm.o());
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final l67 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                k67 k67Var2 = k67Var;
                l67 l67Var = this.b;
                switch (b) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = l67Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((x67) k67Var2).d(tL_chatInviteImporter, true);
                            return;
                        }
                        return;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = l67Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((x67) k67Var2).d(tL_chatInviteImporter2, false);
                            return;
                        }
                        return;
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, bm.M(32.0f), kh6.a0 ? 5 : 3);
        layoutParams.topMargin = bm.M(62.0f);
        if (kh6.a0) {
            M = 0;
        } else {
            M = (int) (bm.M(79.0f) + measureText);
        }
        layoutParams.leftMargin = M;
        layoutParams.rightMargin = kh6.a0 ? (int) (measureText + bm.M(79.0f)) : 0;
        addView(textView2, layoutParams);
    }

    public lf0 getAvatarImageView() {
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
            if (kh6.a0) {
                M = 0.0f;
            } else {
                M = bm.M(72.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (kh6.a0) {
                i = bm.M(72.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, nwb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(107.0f), 1073741824));
    }
}
